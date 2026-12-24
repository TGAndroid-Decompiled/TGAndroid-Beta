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
public abstract class l97 extends FrameLayout implements tw7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final v86 L;
    public l1b M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final h97 S;
    public qm0 T;
    private final Path U;
    public final RectF V;
    public final k0c a;
    public final k97 b;
    public final wh2 c;
    public final e97 d;
    public final x48 e;
    public final b97 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public i97 y;

    public l97(Context context, long j, long j2, e eVar, k0c k0cVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new v86(this, (byte) 28);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new h97(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = k0cVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        k97 k97Var = new k97(this, context, k0cVar);
        this.b = k97Var;
        wh2 wh2Var = new wh2((byte) 3, this, false);
        this.c = wh2Var;
        wh2Var.i1(1);
        e97 e97Var = new e97(this);
        this.d = e97Var;
        e97Var.O = new f97(this);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 150;
        qe3Var.f = (short) 150;
        qe3Var.g = (short) 150;
        qe3Var.d = (short) 150;
        qe3Var.o = a73.f;
        qe3Var.C = false;
        k97Var.setItemAnimator(qe3Var);
        k97Var.setClipToPadding(false);
        k97Var.setLayoutManager(wh2Var);
        b97 b97Var = new b97(context, j, j2, new g97(this, eVar), k0cVar, h());
        this.f = b97Var;
        ?? gi9Var = new gi9();
        gi9Var.d = null;
        gi9Var.f = false;
        nc5 nc5Var = new nc5(gi9Var, (byte) 1);
        gi9Var.c = b97Var;
        b97Var.B(nc5Var);
        this.e = gi9Var;
        k97Var.setAdapter(gi9Var);
        k97Var.setTranslationY(bm.M(6.0f));
        addView(k97Var, n6f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        e97 e97Var;
        b97 b97Var;
        int height;
        k97 k97Var = this.b;
        if (k97Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            x48 x48Var = this.e;
            if (g) {
                if (x48Var.f) {
                    height = x48Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, k97Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (x48Var.f) {
                    i = x48Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, k97Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            qm0 qm0Var = this.T;
            if (qm0Var != null) {
                qm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (k97Var != null && (e97Var = this.d) != null && k97Var.getLayoutManager() == e97Var && (b97Var = this.f) != null && b97Var.S != null) {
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
        e97 e97Var;
        b97 b97Var;
        k97 k97Var = this.b;
        if (k97Var != null && this.c != null) {
            int i2 = 0;
            if (k97Var != null && (e97Var = this.d) != null && k97Var.getLayoutManager() == e97Var && (b97Var = this.f) != null && b97Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                k97Var.setPadding(0, 0, 0, 0);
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
        if (i == xw7.q4) {
            bm.e0(this.b, new hn0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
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
        b97 b97Var = this.f;
        if ((b97Var.N() || b97Var.S != null) && ((b97Var.y0 || b97Var.B0 != null) && b97Var.I() == null && b97Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = bm.M(i + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        x48 x48Var = this.e;
        k97 k97Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (x48Var.f) {
                height = x48Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, k97Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            if (x48Var.f) {
                i2 = x48Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, k97Var.getTranslationY() + i2) - this.s;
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
            u0 = p0c.u0(p0c.De, this.a);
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
        ni9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var && wh2Var.t) {
            return true;
        }
        return false;
    }

    public b97 getAdapter() {
        return this.f;
    }

    public cc6 getCurrentLayoutManager() {
        ni9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var) {
            return wh2Var;
        }
        return this.d;
    }

    public k97 getListView() {
        return this.b;
    }

    public cc6 getNeededLayoutManager() {
        b97 b97Var = this.f;
        if ((!b97Var.N() && b97Var.S == null) || (!b97Var.y0 && b97Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof rf8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                k97 k97Var = this.b;
                ni9 layoutManager = k97Var.getLayoutManager();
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
                        computeVerticalScrollOffset = k97Var.computeVerticalScrollOffset() + this.w;
                    }
                    k97Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        v86 v86Var = this.L;
        bm.r(v86Var);
        l1b l1bVar = this.M;
        if (l1bVar != null) {
            l1bVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        bm.h3(v86Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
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

    public final void p(i97 i97Var) {
        this.y = i97Var;
        k97 listView = getListView();
        l0 l0Var = new l0(this, i97Var, (byte) 16);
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
        b97 b97Var = this.f;
        if (b97Var.n != j) {
            b97Var.n = j;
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
            b97 b97Var = this.f;
            if (b97Var.M0 != z) {
                b97Var.M0 = z;
                int i = b97Var.N0;
                if (i > 0) {
                    b97Var.g(0);
                }
                if (i > 1) {
                    b97Var.g(i - 1);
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
