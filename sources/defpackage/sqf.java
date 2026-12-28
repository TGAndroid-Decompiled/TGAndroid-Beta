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
public final class sqf extends q4f implements uv7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout q0(Activity activity, wie wieVar, int i, String str) {
        LinearLayout m = rh4.m(activity, 0);
        m.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = aje.A6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, nqh.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        cke.X(textView, i2, wieVar);
        textView.setText(nm.X2(str));
        m.addView(textView, nqh.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout r0(int i, int i2, wie wieVar, Context context, ArrayList arrayList) {
        LinearLayout j = g59.j(context, 1);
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
            cke.X(textView, aje.t6, wieVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = g59.l(linearLayout, textView, nqh.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(nm.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            cke.X(l, aje.A6, wieVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, nqh.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, nqh.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, wie wieVar, qkf qkfVar) {
        dz0 dz0Var;
        dz0 j = vs8.j(activity, false, 1, wieVar);
        LinearLayout m = rh4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, nm.M(24.0f), 0, 0);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        vs8.y(textView, aje.A6, wieVar, null, 2131742301);
        linearLayout.addView(textView, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vs8.y(textView2, aje.t6, wieVar, null, 2131742459);
        textView2.setMaxWidth(nm.M(330.0f));
        textView2.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, nqh.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, wieVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), wieVar, activity, arrayList);
        linearLayout3.addView(r0, nqh.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), nqh.o(10, 0));
        linearLayout3.addView(r02, nqh.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, nqh.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, nqh.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, nqh.o(-1, -2));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        m.addView(v61Var, nqh.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.D();
        if (qkfVar != null) {
            int i = aje.k7;
            v61Var.setColor(aje.u0(i, wieVar));
            if (v61Var.getBackground() != null) {
                Drawable background = v61Var.getBackground();
                yje M = cke.M(i);
                v61Var.setBackground(background);
                cke.j(v61Var, background, M, null, wieVar);
            }
            v61Var.setText(ki6.M0(2131742585, null));
            dz0Var = j;
            v61Var.setOnClickListener(new th(activity, wieVar, qkfVar, dz0Var, (byte) 19));
        } else {
            dz0Var = j;
            v61Var.setText(ki6.M0(2131742571, null));
            v61Var.setOnClickListener(new ki(dz0Var, (byte) 8));
        }
        dz0Var.show();
    }

    public static void t0(Activity activity, wie wieVar, d8f d8fVar) {
        dz0 j = vs8.j(activity, false, 1, wieVar);
        LinearLayout m = rh4.m(activity, 1);
        m.setPadding(0, 0, 0, nm.M(8.0f));
        LinearLayout m2 = rh4.m(activity, 1);
        m2.setPadding(nm.M(36.0f), 0, nm.M(36.0f), 0);
        sse sseVar = new sse(activity, wieVar);
        sseVar.setPadding(nm.M(0.0f), nm.M(24.0f), nm.M(0.0f), nm.M(4.0f));
        sseVar.setEmojiSize(100);
        cg0 cg0Var = sseVar.b;
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(sseVar, nqh.r(-1, -2, 7));
        String M0 = ki6.M0(2131742456, null);
        kd6 kd6Var = sseVar.c;
        CharSequence m3 = nz3.m(M0, kd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ki6.M0(2131742457, null);
        kd6 kd6Var2 = sseVar.d;
        sseVar.a(m3, nz3.m(M02, kd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        cke.X(kd6Var, aje.A6, wieVar);
        cke.X(kd6Var2, aje.t6, wieVar);
        yv7.i(kd6Var);
        yv7.i(kd6Var2);
        m2.addView(q0(activity, wieVar, 2131232869, ki6.M0(2131742455, null)));
        m2.addView(q0(activity, wieVar, 2131232873, ki6.M0(2131742460, null)));
        m2.addView(q0(activity, wieVar, 2131232871, ki6.M0(2131742454, null)));
        m.addView(m2, nqh.o(-1, -2));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131742458, null), false, true);
        m.addView(v61Var, nqh.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.D();
        v61Var.setOnClickListener(new th(v61Var, d8fVar, j, wieVar, (byte) 20));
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
        if (i == yv7.i4 && (xaVar = this.a) != null) {
            xaVar.j3.O(true);
        }
    }

    @Override
    public final void h0(java.util.ArrayList r9, defpackage.o4f r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.h0(java.util.ArrayList, o4f):void");
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131742522, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                lqf lqfVar = new lqf();
                lqfVar.s = F.G();
                presentFragment(lqfVar);
                return;
            }
            t0(getParentActivity(), getResourceProvider(), new mqf(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(500L);
            oqf oqfVar = new oqf(this, zeVar, F2);
            c.V("emulate disable backup: when ready");
            mj4 mj4Var = new mj4(F2, oqfVar, (byte) 28);
            if (F2.R() && F2.f != null) {
                mj4Var.run();
            } else {
                F2.y.add(new WeakReference(mj4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            mqf mqfVar = new mqf(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new mj4(F3, mqfVar, (byte) 26));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = ki6.M0(2131742581, null);
            String M02 = ki6.M0(2131742582, null);
            boolean z = y21.a;
            ze f0 = qk.f0(parentActivity, M0, M02, null, ki6.M0(2131742584, null), new mqf(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, f0.m1);
            }
        } else if (d3fVar.J(qqf.class)) {
            String charSequence = d3fVar.m.toString();
            t0(getParentActivity(), getResourceProvider(), new bw0(this, c.F(this.currentAccount), charSequence, new db5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0() {
        cof.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void m0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = y21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = ki6.M0(2131742452, null);
        alertDialog$Builder.j(ki6.M0(2131742594, null), new bd8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(ki6.M0(2131742534, null), new vhf(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void n0(d8f d8fVar, db5 db5Var, oa5 oa5Var) {
        if (oa5Var == null) {
            d8fVar.a("STORAGE_FAILED");
            return;
        }
        d8fVar.a(null);
        ArrayList i = oa5Var.i();
        Activity parentActivity = getParentActivity();
        wie wieVar = this.resourceProvider;
        boolean z = y21.a;
        s0(parentActivity, i, wieVar, new qkf(this, db5Var, (byte) 19));
    }

    public final void o0(d8f d8fVar, oa5 oa5Var, String str) {
        if (str != null) {
            d8fVar.a(str);
        } else if (oa5Var == null) {
            d8fVar.a("WORDS_NULL");
        } else {
            d8fVar.a(null);
            s0(getParentActivity(), oa5Var.i(), this.resourceProvider, null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((la5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }

    public final void p0(d8f d8fVar) {
        c.F(this.currentAccount).H(true, false, false, new yf7(this, d8fVar, (byte) 21));
    }
}
