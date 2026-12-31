package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
public class gya extends View implements tue {
    public fya a;
    public final o6a b;
    public int c;
    public pk9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public gya(Context context) {
        super(context);
        int i;
        if (oia.o() == 2) {
            i = 200;
        } else if (oia.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new o6a(this, (byte) 5);
        this.e = true;
        this.a = new fya(i);
        a();
    }

    public void a() {
        fya fyaVar = this.a;
        fyaVar.N = 100;
        fyaVar.L = true;
        fyaVar.G = true;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.r = (byte) 4;
        fyaVar.w = 0.98f;
        fyaVar.v = 0.98f;
        fyaVar.u = 0.98f;
        fyaVar.c();
    }

    public final void b(float f) {
        float f2;
        if (f < 60.0f) {
            f2 = 5.0f;
        } else if (f < 180.0f) {
            f2 = 9.0f;
        } else {
            f2 = 15.0f;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        f2a f2aVar = new f2a(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(f2aVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(f2aVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return pm.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pk9 pk9Var = new pk9(this, (byte) 13);
        this.d = pk9Var;
        a3i.a(pk9Var);
        boolean e = a3i.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        pk9 pk9Var = this.d;
        if (pk9Var != null && (hashSet = a3i.n) != null) {
            hashSet.remove(pk9Var);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.e) {
            if (this.f != null) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            this.a.d(canvas2);
            if (this.f != null) {
                canvas2.save();
                this.n.reset();
                this.n.postTranslate(0.0f, (getHeight() + 1) - pm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - pm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, pm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), pm.M(12.0f), this.f);
                canvas2.restore();
                canvas2.restore();
            }
            if (!this.a.g) {
                invalidate();
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), pm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-pm.M(15.0f), -pm.M(15.0f), pm.M(15.0f) + getMeasuredWidth(), pm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        fya fyaVar = this.a;
        if (z == fyaVar.g) {
            return;
        }
        fyaVar.g = z;
        if (z) {
            fyaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            eya eyaVar = (eya) this.a.n.get(i);
            eyaVar.a = (System.currentTimeMillis() - this.a.Q) + eyaVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        o6a o6aVar = this.b;
        removeCallbacks(o6aVar);
        postDelayed(o6aVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
