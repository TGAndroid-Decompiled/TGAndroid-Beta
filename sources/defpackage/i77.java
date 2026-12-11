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
public abstract class i77 extends FrameLayout implements nu7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final s76 L;
    public zxa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final e77 S;
    public rm0 T;
    private final Path U;
    public final RectF V;
    public final ewb a;
    public final h77 b;
    public final mh2 c;
    public final b77 d;
    public final a28 e;
    public final y67 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public f77 y;

    public i77(Context context, long j, long j2, e eVar, ewb ewbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new s76(this, (byte) 27);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new e77(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = ewbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(am.M(126.0f), am.q.y * 0.22f);
        h77 h77Var = new h77(this, context, ewbVar);
        this.b = h77Var;
        mh2 mh2Var = new mh2((byte) 3, this, false);
        this.c = mh2Var;
        mh2Var.i1(1);
        b77 b77Var = new b77(this);
        this.d = b77Var;
        b77Var.O = new c77(this);
        he3 he3Var = new he3();
        he3Var.c = (short) 150;
        he3Var.e = (short) 150;
        he3Var.f = (short) 150;
        he3Var.g = (short) 150;
        he3Var.d = (short) 150;
        he3Var.o = r63.f;
        he3Var.C = false;
        h77Var.setItemAnimator(he3Var);
        h77Var.setClipToPadding(false);
        h77Var.setLayoutManager(mh2Var);
        y67 y67Var = new y67(context, j, j2, new d77(this, eVar), ewbVar, h());
        this.f = y67Var;
        ?? df9Var = new df9();
        df9Var.d = null;
        df9Var.f = false;
        z18 z18Var = new z18(df9Var, (byte) 0);
        df9Var.c = y67Var;
        y67Var.B(z18Var);
        this.e = df9Var;
        h77Var.setAdapter(df9Var);
        h77Var.setTranslationY(am.M(6.0f));
        addView(h77Var, b1f.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        b77 b77Var;
        y67 y67Var;
        int height;
        h77 h77Var = this.b;
        if (h77Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            a28 a28Var = this.e;
            if (g) {
                if (a28Var.f) {
                    height = a28Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, h77Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (a28Var.f) {
                    i = a28Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, h77Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            rm0 rm0Var = this.T;
            if (rm0Var != null) {
                rm0Var.setBounds(0, ((int) this.n) - am.M(5.0f), getMeasuredWidth(), am.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.T.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (h77Var != null && (b77Var = this.d) != null && h77Var.getLayoutManager() == b77Var && (y67Var = this.f) != null && y67Var.S != null) {
                    rectF.inset(am.M(2.0f), am.M(2.0f));
                    this.U.addRoundRect(rectF, am.M(20.0f), am.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, am.M(22.0f), am.M(22.0f), Path.Direction.CW);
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
        b77 b77Var;
        y67 y67Var;
        h77 h77Var = this.b;
        if (h77Var != null && this.c != null) {
            int i2 = 0;
            if (h77Var != null && (b77Var = this.d) != null && h77Var.getLayoutManager() == b77Var && (y67Var = this.f) != null && y67Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                h77Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = am.M(f);
            if (z) {
                i = am.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = am.M(f2);
            if (z) {
                i2 = am.M(2.0f);
            }
            h77Var.setPadding(M, i, M2, i2);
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
        if (i == ru7.n4) {
            am.e0(this.b, new jn0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int w0;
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
        y67 y67Var = this.f;
        if ((y67Var.N() || y67Var.S != null) && ((y67Var.y0 || y67Var.B0 != null) && y67Var.I() == null && y67Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = am.M(i + 2);
        canvas.save();
        float M = am.M(6.0f);
        float f = this.n;
        a28 a28Var = this.e;
        h77 h77Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (a28Var.f) {
                height = a28Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, h77Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (h77Var.getLayoutManager() == this.d) {
                this.s += am.M(2.0f);
                M += am.M(2.0f);
            }
            if (a28Var.f) {
                i2 = a28Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, h77Var.getTranslationY() + i2) - this.s;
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
            paint.setShadowLayer(am.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = jwb.w0(jwb.Je, this.a);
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
        RectF rectF = am.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        kf9 layoutManager = this.b.getLayoutManager();
        mh2 mh2Var = this.c;
        if (layoutManager == mh2Var && mh2Var.t) {
            return true;
        }
        return false;
    }

    public y67 getAdapter() {
        return this.f;
    }

    public pa6 getCurrentLayoutManager() {
        kf9 layoutManager = this.b.getLayoutManager();
        mh2 mh2Var = this.c;
        if (layoutManager == mh2Var) {
            return mh2Var;
        }
        return this.d;
    }

    public h77 getListView() {
        return this.b;
    }

    public pa6 getNeededLayoutManager() {
        y67 y67Var = this.f;
        if ((!y67Var.N() && y67Var.S == null) || (!y67Var.y0 && y67Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof uc8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                h77 h77Var = this.b;
                kf9 layoutManager = h77Var.getLayoutManager();
                mh2 mh2Var = this.c;
                if (layoutManager == mh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    mh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + am.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = h77Var.computeVerticalScrollOffset() + this.w;
                    }
                    h77Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        s76 s76Var = this.L;
        am.r(s76Var);
        zxa zxaVar = this.M;
        if (zxaVar != null) {
            zxaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        am.g3(s76Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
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

    public final void p(f77 f77Var) {
        this.y = f77Var;
        h77 listView = getListView();
        l0 l0Var = new l0(this, f77Var, (byte) 16);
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
        rm0Var.s(am.M(22.0f));
        this.T.r(am.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        y67 y67Var = this.f;
        if (y67Var.n != j) {
            y67Var.n = j;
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
            y67 y67Var = this.f;
            if (y67Var.M0 != z) {
                y67Var.M0 = z;
                int i = y67Var.N0;
                if (i > 0) {
                    y67Var.g(0);
                }
                if (i > 1) {
                    y67Var.g(i - 1);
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
