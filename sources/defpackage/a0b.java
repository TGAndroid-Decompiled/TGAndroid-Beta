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
public class a0b extends View implements ssb {
    public zza a;
    public final woa b;
    public int c;
    public hm9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    public a0b(Context context) {
        super(context);
        int i;
        if (sja.o() == 2) {
            i = 200;
        } else if (sja.o() == 1) {
            i = 100;
        } else {
            i = 50;
        }
        this.b = new woa(this, (byte) 3);
        this.e = true;
        this.a = new zza(i);
        a();
    }

    public void a() {
        zza zzaVar = this.a;
        zzaVar.N = 100;
        zzaVar.L = true;
        zzaVar.G = true;
        zzaVar.J = true;
        zzaVar.H = true;
        zzaVar.r = (byte) 4;
        zzaVar.w = 0.98f;
        zzaVar.v = 0.98f;
        zzaVar.u = 0.98f;
        zzaVar.c();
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
        jia jiaVar = new jia(this, (byte) 9);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(jiaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(jiaVar);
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
        hm9 hm9Var = new hm9(this, (byte) 9);
        this.d = hm9Var;
        mb6.a(hm9Var);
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
        hm9 hm9Var = this.d;
        if (hm9Var != null && (hashSet = mb6.n) != null) {
            hashSet.remove(hm9Var);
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
        zza zzaVar = this.a;
        if (z == zzaVar.g) {
            return;
        }
        zzaVar.g = z;
        if (z) {
            zzaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            yza yzaVar = (yza) this.a.n.get(i);
            yzaVar.a = (System.currentTimeMillis() - this.a.Q) + yzaVar.a;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        woa woaVar = this.b;
        removeCallbacks(woaVar);
        postDelayed(woaVar, 150L);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
