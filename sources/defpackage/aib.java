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
public class aib extends FrameLayout implements kp7, tqb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public bab I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public mn S;
    public mn T;
    public mn U;
    public mn V;
    public rw3 W;
    public final int a;
    public float a0;
    public final wqb b;
    public Integer b0;
    public yhb c;
    public Integer c0;
    public ebb d;
    public float d0;
    public xhb e;
    public mn e0;
    public s30 f;
    public mn f0;
    public mn g0;
    public int h;
    public int n;
    public whb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public aib(Context context, int i, ns1 ns1Var, wqb wqbVar) {
        super(context);
        this.h = 0;
        this.n = hm.L(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ns1Var;
        this.b = wqbVar;
        postDelayed(new fx0(i, (byte) 14), 260L);
    }

    public vx2 getPreviewDelegate() {
        whb whbVar = this.r;
        if (whbVar == null) {
            whb whbVar2 = new whb(this);
            this.r = whbVar2;
            return whbVar2;
        }
        return whbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            ebb ebbVar = new ebb((byte) 2, getContext(), this);
            this.d = ebbVar;
            r53 r53Var = r53.h;
            this.S = new mn(ebbVar, 120L, 350L, r53Var);
            this.T = new mn(this.d, 150L, 600L, r53Var);
            new OvershootInterpolator(0.4f);
            this.U = new mn(300L, this.d, r53Var);
            this.V = new mn(300L, this.d, r53Var);
            this.e0 = new mn(200L, this.d, r53Var);
            this.f0 = new mn(350L, this.d, r53Var);
            this.g0 = new mn(350L, this.d, r53Var);
            xhb xhbVar = new xhb(this, getContext());
            this.e = xhbVar;
            s30 s30Var = new s30(this, this, (byte) 16);
            this.f = s30Var;
            xhbVar.setAdapter(s30Var);
            getContext();
            v66 v66Var = new v66();
            v66Var.i1(0);
            this.e.setLayoutManager(v66Var);
            hd3 hd3Var = new hd3();
            hd3Var.n(45L);
            hd3Var.o = r53Var;
            this.e.setItemAnimator(hd3Var);
            asb.J(this.e, brb.i6, this.b);
            xhb xhbVar2 = this.e;
            u59 u59Var = new u59(this, (byte) 19);
            xhbVar2.setOnItemClickListener(u59Var);
            this.e.setOnTouchListener(new f8(this, u59Var, (byte) 8));
            this.d.addView(this.e, dve.c(52.0f, -1));
            addView(this.d, dve.a(-1.0f, 66.66f, 80));
            yhb yhbVar = this.c;
            if (yhbVar != null) {
                yhbVar.d(new ti6(this, (byte) 17));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        int size;
        boolean z2;
        int L;
        float f3;
        float L2;
        ArrayList arrayList;
        yhb yhbVar = this.c;
        if (yhbVar != null && yhbVar.getEditField() != null) {
            rw3 rw3Var = this.W;
            if (rw3Var != null && rw3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                rw3 rw3Var2 = this.W;
                this.d0 = x + rw3Var2.n;
                this.a0 = rw3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + hm.L(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        mn mnVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = mnVar.e(false, f);
        mn mnVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = mnVar2.e(false, f2);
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
        float y = mk9.y(44.0f, size, left2);
        mn mnVar3 = this.g0;
        float f4 = mnVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = mnVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        yhb yhbVar2 = this.c;
        if (yhbVar2 != null && yhbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hm.L(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hm.L(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, hm.L(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, hm.L(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            L = 0;
        } else {
            L = hm.L(6.66f);
        }
        float f8 = translationY + L;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = hm.L(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(hm.L(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = hm.P;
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
            this.P.lineTo(hm.L(8.66f) + e3, f9);
            this.P.lineTo(e3, hm.L(6.66f) + f9);
            this.P.lineTo(e3 - hm.L(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = hm.P;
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
                this.P.lineTo(e3 - hm.L(8.66f), f8);
                this.P.lineTo(e3, f8 - hm.L(6.66f));
                this.P.lineTo(hm.L(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(hm.L(2.0f)));
            this.R.setShadowLayer(hm.L(4.33f), 0.0f, hm.L(0.33333334f), 855638016);
            this.R.setColor(brb.v0(brb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                L2 = hm.L(f3) + f9;
            } else {
                L2 = f8 - hm.L(f3);
            }
            double d = e3 - translationX;
            double d2 = L2 - f8;
            double d3 = e3 - min;
            double d4 = L2 - f9;
            this.Q.addCircle(e3, L2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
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
        if (i == op7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == op7.l4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xhb xhbVar = this.e;
        if (xhbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = hm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + xhbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        bab babVar = this.I;
        if (babVar != null) {
            hm.r(babVar);
        }
        bab babVar2 = new bab(this, (byte) 12);
        this.I = babVar2;
        hm.d3(babVar2, 16L);
    }

    public final void f() {
        bab babVar = this.I;
        if (babVar != null) {
            hm.r(babVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        ebb ebbVar = this.d;
        if (ebbVar != null) {
            ebbVar.invalidate();
        }
    }

    public final boolean g(u59 u59Var, MotionEvent motionEvent) {
        return xx2.e().i(motionEvent, this.e, u59Var, getPreviewDelegate(), this.b);
    }

    public yhb getDelegate() {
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
        op7.e().b(this, op7.l4);
        op7.f(this.a).b(this, op7.K2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        op7.f(this.a).n(this, op7.K2);
    }

    public void setDelegate(yhb yhbVar) {
        this.c = yhbVar;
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
        wqb wqbVar = this.b;
        if (paint != null) {
            paint.setColor(brb.v0(brb.tf, wqbVar));
        }
        int v0 = brb.v0(brb.tf, wqbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = brb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                brb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = brb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                brb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        ebb ebbVar = this.d;
        if (ebbVar != null) {
            ebbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
