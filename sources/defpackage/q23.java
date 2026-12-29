package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class q23 {
    public static boolean a(String str, String str2) {
        if (str.length() >= str2.length() && str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length())) {
            return true;
        }
        return false;
    }

    public static String b(TreeSet treeSet) {
        ArrayList arrayList = new ArrayList(treeSet.size());
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!"gay".equalsIgnoreCase(str)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList);
        String str2 = "";
        for (int i = 0; i < arrayList.size(); i++) {
            String k = h50.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = fj6.a0(null, null, 2131751642, str2, k);
            } else {
                str2 = fj6.a0(null, null, 2131751644, str2, k);
            }
        }
        return str2;
    }

    public static String c(String str, TreeSet treeSet) {
        String str2 = null;
        if (a(str, "bot")) {
            return null;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!TextUtils.isEmpty(str3) && a(str, str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        return str2;
    }

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, l23 l23Var, ule uleVar) {
        String a0;
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            char c = 65535;
            switch (upperCase.hashCode()) {
                case -1970758171:
                    if (upperCase.equals("OWNER_USERNAMES_LIMIT_EXCEEDED")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1470066023:
                    if (upperCase.equals("PREMIUM_ACCOUNT_REQUIRED")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1089285943:
                    if (upperCase.equals("ADDITIONAL_USERNAME_SUFFIX_MISSING")) {
                        c = 2;
                        break;
                    }
                    break;
                case 288843630:
                    if (upperCase.equals("USERNAME_INVALID")) {
                        c = 3;
                        break;
                    }
                    break;
                case 460390132:
                    if (upperCase.equals("USERNAME_PURCHASE_AVAILABLE")) {
                        c = 4;
                        break;
                    }
                    break;
                case 533175271:
                    if (upperCase.equals("USERNAME_OCCUPIED")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1110046033:
                    if (upperCase.equals("BOT_USERNAMES_LIMIT_EXCEEDED")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return fj6.a0(null, null, 2131751648, Integer.valueOf(mk7.w1(i).r4.f0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = fj6.M0(2131751646, null);
                    } else {
                        a0 = fj6.a0(null, null, 2131751647, c2);
                    }
                    return nm.R2(a0, yle.Rc, uleVar, l23Var, false);
                case 2:
                    return fj6.a0(null, null, 2131751645, b(treeSet));
                case 3:
                    return fj6.M0(2131743071, null);
                case 4:
                case 5:
                    return fj6.M0(2131743073, null);
                case 6:
                    return fj6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, k2d k2dVar, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, ubf ubfVar, ule uleVar, v41 v41Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        v41 v41Var2;
        String r;
        if (!k2dVar.bot_can_manage_bots) {
            if (v41Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    ubfVar.a(null);
                    return;
                }
                v41Var2 = v41.b0(T);
            } else {
                v41Var2 = v41Var;
            }
            if (!TextUtils.isEmpty(faf.p(k2dVar))) {
                r = "@" + faf.p(k2dVar);
            } else {
                r = faf.r(k2dVar);
            }
            v41Var2.Q(2131624012, 36, nm.Q2(yle.u0(yle.pj, uleVar), fj6.a0(null, null, 2131751653, r))).j();
            ubfVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = (Set) mk7.w1(i).r4.C0.g;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        dz0 h = y69.h(1, uleVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.Q = linearLayout;
        cg0 cg0Var = new cg0(context);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        cg0Var.g(k2dVar, sd0Var);
        cg0Var.setRoundRadius(nm.M(40.0f));
        linearLayout.addView(cg0Var, euh.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        eu2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, euh.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        ane.X(textView2, i2, uleVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = fj6.a0(null, null, 2131751655, faf.r(k2dVar));
        int i3 = yle.Rc;
        textView2.setText(nm.R2(a0, i3, uleVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, euh.t(-1, -2, 55, 16, 0, 16, 22));
        qx3 qx3Var = new qx3(context, fj6.M0(2131751657, null), false, false, -1, uleVar);
        qx3Var.d.setImeOptions(5);
        int M = nm.M(16.0f);
        int i4 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i4, uleVar));
        wme M2 = ane.M(i4);
        qx3Var.setBackground(Z);
        ane.j(qx3Var, Z, M2, null, uleVar);
        qx3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(qx3Var, euh.t(-1, -2, 55, 12, 0, 12, 0));
        fje fjeVar = new fje(context, uleVar);
        fjeVar.setText(fj6.M0(2131751656, null));
        linearLayout.addView(fjeVar, euh.t(-1, -2, 55, 9, 0, 9, 0));
        qx3 qx3Var2 = new qx3(context, fj6.M0(2131751652, null), false, false, 32, uleVar);
        LinearLayout j = y69.j(context, 0);
        qx3Var2.removeView(qx3Var2.d);
        ane.A(qx3Var2.d, yle.B6, uleVar);
        qx3Var2.d.setPadding(0, nm.M(15.0f), nm.M(63.0f), nm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        ane.X(textView3, i2, uleVar);
        textView3.setGravity(17);
        textView3.setPadding(0, nm.M(15.0f), 0, nm.M(15.0f));
        j.addView(textView3, euh.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(qx3Var2.d, euh.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        qx3Var2.addView(j, euh.c(-1.0f, -1));
        Drawable Z2 = yle.Z(nm.M(16.0f), yle.u0(i4, uleVar));
        wme M3 = ane.M(i4);
        qx3Var2.setBackground(Z2);
        ane.j(qx3Var2, Z2, M3, null, uleVar);
        qx3Var2.d.setImeOptions(6);
        qx3Var2.d.setInputType(145);
        qx3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        qx3Var2.setText(str3);
        linearLayout.addView(qx3Var2, euh.t(-1, -2, 55, 12, 0, 12, 0));
        qx3Var.d.setOnEditorActionListener(new s6(qx3Var2, (byte) 11));
        fje fjeVar2 = new fje(context, uleVar);
        linearLayout.addView(fjeVar2, euh.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, euh.o(-1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        w61Var.e();
        w61Var.setColor(yle.q1(0.1f, yle.u0(i2, uleVar)));
        if (w61Var.getBackground() != null) {
            Drawable background = w61Var.getBackground();
            wme K = ane.K(0.1f, i2);
            w61Var.setBackground(background);
            str = null;
            ane.j(w61Var, background, K, null, uleVar);
        } else {
            str = null;
        }
        w61Var.setText(fj6.M0(2131752532, str));
        linearLayout2.addView(w61Var, euh.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(fj6.M0(2131751664, null));
        linearLayout2.addView(h2, euh.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.q0(yle.U6);
        h.D();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr2 = new Runnable[1];
        int[] iArr4 = {4};
        l23 l23Var = new l23(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = fj6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = nm.R2(fj6.a0(null, null, 2131751643, b), i3, uleVar, l23Var, false);
        }
        ex2 ex2Var = new ex2(fjeVar2, R2, uleVar, (byte) 2);
        ww6 ww6Var = new ww6(iArr3, runnableArr, iArr2, i, (byte) 19);
        zw2 zw2Var = new zw2(qx3Var2, treeSet, (byte) 9);
        m23 m23Var = new m23(zArr2, iArr, ww6Var, strArr, h2, qx3Var2, treeSet, ex2Var, fjeVar2, uleVar, iArr3, runnableArr, iArr2, i, l23Var, h);
        ex2Var.run();
        n23 n23Var = new n23(zArr2, iArr, qx3Var2, treeSet, strArr, m23Var, qx3Var, iArr4, ww6Var, h2, z, i, k2dVar, zArr, ubfVar, h, l23Var, uleVar, fjeVar2, context);
        qx3Var2.d.addTextChangedListener(new o23(zw2Var, m23Var));
        zw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            m23Var.run();
        }
        qx3Var2.d.setOnEditorActionListener(new s6(n23Var, (byte) 12));
        w61Var.setOnClickListener(new ki(h, (byte) 5));
        h2.setEnabled(false);
        h2.setOnClickListener(new p81(n23Var, (byte) 24));
        h.setOnDismissListener(new k23(zArr2, ww6Var, zArr, ubfVar, iArr, i));
        h.show();
    }
}
