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
public final class m9b extends ly0 {
    public final dr8 h1;
    public boolean i1;
    public final boolean j1;
    public fk3 k1;
    public final yma l1;

    public m9b(Context context, float f, int i, hvb hvbVar) {
        super(1, hvbVar, context, false);
        this.l1 = new yma(this, (byte) 26);
        this.j1 = i;
        l9b l9bVar = new l9b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = pl.M(80.0f);
        int i2 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.w0(null, i2, false));
        fwb M2 = jwb.M(i2);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        l9bVar.addView(imageView, j0f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        l9bVar.addView(linearLayout, j0f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zt2.s(textView, 1, 20.0f);
        xq8.x(textView, lvb.G6, hvbVar, null, 2131744476);
        linearLayout.addView(textView, j0f.r(-2, -2, 1));
        gta gtaVar = new gta(getContext());
        gtaVar.setTextSize(14);
        gtaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        gtaVar.setMaxLines(100);
        jwb.W(gtaVar, lvb.y6, hvbVar);
        if (nic.h(this.a).p()) {
            gtaVar.l(ag6.M0(2131744481, null), false);
        } else {
            gtaVar.l(ag6.M0(2131744477, null), false);
        }
        linearLayout.addView(gtaVar, j0f.t(-2, -2, 1, 36, 10, 36, 0));
        b91 b91Var = new b91(this, getContext());
        ((ImageView) b91Var.d).setImageResource(2131232388);
        ((TextView) b91Var.b).setText(ag6.M0(2131749057, null));
        ((TextView) b91Var.c).setText(ag6.M0(2131749056, null));
        linearLayout.addView(b91Var, j0f.t(-1, -2, 0, 0, 20, 0, 0));
        b91 b91Var2 = new b91(this, getContext());
        ((ImageView) b91Var2.d).setImageResource(2131232387);
        ((TextView) b91Var2.b).setText(ag6.M0(2131749064, null));
        ((TextView) b91Var2.c).setText(ag6.M0(2131749063, null));
        linearLayout.addView(b91Var2, j0f.t(-1, -2, 0, 0, 10, 0, 0));
        dr8 dr8Var = new dr8(pl.M(8.0f), hvbVar, context, true);
        this.h1 = dr8Var;
        dr8Var.K = false;
        dr8Var.h.getDrawable().E = false;
        dr8Var.setIcon(2131624312);
        x6f.a(dr8Var);
        TLRPC.User f2 = nic.h(this.a).f();
        if (!f2.premium) {
            dr8Var.setIcon(2131624312);
            dr8Var.b(ag6.M0(2131743447, null), new dya(this, (byte) 7), false);
        } else {
            z0(false);
        }
        linearLayout.addView(dr8Var, j0f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = l9bVar;
        dr8Var.setOnClickListener(new d93(this, f2, i, hvbVar));
    }

    public static void y0() {
        c41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new c41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = c41.Y();
        }
        if (Y != null) {
            String M0 = ag6.M0(2131744479, null);
            String M02 = ag6.M0(2131744478, null);
            q31 q31Var = new q31(Y.X(), Y.c);
            q31Var.a.setImageResource(2131232401);
            q31Var.b.setText(M0);
            TextView textView = q31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(q31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(this.a).O1().B;
        dr8 dr8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                dr8Var.c(ag6.M0(2131744480, null), true, z);
                jwb.U(dr8Var.h, lvb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                dr8Var.c(ag6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                br8 br8Var = dr8Var.h;
                fwb g = jwb.g(lvb.Ji, 125);
                jwb.m(br8Var, g.a, -1, 1, g.d, null);
                yma ymaVar = this.l1;
                pl.r(ymaVar);
                pl.f3(ymaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            dr8Var.c(ag6.M0(2131751103, null), true, z);
        } else if (z2) {
            dr8Var.c(ag6.M0(2131751102, null), true, z);
        }
        jwb.U(dr8Var.h, lvb.Ji, null);
    }
}
