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
            String k = a10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = qf6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = qf6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, he heVar, stb stbVar) {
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
                    return qf6.a0(null, null, 2131751682, Integer.valueOf(ah7.s1(i).n4.Z.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = qf6.M0(2131751680, null);
                    } else {
                        a0 = qf6.a0(null, null, 2131751681, c2);
                    }
                    return pl.O2(a0, wtb.Xc, stbVar, heVar, false);
                case 2:
                    return qf6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return qf6.M0(2131743295, null);
                case 4:
                case 5:
                    return qf6.M0(2131743297, null);
                case 6:
                    return qf6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, qic qicVar, stb stbVar, c41 c41Var) {
        String str;
        int[] iArr;
        cw3 cw3Var;
        Object O2;
        c41 c41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (c41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    qicVar.a(null);
                    return;
                }
                c41Var2 = c41.b0(S);
            } else {
                c41Var2 = c41Var;
            }
            if (!TextUtils.isEmpty(mhc.p(user))) {
                r = "@" + mhc.p(user);
            } else {
                r = mhc.r(user);
            }
            c41Var2.Q(2131624012, 36, pl.N2(wtb.v0(wtb.xj, stbVar), qf6.a0(null, null, 2131751687, r))).j();
            qicVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = ah7.s1(i).n4.v0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        ly0 g = ep9.g(1, stbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        g.N = linearLayout;
        bf0 bf0Var = new bf0(context);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        bf0Var.g(user, pc0Var);
        bf0Var.setRoundRadius(pl.M(40.0f));
        linearLayout.addView(bf0Var, sye.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        int i2 = wtb.G6;
        uub.X(textView, i2, stbVar);
        zt2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, sye.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        uub.X(textView2, i2, stbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = qf6.a0(null, null, 2131751689, mhc.r(user));
        int i3 = wtb.Xc;
        textView2.setText(pl.O2(a0, i3, stbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, sye.t(-1, -2, 55, 16, 0, 16, 22));
        cw3 cw3Var2 = new cw3(context, qf6.M0(2131751691, null), false, false, -1, stbVar);
        cw3Var2.d.setImeOptions(5);
        int M = pl.M(16.0f);
        int i4 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i4, stbVar));
        qub M2 = uub.M(i4);
        cw3Var2.setBackground(b0);
        uub.j(cw3Var2, b0, M2, null, stbVar);
        cw3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(cw3Var2, sye.t(-1, -2, 55, 12, 0, 12, 0));
        grb grbVar = new grb(context, stbVar);
        grbVar.setText(qf6.M0(2131751690, null));
        linearLayout.addView(grbVar, sye.t(-1, -2, 55, 9, 0, 9, 0));
        cw3 cw3Var3 = new cw3(context, qf6.M0(2131751686, null), false, false, 32, stbVar);
        LinearLayout i5 = ep9.i(context, 0);
        cw3Var3.removeView(cw3Var3.d);
        uub.A(cw3Var3.d, wtb.H6, stbVar);
        cw3Var3.d.setPadding(0, pl.M(15.0f), pl.M(63.0f), pl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        uub.X(textView3, i2, stbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, pl.M(15.0f), 0, pl.M(15.0f));
        i5.addView(textView3, sye.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(cw3Var3.d, sye.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        cw3Var3.addView(i5, sye.c(-1.0f, -1));
        Drawable b02 = wtb.b0(pl.M(16.0f), wtb.v0(i4, stbVar));
        qub M3 = uub.M(i4);
        cw3Var3.setBackground(b02);
        uub.j(cw3Var3, b02, M3, null, stbVar);
        cw3Var3.d.setImeOptions(6);
        cw3Var3.d.setInputType(145);
        cw3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        cw3Var3.setText(str3);
        linearLayout.addView(cw3Var3, sye.t(-1, -2, 55, 12, 0, 12, 0));
        cw3Var2.d.setOnEditorActionListener(new j(cw3Var3, (byte) 10));
        grb grbVar2 = new grb(context, stbVar);
        linearLayout.addView(grbVar2, sye.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, sye.o(-1, -2));
        b61 b61Var = new b61(stbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setColor(wtb.p1(0.1f, wtb.v0(i2, stbVar)));
        if (b61Var.getBackground() != null) {
            Drawable background = b61Var.getBackground();
            qub K = uub.K(0.1f, i2);
            b61Var.setBackground(background);
            str = null;
            uub.j(b61Var, background, K, null, stbVar);
        } else {
            str = null;
        }
        b61Var.setText(qf6.M0(2131752562, str));
        linearLayout2.addView(b61Var, sye.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        b61 i6 = zzb.i(24, stbVar, context, true);
        i6.setText(qf6.M0(2131751698, null));
        linearLayout2.addView(i6, sye.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.R0 = false;
        g.O0 = true;
        g.n = true;
        g.p0(wtb.a7);
        g.F();
        new WeakReference(g);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        he heVar = new he(g, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            O2 = qf6.M0(2131751683, null);
            iArr = iArr5;
            cw3Var = cw3Var2;
        } else {
            iArr = iArr5;
            cw3Var = cw3Var2;
            O2 = pl.O2(qf6.a0(null, null, 2131751677, b), i3, stbVar, heVar, false);
        }
        ex2 ex2Var = new ex2(grbVar2, O2, stbVar, (byte) 2);
        ft6 ft6Var = new ft6(iArr4, runnableArr, iArr3, i, (byte) 19);
        zw2 zw2Var = new zw2(cw3Var3, treeSet, (byte) 8);
        m23 m23Var = new m23(zArr2, iArr2, ft6Var, strArr, i6, cw3Var3, treeSet, ex2Var, grbVar2, stbVar, iArr4, runnableArr, iArr3, i, heVar, g);
        ex2Var.run();
        n23 n23Var = new n23(zArr2, iArr2, cw3Var3, treeSet, strArr, m23Var, cw3Var, iArr, ft6Var, i6, z, i, user, zArr, qicVar, g, heVar, stbVar, grbVar2, context);
        cw3Var3.d.addTextChangedListener(new o23(zw2Var, m23Var));
        zw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            m23Var.run();
        }
        cw3Var3.d.setOnEditorActionListener(new j(n23Var, (byte) 11));
        b61Var.setOnClickListener(new zg(g, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new s91(n23Var, (byte) 22));
        g.setOnDismissListener(new l23(zArr2, ft6Var, zArr, qicVar, iArr2, i));
        g.show();
    }
}
