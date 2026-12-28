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
public class j3b extends View implements tie {
    public i3b a;
    public final uaa b;
    public int c;
    public mo9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public j3b(Context context) {
        super(context);
        int i;
        if (fna.o() == 2) {
            i = 200;
        } else if (fna.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new uaa(this, (byte) 5);
        this.e = true;
        this.a = new i3b(i);
        a();
    }

    public void a() {
        i3b i3bVar = this.a;
        i3bVar.N = 100;
        i3bVar.L = true;
        i3bVar.G = true;
        i3bVar.J = true;
        i3bVar.H = true;
        i3bVar.r = (byte) 4;
        i3bVar.w = 0.98f;
        i3bVar.v = 0.98f;
        i3bVar.u = 0.98f;
        i3bVar.c();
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
        k6a k6aVar = new k6a(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(k6aVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(k6aVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return nm.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        mo9 mo9Var = new mo9(this, (byte) 13);
        this.d = mo9Var;
        crh.a(mo9Var);
        boolean e = crh.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        mo9 mo9Var = this.d;
        if (mo9Var != null && (hashSet = crh.n) != null) {
            hashSet.remove(mo9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - nm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - nm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, nm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), nm.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), nm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-nm.M(15.0f), -nm.M(15.0f), nm.M(15.0f) + getMeasuredWidth(), nm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        i3b i3bVar = this.a;
        if (z == i3bVar.g) {
            return;
        }
        i3bVar.g = z;
        if (z) {
            i3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            h3b h3bVar = (h3b) this.a.n.get(i);
            h3bVar.a = (System.currentTimeMillis() - this.a.Q) + h3bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        uaa uaaVar = this.b;
        removeCallbacks(uaaVar);
        postDelayed(uaaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
