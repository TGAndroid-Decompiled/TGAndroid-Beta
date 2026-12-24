package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class nrb extends FrameLayout implements tw7, h0c {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public mcb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public gn S;
    public gn T;
    public gn U;
    public gn V;
    public py3 W;
    public final int a;
    public float a0;
    public final k0c b;
    public Integer b0;
    public lrb c;
    public Integer c0;
    public lnb d;
    public float d0;
    public krb e;
    public gn e0;
    public o82 f;
    public gn f0;
    public gn g0;
    public int h;
    public int n;
    public jrb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public nrb(Context context, int i, ps1 ps1Var, k0c k0cVar) {
        super(context);
        this.h = 0;
        this.n = bm.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ps1Var;
        this.b = k0cVar;
        postDelayed(new kx0(i, (byte) 15), 260L);
    }

    public dz2 getPreviewDelegate() {
        jrb jrbVar = this.r;
        if (jrbVar == null) {
            jrb jrbVar2 = new jrb(this);
            this.r = jrbVar2;
            return jrbVar2;
        }
        return jrbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            lnb lnbVar = new lnb((byte) 1, getContext(), this);
            this.d = lnbVar;
            a73 a73Var = a73.h;
            this.S = new gn(lnbVar, 120L, 350L, a73Var);
            this.T = new gn(this.d, 150L, 600L, a73Var);
            new OvershootInterpolator(0.4f);
            this.U = new gn(300L, this.d, a73Var);
            this.V = new gn(300L, this.d, a73Var);
            this.e0 = new gn(200L, this.d, a73Var);
            this.f0 = new gn(350L, this.d, a73Var);
            this.g0 = new gn(350L, this.d, a73Var);
            krb krbVar = new krb(this, getContext());
            this.e = krbVar;
            o82 o82Var = new o82(this, this, (byte) 15);
            this.f = o82Var;
            krbVar.setAdapter(o82Var);
            getContext();
            cc6 cc6Var = new cc6();
            cc6Var.i1(0);
            this.e.setLayoutManager(cc6Var);
            qe3 qe3Var = new qe3();
            qe3Var.n(45L);
            qe3Var.o = a73Var;
            this.e.setItemAnimator(qe3Var);
            r1c.J(this.e, p0c.c6, this.b);
            krb krbVar2 = this.e;
            fe9 fe9Var = new fe9(this, (byte) 19);
            krbVar2.setOnItemClickListener(fe9Var);
            this.e.setOnTouchListener(new h8(this, fe9Var, (byte) 8));
            this.d.addView(this.e, o6f.c(52.0f, -1));
            addView(this.d, o6f.a(-1.0f, 66.66f, 80));
            lrb lrbVar = this.c;
            if (lrbVar != null) {
                lrbVar.d(new fn6(this, (byte) 18));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        int size;
        boolean z2;
        int M;
        float f3;
        float M2;
        ArrayList arrayList;
        lrb lrbVar = this.c;
        if (lrbVar != null && lrbVar.getEditField() != null) {
            py3 py3Var = this.W;
            if (py3Var != null && py3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                py3 py3Var2 = this.W;
                this.d0 = x + py3Var2.n;
                this.a0 = py3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + bm.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = gnVar.f(false, f);
        gn gnVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f5 = gnVar2.f(false, f2);
        float f6 = this.e0.f(false, this.d0);
        if (f4 <= 0.0f && f5 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.P.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        float y = nu9.y(44.0f, size, left2);
        gn gnVar3 = this.g0;
        float f7 = gnVar3.c;
        if (f7 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f8 = y - left;
        if (f8 > 0.0f) {
            f7 = gnVar3.f(z2, f8);
        }
        float f9 = this.f0.f(z2, (left + y) / 2.0f);
        lrb lrbVar2 = this.c;
        if (lrbVar2 != null && lrbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f10 = f7 / 4.0f;
        float f11 = f7 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f10, Math.min(f11, bm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((f6 - Math.max(f10, Math.min(f11, bm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f9 - f11) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = bm.M(6.66f);
        }
        float f12 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + f9 + f11 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = bm.M(6.66f);
        }
        float f13 = translationY2 - i;
        float min2 = Math.min(bm.M(9.0f), f11) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = bm.P;
            f3 = 6.66f;
            float f14 = f13 - min2;
            float f15 = translationX + min2;
            rectF.set(translationX, f14, f15, f13);
            this.P.arcTo(rectF, 90.0f, 90.0f);
            float f16 = f12 + min2;
            rectF.set(translationX, f12, f15, f16);
            this.P.arcTo(rectF, -180.0f, 90.0f);
            float f17 = min - min2;
            rectF.set(f17, f12, min, f16);
            this.P.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f17, f14, min, f13);
            this.P.arcTo(rectF, 0.0f, 90.0f);
            this.P.lineTo(bm.M(8.66f) + f6, f13);
            this.P.lineTo(f6, bm.M(6.66f) + f13);
            this.P.lineTo(f6 - bm.M(8.66f), f13);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = bm.P;
                float f18 = min - min2;
                float f19 = f12 + min2;
                rectF2.set(f18, f12, min, f19);
                this.P.arcTo(rectF2, -90.0f, 90.0f);
                float f20 = f13 - min2;
                rectF2.set(f18, f20, min, f13);
                this.P.arcTo(rectF2, 0.0f, 90.0f);
                float f21 = min2 + translationX;
                rectF2.set(translationX, f20, f21, f13);
                this.P.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, f12, f21, f19);
                this.P.arcTo(rectF2, -180.0f, 90.0f);
                this.P.lineTo(f6 - bm.M(8.66f), f12);
                this.P.lineTo(f6, f12 - bm.M(6.66f));
                this.P.lineTo(bm.M(8.66f) + f6, f12);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(bm.M(2.0f)));
            this.R.setShadowLayer(bm.M(4.33f), 0.0f, bm.M(0.33333334f), 855638016);
            this.R.setColor(p0c.u0(p0c.nf, this.b));
        }
        if (f4 < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = bm.M(f3) + f13;
            } else {
                M2 = f12 - bm.M(f3);
            }
            double d = f6 - translationX;
            double d2 = M2 - f12;
            double d3 = f6 - min;
            double d4 = M2 - f13;
            this.Q.addCircle(f6, M2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * f4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * f4), 31);
        }
        canvas.drawPath(this.P, this.R);
        canvas.save();
        canvas.clipPath(this.P);
    }

    public int d() {
        return 2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == xw7.q4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        krb krbVar = this.e;
        if (krbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = bm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + krbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
        rectF.offset(this.d.getX(), this.d.getY());
        if (this.s && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.setAction(3);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        mcb mcbVar = this.I;
        if (mcbVar != null) {
            bm.r(mcbVar);
        }
        mcb mcbVar2 = new mcb(this, (byte) 24);
        this.I = mcbVar2;
        bm.h3(mcbVar2, 16L);
    }

    public final void f() {
        mcb mcbVar = this.I;
        if (mcbVar != null) {
            bm.r(mcbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        lnb lnbVar = this.d;
        if (lnbVar != null) {
            lnbVar.invalidate();
        }
    }

    public final boolean g(fe9 fe9Var, MotionEvent motionEvent) {
        return fz2.e().i(motionEvent, this.e, fe9Var, getPreviewDelegate(), this.b);
    }

    public lrb getDelegate() {
        return this.c;
    }

    public int getDirection() {
        return this.h;
    }

    @Override
    public final boolean isShown() {
        return this.s;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
        xw7.f(this.a).b(this, xw7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
        xw7.f(this.a).n(this, xw7.M2);
    }

    public void setDelegate(lrb lrbVar) {
        this.c = lrbVar;
    }

    public void setDirection(int i) {
        if (this.h != i) {
            this.h = i;
            requestLayout();
        }
    }

    public void setHorizontalPadding(int i) {
        this.n = i;
    }

    @Override
    public final void updateColors() {
        Paint paint = this.R;
        k0c k0cVar = this.b;
        if (paint != null) {
            paint.setColor(p0c.u0(p0c.nf, k0cVar));
        }
        int u0 = p0c.u0(p0c.nf, k0cVar);
        if (this.G == null || this.H != u0) {
            this.H = u0;
            this.G = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = p0c.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                p0c.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = p0c.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                p0c.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        lnb lnbVar = this.d;
        if (lnbVar != null) {
            lnbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
