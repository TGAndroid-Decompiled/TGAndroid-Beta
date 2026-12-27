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
import org.telegram.tgnet.TLRPC;
public final class s7 extends FrameLayout implements ag4, hrd {
    public int H;
    public int I;
    public kr2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final bp0 a;
    public kr2 b;
    public final vg0 c;
    public final ImageView d;
    public final TextView e;
    public eq4 f;
    public final b1 h;
    public final krd n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public kr2 y;

    public s7(Context context, krd krdVar) {
        super(context);
        this.a = new bp0(0, this, d93.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = krdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        addView(vg0Var, tzg.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231278);
        addView(imageView, tzg.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, tzg.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = an.M(28.0f);
        updateColors();
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, ord.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public eq4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(eq4 eq4Var) {
        this.f = eq4Var;
        this.s = false;
        String str = eq4Var.c;
        if (str == null) {
            str = qo6.M0(eq4Var.b, null);
        }
        this.e.setText(str);
        kr2 K = ord.K(an.M(32.0f), eq4Var.a);
        this.b = K;
        int i = ord.xi;
        krd krdVar = this.n;
        ord.A1(K, ord.u0(i, krdVar), false);
        kr2 kr2Var = this.b;
        int i2 = ord.Bi;
        ord.A1(kr2Var, ord.u0(i2, krdVar), true);
        byte b = eq4Var.d;
        float f = 16.0f;
        vg0 vg0Var = this.c;
        if (b == 4) {
            TLObject tLObject = eq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (mfe.h(mfe.w0).f().id == user.id) {
                    kr2 K2 = ord.K(an.M(32.0f), 2131231006);
                    int M = an.M(16.0f);
                    int M2 = an.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    ord.A1(K2, ord.u0(i, krdVar), false);
                    ord.A1(K2, ord.u0(i2, krdVar), true);
                    vg0Var.setImageDrawable(K2);
                    return;
                }
                vg0Var.getImageReceiver().p0(an.M(16.0f));
                vg0Var.getImageReceiver().T(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = yg2.Y(chat);
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = an.M(f);
                this.x = M3;
                imageReceiver.p0(M3);
                vg0Var.getImageReceiver().T(chat, this.b, null);
            }
        } else if (b == 7) {
            kr2 K3 = ord.K(an.M(32.0f), 2131230999);
            int M4 = an.M(16.0f);
            int M5 = an.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            ord.A1(K3, ord.u0(i, krdVar), false);
            ord.A1(K3, ord.u0(i2, krdVar), true);
            vg0Var.setImageDrawable(K3);
            this.y = K3;
            this.H = ord.u0(i, krdVar);
            this.I = ord.u0(i2, krdVar);
        } else {
            vg0Var.setImageDrawable(this.b);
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
        bp0 bp0Var = this.a;
        if (bp0Var.f != z) {
            b1 b1Var = this.h;
            an.r(b1Var);
            bp0Var.a(z, true);
            if (z) {
                an.i3(b1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        krd krdVar = this.n;
        if (z) {
            u0 = ord.q1(0.075f, ord.u0(ord.A6, krdVar));
        } else {
            u0 = ord.u0(ord.Li, krdVar);
        }
        int i = ord.xi;
        int u02 = ord.u0(i, krdVar);
        int u03 = ord.u0(ord.A6, krdVar);
        int i2 = ord.Bi;
        int u04 = ord.u0(i2, krdVar);
        this.w = gr2.f(f, u0, u02);
        this.e.setTextColor(gr2.f(f, u03, u04));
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
        int u05 = ord.u0(i, krdVar);
        int u06 = ord.u0(i2, krdVar);
        kr2 kr2Var = this.b;
        if (kr2Var != null && (kr2Var != this.J || u05 != this.K || u06 != this.L)) {
            ord.A1(kr2Var, u05, false);
            ord.A1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        vg0 vg0Var = this.c;
        vg0Var.setAlpha(f3);
        eq4 eq4Var = this.f;
        if (eq4Var != null && eq4Var.d == 7) {
            kr2 kr2Var2 = this.y;
            if (kr2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    ord.A1(kr2Var2, u05, false);
                    ord.A1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    vg0Var.invalidate();
                }
            } else {
                setData(eq4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
