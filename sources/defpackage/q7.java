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
    public po2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final cn0 a;
    public po2 b;
    public final af0 c;
    public final ImageView d;
    public final TextView e;
    public kk4 f;
    public final c1 h;
    public final stb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public po2 y;

    public q7(Context context, stb stbVar) {
        super(context);
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = stbVar;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        addView(af0Var, tye.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, tye.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, tye.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = ol.M(28.0f);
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, xtb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public kk4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(kk4 kk4Var) {
        this.f = kk4Var;
        this.s = false;
        String str = kk4Var.c;
        if (str == null) {
            str = pf6.M0(kk4Var.b, null);
        }
        this.e.setText(str);
        po2 M = xtb.M(ol.M(32.0f), kk4Var.a);
        this.b = M;
        int i = xtb.Fi;
        stb stbVar = this.n;
        xtb.z1(M, xtb.v0(i, stbVar), false);
        po2 po2Var = this.b;
        int i2 = xtb.Ji;
        xtb.z1(po2Var, xtb.v0(i2, stbVar), true);
        byte b = kk4Var.d;
        float f = 16.0f;
        af0 af0Var = this.c;
        if (b == 4) {
            TLObject tLObject = kk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ygc.h(ygc.t0).f().id == user.id) {
                    po2 M2 = xtb.M(ol.M(32.0f), 2131231005);
                    int M3 = ol.M(16.0f);
                    int M4 = ol.M(16.0f);
                    M2.e = M3;
                    M2.f = M4;
                    xtb.z1(M2, xtb.v0(i, stbVar), false);
                    xtb.z1(M2, xtb.v0(i2, stbVar), true);
                    af0Var.setImageDrawable(M2);
                    return;
                }
                af0Var.getImageReceiver().q0(ol.M(16.0f));
                af0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ne2.Y(chat);
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M5 = ol.M(f);
                this.x = M5;
                imageReceiver.q0(M5);
                af0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            po2 M6 = xtb.M(ol.M(32.0f), 2131230998);
            int M7 = ol.M(16.0f);
            int M8 = ol.M(16.0f);
            M6.e = M7;
            M6.f = M8;
            xtb.z1(M6, xtb.v0(i, stbVar), false);
            xtb.z1(M6, xtb.v0(i2, stbVar), true);
            af0Var.setImageDrawable(M6);
            this.y = M6;
            this.E = xtb.v0(i, stbVar);
            this.F = xtb.v0(i2, stbVar);
        } else {
            af0Var.setImageDrawable(this.b);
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
        cn0 cn0Var = this.a;
        if (cn0Var.f != z) {
            c1 c1Var = this.h;
            ol.r(c1Var);
            cn0Var.a(z, true);
            if (z) {
                ol.e3(c1Var, 2000L);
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
            v0 = xtb.p1(0.075f, xtb.v0(xtb.G6, stbVar));
        } else {
            v0 = xtb.v0(xtb.Ti, stbVar);
        }
        int i = xtb.Fi;
        int v02 = xtb.v0(i, stbVar);
        int v03 = xtb.v0(xtb.G6, stbVar);
        int i2 = xtb.Ji;
        int v04 = xtb.v0(i2, stbVar);
        this.w = lo2.f(f, v0, v02);
        this.e.setTextColor(lo2.f(f, v03, v04));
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
        int v05 = xtb.v0(i, stbVar);
        int v06 = xtb.v0(i2, stbVar);
        po2 po2Var = this.b;
        if (po2Var != null && (po2Var != this.G || v05 != this.H || v06 != this.I)) {
            xtb.z1(po2Var, v05, false);
            xtb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        af0 af0Var = this.c;
        af0Var.setAlpha(f3);
        kk4 kk4Var = this.f;
        if (kk4Var != null && kk4Var.d == 7) {
            po2 po2Var2 = this.y;
            if (po2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    xtb.z1(po2Var2, v05, false);
                    xtb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    af0Var.invalidate();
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
