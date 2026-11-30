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
public abstract class d13 {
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
            String k = b00.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = xd6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = xd6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, zd zdVar, trb trbVar) {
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
                    return xd6.a0(null, null, 2131751682, Integer.valueOf(ef7.s1(i).l4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = xd6.M0(2131751680, null);
                    } else {
                        a0 = xd6.a0(null, null, 2131751681, c2);
                    }
                    return hl.N2(a0, xrb.Xc, trbVar, zdVar, false);
                case 2:
                    return xd6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return xd6.M0(2131743303, null);
                case 4:
                case 5:
                    return xd6.M0(2131743305, null);
                case 6:
                    return xd6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, ngc ngcVar, trb trbVar, e31 e31Var) {
        String str;
        int[] iArr;
        nu3 nu3Var;
        Object N2;
        e31 e31Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (e31Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    ngcVar.a(null);
                    return;
                }
                e31Var2 = e31.b0(S);
            } else {
                e31Var2 = e31Var;
            }
            if (!TextUtils.isEmpty(jfc.p(user))) {
                r = "@" + jfc.p(user);
            } else {
                r = jfc.r(user);
            }
            e31Var2.Q(2131624012, 36, hl.M2(xrb.v0(xrb.xj, trbVar), xd6.a0(null, null, 2131751687, r))).j();
            ngcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = ef7.s1(i).l4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        nx0 h = jl9.h(1, trbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.O = linearLayout;
        de0 de0Var = new de0(context);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        de0Var.g(user, rb0Var);
        de0Var.setRoundRadius(hl.M(40.0f));
        linearLayout.addView(de0Var, rwe.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        ls2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, rwe.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        vsb.X(textView2, i2, trbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = xd6.a0(null, null, 2131751689, jfc.r(user));
        int i3 = xrb.Xc;
        textView2.setText(hl.N2(a0, i3, trbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, rwe.t(-1, -2, 55, 16, 0, 16, 22));
        nu3 nu3Var2 = new nu3(context, xd6.M0(2131751691, null), false, false, -1, trbVar);
        nu3Var2.d.setImeOptions(5);
        int M = hl.M(16.0f);
        int i4 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i4, trbVar));
        rsb M2 = vsb.M(i4);
        nu3Var2.setBackground(b0);
        vsb.j(nu3Var2, b0, M2, null, trbVar);
        nu3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(nu3Var2, rwe.t(-1, -2, 55, 12, 0, 12, 0));
        fpb fpbVar = new fpb(context, trbVar);
        fpbVar.setText(xd6.M0(2131751690, null));
        linearLayout.addView(fpbVar, rwe.t(-1, -2, 55, 9, 0, 9, 0));
        nu3 nu3Var3 = new nu3(context, xd6.M0(2131751686, null), false, false, 32, trbVar);
        LinearLayout i5 = jl9.i(context, 0);
        nu3Var3.removeView(nu3Var3.d);
        vsb.A(nu3Var3.d, xrb.H6, trbVar);
        nu3Var3.d.setPadding(0, hl.M(15.0f), hl.M(63.0f), hl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        vsb.X(textView3, i2, trbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, hl.M(15.0f), 0, hl.M(15.0f));
        i5.addView(textView3, rwe.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(nu3Var3.d, rwe.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        nu3Var3.addView(i5, rwe.c(-1.0f, -1));
        Drawable b02 = xrb.b0(hl.M(16.0f), xrb.v0(i4, trbVar));
        rsb M3 = vsb.M(i4);
        nu3Var3.setBackground(b02);
        vsb.j(nu3Var3, b02, M3, null, trbVar);
        nu3Var3.d.setImeOptions(6);
        nu3Var3.d.setInputType(145);
        nu3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        nu3Var3.setText(str3);
        linearLayout.addView(nu3Var3, rwe.t(-1, -2, 55, 12, 0, 12, 0));
        nu3Var2.d.setOnEditorActionListener(new j(nu3Var3, (byte) 10));
        fpb fpbVar2 = new fpb(context, trbVar);
        linearLayout.addView(fpbVar2, rwe.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, rwe.o(-1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setColor(xrb.p1(0.1f, xrb.v0(i2, trbVar)));
        if (d51Var.getBackground() != null) {
            Drawable background = d51Var.getBackground();
            rsb K = vsb.K(0.1f, i2);
            d51Var.setBackground(background);
            str = null;
            vsb.j(d51Var, background, K, null, trbVar);
        } else {
            str = null;
        }
        d51Var.setText(xd6.M0(2131752562, str));
        linearLayout2.addView(d51Var, rwe.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        d51 i6 = irb.i(24, trbVar, context, true);
        i6.setText(xd6.M0(2131751698, null));
        linearLayout2.addView(i6, rwe.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.T0 = false;
        h.Q0 = true;
        h.r = true;
        h.u0(xrb.a7);
        h.J();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        zd zdVar = new zd(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            N2 = xd6.M0(2131751683, null);
            iArr = iArr5;
            nu3Var = nu3Var2;
        } else {
            iArr = iArr5;
            nu3Var = nu3Var2;
            N2 = hl.N2(xd6.a0(null, null, 2131751677, b), i3, trbVar, zdVar, false);
        }
        nv2 nv2Var = new nv2(fpbVar2, N2, trbVar, (byte) 3);
        nr6 nr6Var = new nr6(iArr4, runnableArr, iArr3, i, (byte) 19);
        mv2 mv2Var = new mv2(nu3Var3, treeSet, (byte) 9);
        z03 z03Var = new z03(zArr2, iArr2, nr6Var, strArr, i6, nu3Var3, treeSet, nv2Var, fpbVar2, trbVar, iArr4, runnableArr, iArr3, i, zdVar, h);
        nv2Var.run();
        a13 a13Var = new a13(zArr2, iArr2, nu3Var3, treeSet, strArr, z03Var, nu3Var, iArr, nr6Var, i6, z, i, user, zArr, ngcVar, h, zdVar, trbVar, fpbVar2, context);
        nu3Var3.d.addTextChangedListener(new b13(mv2Var, z03Var));
        mv2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            z03Var.run();
        }
        nu3Var3.d.setOnEditorActionListener(new j(a13Var, (byte) 11));
        d51Var.setOnClickListener(new rg(h, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new t81(a13Var, (byte) 22));
        h.setOnDismissListener(new y03(zArr2, nr6Var, zArr, ngcVar, iArr2, i));
        h.show();
    }
}
