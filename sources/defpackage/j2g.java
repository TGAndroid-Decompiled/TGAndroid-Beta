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
public final class j2g extends mgf implements ss7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, wue wueVar, int i, String str) {
        LinearLayout n = of4.n(activity, 0);
        n.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ave.A6;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        n.addView(imageView, g2i.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, i2, wueVar);
        textView.setText(pm.X2(str));
        n.addView(textView, g2i.p(-1, -2, 1.0f, 16));
        return n;
    }

    public static LinearLayout q0(int i, int i2, wue wueVar, Context context, ArrayList arrayList) {
        LinearLayout j = dd8.j(context, 1);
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
            bwe.X(textView, ave.t6, wueVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = dd8.l(linearLayout, textView, g2i.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(pm.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            bwe.X(l, ave.A6, wueVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, g2i.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, g2i.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void r0(Activity activity, ArrayList arrayList, wue wueVar, psf psfVar) {
        sy0 sy0Var;
        sy0 j = qp8.j(activity, false, 1, wueVar);
        LinearLayout n = of4.n(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pm.M(24.0f), 0, 0);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setAspectFit(true);
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(wf0Var, g2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        qp8.y(textView, ave.A6, wueVar, null, 2131742264);
        linearLayout.addView(textView, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        qp8.y(textView2, ave.t6, wueVar, null, 2131742422);
        textView2.setMaxWidth(pm.M(330.0f));
        textView2.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, g2i.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout q0 = q0(0, size, wueVar, activity, arrayList);
        LinearLayout q02 = q0(size, arrayList.size(), wueVar, activity, arrayList);
        linearLayout3.addView(q0, g2i.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), g2i.o(10, 0));
        linearLayout3.addView(q02, g2i.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, g2i.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, g2i.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        n.addView(linearLayout, g2i.o(-1, -2));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        n.addView(k61Var, g2i.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = n;
        j.D();
        if (psfVar != null) {
            int i = ave.k7;
            k61Var.setColor(ave.u0(i, wueVar));
            if (k61Var.getBackground() != null) {
                Drawable background = k61Var.getBackground();
                xve M = bwe.M(i);
                k61Var.setBackground(background);
                bwe.j(k61Var, background, M, null, wueVar);
            }
            k61Var.setText(rf6.M0(2131742548, null));
            sy0Var = j;
            k61Var.setOnClickListener(new vh(activity, wueVar, psfVar, sy0Var, (byte) 20));
        } else {
            sy0Var = j;
            k61Var.setText(rf6.M0(2131742534, null));
            k61Var.setOnClickListener(new mi(sy0Var, (byte) 7));
        }
        sy0Var.show();
    }

    public static void s0(Activity activity, wue wueVar, yjf yjfVar) {
        sy0 j = qp8.j(activity, false, 1, wueVar);
        LinearLayout n = of4.n(activity, 1);
        n.setPadding(0, 0, 0, pm.M(8.0f));
        LinearLayout n2 = of4.n(activity, 1);
        n2.setPadding(pm.M(36.0f), 0, pm.M(36.0f), 0);
        q4f q4fVar = new q4f(activity, wueVar);
        q4fVar.setPadding(pm.M(0.0f), pm.M(24.0f), pm.M(0.0f), pm.M(4.0f));
        q4fVar.setEmojiSize(100);
        wf0 wf0Var = q4fVar.b;
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "📝", "100_100");
        n2.addView(q4fVar, g2i.r(-1, -2, 7));
        String M0 = rf6.M0(2131742419, null);
        aa6 aa6Var = q4fVar.c;
        CharSequence m = wx3.m(M0, aa6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = rf6.M0(2131742420, null);
        aa6 aa6Var2 = q4fVar.d;
        q4fVar.a(m, wx3.m(M02, aa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.X(aa6Var2, ave.t6, wueVar);
        ws7.i(aa6Var);
        ws7.i(aa6Var2);
        n2.addView(p0(activity, wueVar, 2131232869, rf6.M0(2131742418, null)));
        n2.addView(p0(activity, wueVar, 2131232873, rf6.M0(2131742423, null)));
        n2.addView(p0(activity, wueVar, 2131232871, rf6.M0(2131742417, null)));
        n.addView(n2, g2i.o(-1, -2));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131742421, null), false, true);
        n.addView(k61Var, g2i.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = n;
        j.D();
        k61Var.setOnClickListener(new vh(k61Var, yjfVar, j, wueVar, (byte) 21));
        j.show();
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == ws7.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131742485, null);
    }

    @Override
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                c2g c2gVar = new c2g();
                c2gVar.s = F.G();
                presentFragment(c2gVar);
                return;
            }
            s0(getParentActivity(), getResourceProvider(), new d2g(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(500L);
            f2g f2gVar = new f2g(this, bfVar, F2);
            c.V("emulate disable backup: when ready");
            hh4 hh4Var = new hh4(F2, f2gVar, (byte) 28);
            if (F2.R() && F2.f != null) {
                hh4Var.run();
            } else {
                F2.y.add(new WeakReference(hh4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            d2g d2gVar = new d2g(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new hh4(F3, d2gVar, (byte) 26));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = rf6.M0(2131742544, null);
            String M02 = rf6.M0(2131742545, null);
            boolean z = n21.a;
            bf f0 = sk.f0(parentActivity, M0, M02, null, rf6.M0(2131742547, null), new d2g(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, f0.m1);
            }
        } else if (affVar.J(h2g.class)) {
            String charSequence = affVar.m.toString();
            s0(getParentActivity(), getResourceProvider(), new qv0(this, c.F(this.currentAccount), charSequence, new l85(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0() {
        wzf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void l0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = n21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = rf6.M0(2131742415, null);
        alertDialog$Builder.j(rf6.M0(2131742557, null), new da8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(rf6.M0(2131742497, null), new vtf(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void m0(yjf yjfVar, l85 l85Var, v75 v75Var) {
        if (v75Var == null) {
            yjfVar.a("STORAGE_FAILED");
            return;
        }
        yjfVar.a(null);
        ArrayList i = v75Var.i();
        Activity parentActivity = getParentActivity();
        wue wueVar = this.resourceProvider;
        boolean z = n21.a;
        r0(parentActivity, i, wueVar, new psf(this, l85Var, (byte) 26));
    }

    public final void n0(yjf yjfVar, v75 v75Var, String str) {
        if (str != null) {
            yjfVar.a(str);
        } else if (v75Var == null) {
            yjfVar.a("WORDS_NULL");
        } else {
            yjfVar.a(null);
            r0(getParentActivity(), v75Var.i(), this.resourceProvider, null);
        }
    }

    public final void o0(yjf yjfVar) {
        c.F(this.currentAccount).H(true, false, false, new cd7(this, yjfVar, (byte) 22));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s75) obj).close();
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
