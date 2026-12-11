package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mab extends vy0 {
    public final fs8 h1;
    public boolean i1;
    public final boolean j1;
    public ok3 k1;
    public final lab l1;

    public mab(Context context, float f, int i, ewb ewbVar) {
        super(1, ewbVar, context, false);
        this.l1 = new lab(this, (byte) 0);
        this.j1 = i;
        o05 o05Var = new o05(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = am.M(80.0f);
        int i2 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.x0(null, i2, false));
        dxb M2 = hxb.M(i2);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        o05Var.addView(imageView, b1f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        o05Var.addView(linearLayout, b1f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        ku2.s(textView, 1, 20.0f);
        zr8.x(textView, jwb.G6, ewbVar, null, 2131744454);
        linearLayout.addView(textView, b1f.r(-2, -2, 1));
        kua kuaVar = new kua(getContext());
        kuaVar.setTextSize(14);
        kuaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        kuaVar.setMaxLines(100);
        hxb.W(kuaVar, jwb.y6, ewbVar);
        if (djc.h(this.a).p()) {
            kuaVar.l(jh6.M0(2131744459, null), false);
        } else {
            kuaVar.l(jh6.M0(2131744455, null), false);
        }
        linearLayout.addView(kuaVar, b1f.t(-2, -2, 1, 36, 10, 36, 0));
        m91 m91Var = new m91(this, getContext());
        ((ImageView) m91Var.d).setImageResource(2131232390);
        ((TextView) m91Var.b).setText(jh6.M0(2131749041, null));
        ((TextView) m91Var.c).setText(jh6.M0(2131749040, null));
        linearLayout.addView(m91Var, b1f.t(-1, -2, 0, 0, 20, 0, 0));
        m91 m91Var2 = new m91(this, getContext());
        ((ImageView) m91Var2.d).setImageResource(2131232389);
        ((TextView) m91Var2.b).setText(jh6.M0(2131749048, null));
        ((TextView) m91Var2.c).setText(jh6.M0(2131749047, null));
        linearLayout.addView(m91Var2, b1f.t(-1, -2, 0, 0, 10, 0, 0));
        fs8 fs8Var = new fs8(am.M(8.0f), ewbVar, context, true);
        this.h1 = fs8Var;
        fs8Var.K = false;
        fs8Var.h.getDrawable().E = false;
        fs8Var.setIcon(2131624313);
        n7f.a(fs8Var);
        TLRPC.User f2 = djc.h(this.a).f();
        if (!f2.premium) {
            fs8Var.setIcon(2131624313);
            fs8Var.b(jh6.M0(2131743425, null), new opa(this, (byte) 12), false);
        } else {
            z0(false);
        }
        linearLayout.addView(fs8Var, b1f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = o05Var;
        fs8Var.setOnClickListener(new l93(this, f2, i, ewbVar));
    }

    public static void y0() {
        m41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new m41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = m41.Y();
        }
        if (Y != null) {
            String M0 = jh6.M0(2131744457, null);
            String M02 = jh6.M0(2131744456, null);
            a41 a41Var = new a41(Y.X(), Y.c);
            a41Var.a.setImageResource(2131232403);
            a41Var.b.setText(M0);
            TextView textView = a41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(a41Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = li7.s1(this.a).O1().B;
        fs8 fs8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                fs8Var.c(jh6.M0(2131744458, null), true, z);
                hxb.U(fs8Var.h, jwb.Hi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                fs8Var.c(jh6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                ds8 ds8Var = fs8Var.h;
                dxb g = hxb.g(jwb.Hi, 125);
                hxb.m(ds8Var, g.a, -1, 1, g.d, null);
                lab labVar = this.l1;
                am.r(labVar);
                am.g3(labVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            fs8Var.c(jh6.M0(2131751105, null), true, z);
        } else if (z2) {
            fs8Var.c(jh6.M0(2131751104, null), true, z);
        }
        hxb.U(fs8Var.h, jwb.Hi, null);
    }
}
