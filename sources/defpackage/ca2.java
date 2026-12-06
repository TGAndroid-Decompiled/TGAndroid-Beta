package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ca2 extends lg0 implements kvb {
    public int E;
    public final ImageView s;
    public ba2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ca2(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(ul.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int x0 = svb.x0(null, svb.Ki, false);
        this.E = x0;
        imageView.setBackground(svb.f0(x0, 1, -1));
        imageView.setImageResource(2131232585);
        qwb.s(imageView, svb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(fg6.M0(2131751556, null));
        boolean z = fg6.a0;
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
        addView(imageView, n0f.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        ig0 ig0Var = this.d;
        if (fg6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        ig0Var.setPadding(ul.M(f3), 0, ul.M(fg6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        uc0 uc0Var = this.b;
        uc0Var.p(chat);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(chat, uc0Var);
        String str3 = chat.title;
        ig0 ig0Var = this.d;
        ig0Var.k(yx3.m(str3, ig0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = se2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = fg6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751348;
                } else {
                    i3 = 2131754872;
                }
                M0 = fg6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(fg6.G(i, str, new Object[0]));
        }
        qwb.W(this.e, svb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new xc1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(ba2 ba2Var) {
        this.w = ba2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.Ki, false);
            ImageView imageView = this.s;
            if (imageView != null && x0 != this.E) {
                this.E = x0;
                svb.H1(imageView.getBackground(), x0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
