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
public class fpb extends FrameLayout implements ov7, xxb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public y8b I;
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
    public oy3 W;
    public final int a;
    public float a0;
    public final ayb b;
    public Integer b0;
    public dpb c;
    public Integer c0;
    public lib d;
    public float d0;
    public cpb e;
    public gn e0;
    public t82 f;
    public gn f0;
    public gn g0;
    public int h;
    public int n;
    public bpb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public fpb(Context context, int i, ws1 ws1Var, ayb aybVar) {
        super(context);
        this.h = 0;
        this.n = bm.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ws1Var;
        this.b = aybVar;
        postDelayed(new ox0(i, (byte) 15), 260L);
    }

    public gz2 getPreviewDelegate() {
        bpb bpbVar = this.r;
        if (bpbVar == null) {
            bpb bpbVar2 = new bpb(this);
            this.r = bpbVar2;
            return bpbVar2;
        }
        return bpbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            lib libVar = new lib((byte) 2, getContext(), this);
            this.d = libVar;
            f73 f73Var = f73.h;
            this.S = new gn(libVar, 120L, 350L, f73Var);
            this.T = new gn(this.d, 150L, 600L, f73Var);
            new OvershootInterpolator(0.4f);
            this.U = new gn(300L, this.d, f73Var);
            this.V = new gn(300L, this.d, f73Var);
            this.e0 = new gn(200L, this.d, f73Var);
            this.f0 = new gn(350L, this.d, f73Var);
            this.g0 = new gn(350L, this.d, f73Var);
            cpb cpbVar = new cpb(this, getContext());
            this.e = cpbVar;
            t82 t82Var = new t82(this, this, (byte) 15);
            this.f = t82Var;
            cpbVar.setAdapter(t82Var);
            getContext();
            ob6 ob6Var = new ob6();
            ob6Var.i1(0);
            this.e.setLayoutManager(ob6Var);
            ve3 ve3Var = new ve3();
            ve3Var.n(45L);
            ve3Var.o = f73Var;
            this.e.setItemAnimator(ve3Var);
            gzb.J(this.e, eyb.c6, this.b);
            cpb cpbVar2 = this.e;
            hc9 hc9Var = new hc9(this, (byte) 19);
            cpbVar2.setOnItemClickListener(hc9Var);
            this.e.setOnTouchListener(new h8(this, hc9Var, (byte) 8));
            this.d.addView(this.e, j3f.c(52.0f, -1));
            addView(this.d, j3f.a(-1.0f, 66.66f, 80));
            dpb dpbVar = this.c;
            if (dpbVar != null) {
                dpbVar.d(new qm6(this, (byte) 18));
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
        dpb dpbVar = this.c;
        if (dpbVar != null && dpbVar.getEditField() != null) {
            oy3 oy3Var = this.W;
            if (oy3Var != null && oy3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                oy3 oy3Var2 = this.W;
                this.d0 = x + oy3Var2.n;
                this.a0 = oy3Var2.r;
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
        float e = gnVar.e(false, f);
        gn gnVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = gnVar2.e(false, f2);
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
        float x2 = qs9.x(44.0f, size, left2);
        gn gnVar3 = this.g0;
        float f4 = gnVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = x2 - left;
        if (f5 > 0.0f) {
            f4 = gnVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + x2) / 2.0f);
        dpb dpbVar2 = this.c;
        if (dpbVar2 != null && dpbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, bm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, bm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = bm.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = bm.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(bm.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = bm.P;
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
            this.P.lineTo(bm.M(8.66f) + e3, f9);
            this.P.lineTo(e3, bm.M(6.66f) + f9);
            this.P.lineTo(e3 - bm.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = bm.P;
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
                this.P.lineTo(e3 - bm.M(8.66f), f8);
                this.P.lineTo(e3, f8 - bm.M(6.66f));
                this.P.lineTo(bm.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(bm.M(2.0f)));
            this.R.setShadowLayer(bm.M(4.33f), 0.0f, bm.M(0.33333334f), 855638016);
            this.R.setColor(eyb.u0(eyb.nf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = bm.M(f3) + f9;
            } else {
                M2 = f8 - bm.M(f3);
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
        if (i == sv7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == sv7.n4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cpb cpbVar = this.e;
        if (cpbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = bm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + cpbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        y8b y8bVar = this.I;
        if (y8bVar != null) {
            bm.r(y8bVar);
        }
        y8b y8bVar2 = new y8b(this, (byte) 26);
        this.I = y8bVar2;
        bm.g3(y8bVar2, 16L);
    }

    public final void f() {
        y8b y8bVar = this.I;
        if (y8bVar != null) {
            bm.r(y8bVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        lib libVar = this.d;
        if (libVar != null) {
            libVar.invalidate();
        }
    }

    public final boolean g(hc9 hc9Var, MotionEvent motionEvent) {
        return iz2.e().i(motionEvent, this.e, hc9Var, getPreviewDelegate(), this.b);
    }

    public dpb getDelegate() {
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
        sv7.e().b(this, sv7.n4);
        sv7.f(this.a).b(this, sv7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.e().n(this, sv7.n4);
        sv7.f(this.a).n(this, sv7.M2);
    }

    public void setDelegate(dpb dpbVar) {
        this.c = dpbVar;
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
        ayb aybVar = this.b;
        if (paint != null) {
            paint.setColor(eyb.u0(eyb.nf, aybVar));
        }
        int u0 = eyb.u0(eyb.nf, aybVar);
        if (this.G == null || this.H != u0) {
            this.H = u0;
            this.G = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = eyb.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                eyb.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = eyb.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                eyb.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        lib libVar = this.d;
        if (libVar != null) {
            libVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
