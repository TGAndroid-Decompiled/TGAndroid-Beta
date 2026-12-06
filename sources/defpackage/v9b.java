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
public final class v9b extends qy0 {
    public final kr8 h1;
    public boolean i1;
    public final boolean j1;
    public lk3 k1;
    public final kna l1;

    public v9b(Context context, float f, int i, nvb nvbVar) {
        super(1, nvbVar, context, false);
        this.l1 = new kna(this, (byte) 26);
        this.j1 = i;
        u9b u9bVar = new u9b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = ul.M(80.0f);
        int i2 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i2, false));
        mwb M2 = qwb.M(i2);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        u9bVar.addView(imageView, n0f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        u9bVar.addView(linearLayout, n0f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        gu2.s(textView, 1, 20.0f);
        er8.x(textView, svb.G6, nvbVar, null, 2131744477);
        linearLayout.addView(textView, n0f.r(-2, -2, 1));
        tta ttaVar = new tta(getContext());
        ttaVar.setTextSize(14);
        ttaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        ttaVar.setMaxLines(100);
        qwb.W(ttaVar, svb.y6, nvbVar);
        if (uic.h(this.a).p()) {
            ttaVar.l(fg6.M0(2131744482, null), false);
        } else {
            ttaVar.l(fg6.M0(2131744478, null), false);
        }
        linearLayout.addView(ttaVar, n0f.t(-2, -2, 1, 36, 10, 36, 0));
        g91 g91Var = new g91(this, getContext());
        ((ImageView) g91Var.d).setImageResource(2131232388);
        ((TextView) g91Var.b).setText(fg6.M0(2131749058, null));
        ((TextView) g91Var.c).setText(fg6.M0(2131749057, null));
        linearLayout.addView(g91Var, n0f.t(-1, -2, 0, 0, 20, 0, 0));
        g91 g91Var2 = new g91(this, getContext());
        ((ImageView) g91Var2.d).setImageResource(2131232387);
        ((TextView) g91Var2.b).setText(fg6.M0(2131749065, null));
        ((TextView) g91Var2.c).setText(fg6.M0(2131749064, null));
        linearLayout.addView(g91Var2, n0f.t(-1, -2, 0, 0, 10, 0, 0));
        kr8 kr8Var = new kr8(ul.M(8.0f), nvbVar, context, true);
        this.h1 = kr8Var;
        kr8Var.K = false;
        kr8Var.h.getDrawable().E = false;
        kr8Var.setIcon(2131624313);
        b7f.a(kr8Var);
        TLRPC.User f2 = uic.h(this.a).f();
        if (!f2.premium) {
            kr8Var.setIcon(2131624313);
            kr8Var.b(fg6.M0(2131743448, null), new mya(this, (byte) 7), false);
        } else {
            z0(false);
        }
        linearLayout.addView(kr8Var, n0f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = u9bVar;
        kr8Var.setOnClickListener(new i93(this, f2, i, nvbVar));
    }

    public static void y0() {
        h41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new h41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = h41.Y();
        }
        if (Y != null) {
            String M0 = fg6.M0(2131744480, null);
            String M02 = fg6.M0(2131744479, null);
            v31 v31Var = new v31(Y.X(), Y.c);
            v31Var.a.setImageResource(2131232401);
            v31Var.b.setText(M0);
            TextView textView = v31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(v31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(this.a).O1().B;
        kr8 kr8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                kr8Var.c(fg6.M0(2131744481, null), true, z);
                qwb.U(kr8Var.h, svb.Hi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                kr8Var.c(fg6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                ir8 ir8Var = kr8Var.h;
                mwb g = qwb.g(svb.Hi, 125);
                qwb.m(ir8Var, g.a, -1, 1, g.d, null);
                kna knaVar = this.l1;
                ul.r(knaVar);
                ul.f3(knaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            kr8Var.c(fg6.M0(2131751104, null), true, z);
        } else if (z2) {
            kr8Var.c(fg6.M0(2131751103, null), true, z);
        }
        qwb.U(kr8Var.h, svb.Hi, null);
    }
}
