package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class k92 extends sf0 implements xsb {
    public int E;
    public final ImageView s;
    public j92 w;
    public TLRPC.Chat x;
    public boolean y;

    public k92(Context context, atb atbVar) {
        super(context, atbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(gl.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = etb.w0(null, etb.Mi, false);
        this.E = w0;
        imageView.setBackground(etb.f0(w0, 1, -1));
        imageView.setImageResource(2131232581);
        cub.s(imageView, etb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ue6.M0(2131751555, null));
        boolean z = ue6.a0;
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
        addView(imageView, vxe.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        pf0 pf0Var = this.d;
        if (ue6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        pf0Var.setPadding(gl.M(f3), 0, gl.M(ue6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        bc0 bc0Var = this.b;
        bc0Var.p(chat);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(chat, bc0Var);
        String str3 = chat.title;
        pf0 pf0Var = this.d;
        pf0Var.k(yw3.m(str3, pf0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ae2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = ue6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751347;
                } else {
                    i3 = 2131754872;
                }
                M0 = ue6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(ue6.G(i, str, new Object[0]));
        }
        cub.W(this.e, etb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new fc1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(j92 j92Var) {
        this.w = j92Var;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = etb.w0(null, etb.Mi, false);
            ImageView imageView = this.s;
            if (imageView != null && w0 != this.E) {
                this.E = w0;
                etb.F1(imageView.getBackground(), w0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
