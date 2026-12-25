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
public final class s7 extends FrameLayout implements fg4, w6c {
    public int H;
    public int I;
    public qr2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final ep0 a;
    public qr2 b;
    public final yg0 c;
    public final ImageView d;
    public final TextView e;
    public lq4 f;
    public final b1 h;
    public final z6c n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public qr2 y;

    public s7(Context context, z6c z6cVar) {
        super(context);
        this.a = new ep0(0, this, k93.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        addView(yg0Var, eff.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231278);
        addView(imageView, eff.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, eff.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = cn.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, d7c.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public lq4 getFilter() {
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

    public void setData(lq4 lq4Var) {
        this.f = lq4Var;
        this.s = false;
        String str = lq4Var.c;
        if (str == null) {
            str = uo6.M0(lq4Var.b, null);
        }
        this.e.setText(str);
        qr2 K = d7c.K(cn.M(32.0f), lq4Var.a);
        this.b = K;
        int i = d7c.xi;
        z6c z6cVar = this.n;
        d7c.A1(K, d7c.u0(i, z6cVar), false);
        qr2 qr2Var = this.b;
        int i2 = d7c.Bi;
        d7c.A1(qr2Var, d7c.u0(i2, z6cVar), true);
        byte b = lq4Var.d;
        float f = 16.0f;
        yg0 yg0Var = this.c;
        if (b == 4) {
            TLObject tLObject = lq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (yuc.h(yuc.w0).f().id == user.id) {
                    qr2 K2 = d7c.K(cn.M(32.0f), 2131231006);
                    int M = cn.M(16.0f);
                    int M2 = cn.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    d7c.A1(K2, d7c.u0(i, z6cVar), false);
                    d7c.A1(K2, d7c.u0(i2, z6cVar), true);
                    yg0Var.setImageDrawable(K2);
                    return;
                }
                yg0Var.getImageReceiver().p0(cn.M(16.0f));
                yg0Var.getImageReceiver().T(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = fh2.Y(chat);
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
            qr2 K3 = d7c.K(cn.M(32.0f), 2131230999);
            int M4 = cn.M(16.0f);
            int M5 = cn.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            d7c.A1(K3, d7c.u0(i, z6cVar), false);
            d7c.A1(K3, d7c.u0(i2, z6cVar), true);
            yg0Var.setImageDrawable(K3);
            this.y = K3;
            this.H = d7c.u0(i, z6cVar);
            this.I = d7c.u0(i2, z6cVar);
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
        ep0 ep0Var = this.a;
        if (ep0Var.f != z) {
            b1 b1Var = this.h;
            cn.r(b1Var);
            ep0Var.a(z, true);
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
        z6c z6cVar = this.n;
        if (z) {
            u0 = d7c.q1(0.075f, d7c.u0(d7c.A6, z6cVar));
        } else {
            u0 = d7c.u0(d7c.Li, z6cVar);
        }
        int i = d7c.xi;
        int u02 = d7c.u0(i, z6cVar);
        int u03 = d7c.u0(d7c.A6, z6cVar);
        int i2 = d7c.Bi;
        int u04 = d7c.u0(i2, z6cVar);
        this.w = mr2.f(f, u0, u02);
        this.e.setTextColor(mr2.f(f, u03, u04));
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
        int u05 = d7c.u0(i, z6cVar);
        int u06 = d7c.u0(i2, z6cVar);
        qr2 qr2Var = this.b;
        if (qr2Var != null && (qr2Var != this.J || u05 != this.K || u06 != this.L)) {
            d7c.A1(qr2Var, u05, false);
            d7c.A1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        yg0 yg0Var = this.c;
        yg0Var.setAlpha(f3);
        lq4 lq4Var = this.f;
        if (lq4Var != null && lq4Var.d == 7) {
            qr2 qr2Var2 = this.y;
            if (qr2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    d7c.A1(qr2Var2, u05, false);
                    d7c.A1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    yg0Var.invalidate();
                }
            } else {
                setData(lq4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
