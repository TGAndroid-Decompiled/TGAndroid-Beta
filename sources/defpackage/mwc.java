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
public final class mwc extends pcc implements kp7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, wqb wqbVar, int i, String str) {
        LinearLayout m = ht2.m(activity, 0);
        m.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = brb.G6;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, dve.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        asb.X(textView, i2, wqbVar);
        textView.setText(hm.S2(str));
        m.addView(textView, dve.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout j0(int i, int i2, wqb wqbVar, Context context, ArrayList arrayList) {
        LinearLayout j = mk9.j(context, 1);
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
            asb.X(textView, brb.z6, wqbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = um8.m(linearLayout, textView, dve.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(hm.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            asb.X(m, brb.G6, wqbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, dve.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, dve.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, wqb wqbVar, xmc xmcVar) {
        my0 my0Var;
        my0 i = um8.i(activity, false, 1, wqbVar);
        LinearLayout m = ht2.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, hm.L(24.0f), 0, 0);
        df0 df0Var = new df0(activity);
        df0Var.setAspectFit(true);
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(df0Var, dve.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        um8.x(textView, brb.G6, wqbVar, null, 2131742554);
        linearLayout.addView(textView, dve.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        um8.x(textView2, brb.z6, wqbVar, null, 2131742636);
        textView2.setMaxWidth(hm.L(330.0f));
        textView2.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, dve.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, wqbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), wqbVar, activity, arrayList);
        linearLayout3.addView(j0, dve.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), dve.o(10, 0));
        linearLayout3.addView(j02, dve.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, dve.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, dve.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, dve.o(-1, -2));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        m.addView(c61Var, dve.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.O = m;
        i.J();
        if (xmcVar != null) {
            int i2 = brb.q7;
            c61Var.setColor(brb.v0(i2, wqbVar));
            if (c61Var.getBackground() != null) {
                Drawable background = c61Var.getBackground();
                wrb M = asb.M(i2);
                c61Var.setBackground(background);
                asb.j(c61Var, background, M, null, wqbVar);
            }
            c61Var.setText(nd6.M0(2131742761, null));
            my0Var = i;
            c61Var.setOnClickListener(new ch(activity, wqbVar, xmcVar, my0Var, (byte) 18));
        } else {
            my0Var = i;
            c61Var.setText(nd6.M0(2131742747, null));
            c61Var.setOnClickListener(new rh(my0Var, (byte) 8));
        }
        my0Var.show();
    }

    public static void l0(Activity activity, wqb wqbVar, rfc rfcVar) {
        my0 i = um8.i(activity, false, 1, wqbVar);
        LinearLayout m = ht2.m(activity, 1);
        m.setPadding(0, 0, 0, hm.L(8.0f));
        LinearLayout m2 = ht2.m(activity, 1);
        m2.setPadding(hm.L(36.0f), 0, hm.L(36.0f), 0);
        r0c r0cVar = new r0c(activity, wqbVar);
        r0cVar.setPadding(hm.L(0.0f), hm.L(24.0f), hm.L(0.0f), hm.L(4.0f));
        r0cVar.setEmojiSize(100);
        df0 df0Var = r0cVar.b;
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(r0cVar, dve.r(-1, -2, 7));
        String M0 = nd6.M0(2131742633, null);
        n86 n86Var = r0cVar.c;
        CharSequence m3 = uw3.m(M0, n86Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = nd6.M0(2131742634, null);
        n86 n86Var2 = r0cVar.d;
        r0cVar.a(m3, uw3.m(M02, n86Var2.getPaint().getFontMetricsInt(), false, null, 0));
        asb.X(n86Var, brb.G6, wqbVar);
        asb.X(n86Var2, brb.z6, wqbVar);
        op7.i(n86Var);
        op7.i(n86Var2);
        m2.addView(i0(activity, wqbVar, 2131232854, nd6.M0(2131742632, null)));
        m2.addView(i0(activity, wqbVar, 2131232858, nd6.M0(2131742637, null)));
        m2.addView(i0(activity, wqbVar, 2131232856, nd6.M0(2131742631, null)));
        m.addView(m2, dve.o(-1, -2));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        c61Var.i(nd6.M0(2131742635, null), false, true);
        m.addView(c61Var, dve.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.O = m;
        i.J();
        c61Var.setOnClickListener(new ch(c61Var, rfcVar, i, wqbVar, (byte) 19));
        i.show();
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131742698, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        if (i == 1) {
            c C = c.C(this.currentAccount);
            if (C.f()) {
                gwc gwcVar = new gwc();
                gwcVar.s = C.D();
                presentFragment(gwcVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new hwc(this, (byte) 0));
        } else if (i == 3) {
            c C2 = c.C(this.currentAccount);
            ie ieVar = new ie(3, null, getParentActivity());
            ieVar.q(500L);
            p pVar = new p(this, ieVar, C2, (byte) 28);
            c.P("emulate disable backup: when ready");
            vf4 vf4Var = new vf4(C2, pVar, (byte) 17);
            if (C2.M() && C2.f != null) {
                vf4Var.run();
            } else {
                C2.x.add(new WeakReference(vf4Var));
            }
        } else if (i == 2) {
            c C3 = c.C(this.currentAccount);
            hwc hwcVar = new hwc(this, (byte) 1);
            c.P("enable backup: when ready...");
            C3.A0(new vf4(C3, hwcVar, (byte) 15));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = nd6.M0(2131742757, null);
            String M02 = nd6.M0(2131742758, null);
            boolean z = f21.a;
            ie f0 = jk.f0(parentActivity, M0, M02, null, nd6.M0(2131742760, null), new hwc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, f0.j1);
            }
        } else if (ebcVar.H(kwc.class)) {
            String charSequence = ebcVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new kv0(this, c.C(this.currentAccount), charSequence, new d55(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.t1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        ytc.L0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == op7.d4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c C = c.C(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = f21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = nd6.M0(2131742629, null);
        alertDialog$Builder.j(nd6.M0(2131742770, null), new w68(this, bool, C, (byte) 22));
        alertDialog$Builder.g(nd6.M0(2131742710, null), new sz9(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(rfc rfcVar, d55 d55Var, v45 v45Var) {
        if (v45Var == null) {
            rfcVar.a("STORAGE_FAILED");
            return;
        }
        rfcVar.a(null);
        ArrayList f = v45Var.f();
        Activity parentActivity = getParentActivity();
        wqb wqbVar = this.resourceProvider;
        boolean z = f21.a;
        k0(parentActivity, f, wqbVar, new xmc(this, d55Var, (byte) 24));
    }

    public final void g0(rfc rfcVar, v45 v45Var, String str) {
        if (str != null) {
            rfcVar.a(str);
        } else if (v45Var == null) {
            rfcVar.a("WORDS_NULL");
        } else {
            rfcVar.a(null);
            k0(getParentActivity(), v45Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(rfc rfcVar) {
        c.C(this.currentAccount).E(true, false, false, new yb7(this, rfcVar, (byte) 20));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.d4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.d4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s45) obj).close();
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
