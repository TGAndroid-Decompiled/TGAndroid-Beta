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
public final class a5b extends my0 {
    public final an8 l1;
    public boolean m1;
    public final boolean n1;
    public oj3 o1;
    public final mma p1;

    public a5b(Context context, float f, int i, wqb wqbVar) {
        super(1, wqbVar, context, false);
        this.p1 = new mma(this, (byte) 19);
        this.n1 = i;
        z4b z4bVar = new z4b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int L = hm.L(80.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.w0(null, i2, false));
        wrb M = asb.M(i2);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, null);
        imageView.setImageResource(2131231621);
        z4bVar.addView(imageView, dve.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        z4bVar.addView(linearLayout, dve.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        ht2.t(textView, 1, 20.0f);
        um8.x(textView, brb.G6, wqbVar, null, 2131744503);
        linearLayout.addView(textView, dve.r(-2, -2, 1));
        yoa yoaVar = new yoa(getContext());
        yoaVar.setTextSize(14);
        yoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        yoaVar.setMaxLines(100);
        asb.W(yoaVar, brb.y6, wqbVar);
        if (aec.h(this.a).p()) {
            yoaVar.l(nd6.M0(2131744508, null), false);
        } else {
            yoaVar.l(nd6.M0(2131744504, null), false);
        }
        linearLayout.addView(yoaVar, dve.t(-2, -2, 1, 36, 10, 36, 0));
        d91 d91Var = new d91(this, getContext());
        ((ImageView) d91Var.d).setImageResource(2131232386);
        ((TextView) d91Var.b).setText(nd6.M0(2131749033, null));
        ((TextView) d91Var.c).setText(nd6.M0(2131749032, null));
        linearLayout.addView(d91Var, dve.t(-1, -2, 0, 0, 20, 0, 0));
        d91 d91Var2 = new d91(this, getContext());
        ((ImageView) d91Var2.d).setImageResource(2131232385);
        ((TextView) d91Var2.b).setText(nd6.M0(2131749040, null));
        ((TextView) d91Var2.c).setText(nd6.M0(2131749039, null));
        linearLayout.addView(d91Var2, dve.t(-1, -2, 0, 0, 10, 0, 0));
        an8 an8Var = new an8(hm.L(8.0f), wqbVar, context, true);
        this.l1 = an8Var;
        an8Var.K = false;
        an8Var.h.getDrawable().E = false;
        an8Var.setIcon(2131624310);
        s1f.a(an8Var);
        TLRPC.User f2 = aec.h(this.a).f();
        if (!f2.premium) {
            an8Var.setIcon(2131624310);
            an8Var.b(nd6.M0(2131743474, null), new ama(this, (byte) 9), false);
        } else {
            F0(false);
        }
        linearLayout.addView(an8Var, dve.t(-1, 48, 80, 14, 24, 14, 16));
        this.O = z4bVar;
        an8Var.setOnClickListener(new m83(this, f2, i, wqbVar));
    }

    public static void E0() {
        d41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new d41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = d41.Y();
        }
        if (Y != null) {
            String M0 = nd6.M0(2131744506, null);
            String M02 = nd6.M0(2131744505, null);
            r31 r31Var = new r31(Y.X(), Y.c);
            r31Var.a.setImageResource(2131232399);
            r31Var.b.setText(M0);
            TextView textView = r31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(r31Var, 5000).j();
        }
    }

    public final void F0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ye7.t1(this.a).P1().B;
        an8 an8Var = this.l1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.m1 = true;
                an8Var.c(nd6.M0(2131744507, null), true, z);
                asb.U(an8Var.h, brb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                an8Var.c(nd6.a0("AvailableIn", null, 2131753721, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                ym8 ym8Var = an8Var.h;
                wrb g = asb.g(brb.Ji, 125);
                asb.m(ym8Var, g.a, -1, 1, g.d, null);
                mma mmaVar = this.p1;
                hm.r(mmaVar);
                hm.d3(mmaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.n1;
        if (!z2) {
            an8Var.c(nd6.M0(2131751079, null), true, z);
        } else if (z2) {
            an8Var.c(nd6.M0(2131751078, null), true, z);
        }
        asb.U(an8Var.h, brb.Ji, null);
    }
}
