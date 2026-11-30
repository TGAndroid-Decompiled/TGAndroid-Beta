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
public final class a6b extends nx0 {
    public final zn8 l1;
    public boolean m1;
    public final boolean n1;
    public ti3 o1;
    public final lqa p1;

    public a6b(Context context, float f, int i, trb trbVar) {
        super(1, trbVar, context, false);
        this.p1 = new lqa(this, (byte) 18);
        this.n1 = i;
        z5b z5bVar = new z5b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = hl.M(80.0f);
        int i2 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i2, false));
        rsb M2 = vsb.M(i2);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        z5bVar.addView(imageView, rwe.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        z5bVar.addView(linearLayout, rwe.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        ls2.s(textView, 1, 20.0f);
        tn8.x(textView, xrb.G6, trbVar, null, 2131744527);
        linearLayout.addView(textView, rwe.r(-2, -2, 1));
        xpa xpaVar = new xpa(getContext());
        xpaVar.setTextSize(14);
        xpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        xpaVar.setMaxLines(100);
        vsb.W(xpaVar, xrb.y6, trbVar);
        if (wec.h(this.a).p()) {
            xpaVar.l(xd6.M0(2131744532, null), false);
        } else {
            xpaVar.l(xd6.M0(2131744528, null), false);
        }
        linearLayout.addView(xpaVar, rwe.t(-2, -2, 1, 36, 10, 36, 0));
        c81 c81Var = new c81(this, getContext());
        ((ImageView) c81Var.d).setImageResource(2131232388);
        ((TextView) c81Var.b).setText(xd6.M0(2131749057, null));
        ((TextView) c81Var.c).setText(xd6.M0(2131749056, null));
        linearLayout.addView(c81Var, rwe.t(-1, -2, 0, 0, 20, 0, 0));
        c81 c81Var2 = new c81(this, getContext());
        ((ImageView) c81Var2.d).setImageResource(2131232387);
        ((TextView) c81Var2.b).setText(xd6.M0(2131749064, null));
        ((TextView) c81Var2.c).setText(xd6.M0(2131749063, null));
        linearLayout.addView(c81Var2, rwe.t(-1, -2, 0, 0, 10, 0, 0));
        zn8 zn8Var = new zn8(hl.M(8.0f), trbVar, context, true);
        this.l1 = zn8Var;
        zn8Var.K = false;
        zn8Var.h.getDrawable().E = false;
        zn8Var.setIcon(2131624312);
        c3f.a(zn8Var);
        TLRPC.User f2 = wec.h(this.a).f();
        if (!f2.premium) {
            zn8Var.setIcon(2131624312);
            zn8Var.b(xd6.M0(2131743498, null), new iwa(this, (byte) 6), false);
        } else {
            F0(false);
        }
        linearLayout.addView(zn8Var, rwe.t(-1, 48, 80, 14, 24, 14, 16));
        this.O = z5bVar;
        zn8Var.setOnClickListener(new q73(this, f2, i, trbVar));
    }

    public static void E0() {
        e31 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new e31(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = e31.Y();
        }
        if (Y != null) {
            String M0 = xd6.M0(2131744530, null);
            String M02 = xd6.M0(2131744529, null);
            s21 s21Var = new s21(Y.X(), Y.c);
            s21Var.a.setImageResource(2131232401);
            s21Var.b.setText(M0);
            TextView textView = s21Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(s21Var, 5000).j();
        }
    }

    public final void F0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ef7.s1(this.a).O1().B;
        zn8 zn8Var = this.l1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.m1 = true;
                zn8Var.c(xd6.M0(2131744531, null), true, z);
                vsb.U(zn8Var.h, xrb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                zn8Var.c(xd6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                xn8 xn8Var = zn8Var.h;
                rsb g = vsb.g(xrb.Ji, 125);
                vsb.m(xn8Var, g.a, -1, 1, g.d, null);
                lqa lqaVar = this.p1;
                hl.r(lqaVar);
                hl.e3(lqaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.n1;
        if (!z2) {
            zn8Var.c(xd6.M0(2131751103, null), true, z);
        } else if (z2) {
            zn8Var.c(xd6.M0(2131751102, null), true, z);
        }
        vsb.U(zn8Var.h, xrb.Ji, null);
    }
}
