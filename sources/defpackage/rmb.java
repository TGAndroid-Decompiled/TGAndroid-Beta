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
public class rmb extends FrameLayout implements ut7, kvb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public rcb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public zm S;
    public zm T;
    public zm U;
    public zm V;
    public vx3 W;
    public final int a;
    public float a0;
    public final nvb b;
    public Integer b0;
    public pmb c;
    public Integer c0;
    public zfb d;
    public float d0;
    public omb e;
    public zm e0;
    public v30 f;
    public zm f0;
    public zm g0;
    public int h;
    public int n;
    public nmb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public rmb(Context context, int i, ts1 ts1Var, nvb nvbVar) {
        super(context);
        this.h = 0;
        this.n = ul.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ts1Var;
        this.b = nvbVar;
        postDelayed(new jx0(i, (byte) 15), 260L);
    }

    public ry2 getPreviewDelegate() {
        nmb nmbVar = this.r;
        if (nmbVar == null) {
            nmb nmbVar2 = new nmb(this);
            this.r = nmbVar2;
            return nmbVar2;
        }
        return nmbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            zfb zfbVar = new zfb((byte) 2, getContext(), this);
            this.d = zfbVar;
            n63 n63Var = n63.h;
            this.S = new zm(zfbVar, 120L, 350L, n63Var);
            this.T = new zm(this.d, 150L, 600L, n63Var);
            new OvershootInterpolator(0.4f);
            this.U = new zm(300L, this.d, n63Var);
            this.V = new zm(300L, this.d, n63Var);
            this.e0 = new zm(200L, this.d, n63Var);
            this.f0 = new zm(350L, this.d, n63Var);
            this.g0 = new zm(350L, this.d, n63Var);
            omb ombVar = new omb(this, getContext());
            this.e = ombVar;
            v30 v30Var = new v30(this, this, (byte) 16);
            this.f = v30Var;
            ombVar.setAdapter(v30Var);
            getContext();
            l96 l96Var = new l96();
            l96Var.i1(0);
            this.e.setLayoutManager(l96Var);
            ee3 ee3Var = new ee3();
            ee3Var.n(45L);
            ee3Var.o = n63Var;
            this.e.setItemAnimator(ee3Var);
            qwb.J(this.e, svb.i6, this.b);
            omb ombVar2 = this.e;
            ua9 ua9Var = new ua9(this, (byte) 18);
            ombVar2.setOnItemClickListener(ua9Var);
            this.e.setOnTouchListener(new h8(this, ua9Var, (byte) 8));
            this.d.addView(this.e, n0f.c(52.0f, -1));
            addView(this.d, n0f.a(-1.0f, 66.66f, 80));
            pmb pmbVar = this.c;
            if (pmbVar != null) {
                pmbVar.d(new fm6(this, (byte) 16));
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
        pmb pmbVar = this.c;
        if (pmbVar != null && pmbVar.getEditField() != null) {
            vx3 vx3Var = this.W;
            if (vx3Var != null && vx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                vx3 vx3Var2 = this.W;
                this.d0 = x + vx3Var2.n;
                this.a0 = vx3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + ul.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        zm zmVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = zmVar.e(false, f);
        zm zmVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = zmVar2.e(false, f2);
        float e3 = this.e0.e(false, this.d0);
        if (e <= 0.0f && e2 <= 0.0f && !z) {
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
        float y = to9.y(44.0f, size, left2);
        zm zmVar3 = this.g0;
        float f4 = zmVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = zmVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        pmb pmbVar2 = this.c;
        if (pmbVar2 != null && pmbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ul.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ul.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, ul.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, ul.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = ul.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = ul.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(ul.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = ul.P;
            f3 = 6.66f;
            float f10 = f9 - min2;
            float f11 = translationX + min2;
            rectF.set(translationX, f10, f11, f9);
            this.P.arcTo(rectF, 90.0f, 90.0f);
            float f12 = f8 + min2;
            rectF.set(translationX, f8, f11, f12);
            this.P.arcTo(rectF, -180.0f, 90.0f);
            float f13 = min - min2;
            rectF.set(f13, f8, min, f12);
            this.P.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f13, f10, min, f9);
            this.P.arcTo(rectF, 0.0f, 90.0f);
            this.P.lineTo(ul.M(8.66f) + e3, f9);
            this.P.lineTo(e3, ul.M(6.66f) + f9);
            this.P.lineTo(e3 - ul.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = ul.P;
                float f14 = min - min2;
                float f15 = f8 + min2;
                rectF2.set(f14, f8, min, f15);
                this.P.arcTo(rectF2, -90.0f, 90.0f);
                float f16 = f9 - min2;
                rectF2.set(f14, f16, min, f9);
                this.P.arcTo(rectF2, 0.0f, 90.0f);
                float f17 = min2 + translationX;
                rectF2.set(translationX, f16, f17, f9);
                this.P.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, f8, f17, f15);
                this.P.arcTo(rectF2, -180.0f, 90.0f);
                this.P.lineTo(e3 - ul.M(8.66f), f8);
                this.P.lineTo(e3, f8 - ul.M(6.66f));
                this.P.lineTo(ul.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(ul.M(2.0f)));
            this.R.setShadowLayer(ul.M(4.33f), 0.0f, ul.M(0.33333334f), 855638016);
            this.R.setColor(svb.w0(svb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = ul.M(f3) + f9;
            } else {
                M2 = f8 - ul.M(f3);
            }
            double d = e3 - translationX;
            double d2 = M2 - f8;
            double d3 = e3 - min;
            double d4 = M2 - f9;
            this.Q.addCircle(e3, M2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * e), 31);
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
        if (i == yt7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == yt7.n4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        omb ombVar = this.e;
        if (ombVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = ul.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + ombVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        rcb rcbVar = this.I;
        if (rcbVar != null) {
            ul.r(rcbVar);
        }
        rcb rcbVar2 = new rcb(this, (byte) 19);
        this.I = rcbVar2;
        ul.f3(rcbVar2, 16L);
    }

    public final void f() {
        rcb rcbVar = this.I;
        if (rcbVar != null) {
            ul.r(rcbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        zfb zfbVar = this.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
    }

    public final boolean g(ua9 ua9Var, MotionEvent motionEvent) {
        return ty2.e().i(motionEvent, this.e, ua9Var, getPreviewDelegate(), this.b);
    }

    public pmb getDelegate() {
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
        yt7.e().b(this, yt7.n4);
        yt7.f(this.a).b(this, yt7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
        yt7.f(this.a).n(this, yt7.M2);
    }

    public void setDelegate(pmb pmbVar) {
        this.c = pmbVar;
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
        nvb nvbVar = this.b;
        if (paint != null) {
            paint.setColor(svb.w0(svb.tf, nvbVar));
        }
        int w0 = svb.w0(svb.tf, nvbVar);
        if (this.G == null || this.H != w0) {
            this.H = w0;
            this.G = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = svb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                svb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = svb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                svb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        zfb zfbVar = this.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
