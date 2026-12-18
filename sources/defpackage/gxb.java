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
public class gxb extends FrameLayout implements r18, c6c {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public stb L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public hn V;
    public hn W;
    public final int a;
    public hn a0;
    public final f6c b;
    public hn b0;
    public exb c;
    public j14 c0;
    public ylb d;
    public float d0;
    public dxb e;
    public Integer e0;
    public w92 f;
    public Integer f0;
    public float g0;
    public int h;
    public hn h0;
    public hn i0;
    public hn j0;
    public int n;
    public cxb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public gxb(Context context, int i, ot1 ot1Var, f6c f6cVar) {
        super(context);
        this.h = 0;
        this.n = cm.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = ot1Var;
        this.b = f6cVar;
        postDelayed(new cy0(i, (byte) 15), 260L);
    }

    public l03 getPreviewDelegate() {
        cxb cxbVar = this.r;
        if (cxbVar == null) {
            cxb cxbVar2 = new cxb(this);
            this.r = cxbVar2;
            return cxbVar2;
        }
        return cxbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            ylb ylbVar = new ylb((byte) 3, getContext(), this);
            this.d = ylbVar;
            i83 i83Var = i83.h;
            this.V = new hn(ylbVar, 120L, 350L, i83Var);
            this.W = new hn(this.d, 150L, 600L, i83Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new hn(300L, this.d, i83Var);
            this.b0 = new hn(300L, this.d, i83Var);
            this.h0 = new hn(200L, this.d, i83Var);
            this.i0 = new hn(350L, this.d, i83Var);
            this.j0 = new hn(350L, this.d, i83Var);
            dxb dxbVar = new dxb(this, getContext());
            this.e = dxbVar;
            w92 w92Var = new w92(this, this, (byte) 15);
            this.f = w92Var;
            dxbVar.setAdapter(w92Var);
            getContext();
            ug6 ug6Var = new ug6();
            ug6Var.i1(0);
            this.e.setLayoutManager(ug6Var);
            pg3 pg3Var = new pg3();
            pg3Var.n(45L);
            pg3Var.o = i83Var;
            this.e.setItemAnimator(pg3Var);
            m7c.J(this.e, j6c.c6, this.b);
            dxb dxbVar2 = this.e;
            fj9 fj9Var = new fj9(this, (byte) 19);
            dxbVar2.setOnItemClickListener(fj9Var);
            this.e.setOnTouchListener(new h8(this, fj9Var, (byte) 8));
            this.d.addView(this.e, zdf.c(52.0f, -1));
            addView(this.d, zdf.a(-1.0f, 66.66f, 80));
            exb exbVar = this.c;
            if (exbVar != null) {
                exbVar.c(new xr6(this, (byte) 18));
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
        exb exbVar = this.c;
        if (exbVar != null && exbVar.getEditField() != null) {
            j14 j14Var = this.c0;
            if (j14Var != null && j14Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                j14 j14Var2 = this.c0;
                this.g0 = x + j14Var2.n;
                this.d0 = j14Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + cm.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        hn hnVar = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = hnVar.e(false, f);
        hn hnVar2 = this.W;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = hnVar2.e(false, f2);
        float e3 = this.h0.e(false, this.g0);
        if (e <= 0.0f && e2 <= 0.0f && !z) {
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
        float y = le9.y(44.0f, size, left2);
        hn hnVar3 = this.j0;
        float f4 = hnVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = hnVar3.e(z2, f5);
        }
        float e4 = this.i0.e(z2, (left + y) / 2.0f);
        exb exbVar2 = this.c;
        if (exbVar2 != null && exbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f6, Math.min(f7, cm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, cm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = cm.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = cm.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(cm.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = cm.P;
            f3 = 6.66f;
            float f10 = f9 - min2;
            float f11 = translationX + min2;
            rectF.set(translationX, f10, f11, f9);
            this.S.arcTo(rectF, 90.0f, 90.0f);
            float f12 = f8 + min2;
            rectF.set(translationX, f8, f11, f12);
            this.S.arcTo(rectF, -180.0f, 90.0f);
            float f13 = min - min2;
            rectF.set(f13, f8, min, f12);
            this.S.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f13, f10, min, f9);
            this.S.arcTo(rectF, 0.0f, 90.0f);
            this.S.lineTo(cm.M(8.66f) + e3, f9);
            this.S.lineTo(e3, cm.M(6.66f) + f9);
            this.S.lineTo(e3 - cm.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = cm.P;
                float f14 = min - min2;
                float f15 = f8 + min2;
                rectF2.set(f14, f8, min, f15);
                this.S.arcTo(rectF2, -90.0f, 90.0f);
                float f16 = f9 - min2;
                rectF2.set(f14, f16, min, f9);
                this.S.arcTo(rectF2, 0.0f, 90.0f);
                float f17 = min2 + translationX;
                rectF2.set(translationX, f16, f17, f9);
                this.S.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, f8, f17, f15);
                this.S.arcTo(rectF2, -180.0f, 90.0f);
                this.S.lineTo(e3 - cm.M(8.66f), f8);
                this.S.lineTo(e3, f8 - cm.M(6.66f));
                this.S.lineTo(cm.M(8.66f) + e3, f8);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(cm.M(2.0f)));
            this.U.setShadowLayer(cm.M(4.33f), 0.0f, cm.M(0.33333334f), 855638016);
            this.U.setColor(j6c.u0(j6c.nf, this.b));
        }
        if (e < 1.0f) {
            this.T.rewind();
            if (this.h == 0) {
                M2 = cm.M(f3) + f9;
            } else {
                M2 = f8 - cm.M(f3);
            }
            double d = e3 - translationX;
            double d2 = M2 - f8;
            double d3 = e3 - min;
            double d4 = M2 - f9;
            this.T.addCircle(e3, M2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.T);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * e), 31);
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
        if (i == v18.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == v18.n4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dxb dxbVar = this.e;
        if (dxbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = cm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + dxbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        stb stbVar = this.L;
        if (stbVar != null) {
            cm.r(stbVar);
        }
        stb stbVar2 = new stb(this, (byte) 2);
        this.L = stbVar2;
        cm.g3(stbVar2, 16L);
    }

    public final void f() {
        stb stbVar = this.L;
        if (stbVar != null) {
            cm.r(stbVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        ylb ylbVar = this.d;
        if (ylbVar != null) {
            ylbVar.invalidate();
        }
    }

    public final boolean g(fj9 fj9Var, MotionEvent motionEvent) {
        return n03.e().i(motionEvent, this.e, fj9Var, getPreviewDelegate(), this.b);
    }

    public exb getDelegate() {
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
        v18.e().b(this, v18.n4);
        v18.f(this.a).b(this, v18.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        v18.f(this.a).n(this, v18.M2);
    }

    public void setDelegate(exb exbVar) {
        this.c = exbVar;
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
        f6c f6cVar = this.b;
        if (paint != null) {
            paint.setColor(j6c.u0(j6c.nf, f6cVar));
        }
        int u0 = j6c.u0(j6c.nf, f6cVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = j6c.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                j6c.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = j6c.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                j6c.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        ylb ylbVar = this.d;
        if (ylbVar != null) {
            ylbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
