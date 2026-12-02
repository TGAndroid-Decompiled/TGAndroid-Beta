package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class fk6 extends vsa {
    public Boolean E;
    public int F;
    public int G;
    public final sl6 H;
    public final o79 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public fw3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    public fk6(sl6 sl6Var, Context context) {
        super(context);
        int i;
        this.H = sl6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624186, 120, 120, null);
        frameLayout.addView((View) imageView, tye.e(120, 120, 1));
        Point point = ol.q;
        if (point.x > point.y && !ol.P1()) {
            i = 8;
        } else {
            i = 0;
        }
        frameLayout.setVisibility(i);
        linearLayout.addView(frameLayout, tye.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131745831, null));
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(textView, tye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(textView2, tye.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, tye.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        dn9.q(textView3, 1, "ResetAccountStatus", 2131745827);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, tye.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ol.o());
        textView4.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView4, tye.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(pf6.M0(2131745831, null));
        textView5.setTypeface(ol.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(ol.M(2.0f), 1.0f);
        textView5.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, tye.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new ne5(this, (byte) 22));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        ol.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override
    public String getHeaderName() {
        return pf6.M0(2131745831, "ResetAccount");
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.n = bundle;
        this.r = bundle.getString("phoneFormated");
        this.s = bundle.getString("phoneHash");
        this.w = bundle.getString("code");
        this.x = bundle.getInt("startTime");
        this.y = bundle.getInt("waitTime");
        fc8 f = fc8.f();
        dn9.r("ResetAccountInfo", null, 2131745828, new Object[]{pf6.a(f.e("+" + this.r))}, this.c);
        n();
        fw3 fw3Var = new fw3(this, (byte) 25);
        this.h = fw3Var;
        ol.e3(fw3Var, 1000L);
    }

    public final void n() {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4 = this.y;
        i = ((e) this.H).currentAccount;
        int currentTime = i4 - (ConnectionsManager.getInstance(i).getCurrentTime() - this.x);
        int i5 = 0;
        int max = Math.max(0, currentTime);
        int i6 = max / 86400;
        int round = Math.round(max / 86400.0f);
        int i7 = max / 3600;
        int i8 = (max / 60) % 60;
        int i9 = max % 60;
        TextView textView = this.e;
        if (i6 >= 2) {
            textView.setText(pf6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)));
        }
        if (max == 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.E;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        o79 o79Var = this.a;
        if (!z) {
            o79Var.setAutoRepeat(true);
            if (!o79Var.b()) {
                o79Var.d();
            }
        } else {
            o79Var.getAnimatedDrawable().F(0);
        }
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        if (z) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        this.f.setVisibility(i3);
        if (!z) {
            i5 = 4;
        }
        this.d.setVisibility(i5);
        this.E = Boolean.valueOf(z);
    }

    @Override
    public final void updateColors() {
        int i = xtb.G6;
        this.b.setTextColor(xtb.w0(null, i, false));
        this.c.setTextColor(xtb.w0(null, i, false));
        this.f.setTextColor(xtb.w0(null, i, false));
        this.e.setTextColor(xtb.w0(null, i, false));
        int w0 = xtb.w0(null, xtb.Ni, false);
        int w02 = xtb.w0(null, xtb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = ol.M(6.0f);
            textView.setBackground(xtb.i0(M, M, M, M, w0, w02, w02));
        } else if (w0 != this.F || w02 != this.G) {
            xtb.F1(textView.getBackground(), w0, false);
            xtb.F1(textView.getBackground(), w02, true);
        }
        this.F = w0;
        this.G = w02;
    }
}
