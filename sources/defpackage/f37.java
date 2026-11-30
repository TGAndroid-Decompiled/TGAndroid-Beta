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
public abstract class f37 extends FrameLayout implements ap7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final gb6 L;
    public hsa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final b37 S;
    public jl0 T;
    private final Path U;
    public final RectF V;
    public final kqb a;
    public final e37 b;
    public final xf2 c;
    public final y27 d;
    public final qw7 e;
    public final v27 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public c37 y;

    public f37(Context context, long j, long j2, e eVar, kqb kqbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new gb6(this, (byte) 21);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new b37(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = kqbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        e37 e37Var = new e37(this, context, kqbVar);
        this.b = e37Var;
        xf2 xf2Var = new xf2((byte) 3, this, false);
        this.c = xf2Var;
        xf2Var.i1(1);
        y27 y27Var = new y27(this);
        this.d = y27Var;
        y27Var.O = new z27(this);
        ic3 ic3Var = new ic3();
        ic3Var.c = (short) 150;
        ic3Var.e = (short) 150;
        ic3Var.f = (short) 150;
        ic3Var.g = (short) 150;
        ic3Var.d = (short) 150;
        ic3Var.o = t43.f;
        ic3Var.C = false;
        e37Var.setItemAnimator(ic3Var);
        e37Var.setClipToPadding(false);
        e37Var.setLayoutManager(xf2Var);
        v27 v27Var = new v27(context, j, j2, new a37(this, eVar), kqbVar, h());
        this.f = v27Var;
        ?? r99Var = new r99();
        r99Var.d = null;
        r99Var.f = false;
        pw7 pw7Var = new pw7(r99Var, (byte) 0);
        r99Var.c = v27Var;
        v27Var.B(pw7Var);
        this.e = r99Var;
        e37Var.setAdapter(r99Var);
        e37Var.setTranslationY(gl.M(6.0f));
        addView(e37Var, que.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        y27 y27Var;
        v27 v27Var;
        int height;
        e37 e37Var = this.b;
        if (e37Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            qw7 qw7Var = this.e;
            if (g) {
                if (qw7Var.f) {
                    height = qw7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, e37Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (qw7Var.f) {
                    i = qw7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, e37Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            jl0 jl0Var = this.T;
            if (jl0Var != null) {
                jl0Var.setBounds(0, ((int) this.n) - gl.M(5.0f), getMeasuredWidth(), gl.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (e37Var != null && (y27Var = this.d) != null && e37Var.getLayoutManager() == y27Var && (v27Var = this.f) != null && v27Var.S != null) {
                    rectF.inset(gl.M(2.0f), gl.M(2.0f));
                    this.U.addRoundRect(rectF, gl.M(20.0f), gl.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, gl.M(22.0f), gl.M(22.0f), Path.Direction.CW);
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
        y27 y27Var;
        v27 v27Var;
        e37 e37Var = this.b;
        if (e37Var != null && this.c != null) {
            int i2 = 0;
            if (e37Var != null && (y27Var = this.d) != null && e37Var.getLayoutManager() == y27Var && (v27Var = this.f) != null && v27Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                e37Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = gl.M(f);
            if (z) {
                i = gl.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = gl.M(f2);
            if (z) {
                i2 = gl.M(2.0f);
            }
            e37Var.setPadding(M, i, M2, i2);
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
        if (i == ep7.l4) {
            gl.e0(this.b, new bm0((byte) 18));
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
        v27 v27Var = this.f;
        if ((v27Var.N() || v27Var.S != null) && ((v27Var.y0 || v27Var.B0 != null) && v27Var.I() == null && v27Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = gl.M(i + 2);
        canvas.save();
        float M = gl.M(6.0f);
        float f = this.n;
        qw7 qw7Var = this.e;
        e37 e37Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (qw7Var.f) {
                height = qw7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, e37Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (e37Var.getLayoutManager() == this.d) {
                this.s += gl.M(2.0f);
                M += gl.M(2.0f);
            }
            if (qw7Var.f) {
                i2 = qw7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, e37Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(gl.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = pqb.v0(pqb.Je, this.a);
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
        RectF rectF = gl.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        y99 layoutManager = this.b.getLayoutManager();
        xf2 xf2Var = this.c;
        if (layoutManager == xf2Var && xf2Var.t) {
            return true;
        }
        return false;
    }

    public v27 getAdapter() {
        return this.f;
    }

    public a66 getCurrentLayoutManager() {
        y99 layoutManager = this.b.getLayoutManager();
        xf2 xf2Var = this.c;
        if (layoutManager == xf2Var) {
            return xf2Var;
        }
        return this.d;
    }

    public e37 getListView() {
        return this.b;
    }

    public a66 getNeededLayoutManager() {
        v27 v27Var = this.f;
        if ((!v27Var.N() && v27Var.S == null) || (!v27Var.y0 && v27Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof h78;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                e37 e37Var = this.b;
                y99 layoutManager = e37Var.getLayoutManager();
                xf2 xf2Var = this.c;
                if (layoutManager == xf2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    xf2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + gl.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = e37Var.computeVerticalScrollOffset() + this.w;
                    }
                    e37Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        gb6 gb6Var = this.L;
        gl.r(gb6Var);
        hsa hsaVar = this.M;
        if (hsaVar != null) {
            hsaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        gl.e3(gb6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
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

    public final void p(c37 c37Var) {
        this.y = c37Var;
        e37 listView = getListView();
        l0 l0Var = new l0(this, c37Var, (byte) 16);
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
        jl0Var.s(gl.M(22.0f));
        this.T.r(gl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        v27 v27Var = this.f;
        if (v27Var.n != j) {
            v27Var.n = j;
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
            v27 v27Var = this.f;
            if (v27Var.M0 != z) {
                v27Var.M0 = z;
                int i = v27Var.N0;
                if (i > 0) {
                    v27Var.g(0);
                }
                if (i > 1) {
                    v27Var.g(i - 1);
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
