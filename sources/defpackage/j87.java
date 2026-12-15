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
public abstract class j87 extends FrameLayout implements qv7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final g76 L;
    public pza M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final f87 S;
    public rm0 T;
    private final Path U;
    public final RectF V;
    public final cyb a;
    public final i87 b;
    public final wh2 c;
    public final c87 d;
    public final j38 e;
    public final z77 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public g87 y;

    public j87(Context context, long j, long j2, e eVar, cyb cybVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new g76(this, (byte) 29);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new f87(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = cybVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        i87 i87Var = new i87(this, context, cybVar);
        this.b = i87Var;
        wh2 wh2Var = new wh2((byte) 3, this, false);
        this.c = wh2Var;
        wh2Var.i1(1);
        c87 c87Var = new c87(this);
        this.d = c87Var;
        c87Var.O = new d87(this);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 150;
        ve3Var.f = (short) 150;
        ve3Var.g = (short) 150;
        ve3Var.d = (short) 150;
        ve3Var.o = f73.f;
        ve3Var.C = false;
        i87Var.setItemAnimator(ve3Var);
        i87Var.setClipToPadding(false);
        i87Var.setLayoutManager(wh2Var);
        z77 z77Var = new z77(context, j, j2, new e87(this, eVar), cybVar, h());
        this.f = z77Var;
        ?? lg9Var = new lg9();
        lg9Var.d = null;
        lg9Var.f = false;
        hc5 hc5Var = new hc5(lg9Var, (byte) 1);
        lg9Var.c = z77Var;
        z77Var.B(hc5Var);
        this.e = lg9Var;
        i87Var.setAdapter(lg9Var);
        i87Var.setTranslationY(bm.M(6.0f));
        addView(i87Var, l3f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        c87 c87Var;
        z77 z77Var;
        int height;
        i87 i87Var = this.b;
        if (i87Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            j38 j38Var = this.e;
            if (g) {
                if (j38Var.f) {
                    height = j38Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, i87Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (j38Var.f) {
                    i = j38Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, i87Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            rm0 rm0Var = this.T;
            if (rm0Var != null) {
                rm0Var.setBounds(0, ((int) this.n) - bm.M(5.0f), getMeasuredWidth(), bm.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.T.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (i87Var != null && (c87Var = this.d) != null && i87Var.getLayoutManager() == c87Var && (z77Var = this.f) != null && z77Var.S != null) {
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
        c87 c87Var;
        z77 z77Var;
        i87 i87Var = this.b;
        if (i87Var != null && this.c != null) {
            int i2 = 0;
            if (i87Var != null && (c87Var = this.d) != null && i87Var.getLayoutManager() == c87Var && (z77Var = this.f) != null && z77Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                i87Var.setPadding(0, 0, 0, 0);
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
            i87Var.setPadding(M, i, M2, i2);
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
        if (i == uv7.n4) {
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
        z77 z77Var = this.f;
        if ((z77Var.N() || z77Var.S != null) && ((z77Var.y0 || z77Var.B0 != null) && z77Var.I() == null && z77Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = bm.M(i + 2);
        canvas.save();
        float M = bm.M(6.0f);
        float f = this.n;
        j38 j38Var = this.e;
        i87 i87Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (j38Var.f) {
                height = j38Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, i87Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (i87Var.getLayoutManager() == this.d) {
                this.s += bm.M(2.0f);
                M += bm.M(2.0f);
            }
            if (j38Var.f) {
                i2 = j38Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, i87Var.getTranslationY() + i2) - this.s;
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
            u0 = gyb.u0(gyb.De, this.a);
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
        sg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var && wh2Var.t) {
            return true;
        }
        return false;
    }

    public z77 getAdapter() {
        return this.f;
    }

    public qb6 getCurrentLayoutManager() {
        sg9 layoutManager = this.b.getLayoutManager();
        wh2 wh2Var = this.c;
        if (layoutManager == wh2Var) {
            return wh2Var;
        }
        return this.d;
    }

    public i87 getListView() {
        return this.b;
    }

    public qb6 getNeededLayoutManager() {
        z77 z77Var = this.f;
        if ((!z77Var.N() && z77Var.S == null) || (!z77Var.y0 && z77Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof ce8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                i87 i87Var = this.b;
                sg9 layoutManager = i87Var.getLayoutManager();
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
                        computeVerticalScrollOffset = i87Var.computeVerticalScrollOffset() + this.w;
                    }
                    i87Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        g76 g76Var = this.L;
        bm.r(g76Var);
        pza pzaVar = this.M;
        if (pzaVar != null) {
            pzaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        bm.g3(g76Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.e().n(this, uv7.n4);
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

    public final void p(g87 g87Var) {
        this.y = g87Var;
        i87 listView = getListView();
        l0 l0Var = new l0(this, g87Var, (byte) 16);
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
        z77 z77Var = this.f;
        if (z77Var.n != j) {
            z77Var.n = j;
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
            z77 z77Var = this.f;
            if (z77Var.M0 != z) {
                z77Var.M0 = z;
                int i = z77Var.N0;
                if (i > 0) {
                    z77Var.g(0);
                }
                if (i > 1) {
                    z77Var.g(i - 1);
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
