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
public class dkb extends FrameLayout implements kr7, xsb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public pbb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public lm S;
    public lm T;
    public lm U;
    public lm V;
    public vw3 W;
    public final int a;
    public float a0;
    public final atb b;
    public Integer b0;
    public bkb c;
    public Integer c0;
    public idb d;
    public float d0;
    public akb e;
    public lm e0;
    public c30 f;
    public lm f0;
    public lm g0;
    public int h;
    public int n;
    public zjb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public dkb(Context context, int i, as1 as1Var, atb atbVar) {
        super(context);
        this.h = 0;
        this.n = gl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = as1Var;
        this.b = atbVar;
        postDelayed(new rw0(i, (byte) 14), 260L);
    }

    public tx2 getPreviewDelegate() {
        zjb zjbVar = this.r;
        if (zjbVar == null) {
            zjb zjbVar2 = new zjb(this);
            this.r = zjbVar2;
            return zjbVar2;
        }
        return zjbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            idb idbVar = new idb((byte) 2, getContext(), this);
            this.d = idbVar;
            q53 q53Var = q53.h;
            this.S = new lm(idbVar, 120L, 350L, q53Var);
            this.T = new lm(this.d, 150L, 600L, q53Var);
            new OvershootInterpolator(0.4f);
            this.U = new lm(300L, this.d, q53Var);
            this.V = new lm(300L, this.d, q53Var);
            this.e0 = new lm(200L, this.d, q53Var);
            this.f0 = new lm(350L, this.d, q53Var);
            this.g0 = new lm(350L, this.d, q53Var);
            akb akbVar = new akb(this, getContext());
            this.e = akbVar;
            c30 c30Var = new c30(this, this, (byte) 16);
            this.f = c30Var;
            akbVar.setAdapter(c30Var);
            getContext();
            a86 a86Var = new a86();
            a86Var.i1(0);
            this.e.setLayoutManager(a86Var);
            fd3 fd3Var = new fd3();
            fd3Var.n(45L);
            fd3Var.o = q53Var;
            this.e.setItemAnimator(fd3Var);
            cub.J(this.e, etb.i6, this.b);
            akb akbVar2 = this.e;
            l89 l89Var = new l89(this, (byte) 18);
            akbVar2.setOnItemClickListener(l89Var);
            this.e.setOnTouchListener(new f8(this, l89Var, (byte) 8));
            this.d.addView(this.e, vxe.c(52.0f, -1));
            addView(this.d, vxe.a(-1.0f, 66.66f, 80));
            bkb bkbVar = this.c;
            if (bkbVar != null) {
                bkbVar.d(new uk6(this, (byte) 16));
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
        bkb bkbVar = this.c;
        if (bkbVar != null && bkbVar.getEditField() != null) {
            vw3 vw3Var = this.W;
            if (vw3Var != null && vw3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                vw3 vw3Var2 = this.W;
                this.d0 = x + vw3Var2.n;
                this.a0 = vw3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + gl.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        lm lmVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = lmVar.e(false, f);
        lm lmVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = lmVar2.e(false, f2);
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
        float y = nm9.y(44.0f, size, left2);
        lm lmVar3 = this.g0;
        float f4 = lmVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = lmVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        bkb bkbVar2 = this.c;
        if (bkbVar2 != null && bkbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + gl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + gl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, gl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, gl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = gl.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = gl.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(gl.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = gl.P;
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
            this.P.lineTo(gl.M(8.66f) + e3, f9);
            this.P.lineTo(e3, gl.M(6.66f) + f9);
            this.P.lineTo(e3 - gl.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = gl.P;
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
                this.P.lineTo(e3 - gl.M(8.66f), f8);
                this.P.lineTo(e3, f8 - gl.M(6.66f));
                this.P.lineTo(gl.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(gl.M(2.0f)));
            this.R.setShadowLayer(gl.M(4.33f), 0.0f, gl.M(0.33333334f), 855638016);
            this.R.setColor(etb.v0(etb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = gl.M(f3) + f9;
            } else {
                M2 = f8 - gl.M(f3);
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
        if (i == or7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == or7.l4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        akb akbVar = this.e;
        if (akbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = gl.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + akbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        pbb pbbVar = this.I;
        if (pbbVar != null) {
            gl.r(pbbVar);
        }
        pbb pbbVar2 = new pbb(this, (byte) 15);
        this.I = pbbVar2;
        gl.e3(pbbVar2, 16L);
    }

    public final void f() {
        pbb pbbVar = this.I;
        if (pbbVar != null) {
            gl.r(pbbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        idb idbVar = this.d;
        if (idbVar != null) {
            idbVar.invalidate();
        }
    }

    public final boolean g(l89 l89Var, MotionEvent motionEvent) {
        return vx2.e().i(motionEvent, this.e, l89Var, getPreviewDelegate(), this.b);
    }

    public bkb getDelegate() {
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
        or7.e().b(this, or7.l4);
        or7.f(this.a).b(this, or7.K2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.l4);
        or7.f(this.a).n(this, or7.K2);
    }

    public void setDelegate(bkb bkbVar) {
        this.c = bkbVar;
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
        atb atbVar = this.b;
        if (paint != null) {
            paint.setColor(etb.v0(etb.tf, atbVar));
        }
        int v0 = etb.v0(etb.tf, atbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = etb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                etb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = etb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                etb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        idb idbVar = this.d;
        if (idbVar != null) {
            idbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
