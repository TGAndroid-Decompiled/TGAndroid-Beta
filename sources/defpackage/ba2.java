package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
public final class ba2 extends gh0 implements tie {
    public int H;
    public final ImageView s;
    public aa2 w;
    public tub x;
    public boolean y;

    public ba2(Context context, wie wieVar) {
        super(context, wieVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(nm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = aje.v0(null, aje.Ei, false);
        this.H = v0;
        imageView.setBackground(aje.d0(v0, 1, -1));
        imageView.setImageResource(2131232592);
        cke.s(imageView, aje.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ki6.M0(2131751521, null));
        boolean z = ki6.a0;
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
        addView(imageView, nqh.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        eh0 eh0Var = this.d;
        if (ki6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        eh0Var.setPadding(nm.M(f3), 0, nm.M(ki6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(tub tubVar, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = tubVar;
        sd0 sd0Var = this.b;
        sd0Var.o(tubVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(tubVar, sd0Var);
        String str3 = tubVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(nz3.m(str3, eh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = pe2.V(tubVar);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = ki6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751313;
                } else {
                    i3 = 2131754872;
                }
                M0 = ki6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(ki6.G(i, str, new Object[0]));
        }
        cke.W(this.e, aje.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new gd1(this, tubVar, (byte) 14));
    }

    public tub getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(aa2 aa2Var) {
        this.w = aa2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                aje.G1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
