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
public final class q7 extends FrameLayout implements ta4, ptb {
    public int E;
    public int F;
    public qo2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final dn0 a;
    public qo2 b;
    public final bf0 c;
    public final ImageView d;
    public final TextView e;
    public kk4 f;
    public final c1 h;
    public final stb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public qo2 y;

    public q7(Context context, stb stbVar) {
        super(context);
        this.a = new dn0(0, this, k63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = stbVar;
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        addView(bf0Var, sye.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, sye.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = pl.M(28.0f);
        updateColors();
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, wtb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public kk4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(kk4 kk4Var) {
        this.f = kk4Var;
        this.s = false;
        String str = kk4Var.c;
        if (str == null) {
            str = qf6.M0(kk4Var.b, null);
        }
        this.e.setText(str);
        qo2 M = wtb.M(pl.M(32.0f), kk4Var.a);
        this.b = M;
        int i = wtb.Fi;
        stb stbVar = this.n;
        wtb.z1(M, wtb.v0(i, stbVar), false);
        qo2 qo2Var = this.b;
        int i2 = wtb.Ji;
        wtb.z1(qo2Var, wtb.v0(i2, stbVar), true);
        byte b = kk4Var.d;
        float f = 16.0f;
        bf0 bf0Var = this.c;
        if (b == 4) {
            TLObject tLObject = kk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ygc.h(ygc.t0).f().id == user.id) {
                    qo2 M2 = wtb.M(pl.M(32.0f), 2131231005);
                    int M3 = pl.M(16.0f);
                    int M4 = pl.M(16.0f);
                    M2.e = M3;
                    M2.f = M4;
                    wtb.z1(M2, wtb.v0(i, stbVar), false);
                    wtb.z1(M2, wtb.v0(i2, stbVar), true);
                    bf0Var.setImageDrawable(M2);
                    return;
                }
                bf0Var.getImageReceiver().q0(pl.M(16.0f));
                bf0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = oe2.Y(chat);
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M5 = pl.M(f);
                this.x = M5;
                imageReceiver.q0(M5);
                bf0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            qo2 M6 = wtb.M(pl.M(32.0f), 2131230998);
            int M7 = pl.M(16.0f);
            int M8 = pl.M(16.0f);
            M6.e = M7;
            M6.f = M8;
            wtb.z1(M6, wtb.v0(i, stbVar), false);
            wtb.z1(M6, wtb.v0(i2, stbVar), true);
            bf0Var.setImageDrawable(M6);
            this.y = M6;
            this.E = wtb.v0(i, stbVar);
            this.F = wtb.v0(i2, stbVar);
        } else {
            bf0Var.setImageDrawable(this.b);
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
        dn0 dn0Var = this.a;
        if (dn0Var.f != z) {
            c1 c1Var = this.h;
            pl.r(c1Var);
            dn0Var.a(z, true);
            if (z) {
                pl.f3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        float f = this.a.e;
        boolean z = this.r;
        stb stbVar = this.n;
        if (z) {
            v0 = wtb.p1(0.075f, wtb.v0(wtb.G6, stbVar));
        } else {
            v0 = wtb.v0(wtb.Ti, stbVar);
        }
        int i = wtb.Fi;
        int v02 = wtb.v0(i, stbVar);
        int v03 = wtb.v0(wtb.G6, stbVar);
        int i2 = wtb.Ji;
        int v04 = wtb.v0(i2, stbVar);
        this.w = mo2.f(f, v0, v02);
        this.e.setTextColor(mo2.f(f, v03, v04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != v04) {
            imageView.setColorFilter(v04);
            this.J = imageView.getColorFilter();
            this.K = v04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int v05 = wtb.v0(i, stbVar);
        int v06 = wtb.v0(i2, stbVar);
        qo2 qo2Var = this.b;
        if (qo2Var != null && (qo2Var != this.G || v05 != this.H || v06 != this.I)) {
            wtb.z1(qo2Var, v05, false);
            wtb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        bf0 bf0Var = this.c;
        bf0Var.setAlpha(f3);
        kk4 kk4Var = this.f;
        if (kk4Var != null && kk4Var.d == 7) {
            qo2 qo2Var2 = this.y;
            if (qo2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    wtb.z1(qo2Var2, v05, false);
                    wtb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    bf0Var.invalidate();
                }
            } else {
                setData(kk4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
