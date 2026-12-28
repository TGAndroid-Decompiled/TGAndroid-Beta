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
public abstract class p23 {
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
                str2 = ki6.a0(null, null, 2131751642, str2, k);
            } else {
                str2 = ki6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, k23 k23Var, wie wieVar) {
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
                    return ki6.a0(null, null, 2131751648, Integer.valueOf(gj7.w1(i).r4.e0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = ki6.M0(2131751646, null);
                    } else {
                        a0 = ki6.a0(null, null, 2131751647, c2);
                    }
                    return nm.R2(a0, aje.Rc, wieVar, k23Var, false);
                case 2:
                    return ki6.a0(null, null, 2131751645, b(treeSet));
                case 3:
                    return ki6.M0(2131743105, null);
                case 4:
                case 5:
                    return ki6.M0(2131743107, null);
                case 6:
                    return ki6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, qzc qzcVar, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, d8f d8fVar, wie wieVar, u41 u41Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        u41 u41Var2;
        String r;
        if (!qzcVar.bot_can_manage_bots) {
            if (u41Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    d8fVar.a(null);
                    return;
                }
                u41Var2 = u41.b0(T);
            } else {
                u41Var2 = u41Var;
            }
            if (!TextUtils.isEmpty(n6f.p(qzcVar))) {
                r = "@" + n6f.p(qzcVar);
            } else {
                r = n6f.r(qzcVar);
            }
            u41Var2.Q(2131624012, 36, nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131751653, r))).j();
            d8fVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = (Set) gj7.w1(i).r4.B0.g;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        dz0 h = g59.h(1, wieVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.Q = linearLayout;
        cg0 cg0Var = new cg0(context);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        cg0Var.g(qzcVar, sd0Var);
        cg0Var.setRoundRadius(nm.M(40.0f));
        linearLayout.addView(cg0Var, nqh.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        du2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, nqh.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        cke.X(textView2, i2, wieVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ki6.a0(null, null, 2131751655, n6f.r(qzcVar));
        int i3 = aje.Rc;
        textView2.setText(nm.R2(a0, i3, wieVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, nqh.t(-1, -2, 55, 16, 0, 16, 22));
        px3 px3Var = new px3(context, ki6.M0(2131751657, null), false, false, -1, wieVar);
        px3Var.d.setImeOptions(5);
        int M = nm.M(16.0f);
        int i4 = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i4, wieVar));
        yje M2 = cke.M(i4);
        px3Var.setBackground(Z);
        cke.j(px3Var, Z, M2, null, wieVar);
        px3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(px3Var, nqh.t(-1, -2, 55, 12, 0, 12, 0));
        jge jgeVar = new jge(context, wieVar);
        jgeVar.setText(ki6.M0(2131751656, null));
        linearLayout.addView(jgeVar, nqh.t(-1, -2, 55, 9, 0, 9, 0));
        px3 px3Var2 = new px3(context, ki6.M0(2131751652, null), false, false, 32, wieVar);
        LinearLayout j = g59.j(context, 0);
        px3Var2.removeView(px3Var2.d);
        cke.A(px3Var2.d, aje.B6, wieVar);
        px3Var2.d.setPadding(0, nm.M(15.0f), nm.M(63.0f), nm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        cke.X(textView3, i2, wieVar);
        textView3.setGravity(17);
        textView3.setPadding(0, nm.M(15.0f), 0, nm.M(15.0f));
        j.addView(textView3, nqh.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(px3Var2.d, nqh.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        px3Var2.addView(j, nqh.c(-1.0f, -1));
        Drawable Z2 = aje.Z(nm.M(16.0f), aje.u0(i4, wieVar));
        yje M3 = cke.M(i4);
        px3Var2.setBackground(Z2);
        cke.j(px3Var2, Z2, M3, null, wieVar);
        px3Var2.d.setImeOptions(6);
        px3Var2.d.setInputType(145);
        px3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        px3Var2.setText(str3);
        linearLayout.addView(px3Var2, nqh.t(-1, -2, 55, 12, 0, 12, 0));
        px3Var.d.setOnEditorActionListener(new s6(px3Var2, (byte) 11));
        jge jgeVar2 = new jge(context, wieVar);
        linearLayout.addView(jgeVar2, nqh.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, nqh.o(-1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        v61Var.e();
        v61Var.setColor(aje.q1(0.1f, aje.u0(i2, wieVar)));
        if (v61Var.getBackground() != null) {
            Drawable background = v61Var.getBackground();
            yje K = cke.K(0.1f, i2);
            v61Var.setBackground(background);
            str = null;
            cke.j(v61Var, background, K, null, wieVar);
        } else {
            str = null;
        }
        v61Var.setText(ki6.M0(2131752532, str));
        linearLayout2.addView(v61Var, nqh.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.setText(ki6.M0(2131751664, null));
        linearLayout2.addView(h2, nqh.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.q0(aje.U6);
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
        k23 k23Var = new k23(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = ki6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = nm.R2(ki6.a0(null, null, 2131751643, b), i3, wieVar, k23Var, false);
        }
        u03 u03Var = new u03(jgeVar2, R2, wieVar, (byte) 1);
        qv6 qv6Var = new qv6(iArr3, runnableArr, iArr2, i, (byte) 19);
        yw2 yw2Var = new yw2(px3Var2, treeSet, (byte) 9);
        l23 l23Var = new l23(zArr2, iArr, qv6Var, strArr, h2, px3Var2, treeSet, u03Var, jgeVar2, wieVar, iArr3, runnableArr, iArr2, i, k23Var, h);
        u03Var.run();
        m23 m23Var = new m23(zArr2, iArr, px3Var2, treeSet, strArr, l23Var, px3Var, iArr4, qv6Var, h2, z, i, qzcVar, zArr, d8fVar, h, k23Var, wieVar, jgeVar2, context);
        px3Var2.d.addTextChangedListener(new n23(yw2Var, l23Var));
        yw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            l23Var.run();
        }
        px3Var2.d.setOnEditorActionListener(new s6(m23Var, (byte) 12));
        v61Var.setOnClickListener(new ki(h, (byte) 5));
        h2.setEnabled(false);
        h2.setOnClickListener(new o81(m23Var, (byte) 24));
        h.setOnDismissListener(new j23(zArr2, qv6Var, zArr, d8fVar, iArr, i));
        h.show();
    }
}
