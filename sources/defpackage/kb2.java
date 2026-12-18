package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kb2 extends bh0 implements c6c {
    public int H;
    public final ImageView s;
    public jb2 w;
    public TLRPC.Chat x;
    public boolean y;

    public kb2(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(cm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = j6c.v0(null, j6c.Ei, false);
        this.H = v0;
        imageView.setBackground(j6c.c0(v0, 1, -1));
        imageView.setImageResource(2131232591);
        m7c.s(imageView, j6c.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(on6.M0(2131751557, null));
        boolean z = on6.a0;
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
        addView(imageView, zdf.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        zg0 zg0Var = this.d;
        if (on6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        zg0Var.setPadding(cm.M(f3), 0, cm.M(on6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        ld0 ld0Var = this.b;
        ld0Var.p(chat);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(chat, ld0Var);
        String str3 = chat.title;
        zg0 zg0Var = this.d;
        zg0Var.k(m14.m(str3, zg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = dg2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = on6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751349;
                } else {
                    i3 = 2131754872;
                }
                M0 = on6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(on6.G(i, str, new Object[0]));
        }
        m7c.W(this.e, j6c.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new wd1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(jb2 jb2Var) {
        this.w = jb2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                j6c.F1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
