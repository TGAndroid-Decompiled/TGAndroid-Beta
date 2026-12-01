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
public final class oyc extends nec implements gr7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout h0(Activity activity, vsb vsbVar, int i, String str) {
        LinearLayout l = nf4.l(activity, 0);
        l.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = zsb.G6;
        xtb.s(imageView, i2, vsbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, rxe.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        xtb.X(textView, i2, vsbVar);
        textView.setText(gl.T2(str));
        l.addView(textView, rxe.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout i0(int i, int i2, vsb vsbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = jm9.i(context, 1);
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
            xtb.X(textView, zsb.z6, vsbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = vo8.m(linearLayout, textView, rxe.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(gl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            xtb.X(m, zsb.G6, vsbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, rxe.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, rxe.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void j0(Activity activity, ArrayList arrayList, vsb vsbVar, ooc oocVar) {
        yx0 yx0Var;
        yx0 i = vo8.i(activity, false, 1, vsbVar);
        LinearLayout l = nf4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(24.0f), 0, 0);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(ne0Var, rxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        vo8.x(textView, zsb.G6, vsbVar, null, 2131742505);
        linearLayout.addView(textView, rxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vo8.x(textView2, zsb.z6, vsbVar, null, 2131742660);
        textView2.setMaxWidth(gl.M(330.0f));
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, rxe.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout i0 = i0(0, size, vsbVar, activity, arrayList);
        LinearLayout i02 = i0(size, arrayList.size(), vsbVar, activity, arrayList);
        linearLayout3.addView(i0, rxe.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), rxe.o(10, 0));
        linearLayout3.addView(i02, rxe.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, rxe.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, rxe.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, rxe.o(-1, -2));
        o51 o51Var = new o51(vsbVar, activity, true);
        o51Var.setRoundRadius(24);
        l.addView(o51Var, rxe.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.G();
        if (oocVar != null) {
            int i2 = zsb.q7;
            o51Var.setColor(zsb.v0(i2, vsbVar));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                ttb M = xtb.M(i2);
                o51Var.setBackground(background);
                xtb.j(o51Var, background, M, null, vsbVar);
            }
            o51Var.setText(ue6.M0(2131742785, null));
            yx0Var = i;
            o51Var.setOnClickListener(new bg(activity, vsbVar, oocVar, yx0Var, (byte) 18));
        } else {
            yx0Var = i;
            o51Var.setText(ue6.M0(2131742771, null));
            o51Var.setOnClickListener(new qg(yx0Var, (byte) 8));
        }
        yx0Var.show();
    }

    public static void k0(Activity activity, vsb vsbVar, phc phcVar) {
        yx0 i = vo8.i(activity, false, 1, vsbVar);
        LinearLayout l = nf4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(8.0f));
        LinearLayout l2 = nf4.l(activity, 1);
        l2.setPadding(gl.M(36.0f), 0, gl.M(36.0f), 0);
        r2c r2cVar = new r2c(activity, vsbVar);
        r2cVar.setPadding(gl.M(0.0f), gl.M(24.0f), gl.M(0.0f), gl.M(4.0f));
        r2cVar.setEmojiSize(100);
        ne0 ne0Var = r2cVar.b;
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(r2cVar, rxe.r(-1, -2, 7));
        String M0 = ue6.M0(2131742657, null);
        t96 t96Var = r2cVar.c;
        CharSequence m = yw3.m(M0, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ue6.M0(2131742658, null);
        t96 t96Var2 = r2cVar.d;
        r2cVar.a(m, yw3.m(M02, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        xtb.X(t96Var, zsb.G6, vsbVar);
        xtb.X(t96Var2, zsb.z6, vsbVar);
        kr7.i(t96Var);
        kr7.i(t96Var2);
        l2.addView(h0(activity, vsbVar, 2131232856, ue6.M0(2131742656, null)));
        l2.addView(h0(activity, vsbVar, 2131232860, ue6.M0(2131742661, null)));
        l2.addView(h0(activity, vsbVar, 2131232858, ue6.M0(2131742655, null)));
        l.addView(l2, rxe.o(-1, -2));
        o51 o51Var = new o51(vsbVar, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ue6.M0(2131742659, null), false, true);
        l.addView(o51Var, rxe.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.G();
        o51Var.setOnClickListener(new bg(o51Var, phcVar, i, vsbVar, (byte) 19));
        i.show();
    }

    @Override
    public final void Y(java.util.ArrayList r9, defpackage.lec r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyc.Y(java.util.ArrayList, lec):void");
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131742722, null);
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        int i = cdcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                iyc iycVar = new iyc();
                iycVar.s = D.E();
                presentFragment(iycVar);
                return;
            }
            k0(getParentActivity(), getResourceProvider(), new jyc(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(500L);
            p pVar = new p(this, hdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            nh4 nh4Var = new nh4(D2, pVar, (byte) 15);
            if (D2.P() && D2.f != null) {
                nh4Var.run();
            } else {
                D2.x.add(new WeakReference(nh4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            jyc jycVar = new jyc(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new nh4(D3, jycVar, (byte) 13));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = ue6.M0(2131742781, null);
            String M02 = ue6.M0(2131742782, null);
            boolean z = r11.a;
            hd f0 = ij.f0(parentActivity, M0, M02, null, ue6.M0(2131742784, null), new jyc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, f0.j1);
            }
        } else if (cdcVar.H(myc.class)) {
            String charSequence = cdcVar.m.toString();
            k0(getParentActivity(), getResourceProvider(), new wu0(this, c.D(this.currentAccount), charSequence, new i65(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        return false;
    }

    public final void c0() {
        zvc.N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = r11.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = ue6.M0(2131742653, null);
        alertDialog$Builder.j(ue6.M0(2131742794, null), new u88(this, bool, D, (byte) 22));
        alertDialog$Builder.g(ue6.M0(2131742734, null), new q1a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == kr7.c4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    public final void e0(phc phcVar, i65 i65Var, r55 r55Var) {
        if (r55Var == null) {
            phcVar.a("STORAGE_FAILED");
            return;
        }
        phcVar.a(null);
        ArrayList f = r55Var.f();
        Activity parentActivity = getParentActivity();
        vsb vsbVar = this.resourceProvider;
        boolean z = r11.a;
        j0(parentActivity, f, vsbVar, new ooc(this, i65Var, (byte) 27));
    }

    public final void f0(phc phcVar, r55 r55Var, String str) {
        if (str != null) {
            phcVar.a(str);
        } else if (r55Var == null) {
            phcVar.a("WORDS_NULL");
        } else {
            phcVar.a(null);
            j0(getParentActivity(), r55Var.f(), this.resourceProvider, null);
        }
    }

    public final void g0(phc phcVar) {
        c.D(this.currentAccount).F(true, false, false, new td7(this, phcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, kr7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o55) obj).close();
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
