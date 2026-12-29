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
public abstract class l97 extends FrameLayout implements ax7 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final yv6 O;
    public sza P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final i97 V;
    public in0 W;
    public final ule a;
    private final Path a0;
    public final k97 b;
    public final RectF b0;
    public final jh2 c;
    public final g97 d;
    public final h58 e;
    public final d97 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public j97 y;

    public l97(Context context, long j, long j2, e eVar, ule uleVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new yv6(this, (byte) 8);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new i97(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = uleVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(nm.M(126.0f), nm.q.y * 0.22f);
        k97 k97Var = new k97(this, context, uleVar);
        this.b = k97Var;
        jh2 jh2Var = new jh2(this, (byte) 3, false);
        this.c = jh2Var;
        jh2Var.i1(1);
        g97 g97Var = new g97(this);
        this.d = g97Var;
        g97Var.O = new h97(this);
        re3 re3Var = new re3();
        re3Var.c = (short) 150;
        re3Var.e = (short) 150;
        re3Var.f = (short) 150;
        re3Var.g = (short) 150;
        re3Var.d = (short) 150;
        re3Var.o = i63.f;
        re3Var.C = false;
        k97Var.setItemAnimator(re3Var);
        k97Var.setClipToPadding(false);
        k97Var.setLayoutManager(jh2Var);
        d97 d97Var = new d97(context, j, j2, new kf4(this, eVar, false, (byte) 15), uleVar, h());
        this.f = d97Var;
        ?? gh9Var = new gh9();
        gh9Var.d = null;
        gh9Var.f = false;
        td5 td5Var = new td5(gh9Var, (byte) 1);
        gh9Var.c = d97Var;
        d97Var.B(td5Var);
        this.e = gh9Var;
        k97Var.setAdapter(gh9Var);
        k97Var.setTranslationY(nm.M(6.0f));
        addView(k97Var, euh.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        g97 g97Var;
        d97 d97Var;
        int height;
        k97 k97Var = this.b;
        if (k97Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            h58 h58Var = this.e;
            if (g) {
                if (h58Var.f) {
                    height = h58Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, k97Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (h58Var.f) {
                    i = h58Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, k97Var.getTranslationY() + i) - this.s, this.R * getHeight());
                this.r = getMeasuredHeight();
            }
            in0 in0Var = this.W;
            if (in0Var != null) {
                in0Var.setBounds(0, ((int) this.n) - nm.M(5.0f), getMeasuredWidth(), nm.M(5.0f) + ((int) this.r));
                this.a0.rewind();
                Rect rect = this.W.V.m;
                RectF rectF = this.b0;
                rectF.set(rect);
                if (k97Var != null && (g97Var = this.d) != null && k97Var.getLayoutManager() == g97Var && (d97Var = this.f) != null && d97Var.V != null) {
                    rectF.inset(nm.M(2.0f), nm.M(2.0f));
                    this.a0.addRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), Path.Direction.CW);
                } else {
                    this.a0.addRoundRect(rectF, nm.M(22.0f), nm.M(22.0f), Path.Direction.CW);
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
        g97 g97Var;
        d97 d97Var;
        k97 k97Var = this.b;
        if (k97Var != null && this.c != null) {
            int i2 = 0;
            if (k97Var != null && (g97Var = this.d) != null && k97Var.getLayoutManager() == g97Var && (d97Var = this.f) != null && d97Var.V != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.W == null) {
                k97Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = nm.M(f);
            if (z) {
                i = nm.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = nm.M(f2);
            if (z) {
                i2 = nm.M(2.0f);
            }
            k97Var.setPadding(M, i, M2, i2);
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
        if (i == ex7.r4) {
            nm.e0(this.b, new ao0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        in0 in0Var = this.W;
        if (in0Var != null) {
            in0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        d97 d97Var = this.f;
        if ((d97Var.N() || d97Var.V != null) && ((d97Var.B0 || d97Var.E0 != null) && d97Var.I() == null && d97Var.Y == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = nm.M(i + 2);
        canvas.save();
        float M = nm.M(6.0f);
        float f = this.n;
        h58 h58Var = this.e;
        k97 k97Var = this.b;
        Rect rect = this.H;
        if (g) {
            if (h58Var.f) {
                height = h58Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, k97Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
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
            if (k97Var.getLayoutManager() == this.d) {
                this.s += nm.M(2.0f);
                M += nm.M(2.0f);
            }
            if (h58Var.f) {
                i2 = h58Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, k97Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(nm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = yle.u0(yle.De, this.a);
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
        RectF rectF = nm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        nh9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        if (layoutManager == jh2Var && jh2Var.t) {
            return true;
        }
        return false;
    }

    public d97 getAdapter() {
        return this.f;
    }

    public xb6 getCurrentLayoutManager() {
        nh9 layoutManager = this.b.getLayoutManager();
        jh2 jh2Var = this.c;
        if (layoutManager == jh2Var) {
            return jh2Var;
        }
        return this.d;
    }

    public k97 getListView() {
        return this.b;
    }

    public xb6 getNeededLayoutManager() {
        d97 d97Var = this.f;
        if ((!d97Var.N() && d97Var.V == null) || (!d97Var.B0 && d97Var.E0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof pf8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                k97 k97Var = this.b;
                nh9 layoutManager = k97Var.getLayoutManager();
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
                    this.R = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + nm.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = k97Var.computeVerticalScrollOffset() + this.w;
                    }
                    k97Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        yv6 yv6Var = this.O;
        nm.r(yv6Var);
        sza szaVar = this.P;
        if (szaVar != null) {
            szaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        nm.i3(yv6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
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

    public final void p(j97 j97Var) {
        this.y = j97Var;
        k97 listView = getListView();
        k0 k0Var = new k0(this, j97Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new b7(this, (byte) 9));
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(in0 in0Var) {
        this.W = in0Var;
        in0Var.s(nm.M(22.0f));
        this.W.r(nm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        d97 d97Var = this.f;
        if (d97Var.n != j) {
            d97Var.n = j;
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
            d97 d97Var = this.f;
            if (d97Var.P0 != z) {
                d97Var.P0 = z;
                int i = d97Var.Q0;
                if (i > 0) {
                    d97Var.g(0);
                }
                if (i > 1) {
                    d97Var.g(i - 1);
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

    public void k(ntb ntbVar) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
