package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class jc2 extends ci0 implements w6c {
    public int H;
    public final ImageView s;
    public ic2 w;
    public TLRPC.Chat x;
    public boolean y;

    public jc2(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(cn.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = d7c.v0(null, d7c.Ei, false);
        this.H = v0;
        imageView.setBackground(d7c.d0(v0, 1, -1));
        imageView.setImageResource(2131232592);
        f8c.s(imageView, d7c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(uo6.M0(2131751521, null));
        boolean z = uo6.a0;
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
        addView(imageView, eff.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        ai0 ai0Var = this.d;
        if (uo6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        ai0Var.setPadding(cn.M(f3), 0, cn.M(uo6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        le0 le0Var = this.b;
        le0Var.p(chat);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str3 = chat.title;
        ai0 ai0Var = this.d;
        ai0Var.k(s24.m(str3, ai0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = fh2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = uo6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751313;
                } else {
                    i3 = 2131754872;
                }
                M0 = uo6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(uo6.G(i, str, new Object[0]));
        }
        f8c.W(this.e, d7c.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new te1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(ic2 ic2Var) {
        this.w = ic2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                d7c.G1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
