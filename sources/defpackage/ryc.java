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
public final class ryc extends qec implements jr7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout h0(Activity activity, ysb ysbVar, int i, String str) {
        LinearLayout l = of4.l(activity, 0);
        l.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ctb.G6;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, uxe.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        aub.X(textView, i2, ysbVar);
        textView.setText(gl.T2(str));
        l.addView(textView, uxe.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout i0(int i, int i2, ysb ysbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = mm9.i(context, 1);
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
            aub.X(textView, ctb.z6, ysbVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = yo8.m(linearLayout, textView, uxe.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(gl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            aub.X(m, ctb.G6, ysbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, uxe.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, uxe.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void j0(Activity activity, ArrayList arrayList, ysb ysbVar, roc rocVar) {
        yx0 yx0Var;
        yx0 i = yo8.i(activity, false, 1, ysbVar);
        LinearLayout l = of4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(24.0f), 0, 0);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(ne0Var, uxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        yo8.x(textView, ctb.G6, ysbVar, null, 2131742505);
        linearLayout.addView(textView, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        yo8.x(textView2, ctb.z6, ysbVar, null, 2131742660);
        textView2.setMaxWidth(gl.M(330.0f));
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, uxe.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout i0 = i0(0, size, ysbVar, activity, arrayList);
        LinearLayout i02 = i0(size, arrayList.size(), ysbVar, activity, arrayList);
        linearLayout3.addView(i0, uxe.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), uxe.o(10, 0));
        linearLayout3.addView(i02, uxe.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, uxe.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, uxe.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, uxe.o(-1, -2));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.setRoundRadius(24);
        l.addView(o51Var, uxe.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.G();
        if (rocVar != null) {
            int i2 = ctb.q7;
            o51Var.setColor(ctb.v0(i2, ysbVar));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                wtb M = aub.M(i2);
                o51Var.setBackground(background);
                aub.j(o51Var, background, M, null, ysbVar);
            }
            o51Var.setText(ve6.M0(2131742785, null));
            yx0Var = i;
            o51Var.setOnClickListener(new bg(activity, ysbVar, rocVar, yx0Var, (byte) 18));
        } else {
            yx0Var = i;
            o51Var.setText(ve6.M0(2131742771, null));
            o51Var.setOnClickListener(new qg(yx0Var, (byte) 8));
        }
        yx0Var.show();
    }

    public static void k0(Activity activity, ysb ysbVar, shc shcVar) {
        yx0 i = yo8.i(activity, false, 1, ysbVar);
        LinearLayout l = of4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(8.0f));
        LinearLayout l2 = of4.l(activity, 1);
        l2.setPadding(gl.M(36.0f), 0, gl.M(36.0f), 0);
        u2c u2cVar = new u2c(activity, ysbVar);
        u2cVar.setPadding(gl.M(0.0f), gl.M(24.0f), gl.M(0.0f), gl.M(4.0f));
        u2cVar.setEmojiSize(100);
        ne0 ne0Var = u2cVar.b;
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(u2cVar, uxe.r(-1, -2, 7));
        String M0 = ve6.M0(2131742657, null);
        t96 t96Var = u2cVar.c;
        CharSequence m = zw3.m(M0, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ve6.M0(2131742658, null);
        t96 t96Var2 = u2cVar.d;
        u2cVar.a(m, zw3.m(M02, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        aub.X(t96Var, ctb.G6, ysbVar);
        aub.X(t96Var2, ctb.z6, ysbVar);
        nr7.i(t96Var);
        nr7.i(t96Var2);
        l2.addView(h0(activity, ysbVar, 2131232856, ve6.M0(2131742656, null)));
        l2.addView(h0(activity, ysbVar, 2131232860, ve6.M0(2131742661, null)));
        l2.addView(h0(activity, ysbVar, 2131232858, ve6.M0(2131742655, null)));
        l.addView(l2, uxe.o(-1, -2));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ve6.M0(2131742659, null), false, true);
        l.addView(o51Var, uxe.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.G();
        o51Var.setOnClickListener(new bg(o51Var, shcVar, i, ysbVar, (byte) 19));
        i.show();
    }

    @Override
    public final void Y(java.util.ArrayList r9, defpackage.oec r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryc.Y(java.util.ArrayList, oec):void");
    }

    @Override
    public final CharSequence Z() {
        return ve6.M0(2131742722, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        int i = fdcVar.d;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (D.f()) {
                lyc lycVar = new lyc();
                lycVar.s = D.E();
                presentFragment(lycVar);
                return;
            }
            k0(getParentActivity(), getResourceProvider(), new myc(this, (byte) 0));
        } else if (i == 3) {
            c D2 = c.D(this.currentAccount);
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(500L);
            p pVar = new p(this, hdVar, D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            oh4 oh4Var = new oh4(D2, pVar, (byte) 15);
            if (D2.P() && D2.f != null) {
                oh4Var.run();
            } else {
                D2.x.add(new WeakReference(oh4Var));
            }
        } else if (i == 2) {
            c D3 = c.D(this.currentAccount);
            myc mycVar = new myc(this, (byte) 1);
            c.S("enable backup: when ready...");
            D3.D0(new oh4(D3, mycVar, (byte) 13));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = ve6.M0(2131742781, null);
            String M02 = ve6.M0(2131742782, null);
            boolean z = r11.a;
            hd f0 = ij.f0(parentActivity, M0, M02, null, ve6.M0(2131742784, null), new myc(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, f0.j1);
            }
        } else if (fdcVar.I(pyc.class)) {
            String charSequence = fdcVar.m.toString();
            k0(getParentActivity(), getResourceProvider(), new wu0(this, c.D(this.currentAccount), charSequence, new j65(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final void c0() {
        cwc.N0(this.currentAccount, getResourceProvider(), getParentActivity());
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
        alertDialog$Builder.a.S = ve6.M0(2131742653, null);
        alertDialog$Builder.j(ve6.M0(2131742794, null), new x88(this, bool, D, (byte) 22));
        alertDialog$Builder.g(ve6.M0(2131742734, null), new t1a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == nr7.c4 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    public final void e0(shc shcVar, j65 j65Var, s55 s55Var) {
        if (s55Var == null) {
            shcVar.a("STORAGE_FAILED");
            return;
        }
        shcVar.a(null);
        ArrayList f = s55Var.f();
        Activity parentActivity = getParentActivity();
        ysb ysbVar = this.resourceProvider;
        boolean z = r11.a;
        j0(parentActivity, f, ysbVar, new roc(this, j65Var, (byte) 27));
    }

    public final void f0(shc shcVar, s55 s55Var, String str) {
        if (str != null) {
            shcVar.a(str);
        } else if (s55Var == null) {
            shcVar.a("WORDS_NULL");
        } else {
            shcVar.a(null);
            j0(getParentActivity(), s55Var.f(), this.resourceProvider, null);
        }
    }

    public final void g0(shc shcVar) {
        c.D(this.currentAccount).F(true, false, false, new td7(this, shcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.c4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p55) obj).close();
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
