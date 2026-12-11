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
public class k3b extends View implements bwb {
    public j3b a;
    public final osa b;
    public int c;
    public ox9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public k3b(Context context) {
        super(context);
        int i;
        if (uma.o() == 2) {
            i = 200;
        } else if (uma.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new osa(this, (byte) 1);
        this.e = true;
        this.a = new j3b(i);
        a();
    }

    public void a() {
        j3b j3bVar = this.a;
        j3bVar.N = 100;
        j3bVar.L = true;
        j3bVar.G = true;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.r = (byte) 4;
        j3bVar.w = 0.98f;
        j3bVar.v = 0.98f;
        j3bVar.u = 0.98f;
        j3bVar.c();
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
        oaa oaaVar = new oaa(this, (byte) 15);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(oaaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(oaaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return am.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ox9 ox9Var = new ox9(this, (byte) 9);
        this.d = ox9Var;
        ae6.a(ox9Var);
        boolean e = ae6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        ox9 ox9Var = this.d;
        if (ox9Var != null && (hashSet = ae6.n) != null) {
            hashSet.remove(ox9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - am.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - am.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, am.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), am.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), am.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-am.M(15.0f), -am.M(15.0f), am.M(15.0f) + getMeasuredWidth(), am.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        j3b j3bVar = this.a;
        if (z == j3bVar.g) {
            return;
        }
        j3bVar.g = z;
        if (z) {
            j3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            i3b i3bVar = (i3b) this.a.n.get(i);
            i3bVar.a = (System.currentTimeMillis() - this.a.Q) + i3bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        osa osaVar = this.b;
        removeCallbacks(osaVar);
        postDelayed(osaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
