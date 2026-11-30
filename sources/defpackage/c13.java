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
public abstract class c13 {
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
                str2 = sc6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = sc6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, yd ydVar, kqb kqbVar) {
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
                    return sc6.a0(null, null, 2131751682, Integer.valueOf(ce7.s1(i).l4.Y.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = sc6.M0(2131751680, null);
                    } else {
                        a0 = sc6.a0(null, null, 2131751681, c2);
                    }
                    return gl.N2(a0, pqb.Xc, kqbVar, ydVar, false);
                case 2:
                    return sc6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return sc6.M0(2131743303, null);
                case 4:
                case 5:
                    return sc6.M0(2131743305, null);
                case 6:
                    return sc6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, gfc gfcVar, kqb kqbVar, e31 e31Var) {
        String str;
        int[] iArr;
        ju3 ju3Var;
        Object N2;
        e31 e31Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (e31Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    gfcVar.a(null);
                    return;
                }
                e31Var2 = e31.b0(S);
            } else {
                e31Var2 = e31Var;
            }
            if (!TextUtils.isEmpty(cec.p(user))) {
                r = "@" + cec.p(user);
            } else {
                r = cec.r(user);
            }
            e31Var2.Q(2131624012, 36, gl.M2(pqb.v0(pqb.xj, kqbVar), sc6.a0(null, null, 2131751687, r))).j();
            gfcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = ce7.s1(i).l4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        nx0 h = ck9.h(1, kqbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.O = linearLayout;
        de0 de0Var = new de0(context);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(user);
        de0Var.g(user, rb0Var);
        de0Var.setRoundRadius(gl.M(40.0f));
        linearLayout.addView(de0Var, que.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        ks2.r(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, que.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        nrb.X(textView2, i2, kqbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = sc6.a0(null, null, 2131751689, cec.r(user));
        int i3 = pqb.Xc;
        textView2.setText(gl.N2(a0, i3, kqbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, que.t(-1, -2, 55, 16, 0, 16, 22));
        ju3 ju3Var2 = new ju3(context, sc6.M0(2131751691, null), false, false, -1, kqbVar);
        ju3Var2.d.setImeOptions(5);
        int M = gl.M(16.0f);
        int i4 = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i4, kqbVar));
        jrb M2 = nrb.M(i4);
        ju3Var2.setBackground(b0);
        nrb.j(ju3Var2, b0, M2, null, kqbVar);
        ju3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(ju3Var2, que.t(-1, -2, 55, 12, 0, 12, 0));
        xnb xnbVar = new xnb(context, kqbVar);
        xnbVar.setText(sc6.M0(2131751690, null));
        linearLayout.addView(xnbVar, que.t(-1, -2, 55, 9, 0, 9, 0));
        ju3 ju3Var3 = new ju3(context, sc6.M0(2131751686, null), false, false, 32, kqbVar);
        LinearLayout j = ck9.j(context, 0);
        ju3Var3.removeView(ju3Var3.d);
        nrb.A(ju3Var3.d, pqb.H6, kqbVar);
        ju3Var3.d.setPadding(0, gl.M(15.0f), gl.M(63.0f), gl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        nrb.X(textView3, i2, kqbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, gl.M(15.0f), 0, gl.M(15.0f));
        j.addView(textView3, que.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(ju3Var3.d, que.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        ju3Var3.addView(j, que.c(-1.0f, -1));
        Drawable b02 = pqb.b0(gl.M(16.0f), pqb.v0(i4, kqbVar));
        jrb M3 = nrb.M(i4);
        ju3Var3.setBackground(b02);
        nrb.j(ju3Var3, b02, M3, null, kqbVar);
        ju3Var3.d.setImeOptions(6);
        ju3Var3.d.setInputType(145);
        ju3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        ju3Var3.setText(str3);
        linearLayout.addView(ju3Var3, que.t(-1, -2, 55, 12, 0, 12, 0));
        ju3Var2.d.setOnEditorActionListener(new j(ju3Var3, (byte) 10));
        xnb xnbVar2 = new xnb(context, kqbVar);
        linearLayout.addView(xnbVar2, que.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, que.o(-1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setColor(pqb.p1(0.1f, pqb.v0(i2, kqbVar)));
        if (d51Var.getBackground() != null) {
            Drawable background = d51Var.getBackground();
            jrb K = nrb.K(0.1f, i2);
            d51Var.setBackground(background);
            str = null;
            nrb.j(d51Var, background, K, null, kqbVar);
        } else {
            str = null;
        }
        d51Var.setText(sc6.M0(2131752562, str));
        linearLayout2.addView(d51Var, que.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        d51 i5 = mqb.i(24, kqbVar, context, true);
        i5.setText(sc6.M0(2131751698, null));
        linearLayout2.addView(i5, que.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.T0 = false;
        h.Q0 = true;
        h.r = true;
        h.t0(pqb.a7);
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
        yd ydVar = new yd(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            N2 = sc6.M0(2131751683, null);
            iArr = iArr5;
            ju3Var = ju3Var2;
        } else {
            iArr = iArr5;
            ju3Var = ju3Var2;
            N2 = gl.N2(sc6.a0(null, null, 2131751677, b), i3, kqbVar, ydVar, false);
        }
        lv2 lv2Var = new lv2(xnbVar2, N2, kqbVar, (byte) 3);
        kq6 kq6Var = new kq6(iArr4, runnableArr, iArr3, i, (byte) 19);
        kv2 kv2Var = new kv2(ju3Var3, treeSet, (byte) 9);
        y03 y03Var = new y03(zArr2, iArr2, kq6Var, strArr, i5, ju3Var3, treeSet, lv2Var, xnbVar2, kqbVar, iArr4, runnableArr, iArr3, i, ydVar, h);
        lv2Var.run();
        z03 z03Var = new z03(zArr2, iArr2, ju3Var3, treeSet, strArr, y03Var, ju3Var, iArr, kq6Var, i5, z, i, user, zArr, gfcVar, h, ydVar, kqbVar, xnbVar2, context);
        ju3Var3.d.addTextChangedListener(new a13(kv2Var, y03Var));
        kv2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            y03Var.run();
        }
        ju3Var3.d.setOnEditorActionListener(new j(z03Var, (byte) 11));
        d51Var.setOnClickListener(new qg(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new t81(z03Var, (byte) 22));
        h.setOnDismissListener(new x03(zArr2, kq6Var, zArr, gfcVar, iArr2, i));
        h.show();
    }
}
