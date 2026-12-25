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
public class cyb extends FrameLayout implements r28, w6c {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public tsb L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public io V;
    public io W;
    public final int a;
    public io a0;
    public final z6c b;
    public io b0;
    public ayb c;
    public p24 c0;
    public irb d;
    public float d0;
    public zxb e;
    public Integer e0;
    public ra2 f;
    public Integer f0;
    public float g0;
    public int h;
    public io h0;
    public io i0;
    public io j0;
    public int n;
    public yxb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public cyb(Context context, int i, ju1 ju1Var, z6c z6cVar) {
        super(context);
        this.h = 0;
        this.n = cn.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = ju1Var;
        this.b = z6cVar;
        postDelayed(new az0(i, (byte) 15), 260L);
    }

    public l13 getPreviewDelegate() {
        yxb yxbVar = this.r;
        if (yxbVar == null) {
            yxb yxbVar2 = new yxb(this);
            this.r = yxbVar2;
            return yxbVar2;
        }
        return yxbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            irb irbVar = new irb((byte) 2, getContext(), this);
            this.d = irbVar;
            k93 k93Var = k93.h;
            this.V = new io(irbVar, 120L, 350L, k93Var);
            this.W = new io(this.d, 150L, 600L, k93Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new io(300L, this.d, k93Var);
            this.b0 = new io(300L, this.d, k93Var);
            this.h0 = new io(200L, this.d, k93Var);
            this.i0 = new io(350L, this.d, k93Var);
            this.j0 = new io(350L, this.d, k93Var);
            zxb zxbVar = new zxb(this, getContext());
            this.e = zxbVar;
            ra2 ra2Var = new ra2(this, this, (byte) 15);
            this.f = ra2Var;
            zxbVar.setAdapter(ra2Var);
            getContext();
            bi6 bi6Var = new bi6();
            bi6Var.i1(0);
            this.e.setLayoutManager(bi6Var);
            rh3 rh3Var = new rh3();
            rh3Var.n(45L);
            rh3Var.o = k93Var;
            this.e.setItemAnimator(rh3Var);
            f8c.J(this.e, d7c.c6, this.b);
            zxb zxbVar2 = this.e;
            nf9 nf9Var = new nf9(this, (byte) 20);
            zxbVar2.setOnItemClickListener(nf9Var);
            this.e.setOnTouchListener(new h8(this, nf9Var, (byte) 8));
            this.d.addView(this.e, eff.c(52.0f, -1));
            addView(this.d, eff.a(-1.0f, 66.66f, 80));
            ayb aybVar = this.c;
            if (aybVar != null) {
                aybVar.c(new ms6(this, (byte) 19));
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
        ayb aybVar = this.c;
        if (aybVar != null && aybVar.getEditField() != null) {
            p24 p24Var = this.c0;
            if (p24Var != null && p24Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                p24 p24Var2 = this.c0;
                this.g0 = x + p24Var2.n;
                this.d0 = p24Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + cn.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        io ioVar = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = ioVar.f(false, f);
        io ioVar2 = this.W;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f5 = ioVar2.f(false, f2);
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
        float x2 = hd9.x(44.0f, size, left2);
        io ioVar3 = this.j0;
        float f7 = ioVar3.c;
        if (f7 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f8 = x2 - left;
        if (f8 > 0.0f) {
            f7 = ioVar3.f(z2, f8);
        }
        float f9 = this.i0.f(z2, (left + x2) / 2.0f);
        ayb aybVar2 = this.c;
        if (aybVar2 != null && aybVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cn.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cn.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f10 = f7 / 4.0f;
        float f11 = f7 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f10, Math.min(f11, cn.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((f6 - Math.max(f10, Math.min(f11, cn.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f9 - f11) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = cn.M(6.66f);
        }
        float f12 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + f9 + f11 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = cn.M(6.66f);
        }
        float f13 = translationY2 - i;
        float min2 = Math.min(cn.M(9.0f), f11) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = cn.P;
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
            this.S.lineTo(cn.M(8.66f) + f6, f13);
            this.S.lineTo(f6, cn.M(6.66f) + f13);
            this.S.lineTo(f6 - cn.M(8.66f), f13);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = cn.P;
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
                this.S.lineTo(f6 - cn.M(8.66f), f12);
                this.S.lineTo(f6, f12 - cn.M(6.66f));
                this.S.lineTo(cn.M(8.66f) + f6, f12);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(cn.M(2.0f)));
            this.U.setShadowLayer(cn.M(4.33f), 0.0f, cn.M(0.33333334f), 855638016);
            this.U.setColor(d7c.u0(d7c.nf, this.b));
        }
        if (f4 < 1.0f) {
            this.T.rewind();
            if (this.h == 0) {
                M2 = cn.M(f3) + f13;
            } else {
                M2 = f12 - cn.M(f3);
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
        if (i == v28.M2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == v28.r4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zxb zxbVar = this.e;
        if (zxbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = cn.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + zxbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        tsb tsbVar = this.L;
        if (tsbVar != null) {
            cn.r(tsbVar);
        }
        tsb tsbVar2 = new tsb(this, (byte) 7);
        this.L = tsbVar2;
        cn.h3(tsbVar2, 16L);
    }

    public final void f() {
        tsb tsbVar = this.L;
        if (tsbVar != null) {
            cn.r(tsbVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        irb irbVar = this.d;
        if (irbVar != null) {
            irbVar.invalidate();
        }
    }

    public final boolean g(nf9 nf9Var, MotionEvent motionEvent) {
        return n13.e().i(motionEvent, this.e, nf9Var, getPreviewDelegate(), this.b);
    }

    public ayb getDelegate() {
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
        v28.e().b(this, v28.r4);
        v28.f(this.a).b(this, v28.M2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
        v28.f(this.a).n(this, v28.M2);
    }

    public void setDelegate(ayb aybVar) {
        this.c = aybVar;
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
        z6c z6cVar = this.b;
        if (paint != null) {
            paint.setColor(d7c.u0(d7c.nf, z6cVar));
        }
        int u0 = d7c.u0(d7c.nf, z6cVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = d7c.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                d7c.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = d7c.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                d7c.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        irb irbVar = this.d;
        if (irbVar != null) {
            irbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
