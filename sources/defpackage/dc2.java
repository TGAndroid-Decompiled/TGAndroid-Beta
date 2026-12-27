package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dc2 extends zh0 implements hrd {
    public int H;
    public final ImageView s;
    public cc2 w;
    public TLRPC.Chat x;
    public boolean y;

    public dc2(Context context, krd krdVar) {
        super(context, krdVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(an.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = ord.v0(null, ord.Ei, false);
        this.H = v0;
        imageView.setBackground(ord.d0(v0, 1, -1));
        imageView.setImageResource(2131232592);
        qsd.s(imageView, ord.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(qo6.M0(2131751521, null));
        boolean z = qo6.a0;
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
        addView(imageView, tzg.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        xh0 xh0Var = this.d;
        if (qo6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        xh0Var.setPadding(an.M(f3), 0, an.M(qo6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        je0 je0Var = this.b;
        je0Var.p(chat);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str3 = chat.title;
        xh0 xh0Var = this.d;
        xh0Var.k(p24.m(str3, xh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = yg2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = qo6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751313;
                } else {
                    i3 = 2131754872;
                }
                M0 = qo6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(qo6.G(i, str, new Object[0]));
        }
        qsd.W(this.e, ord.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new pe1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(cc2 cc2Var) {
        this.w = cc2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                ord.G1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
