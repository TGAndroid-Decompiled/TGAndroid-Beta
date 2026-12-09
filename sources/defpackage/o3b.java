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
public class o3b extends View implements fwb {
    public n3b a;
    public final fsa b;
    public int c;
    public xx9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public o3b(Context context) {
        super(context);
        int i;
        if (bna.o() == 2) {
            i = 200;
        } else if (bna.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new fsa(this, (byte) 2);
        this.e = true;
        this.a = new n3b(i);
        a();
    }

    public void a() {
        n3b n3bVar = this.a;
        n3bVar.N = 100;
        n3bVar.L = true;
        n3bVar.G = true;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.r = (byte) 4;
        n3bVar.w = 0.98f;
        n3bVar.v = 0.98f;
        n3bVar.u = 0.98f;
        n3bVar.c();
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
        y8a y8aVar = new y8a(this, (byte) 17);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(y8aVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(y8aVar);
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
        xx9 xx9Var = new xx9(this, (byte) 9);
        this.d = xx9Var;
        be6.a(xx9Var);
        boolean e = be6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        xx9 xx9Var = this.d;
        if (xx9Var != null && (hashSet = be6.n) != null) {
            hashSet.remove(xx9Var);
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
        n3b n3bVar = this.a;
        if (z == n3bVar.g) {
            return;
        }
        n3bVar.g = z;
        if (z) {
            n3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            m3b m3bVar = (m3b) this.a.n.get(i);
            m3bVar.a = (System.currentTimeMillis() - this.a.Q) + m3bVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        fsa fsaVar = this.b;
        removeCallbacks(fsaVar);
        postDelayed(fsaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
