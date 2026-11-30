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
public abstract class h47 extends FrameLayout implements hq7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final hb6 L;
    public pta M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final d47 S;
    public jl0 T;
    private final Path U;
    public final RectF V;
    public final trb a;
    public final g47 b;
    public final yf2 c;
    public final a47 d;
    public final xx7 e;
    public final x37 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public e47 y;

    public h47(Context context, long j, long j2, e eVar, trb trbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new hb6(this, (byte) 22);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new d47(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = trbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(hl.M(126.0f), hl.q.y * 0.22f);
        g47 g47Var = new g47(this, context, trbVar);
        this.b = g47Var;
        yf2 yf2Var = new yf2((byte) 3, this, false);
        this.c = yf2Var;
        yf2Var.i1(1);
        a47 a47Var = new a47(this);
        this.d = a47Var;
        a47Var.O = new b47(this);
        lc3 lc3Var = new lc3();
        lc3Var.c = (short) 150;
        lc3Var.e = (short) 150;
        lc3Var.f = (short) 150;
        lc3Var.g = (short) 150;
        lc3Var.d = (short) 150;
        lc3Var.o = v43.f;
        lc3Var.C = false;
        g47Var.setItemAnimator(lc3Var);
        g47Var.setClipToPadding(false);
        g47Var.setLayoutManager(yf2Var);
        x37 x37Var = new x37(context, j, j2, new c47(this, eVar), trbVar, h());
        this.f = x37Var;
        ?? xa9Var = new xa9();
        xa9Var.d = null;
        xa9Var.f = false;
        wx7 wx7Var = new wx7(xa9Var, (byte) 0);
        xa9Var.c = x37Var;
        x37Var.B(wx7Var);
        this.e = xa9Var;
        g47Var.setAdapter(xa9Var);
        g47Var.setTranslationY(hl.M(6.0f));
        addView(g47Var, rwe.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        a47 a47Var;
        x37 x37Var;
        int height;
        g47 g47Var = this.b;
        if (g47Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            xx7 xx7Var = this.e;
            if (g) {
                if (xx7Var.f) {
                    height = xx7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, g47Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (xx7Var.f) {
                    i = xx7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, g47Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            jl0 jl0Var = this.T;
            if (jl0Var != null) {
                jl0Var.setBounds(0, ((int) this.n) - hl.M(5.0f), getMeasuredWidth(), hl.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (g47Var != null && (a47Var = this.d) != null && g47Var.getLayoutManager() == a47Var && (x37Var = this.f) != null && x37Var.S != null) {
                    rectF.inset(hl.M(2.0f), hl.M(2.0f));
                    this.U.addRoundRect(rectF, hl.M(20.0f), hl.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, hl.M(22.0f), hl.M(22.0f), Path.Direction.CW);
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
        a47 a47Var;
        x37 x37Var;
        g47 g47Var = this.b;
        if (g47Var != null && this.c != null) {
            int i2 = 0;
            if (g47Var != null && (a47Var = this.d) != null && g47Var.getLayoutManager() == a47Var && (x37Var = this.f) != null && x37Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                g47Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = hl.M(f);
            if (z) {
                i = hl.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = hl.M(f2);
            if (z) {
                i2 = hl.M(2.0f);
            }
            g47Var.setPadding(M, i, M2, i2);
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
        if (i == lq7.l4) {
            hl.e0(this.b, new bm0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int v0;
        int height;
        jl0 jl0Var = this.T;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        x37 x37Var = this.f;
        if ((x37Var.N() || x37Var.S != null) && ((x37Var.y0 || x37Var.B0 != null) && x37Var.I() == null && x37Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = hl.M(i + 2);
        canvas.save();
        float M = hl.M(6.0f);
        float f = this.n;
        xx7 xx7Var = this.e;
        g47 g47Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (xx7Var.f) {
                height = xx7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, g47Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (g47Var.getLayoutManager() == this.d) {
                this.s += hl.M(2.0f);
                M += hl.M(2.0f);
            }
            if (xx7Var.f) {
                i2 = xx7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, g47Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(hl.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = xrb.v0(xrb.Je, this.a);
        }
        paint2.setColor(v0);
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
        RectF rectF = hl.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        fb9 layoutManager = this.b.getLayoutManager();
        yf2 yf2Var = this.c;
        if (layoutManager == yf2Var && yf2Var.t) {
            return true;
        }
        return false;
    }

    public x37 getAdapter() {
        return this.f;
    }

    public e76 getCurrentLayoutManager() {
        fb9 layoutManager = this.b.getLayoutManager();
        yf2 yf2Var = this.c;
        if (layoutManager == yf2Var) {
            return yf2Var;
        }
        return this.d;
    }

    public g47 getListView() {
        return this.b;
    }

    public e76 getNeededLayoutManager() {
        x37 x37Var = this.f;
        if ((!x37Var.N() && x37Var.S == null) || (!x37Var.y0 && x37Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof o88;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                g47 g47Var = this.b;
                fb9 layoutManager = g47Var.getLayoutManager();
                yf2 yf2Var = this.c;
                if (layoutManager == yf2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    yf2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + hl.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = g47Var.computeVerticalScrollOffset() + this.w;
                    }
                    g47Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        hb6 hb6Var = this.L;
        hl.r(hb6Var);
        pta ptaVar = this.M;
        if (ptaVar != null) {
            ptaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        hl.e3(hb6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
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

    public final void p(e47 e47Var) {
        this.y = e47Var;
        g47 listView = getListView();
        l0 l0Var = new l0(this, e47Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new a7(this, (byte) 10));
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(jl0 jl0Var) {
        this.T = jl0Var;
        jl0Var.s(hl.M(22.0f));
        this.T.r(hl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        x37 x37Var = this.f;
        if (x37Var.n != j) {
            x37Var.n = j;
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
            x37 x37Var = this.f;
            if (x37Var.M0 != z) {
                x37Var.M0 = z;
                int i = x37Var.N0;
                if (i > 0) {
                    x37Var.g(0);
                }
                if (i > 1) {
                    x37Var.g(i - 1);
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
