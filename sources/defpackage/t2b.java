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
public class t2b extends View implements kvb {
    public s2b a;
    public final jra b;
    public int c;
    public ax9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public t2b(Context context) {
        super(context);
        int i;
        if (fma.o() == 2) {
            i = 200;
        } else if (fma.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new jra(this, (byte) 2);
        this.e = true;
        this.a = new s2b(i);
        a();
    }

    public void a() {
        s2b s2bVar = this.a;
        s2bVar.N = 100;
        s2bVar.L = true;
        s2bVar.G = true;
        s2bVar.J = true;
        s2bVar.H = true;
        s2bVar.r = (byte) 4;
        s2bVar.w = 0.98f;
        s2bVar.v = 0.98f;
        s2bVar.u = 0.98f;
        s2bVar.c();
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
        dba dbaVar = new dba(this, (byte) 13);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(dbaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(dbaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return ul.M(140.0f);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax9 ax9Var = new ax9(this, (byte) 8);
        this.d = ax9Var;
        wc6.a(ax9Var);
        boolean e = wc6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        ax9 ax9Var = this.d;
        if (ax9Var != null && (hashSet = wc6.n) != null) {
            hashSet.remove(ax9Var);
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
                this.n.postTranslate(0.0f, (getHeight() + 1) - ul.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - ul.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, ul.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), ul.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), ul.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-ul.M(15.0f), -ul.M(15.0f), ul.M(15.0f) + getMeasuredWidth(), ul.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        s2b s2bVar = this.a;
        if (z == s2bVar.g) {
            return;
        }
        s2bVar.g = z;
        if (z) {
            s2bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            r2b r2bVar = (r2b) this.a.n.get(i);
            r2bVar.a = (System.currentTimeMillis() - this.a.Q) + r2bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        jra jraVar = this.b;
        removeCallbacks(jraVar);
        postDelayed(jraVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
