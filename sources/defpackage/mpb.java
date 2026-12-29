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
public class mpb extends FrameLayout implements ax7, rle {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public vib L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public sn V;
    public sn W;
    public final int a;
    public sn a0;
    public final ule b;
    public sn b0;
    public kpb c;
    public lz3 c0;
    public c3b d;
    public float d0;
    public k34 e;
    public Integer e0;
    public n82 f;
    public Integer f0;
    public float g0;
    public int h;
    public sn h0;
    public sn i0;
    public sn j0;
    public int n;
    public jpb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public mpb(Context context, int i, ts1 ts1Var, ule uleVar) {
        super(context);
        this.h = 0;
        this.n = nm.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = ts1Var;
        this.b = uleVar;
        postDelayed(new wx0(i, (byte) 15), 260L);
    }

    public static my2 a(mpb mpbVar) {
        return mpbVar.getPreviewDelegate();
    }

    public my2 getPreviewDelegate() {
        jpb jpbVar = this.r;
        if (jpbVar == null) {
            jpb jpbVar2 = new jpb(this);
            this.r = jpbVar2;
            return jpbVar2;
        }
        return jpbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            c3b c3bVar = new c3b((byte) 6, getContext(), this);
            this.d = c3bVar;
            i63 i63Var = i63.h;
            this.V = new sn(c3bVar, 120L, 350L, i63Var);
            this.W = new sn(this.d, 150L, 600L, i63Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new sn(300L, this.d, i63Var);
            this.b0 = new sn(300L, this.d, i63Var);
            this.h0 = new sn(200L, this.d, i63Var);
            this.i0 = new sn(350L, this.d, i63Var);
            this.j0 = new sn(350L, this.d, i63Var);
            k34 k34Var = new k34(this, getContext(), (byte) 2);
            this.e = k34Var;
            n82 n82Var = new n82(this, this, (byte) 26);
            this.f = n82Var;
            k34Var.setAdapter(n82Var);
            getContext();
            xb6 xb6Var = new xb6();
            xb6Var.i1(0);
            this.e.setLayoutManager(xb6Var);
            re3 re3Var = new re3();
            re3Var.n(45L);
            re3Var.o = i63Var;
            this.e.setItemAnimator(re3Var);
            ane.J(this.e, yle.c6, this.b);
            k34 k34Var2 = this.e;
            c99 c99Var = new c99(this, (byte) 20);
            k34Var2.setOnItemClickListener(c99Var);
            this.e.setOnTouchListener(new f8(this, c99Var, (byte) 8));
            this.d.addView(this.e, euh.c(52.0f, -1));
            addView(this.d, euh.a(-1.0f, 66.66f, 80));
            kpb kpbVar = this.c;
            if (kpbVar != null) {
                kpbVar.c(new i25(this, (byte) 25));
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
        kpb kpbVar = this.c;
        if (kpbVar != null && kpbVar.getEditField() != null) {
            lz3 lz3Var = this.c0;
            if (lz3Var != null && lz3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                lz3 lz3Var2 = this.c0;
                this.g0 = x + lz3Var2.n;
                this.d0 = lz3Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + nm.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        sn snVar = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = snVar.f(false, f);
        sn snVar2 = this.W;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f5 = snVar2.f(false, f2);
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
        float x2 = y69.x(44.0f, size, left2);
        sn snVar3 = this.j0;
        float f7 = snVar3.c;
        if (f7 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f8 = x2 - left;
        if (f8 > 0.0f) {
            f7 = snVar3.f(z2, f8);
        }
        float f9 = this.i0.f(z2, (left + x2) / 2.0f);
        kpb kpbVar2 = this.c;
        if (kpbVar2 != null && kpbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + nm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + nm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f10 = f7 / 4.0f;
        float f11 = f7 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f10, Math.min(f11, nm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((f6 - Math.max(f10, Math.min(f11, nm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f9 - f11) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = nm.M(6.66f);
        }
        float f12 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + f9 + f11 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = nm.M(6.66f);
        }
        float f13 = translationY2 - i;
        float min2 = Math.min(nm.M(9.0f), f11) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = nm.P;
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
            this.S.lineTo(nm.M(8.66f) + f6, f13);
            this.S.lineTo(f6, nm.M(6.66f) + f13);
            this.S.lineTo(f6 - nm.M(8.66f), f13);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = nm.P;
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
                this.S.lineTo(f6 - nm.M(8.66f), f12);
                this.S.lineTo(f6, f12 - nm.M(6.66f));
                this.S.lineTo(nm.M(8.66f) + f6, f12);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(nm.M(2.0f)));
            this.U.setShadowLayer(nm.M(4.33f), 0.0f, nm.M(0.33333334f), 855638016);
            this.U.setColor(yle.u0(yle.nf, this.b));
        }
        if (f4 < 1.0f) {
            this.T.rewind();
            if (this.h == 0) {
                M2 = nm.M(f3) + f13;
            } else {
                M2 = f12 - nm.M(f3);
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
        if (i == ex7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == ex7.r4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k34 k34Var = this.e;
        if (k34Var == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = nm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + k34Var.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        vib vibVar = this.L;
        if (vibVar != null) {
            nm.r(vibVar);
        }
        vib vibVar2 = new vib(this, (byte) 10);
        this.L = vibVar2;
        nm.i3(vibVar2, 16L);
    }

    public final void f() {
        vib vibVar = this.L;
        if (vibVar != null) {
            nm.r(vibVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        c3b c3bVar = this.d;
        if (c3bVar != null) {
            c3bVar.invalidate();
        }
    }

    public final boolean g(c99 c99Var, MotionEvent motionEvent) {
        return oy2.e().i(motionEvent, this.e, c99Var, getPreviewDelegate(), this.b);
    }

    public kpb getDelegate() {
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
        ex7.e().b(this, ex7.r4);
        ex7.f(this.a).b(this, ex7.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
        ex7.f(this.a).n(this, ex7.M2);
    }

    public void setDelegate(kpb kpbVar) {
        this.c = kpbVar;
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
        ule uleVar = this.b;
        if (paint != null) {
            paint.setColor(yle.u0(yle.nf, uleVar));
        }
        int u0 = yle.u0(yle.nf, uleVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = yle.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                yle.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = yle.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                yle.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        c3b c3bVar = this.d;
        if (c3bVar != null) {
            c3bVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
