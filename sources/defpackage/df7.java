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
public abstract class df7 extends FrameLayout implements a38 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final c57 O;
    public z8b P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final af7 V;
    public eo0 W;
    public final krd a;
    private final Path a0;
    public final cf7 b;
    public final RectF b0;
    public final uj2 c;
    public final xe7 d;
    public final hb8 e;
    public final ue7 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public bf7 y;

    public df7(Context context, long j, long j2, e eVar, krd krdVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new c57(this, (byte) 4);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new af7(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = krdVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(an.M(126.0f), an.q.y * 0.22f);
        cf7 cf7Var = new cf7(this, context, krdVar);
        this.b = cf7Var;
        uj2 uj2Var = new uj2((byte) 3, this, false);
        this.c = uj2Var;
        uj2Var.i1(1);
        xe7 xe7Var = new xe7(this);
        this.d = xe7Var;
        xe7Var.O = new ye7(this);
        lh3 lh3Var = new lh3();
        lh3Var.c = (short) 150;
        lh3Var.e = (short) 150;
        lh3Var.f = (short) 150;
        lh3Var.g = (short) 150;
        lh3Var.d = (short) 150;
        lh3Var.o = d93.f;
        lh3Var.C = false;
        cf7Var.setItemAnimator(lh3Var);
        cf7Var.setClipToPadding(false);
        cf7Var.setLayoutManager(uj2Var);
        ue7 ue7Var = new ue7(context, j, j2, new ze7(this, eVar), krdVar, h());
        this.f = ue7Var;
        ?? to9Var = new to9();
        to9Var.d = null;
        to9Var.f = false;
        vh5 vh5Var = new vh5(to9Var, (byte) 1);
        to9Var.c = ue7Var;
        ue7Var.B(vh5Var);
        this.e = to9Var;
        cf7Var.setAdapter(to9Var);
        cf7Var.setTranslationY(an.M(6.0f));
        addView(cf7Var, tzg.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        xe7 xe7Var;
        ue7 ue7Var;
        int height;
        cf7 cf7Var = this.b;
        if (cf7Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            hb8 hb8Var = this.e;
            if (g) {
                if (hb8Var.f) {
                    height = hb8Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, cf7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (hb8Var.f) {
                    i = hb8Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, cf7Var.getTranslationY() + i) - this.s, this.R * getHeight());
                this.r = getMeasuredHeight();
            }
            eo0 eo0Var = this.W;
            if (eo0Var != null) {
                eo0Var.setBounds(0, ((int) this.n) - an.M(5.0f), getMeasuredWidth(), an.M(5.0f) + ((int) this.r));
                this.a0.rewind();
                Rect rect = this.W.V.m;
                RectF rectF = this.b0;
                rectF.set(rect);
                if (cf7Var != null && (xe7Var = this.d) != null && cf7Var.getLayoutManager() == xe7Var && (ue7Var = this.f) != null && ue7Var.V != null) {
                    rectF.inset(an.M(2.0f), an.M(2.0f));
                    this.a0.addRoundRect(rectF, an.M(20.0f), an.M(20.0f), Path.Direction.CW);
                } else {
                    this.a0.addRoundRect(rectF, an.M(22.0f), an.M(22.0f), Path.Direction.CW);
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
        xe7 xe7Var;
        ue7 ue7Var;
        cf7 cf7Var = this.b;
        if (cf7Var != null && this.c != null) {
            int i2 = 0;
            if (cf7Var != null && (xe7Var = this.d) != null && cf7Var.getLayoutManager() == xe7Var && (ue7Var = this.f) != null && ue7Var.V != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.W == null) {
                cf7Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = an.M(f);
            if (z) {
                i = an.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = an.M(f2);
            if (z) {
                i2 = an.M(2.0f);
            }
            cf7Var.setPadding(M, i, M2, i2);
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
        if (i == e38.r4) {
            an.e0(this.b, new wo0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        eo0 eo0Var = this.W;
        if (eo0Var != null) {
            eo0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        ue7 ue7Var = this.f;
        if ((ue7Var.N() || ue7Var.V != null) && ((ue7Var.B0 || ue7Var.E0 != null) && ue7Var.I() == null && ue7Var.Y == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = an.M(i + 2);
        canvas.save();
        float M = an.M(6.0f);
        float f = this.n;
        hb8 hb8Var = this.e;
        cf7 cf7Var = this.b;
        Rect rect = this.H;
        if (g) {
            if (hb8Var.f) {
                height = hb8Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, cf7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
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
            if (cf7Var.getLayoutManager() == this.d) {
                this.s += an.M(2.0f);
                M += an.M(2.0f);
            }
            if (hb8Var.f) {
                i2 = hb8Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, cf7Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(an.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = ord.u0(ord.De, this.a);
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
        RectF rectF = an.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        ap9 layoutManager = this.b.getLayoutManager();
        uj2 uj2Var = this.c;
        if (layoutManager == uj2Var && uj2Var.t) {
            return true;
        }
        return false;
    }

    public ue7 getAdapter() {
        return this.f;
    }

    public xh6 getCurrentLayoutManager() {
        ap9 layoutManager = this.b.getLayoutManager();
        uj2 uj2Var = this.c;
        if (layoutManager == uj2Var) {
            return uj2Var;
        }
        return this.d;
    }

    public cf7 getListView() {
        return this.b;
    }

    public xh6 getNeededLayoutManager() {
        ue7 ue7Var = this.f;
        if ((!ue7Var.N() && ue7Var.V == null) || (!ue7Var.B0 && ue7Var.E0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof bm8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                cf7 cf7Var = this.b;
                ap9 layoutManager = cf7Var.getLayoutManager();
                uj2 uj2Var = this.c;
                if (layoutManager == uj2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    uj2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + an.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = cf7Var.computeVerticalScrollOffset() + this.w;
                    }
                    cf7Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        c57 c57Var = this.O;
        an.r(c57Var);
        z8b z8bVar = this.P;
        if (z8bVar != null) {
            z8bVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        an.i3(c57Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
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

    public final void p(bf7 bf7Var) {
        this.y = bf7Var;
        cf7 listView = getListView();
        k0 k0Var = new k0(this, bf7Var, (byte) 16);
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

    public void setBackgroundDrawable(eo0 eo0Var) {
        this.W = eo0Var;
        eo0Var.s(an.M(22.0f));
        this.W.r(an.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        ue7 ue7Var = this.f;
        if (ue7Var.n != j) {
            ue7Var.n = j;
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
            ue7 ue7Var = this.f;
            if (ue7Var.P0 != z) {
                ue7Var.P0 = z;
                int i = ue7Var.Q0;
                if (i > 0) {
                    ue7Var.g(0);
                }
                if (i > 1) {
                    ue7Var.g(i - 1);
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
