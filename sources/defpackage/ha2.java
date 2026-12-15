package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ha2 extends qg0 implements oxb {
    public int E;
    public final ImageView s;
    public ga2 w;
    public TLRPC.Chat x;
    public boolean y;

    public ha2(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = vxb.v0(null, vxb.Ei, false);
        this.E = v0;
        imageView.setBackground(vxb.c0(v0, 1, -1));
        imageView.setImageResource(2131232587);
        xyb.s(imageView, vxb.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(fi6.M0(2131751557, null));
        boolean z = fi6.a0;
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
        addView(imageView, x2f.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        og0 og0Var = this.d;
        if (fi6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        og0Var.setPadding(bm.M(f3), 0, bm.M(fi6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        ad0 ad0Var = this.b;
        ad0Var.p(chat);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(chat, ad0Var);
        String str3 = chat.title;
        og0 og0Var = this.d;
        og0Var.k(oy3.m(str3, og0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = bf2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = fi6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751349;
                } else {
                    i3 = 2131754872;
                }
                M0 = fi6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(fi6.G(i, str, new Object[0]));
        }
        xyb.W(this.e, vxb.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new fd1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(ga2 ga2Var) {
        this.w = ga2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = vxb.v0(null, vxb.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.E) {
                this.E = v0;
                vxb.F1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
