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
public final class rt6 extends o6b {
    public Boolean H;
    public int I;
    public int J;
    public final ev6 K;
    public final yj9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public z04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    public rt6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        this.K = ev6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624201, 120, 120, null);
        frameLayout.addView((View) imageView, mgf.e(120, 120, 1));
        Point point = cn.q;
        if (point.x > point.y && !cn.S1()) {
            i = 8;
        } else {
            i = 0;
        }
        frameLayout.setVisibility(i);
        linearLayout.addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131745675, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView2, mgf.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, mgf.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        dg9.q(textView3, 1, "ResetAccountStatus", 2131745671);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView3, mgf.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(cn.o());
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView4, mgf.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(xo6.M0(2131745675, null));
        textView5.setTypeface(cn.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(cn.M(2.0f), 1.0f);
        textView5.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, mgf.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new e95(this, (byte) 27));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        cn.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override
    public String getHeaderName() {
        return xo6.M0(2131745675, "ResetAccount");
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
        ao8 g = ao8.g();
        dg9.r("ResetAccountInfo", null, 2131745672, new Object[]{xo6.a(g.f("+" + this.r))}, this.c);
        n();
        z04 z04Var = new z04(this, (byte) 25);
        this.h = z04Var;
        cn.h3(z04Var, 1000L);
    }

    public final void n() {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4 = this.y;
        i = ((e) this.K).currentAccount;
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
            textView.setText(xo6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)));
        }
        if (max == 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.H;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        yj9 yj9Var = this.a;
        if (!z) {
            yj9Var.setAutoRepeat(true);
            if (!yj9Var.b()) {
                yj9Var.d();
            }
        } else {
            yj9Var.getAnimatedDrawable().G(0);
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
        this.H = Boolean.valueOf(z);
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        this.b.setTextColor(l8c.v0(null, i, false));
        this.c.setTextColor(l8c.v0(null, i, false));
        this.f.setTextColor(l8c.v0(null, i, false));
        this.e.setTextColor(l8c.v0(null, i, false));
        int v0 = l8c.v0(null, l8c.Fi, false);
        int v02 = l8c.v0(null, l8c.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = cn.M(6.0f);
            textView.setBackground(l8c.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            l8c.G1(textView.getBackground(), v0, false);
            l8c.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
