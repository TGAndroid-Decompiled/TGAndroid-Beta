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
public final class nzc extends nfc implements as7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, stb stbVar, int i, String str) {
        LinearLayout l = zt2.l(activity, 0);
        l.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = wtb.G6;
        uub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, sye.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i2, stbVar);
        textView.setText(pl.U2(str));
        l.addView(textView, sye.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, stb stbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = ep9.i(context, 1);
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
            uub.X(textView, wtb.z6, stbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = op8.m(linearLayout, textView, sye.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(pl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            uub.X(m, wtb.G6, stbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, sye.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, sye.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void k0(Activity activity, ArrayList arrayList, stb stbVar, jmc jmcVar) {
        ly0 ly0Var;
        ly0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout l = zt2.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pl.M(24.0f), 0, 0);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(bf0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        op8.x(textView, wtb.G6, stbVar, null, 2131742496);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        op8.x(textView2, wtb.z6, stbVar, null, 2131742651);
        textView2.setMaxWidth(pl.M(330.0f));
        textView2.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, stbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), stbVar, activity, arrayList);
        linearLayout3.addView(j0, sye.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), sye.o(10, 0));
        linearLayout3.addView(j02, sye.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, sye.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, sye.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, sye.o(-1, -2));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        l.addView(b61Var, sye.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.F();
        if (jmcVar != null) {
            int i2 = wtb.q7;
            b61Var.setColor(wtb.v0(i2, stbVar));
            if (b61Var.getBackground() != null) {
                Drawable background = b61Var.getBackground();
                qub M = uub.M(i2);
                b61Var.setBackground(background);
                uub.j(b61Var, background, M, null, stbVar);
            }
            b61Var.setText(qf6.M0(2131742776, null));
            ly0Var = i;
            b61Var.setOnClickListener(new kg(activity, stbVar, jmcVar, ly0Var, (byte) 18));
        } else {
            ly0Var = i;
            b61Var.setText(qf6.M0(2131742762, null));
            b61Var.setOnClickListener(new zg(ly0Var, (byte) 8));
        }
        ly0Var.show();
    }

    public static void l0(Activity activity, stb stbVar, qic qicVar) {
        ly0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout l = zt2.l(activity, 1);
        l.setPadding(0, 0, 0, pl.M(8.0f));
        LinearLayout l2 = zt2.l(activity, 1);
        l2.setPadding(pl.M(36.0f), 0, pl.M(36.0f), 0);
        p3c p3cVar = new p3c(activity, stbVar);
        p3cVar.setPadding(pl.M(0.0f), pl.M(24.0f), pl.M(0.0f), pl.M(4.0f));
        p3cVar.setEmojiSize(100);
        bf0 bf0Var = p3cVar.b;
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(p3cVar, sye.r(-1, -2, 7));
        String M0 = qf6.M0(2131742648, null);
        oa6 oa6Var = p3cVar.c;
        CharSequence m = tx3.m(M0, oa6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = qf6.M0(2131742649, null);
        oa6 oa6Var2 = p3cVar.d;
        p3cVar.a(m, tx3.m(M02, oa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        uub.X(oa6Var, wtb.G6, stbVar);
        uub.X(oa6Var2, wtb.z6, stbVar);
        es7.i(oa6Var);
        es7.i(oa6Var2);
        l2.addView(i0(activity, stbVar, 2131232857, qf6.M0(2131742647, null)));
        l2.addView(i0(activity, stbVar, 2131232861, qf6.M0(2131742652, null)));
        l2.addView(i0(activity, stbVar, 2131232859, qf6.M0(2131742646, null)));
        l.addView(l2, sye.o(-1, -2));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(qf6.M0(2131742650, null), false, true);
        l.addView(b61Var, sye.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.F();
        b61Var.setOnClickListener(new kg(b61Var, qicVar, i, stbVar, (byte) 19));
        i.show();
    }

    @Override
    public final void Z(java.util.ArrayList r9, defpackage.lfc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzc.Z(java.util.ArrayList, lfc):void");
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131742713, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                hzc hzcVar = new hzc();
                hzcVar.s = D.E();
                presentFragment(hzcVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new izc(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(500L);
            p pVar = new p(this, qdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            ji4 ji4Var = new ji4(D2, pVar, (byte) 15);
            if (D2.P() && D2.f != null) {
                ji4Var.run();
            } else {
                D2.x.add(new WeakReference(ji4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            izc izcVar = new izc(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new ji4(D3, izcVar, (byte) 13));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = qf6.M0(2131742772, null);
            String M02 = qf6.M0(2131742773, null);
            boolean z = e21.a;
            qd f0 = rj.f0(parentActivity, M0, M02, null, qf6.M0(2131742775, null), new izc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, f0.j1);
            }
        } else if (cecVar.I(lzc.class)) {
            String charSequence = cecVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new jv0(this, c.D(this.currentAccount), charSequence, new e75(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        ywc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == es7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = e21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = qf6.M0(2131742644, null);
        alertDialog$Builder.j(qf6.M0(2131742785, null), new o98(this, bool, D, (byte) 22));
        alertDialog$Builder.g(qf6.M0(2131742725, null), new k2a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(qic qicVar, e75 e75Var, n65 n65Var) {
        if (n65Var == null) {
            qicVar.a("STORAGE_FAILED");
            return;
        }
        qicVar.a(null);
        ArrayList f = n65Var.f();
        Activity parentActivity = getParentActivity();
        stb stbVar = this.resourceProvider;
        boolean z = e21.a;
        k0(parentActivity, f, stbVar, new jmc(this, e75Var, (byte) 28));
    }

    public final void g0(qic qicVar, n65 n65Var, String str) {
        if (str != null) {
            qicVar.a(str);
        } else if (n65Var == null) {
            qicVar.a("WORDS_NULL");
        } else {
            qicVar.a(null);
            k0(getParentActivity(), n65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(qic qicVar) {
        c.D(this.currentAccount).F(true, false, false, new ne7(this, qicVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k65) obj).close();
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
