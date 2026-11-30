package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class cwc extends ecc implements ap7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout g0(Activity activity, kqb kqbVar, int i, String str) {
        LinearLayout m = ks2.m(activity, 0);
        m.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = pqb.G6;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, que.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, i2, kqbVar);
        textView.setText(gl.T2(str));
        m.addView(textView, que.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout h0(int i, int i2, kqb kqbVar, Context context, ArrayList arrayList) {
        LinearLayout j = ck9.j(context, 1);
        int i3 = i;
        while (i3 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            int i4 = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            nrb.X(textView, pqb.z6, kqbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = km8.m(linearLayout, textView, que.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(gl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            nrb.X(m, pqb.G6, kqbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, que.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, que.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void i0(Activity activity, ArrayList arrayList, kqb kqbVar, fmc fmcVar) {
        nx0 nx0Var;
        nx0 i = km8.i(activity, false, 1, kqbVar);
        LinearLayout m = ks2.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(24.0f), 0, 0);
        de0 de0Var = new de0(activity);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = gl.u0();
        ot6.d0(gl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(de0Var, que.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        km8.x(textView, pqb.G6, kqbVar, null, 2131742578);
        linearLayout.addView(textView, que.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        km8.x(textView2, pqb.z6, kqbVar, null, 2131742660);
        textView2.setMaxWidth(gl.M(330.0f));
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, que.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout h0 = h0(0, size, kqbVar, activity, arrayList);
        LinearLayout h02 = h0(size, arrayList.size(), kqbVar, activity, arrayList);
        linearLayout3.addView(h0, que.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), que.o(10, 0));
        linearLayout3.addView(h02, que.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, que.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, que.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, que.o(-1, -2));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        m.addView(d51Var, que.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.O = m;
        i.J();
        if (fmcVar != null) {
            int i2 = pqb.q7;
            d51Var.setColor(pqb.v0(i2, kqbVar));
            if (d51Var.getBackground() != null) {
                Drawable background = d51Var.getBackground();
                jrb M = nrb.M(i2);
                d51Var.setBackground(background);
                nrb.j(d51Var, background, M, null, kqbVar);
            }
            d51Var.setText(sc6.M0(2131742785, null));
            nx0Var = i;
            d51Var.setOnClickListener(new bg(activity, kqbVar, fmcVar, nx0Var, (byte) 18));
        } else {
            nx0Var = i;
            d51Var.setText(sc6.M0(2131742771, null));
            d51Var.setOnClickListener(new qg(nx0Var, (byte) 8));
        }
        nx0Var.show();
    }

    public static void j0(Activity activity, kqb kqbVar, gfc gfcVar) {
        nx0 i = km8.i(activity, false, 1, kqbVar);
        LinearLayout m = ks2.m(activity, 1);
        m.setPadding(0, 0, 0, gl.M(8.0f));
        LinearLayout m2 = ks2.m(activity, 1);
        m2.setPadding(gl.M(36.0f), 0, gl.M(36.0f), 0);
        g0c g0cVar = new g0c(activity, kqbVar);
        g0cVar.setPadding(gl.M(0.0f), gl.M(24.0f), gl.M(0.0f), gl.M(4.0f));
        g0cVar.setEmojiSize(100);
        de0 de0Var = g0cVar.b;
        de0Var.getImageReceiver().d = gl.u0();
        ot6.d0(gl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(g0cVar, que.r(-1, -2, 7));
        String M0 = sc6.M0(2131742657, null);
        s76 s76Var = g0cVar.c;
        CharSequence m3 = yv3.m(M0, s76Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = sc6.M0(2131742658, null);
        s76 s76Var2 = g0cVar.d;
        g0cVar.a(m3, yv3.m(M02, s76Var2.getPaint().getFontMetricsInt(), false, null, 0));
        nrb.X(s76Var, pqb.G6, kqbVar);
        nrb.X(s76Var2, pqb.z6, kqbVar);
        ep7.i(s76Var);
        ep7.i(s76Var2);
        m2.addView(g0(activity, kqbVar, 2131232856, sc6.M0(2131742656, null)));
        m2.addView(g0(activity, kqbVar, 2131232860, sc6.M0(2131742661, null)));
        m2.addView(g0(activity, kqbVar, 2131232858, sc6.M0(2131742655, null)));
        m.addView(m2, que.o(-1, -2));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(sc6.M0(2131742659, null), false, true);
        m.addView(d51Var, que.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.O = m;
        i.J();
        d51Var.setOnClickListener(new bg(d51Var, gfcVar, i, kqbVar, (byte) 19));
        i.show();
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742722, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        int i = tacVar.d;
        if (i == 1) {
            c C = c.C(this.currentAccount);
            if (C.f()) {
                wvc wvcVar = new wvc();
                wvcVar.s = C.D();
                presentFragment(wvcVar);
                return;
            }
            j0(getParentActivity(), getResourceProvider(), new xvc(this, (byte) 0));
        } else if (i == 3) {
            c C2 = c.C(this.currentAccount);
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(500L);
            p pVar = new p(this, hdVar, C2, (byte) 29);
            c.P("emulate disable backup: when ready");
            pf4 pf4Var = new pf4(C2, pVar, (byte) 16);
            if (C2.M() && C2.f != null) {
                pf4Var.run();
            } else {
                C2.x.add(new WeakReference(pf4Var));
            }
        } else if (i == 2) {
            c C3 = c.C(this.currentAccount);
            xvc xvcVar = new xvc(this, (byte) 1);
            c.P("enable backup: when ready...");
            C3.A0(new pf4(C3, xvcVar, (byte) 14));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = sc6.M0(2131742781, null);
            String M02 = sc6.M0(2131742782, null);
            boolean z = g11.a;
            hd f0 = ij.f0(parentActivity, M0, M02, null, sc6.M0(2131742784, null), new xvc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, f0.j1);
            }
        } else if (tacVar.H(awc.class)) {
            String charSequence = tacVar.m.toString();
            j0(getParentActivity(), getResourceProvider(), new ku0(this, c.C(this.currentAccount), charSequence, new h45(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    public final void b0() {
        otc.K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void c0(Boolean bool) {
        c C = c.C(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = g11.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = sc6.M0(2131742653, null);
        alertDialog$Builder.j(sc6.M0(2131742794, null), new n68(this, bool, C, (byte) 22));
        alertDialog$Builder.g(sc6.M0(2131742734, null), new kz9(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.u1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(gfc gfcVar, h45 h45Var, z35 z35Var) {
        if (z35Var == null) {
            gfcVar.a("STORAGE_FAILED");
            return;
        }
        gfcVar.a(null);
        ArrayList f = z35Var.f();
        Activity parentActivity = getParentActivity();
        kqb kqbVar = this.resourceProvider;
        boolean z = g11.a;
        i0(parentActivity, f, kqbVar, new fmc(this, h45Var, (byte) 26));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == ep7.d4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    public final void e0(gfc gfcVar, z35 z35Var, String str) {
        if (str != null) {
            gfcVar.a(str);
        } else if (z35Var == null) {
            gfcVar.a("WORDS_NULL");
        } else {
            gfcVar.a(null);
            i0(getParentActivity(), z35Var.f(), this.resourceProvider, null);
        }
    }

    public final void f0(gfc gfcVar) {
        c.C(this.currentAccount).E(true, false, false, new qb7(this, gfcVar, (byte) 18));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.d4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((w35) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
