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
public final class q7 extends FrameLayout implements v94, tqb {
    public int E;
    public int F;
    public go2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final fn0 a;
    public go2 b;
    public final df0 c;
    public final ImageView d;
    public final TextView e;
    public vi4 f;
    public final c1 h;
    public final wqb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public go2 y;

    public q7(Context context, wqb wqbVar) {
        super(context);
        this.a = new fn0(0, this, r53.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = wqbVar;
        df0 df0Var = new df0(context);
        this.c = df0Var;
        addView(df0Var, dve.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231273);
        addView(imageView, dve.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, dve.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = hm.L(28.0f);
        updateColors();
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, brb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public vi4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(vi4 vi4Var) {
        this.f = vi4Var;
        this.s = false;
        String str = vi4Var.c;
        if (str == null) {
            str = nd6.M0(vi4Var.b, null);
        }
        this.e.setText(str);
        go2 M = brb.M(hm.L(32.0f), vi4Var.a);
        this.b = M;
        int i = brb.Fi;
        wqb wqbVar = this.n;
        brb.z1(M, brb.v0(i, wqbVar), false);
        go2 go2Var = this.b;
        int i2 = brb.Ji;
        brb.z1(go2Var, brb.v0(i2, wqbVar), true);
        byte b = vi4Var.d;
        float f = 16.0f;
        df0 df0Var = this.c;
        if (b == 4) {
            TLObject tLObject = vi4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (aec.h(aec.t0).f().id == user.id) {
                    go2 M2 = brb.M(hm.L(32.0f), 2131231003);
                    int L = hm.L(16.0f);
                    int L2 = hm.L(16.0f);
                    M2.e = L;
                    M2.f = L2;
                    brb.z1(M2, brb.v0(i, wqbVar), false);
                    brb.z1(M2, brb.v0(i2, wqbVar), true);
                    df0Var.setImageDrawable(M2);
                    return;
                }
                df0Var.getImageReceiver().q0(hm.L(16.0f));
                df0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = de2.Y(chat);
                ImageReceiver imageReceiver = df0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int L3 = hm.L(f);
                this.x = L3;
                imageReceiver.q0(L3);
                df0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            go2 M3 = brb.M(hm.L(32.0f), 2131230996);
            int L4 = hm.L(16.0f);
            int L5 = hm.L(16.0f);
            M3.e = L4;
            M3.f = L5;
            brb.z1(M3, brb.v0(i, wqbVar), false);
            brb.z1(M3, brb.v0(i2, wqbVar), true);
            df0Var.setImageDrawable(M3);
            this.y = M3;
            this.E = brb.v0(i, wqbVar);
            this.F = brb.v0(i2, wqbVar);
        } else {
            df0Var.setImageDrawable(this.b);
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
        fn0 fn0Var = this.a;
        if (fn0Var.f != z) {
            c1 c1Var = this.h;
            hm.r(c1Var);
            fn0Var.a(z, true);
            if (z) {
                hm.d3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        float f = this.a.e;
        boolean z = this.r;
        wqb wqbVar = this.n;
        if (z) {
            v0 = brb.p1(0.075f, brb.v0(brb.G6, wqbVar));
        } else {
            v0 = brb.v0(brb.Ti, wqbVar);
        }
        int i = brb.Fi;
        int v02 = brb.v0(i, wqbVar);
        int v03 = brb.v0(brb.G6, wqbVar);
        int i2 = brb.Ji;
        int v04 = brb.v0(i2, wqbVar);
        this.w = co2.f(f, v0, v02);
        this.e.setTextColor(co2.f(f, v03, v04));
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
        int v05 = brb.v0(i, wqbVar);
        int v06 = brb.v0(i2, wqbVar);
        go2 go2Var = this.b;
        if (go2Var != null && (go2Var != this.G || v05 != this.H || v06 != this.I)) {
            brb.z1(go2Var, v05, false);
            brb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        df0 df0Var = this.c;
        df0Var.setAlpha(f3);
        vi4 vi4Var = this.f;
        if (vi4Var != null && vi4Var.d == 7) {
            go2 go2Var2 = this.y;
            if (go2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    brb.z1(go2Var2, v05, false);
                    brb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    df0Var.invalidate();
                }
            } else {
                setData(vi4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
