package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class mf7 extends FrameLayout implements f38 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final j57 O;
    public g9b P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final if7 V;
    public io0 W;
    public final h8c a;
    private final Path a0;
    public final lf7 b;
    public final RectF b0;
    public final dk2 c;
    public final ff7 d;
    public final lb8 e;
    public final cf7 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public jf7 y;

    public mf7(Context context, long j, long j2, e eVar, h8c h8cVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new j57(this, (byte) 4);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new if7(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = h8cVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(cn.M(126.0f), cn.q.y * 0.22f);
        lf7 lf7Var = new lf7(this, context, h8cVar);
        this.b = lf7Var;
        dk2 dk2Var = new dk2((byte) 3, this, false);
        this.c = dk2Var;
        dk2Var.i1(1);
        ff7 ff7Var = new ff7(this);
        this.d = ff7Var;
        ff7Var.O = new gf7(this);
        th3 th3Var = new th3();
        th3Var.c = (short) 150;
        th3Var.e = (short) 150;
        th3Var.f = (short) 150;
        th3Var.g = (short) 150;
        th3Var.d = (short) 150;
        th3Var.o = m93.f;
        th3Var.C = false;
        lf7Var.setItemAnimator(th3Var);
        lf7Var.setClipToPadding(false);
        lf7Var.setLayoutManager(dk2Var);
        cf7 cf7Var = new cf7(context, j, j2, new hf7(this, eVar), h8cVar, h());
        this.f = cf7Var;
        ?? zo9Var = new zo9();
        zo9Var.d = null;
        zo9Var.f = false;
        ei5 ei5Var = new ei5(zo9Var, (byte) 1);
        zo9Var.c = cf7Var;
        cf7Var.B(ei5Var);
        this.e = zo9Var;
        lf7Var.setAdapter(zo9Var);
        lf7Var.setTranslationY(cn.M(6.0f));
        addView(lf7Var, mgf.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        ff7 ff7Var;
        cf7 cf7Var;
        int height;
        lf7 lf7Var = this.b;
        if (lf7Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            lb8 lb8Var = this.e;
            if (g) {
                if (lb8Var.f) {
                    height = lb8Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, lf7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (lb8Var.f) {
                    i = lb8Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, lf7Var.getTranslationY() + i) - this.s, this.R * getHeight());
                this.r = getMeasuredHeight();
            }
            io0 io0Var = this.W;
            if (io0Var != null) {
                io0Var.setBounds(0, ((int) this.n) - cn.M(5.0f), getMeasuredWidth(), cn.M(5.0f) + ((int) this.r));
                this.a0.rewind();
                Rect rect = this.W.V.m;
                RectF rectF = this.b0;
                rectF.set(rect);
                if (lf7Var != null && (ff7Var = this.d) != null && lf7Var.getLayoutManager() == ff7Var && (cf7Var = this.f) != null && cf7Var.V != null) {
                    rectF.inset(cn.M(2.0f), cn.M(2.0f));
                    this.a0.addRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), Path.Direction.CW);
                } else {
                    this.a0.addRoundRect(rectF, cn.M(22.0f), cn.M(22.0f), Path.Direction.CW);
                }
                this.a0.close();
                invalidate();
            }
        }
    }

    public final void c() {
        boolean z;
        float f;
        int i;
        ff7 ff7Var;
        cf7 cf7Var;
        lf7 lf7Var = this.b;
        if (lf7Var != null && this.c != null) {
            int i2 = 0;
            if (lf7Var != null && (ff7Var = this.d) != null && lf7Var.getLayoutManager() == ff7Var && (cf7Var = this.f) != null && cf7Var.V != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.W == null) {
                lf7Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = cn.M(f);
            if (z) {
                i = cn.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = cn.M(f2);
            if (z) {
                i2 = cn.M(2.0f);
            }
            lf7Var.setPadding(M, i, M2, i2);
        }
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            cn.e0(this.b, new ap0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        io0 io0Var = this.W;
        if (io0Var != null) {
            io0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        cf7 cf7Var = this.f;
        if ((cf7Var.N() || cf7Var.V != null) && ((cf7Var.B0 || cf7Var.E0 != null) && cf7Var.I() == null && cf7Var.Y == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = cn.M(i + 2);
        canvas.save();
        float M = cn.M(6.0f);
        float f = this.n;
        lb8 lb8Var = this.e;
        lf7 lf7Var = this.b;
        Rect rect = this.H;
        if (g) {
            if (lb8Var.f) {
                height = lb8Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, lf7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(M, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (lf7Var.getLayoutManager() == this.d) {
                this.s += cn.M(2.0f);
                M += cn.M(2.0f);
            }
            if (lb8Var.f) {
                i2 = lb8Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, lf7Var.getTranslationY() + i2) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.R * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(M, Math.abs(this.n));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.bottom += (int) min;
            }
        }
        if (Math.abs(f - this.n) > 0.1f) {
            i();
        }
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setShadowLayer(cn.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = l8c.u0(l8c.De, this.a);
        }
        paint2.setColor(u0);
        f(canvas, rect, min);
        canvas.clipRect(rect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final float e() {
        if (getVisibility() == 0 && g()) {
            return this.r;
        }
        return 0.0f;
    }

    public void f(Canvas canvas, Rect rect, float f) {
        RectF rectF = cn.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        gp9 layoutManager = this.b.getLayoutManager();
        dk2 dk2Var = this.c;
        if (layoutManager == dk2Var && dk2Var.t) {
            return true;
        }
        return false;
    }

    public cf7 getAdapter() {
        return this.f;
    }

    public di6 getCurrentLayoutManager() {
        gp9 layoutManager = this.b.getLayoutManager();
        dk2 dk2Var = this.c;
        if (layoutManager == dk2Var) {
            return dk2Var;
        }
        return this.d;
    }

    public lf7 getListView() {
        return this.b;
    }

    public di6 getNeededLayoutManager() {
        cf7 cf7Var = this.f;
        if ((!cf7Var.N() && cf7Var.V == null) || (!cf7Var.B0 && cf7Var.E0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof fm8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                lf7 lf7Var = this.b;
                gp9 layoutManager = lf7Var.getLayoutManager();
                dk2 dk2Var = this.c;
                if (layoutManager == dk2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    dk2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + cn.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = lf7Var.computeVerticalScrollOffset() + this.w;
                    }
                    lf7Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        j57 j57Var = this.O;
        cn.r(j57Var);
        g9b g9bVar = this.P;
        if (g9bVar != null) {
            g9bVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        cn.h3(j57Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    public final void p(jf7 jf7Var) {
        this.y = jf7Var;
        lf7 listView = getListView();
        k0 k0Var = new k0(this, jf7Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 9));
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(io0 io0Var) {
        this.W = io0Var;
        io0Var.s(cn.M(22.0f));
        this.W.r(cn.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        cf7 cf7Var = this.f;
        if (cf7Var.n != j) {
            cf7Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.L = z;
    }

    public void setOverrideColor(int i) {
        this.K = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.M = true;
            this.c.j1(z);
            cf7 cf7Var = this.f;
            if (cf7Var.P0 != z) {
                cf7Var.P0 = z;
                int i = cf7Var.Q0;
                if (i > 0) {
                    cf7Var.g(0);
                }
                if (i > 1) {
                    cf7Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void m() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
