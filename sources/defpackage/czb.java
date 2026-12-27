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
public class czb extends FrameLayout implements a38, hrd {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public oub L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public go V;
    public go W;
    public final int a;
    public go a0;
    public final krd b;
    public go b0;
    public azb c;
    public m24 c0;
    public asb d;
    public float d0;
    public zyb e;
    public Integer e0;
    public ma2 f;
    public Integer f0;
    public float g0;
    public int h;
    public go h0;
    public go i0;
    public go j0;
    public int n;
    public yyb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public czb(Context context, int i, eu1 eu1Var, krd krdVar) {
        super(context);
        this.h = 0;
        this.n = an.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = eu1Var;
        this.b = krdVar;
        postDelayed(new wy0(i, (byte) 15), 260L);
    }

    public f13 getPreviewDelegate() {
        yyb yybVar = this.r;
        if (yybVar == null) {
            yyb yybVar2 = new yyb(this);
            this.r = yybVar2;
            return yybVar2;
        }
        return yybVar;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            asb asbVar = new asb((byte) 2, getContext(), this);
            this.d = asbVar;
            d93 d93Var = d93.h;
            this.V = new go(asbVar, 120L, 350L, d93Var);
            this.W = new go(this.d, 150L, 600L, d93Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new go(300L, this.d, d93Var);
            this.b0 = new go(300L, this.d, d93Var);
            this.h0 = new go(200L, this.d, d93Var);
            this.i0 = new go(350L, this.d, d93Var);
            this.j0 = new go(350L, this.d, d93Var);
            zyb zybVar = new zyb(this, getContext());
            this.e = zybVar;
            ma2 ma2Var = new ma2(this, this, (byte) 15);
            this.f = ma2Var;
            zybVar.setAdapter(ma2Var);
            getContext();
            xh6 xh6Var = new xh6();
            xh6Var.i1(0);
            this.e.setLayoutManager(xh6Var);
            lh3 lh3Var = new lh3();
            lh3Var.n(45L);
            lh3Var.o = d93Var;
            this.e.setItemAnimator(lh3Var);
            qsd.J(this.e, ord.c6, this.b);
            zyb zybVar2 = this.e;
            ig9 ig9Var = new ig9(this, (byte) 20);
            zybVar2.setOnItemClickListener(ig9Var);
            this.e.setOnTouchListener(new h8(this, ig9Var, (byte) 8));
            this.d.addView(this.e, tzg.c(52.0f, -1));
            addView(this.d, tzg.a(-1.0f, 66.66f, 80));
            azb azbVar = this.c;
            if (azbVar != null) {
                azbVar.c(new is6(this, (byte) 20));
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
        azb azbVar = this.c;
        if (azbVar != null && azbVar.getEditField() != null) {
            m24 m24Var = this.c0;
            if (m24Var != null && m24Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                m24 m24Var2 = this.c0;
                this.g0 = x + m24Var2.n;
                this.d0 = m24Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + an.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        go goVar = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = goVar.f(false, f);
        go goVar2 = this.W;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f5 = goVar2.f(false, f2);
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
        float x2 = de9.x(44.0f, size, left2);
        go goVar3 = this.j0;
        float f7 = goVar3.c;
        if (f7 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f8 = x2 - left;
        if (f8 > 0.0f) {
            f7 = goVar3.f(z2, f8);
        }
        float f9 = this.i0.f(z2, (left + x2) / 2.0f);
        azb azbVar2 = this.c;
        if (azbVar2 != null && azbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + an.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + an.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f10 = f7 / 4.0f;
        float f11 = f7 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f10, Math.min(f11, an.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((f6 - Math.max(f10, Math.min(f11, an.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f9 - f11) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = an.M(6.66f);
        }
        float f12 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + f9 + f11 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = an.M(6.66f);
        }
        float f13 = translationY2 - i;
        float min2 = Math.min(an.M(9.0f), f11) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = an.P;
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
            this.S.lineTo(an.M(8.66f) + f6, f13);
            this.S.lineTo(f6, an.M(6.66f) + f13);
            this.S.lineTo(f6 - an.M(8.66f), f13);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = an.P;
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
                this.S.lineTo(f6 - an.M(8.66f), f12);
                this.S.lineTo(f6, f12 - an.M(6.66f));
                this.S.lineTo(an.M(8.66f) + f6, f12);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(an.M(2.0f)));
            this.U.setShadowLayer(an.M(4.33f), 0.0f, an.M(0.33333334f), 855638016);
            this.U.setColor(ord.u0(ord.nf, this.b));
        }
        if (f4 < 1.0f) {
            this.T.rewind();
            if (this.h == 0) {
                M2 = an.M(f3) + f13;
            } else {
                M2 = f12 - an.M(f3);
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
        if (i == e38.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == e38.r4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zyb zybVar = this.e;
        if (zybVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = an.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + zybVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        oub oubVar = this.L;
        if (oubVar != null) {
            an.r(oubVar);
        }
        oub oubVar2 = new oub(this, (byte) 5);
        this.L = oubVar2;
        an.i3(oubVar2, 16L);
    }

    public final void f() {
        oub oubVar = this.L;
        if (oubVar != null) {
            an.r(oubVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        asb asbVar = this.d;
        if (asbVar != null) {
            asbVar.invalidate();
        }
    }

    public final boolean g(ig9 ig9Var, MotionEvent motionEvent) {
        return h13.e().i(motionEvent, this.e, ig9Var, getPreviewDelegate(), this.b);
    }

    public azb getDelegate() {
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
        e38.e().b(this, e38.r4);
        e38.f(this.a).b(this, e38.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
        e38.f(this.a).n(this, e38.M2);
    }

    public void setDelegate(azb azbVar) {
        this.c = azbVar;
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
        krd krdVar = this.b;
        if (paint != null) {
            paint.setColor(ord.u0(ord.nf, krdVar));
        }
        int u0 = ord.u0(ord.nf, krdVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = ord.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                ord.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = ord.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                ord.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        asb asbVar = this.d;
        if (asbVar != null) {
            asbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
