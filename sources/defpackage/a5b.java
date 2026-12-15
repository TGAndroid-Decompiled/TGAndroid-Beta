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
public class a5b extends View implements xxb {
    public z4b a;
    public final bua b;
    public int c;
    public ip9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public a5b(Context context) {
        super(context);
        int i;
        if (hoa.o() == 2) {
            i = 200;
        } else if (hoa.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new bua(this, (byte) 1);
        this.e = true;
        this.a = new z4b(i);
        a();
    }

    public void a() {
        z4b z4bVar = this.a;
        z4bVar.N = 100;
        z4bVar.L = true;
        z4bVar.G = true;
        z4bVar.J = true;
        z4bVar.H = true;
        z4bVar.r = (byte) 4;
        z4bVar.w = 0.98f;
        z4bVar.v = 0.98f;
        z4bVar.u = 0.98f;
        z4bVar.c();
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
        eaa eaaVar = new eaa(this, (byte) 16);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(eaaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(eaaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return bm.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ip9 ip9Var = new ip9(this, (byte) 11);
        this.d = ip9Var;
        ze6.a(ip9Var);
        boolean e = ze6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        ip9 ip9Var = this.d;
        if (ip9Var != null && (hashSet = ze6.n) != null) {
            hashSet.remove(ip9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - bm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - bm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, bm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), bm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-bm.M(15.0f), -bm.M(15.0f), bm.M(15.0f) + getMeasuredWidth(), bm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        z4b z4bVar = this.a;
        if (z == z4bVar.g) {
            return;
        }
        z4bVar.g = z;
        if (z) {
            z4bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            y4b y4bVar = (y4b) this.a.n.get(i);
            y4bVar.a = (System.currentTimeMillis() - this.a.Q) + y4bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        bua buaVar = this.b;
        removeCallbacks(buaVar);
        postDelayed(buaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
