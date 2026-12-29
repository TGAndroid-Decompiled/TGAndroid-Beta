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
public class c5b extends View implements rle {
    public b5b a;
    public final oca b;
    public int c;
    public fq9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public c5b(Context context) {
        super(context);
        int i;
        if (apa.o() == 2) {
            i = 200;
        } else if (apa.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new oca(this, (byte) 5);
        this.e = true;
        this.a = new b5b(i);
        a();
    }

    public void a() {
        b5b b5bVar = this.a;
        b5bVar.N = 100;
        b5bVar.L = true;
        b5bVar.G = true;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.r = (byte) 4;
        b5bVar.w = 0.98f;
        b5bVar.v = 0.98f;
        b5bVar.u = 0.98f;
        b5bVar.c();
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
        f8a f8aVar = new f8a(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(f8aVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(f8aVar);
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
        fq9 fq9Var = new fq9(this, (byte) 13);
        this.d = fq9Var;
        tuh.a(fq9Var);
        boolean e = tuh.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        fq9 fq9Var = this.d;
        if (fq9Var != null && (hashSet = tuh.n) != null) {
            hashSet.remove(fq9Var);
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
        b5b b5bVar = this.a;
        if (z == b5bVar.g) {
            return;
        }
        b5bVar.g = z;
        if (z) {
            b5bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            a5b a5bVar = (a5b) this.a.n.get(i);
            a5bVar.a = (System.currentTimeMillis() - this.a.Q) + a5bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        oca ocaVar = this.b;
        removeCallbacks(ocaVar);
        postDelayed(ocaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
