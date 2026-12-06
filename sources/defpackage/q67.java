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
public abstract class q67 extends FrameLayout implements ut7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final pa6 L;
    public jxa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final m67 S;
    public lm0 T;
    private final Path U;
    public final RectF V;
    public final nvb a;
    public final p67 b;
    public final jh2 c;
    public final j67 d;
    public final g18 e;
    public final g67 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public n67 y;

    public q67(Context context, long j, long j2, e eVar, nvb nvbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new pa6(this, (byte) 25);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new m67(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = nvbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(ul.M(126.0f), ul.q.y * 0.22f);
        p67 p67Var = new p67(this, context, nvbVar);
        this.b = p67Var;
        jh2 jh2Var = new jh2((byte) 3, this, false);
        this.c = jh2Var;
        jh2Var.i1(1);
        j67 j67Var = new j67(this);
        this.d = j67Var;
        j67Var.O = new k67(this);
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 150;
        ee3Var.e = (short) 150;
        ee3Var.f = (short) 150;
        ee3Var.g = (short) 150;
        ee3Var.d = (short) 150;
        ee3Var.o = n63.f;
        ee3Var.C = false;
        p67Var.setItemAnimator(ee3Var);
        p67Var.setClipToPadding(false);
        p67Var.setLayoutManager(jh2Var);
        g67 g67Var = new g67(context, j, j2, new l67(this, eVar), nvbVar, h());
        this.f = g67Var;
        ?? ie9Var = new ie9();
        ie9Var.d = null;
        ie9Var.f = false;
        f18 f18Var = new f18(ie9Var, (byte) 0);
        ie9Var.c = g67Var;
        g67Var.B(f18Var);
        this.e = ie9Var;
        p67Var.setAdapter(ie9Var);
        p67Var.setTranslationY(ul.M(6.0f));
        addView(p67Var, n0f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        j67 j67Var;
        g67 g67Var;
        int height;
        p67 p67Var = this.b;
        if (p67Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            g18 g18Var = this.e;
            if (g) {
                if (g18Var.f) {
                    height = g18Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, p67Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (g18Var.f) {
                    i = g18Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, p67Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            lm0 lm0Var = this.T;
            if (lm0Var != null) {
                lm0Var.setBounds(0, ((int) this.n) - ul.M(5.0f), getMeasuredWidth(), ul.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.T.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (p67Var != null && (j67Var = this.d) != null && p67Var.getLayoutManager() == j67Var && (g67Var = this.f) != null && g67Var.S != null) {
                    rectF.inset(ul.M(2.0f), ul.M(2.0f));
                    this.U.addRoundRect(rectF, ul.M(20.0f), ul.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, ul.M(22.0f), ul.M(22.0f), Path.Direction.CW);
                }
                this.U.close();
                invalidate();
            }
        }
    }

    public final void c() {
        boolean z;
        float f;
        int i;
        j67 j67Var;
        g67 g67Var;
        p67 p67Var = this.b;
        if (p67Var != null && this.c != null) {
            int i2 = 0;
            if (p67Var != null && (j67Var = this.d) != null && p67Var.getLayoutManager() == j67Var && (g67Var = this.f) != null && g67Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                p67Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = ul.M(f);
            if (z) {
                i = ul.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = ul.M(f2);
            if (z) {
                i2 = ul.M(2.0f);
            }
            p67Var.setPadding(M, i, M2, i2);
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
        if (i == yt7.n4) {
            ul.e0(this.b, new en0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int w0;
        int height;
        lm0 lm0Var = this.T;
        if (lm0Var != null) {
            lm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        g67 g67Var = this.f;
        if ((g67Var.N() || g67Var.S != null) && ((g67Var.y0 || g67Var.B0 != null) && g67Var.I() == null && g67Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = ul.M(i + 2);
        canvas.save();
        float M = ul.M(6.0f);
        float f = this.n;
        g18 g18Var = this.e;
        p67 p67Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (g18Var.f) {
                height = g18Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, p67Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (p67Var.getLayoutManager() == this.d) {
                this.s += ul.M(2.0f);
                M += ul.M(2.0f);
            }
            if (g18Var.f) {
                i2 = g18Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, p67Var.getTranslationY() + i2) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.O * getHeight());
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
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setShadowLayer(ul.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = svb.w0(svb.Je, this.a);
        }
        paint2.setColor(w0);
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
        RectF rectF = ul.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        pe9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        if (layoutManager == jh2Var && jh2Var.t) {
            return true;
        }
        return false;
    }

    public g67 getAdapter() {
        return this.f;
    }

    public l96 getCurrentLayoutManager() {
        pe9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        if (layoutManager == jh2Var) {
            return jh2Var;
        }
        return this.d;
    }

    public p67 getListView() {
        return this.b;
    }

    public l96 getNeededLayoutManager() {
        g67 g67Var = this.f;
        if ((!g67Var.N() && g67Var.S == null) || (!g67Var.y0 && g67Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof yb8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                p67 p67Var = this.b;
                pe9 layoutManager = p67Var.getLayoutManager();
                jh2 jh2Var = this.c;
                if (layoutManager == jh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    jh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + ul.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = p67Var.computeVerticalScrollOffset() + this.w;
                    }
                    p67Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        pa6 pa6Var = this.L;
        ul.r(pa6Var);
        jxa jxaVar = this.M;
        if (jxaVar != null) {
            jxaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        ul.f3(pa6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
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

    public final void p(n67 n67Var) {
        this.y = n67Var;
        p67 listView = getListView();
        l0 l0Var = new l0(this, n67Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 10));
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(lm0 lm0Var) {
        this.T = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.T.r(ul.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        g67 g67Var = this.f;
        if (g67Var.n != j) {
            g67Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.I = z;
    }

    public void setOverrideColor(int i) {
        this.H = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.J = true;
            this.c.j1(z);
            g67 g67Var = this.f;
            if (g67Var.M0 != z) {
                g67Var.M0 = z;
                int i = g67Var.N0;
                if (i > 0) {
                    g67Var.g(0);
                }
                if (i > 1) {
                    g67Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void m() {
    }

    public void n(boolean z) {
    }
}
