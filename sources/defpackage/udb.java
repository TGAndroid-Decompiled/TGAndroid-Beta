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
public class udb extends View implements w6c {
    public tdb a;
    public final l2b b;
    public int c;
    public yw9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public udb(Context context) {
        super(context);
        int i;
        if (xwa.o() == 2) {
            i = 200;
        } else if (xwa.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new l2b(this, (byte) 1);
        this.e = true;
        this.a = new tdb(i);
        a();
    }

    public void a() {
        tdb tdbVar = this.a;
        tdbVar.N = 100;
        tdbVar.L = true;
        tdbVar.G = true;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.r = (byte) 4;
        tdbVar.w = 0.98f;
        tdbVar.v = 0.98f;
        tdbVar.u = 0.98f;
        tdbVar.c();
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
        nfa nfaVar = new nfa(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(nfaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(nfaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return cn.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw9 yw9Var = new yw9(this, (byte) 13);
        this.d = yw9Var;
        ml6.a(yw9Var);
        boolean e = ml6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        yw9 yw9Var = this.d;
        if (yw9Var != null && (hashSet = ml6.n) != null) {
            hashSet.remove(yw9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - cn.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - cn.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, cn.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), cn.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), cn.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-cn.M(15.0f), -cn.M(15.0f), cn.M(15.0f) + getMeasuredWidth(), cn.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        tdb tdbVar = this.a;
        if (z == tdbVar.g) {
            return;
        }
        tdbVar.g = z;
        if (z) {
            tdbVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            sdb sdbVar = (sdb) this.a.n.get(i);
            sdbVar.a = (System.currentTimeMillis() - this.a.Q) + sdbVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        l2b l2bVar = this.b;
        removeCallbacks(l2bVar);
        postDelayed(l2bVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
