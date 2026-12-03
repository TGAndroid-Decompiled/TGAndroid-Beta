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
public abstract class a67 extends FrameLayout implements as7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final rc6 L;
    public nva M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final w57 S;
    public hm0 T;
    private final Path U;
    public final RectF V;
    public final stb a;
    public final z57 b;
    public final fh2 c;
    public final t57 d;
    public final sz7 e;
    public final q57 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public x57 y;

    public a67(Context context, long j, long j2, e eVar, stb stbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new rc6(this, (byte) 24);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new w57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = stbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        z57 z57Var = new z57(this, context, stbVar);
        this.b = z57Var;
        fh2 fh2Var = new fh2((byte) 3, this, false);
        this.c = fh2Var;
        fh2Var.i1(1);
        t57 t57Var = new t57(this);
        this.d = t57Var;
        t57Var.O = new u57(this);
        zd3 zd3Var = new zd3();
        zd3Var.c = (short) 150;
        zd3Var.e = (short) 150;
        zd3Var.f = (short) 150;
        zd3Var.g = (short) 150;
        zd3Var.d = (short) 150;
        zd3Var.o = k63.f;
        zd3Var.C = false;
        z57Var.setItemAnimator(zd3Var);
        z57Var.setClipToPadding(false);
        z57Var.setLayoutManager(fh2Var);
        q57 q57Var = new q57(context, j, j2, new v57(this, eVar), stbVar, h());
        this.f = q57Var;
        ?? sc9Var = new sc9();
        sc9Var.d = null;
        sc9Var.f = false;
        rz7 rz7Var = new rz7(sc9Var, (byte) 0);
        sc9Var.c = q57Var;
        q57Var.B(rz7Var);
        this.e = sc9Var;
        z57Var.setAdapter(sc9Var);
        z57Var.setTranslationY(pl.M(6.0f));
        addView(z57Var, sye.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        t57 t57Var;
        q57 q57Var;
        int height;
        z57 z57Var = this.b;
        if (z57Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            sz7 sz7Var = this.e;
            if (g) {
                if (sz7Var.f) {
                    height = sz7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, z57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (sz7Var.f) {
                    i = sz7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, z57Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            hm0 hm0Var = this.T;
            if (hm0Var != null) {
                hm0Var.setBounds(0, ((int) this.n) - pl.M(5.0f), getMeasuredWidth(), pl.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (z57Var != null && (t57Var = this.d) != null && z57Var.getLayoutManager() == t57Var && (q57Var = this.f) != null && q57Var.S != null) {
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
        t57 t57Var;
        q57 q57Var;
        z57 z57Var = this.b;
        if (z57Var != null && this.c != null) {
            int i2 = 0;
            if (z57Var != null && (t57Var = this.d) != null && z57Var.getLayoutManager() == t57Var && (q57Var = this.f) != null && q57Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                z57Var.setPadding(0, 0, 0, 0);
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
            z57Var.setPadding(M, i, M2, i2);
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
        if (i == es7.l4) {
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
        q57 q57Var = this.f;
        if ((q57Var.N() || q57Var.S != null) && ((q57Var.y0 || q57Var.B0 != null) && q57Var.I() == null && q57Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = pl.M(i + 2);
        canvas.save();
        float M = pl.M(6.0f);
        float f = this.n;
        sz7 sz7Var = this.e;
        z57 z57Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (sz7Var.f) {
                height = sz7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, z57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (z57Var.getLayoutManager() == this.d) {
                this.s += pl.M(2.0f);
                M += pl.M(2.0f);
            }
            if (sz7Var.f) {
                i2 = sz7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, z57Var.getTranslationY() + i2) - this.s;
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
            v0 = wtb.v0(wtb.Je, this.a);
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
        ad9 layoutManager = this.b.getLayoutManager();
        fh2 fh2Var = this.c;
        if (layoutManager == fh2Var && fh2Var.t) {
            return true;
        }
        return false;
    }

    public q57 getAdapter() {
        return this.f;
    }

    public w86 getCurrentLayoutManager() {
        ad9 layoutManager = this.b.getLayoutManager();
        fh2 fh2Var = this.c;
        if (layoutManager == fh2Var) {
            return fh2Var;
        }
        return this.d;
    }

    public z57 getListView() {
        return this.b;
    }

    public w86 getNeededLayoutManager() {
        q57 q57Var = this.f;
        if ((!q57Var.N() && q57Var.S == null) || (!q57Var.y0 && q57Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof ia8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                z57 z57Var = this.b;
                ad9 layoutManager = z57Var.getLayoutManager();
                fh2 fh2Var = this.c;
                if (layoutManager == fh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    fh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + pl.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = z57Var.computeVerticalScrollOffset() + this.w;
                    }
                    z57Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        rc6 rc6Var = this.L;
        pl.r(rc6Var);
        nva nvaVar = this.M;
        if (nvaVar != null) {
            nvaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        pl.f3(rc6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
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

    public final void p(x57 x57Var) {
        this.y = x57Var;
        z57 listView = getListView();
        l0 l0Var = new l0(this, x57Var, (byte) 16);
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

    public void setBackgroundDrawable(hm0 hm0Var) {
        this.T = hm0Var;
        hm0Var.s(pl.M(22.0f));
        this.T.r(pl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        q57 q57Var = this.f;
        if (q57Var.n != j) {
            q57Var.n = j;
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
            q57 q57Var = this.f;
            if (q57Var.M0 != z) {
                q57Var.M0 = z;
                int i = q57Var.N0;
                if (i > 0) {
                    q57Var.g(0);
                }
                if (i > 1) {
                    q57Var.g(i - 1);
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
