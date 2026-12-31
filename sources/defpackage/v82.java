package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
public final class v82 extends ah0 implements tue {
    public int H;
    public final ImageView s;
    public u82 w;
    public iqb x;
    public boolean y;

    public v82(Context context, wue wueVar) {
        super(context, wueVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(pm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = ave.v0(null, ave.Ei, false);
        this.H = v0;
        imageView.setBackground(ave.d0(v0, 1, -1));
        imageView.setImageResource(2131232592);
        bwe.s(imageView, ave.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(rf6.M0(2131751521, null));
        boolean z = rf6.a0;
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
        addView(imageView, g2i.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        yg0 yg0Var = this.d;
        if (rf6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        yg0Var.setPadding(pm.M(f3), 0, pm.M(rf6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(iqb iqbVar, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = iqbVar;
        nd0 nd0Var = this.b;
        nd0Var.o(iqbVar);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(iqbVar, nd0Var);
        String str3 = iqbVar.title;
        yg0 yg0Var = this.d;
        yg0Var.k(wx3.m(str3, yg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = gd2.V(iqbVar);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = rf6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751313;
                } else {
                    i3 = 2131754872;
                }
                M0 = rf6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(rf6.G(i, str, new Object[0]));
        }
        bwe.W(this.e, ave.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new sc1(this, iqbVar, (byte) 13));
    }

    public iqb getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(u82 u82Var) {
        this.w = u82Var;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.Ei, false);
            ImageView imageView = this.s;
            if (imageView != null && v0 != this.H) {
                this.H = v0;
                ave.G1(imageView.getBackground(), v0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
