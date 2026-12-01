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
public class e0b extends View implements xsb {
    public d0b a;
    public final apa b;
    public int c;
    public lm9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public e0b(Context context) {
        super(context);
        int i;
        if (wja.o() == 2) {
            i = 200;
        } else if (wja.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new apa(this, (byte) 3);
        this.e = true;
        this.a = new d0b(i);
        a();
    }

    public void a() {
        d0b d0bVar = this.a;
        d0bVar.N = 100;
        d0bVar.L = true;
        d0bVar.G = true;
        d0bVar.J = true;
        d0bVar.H = true;
        d0bVar.r = (byte) 4;
        d0bVar.w = 0.98f;
        d0bVar.v = 0.98f;
        d0bVar.u = 0.98f;
        d0bVar.c();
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
        nia niaVar = new nia(this, (byte) 9);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(niaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(niaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return gl.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lm9 lm9Var = new lm9(this, (byte) 9);
        this.d = lm9Var;
        mb6.a(lm9Var);
        boolean e = mb6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        lm9 lm9Var = this.d;
        if (lm9Var != null && (hashSet = mb6.n) != null) {
            hashSet.remove(lm9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - gl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - gl.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, gl.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), gl.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-gl.M(15.0f), -gl.M(15.0f), gl.M(15.0f) + getMeasuredWidth(), gl.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        d0b d0bVar = this.a;
        if (z == d0bVar.g) {
            return;
        }
        d0bVar.g = z;
        if (z) {
            d0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            c0b c0bVar = (c0b) this.a.n.get(i);
            c0bVar.a = (System.currentTimeMillis() - this.a.Q) + c0bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        apa apaVar = this.b;
        removeCallbacks(apaVar);
        postDelayed(apaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
