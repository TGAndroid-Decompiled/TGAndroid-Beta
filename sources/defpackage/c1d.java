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
public final class c1d extends chc implements nt7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, hvb hvbVar, int i, String str) {
        LinearLayout l = tg4.l(activity, 0);
        l.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = lvb.G6;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, j0f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, i2, hvbVar);
        textView.setText(pl.U2(str));
        l.addView(textView, j0f.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, hvb hvbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = io9.i(context, 1);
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
            jwb.X(textView, lvb.z6, hvbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = xq8.m(linearLayout, textView, j0f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(pl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            jwb.X(m, lvb.G6, hvbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, j0f.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, j0f.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void k0(Activity activity, ArrayList arrayList, hvb hvbVar, ixc ixcVar) {
        ly0 ly0Var;
        ly0 i = xq8.i(activity, false, 1, hvbVar);
        LinearLayout l = tg4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pl.M(24.0f), 0, 0);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        sw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(bf0Var, j0f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        xq8.x(textView, lvb.G6, hvbVar, null, 2131742454);
        linearLayout.addView(textView, j0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        xq8.x(textView2, lvb.z6, hvbVar, null, 2131742609);
        textView2.setMaxWidth(pl.M(330.0f));
        textView2.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j0f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, hvbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), hvbVar, activity, arrayList);
        linearLayout3.addView(j0, j0f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), j0f.o(10, 0));
        linearLayout3.addView(j02, j0f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, j0f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, j0f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, j0f.o(-1, -2));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        l.addView(b61Var, j0f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.F();
        if (ixcVar != null) {
            int i2 = lvb.q7;
            b61Var.setColor(lvb.v0(i2, hvbVar));
            if (b61Var.getBackground() != null) {
                Drawable background = b61Var.getBackground();
                fwb M = jwb.M(i2);
                b61Var.setBackground(background);
                jwb.j(b61Var, background, M, null, hvbVar);
            }
            b61Var.setText(ag6.M0(2131742734, null));
            ly0Var = i;
            b61Var.setOnClickListener(new kg(activity, hvbVar, ixcVar, ly0Var, (byte) 19));
        } else {
            ly0Var = i;
            b61Var.setText(ag6.M0(2131742720, null));
            b61Var.setOnClickListener(new zg(ly0Var, (byte) 8));
        }
        ly0Var.show();
    }

    public static void l0(Activity activity, hvb hvbVar, fkc fkcVar) {
        ly0 i = xq8.i(activity, false, 1, hvbVar);
        LinearLayout l = tg4.l(activity, 1);
        l.setPadding(0, 0, 0, pl.M(8.0f));
        LinearLayout l2 = tg4.l(activity, 1);
        l2.setPadding(pl.M(36.0f), 0, pl.M(36.0f), 0);
        d5c d5cVar = new d5c(activity, hvbVar);
        d5cVar.setPadding(pl.M(0.0f), pl.M(24.0f), pl.M(0.0f), pl.M(4.0f));
        d5cVar.setEmojiSize(100);
        bf0 bf0Var = d5cVar.b;
        bf0Var.getImageReceiver().d = pl.u0();
        sw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(d5cVar, j0f.r(-1, -2, 7));
        String M0 = ag6.M0(2131742606, null);
        ya6 ya6Var = d5cVar.c;
        CharSequence m = ux3.m(M0, ya6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ag6.M0(2131742607, null);
        ya6 ya6Var2 = d5cVar.d;
        d5cVar.a(m, ux3.m(M02, ya6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        jwb.X(ya6Var, lvb.G6, hvbVar);
        jwb.X(ya6Var2, lvb.z6, hvbVar);
        rt7.i(ya6Var);
        rt7.i(ya6Var2);
        l2.addView(i0(activity, hvbVar, 2131232861, ag6.M0(2131742605, null)));
        l2.addView(i0(activity, hvbVar, 2131232865, ag6.M0(2131742610, null)));
        l2.addView(i0(activity, hvbVar, 2131232863, ag6.M0(2131742604, null)));
        l.addView(l2, j0f.o(-1, -2));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(ag6.M0(2131742608, null), false, true);
        l.addView(b61Var, j0f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.F();
        b61Var.setOnClickListener(new kg(b61Var, fkcVar, i, hvbVar, (byte) 20));
        i.show();
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131742671, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        int i = rfcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                w0d w0dVar = new w0d();
                w0dVar.s = D.E();
                presentFragment(w0dVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new x0d(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(500L);
            p pVar = new p(this, qdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            vh4 vh4Var = new vh4(D2, pVar, (byte) 17);
            if (D2.P() && D2.f != null) {
                vh4Var.run();
            } else {
                D2.x.add(new WeakReference(vh4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            x0d x0dVar = new x0d(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new vh4(D3, x0dVar, (byte) 15));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = ag6.M0(2131742730, null);
            String M02 = ag6.M0(2131742731, null);
            boolean z = e21.a;
            qd f0 = rj.f0(parentActivity, M0, M02, null, ag6.M0(2131742733, null), new x0d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, f0.j1);
            }
        } else if (rfcVar.I(a1d.class)) {
            String charSequence = rfcVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new jv0(this, c.D(this.currentAccount), charSequence, new m75(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        pyc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == rt7.e4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = e21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = ag6.M0(2131742602, null);
        alertDialog$Builder.j(ag6.M0(2131742743, null), new wa8(this, bool, D, (byte) 22));
        alertDialog$Builder.g(ag6.M0(2131742683, null), new q3a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(fkc fkcVar, m75 m75Var, v65 v65Var) {
        if (v65Var == null) {
            fkcVar.a("STORAGE_FAILED");
            return;
        }
        fkcVar.a(null);
        ArrayList f = v65Var.f();
        Activity parentActivity = getParentActivity();
        hvb hvbVar = this.resourceProvider;
        boolean z = e21.a;
        k0(parentActivity, f, hvbVar, new ixc(this, m75Var, (byte) 9));
    }

    public final void g0(fkc fkcVar, v65 v65Var, String str) {
        if (str != null) {
            fkcVar.a(str);
        } else if (v65Var == null) {
            fkcVar.a("WORDS_NULL");
        } else {
            fkcVar.a(null);
            k0(getParentActivity(), v65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(fkc fkcVar) {
        c.D(this.currentAccount).F(true, false, false, new xe7(this, fkcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s65) obj).close();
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
