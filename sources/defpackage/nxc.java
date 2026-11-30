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
public final class nxc extends ldc implements hq7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout h0(Activity activity, trb trbVar, int i, String str) {
        LinearLayout l = se4.l(activity, 0);
        l.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = xrb.G6;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, rwe.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, i2, trbVar);
        textView.setText(hl.T2(str));
        l.addView(textView, rwe.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout i0(int i, int i2, trb trbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = jl9.i(context, 1);
        int i4 = i;
        while (i4 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            int i5 = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            vsb.X(textView, xrb.z6, trbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = tn8.m(linearLayout, textView, rwe.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(hl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            vsb.X(m, xrb.G6, trbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, rwe.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, rwe.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void j0(Activity activity, ArrayList arrayList, trb trbVar, nnc nncVar) {
        nx0 nx0Var;
        nx0 i = tn8.i(activity, false, 1, trbVar);
        LinearLayout l = se4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, hl.M(24.0f), 0, 0);
        de0 de0Var = new de0(activity);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(de0Var, rwe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        tn8.x(textView, xrb.G6, trbVar, null, 2131742505);
        linearLayout.addView(textView, rwe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        tn8.x(textView2, xrb.z6, trbVar, null, 2131742660);
        textView2.setMaxWidth(hl.M(330.0f));
        textView2.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, rwe.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout i0 = i0(0, size, trbVar, activity, arrayList);
        LinearLayout i02 = i0(size, arrayList.size(), trbVar, activity, arrayList);
        linearLayout3.addView(i0, rwe.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), rwe.o(10, 0));
        linearLayout3.addView(i02, rwe.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, rwe.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, rwe.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, rwe.o(-1, -2));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        l.addView(d51Var, rwe.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.O = l;
        i.J();
        if (nncVar != null) {
            int i2 = xrb.q7;
            d51Var.setColor(xrb.v0(i2, trbVar));
            if (d51Var.getBackground() != null) {
                Drawable background = d51Var.getBackground();
                rsb M = vsb.M(i2);
                d51Var.setBackground(background);
                vsb.j(d51Var, background, M, null, trbVar);
            }
            d51Var.setText(xd6.M0(2131742785, null));
            nx0Var = i;
            d51Var.setOnClickListener(new cg(activity, trbVar, nncVar, nx0Var, (byte) 18));
        } else {
            nx0Var = i;
            d51Var.setText(xd6.M0(2131742771, null));
            d51Var.setOnClickListener(new rg(nx0Var, (byte) 8));
        }
        nx0Var.show();
    }

    public static void k0(Activity activity, trb trbVar, ngc ngcVar) {
        nx0 i = tn8.i(activity, false, 1, trbVar);
        LinearLayout l = se4.l(activity, 1);
        l.setPadding(0, 0, 0, hl.M(8.0f));
        LinearLayout l2 = se4.l(activity, 1);
        l2.setPadding(hl.M(36.0f), 0, hl.M(36.0f), 0);
        n1c n1cVar = new n1c(activity, trbVar);
        n1cVar.setPadding(hl.M(0.0f), hl.M(24.0f), hl.M(0.0f), hl.M(4.0f));
        n1cVar.setEmojiSize(100);
        de0 de0Var = n1cVar.b;
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(n1cVar, rwe.r(-1, -2, 7));
        String M0 = xd6.M0(2131742657, null);
        v86 v86Var = n1cVar.c;
        CharSequence m = bw3.m(M0, v86Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = xd6.M0(2131742658, null);
        v86 v86Var2 = n1cVar.d;
        n1cVar.a(m, bw3.m(M02, v86Var2.getPaint().getFontMetricsInt(), false, null, 0));
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.X(v86Var2, xrb.z6, trbVar);
        lq7.i(v86Var);
        lq7.i(v86Var2);
        l2.addView(h0(activity, trbVar, 2131232856, xd6.M0(2131742656, null)));
        l2.addView(h0(activity, trbVar, 2131232860, xd6.M0(2131742661, null)));
        l2.addView(h0(activity, trbVar, 2131232858, xd6.M0(2131742655, null)));
        l.addView(l2, rwe.o(-1, -2));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(xd6.M0(2131742659, null), false, true);
        l.addView(d51Var, rwe.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.O = l;
        i.J();
        d51Var.setOnClickListener(new cg(d51Var, ngcVar, i, trbVar, (byte) 19));
        i.show();
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131742722, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        int i = accVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                hxc hxcVar = new hxc();
                hxcVar.s = D.E();
                presentFragment(hxcVar);
                return;
            }
            k0(getParentActivity(), getResourceProvider(), new ixc(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            id idVar = new id(3, null, getParentActivity());
            idVar.q(500L);
            p pVar = new p(this, idVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            vf4 vf4Var = new vf4(D2, pVar, (byte) 16);
            if (D2.P() && D2.f != null) {
                vf4Var.run();
            } else {
                D2.x.add(new WeakReference(vf4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            ixc ixcVar = new ixc(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new vf4(D3, ixcVar, (byte) 14));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = xd6.M0(2131742781, null);
            String M02 = xd6.M0(2131742782, null);
            boolean z = g11.a;
            id f0 = jj.f0(parentActivity, M0, M02, null, xd6.M0(2131742784, null), new ixc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, f0.j1);
            }
        } else if (accVar.H(lxc.class)) {
            String charSequence = accVar.m.toString();
            k0(getParentActivity(), getResourceProvider(), new ku0(this, c.D(this.currentAccount), charSequence, new l55(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    public final void c0() {
        zuc.N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.u1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = g11.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = xd6.M0(2131742653, null);
        alertDialog$Builder.j(xd6.M0(2131742794, null), new u78(this, bool, D, (byte) 22));
        alertDialog$Builder.g(xd6.M0(2131742734, null), new r0a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == lq7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0(ngc ngcVar, l55 l55Var, u45 u45Var) {
        if (u45Var == null) {
            ngcVar.a("STORAGE_FAILED");
            return;
        }
        ngcVar.a(null);
        ArrayList f = u45Var.f();
        Activity parentActivity = getParentActivity();
        trb trbVar = this.resourceProvider;
        boolean z = g11.a;
        j0(parentActivity, f, trbVar, new nnc(this, l55Var, (byte) 27));
    }

    public final void f0(ngc ngcVar, u45 u45Var, String str) {
        if (str != null) {
            ngcVar.a(str);
        } else if (u45Var == null) {
            ngcVar.a("WORDS_NULL");
        } else {
            ngcVar.a(null);
            j0(getParentActivity(), u45Var.f(), this.resourceProvider, null);
        }
    }

    public final void g0(ngc ngcVar) {
        c.D(this.currentAccount).F(true, false, false, new sc7(this, ngcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r45) obj).close();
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
