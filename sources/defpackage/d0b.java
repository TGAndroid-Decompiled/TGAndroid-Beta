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
public class d0b extends View implements vsb {
    public c0b a;
    public final zoa b;
    public int c;
    public km9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public d0b(Context context) {
        super(context);
        int i;
        if (vja.o() == 2) {
            i = 200;
        } else if (vja.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new zoa(this, (byte) 3);
        this.e = true;
        this.a = new c0b(i);
        a();
    }

    public void a() {
        c0b c0bVar = this.a;
        c0bVar.N = 100;
        c0bVar.L = true;
        c0bVar.G = true;
        c0bVar.J = true;
        c0bVar.H = true;
        c0bVar.r = (byte) 4;
        c0bVar.w = 0.98f;
        c0bVar.v = 0.98f;
        c0bVar.u = 0.98f;
        c0bVar.c();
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
        mia miaVar = new mia(this, (byte) 9);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(miaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(miaVar);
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
        km9 km9Var = new km9(this, (byte) 9);
        this.d = km9Var;
        mb6.a(km9Var);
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
        km9 km9Var = this.d;
        if (km9Var != null && (hashSet = mb6.n) != null) {
            hashSet.remove(km9Var);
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
        c0b c0bVar = this.a;
        if (z == c0bVar.g) {
            return;
        }
        c0bVar.g = z;
        if (z) {
            c0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            b0b b0bVar = (b0b) this.a.n.get(i);
            b0bVar.a = (System.currentTimeMillis() - this.a.Q) + b0bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        zoa zoaVar = this.b;
        removeCallbacks(zoaVar);
        postDelayed(zoaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
