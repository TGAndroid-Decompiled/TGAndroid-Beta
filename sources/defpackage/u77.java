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
public abstract class u77 extends FrameLayout implements zu7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final l66 L;
    public fya M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final q77 S;
    public qm0 T;
    private final Path U;
    public final RectF V;
    public final iwb a;
    public final t77 b;
    public final nh2 c;
    public final n77 d;
    public final l28 e;
    public final k77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public r77 y;

    public u77(Context context, long j, long j2, e eVar, iwb iwbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new l66(this, (byte) 29);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new q77(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = iwbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        t77 t77Var = new t77(this, context, iwbVar);
        this.b = t77Var;
        nh2 nh2Var = new nh2((byte) 3, this, false);
        this.c = nh2Var;
        nh2Var.i1(1);
        n77 n77Var = new n77(this);
        this.d = n77Var;
        n77Var.O = new o77(this);
        je3 je3Var = new je3();
        je3Var.c = (short) 150;
        je3Var.e = (short) 150;
        je3Var.f = (short) 150;
        je3Var.g = (short) 150;
        je3Var.d = (short) 150;
        je3Var.o = t63.f;
        je3Var.C = false;
        t77Var.setItemAnimator(je3Var);
        t77Var.setClipToPadding(false);
        t77Var.setLayoutManager(nh2Var);
        k77 k77Var = new k77(context, j, j2, new p77(this, eVar), iwbVar, h());
        this.f = k77Var;
        ?? mf9Var = new mf9();
        mf9Var.d = null;
        mf9Var.f = false;
        k28 k28Var = new k28(mf9Var, (byte) 0);
        mf9Var.c = k77Var;
        k77Var.B(k28Var);
        this.e = mf9Var;
        t77Var.setAdapter(mf9Var);
        t77Var.setTranslationY(bm.M(6.0f));
        addView(t77Var, k1f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        n77 n77Var;
        k77 k77Var;
        int height;
        t77 t77Var = this.b;
        if (t77Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            l28 l28Var = this.e;
            if (g) {
                if (l28Var.f) {
                    height = l28Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, t77Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (l28Var.f) {
                    i = l28Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, t77Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            qm0 qm0Var = this.T;
            if (qm0Var != null) {
                qm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.T.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (t77Var != null && (n77Var = this.d) != null && t77Var.getLayoutManager() == n77Var && (k77Var = this.f) != null && k77Var.S != null) {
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
        n77 n77Var;
        k77 k77Var;
        t77 t77Var = this.b;
        if (t77Var != null && this.c != null) {
            int i2 = 0;
            if (t77Var != null && (n77Var = this.d) != null && t77Var.getLayoutManager() == n77Var && (k77Var = this.f) != null && k77Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                t77Var.setPadding(0, 0, 0, 0);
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
            t77Var.setPadding(M, i, M2, i2);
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
        if (i == dv7.n4) {
            bm.e0(this.b, new jn0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int w0;
        int height;
        qm0 qm0Var = this.T;
        if (qm0Var != null) {
            qm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        k77 k77Var = this.f;
        if ((k77Var.N() || k77Var.S != null) && ((k77Var.y0 || k77Var.B0 != null) && k77Var.I() == null && k77Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = bm.M(i + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        l28 l28Var = this.e;
        t77 t77Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (l28Var.f) {
                height = l28Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, t77Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (t77Var.getLayoutManager() == this.d) {
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            if (l28Var.f) {
                i2 = l28Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, t77Var.getTranslationY() + i2) - this.s;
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
            w0 = num.intValue();
        } else {
            w0 = nwb.w0(nwb.Je, this.a);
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
        RectF rectF = bm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        tf9 layoutManager = this.b.getLayoutManager();
        nh2 nh2Var = this.c;
        if (layoutManager == nh2Var && nh2Var.t) {
            return true;
        }
        return false;
    }

    public k77 getAdapter() {
        return this.f;
    }

    public ra6 getCurrentLayoutManager() {
        tf9 layoutManager = this.b.getLayoutManager();
        nh2 nh2Var = this.c;
        if (layoutManager == nh2Var) {
            return nh2Var;
        }
        return this.d;
    }

    public t77 getListView() {
        return this.b;
    }

    public ra6 getNeededLayoutManager() {
        k77 k77Var = this.f;
        if ((!k77Var.N() && k77Var.S == null) || (!k77Var.y0 && k77Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof dd8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                t77 t77Var = this.b;
                tf9 layoutManager = t77Var.getLayoutManager();
                nh2 nh2Var = this.c;
                if (layoutManager == nh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    nh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + bm.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = t77Var.computeVerticalScrollOffset() + this.w;
                    }
                    t77Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        l66 l66Var = this.L;
        bm.r(l66Var);
        fya fyaVar = this.M;
        if (fyaVar != null) {
            fyaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        bm.g3(l66Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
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

    public final void p(r77 r77Var) {
        this.y = r77Var;
        t77 listView = getListView();
        l0 l0Var = new l0(this, r77Var, (byte) 16);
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

    public void setBackgroundDrawable(qm0 qm0Var) {
        this.T = qm0Var;
        qm0Var.s(bm.M(22.0f));
        this.T.r(bm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        k77 k77Var = this.f;
        if (k77Var.n != j) {
            k77Var.n = j;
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
            k77 k77Var = this.f;
            if (k77Var.M0 != z) {
                k77Var.M0 = z;
                int i = k77Var.N0;
                if (i > 0) {
                    k77Var.g(0);
                }
                if (i > 1) {
                    k77Var.g(i - 1);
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
