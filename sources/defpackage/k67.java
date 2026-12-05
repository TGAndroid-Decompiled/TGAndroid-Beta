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
public abstract class k67 extends FrameLayout implements nt7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final ka6 L;
    public axa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final g67 S;
    public hm0 T;
    private final Path U;
    public final RectF V;
    public final hvb a;
    public final j67 b;
    public final eh2 c;
    public final d67 d;
    public final z08 e;
    public final a67 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public h67 y;

    public k67(Context context, long j, long j2, e eVar, hvb hvbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new ka6(this, (byte) 25);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new g67(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = hvbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        j67 j67Var = new j67(this, context, hvbVar);
        this.b = j67Var;
        eh2 eh2Var = new eh2((byte) 3, this, false);
        this.c = eh2Var;
        eh2Var.i1(1);
        d67 d67Var = new d67(this);
        this.d = d67Var;
        d67Var.O = new e67(this);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 150;
        yd3Var.f = (short) 150;
        yd3Var.g = (short) 150;
        yd3Var.d = (short) 150;
        yd3Var.o = j63.f;
        yd3Var.C = false;
        j67Var.setItemAnimator(yd3Var);
        j67Var.setClipToPadding(false);
        j67Var.setLayoutManager(eh2Var);
        a67 a67Var = new a67(context, j, j2, new f67(this, eVar), hvbVar, h());
        this.f = a67Var;
        ?? yd9Var = new yd9();
        yd9Var.d = null;
        yd9Var.f = false;
        y08 y08Var = new y08(yd9Var, (byte) 0);
        yd9Var.c = a67Var;
        a67Var.B(y08Var);
        this.e = yd9Var;
        j67Var.setAdapter(yd9Var);
        j67Var.setTranslationY(pl.M(6.0f));
        addView(j67Var, j0f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        d67 d67Var;
        a67 a67Var;
        int height;
        j67 j67Var = this.b;
        if (j67Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            z08 z08Var = this.e;
            if (g) {
                if (z08Var.f) {
                    height = z08Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, j67Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (z08Var.f) {
                    i = z08Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, j67Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            hm0 hm0Var = this.T;
            if (hm0Var != null) {
                hm0Var.setBounds(0, ((int) this.n) - pl.M(5.0f), getMeasuredWidth(), pl.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (j67Var != null && (d67Var = this.d) != null && j67Var.getLayoutManager() == d67Var && (a67Var = this.f) != null && a67Var.S != null) {
                    rectF.inset(pl.M(2.0f), pl.M(2.0f));
                    this.U.addRoundRect(rectF, pl.M(20.0f), pl.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, pl.M(22.0f), pl.M(22.0f), Path.Direction.CW);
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
        d67 d67Var;
        a67 a67Var;
        j67 j67Var = this.b;
        if (j67Var != null && this.c != null) {
            int i2 = 0;
            if (j67Var != null && (d67Var = this.d) != null && j67Var.getLayoutManager() == d67Var && (a67Var = this.f) != null && a67Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                j67Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = pl.M(f);
            if (z) {
                i = pl.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = pl.M(f2);
            if (z) {
                i2 = pl.M(2.0f);
            }
            j67Var.setPadding(M, i, M2, i2);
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
        if (i == rt7.n4) {
            pl.e0(this.b, new zm0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int v0;
        int height;
        hm0 hm0Var = this.T;
        if (hm0Var != null) {
            hm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        a67 a67Var = this.f;
        if ((a67Var.N() || a67Var.S != null) && ((a67Var.y0 || a67Var.B0 != null) && a67Var.I() == null && a67Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = pl.M(i + 2);
        canvas.save();
        float M = pl.M(6.0f);
        float f = this.n;
        z08 z08Var = this.e;
        j67 j67Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (z08Var.f) {
                height = z08Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, j67Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (j67Var.getLayoutManager() == this.d) {
                this.s += pl.M(2.0f);
                M += pl.M(2.0f);
            }
            if (z08Var.f) {
                i2 = z08Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, j67Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(pl.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = lvb.v0(lvb.Je, this.a);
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
        RectF rectF = pl.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        fe9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var && eh2Var.t) {
            return true;
        }
        return false;
    }

    public a67 getAdapter() {
        return this.f;
    }

    public g96 getCurrentLayoutManager() {
        fe9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var) {
            return eh2Var;
        }
        return this.d;
    }

    public j67 getListView() {
        return this.b;
    }

    public g96 getNeededLayoutManager() {
        a67 a67Var = this.f;
        if ((!a67Var.N() && a67Var.S == null) || (!a67Var.y0 && a67Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof rb8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                j67 j67Var = this.b;
                fe9 layoutManager = j67Var.getLayoutManager();
                eh2 eh2Var = this.c;
                if (layoutManager == eh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    eh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + pl.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = j67Var.computeVerticalScrollOffset() + this.w;
                    }
                    j67Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        ka6 ka6Var = this.L;
        pl.r(ka6Var);
        axa axaVar = this.M;
        if (axaVar != null) {
            axaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        pl.f3(ka6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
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

    public final void p(h67 h67Var) {
        this.y = h67Var;
        j67 listView = getListView();
        l0 l0Var = new l0(this, h67Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new b7(this, (byte) 10));
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(hm0 hm0Var) {
        this.T = hm0Var;
        hm0Var.s(pl.M(22.0f));
        this.T.r(pl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        a67 a67Var = this.f;
        if (a67Var.n != j) {
            a67Var.n = j;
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
            a67 a67Var = this.f;
            if (a67Var.M0 != z) {
                a67Var.M0 = z;
                int i = a67Var.N0;
                if (i > 0) {
                    a67Var.g(0);
                }
                if (i > 1) {
                    a67Var.g(i - 1);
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
