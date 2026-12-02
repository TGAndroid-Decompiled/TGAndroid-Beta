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
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = xtb.G6;
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, tye.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        vub.X(textView, i2, stbVar);
        textView.setText(ol.T2(str));
        m.addView(textView, tye.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout j0(int i, int i2, stb stbVar, Context context, ArrayList arrayList) {
        LinearLayout j = dn9.j(context, 1);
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
            vub.X(textView, xtb.z6, stbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = op8.m(linearLayout, textView, tye.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(ol.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            vub.X(m, xtb.G6, stbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, tye.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, tye.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, stb stbVar, jmc jmcVar) {
        ky0 ky0Var;
        ky0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout m = wt2.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ol.M(24.0f), 0, 0);
        af0 af0Var = new af0(activity);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(af0Var, tye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        op8.x(textView, xtb.G6, stbVar, null, 2131742499);
        linearLayout.addView(textView, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        op8.x(textView2, xtb.z6, stbVar, null, 2131742654);
        textView2.setMaxWidth(ol.M(330.0f));
        textView2.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, tye.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, stbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), stbVar, activity, arrayList);
        linearLayout3.addView(j0, tye.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), tye.o(10, 0));
        linearLayout3.addView(j02, tye.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, tye.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, tye.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, tye.o(-1, -2));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        m.addView(a61Var, tye.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = m;
        i.F();
        if (jmcVar != null) {
            int i2 = xtb.q7;
            a61Var.setColor(xtb.v0(i2, stbVar));
            if (a61Var.getBackground() != null) {
                Drawable background = a61Var.getBackground();
                rub M = vub.M(i2);
                a61Var.setBackground(background);
                vub.j(a61Var, background, M, null, stbVar);
            }
            a61Var.setText(pf6.M0(2131742779, null));
            ky0Var = i;
            a61Var.setOnClickListener(new jg(activity, stbVar, jmcVar, ky0Var, (byte) 18));
        } else {
            ky0Var = i;
            a61Var.setText(pf6.M0(2131742765, null));
            a61Var.setOnClickListener(new yg(ky0Var, (byte) 8));
        }
        ky0Var.show();
    }

    public static void l0(Activity activity, stb stbVar, qic qicVar) {
        ky0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout m = wt2.m(activity, 1);
        m.setPadding(0, 0, 0, ol.M(8.0f));
        LinearLayout m2 = wt2.m(activity, 1);
        m2.setPadding(ol.M(36.0f), 0, ol.M(36.0f), 0);
        p3c p3cVar = new p3c(activity, stbVar);
        p3cVar.setPadding(ol.M(0.0f), ol.M(24.0f), ol.M(0.0f), ol.M(4.0f));
        p3cVar.setEmojiSize(100);
        af0 af0Var = p3cVar.b;
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(p3cVar, tye.r(-1, -2, 7));
        String M0 = pf6.M0(2131742651, null);
        na6 na6Var = p3cVar.c;
        CharSequence m3 = sx3.m(M0, na6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = pf6.M0(2131742652, null);
        na6 na6Var2 = p3cVar.d;
        p3cVar.a(m3, sx3.m(M02, na6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        vub.X(na6Var, xtb.G6, stbVar);
        vub.X(na6Var2, xtb.z6, stbVar);
        es7.i(na6Var);
        es7.i(na6Var2);
        m2.addView(i0(activity, stbVar, 2131232857, pf6.M0(2131742650, null)));
        m2.addView(i0(activity, stbVar, 2131232861, pf6.M0(2131742655, null)));
        m2.addView(i0(activity, stbVar, 2131232859, pf6.M0(2131742649, null)));
        m.addView(m2, tye.o(-1, -2));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(pf6.M0(2131742653, null), false, true);
        m.addView(a61Var, tye.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = m;
        i.F();
        a61Var.setOnClickListener(new jg(a61Var, qicVar, i, stbVar, (byte) 19));
        i.show();
    }

    @Override
    public final void Z(java.util.ArrayList r9, defpackage.lfc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzc.Z(java.util.ArrayList, lfc):void");
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131742716, null);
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
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(500L);
            p pVar = new p(this, pdVar, D2, (byte) 29);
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
            String M0 = pf6.M0(2131742775, null);
            String M02 = pf6.M0(2131742776, null);
            boolean z = d21.a;
            pd f0 = qj.f0(parentActivity, M0, M02, null, pf6.M0(2131742778, null), new izc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, f0.j1);
            }
        } else if (cecVar.I(lzc.class)) {
            String charSequence = cecVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new iv0(this, c.D(this.currentAccount), charSequence, new d75(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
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
            boolean z = d21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = pf6.M0(2131742647, null);
        alertDialog$Builder.j(pf6.M0(2131742788, null), new o98(this, bool, D, (byte) 22));
        alertDialog$Builder.g(pf6.M0(2131742728, null), new k2a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(qic qicVar, d75 d75Var, m65 m65Var) {
        if (m65Var == null) {
            qicVar.a("STORAGE_FAILED");
            return;
        }
        qicVar.a(null);
        ArrayList f = m65Var.f();
        Activity parentActivity = getParentActivity();
        stb stbVar = this.resourceProvider;
        boolean z = d21.a;
        k0(parentActivity, f, stbVar, new jmc(this, d75Var, (byte) 28));
    }

    public final void g0(qic qicVar, m65 m65Var, String str) {
        if (str != null) {
            qicVar.a(str);
        } else if (m65Var == null) {
            qicVar.a("WORDS_NULL");
        } else {
            qicVar.a(null);
            k0(getParentActivity(), m65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(qic qicVar) {
        c.D(this.currentAccount).F(true, false, false, new me7(this, qicVar, (byte) 19));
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
            ((j65) obj).close();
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
