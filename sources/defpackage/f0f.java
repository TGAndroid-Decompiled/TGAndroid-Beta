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
public final class f0f extends yde implements a38 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout q0(Activity activity, krd krdVar, int i, String str) {
        LinearLayout m = kl4.m(activity, 0);
        m.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ord.A6;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, tzg.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, i2, krdVar);
        textView.setText(an.X2(str));
        m.addView(textView, tzg.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout r0(int i, int i2, krd krdVar, Context context, ArrayList arrayList) {
        LinearLayout j = de9.j(context, 1);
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
            qsd.X(textView, ord.t6, krdVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i3 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = de9.l(linearLayout, textView, tzg.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(an.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            qsd.X(l, ord.A6, krdVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, tzg.o(-2, -2));
            if (i3 != i) {
                i4 = 10;
            }
            j.addView(linearLayout, tzg.t(-2, -2, 8388611, 0, i4, 0, 0));
            i3 = i5;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, krd krdVar, lse lseVar) {
        d01 d01Var;
        d01 j = g19.j(activity, false, 1, krdVar);
        LinearLayout m = kl4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, an.M(24.0f), 0, 0);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(vg0Var, tzg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        g19.y(textView, ord.A6, krdVar, null, 2131742301);
        linearLayout.addView(textView, tzg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        g19.y(textView2, ord.t6, krdVar, null, 2131742459);
        textView2.setMaxWidth(an.M(330.0f));
        textView2.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, tzg.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, krdVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), krdVar, activity, arrayList);
        linearLayout3.addView(r0, tzg.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), tzg.o(10, 0));
        linearLayout3.addView(r02, tzg.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, tzg.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, tzg.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, tzg.o(-1, -2));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        m.addView(z71Var, tzg.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.D();
        if (lseVar != null) {
            int i = ord.k7;
            z71Var.setColor(ord.u0(i, krdVar));
            if (z71Var.getBackground() != null) {
                Drawable background = z71Var.getBackground();
                msd M = qsd.M(i);
                z71Var.setBackground(background);
                qsd.j(z71Var, background, M, null, krdVar);
            }
            z71Var.setText(qo6.M0(2131742585, null));
            d01Var = j;
            z71Var.setOnClickListener(new wh(activity, krdVar, lseVar, d01Var, (byte) 19));
        } else {
            d01Var = j;
            z71Var.setText(qo6.M0(2131742571, null));
            z71Var.setOnClickListener(new li(d01Var, (byte) 8));
        }
        d01Var.show();
    }

    public static void t0(Activity activity, krd krdVar, qhe qheVar) {
        d01 j = g19.j(activity, false, 1, krdVar);
        LinearLayout m = kl4.m(activity, 1);
        m.setPadding(0, 0, 0, an.M(8.0f));
        LinearLayout m2 = kl4.m(activity, 1);
        m2.setPadding(an.M(36.0f), 0, an.M(36.0f), 0);
        s1e s1eVar = new s1e(activity, krdVar);
        s1eVar.setPadding(an.M(0.0f), an.M(24.0f), an.M(0.0f), an.M(4.0f));
        s1eVar.setEmojiSize(100);
        vg0 vg0Var = s1eVar.b;
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(s1eVar, tzg.r(-1, -2, 7));
        String M0 = qo6.M0(2131742456, null);
        pj6 pj6Var = s1eVar.c;
        CharSequence m3 = p24.m(M0, pj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = qo6.M0(2131742457, null);
        pj6 pj6Var2 = s1eVar.d;
        s1eVar.a(m3, p24.m(M02, pj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        qsd.X(pj6Var, ord.A6, krdVar);
        qsd.X(pj6Var2, ord.t6, krdVar);
        e38.i(pj6Var);
        e38.i(pj6Var2);
        m2.addView(q0(activity, krdVar, 2131232869, qo6.M0(2131742455, null)));
        m2.addView(q0(activity, krdVar, 2131232873, qo6.M0(2131742460, null)));
        m2.addView(q0(activity, krdVar, 2131232871, qo6.M0(2131742454, null)));
        m.addView(m2, tzg.o(-1, -2));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131742458, null), false, true);
        m.addView(z71Var, tzg.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.D();
        z71Var.setOnClickListener(new wh(z71Var, qheVar, j, krdVar, (byte) 20));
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
        za zaVar;
        if (i == e38.i4 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131742522, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (F.f()) {
                yze yzeVar = new yze();
                yzeVar.s = F.G();
                presentFragment(yzeVar);
                return;
            }
            t0(getParentActivity(), getResourceProvider(), new zze(this, (byte) 0));
        } else if (i == 3) {
            c F2 = c.F(this.currentAccount);
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(500L);
            b0f b0fVar = new b0f(this, dfVar, F2);
            c.V("emulate disable backup: when ready");
            en4 en4Var = new en4(F2, b0fVar, (byte) 28);
            if (F2.R() && F2.f != null) {
                en4Var.run();
            } else {
                F2.y.add(new WeakReference(en4Var));
            }
        } else if (i == 2) {
            c F3 = c.F(this.currentAccount);
            zze zzeVar = new zze(this, (byte) 1);
            c.V("enable backup: when ready...");
            F3.H0(new en4(F3, zzeVar, (byte) 26));
        } else if (i == 4) {
            Activity parentActivity = getParentActivity();
            String M0 = qo6.M0(2131742581, null);
            String M02 = qo6.M0(2131742582, null);
            boolean z = a41.a;
            df f0 = dl.f0(parentActivity, M0, M02, null, qo6.M0(2131742584, null), new zze(this, (byte) 2), getResourceProvider(), false);
            TextView textView = (TextView) f0.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, f0.m1);
            }
        } else if (lceVar.J(d0f.class)) {
            String charSequence = lceVar.m.toString();
            t0(getParentActivity(), getResourceProvider(), new bx0(this, c.F(this.currentAccount), charSequence, new hf5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0() {
        pxe.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void m0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = a41.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = qo6.M0(2131742452, null);
        alertDialog$Builder.j(qo6.M0(2131742594, null), new fl8(this, bool, F, (byte) 22));
        alertDialog$Builder.g(qo6.M0(2131742534, null), new ire(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void n0(qhe qheVar, hf5 hf5Var, re5 re5Var) {
        if (re5Var == null) {
            qheVar.a("STORAGE_FAILED");
            return;
        }
        qheVar.a(null);
        ArrayList i = re5Var.i();
        Activity parentActivity = getParentActivity();
        krd krdVar = this.resourceProvider;
        boolean z = a41.a;
        s0(parentActivity, i, krdVar, new lse(this, hf5Var, (byte) 22));
    }

    public final void o0(qhe qheVar, re5 re5Var, String str) {
        if (str != null) {
            qheVar.a(str);
        } else if (re5Var == null) {
            qheVar.a("WORDS_NULL");
        } else {
            qheVar.a(null);
            s0(getParentActivity(), re5Var.i(), this.resourceProvider, null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.i4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oe5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }

    public final void p0(qhe qheVar) {
        c.F(this.currentAccount).H(true, false, false, new en7(this, qheVar, (byte) 21));
    }
}
