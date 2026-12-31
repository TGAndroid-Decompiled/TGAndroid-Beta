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
public abstract class b13 {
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
            String k = c50.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = rf6.a0(null, null, 2131751642, str2, k);
            } else {
                str2 = rf6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, w03 w03Var, wue wueVar) {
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
                    return rf6.a0(null, null, 2131751648, Integer.valueOf(gg7.w1(i).r4.f0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = rf6.M0(2131751646, null);
                    } else {
                        a0 = rf6.a0(null, null, 2131751647, c2);
                    }
                    return pm.R2(a0, ave.Rc, wueVar, w03Var, false);
                case 2:
                    return rf6.a0(null, null, 2131751645, b(treeSet));
                case 3:
                    return rf6.M0(2131743069, null);
                case 4:
                case 5:
                    return rf6.M0(2131743071, null);
                case 6:
                    return rf6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, s8d s8dVar, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, yjf yjfVar, wue wueVar, j41 j41Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        j41 j41Var2;
        String r;
        if (!s8dVar.bot_can_manage_bots) {
            if (j41Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    yjfVar.a(null);
                    return;
                }
                j41Var2 = j41.b0(T);
            } else {
                j41Var2 = j41Var;
            }
            if (!TextUtils.isEmpty(iif.p(s8dVar))) {
                r = "@" + iif.p(s8dVar);
            } else {
                r = iif.r(s8dVar);
            }
            j41Var2.Q(2131624012, 36, pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131751653, r))).j();
            yjfVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = (Set) gg7.w1(i).r4.C0.g;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        sy0 g = dd8.g(1, wueVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        g.Q = linearLayout;
        wf0 wf0Var = new wf0(context);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        wf0Var.g(s8dVar, nd0Var);
        wf0Var.setRoundRadius(pm.M(40.0f));
        linearLayout.addView(wf0Var, g2i.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        os2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, g2i.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, i2, wueVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = rf6.a0(null, null, 2131751655, iif.r(s8dVar));
        int i3 = ave.Rc;
        textView2.setText(pm.R2(a0, i3, wueVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, g2i.t(-1, -2, 55, 16, 0, 16, 22));
        zv3 zv3Var = new zv3(context, rf6.M0(2131751657, null), false, false, -1, wueVar);
        zv3Var.d.setImeOptions(5);
        int M = pm.M(16.0f);
        int i4 = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i4, wueVar));
        xve M2 = bwe.M(i4);
        zv3Var.setBackground(Z);
        bwe.j(zv3Var, Z, M2, null, wueVar);
        zv3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(zv3Var, g2i.t(-1, -2, 55, 12, 0, 12, 0));
        hse hseVar = new hse(context, wueVar);
        hseVar.setText(rf6.M0(2131751656, null));
        linearLayout.addView(hseVar, g2i.t(-1, -2, 55, 9, 0, 9, 0));
        zv3 zv3Var2 = new zv3(context, rf6.M0(2131751652, null), false, false, 32, wueVar);
        LinearLayout j = dd8.j(context, 0);
        zv3Var2.removeView(zv3Var2.d);
        bwe.A(zv3Var2.d, ave.B6, wueVar);
        zv3Var2.d.setPadding(0, pm.M(15.0f), pm.M(63.0f), pm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        bwe.X(textView3, i2, wueVar);
        textView3.setGravity(17);
        textView3.setPadding(0, pm.M(15.0f), 0, pm.M(15.0f));
        j.addView(textView3, g2i.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(zv3Var2.d, g2i.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        zv3Var2.addView(j, g2i.c(-1.0f, -1));
        Drawable Z2 = ave.Z(pm.M(16.0f), ave.u0(i4, wueVar));
        xve M3 = bwe.M(i4);
        zv3Var2.setBackground(Z2);
        bwe.j(zv3Var2, Z2, M3, null, wueVar);
        zv3Var2.d.setImeOptions(6);
        zv3Var2.d.setInputType(145);
        zv3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        zv3Var2.setText(str3);
        linearLayout.addView(zv3Var2, g2i.t(-1, -2, 55, 12, 0, 12, 0));
        zv3Var.d.setOnEditorActionListener(new u6(zv3Var2, (byte) 11));
        hse hseVar2 = new hse(context, wueVar);
        linearLayout.addView(hseVar2, g2i.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, g2i.o(-1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        k61Var.e();
        k61Var.setColor(ave.q1(0.1f, ave.u0(i2, wueVar)));
        if (k61Var.getBackground() != null) {
            Drawable background = k61Var.getBackground();
            xve K = bwe.K(0.1f, i2);
            k61Var.setBackground(background);
            str = null;
            bwe.j(k61Var, background, K, null, wueVar);
        } else {
            str = null;
        }
        k61Var.setText(rf6.M0(2131752532, str));
        linearLayout2.addView(k61Var, g2i.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        k61 i5 = loa.i(24, wueVar, context, true);
        i5.setText(rf6.M0(2131751664, null));
        linearLayout2.addView(i5, g2i.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.U0 = false;
        g.R0 = true;
        g.n = true;
        g.p0(ave.U6);
        g.D();
        new WeakReference(g);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr2 = new Runnable[1];
        int[] iArr4 = {4};
        w03 w03Var = new w03(g, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = rf6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = pm.R2(rf6.a0(null, null, 2131751643, b), i3, wueVar, w03Var, false);
        }
        ov2 ov2Var = new ov2(hseVar2, R2, wueVar, (byte) 2);
        jt6 jt6Var = new jt6(iArr3, runnableArr, iArr2, i, (byte) 19);
        kv2 kv2Var = new kv2(zv3Var2, treeSet, (byte) 9);
        x03 x03Var = new x03(zArr2, iArr, jt6Var, strArr, i5, zv3Var2, treeSet, ov2Var, hseVar2, wueVar, iArr3, runnableArr, iArr2, i, w03Var, g);
        ov2Var.run();
        y03 y03Var = new y03(zArr2, iArr, zv3Var2, treeSet, strArr, x03Var, zv3Var, iArr4, jt6Var, i5, z, i, s8dVar, zArr, yjfVar, g, w03Var, wueVar, hseVar2, context);
        zv3Var2.d.addTextChangedListener(new z03(kv2Var, x03Var));
        kv2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            x03Var.run();
        }
        zv3Var2.d.setOnEditorActionListener(new u6(y03Var, (byte) 12));
        k61Var.setOnClickListener(new mi(g, (byte) 4));
        i5.setEnabled(false);
        i5.setOnClickListener(new d81(y03Var, (byte) 24));
        g.setOnDismissListener(new v03(zArr2, jt6Var, zArr, yjfVar, iArr, i));
        g.show();
    }
}
