package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public abstract class l57 extends FrameLayout implements ss7 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final pt6 O;
    public ata P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final i57 V;
    public cn0 W;
    public final wue a;
    private final Path a0;
    public final k57 b;
    public final RectF b0;
    public final wf2 c;
    public final g57 d;
    public final x08 e;
    public final d57 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public j57 y;

    public l57(Context context, long j, long j2, e eVar, wue wueVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new pt6(this, (byte) 5);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new i57(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = wueVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(pm.M(126.0f), pm.q.y * 0.22f);
        k57 k57Var = new k57(this, context, wueVar);
        this.b = k57Var;
        wf2 wf2Var = new wf2(this, (byte) 3, false);
        this.c = wf2Var;
        wf2Var.i1(1);
        g57 g57Var = new g57(this);
        this.d = g57Var;
        g57Var.O = new h57(this);
        ad3 ad3Var = new ad3();
        ad3Var.c = (short) 150;
        ad3Var.e = (short) 150;
        ad3Var.f = (short) 150;
        ad3Var.g = (short) 150;
        ad3Var.d = (short) 150;
        ad3Var.o = t43.f;
        ad3Var.C = false;
        k57Var.setItemAnimator(ad3Var);
        k57Var.setClipToPadding(false);
        k57Var.setLayoutManager(wf2Var);
        d57 d57Var = new d57(context, j, j2, new nw3(this, eVar, false, (byte) 18), wueVar, h());
        this.f = d57Var;
        ?? vb9Var = new vb9();
        vb9Var.d = null;
        vb9Var.f = false;
        za5 za5Var = new za5(vb9Var, (byte) 1);
        vb9Var.c = d57Var;
        d57Var.B(za5Var);
        this.e = vb9Var;
        k57Var.setAdapter(vb9Var);
        k57Var.setTranslationY(pm.M(6.0f));
        addView(k57Var, g2i.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        g57 g57Var;
        d57 d57Var;
        int height;
        k57 k57Var = this.b;
        if (k57Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            x08 x08Var = this.e;
            if (g) {
                if (x08Var.f) {
                    height = x08Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, k57Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (x08Var.f) {
                    i = x08Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, k57Var.getTranslationY() + i) - this.s, this.R * getHeight());
                this.r = getMeasuredHeight();
            }
            cn0 cn0Var = this.W;
            if (cn0Var != null) {
                cn0Var.setBounds(0, ((int) this.n) - pm.M(5.0f), getMeasuredWidth(), pm.M(5.0f) + ((int) this.r));
                this.a0.rewind();
                Rect rect = this.W.V.m;
                RectF rectF = this.b0;
                rectF.set(rect);
                if (k57Var != null && (g57Var = this.d) != null && k57Var.getLayoutManager() == g57Var && (d57Var = this.f) != null && d57Var.V != null) {
                    rectF.inset(pm.M(2.0f), pm.M(2.0f));
                    this.a0.addRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), Path.Direction.CW);
                } else {
                    this.a0.addRoundRect(rectF, pm.M(22.0f), pm.M(22.0f), Path.Direction.CW);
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
        g57 g57Var;
        d57 d57Var;
        k57 k57Var = this.b;
        if (k57Var != null && this.c != null) {
            int i2 = 0;
            if (k57Var != null && (g57Var = this.d) != null && k57Var.getLayoutManager() == g57Var && (d57Var = this.f) != null && d57Var.V != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.W == null) {
                k57Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = pm.M(f);
            if (z) {
                i = pm.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = pm.M(f2);
            if (z) {
                i2 = pm.M(2.0f);
            }
            k57Var.setPadding(M, i, M2, i2);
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
        if (i == ws7.r4) {
            pm.e0(this.b, new un0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        cn0 cn0Var = this.W;
        if (cn0Var != null) {
            cn0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        d57 d57Var = this.f;
        if ((d57Var.N() || d57Var.V != null) && ((d57Var.B0 || d57Var.E0 != null) && d57Var.I() == null && d57Var.Y == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = pm.M(i + 2);
        canvas.save();
        float M = pm.M(6.0f);
        float f = this.n;
        x08 x08Var = this.e;
        k57 k57Var = this.b;
        Rect rect = this.H;
        if (g) {
            if (x08Var.f) {
                height = x08Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, k57Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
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
            if (k57Var.getLayoutManager() == this.d) {
                this.s += pm.M(2.0f);
                M += pm.M(2.0f);
            }
            if (x08Var.f) {
                i2 = x08Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, k57Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(pm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = ave.u0(ave.De, this.a);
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
        RectF rectF = pm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        cc9 layoutManager = this.b.getLayoutManager();
        wf2 wf2Var = this.c;
        if (layoutManager == wf2Var && wf2Var.t) {
            return true;
        }
        return false;
    }

    public d57 getAdapter() {
        return this.f;
    }

    public l86 getCurrentLayoutManager() {
        cc9 layoutManager = this.b.getLayoutManager();
        wf2 wf2Var = this.c;
        if (layoutManager == wf2Var) {
            return wf2Var;
        }
        return this.d;
    }

    public k57 getListView() {
        return this.b;
    }

    public l86 getNeededLayoutManager() {
        d57 d57Var = this.f;
        if ((!d57Var.N() && d57Var.V == null) || (!d57Var.B0 && d57Var.E0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof xa8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                k57 k57Var = this.b;
                cc9 layoutManager = k57Var.getLayoutManager();
                wf2 wf2Var = this.c;
                if (layoutManager == wf2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    wf2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + pm.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = k57Var.computeVerticalScrollOffset() + this.w;
                    }
                    k57Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        pt6 pt6Var = this.O;
        pm.r(pt6Var);
        ata ataVar = this.P;
        if (ataVar != null) {
            ataVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        pm.i3(pt6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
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

    public final void p(j57 j57Var) {
        this.y = j57Var;
        k57 listView = getListView();
        k0 k0Var = new k0(this, j57Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new d7(this, (byte) 9));
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(cn0 cn0Var) {
        this.W = cn0Var;
        cn0Var.s(pm.M(22.0f));
        this.W.r(pm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        d57 d57Var = this.f;
        if (d57Var.n != j) {
            d57Var.n = j;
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
            d57 d57Var = this.f;
            if (d57Var.P0 != z) {
                d57Var.P0 = z;
                int i = d57Var.Q0;
                if (i > 0) {
                    d57Var.g(0);
                }
                if (i > 1) {
                    d57Var.g(i - 1);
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

    public void k(pmb pmbVar) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
