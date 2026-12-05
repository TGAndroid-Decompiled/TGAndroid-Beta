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
public class k2b extends View implements evb {
    public j2b a;
    public final wqa b;
    public int c;
    public pw9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public k2b(Context context) {
        super(context);
        int i;
        if (tla.o() == 2) {
            i = 200;
        } else if (tla.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new wqa(this, (byte) 3);
        this.e = true;
        this.a = new j2b(i);
        a();
    }

    public void a() {
        j2b j2bVar = this.a;
        j2bVar.N = 100;
        j2bVar.L = true;
        j2bVar.G = true;
        j2bVar.J = true;
        j2bVar.H = true;
        j2bVar.r = (byte) 4;
        j2bVar.w = 0.98f;
        j2bVar.v = 0.98f;
        j2bVar.u = 0.98f;
        j2bVar.c();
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
        saa saaVar = new saa(this, (byte) 13);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(saaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(saaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return pl.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pw9 pw9Var = new pw9(this, (byte) 8);
        this.d = pw9Var;
        rc6.a(pw9Var);
        boolean e = rc6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        pw9 pw9Var = this.d;
        if (pw9Var != null && (hashSet = rc6.n) != null) {
            hashSet.remove(pw9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - pl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - pl.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, pl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), pl.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), pl.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-pl.M(15.0f), -pl.M(15.0f), pl.M(15.0f) + getMeasuredWidth(), pl.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        j2b j2bVar = this.a;
        if (z == j2bVar.g) {
            return;
        }
        j2bVar.g = z;
        if (z) {
            j2bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            i2b i2bVar = (i2b) this.a.n.get(i);
            i2bVar.a = (System.currentTimeMillis() - this.a.Q) + i2bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        wqa wqaVar = this.b;
        removeCallbacks(wqaVar);
        postDelayed(wqaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
