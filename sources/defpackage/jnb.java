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
public class jnb extends FrameLayout implements nu7, bwb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public lab I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public fn S;
    public fn T;
    public fn U;
    public fn V;
    public xx3 W;
    public final int a;
    public float a0;
    public final ewb b;
    public Integer b0;
    public hnb c;
    public Integer c0;
    public pgb d;
    public float d0;
    public gnb e;
    public fn e0;
    public t82 f;
    public fn f0;
    public fn g0;
    public int h;
    public int n;
    public fnb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public jnb(Context context, int i, ws1 ws1Var, ewb ewbVar) {
        super(context);
        this.h = 0;
        this.n = am.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ws1Var;
        this.b = ewbVar;
        postDelayed(new ox0(i, (byte) 15), 260L);
    }

    public ty2 getPreviewDelegate() {
        fnb fnbVar = this.r;
        if (fnbVar == null) {
            fnb fnbVar2 = new fnb(this);
            this.r = fnbVar2;
            return fnbVar2;
        }
        return fnbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            pgb pgbVar = new pgb((byte) 2, getContext(), this);
            this.d = pgbVar;
            r63 r63Var = r63.h;
            this.S = new fn(pgbVar, 120L, 350L, r63Var);
            this.T = new fn(this.d, 150L, 600L, r63Var);
            new OvershootInterpolator(0.4f);
            this.U = new fn(300L, this.d, r63Var);
            this.V = new fn(300L, this.d, r63Var);
            this.e0 = new fn(200L, this.d, r63Var);
            this.f0 = new fn(350L, this.d, r63Var);
            this.g0 = new fn(350L, this.d, r63Var);
            gnb gnbVar = new gnb(this, getContext());
            this.e = gnbVar;
            t82 t82Var = new t82(this, this, (byte) 15);
            this.f = t82Var;
            gnbVar.setAdapter(t82Var);
            getContext();
            pa6 pa6Var = new pa6();
            pa6Var.i1(0);
            this.e.setLayoutManager(pa6Var);
            he3 he3Var = new he3();
            he3Var.n(45L);
            he3Var.o = r63Var;
            this.e.setItemAnimator(he3Var);
            hxb.J(this.e, jwb.i6, this.b);
            gnb gnbVar2 = this.e;
            cb9 cb9Var = new cb9(this, (byte) 19);
            gnbVar2.setOnItemClickListener(cb9Var);
            this.e.setOnTouchListener(new h8(this, cb9Var, (byte) 8));
            this.d.addView(this.e, b1f.c(52.0f, -1));
            addView(this.d, b1f.a(-1.0f, 66.66f, 80));
            hnb hnbVar = this.c;
            if (hnbVar != null) {
                hnbVar.d(new rl6(this, (byte) 18));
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
        hnb hnbVar = this.c;
        if (hnbVar != null && hnbVar.getEditField() != null) {
            xx3 xx3Var = this.W;
            if (xx3Var != null && xx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                xx3 xx3Var2 = this.W;
                this.d0 = x + xx3Var2.n;
                this.a0 = xx3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + am.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        fn fnVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = fnVar.e(false, f);
        fn fnVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = fnVar2.e(false, f2);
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
        float y = gp9.y(44.0f, size, left2);
        fn fnVar3 = this.g0;
        float f4 = fnVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = fnVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        hnb hnbVar2 = this.c;
        if (hnbVar2 != null && hnbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + am.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + am.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, am.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, am.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = am.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = am.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(am.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = am.P;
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
            this.P.lineTo(am.M(8.66f) + e3, f9);
            this.P.lineTo(e3, am.M(6.66f) + f9);
            this.P.lineTo(e3 - am.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = am.P;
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
                this.P.lineTo(e3 - am.M(8.66f), f8);
                this.P.lineTo(e3, f8 - am.M(6.66f));
                this.P.lineTo(am.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(am.M(2.0f)));
            this.R.setShadowLayer(am.M(4.33f), 0.0f, am.M(0.33333334f), 855638016);
            this.R.setColor(jwb.w0(jwb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = am.M(f3) + f9;
            } else {
                M2 = f8 - am.M(f3);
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
        if (i == ru7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == ru7.n4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gnb gnbVar = this.e;
        if (gnbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = am.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + gnbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        lab labVar = this.I;
        if (labVar != null) {
            am.r(labVar);
        }
        lab labVar2 = new lab(this, (byte) 23);
        this.I = labVar2;
        am.g3(labVar2, 16L);
    }

    public final void f() {
        lab labVar = this.I;
        if (labVar != null) {
            am.r(labVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.invalidate();
        }
    }

    public final boolean g(cb9 cb9Var, MotionEvent motionEvent) {
        return vy2.e().i(motionEvent, this.e, cb9Var, getPreviewDelegate(), this.b);
    }

    public hnb getDelegate() {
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
        ru7.e().b(this, ru7.n4);
        ru7.f(this.a).b(this, ru7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
        ru7.f(this.a).n(this, ru7.M2);
    }

    public void setDelegate(hnb hnbVar) {
        this.c = hnbVar;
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
        ewb ewbVar = this.b;
        if (paint != null) {
            paint.setColor(jwb.w0(jwb.tf, ewbVar));
        }
        int w0 = jwb.w0(jwb.tf, ewbVar);
        if (this.G == null || this.H != w0) {
            this.H = w0;
            this.G = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = jwb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                jwb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = jwb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                jwb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        pgb pgbVar = this.d;
        if (pgbVar != null) {
            pgbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
