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
public final class gs6 extends r4b {
    public Boolean H;
    public int I;
    public int J;
    public final ut6 K;
    public final ei9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public rz3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    public gs6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        this.K = ut6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624200, 120, 120, null);
        frameLayout.addView((View) imageView, zdf.e(120, 120, 1));
        Point point = cm.q;
        if (point.x > point.y && !cm.R1()) {
            i = 8;
        } else {
            i = 0;
        }
        frameLayout.setVisibility(i);
        linearLayout.addView(frameLayout, zdf.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131745720, null));
        textView.setGravity(17);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        linearLayout.addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, zdf.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, zdf.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        le9.q(textView3, 1, "ResetAccountStatus", 2131745716);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView3, zdf.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(cm.o());
        textView4.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView4, zdf.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(on6.M0(2131745720, null));
        textView5.setTypeface(cm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(cm.M(2.0f), 1.0f);
        textView5.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, zdf.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new ck5(this, (byte) 26));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.K.G1(true, true);
        cm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override
    public String getHeaderName() {
        return on6.M0(2131745720, "ResetAccount");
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
        om8 g = om8.g();
        le9.r("ResetAccountInfo", null, 2131745717, new Object[]{on6.a(g.f("+" + this.r))}, this.c);
        n();
        rz3 rz3Var = new rz3(this, (byte) 25);
        this.h = rz3Var;
        cm.g3(rz3Var, 1000L);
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
            textView.setText(on6.G(round, "Days", new Object[0]));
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
        ei9 ei9Var = this.a;
        if (!z) {
            ei9Var.setAutoRepeat(true);
            if (!ei9Var.b()) {
                ei9Var.d();
            }
        } else {
            ei9Var.getAnimatedDrawable().G(0);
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
        int i = j6c.A6;
        this.b.setTextColor(j6c.v0(null, i, false));
        this.c.setTextColor(j6c.v0(null, i, false));
        this.f.setTextColor(j6c.v0(null, i, false));
        this.e.setTextColor(j6c.v0(null, i, false));
        int v0 = j6c.v0(null, j6c.Fi, false);
        int v02 = j6c.v0(null, j6c.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = cm.M(6.0f);
            textView.setBackground(j6c.g0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            j6c.F1(textView.getBackground(), v0, false);
            j6c.F1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}
