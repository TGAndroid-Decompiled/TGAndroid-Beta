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
public final class s7 extends FrameLayout implements hg4, e8c {
    public int H;
    public int I;
    public sr2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final fp0 a;
    public sr2 b;
    public final yg0 c;
    public final ImageView d;
    public final TextView e;
    public nq4 f;
    public final b1 h;
    public final h8c n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public sr2 y;

    public s7(Context context, h8c h8cVar) {
        super(context);
        this.a = new fp0(0, this, m93.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        addView(yg0Var, mgf.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231278);
        addView(imageView, mgf.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, mgf.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = cn.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, l8c.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public nq4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(nq4 nq4Var) {
        this.f = nq4Var;
        this.s = false;
        String str = nq4Var.c;
        if (str == null) {
            str = xo6.M0(nq4Var.b, null);
        }
        this.e.setText(str);
        sr2 K = l8c.K(cn.M(32.0f), nq4Var.a);
        this.b = K;
        int i = l8c.xi;
        h8c h8cVar = this.n;
        l8c.A1(K, l8c.u0(i, h8cVar), false);
        sr2 sr2Var = this.b;
        int i2 = l8c.Bi;
        l8c.A1(sr2Var, l8c.u0(i2, h8cVar), true);
        byte b = nq4Var.d;
        float f = 16.0f;
        yg0 yg0Var = this.c;
        if (b == 4) {
            TLObject tLObject = nq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (hwc.h(hwc.w0).f().id == user.id) {
                    sr2 K2 = l8c.K(cn.M(32.0f), 2131231006);
                    int M = cn.M(16.0f);
                    int M2 = cn.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    l8c.A1(K2, l8c.u0(i, h8cVar), false);
                    l8c.A1(K2, l8c.u0(i2, h8cVar), true);
                    yg0Var.setImageDrawable(K2);
                    return;
                }
                yg0Var.getImageReceiver().p0(cn.M(16.0f));
                yg0Var.getImageReceiver().T(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = hh2.Y(chat);
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = cn.M(f);
                this.x = M3;
                imageReceiver.p0(M3);
                yg0Var.getImageReceiver().T(chat, this.b, null);
            }
        } else if (b == 7) {
            sr2 K3 = l8c.K(cn.M(32.0f), 2131230999);
            int M4 = cn.M(16.0f);
            int M5 = cn.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            l8c.A1(K3, l8c.u0(i, h8cVar), false);
            l8c.A1(K3, l8c.u0(i2, h8cVar), true);
            yg0Var.setImageDrawable(K3);
            this.y = K3;
            this.H = l8c.u0(i, h8cVar);
            this.I = l8c.u0(i2, h8cVar);
        } else {
            yg0Var.setImageDrawable(this.b);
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
        fp0 fp0Var = this.a;
        if (fp0Var.f != z) {
            b1 b1Var = this.h;
            cn.r(b1Var);
            fp0Var.a(z, true);
            if (z) {
                cn.h3(b1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        h8c h8cVar = this.n;
        if (z) {
            u0 = l8c.q1(0.075f, l8c.u0(l8c.A6, h8cVar));
        } else {
            u0 = l8c.u0(l8c.Li, h8cVar);
        }
        int i = l8c.xi;
        int u02 = l8c.u0(i, h8cVar);
        int u03 = l8c.u0(l8c.A6, h8cVar);
        int i2 = l8c.Bi;
        int u04 = l8c.u0(i2, h8cVar);
        this.w = or2.f(f, u0, u02);
        this.e.setTextColor(or2.f(f, u03, u04));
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
        int u05 = l8c.u0(i, h8cVar);
        int u06 = l8c.u0(i2, h8cVar);
        sr2 sr2Var = this.b;
        if (sr2Var != null && (sr2Var != this.J || u05 != this.K || u06 != this.L)) {
            l8c.A1(sr2Var, u05, false);
            l8c.A1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        yg0 yg0Var = this.c;
        yg0Var.setAlpha(f3);
        nq4 nq4Var = this.f;
        if (nq4Var != null && nq4Var.d == 7) {
            sr2 sr2Var2 = this.y;
            if (sr2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    l8c.A1(sr2Var2, u05, false);
                    l8c.A1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    yg0Var.invalidate();
                }
            } else {
                setData(nq4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
