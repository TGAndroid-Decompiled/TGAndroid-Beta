package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ea2 extends qg0 implements bwb {
    public int E;
    public final ImageView s;
    public da2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ea2(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(am.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int x0 = jwb.x0(null, jwb.Ki, false);
        this.E = x0;
        imageView.setBackground(jwb.f0(x0, 1, -1));
        imageView.setImageResource(2131232587);
        hxb.s(imageView, jwb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(jh6.M0(2131751557, null));
        boolean z = jh6.a0;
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
        addView(imageView, b1f.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        ng0 ng0Var = this.d;
        if (jh6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        ng0Var.setPadding(am.M(f3), 0, am.M(jh6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        int M = am.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str3 = chat.title;
        ng0 ng0Var = this.d;
        ng0Var.k(ay3.m(str3, ng0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ve2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = jh6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751349;
                } else {
                    i3 = 2131754872;
                }
                M0 = jh6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(jh6.G(i, str, new Object[0]));
        }
        hxb.W(this.e, jwb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new cd1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(da2 da2Var) {
        this.w = da2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.Ki, false);
            ImageView imageView = this.s;
            if (imageView != null && x0 != this.E) {
                this.E = x0;
                jwb.H1(imageView.getBackground(), x0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
