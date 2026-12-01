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
public final class c7b extends yx0 {
    public final bp8 h1;
    public boolean i1;
    public final boolean j1;
    public mj3 k1;
    public final lna l1;

    public c7b(Context context, float f, int i, vsb vsbVar) {
        super(1, vsbVar, context, false);
        this.l1 = new lna(this, (byte) 22);
        this.j1 = i;
        b7b b7bVar = new b7b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = gl.M(80.0f);
        int i2 = zsb.Fi;
        ShapeDrawable K = zsb.K(M, zsb.w0(null, i2, false));
        ttb M2 = xtb.M(i2);
        imageView.setBackground(K);
        xtb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        b7bVar.addView(imageView, rxe.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        b7bVar.addView(linearLayout, rxe.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        et2.s(textView, 1, 20.0f);
        vo8.x(textView, zsb.G6, vsbVar, null, 2131744527);
        linearLayout.addView(textView, rxe.r(-2, -2, 1));
        ara araVar = new ara(getContext());
        araVar.setTextSize(14);
        araVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        araVar.setMaxLines(100);
        xtb.W(araVar, zsb.y6, vsbVar);
        if (yfc.h(this.a).p()) {
            araVar.l(ue6.M0(2131744532, null), false);
        } else {
            araVar.l(ue6.M0(2131744528, null), false);
        }
        linearLayout.addView(araVar, rxe.t(-2, -2, 1, 36, 10, 36, 0));
        o81 o81Var = new o81(this, getContext());
        ((ImageView) o81Var.d).setImageResource(2131232388);
        ((TextView) o81Var.b).setText(ue6.M0(2131749057, null));
        ((TextView) o81Var.c).setText(ue6.M0(2131749056, null));
        linearLayout.addView(o81Var, rxe.t(-1, -2, 0, 0, 20, 0, 0));
        o81 o81Var2 = new o81(this, getContext());
        ((ImageView) o81Var2.d).setImageResource(2131232387);
        ((TextView) o81Var2.b).setText(ue6.M0(2131749064, null));
        ((TextView) o81Var2.c).setText(ue6.M0(2131749063, null));
        linearLayout.addView(o81Var2, rxe.t(-1, -2, 0, 0, 10, 0, 0));
        bp8 bp8Var = new bp8(gl.M(8.0f), vsbVar, context, true);
        this.h1 = bp8Var;
        bp8Var.K = false;
        bp8Var.h.getDrawable().E = false;
        bp8Var.setIcon(2131624312);
        c4f.a(bp8Var);
        TLRPC.User f2 = yfc.h(this.a).f();
        if (!f2.premium) {
            bp8Var.setIcon(2131624312);
            bp8Var.b(ue6.M0(2131743498, null), new jxa(this, (byte) 6), false);
        } else {
            z0(false);
        }
        linearLayout.addView(bp8Var, rxe.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = b7bVar;
        bp8Var.setOnClickListener(new k83(this, f2, i, vsbVar));
    }

    public static void y0() {
        p31 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new p31(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = p31.Y();
        }
        if (Y != null) {
            String M0 = ue6.M0(2131744530, null);
            String M02 = ue6.M0(2131744529, null);
            d31 d31Var = new d31(Y.X(), Y.c);
            d31Var.a.setImageResource(2131232401);
            d31Var.b.setText(M0);
            TextView textView = d31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(d31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(this.a).O1().B;
        bp8 bp8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                bp8Var.c(ue6.M0(2131744531, null), true, z);
                xtb.U(bp8Var.h, zsb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                bp8Var.c(ue6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                zo8 zo8Var = bp8Var.h;
                ttb g = xtb.g(zsb.Ji, 125);
                xtb.m(zo8Var, g.a, -1, 1, g.d, null);
                lna lnaVar = this.l1;
                gl.r(lnaVar);
                gl.e3(lnaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            bp8Var.c(ue6.M0(2131751103, null), true, z);
        } else if (z2) {
            bp8Var.c(ue6.M0(2131751102, null), true, z);
        }
        xtb.U(bp8Var.h, zsb.Ji, null);
    }
}
