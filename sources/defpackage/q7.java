package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class q7 extends FrameLayout implements lc4, rle {
    public int H;
    public int I;
    public wo2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final fo0 a;
    public wo2 b;
    public final cg0 c;
    public final ImageView d;
    public final TextView e;
    public lm4 f;
    public final b1 h;
    public final ule n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public wo2 y;

    public q7(Context context, ule uleVar) {
        super(context);
        this.a = new fo0(0, this, i63.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = uleVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        addView(cg0Var, euh.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231278);
        addView(imageView, euh.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, euh.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = nm.M(28.0f);
        updateColors();
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, yle.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public lm4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(lm4 lm4Var) {
        this.f = lm4Var;
        this.s = false;
        String str = lm4Var.c;
        if (str == null) {
            str = fj6.M0(lm4Var.b, null);
        }
        this.e.setText(str);
        wo2 K = yle.K(nm.M(32.0f), lm4Var.a);
        this.b = K;
        int i = yle.xi;
        ule uleVar = this.n;
        yle.A1(K, yle.u0(i, uleVar), false);
        wo2 wo2Var = this.b;
        int i2 = yle.Bi;
        yle.A1(wo2Var, yle.u0(i2, uleVar), true);
        byte b = lm4Var.d;
        float f = 16.0f;
        cg0 cg0Var = this.c;
        if (b == 4) {
            TLObject tLObject = lm4Var.f;
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                if (t9f.h(t9f.w0).f().id == k2dVar.id) {
                    wo2 K2 = yle.K(nm.M(32.0f), 2131231006);
                    int M = nm.M(16.0f);
                    int M2 = nm.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    yle.A1(K2, yle.u0(i, uleVar), false);
                    yle.A1(K2, yle.u0(i2, uleVar), true);
                    cg0Var.setImageDrawable(K2);
                    return;
                }
                cg0Var.getImageReceiver().o0(nm.M(16.0f));
                cg0Var.getImageReceiver().S(k2dVar, this.b, null);
            } else if (tLObject instanceof bxb) {
                bxb bxbVar = (bxb) tLObject;
                this.s = qe2.Y(bxbVar);
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = nm.M(f);
                this.x = M3;
                imageReceiver.o0(M3);
                cg0Var.getImageReceiver().S(bxbVar, this.b, null);
            }
        } else if (b == 7) {
            wo2 K3 = yle.K(nm.M(32.0f), 2131230999);
            int M4 = nm.M(16.0f);
            int M5 = nm.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            yle.A1(K3, yle.u0(i, uleVar), false);
            yle.A1(K3, yle.u0(i2, uleVar), true);
            cg0Var.setImageDrawable(K3);
            this.y = K3;
            this.H = yle.u0(i, uleVar);
            this.I = yle.u0(i2, uleVar);
        } else {
            cg0Var.setImageDrawable(this.b);
        }
    }

    public void setExpanded(boolean z) {
        TextView textView = this.e;
        if (z) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        setSelectedForDelete(false);
    }

    public void setSelectedForDelete(boolean z) {
        fo0 fo0Var = this.a;
        if (fo0Var.f != z) {
            b1 b1Var = this.h;
            nm.r(b1Var);
            fo0Var.a(z, true);
            if (z) {
                nm.i3(b1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        ule uleVar = this.n;
        if (z) {
            u0 = yle.q1(0.075f, yle.u0(yle.A6, uleVar));
        } else {
            u0 = yle.u0(yle.Li, uleVar);
        }
        int i = yle.xi;
        int u02 = yle.u0(i, uleVar);
        int u03 = yle.u0(yle.A6, uleVar);
        int i2 = yle.Bi;
        int u04 = yle.u0(i2, uleVar);
        this.w = so2.f(f, u0, u02);
        this.e.setTextColor(so2.f(f, u03, u04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.M || this.N != u04) {
            imageView.setColorFilter(u04);
            this.M = imageView.getColorFilter();
            this.N = u04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u05 = yle.u0(i, uleVar);
        int u06 = yle.u0(i2, uleVar);
        wo2 wo2Var = this.b;
        if (wo2Var != null && (wo2Var != this.J || u05 != this.K || u06 != this.L)) {
            yle.A1(wo2Var, u05, false);
            yle.A1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        cg0 cg0Var = this.c;
        cg0Var.setAlpha(f3);
        lm4 lm4Var = this.f;
        if (lm4Var != null && lm4Var.d == 7) {
            wo2 wo2Var2 = this.y;
            if (wo2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    yle.A1(wo2Var2, u05, false);
                    yle.A1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    cg0Var.invalidate();
                }
            } else {
                setData(lm4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
