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
public final class luf extends i8f implements ax7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout q0(Activity activity, ule uleVar, int i, String str) {
        LinearLayout m = sh4.m(activity, 0);
        m.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = yle.A6;
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, euh.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        ane.X(textView, i2, uleVar);
        textView.setText(nm.X2(str));
        m.addView(textView, euh.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout r0(int i, int i2, ule uleVar, Context context, ArrayList arrayList) {
        LinearLayout j = y69.j(context, 1);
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
            ane.X(textView, yle.t6, uleVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = y69.l(linearLayout, textView, euh.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(nm.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            ane.X(l, yle.A6, uleVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, euh.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, euh.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, ule uleVar, lkf lkfVar) {
        dz0 dz0Var;
        dz0 j = nu8.j(activity, false, 1, uleVar);
        LinearLayout m = sh4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, nm.M(24.0f), 0, 0);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        zz6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(cg0Var, euh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        nu8.y(textView, yle.A6, uleVar, null, 2131742266);
        linearLayout.addView(textView, euh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        nu8.y(textView2, yle.t6, uleVar, null, 2131742424);
        textView2.setMaxWidth(nm.M(330.0f));
        textView2.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, euh.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, uleVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), uleVar, activity, arrayList);
        linearLayout3.addView(r0, euh.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), euh.o(10, 0));
        linearLayout3.addView(r02, euh.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, euh.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, euh.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, euh.o(-1, -2));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        m.addView(w61Var, euh.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.D();
        if (lkfVar != null) {
            int i = yle.k7;
            w61Var.setColor(yle.u0(i, uleVar));
            if (w61Var.getBackground() != null) {
                Drawable background = w61Var.getBackground();
                wme M = ane.M(i);
                w61Var.setBackground(background);
                ane.j(w61Var, background, M, null, uleVar);
            }
            w61Var.setText(fj6.M0(2131742550, null));
            dz0Var = j;
            w61Var.setOnClickListener(new th(activity, uleVar, lkfVar, dz0Var, (byte) 20));
        } else {
            dz0Var = j;
            w61Var.setText(fj6.M0(2131742536, null));
            w61Var.setOnClickListener(new ki(dz0Var, (byte) 8));
        }
        dz0Var.show();
    }

    public static void t0(Activity activity, ule uleVar, ubf ubfVar) {
        dz0 j = nu8.j(activity, false, 1, uleVar);
        LinearLayout m = sh4.m(activity, 1);
        m.setPadding(0, 0, 0, nm.M(8.0f));
        LinearLayout m2 = sh4.m(activity, 1);
        m2.setPadding(nm.M(36.0f), 0, nm.M(36.0f), 0);
        uve uveVar = new uve(activity, uleVar);
        uveVar.setPadding(nm.M(0.0f), nm.M(24.0f), nm.M(0.0f), nm.M(4.0f));
        uveVar.setEmojiSize(100);
        cg0 cg0Var = uveVar.b;
        cg0Var.getImageReceiver().d = nm.u0();
        zz6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(uveVar, euh.r(-1, -2, 7));
        String M0 = fj6.M0(2131742421, null);
        od6 od6Var = uveVar.c;
        CharSequence m3 = oz3.m(M0, od6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = fj6.M0(2131742422, null);
        od6 od6Var2 = uveVar.d;
        uveVar.a(m3, oz3.m(M02, od6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        ane.X(od6Var, yle.A6, uleVar);
        ane.X(od6Var2, yle.t6, uleVar);
        ex7.i(od6Var);
        ex7.i(od6Var2);
        m2.addView(q0(activity, uleVar, 2131232869, fj6.M0(2131742420, null)));
        m2.addView(q0(activity, uleVar, 2131232873, fj6.M0(2131742425, null)));
        m2.addView(q0(activity, uleVar, 2131232871, fj6.M0(2131742419, null)));
        m.addView(m2, euh.o(-1, -2));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131742423, null), false, true);
        m.addView(w61Var, euh.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.D();
        w61Var.setOnClickListener(new th(w61Var, ubfVar, j, uleVar, (byte) 21));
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
        xa xaVar;
        if (i == ex7.i4 && (xaVar = this.a) != null) {
            xaVar.j3.O(true);
        }
    }

    @Override
    public final void h0(java.util.ArrayList r9, defpackage.f8f r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.luf.h0(java.util.ArrayList, f8f):void");
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131742487, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                euf eufVar = new euf();
                eufVar.s = F.G();
                presentFragment(eufVar);
                return;
            }
            t0(getParentActivity(), getResourceProvider(), new fuf(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(500L);
            huf hufVar = new huf(this, zeVar, F2);
            c.V("emulate disable backup: when ready");
            nj4 nj4Var = new nj4(F2, hufVar, (byte) 28);
            if (F2.R() && F2.f != null) {
                nj4Var.run();
            } else {
                F2.y.add(new WeakReference(nj4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            fuf fufVar = new fuf(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new nj4(F3, fufVar, (byte) 26));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = fj6.M0(2131742546, null);
            String M02 = fj6.M0(2131742547, null);
            boolean z = z21.a;
            ze f0 = qk.f0(parentActivity, M0, M02, null, fj6.M0(2131742549, null), new fuf(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, f0.m1);
            }
        } else if (v6fVar.J(juf.class)) {
            String charSequence = v6fVar.m.toString();
            t0(getParentActivity(), getResourceProvider(), new bw0(this, c.F(this.currentAccount), charSequence, new fb5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0() {
        wrf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void m0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = z21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = fj6.M0(2131742417, null);
        alertDialog$Builder.j(fj6.M0(2131742559, null), new ue8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(fj6.M0(2131742499, null), new wkf(this, bool, (byte) 2));
        alertDialog$Builder.o();
    }

    public final void n0(ubf ubfVar, fb5 fb5Var, pa5 pa5Var) {
        if (pa5Var == null) {
            ubfVar.a("STORAGE_FAILED");
            return;
        }
        ubfVar.a(null);
        ArrayList i = pa5Var.i();
        Activity parentActivity = getParentActivity();
        ule uleVar = this.resourceProvider;
        boolean z = z21.a;
        s0(parentActivity, i, uleVar, new lkf(this, fb5Var, (byte) 26));
    }

    public final void o0(ubf ubfVar, pa5 pa5Var, String str) {
        if (str != null) {
            ubfVar.a(str);
        } else if (pa5Var == null) {
            ubfVar.a("WORDS_NULL");
        } else {
            ubfVar.a(null);
            s0(getParentActivity(), pa5Var.i(), this.resourceProvider, null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ma5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }

    public final void p0(ubf ubfVar) {
        c.F(this.currentAccount).H(true, false, false, new fh7(this, ubfVar, (byte) 22));
    }
}
