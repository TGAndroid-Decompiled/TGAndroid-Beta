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
public final class mzc extends mfc implements zr7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, rtb rtbVar, int i, String str) {
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = wtb.G6;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, sye.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i2, rtbVar);
        textView.setText(ol.T2(str));
        m.addView(textView, sye.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout j0(int i, int i2, rtb rtbVar, Context context, ArrayList arrayList) {
        LinearLayout j = cn9.j(context, 1);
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
            uub.X(textView, wtb.z6, rtbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = np8.m(linearLayout, textView, sye.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(ol.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            uub.X(m, wtb.G6, rtbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, sye.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, sye.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, rtb rtbVar, imc imcVar) {
        ky0 ky0Var;
        ky0 i = np8.i(activity, false, 1, rtbVar);
        LinearLayout m = wt2.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ol.M(24.0f), 0, 0);
        af0 af0Var = new af0(activity);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        gw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(af0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        np8.x(textView, wtb.G6, rtbVar, null, 2131742499);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        np8.x(textView2, wtb.z6, rtbVar, null, 2131742654);
        textView2.setMaxWidth(ol.M(330.0f));
        textView2.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, rtbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), rtbVar, activity, arrayList);
        linearLayout3.addView(j0, sye.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), sye.o(10, 0));
        linearLayout3.addView(j02, sye.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, sye.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, sye.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, sye.o(-1, -2));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        m.addView(a61Var, sye.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = m;
        i.F();
        if (imcVar != null) {
            int i2 = wtb.q7;
            a61Var.setColor(wtb.v0(i2, rtbVar));
            if (a61Var.getBackground() != null) {
                Drawable background = a61Var.getBackground();
                qub M = uub.M(i2);
                a61Var.setBackground(background);
                uub.j(a61Var, background, M, null, rtbVar);
            }
            a61Var.setText(of6.M0(2131742779, null));
            ky0Var = i;
            a61Var.setOnClickListener(new jg(activity, rtbVar, imcVar, ky0Var, (byte) 18));
        } else {
            ky0Var = i;
            a61Var.setText(of6.M0(2131742765, null));
            a61Var.setOnClickListener(new yg(ky0Var, (byte) 8));
        }
        ky0Var.show();
    }

    public static void l0(Activity activity, rtb rtbVar, pic picVar) {
        ky0 i = np8.i(activity, false, 1, rtbVar);
        LinearLayout m = wt2.m(activity, 1);
        m.setPadding(0, 0, 0, ol.M(8.0f));
        LinearLayout m2 = wt2.m(activity, 1);
        m2.setPadding(ol.M(36.0f), 0, ol.M(36.0f), 0);
        o3c o3cVar = new o3c(activity, rtbVar);
        o3cVar.setPadding(ol.M(0.0f), ol.M(24.0f), ol.M(0.0f), ol.M(4.0f));
        o3cVar.setEmojiSize(100);
        af0 af0Var = o3cVar.b;
        af0Var.getImageReceiver().d = ol.u0();
        gw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(o3cVar, sye.r(-1, -2, 7));
        String M0 = of6.M0(2131742651, null);
        ma6 ma6Var = o3cVar.c;
        CharSequence m3 = sx3.m(M0, ma6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = of6.M0(2131742652, null);
        ma6 ma6Var2 = o3cVar.d;
        o3cVar.a(m3, sx3.m(M02, ma6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        uub.X(ma6Var, wtb.G6, rtbVar);
        uub.X(ma6Var2, wtb.z6, rtbVar);
        ds7.i(ma6Var);
        ds7.i(ma6Var2);
        m2.addView(i0(activity, rtbVar, 2131232857, of6.M0(2131742650, null)));
        m2.addView(i0(activity, rtbVar, 2131232861, of6.M0(2131742655, null)));
        m2.addView(i0(activity, rtbVar, 2131232859, of6.M0(2131742649, null)));
        m.addView(m2, sye.o(-1, -2));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(of6.M0(2131742653, null), false, true);
        m.addView(a61Var, sye.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = m;
        i.F();
        a61Var.setOnClickListener(new jg(a61Var, picVar, i, rtbVar, (byte) 19));
        i.show();
    }

    @Override
    public final void Z(java.util.ArrayList r9, defpackage.kfc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzc.Z(java.util.ArrayList, kfc):void");
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131742716, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        int i = becVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                gzc gzcVar = new gzc();
                gzcVar.s = D.E();
                presentFragment(gzcVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new hzc(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(500L);
            p pVar = new p(this, pdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            ii4 ii4Var = new ii4(D2, pVar, (byte) 15);
            if (D2.P() && D2.f != null) {
                ii4Var.run();
            } else {
                D2.x.add(new WeakReference(ii4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            hzc hzcVar = new hzc(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new ii4(D3, hzcVar, (byte) 13));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = of6.M0(2131742775, null);
            String M02 = of6.M0(2131742776, null);
            boolean z = d21.a;
            pd f0 = qj.f0(parentActivity, M0, M02, null, of6.M0(2131742778, null), new hzc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, f0.j1);
            }
        } else if (becVar.I(kzc.class)) {
            String charSequence = becVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new iv0(this, c.D(this.currentAccount), charSequence, new c75(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean c0(bec becVar, View view) {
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
        xwc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == ds7.c4 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = d21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = of6.M0(2131742647, null);
        alertDialog$Builder.j(of6.M0(2131742788, null), new n98(this, bool, D, (byte) 22));
        alertDialog$Builder.g(of6.M0(2131742728, null), new j2a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(pic picVar, c75 c75Var, l65 l65Var) {
        if (l65Var == null) {
            picVar.a("STORAGE_FAILED");
            return;
        }
        picVar.a(null);
        ArrayList f = l65Var.f();
        Activity parentActivity = getParentActivity();
        rtb rtbVar = this.resourceProvider;
        boolean z = d21.a;
        k0(parentActivity, f, rtbVar, new imc(this, c75Var, (byte) 28));
    }

    public final void g0(pic picVar, l65 l65Var, String str) {
        if (str != null) {
            picVar.a(str);
        } else if (l65Var == null) {
            picVar.a("WORDS_NULL");
        } else {
            picVar.a(null);
            k0(getParentActivity(), l65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(pic picVar) {
        c.D(this.currentAccount).F(true, false, false, new le7(this, picVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i65) obj).close();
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
