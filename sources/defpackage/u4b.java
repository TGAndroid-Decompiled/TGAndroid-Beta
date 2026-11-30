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
public final class u4b extends nx0 {
    public final rm8 l1;
    public boolean m1;
    public final boolean n1;
    public qi3 o1;
    public final epa p1;

    public u4b(Context context, float f, int i, kqb kqbVar) {
        super(1, kqbVar, context, false);
        this.p1 = new epa(this, (byte) 17);
        this.n1 = i;
        t4b t4bVar = new t4b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = gl.M(80.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.w0(null, i2, false));
        jrb M2 = nrb.M(i2);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        t4bVar.addView(imageView, que.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        t4bVar.addView(linearLayout, que.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        ks2.t(textView, 1, 20.0f);
        km8.x(textView, pqb.G6, kqbVar, null, 2131744527);
        linearLayout.addView(textView, que.r(-2, -2, 1));
        qoa qoaVar = new qoa(getContext());
        qoaVar.setTextSize(14);
        qoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        qoaVar.setMaxLines(100);
        nrb.W(qoaVar, pqb.y6, kqbVar);
        if (pdc.h(this.a).p()) {
            qoaVar.l(sc6.M0(2131744532, null), false);
        } else {
            qoaVar.l(sc6.M0(2131744528, null), false);
        }
        linearLayout.addView(qoaVar, que.t(-2, -2, 1, 36, 10, 36, 0));
        c81 c81Var = new c81(this, getContext());
        ((ImageView) c81Var.d).setImageResource(2131232388);
        ((TextView) c81Var.b).setText(sc6.M0(2131749057, null));
        ((TextView) c81Var.c).setText(sc6.M0(2131749056, null));
        linearLayout.addView(c81Var, que.t(-1, -2, 0, 0, 20, 0, 0));
        c81 c81Var2 = new c81(this, getContext());
        ((ImageView) c81Var2.d).setImageResource(2131232387);
        ((TextView) c81Var2.b).setText(sc6.M0(2131749064, null));
        ((TextView) c81Var2.c).setText(sc6.M0(2131749063, null));
        linearLayout.addView(c81Var2, que.t(-1, -2, 0, 0, 10, 0, 0));
        rm8 rm8Var = new rm8(gl.M(8.0f), kqbVar, context, true);
        this.l1 = rm8Var;
        rm8Var.K = false;
        rm8Var.h.getDrawable().E = false;
        rm8Var.setIcon(2131624312);
        g1f.a(rm8Var);
        TLRPC.User f2 = pdc.h(this.a).f();
        if (!f2.premium) {
            rm8Var.setIcon(2131624312);
            rm8Var.b(sc6.M0(2131743498, null), new ava(this, (byte) 6), false);
        } else {
            F0(false);
        }
        linearLayout.addView(rm8Var, que.t(-1, 48, 80, 14, 24, 14, 16));
        this.O = t4bVar;
        rm8Var.setOnClickListener(new n73(this, f2, i, kqbVar));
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
            String M0 = sc6.M0(2131744530, null);
            String M02 = sc6.M0(2131744529, null);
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
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ce7.s1(this.a).O1().B;
        rm8 rm8Var = this.l1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.m1 = true;
                rm8Var.c(sc6.M0(2131744531, null), true, z);
                nrb.U(rm8Var.h, pqb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                rm8Var.c(sc6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                pm8 pm8Var = rm8Var.h;
                jrb g = nrb.g(pqb.Ji, 125);
                nrb.m(pm8Var, g.a, -1, 1, g.d, null);
                epa epaVar = this.p1;
                gl.r(epaVar);
                gl.e3(epaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.n1;
        if (!z2) {
            rm8Var.c(sc6.M0(2131751103, null), true, z);
        } else if (z2) {
            rm8Var.c(sc6.M0(2131751102, null), true, z);
        }
        nrb.U(rm8Var.h, pqb.Ji, null);
    }
}
