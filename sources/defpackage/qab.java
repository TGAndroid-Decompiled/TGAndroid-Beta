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
public final class qab extends vy0 {
    public final ps8 h1;
    public boolean i1;
    public final boolean j1;
    public pk3 k1;
    public final n7b l1;

    public qab(Context context, float f, int i, iwb iwbVar) {
        super(1, iwbVar, context, false);
        this.l1 = new n7b(this, (byte) 2);
        this.j1 = i;
        o05 o05Var = new o05(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i2, false));
        hxb M2 = lxb.M(i2);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        o05Var.addView(imageView, k1f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        o05Var.addView(linearLayout, k1f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        lu2.s(textView, 1, 20.0f);
        js8.x(textView, nwb.G6, iwbVar, null, 2131744468);
        linearLayout.addView(textView, k1f.r(-2, -2, 1));
        qua quaVar = new qua(getContext());
        quaVar.setTextSize(14);
        quaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        quaVar.setMaxLines(100);
        lxb.W(quaVar, nwb.y6, iwbVar);
        if (njc.h(this.a).p()) {
            quaVar.l(kh6.M0(2131744473, null), false);
        } else {
            quaVar.l(kh6.M0(2131744469, null), false);
        }
        linearLayout.addView(quaVar, k1f.t(-2, -2, 1, 36, 10, 36, 0));
        m91 m91Var = new m91(this, getContext());
        ((ImageView) m91Var.d).setImageResource(2131232390);
        ((TextView) m91Var.b).setText(kh6.M0(2131749049, null));
        ((TextView) m91Var.c).setText(kh6.M0(2131749048, null));
        linearLayout.addView(m91Var, k1f.t(-1, -2, 0, 0, 20, 0, 0));
        m91 m91Var2 = new m91(this, getContext());
        ((ImageView) m91Var2.d).setImageResource(2131232389);
        ((TextView) m91Var2.b).setText(kh6.M0(2131749056, null));
        ((TextView) m91Var2.c).setText(kh6.M0(2131749055, null));
        linearLayout.addView(m91Var2, k1f.t(-1, -2, 0, 0, 10, 0, 0));
        ps8 ps8Var = new ps8(bm.M(8.0f), iwbVar, context, true);
        this.h1 = ps8Var;
        ps8Var.K = false;
        ps8Var.h.getDrawable().E = false;
        ps8Var.setIcon(2131624313);
        w7f.a(ps8Var);
        TLRPC.User f2 = njc.h(this.a).f();
        if (!f2.premium) {
            ps8Var.setIcon(2131624313);
            ps8Var.b(kh6.M0(2131743439, null), new lra(this, (byte) 10), false);
        } else {
            z0(false);
        }
        linearLayout.addView(ps8Var, k1f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = o05Var;
        ps8Var.setOnClickListener(new n93(this, f2, i, iwbVar));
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
            String M0 = kh6.M0(2131744471, null);
            String M02 = kh6.M0(2131744470, null);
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
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = xi7.s1(this.a).O1().B;
        ps8 ps8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                ps8Var.c(kh6.M0(2131744472, null), true, z);
                lxb.U(ps8Var.h, nwb.Hi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                ps8Var.c(kh6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                ns8 ns8Var = ps8Var.h;
                hxb g = lxb.g(nwb.Hi, 125);
                lxb.m(ns8Var, g.a, -1, 1, g.d, null);
                n7b n7bVar = this.l1;
                bm.r(n7bVar);
                bm.g3(n7bVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            ps8Var.c(kh6.M0(2131751104, null), true, z);
        } else if (z2) {
            ps8Var.c(kh6.M0(2131751103, null), true, z);
        }
        lxb.U(ps8Var.h, nwb.Hi, null);
    }
}
