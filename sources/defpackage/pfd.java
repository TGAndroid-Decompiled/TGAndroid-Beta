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
public final class pfd extends ltc implements r28 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, z6c z6cVar, int i, String str) {
        LinearLayout m = pl4.m(activity, 0);
        m.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = d7c.A6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, eff.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i2, z6cVar);
        textView.setText(cn.W2(str));
        m.addView(textView, eff.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout q0(int i, int i2, z6c z6cVar, Context context, ArrayList arrayList) {
        LinearLayout j = hd9.j(context, 1);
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
            f8c.X(textView, d7c.t6, z6cVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = hd9.l(linearLayout, textView, eff.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(cn.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            f8c.X(l, d7c.A6, z6cVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, eff.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, eff.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void r0(Activity activity, ArrayList arrayList, z6c z6cVar, l9d l9dVar) {
        h01 h01Var;
        h01 j = k09.j(activity, false, 1, z6cVar);
        LinearLayout m = pl4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cn.M(24.0f), 0, 0);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(yg0Var, eff.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        k09.y(textView, d7c.A6, z6cVar, null, 2131742301);
        linearLayout.addView(textView, eff.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        k09.y(textView2, d7c.t6, z6cVar, null, 2131742459);
        textView2.setMaxWidth(cn.M(330.0f));
        textView2.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, eff.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout q0 = q0(0, size, z6cVar, activity, arrayList);
        LinearLayout q02 = q0(size, arrayList.size(), z6cVar, activity, arrayList);
        linearLayout3.addView(q0, eff.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), eff.o(10, 0));
        linearLayout3.addView(q02, eff.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, eff.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, eff.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, eff.o(-1, -2));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        m.addView(d81Var, eff.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.E();
        if (l9dVar != null) {
            int i = d7c.k7;
            d81Var.setColor(d7c.u0(i, z6cVar));
            if (d81Var.getBackground() != null) {
                Drawable background = d81Var.getBackground();
                b8c M = f8c.M(i);
                d81Var.setBackground(background);
                f8c.j(d81Var, background, M, null, z6cVar);
            }
            d81Var.setText(uo6.M0(2131742585, null));
            h01Var = j;
            d81Var.setOnClickListener(new xh(activity, z6cVar, l9dVar, h01Var, (byte) 19));
        } else {
            h01Var = j;
            d81Var.setText(uo6.M0(2131742571, null));
            d81Var.setOnClickListener(new mi(h01Var, (byte) 8));
        }
        h01Var.show();
    }

    public static void s0(Activity activity, z6c z6cVar, cxc cxcVar) {
        h01 j = k09.j(activity, false, 1, z6cVar);
        LinearLayout m = pl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(8.0f));
        LinearLayout m2 = pl4.m(activity, 1);
        m2.setPadding(cn.M(36.0f), 0, cn.M(36.0f), 0);
        fhc fhcVar = new fhc(activity, z6cVar);
        fhcVar.setPadding(cn.M(0.0f), cn.M(24.0f), cn.M(0.0f), cn.M(4.0f));
        fhcVar.setEmojiSize(100);
        yg0 yg0Var = fhcVar.b;
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(fhcVar, eff.r(-1, -2, 7));
        String M0 = uo6.M0(2131742456, null);
        tj6 tj6Var = fhcVar.c;
        CharSequence m3 = s24.m(M0, tj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = uo6.M0(2131742457, null);
        tj6 tj6Var2 = fhcVar.d;
        fhcVar.a(m3, s24.m(M02, tj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        f8c.X(tj6Var, d7c.A6, z6cVar);
        f8c.X(tj6Var2, d7c.t6, z6cVar);
        v28.i(tj6Var);
        v28.i(tj6Var2);
        m2.addView(p0(activity, z6cVar, 2131232869, uo6.M0(2131742455, null)));
        m2.addView(p0(activity, z6cVar, 2131232873, uo6.M0(2131742460, null)));
        m2.addView(p0(activity, z6cVar, 2131232871, uo6.M0(2131742454, null)));
        m.addView(m2, eff.o(-1, -2));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131742458, null), false, true);
        m.addView(d81Var, eff.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.E();
        d81Var.setOnClickListener(new xh(d81Var, cxcVar, j, z6cVar, (byte) 20));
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
        if (i == v28.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void g0(java.util.ArrayList r9, defpackage.jtc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pfd.g0(java.util.ArrayList, jtc):void");
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131742522, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                hfd hfdVar = new hfd();
                hfdVar.s = F.G();
                presentFragment(hfdVar);
                return;
            }
            s0(getParentActivity(), getResourceProvider(), new ifd(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(500L);
            lfd lfdVar = new lfd(this, efVar, F2);
            c.V("emulate disable backup: when ready");
            jn4 jn4Var = new jn4(F2, lfdVar, (byte) 28);
            if (F2.R() && F2.f != null) {
                jn4Var.run();
            } else {
                F2.y.add(new WeakReference(jn4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            ifd ifdVar = new ifd(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new jn4(F3, ifdVar, (byte) 26));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = uo6.M0(2131742581, null);
            String M02 = uo6.M0(2131742582, null);
            boolean z = e41.a;
            ef f0 = el.f0(parentActivity, M0, M02, null, uo6.M0(2131742584, null), new ifd(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, f0.m1);
            }
        } else if (yrcVar.J(nfd.class)) {
            String charSequence = yrcVar.m.toString();
            s0(getParentActivity(), getResourceProvider(), new fx0(this, c.F(this.currentAccount), charSequence, new lf5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0() {
        ycd.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void l0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = e41.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = uo6.M0(2131742452, null);
        alertDialog$Builder.j(uo6.M0(2131742594, null), new jk8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(uo6.M0(2131742534, null), new jfd(this, bool, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void m0(cxc cxcVar, lf5 lf5Var, ue5 ue5Var) {
        if (ue5Var == null) {
            cxcVar.a("STORAGE_FAILED");
            return;
        }
        cxcVar.a(null);
        ArrayList i = ue5Var.i();
        Activity parentActivity = getParentActivity();
        z6c z6cVar = this.resourceProvider;
        boolean z = e41.a;
        r0(parentActivity, i, z6cVar, new l9d(this, lf5Var, (byte) 20));
    }

    public final void n0(cxc cxcVar, ue5 ue5Var, String str) {
        if (str != null) {
            cxcVar.a(str);
        } else if (ue5Var == null) {
            cxcVar.a("WORDS_NULL");
        } else {
            cxcVar.a(null);
            r0(getParentActivity(), ue5Var.i(), this.resourceProvider, null);
        }
    }

    public final void o0(cxc cxcVar) {
        c.F(this.currentAccount).H(true, false, false, new ym7(this, cxcVar, (byte) 21));
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((re5) obj).close();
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
