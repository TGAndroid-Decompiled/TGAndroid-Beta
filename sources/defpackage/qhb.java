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
public class qhb extends FrameLayout implements ap7, hqb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public ibb I;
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
    public vv3 W;
    public final int a;
    public float a0;
    public final kqb b;
    public Integer b0;
    public ohb c;
    public Integer c0;
    public wab d;
    public float d0;
    public nhb e;
    public lm e0;
    public s20 f;
    public lm f0;
    public lm g0;
    public int h;
    public int n;
    public mhb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public qhb(Context context, int i, pr1 pr1Var, kqb kqbVar) {
        super(context);
        this.h = 0;
        this.n = gl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = pr1Var;
        this.b = kqbVar;
        postDelayed(new gw0(i, (byte) 17), 260L);
    }

    public yw2 getPreviewDelegate() {
        mhb mhbVar = this.r;
        if (mhbVar == null) {
            mhb mhbVar2 = new mhb(this);
            this.r = mhbVar2;
            return mhbVar2;
        }
        return mhbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            wab wabVar = new wab((byte) 2, getContext(), this);
            this.d = wabVar;
            t43 t43Var = t43.h;
            this.S = new lm(wabVar, 120L, 350L, t43Var);
            this.T = new lm(this.d, 150L, 600L, t43Var);
            new OvershootInterpolator(0.4f);
            this.U = new lm(300L, this.d, t43Var);
            this.V = new lm(300L, this.d, t43Var);
            this.e0 = new lm(200L, this.d, t43Var);
            this.f0 = new lm(350L, this.d, t43Var);
            this.g0 = new lm(350L, this.d, t43Var);
            nhb nhbVar = new nhb(this, getContext());
            this.e = nhbVar;
            s20 s20Var = new s20(this, this, (byte) 16);
            this.f = s20Var;
            nhbVar.setAdapter(s20Var);
            getContext();
            a66 a66Var = new a66();
            a66Var.i1(0);
            this.e.setLayoutManager(a66Var);
            ic3 ic3Var = new ic3();
            ic3Var.n(45L);
            ic3Var.o = t43Var;
            this.e.setItemAnimator(ic3Var);
            nrb.J(this.e, pqb.i6, this.b);
            nhb nhbVar2 = this.e;
            b69 b69Var = new b69(this, (byte) 18);
            nhbVar2.setOnItemClickListener(b69Var);
            this.e.setOnTouchListener(new f8(this, b69Var, (byte) 8));
            this.d.addView(this.e, que.c(52.0f, -1));
            addView(this.d, que.a(-1.0f, 66.66f, 80));
            ohb ohbVar = this.c;
            if (ohbVar != null) {
                ohbVar.d(new si6(this, (byte) 16));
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
        ohb ohbVar = this.c;
        if (ohbVar != null && ohbVar.getEditField() != null) {
            vv3 vv3Var = this.W;
            if (vv3Var != null && vv3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                vv3 vv3Var2 = this.W;
                this.d0 = x + vv3Var2.n;
                this.a0 = vv3Var2.r;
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
        float y = ck9.y(44.0f, size, left2);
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
        ohb ohbVar2 = this.c;
        if (ohbVar2 != null && ohbVar2.getEditField() != null) {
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
            this.R.setColor(pqb.v0(pqb.tf, this.b));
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
        if (i == ep7.L2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == ep7.l4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nhb nhbVar = this.e;
        if (nhbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = gl.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + nhbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        ibb ibbVar = this.I;
        if (ibbVar != null) {
            gl.r(ibbVar);
        }
        ibb ibbVar2 = new ibb(this, (byte) 10);
        this.I = ibbVar2;
        gl.e3(ibbVar2, 16L);
    }

    public final void f() {
        ibb ibbVar = this.I;
        if (ibbVar != null) {
            gl.r(ibbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        wab wabVar = this.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
    }

    public final boolean g(b69 b69Var, MotionEvent motionEvent) {
        return ax2.e().i(motionEvent, this.e, b69Var, getPreviewDelegate(), this.b);
    }

    public ohb getDelegate() {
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
        ep7.e().b(this, ep7.l4);
        ep7.f(this.a).b(this, ep7.L2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        ep7.f(this.a).n(this, ep7.L2);
    }

    public void setDelegate(ohb ohbVar) {
        this.c = ohbVar;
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
        kqb kqbVar = this.b;
        if (paint != null) {
            paint.setColor(pqb.v0(pqb.tf, kqbVar));
        }
        int v0 = pqb.v0(pqb.tf, kqbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = pqb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                pqb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = pqb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                pqb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        wab wabVar = this.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
