package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
public final class ca2 extends gh0 implements rle {
    public int H;
    public final ImageView s;
    public ba2 w;
    public bxb x;
    public boolean y;

    public ca2(Context context, ule uleVar) {
        super(context, uleVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(nm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = yle.v0(null, yle.Ei, false);
        this.H = v0;
        imageView.setBackground(yle.d0(v0, 1, -1));
        imageView.setImageResource(2131232592);
        ane.s(imageView, yle.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(fj6.M0(2131751521, null));
        boolean z = fj6.a0;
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
        addView(imageView, euh.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        eh0 eh0Var = this.d;
        if (fj6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        eh0Var.setPadding(nm.M(f3), 0, nm.M(fj6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(bxb bxbVar, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = bxbVar;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str3 = bxbVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(oz3.m(str3, eh0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = qe2.V(bxbVar);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = fj6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751313;
                } else {
                    i3 = 2131754872;
                }
                M0 = fj6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(fj6.G(i, str, new Object[0]));
        }
        ane.W(this.e, yle.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new hd1(this, bxbVar, (byte) 14));
    }

    public bxb getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(ba2 ba2Var) {
        this.w = ba2Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                yle.G1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
