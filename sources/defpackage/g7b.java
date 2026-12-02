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
public final class g7b extends yx0 {
    public final fp8 h1;
    public boolean i1;
    public final boolean j1;
    public mj3 k1;
    public final ona l1;

    public g7b(Context context, float f, int i, atb atbVar) {
        super(1, atbVar, context, false);
        this.l1 = new ona(this, (byte) 22);
        this.j1 = i;
        f7b f7bVar = new f7b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = gl.M(80.0f);
        int i2 = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.w0(null, i2, false));
        ytb M2 = cub.M(i2);
        imageView.setBackground(K);
        cub.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        f7bVar.addView(imageView, vxe.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        f7bVar.addView(linearLayout, vxe.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        et2.s(textView, 1, 20.0f);
        zo8.x(textView, etb.G6, atbVar, null, 2131744522);
        linearLayout.addView(textView, vxe.r(-2, -2, 1));
        era eraVar = new era(getContext());
        eraVar.setTextSize(14);
        eraVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        eraVar.setMaxLines(100);
        cub.W(eraVar, etb.y6, atbVar);
        if (dgc.h(this.a).p()) {
            eraVar.l(ue6.M0(2131744527, null), false);
        } else {
            eraVar.l(ue6.M0(2131744523, null), false);
        }
        linearLayout.addView(eraVar, vxe.t(-2, -2, 1, 36, 10, 36, 0));
        o81 o81Var = new o81(this, getContext());
        ((ImageView) o81Var.d).setImageResource(2131232388);
        ((TextView) o81Var.b).setText(ue6.M0(2131749057, null));
        ((TextView) o81Var.c).setText(ue6.M0(2131749056, null));
        linearLayout.addView(o81Var, vxe.t(-1, -2, 0, 0, 20, 0, 0));
        o81 o81Var2 = new o81(this, getContext());
        ((ImageView) o81Var2.d).setImageResource(2131232387);
        ((TextView) o81Var2.b).setText(ue6.M0(2131749064, null));
        ((TextView) o81Var2.c).setText(ue6.M0(2131749063, null));
        linearLayout.addView(o81Var2, vxe.t(-1, -2, 0, 0, 10, 0, 0));
        fp8 fp8Var = new fp8(gl.M(8.0f), atbVar, context, true);
        this.h1 = fp8Var;
        fp8Var.K = false;
        fp8Var.h.getDrawable().E = false;
        fp8Var.setIcon(2131624312);
        g4f.a(fp8Var);
        TLRPC.User f2 = dgc.h(this.a).f();
        if (!f2.premium) {
            fp8Var.setIcon(2131624312);
            fp8Var.b(ue6.M0(2131743493, null), new nxa(this, (byte) 6), false);
        } else {
            z0(false);
        }
        linearLayout.addView(fp8Var, vxe.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = f7bVar;
        fp8Var.setOnClickListener(new k83(this, f2, i, atbVar));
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
            String M0 = ue6.M0(2131744525, null);
            String M02 = ue6.M0(2131744524, null);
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
        fp8 fp8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                fp8Var.c(ue6.M0(2131744526, null), true, z);
                cub.U(fp8Var.h, etb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                fp8Var.c(ue6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                dp8 dp8Var = fp8Var.h;
                ytb g = cub.g(etb.Ji, 125);
                cub.m(dp8Var, g.a, -1, 1, g.d, null);
                ona onaVar = this.l1;
                gl.r(onaVar);
                gl.e3(onaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            fp8Var.c(ue6.M0(2131751103, null), true, z);
        } else if (z2) {
            fp8Var.c(ue6.M0(2131751102, null), true, z);
        }
        cub.U(fp8Var.h, etb.Ji, null);
    }
}
