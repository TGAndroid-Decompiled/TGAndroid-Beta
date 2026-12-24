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
public final class h7d extends lmc implements tw7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, k0c k0cVar, int i, String str) {
        LinearLayout k = xu2.k(activity, 0);
        k.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = p0c.A6;
        r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        k.addView(imageView, n6f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, i2, k0cVar);
        textView.setText(bm.W2(str));
        k.addView(textView, n6f.p(-1, -2, 1.0f, 16));
        return k;
    }

    public static LinearLayout j0(int i, int i2, k0c k0cVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = nu9.i(context, 1);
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
            r1c.X(textView, p0c.t6, k0cVar);
            StringBuilder sb = new StringBuilder();
            int i6 = i4 + 1;
            sb.append(i6);
            sb.append(".");
            textView.setText(sb.toString());
            TextView j = nu9.j(linearLayout, textView, n6f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            j.setTextSize(1, 15.0f);
            j.setTypeface(bm.o());
            j.setIncludeFontPadding(false);
            j.setLineSpacing(0.0f, 1.0f);
            r1c.X(j, p0c.A6, k0cVar);
            j.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(j, n6f.o(-2, -2));
            if (i4 != i) {
                i5 = 10;
            }
            i3.addView(linearLayout, n6f.t(-2, -2, 8388611, 0, i5, 0, 0));
            i4 = i6;
        }
        return i3;
    }

    public static void k0(Activity activity, ArrayList arrayList, k0c k0cVar, c5d c5dVar) {
        ry0 ry0Var;
        ry0 j = vu8.j(activity, false, 1, k0cVar);
        LinearLayout k = xu2.k(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(24.0f), 0, 0);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        uz6.e0(bm.u0()).g2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(mf0Var, n6f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        vu8.y(textView, p0c.A6, k0cVar, null, 2131742329);
        linearLayout.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vu8.y(textView2, p0c.t6, k0cVar, null, 2131742487);
        textView2.setMaxWidth(bm.M(330.0f));
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, n6f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, k0cVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), k0cVar, activity, arrayList);
        linearLayout3.addView(j0, n6f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), n6f.o(10, 0));
        linearLayout3.addView(j02, n6f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, n6f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, n6f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        k.addView(linearLayout, n6f.o(-1, -2));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        k.addView(l61Var, n6f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.N = k;
        j.F();
        if (c5dVar != null) {
            int i = p0c.k7;
            l61Var.setColor(p0c.u0(i, k0cVar));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                n1c M = r1c.M(i);
                l61Var.setBackground(background);
                r1c.j(l61Var, background, M, null, k0cVar);
            }
            l61Var.setText(wi6.M0(2131742613, null));
            ry0Var = j;
            l61Var.setOnClickListener(new wg(activity, k0cVar, c5dVar, ry0Var, (byte) 19));
        } else {
            ry0Var = j;
            l61Var.setText(wi6.M0(2131742599, null));
            l61Var.setOnClickListener(new lh(ry0Var, (byte) 8));
        }
        ry0Var.show();
    }

    public static void l0(Activity activity, k0c k0cVar, cqc cqcVar) {
        ry0 j = vu8.j(activity, false, 1, k0cVar);
        LinearLayout k = xu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(8.0f));
        LinearLayout k2 = xu2.k(activity, 1);
        k2.setPadding(bm.M(36.0f), 0, bm.M(36.0f), 0);
        rac racVar = new rac(activity, k0cVar);
        racVar.setPadding(bm.M(0.0f), bm.M(24.0f), bm.M(0.0f), bm.M(4.0f));
        racVar.setEmojiSize(100);
        mf0 mf0Var = racVar.b;
        mf0Var.getImageReceiver().d = bm.u0();
        uz6.e0(bm.u0()).g2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        k2.addView(racVar, n6f.r(-1, -2, 7));
        String M0 = wi6.M0(2131742484, null);
        ud6 ud6Var = racVar.c;
        CharSequence m = sy3.m(M0, ud6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = wi6.M0(2131742485, null);
        ud6 ud6Var2 = racVar.d;
        racVar.a(m, sy3.m(M02, ud6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        r1c.X(ud6Var, p0c.A6, k0cVar);
        r1c.X(ud6Var2, p0c.t6, k0cVar);
        xw7.i(ud6Var);
        xw7.i(ud6Var2);
        k2.addView(i0(activity, k0cVar, 2131232868, wi6.M0(2131742483, null)));
        k2.addView(i0(activity, k0cVar, 2131232872, wi6.M0(2131742488, null)));
        k2.addView(i0(activity, k0cVar, 2131232870, wi6.M0(2131742482, null)));
        k.addView(k2, n6f.o(-1, -2));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131742486, null), false, true);
        k.addView(l61Var, n6f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.N = k;
        j.F();
        l61Var.setOnClickListener(new wg(l61Var, cqcVar, j, k0cVar, (byte) 20));
        j.show();
    }

    @Override
    public final void Z(java.util.ArrayList r9, defpackage.jmc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7d.Z(java.util.ArrayList, jmc):void");
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131742550, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                b7d b7dVar = new b7d();
                b7dVar.s = F.G();
                presentFragment(b7dVar);
                return;
            }
            l0(getParentActivity(), getResourceProvider(), new c7d(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            de deVar = new de(3, null, getParentActivity());
            deVar.r(500L);
            n3d n3dVar = new n3d(this, deVar, F2);
            c.V("emulate disable backup: when ready");
            pi4 pi4Var = new pi4(F2, n3dVar, (byte) 20);
            if (F2.R() && F2.f != null) {
                pi4Var.run();
            } else {
                F2.y.add(new WeakReference(pi4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            c7d c7dVar = new c7d(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new pi4(F3, c7dVar, (byte) 18));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = wi6.M0(2131742609, null);
            String M02 = wi6.M0(2131742610, null);
            boolean z = l21.a;
            de f0 = dk.f0(parentActivity, M0, M02, null, wi6.M0(2131742612, null), new c7d(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, f0.j1);
            }
        } else if (ykcVar.J(f7d.class)) {
            String charSequence = ykcVar.m.toString();
            l0(getParentActivity(), getResourceProvider(), new pv0(this, c.F(this.currentAccount), charSequence, new y95(this.currentAccount, getParentActivity(), charSequence), (byte) 25));
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        s4d.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == xw7.h4 && (zaVar = this.a) != null) {
            zaVar.g3.O(true);
        }
    }

    public final void e0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = l21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = wi6.M0(2131742480, null);
        alertDialog$Builder.j(wi6.M0(2131742622, null), new ve8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(wi6.M0(2131742562, null), new n2a(this, bool, (byte) 27));
        alertDialog$Builder.o();
    }

    public final void f0(cqc cqcVar, y95 y95Var, j95 j95Var) {
        if (j95Var == null) {
            cqcVar.a("STORAGE_FAILED");
            return;
        }
        cqcVar.a(null);
        ArrayList g = j95Var.g();
        Activity parentActivity = getParentActivity();
        k0c k0cVar = this.resourceProvider;
        boolean z = l21.a;
        k0(parentActivity, g, k0cVar, new c5d(this, y95Var, (byte) 6));
    }

    public final void g0(cqc cqcVar, j95 j95Var, String str) {
        if (str != null) {
            cqcVar.a(str);
        } else if (j95Var == null) {
            cqcVar.a("WORDS_NULL");
        } else {
            cqcVar.a(null);
            k0(getParentActivity(), j95Var.g(), this.resourceProvider, null);
        }
    }

    public final void h0(cqc cqcVar) {
        c.F(this.currentAccount).H(true, false, false, new ji7(this, cqcVar, (byte) 19));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.h4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.h4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g95) obj).close();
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
