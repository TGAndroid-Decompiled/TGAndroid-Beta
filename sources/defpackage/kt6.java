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
public final class kt6 extends h6b {
    public Boolean H;
    public int I;
    public int J;
    public final xu6 K;
    public final tj9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public u04 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    public kt6(xu6 xu6Var, Context context) {
        super(context);
        int i;
        this.K = xu6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624201, 120, 120, null);
        frameLayout.addView((View) imageView, tzg.e(120, 120, 1));
        Point point = an.q;
        if (point.x > point.y && !an.S1()) {
            i = 8;
        } else {
            i = 0;
        }
        frameLayout.setVisibility(i);
        linearLayout.addView(frameLayout, tzg.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131745678, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView2, tzg.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, tzg.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        de9.p(textView3, 1, "ResetAccountStatus", 2131745674);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, tzg.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(an.o());
        textView4.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView4, tzg.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(qo6.M0(2131745678, null));
        textView5.setTypeface(an.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(an.M(2.0f), 1.0f);
        textView5.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, tzg.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new t75(this, (byte) 28));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        an.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override
    public String getHeaderName() {
        return qo6.M0(2131745678, "ResetAccount");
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
        wn8 g = wn8.g();
        de9.q("ResetAccountInfo", null, 2131745675, new Object[]{qo6.a(g.f("+" + this.r))}, this.c);
        n();
        u04 u04Var = new u04(this, (byte) 25);
        this.h = u04Var;
        an.i3(u04Var, 1000L);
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
            textView.setText(qo6.G(round, "Days", new Object[0]));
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
        tj9 tj9Var = this.a;
        if (!z) {
            tj9Var.setAutoRepeat(true);
            if (!tj9Var.b()) {
                tj9Var.d();
            }
        } else {
            tj9Var.getAnimatedDrawable().G(0);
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
        int i = ord.A6;
        this.b.setTextColor(ord.v0(null, i, false));
        this.c.setTextColor(ord.v0(null, i, false));
        this.f.setTextColor(ord.v0(null, i, false));
        this.e.setTextColor(ord.v0(null, i, false));
        int v0 = ord.v0(null, ord.Fi, false);
        int v02 = ord.v0(null, ord.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = an.M(6.0f);
            textView.setBackground(ord.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            ord.G1(textView.getBackground(), v0, false);
            ord.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
