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
            String k = z00.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = pf6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = pf6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, ge geVar, stb stbVar) {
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
                    return pf6.a0(null, null, 2131751682, Integer.valueOf(zg7.s1(i).l4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = pf6.M0(2131751680, null);
                    } else {
                        a0 = pf6.a0(null, null, 2131751681, c2);
                    }
                    return ol.N2(a0, xtb.Xc, stbVar, geVar, false);
                case 2:
                    return pf6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return pf6.M0(2131743297, null);
                case 4:
                case 5:
                    return pf6.M0(2131743299, null);
                case 6:
                    return pf6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, qic qicVar, stb stbVar, b41 b41Var) {
        String str;
        int[] iArr;
        bw3 bw3Var;
        Object N2;
        b41 b41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (b41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    qicVar.a(null);
                    return;
                }
                b41Var2 = b41.b0(S);
            } else {
                b41Var2 = b41Var;
            }
            if (!TextUtils.isEmpty(mhc.p(user))) {
                r = "@" + mhc.p(user);
            } else {
                r = mhc.r(user);
            }
            b41Var2.Q(2131624012, 36, ol.M2(xtb.v0(xtb.xj, stbVar), pf6.a0(null, null, 2131751687, r))).j();
            qicVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = zg7.s1(i).l4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        ky0 h = dn9.h(1, stbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        af0 af0Var = new af0(context);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        af0Var.g(user, oc0Var);
        af0Var.setRoundRadius(ol.M(40.0f));
        linearLayout.addView(af0Var, tye.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        wt2.r(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, tye.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        vub.X(textView2, i2, stbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = pf6.a0(null, null, 2131751689, mhc.r(user));
        int i3 = xtb.Xc;
        textView2.setText(ol.N2(a0, i3, stbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, tye.t(-1, -2, 55, 16, 0, 16, 22));
        bw3 bw3Var2 = new bw3(context, pf6.M0(2131751691, null), false, false, -1, stbVar);
        bw3Var2.d.setImeOptions(5);
        int M = ol.M(16.0f);
        int i4 = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i4, stbVar));
        rub M2 = vub.M(i4);
        bw3Var2.setBackground(b0);
        vub.j(bw3Var2, b0, M2, null, stbVar);
        bw3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(bw3Var2, tye.t(-1, -2, 55, 12, 0, 12, 0));
        grb grbVar = new grb(context, stbVar);
        grbVar.setText(pf6.M0(2131751690, null));
        linearLayout.addView(grbVar, tye.t(-1, -2, 55, 9, 0, 9, 0));
        bw3 bw3Var3 = new bw3(context, pf6.M0(2131751686, null), false, false, 32, stbVar);
        LinearLayout j = dn9.j(context, 0);
        bw3Var3.removeView(bw3Var3.d);
        vub.A(bw3Var3.d, xtb.H6, stbVar);
        bw3Var3.d.setPadding(0, ol.M(15.0f), ol.M(63.0f), ol.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        vub.X(textView3, i2, stbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, ol.M(15.0f), 0, ol.M(15.0f));
        j.addView(textView3, tye.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(bw3Var3.d, tye.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        bw3Var3.addView(j, tye.c(-1.0f, -1));
        Drawable b02 = xtb.b0(ol.M(16.0f), xtb.v0(i4, stbVar));
        rub M3 = vub.M(i4);
        bw3Var3.setBackground(b02);
        vub.j(bw3Var3, b02, M3, null, stbVar);
        bw3Var3.d.setImeOptions(6);
        bw3Var3.d.setInputType(145);
        bw3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        bw3Var3.setText(str3);
        linearLayout.addView(bw3Var3, tye.t(-1, -2, 55, 12, 0, 12, 0));
        bw3Var2.d.setOnEditorActionListener(new j(bw3Var3, (byte) 10));
        grb grbVar2 = new grb(context, stbVar);
        linearLayout.addView(grbVar2, tye.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, tye.o(-1, -2));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.setRoundRadius(24);
        a61Var.e();
        a61Var.setColor(xtb.p1(0.1f, xtb.v0(i2, stbVar)));
        if (a61Var.getBackground() != null) {
            Drawable background = a61Var.getBackground();
            rub K = vub.K(0.1f, i2);
            a61Var.setBackground(background);
            str = null;
            vub.j(a61Var, background, K, null, stbVar);
        } else {
            str = null;
        }
        a61Var.setText(pf6.M0(2131752562, str));
        linearLayout2.addView(a61Var, tye.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        a61 i5 = utb.i(24, stbVar, context, true);
        i5.setText(pf6.M0(2131751698, null));
        linearLayout2.addView(i5, tye.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(xtb.a7);
        h.F();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        ge geVar = new ge(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            N2 = pf6.M0(2131751683, null);
            iArr = iArr5;
            bw3Var = bw3Var2;
        } else {
            iArr = iArr5;
            bw3Var = bw3Var2;
            N2 = ol.N2(pf6.a0(null, null, 2131751677, b), i3, stbVar, geVar, false);
        }
        dx2 dx2Var = new dx2(grbVar2, N2, stbVar, (byte) 2);
        et6 et6Var = new et6(iArr4, runnableArr, iArr3, i, (byte) 19);
        yw2 yw2Var = new yw2(bw3Var3, treeSet, (byte) 8);
        l23 l23Var = new l23(zArr2, iArr2, et6Var, strArr, i5, bw3Var3, treeSet, dx2Var, grbVar2, stbVar, iArr4, runnableArr, iArr3, i, geVar, h);
        dx2Var.run();
        m23 m23Var = new m23(zArr2, iArr2, bw3Var3, treeSet, strArr, l23Var, bw3Var, iArr, et6Var, i5, z, i, user, zArr, qicVar, h, geVar, stbVar, grbVar2, context);
        bw3Var3.d.addTextChangedListener(new n23(yw2Var, l23Var));
        yw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            l23Var.run();
        }
        bw3Var3.d.setOnEditorActionListener(new j(m23Var, (byte) 11));
        a61Var.setOnClickListener(new yg(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new r91(m23Var, (byte) 22));
        h.setOnDismissListener(new k23(zArr2, et6Var, zArr, qicVar, iArr2, i));
        h.show();
    }
}
