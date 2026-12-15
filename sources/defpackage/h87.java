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
public abstract class h87 extends FrameLayout implements ov7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final g86 L;
    public nza M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final d87 S;
    public rm0 T;
    private final Path U;
    public final RectF V;
    public final ayb a;
    public final g87 b;
    public final wh2 c;
    public final a87 d;
    public final g38 e;
    public final x77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public e87 y;

    public h87(Context context, long j, long j2, e eVar, ayb aybVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new g86(this, (byte) 28);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new d87(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = aybVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        g87 g87Var = new g87(this, context, aybVar);
        this.b = g87Var;
        wh2 wh2Var = new wh2((byte) 3, this, false);
        this.c = wh2Var;
        wh2Var.i1(1);
        a87 a87Var = new a87(this);
        this.d = a87Var;
        a87Var.O = new b87(this);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 150;
        ve3Var.f = (short) 150;
        ve3Var.g = (short) 150;
        ve3Var.d = (short) 150;
        ve3Var.o = f73.f;
        ve3Var.C = false;
        g87Var.setItemAnimator(ve3Var);
        g87Var.setClipToPadding(false);
        g87Var.setLayoutManager(wh2Var);
        x77 x77Var = new x77(context, j, j2, new c87(this, eVar), aybVar, h());
        this.f = x77Var;
        ?? jg9Var = new jg9();
        jg9Var.d = null;
        jg9Var.f = false;
        fc5 fc5Var = new fc5(jg9Var, (byte) 1);
        jg9Var.c = x77Var;
        x77Var.B(fc5Var);
        this.e = jg9Var;
        g87Var.setAdapter(jg9Var);
        g87Var.setTranslationY(bm.M(6.0f));
        addView(g87Var, j3f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        a87 a87Var;
        x77 x77Var;
        int height;
        g87 g87Var = this.b;
        if (g87Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            g38 g38Var = this.e;
            if (g) {
                if (g38Var.f) {
                    height = g38Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, g87Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (g38Var.f) {
                    i = g38Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, g87Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            rm0 rm0Var = this.T;
            if (rm0Var != null) {
                rm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.T.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (g87Var != null && (a87Var = this.d) != null && g87Var.getLayoutManager() == a87Var && (x77Var = this.f) != null && x77Var.S != null) {
                    rectF.inset(bm.M(2.0f), bm.M(2.0f));
                    this.U.addRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, bm.M(22.0f), bm.M(22.0f), Path.Direction.CW);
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
        a87 a87Var;
        x77 x77Var;
        g87 g87Var = this.b;
        if (g87Var != null && this.c != null) {
            int i2 = 0;
            if (g87Var != null && (a87Var = this.d) != null && g87Var.getLayoutManager() == a87Var && (x77Var = this.f) != null && x77Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                g87Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = bm.M(f);
            if (z) {
                i = bm.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = bm.M(f2);
            if (z) {
                i2 = bm.M(2.0f);
            }
            g87Var.setPadding(M, i, M2, i2);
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
        if (i == sv7.n4) {
            bm.e0(this.b, new jn0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        rm0 rm0Var = this.T;
        if (rm0Var != null) {
            rm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        x77 x77Var = this.f;
        if ((x77Var.N() || x77Var.S != null) && ((x77Var.y0 || x77Var.B0 != null) && x77Var.I() == null && x77Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = bm.M(i + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        g38 g38Var = this.e;
        g87 g87Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (g38Var.f) {
                height = g38Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, g87Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (g87Var.getLayoutManager() == this.d) {
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            if (g38Var.f) {
                i2 = g38Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, g87Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(bm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = eyb.u0(eyb.De, this.a);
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
        RectF rectF = bm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        qg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var && wh2Var.t) {
            return true;
        }
        return false;
    }

    public x77 getAdapter() {
        return this.f;
    }

    public ob6 getCurrentLayoutManager() {
        qg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var) {
            return wh2Var;
        }
        return this.d;
    }

    public g87 getListView() {
        return this.b;
    }

    public ob6 getNeededLayoutManager() {
        x77 x77Var = this.f;
        if ((!x77Var.N() && x77Var.S == null) || (!x77Var.y0 && x77Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof ae8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                g87 g87Var = this.b;
                qg9 layoutManager = g87Var.getLayoutManager();
                wh2 wh2Var = this.c;
                if (layoutManager == wh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    wh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + bm.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = g87Var.computeVerticalScrollOffset() + this.w;
                    }
                    g87Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        g86 g86Var = this.L;
        bm.r(g86Var);
        nza nzaVar = this.M;
        if (nzaVar != null) {
            nzaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        bm.g3(g86Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.e().b(this, sv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.e().n(this, sv7.n4);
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

    public final void p(e87 e87Var) {
        this.y = e87Var;
        g87 listView = getListView();
        l0 l0Var = new l0(this, e87Var, (byte) 16);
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

    public void setBackgroundDrawable(rm0 rm0Var) {
        this.T = rm0Var;
        rm0Var.s(bm.M(22.0f));
        this.T.r(bm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        x77 x77Var = this.f;
        if (x77Var.n != j) {
            x77Var.n = j;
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
            x77 x77Var = this.f;
            if (x77Var.M0 != z) {
                x77Var.M0 = z;
                int i = x77Var.N0;
                if (i > 0) {
                    x77Var.g(0);
                }
                if (i > 1) {
                    x77Var.g(i - 1);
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
