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
public abstract class g57 extends FrameLayout implements jr7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final ac6 L;
    public tua M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final c57 S;
    public ul0 T;
    private final Path U;
    public final RectF V;
    public final ysb a;
    public final f57 b;
    public final rg2 c;
    public final z47 d;
    public final bz7 e;
    public final w47 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public d57 y;

    public g57(Context context, long j, long j2, e eVar, ysb ysbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new ac6(this, (byte) 23);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new c57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = ysbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f57 f57Var = new f57(this, context, ysbVar);
        this.b = f57Var;
        rg2 rg2Var = new rg2((byte) 3, this, false);
        this.c = rg2Var;
        rg2Var.i1(1);
        z47 z47Var = new z47(this);
        this.d = z47Var;
        z47Var.O = new a57(this);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 150;
        fd3Var.f = (short) 150;
        fd3Var.g = (short) 150;
        fd3Var.d = (short) 150;
        fd3Var.o = q53.f;
        fd3Var.C = false;
        f57Var.setItemAnimator(fd3Var);
        f57Var.setClipToPadding(false);
        f57Var.setLayoutManager(rg2Var);
        w47 w47Var = new w47(context, j, j2, new b57(this, eVar), ysbVar, h());
        this.f = w47Var;
        ?? bc9Var = new bc9();
        bc9Var.d = null;
        bc9Var.f = false;
        az7 az7Var = new az7(bc9Var, (byte) 0);
        bc9Var.c = w47Var;
        w47Var.B(az7Var);
        this.e = bc9Var;
        f57Var.setAdapter(bc9Var);
        f57Var.setTranslationY(gl.M(6.0f));
        addView(f57Var, uxe.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        z47 z47Var;
        w47 w47Var;
        int height;
        f57 f57Var = this.b;
        if (f57Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            bz7 bz7Var = this.e;
            if (g) {
                if (bz7Var.f) {
                    height = bz7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, f57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (bz7Var.f) {
                    i = bz7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, f57Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            ul0 ul0Var = this.T;
            if (ul0Var != null) {
                ul0Var.setBounds(0, ((int) this.n) - gl.M(5.0f), getMeasuredWidth(), gl.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (f57Var != null && (z47Var = this.d) != null && f57Var.getLayoutManager() == z47Var && (w47Var = this.f) != null && w47Var.S != null) {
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
        z47 z47Var;
        w47 w47Var;
        f57 f57Var = this.b;
        if (f57Var != null && this.c != null) {
            int i2 = 0;
            if (f57Var != null && (z47Var = this.d) != null && f57Var.getLayoutManager() == z47Var && (w47Var = this.f) != null && w47Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                f57Var.setPadding(0, 0, 0, 0);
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
            f57Var.setPadding(M, i, M2, i2);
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
        if (i == nr7.l4) {
            gl.e0(this.b, new mm0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int v0;
        int height;
        ul0 ul0Var = this.T;
        if (ul0Var != null) {
            ul0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        w47 w47Var = this.f;
        if ((w47Var.N() || w47Var.S != null) && ((w47Var.y0 || w47Var.B0 != null) && w47Var.I() == null && w47Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = gl.M(i + 2);
        canvas.save();
        float M = gl.M(6.0f);
        float f = this.n;
        bz7 bz7Var = this.e;
        f57 f57Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (bz7Var.f) {
                height = bz7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, f57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (f57Var.getLayoutManager() == this.d) {
                this.s += gl.M(2.0f);
                M += gl.M(2.0f);
            }
            if (bz7Var.f) {
                i2 = bz7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, f57Var.getTranslationY() + i2) - this.s;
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
            v0 = ctb.v0(ctb.Je, this.a);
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
        jc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        if (layoutManager == rg2Var && rg2Var.t) {
            return true;
        }
        return false;
    }

    public w47 getAdapter() {
        return this.f;
    }

    public b86 getCurrentLayoutManager() {
        jc9 layoutManager = this.b.getLayoutManager();
        rg2 rg2Var = this.c;
        if (layoutManager == rg2Var) {
            return rg2Var;
        }
        return this.d;
    }

    public f57 getListView() {
        return this.b;
    }

    public b86 getNeededLayoutManager() {
        w47 w47Var = this.f;
        if ((!w47Var.N() && w47Var.S == null) || (!w47Var.y0 && w47Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof r98;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                f57 f57Var = this.b;
                jc9 layoutManager = f57Var.getLayoutManager();
                rg2 rg2Var = this.c;
                if (layoutManager == rg2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    rg2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + gl.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = f57Var.computeVerticalScrollOffset() + this.w;
                    }
                    f57Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        ac6 ac6Var = this.L;
        gl.r(ac6Var);
        tua tuaVar = this.M;
        if (tuaVar != null) {
            tuaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        gl.e3(ac6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.l4);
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

    public final void p(d57 d57Var) {
        this.y = d57Var;
        f57 listView = getListView();
        l0 l0Var = new l0(this, d57Var, (byte) 16);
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

    public void setBackgroundDrawable(ul0 ul0Var) {
        this.T = ul0Var;
        ul0Var.s(gl.M(22.0f));
        this.T.r(gl.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        w47 w47Var = this.f;
        if (w47Var.n != j) {
            w47Var.n = j;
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
            w47 w47Var = this.f;
            if (w47Var.M0 != z) {
                w47Var.M0 = z;
                int i = w47Var.N0;
                if (i > 0) {
                    w47Var.g(0);
                }
                if (i > 1) {
                    w47Var.g(i - 1);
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
