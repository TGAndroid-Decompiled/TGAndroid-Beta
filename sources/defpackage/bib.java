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
public class bib extends FrameLayout implements ss7, tue {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public ocb L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public un V;
    public un W;
    public final int a;
    public un a0;
    public final wue b;
    public un b0;
    public zhb c;
    public tx3 c0;
    public kna d;
    public float d0;
    public q14 e;
    public Integer e0;
    public qma f;
    public Integer f0;
    public float g0;
    public int h;
    public un h0;
    public un i0;
    public un j0;
    public int n;
    public xhb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public bib(Context context, int i, xr1 xr1Var, wue wueVar) {
        super(context);
        this.h = 0;
        this.n = pm.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = xr1Var;
        this.b = wueVar;
        postDelayed(new lx0(i, (byte) 15), 260L);
    }

    public static xw2 a(bib bibVar) {
        return bibVar.getPreviewDelegate();
    }

    public xw2 getPreviewDelegate() {
        xhb xhbVar = this.r;
        if (xhbVar == null) {
            xhb xhbVar2 = new xhb(this);
            this.r = xhbVar2;
            return xhbVar2;
        }
        return xhbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            kna knaVar = new kna((byte) 8, getContext(), this);
            this.d = knaVar;
            t43 t43Var = t43.h;
            this.V = new un(knaVar, 120L, 350L, t43Var);
            this.W = new un(this.d, 150L, 600L, t43Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new un(300L, this.d, t43Var);
            this.b0 = new un(300L, this.d, t43Var);
            this.h0 = new un(200L, this.d, t43Var);
            this.i0 = new un(350L, this.d, t43Var);
            this.j0 = new un(350L, this.d, t43Var);
            q14 q14Var = new q14(this, getContext(), (byte) 2);
            this.e = q14Var;
            qma qmaVar = new qma(this, this, (byte) 2);
            this.f = qmaVar;
            q14Var.setAdapter(qmaVar);
            getContext();
            l86 l86Var = new l86();
            l86Var.i1(0);
            this.e.setLayoutManager(l86Var);
            ad3 ad3Var = new ad3();
            ad3Var.n(45L);
            ad3Var.o = t43Var;
            this.e.setItemAnimator(ad3Var);
            bwe.J(this.e, ave.c6, this.b);
            q14 q14Var2 = this.e;
            t39 t39Var = new t39(this, (byte) 20);
            q14Var2.setOnItemClickListener(t39Var);
            this.e.setOnTouchListener(new h8(this, t39Var, (byte) 8));
            this.d.addView(this.e, g2i.c(52.0f, -1));
            addView(this.d, g2i.a(-1.0f, 66.66f, 80));
            zhb zhbVar = this.c;
            if (zhbVar != null) {
                zhbVar.c(new yhb(this, (byte) 0));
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
        zhb zhbVar = this.c;
        if (zhbVar != null && zhbVar.getEditField() != null) {
            tx3 tx3Var = this.c0;
            if (tx3Var != null && tx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                tx3 tx3Var2 = this.c0;
                this.g0 = x + tx3Var2.n;
                this.d0 = tx3Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + pm.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        un unVar = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = unVar.f(false, f);
        un unVar2 = this.W;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f5 = unVar2.f(false, f2);
        float f6 = this.h0.f(false, this.g0);
        if (f4 <= 0.0f && f5 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.S.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        float x2 = dd8.x(44.0f, size, left2);
        un unVar3 = this.j0;
        float f7 = unVar3.c;
        if (f7 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f8 = x2 - left;
        if (f8 > 0.0f) {
            f7 = unVar3.f(z2, f8);
        }
        float f9 = this.i0.f(z2, (left + x2) / 2.0f);
        zhb zhbVar2 = this.c;
        if (zhbVar2 != null && zhbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + pm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + pm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f10 = f7 / 4.0f;
        float f11 = f7 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f10, Math.min(f11, pm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((f6 - Math.max(f10, Math.min(f11, pm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f9 - f11) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = pm.M(6.66f);
        }
        float f12 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + f9 + f11 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = pm.M(6.66f);
        }
        float f13 = translationY2 - i;
        float min2 = Math.min(pm.M(9.0f), f11) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = pm.P;
            f3 = 6.66f;
            float f14 = f13 - min2;
            float f15 = translationX + min2;
            rectF.set(translationX, f14, f15, f13);
            this.S.arcTo(rectF, 90.0f, 90.0f);
            float f16 = f12 + min2;
            rectF.set(translationX, f12, f15, f16);
            this.S.arcTo(rectF, -180.0f, 90.0f);
            float f17 = min - min2;
            rectF.set(f17, f12, min, f16);
            this.S.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f17, f14, min, f13);
            this.S.arcTo(rectF, 0.0f, 90.0f);
            this.S.lineTo(pm.M(8.66f) + f6, f13);
            this.S.lineTo(f6, pm.M(6.66f) + f13);
            this.S.lineTo(f6 - pm.M(8.66f), f13);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = pm.P;
                float f18 = min - min2;
                float f19 = f12 + min2;
                rectF2.set(f18, f12, min, f19);
                this.S.arcTo(rectF2, -90.0f, 90.0f);
                float f20 = f13 - min2;
                rectF2.set(f18, f20, min, f13);
                this.S.arcTo(rectF2, 0.0f, 90.0f);
                float f21 = min2 + translationX;
                rectF2.set(translationX, f20, f21, f13);
                this.S.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, f12, f21, f19);
                this.S.arcTo(rectF2, -180.0f, 90.0f);
                this.S.lineTo(f6 - pm.M(8.66f), f12);
                this.S.lineTo(f6, f12 - pm.M(6.66f));
                this.S.lineTo(pm.M(8.66f) + f6, f12);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(pm.M(2.0f)));
            this.U.setShadowLayer(pm.M(4.33f), 0.0f, pm.M(0.33333334f), 855638016);
            this.U.setColor(ave.u0(ave.nf, this.b));
        }
        if (f4 < 1.0f) {
            this.T.rewind();
            if (this.h == 0) {
                M2 = pm.M(f3) + f13;
            } else {
                M2 = f12 - pm.M(f3);
            }
            double d = f6 - translationX;
            double d2 = M2 - f12;
            double d3 = f6 - min;
            double d4 = M2 - f13;
            this.T.addCircle(f6, M2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * f4, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.T);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * f4), 31);
        }
        canvas.drawPath(this.S, this.U);
        canvas.save();
        canvas.clipPath(this.S);
    }

    public int d() {
        return 2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == ws7.r4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        q14 q14Var = this.e;
        if (q14Var == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = pm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + q14Var.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        ocb ocbVar = this.L;
        if (ocbVar != null) {
            pm.r(ocbVar);
        }
        ocb ocbVar2 = new ocb(this, (byte) 7);
        this.L = ocbVar2;
        pm.i3(ocbVar2, 16L);
    }

    public final void f() {
        ocb ocbVar = this.L;
        if (ocbVar != null) {
            pm.r(ocbVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        kna knaVar = this.d;
        if (knaVar != null) {
            knaVar.invalidate();
        }
    }

    public final boolean g(t39 t39Var, MotionEvent motionEvent) {
        return zw2.e().i(motionEvent, this.e, t39Var, getPreviewDelegate(), this.b);
    }

    public zhb getDelegate() {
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
        ws7.e().b(this, ws7.r4);
        ws7.f(this.a).b(this, ws7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        ws7.f(this.a).n(this, ws7.M2);
    }

    public void setDelegate(zhb zhbVar) {
        this.c = zhbVar;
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
        Paint paint = this.U;
        wue wueVar = this.b;
        if (paint != null) {
            paint.setColor(ave.u0(ave.nf, wueVar));
        }
        int u0 = ave.u0(ave.nf, wueVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = ave.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                ave.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = ave.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                ave.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        kna knaVar = this.d;
        if (knaVar != null) {
            knaVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
