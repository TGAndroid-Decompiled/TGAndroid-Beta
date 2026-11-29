package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class m92 extends ig0 implements tqb {
    public int E;
    public final ImageView s;
    public l92 w;
    public TLRPC.Chat x;
    public boolean y;

    public m92(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(hm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = brb.w0(null, brb.Mi, false);
        this.E = w0;
        imageView.setBackground(brb.f0(w0, 1, -1));
        imageView.setImageResource(2131232578);
        asb.s(imageView, brb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(nd6.M0(2131751531, null));
        boolean z = nd6.a0;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i2 = i | 17;
        if (z) {
            f = 3.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 3.0f;
        }
        addView(imageView, dve.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        fg0 fg0Var = this.d;
        if (nd6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        fg0Var.setPadding(hm.L(f3), 0, hm.L(nd6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str3 = chat.title;
        fg0 fg0Var = this.d;
        fg0Var.k(uw3.m(str3, fg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = de2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = nd6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751323;
                } else {
                    i3 = 2131754872;
                }
                M0 = nd6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(nd6.G(i, str, new Object[0]));
        }
        asb.W(this.e, brb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new tc1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }

    public void setChatDeleteListener(l92 l92Var) {
        this.w = l92Var;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = brb.w0(null, brb.Mi, false);
            ImageView imageView = this.s;
            if (imageView != null && w0 != this.E) {
                this.E = w0;
                brb.F1(imageView.getBackground(), w0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
