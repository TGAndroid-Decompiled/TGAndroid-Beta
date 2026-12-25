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
public abstract class q53 {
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
            String k = y50.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = uo6.a0(null, null, 2131751642, str2, k);
            } else {
                str2 = uo6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, l53 l53Var, z6c z6cVar) {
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
                    return uo6.a0(null, null, 2131751648, Integer.valueOf(cq7.w1(i).r4.f0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = uo6.M0(2131751646, null);
                    } else {
                        a0 = uo6.a0(null, null, 2131751647, c2);
                    }
                    return cn.Q2(a0, d7c.Rc, z6cVar, l53Var, false);
                case 2:
                    return uo6.a0(null, null, 2131751645, b(treeSet));
                case 3:
                    return uo6.M0(2131743105, null);
                case 4:
                case 5:
                    return uo6.M0(2131743107, null);
                case 6:
                    return uo6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, cxc cxcVar, z6c z6cVar, b61 b61Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence Q2;
        b61 b61Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (b61Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    cxcVar.a(null);
                    return;
                }
                b61Var2 = b61.b0(T);
            } else {
                b61Var2 = b61Var;
            }
            if (!TextUtils.isEmpty(lvc.p(user))) {
                r = "@" + lvc.p(user);
            } else {
                r = lvc.r(user);
            }
            b61Var2.Q(2131624012, 36, cn.P2(d7c.u0(d7c.pj, z6cVar), uo6.a0(null, null, 2131751653, r))).j();
            cxcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = cq7.w1(i).r4.A0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        h01 h = hd9.h(1, z6cVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.Q = linearLayout;
        yg0 yg0Var = new yg0(context);
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        yg0Var.g(user, le0Var);
        yg0Var.setRoundRadius(cn.M(40.0f));
        linearLayout.addView(yg0Var, eff.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        yw2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, eff.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        f8c.X(textView2, i2, z6cVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = uo6.a0(null, null, 2131751655, lvc.r(user));
        int i3 = d7c.Rc;
        textView2.setText(cn.Q2(a0, i3, z6cVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, eff.t(-1, -2, 55, 16, 0, 16, 22));
        t04 t04Var = new t04(context, uo6.M0(2131751657, null), false, false, -1, z6cVar);
        t04Var.d.setImeOptions(5);
        int M = cn.M(16.0f);
        int i4 = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i4, z6cVar));
        b8c M2 = f8c.M(i4);
        t04Var.setBackground(Z);
        f8c.j(t04Var, Z, M2, null, z6cVar);
        t04Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(t04Var, eff.t(-1, -2, 55, 12, 0, 12, 0));
        m4c m4cVar = new m4c(context, z6cVar);
        m4cVar.setText(uo6.M0(2131751656, null));
        linearLayout.addView(m4cVar, eff.t(-1, -2, 55, 9, 0, 9, 0));
        t04 t04Var2 = new t04(context, uo6.M0(2131751652, null), false, false, 32, z6cVar);
        LinearLayout j = hd9.j(context, 0);
        t04Var2.removeView(t04Var2.d);
        f8c.A(t04Var2.d, d7c.B6, z6cVar);
        t04Var2.d.setPadding(0, cn.M(15.0f), cn.M(63.0f), cn.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        f8c.X(textView3, i2, z6cVar);
        textView3.setGravity(17);
        textView3.setPadding(0, cn.M(15.0f), 0, cn.M(15.0f));
        j.addView(textView3, eff.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(t04Var2.d, eff.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        t04Var2.addView(j, eff.c(-1.0f, -1));
        Drawable Z2 = d7c.Z(cn.M(16.0f), d7c.u0(i4, z6cVar));
        b8c M3 = f8c.M(i4);
        t04Var2.setBackground(Z2);
        f8c.j(t04Var2, Z2, M3, null, z6cVar);
        t04Var2.d.setImeOptions(6);
        t04Var2.d.setInputType(145);
        t04Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        t04Var2.setText(str3);
        linearLayout.addView(t04Var2, eff.t(-1, -2, 55, 12, 0, 12, 0));
        t04Var.d.setOnEditorActionListener(new t6(t04Var2, (byte) 11));
        m4c m4cVar2 = new m4c(context, z6cVar);
        linearLayout.addView(m4cVar2, eff.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, eff.o(-1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setRoundRadius(24);
        d81Var.e();
        d81Var.setColor(d7c.q1(0.1f, d7c.u0(i2, z6cVar)));
        if (d81Var.getBackground() != null) {
            Drawable background = d81Var.getBackground();
            b8c K = f8c.K(0.1f, i2);
            d81Var.setBackground(background);
            str = null;
            f8c.j(d81Var, background, K, null, z6cVar);
        } else {
            str = null;
        }
        d81Var.setText(uo6.M0(2131752532, str));
        linearLayout2.addView(d81Var, eff.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131751664, null));
        linearLayout2.addView(g, eff.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.p0(d7c.U6);
        h.E();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr2 = new Runnable[1];
        int[] iArr4 = {4};
        l53 l53Var = new l53(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            Q2 = uo6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            Q2 = cn.Q2(uo6.a0(null, null, 2131751643, b), i3, z6cVar, l53Var, false);
        }
        v33 v33Var = new v33(m4cVar2, Q2, z6cVar, (byte) 1);
        g27 g27Var = new g27(iArr3, runnableArr, iArr2, i, (byte) 19);
        yz2 yz2Var = new yz2(t04Var2, treeSet, (byte) 9);
        m53 m53Var = new m53(zArr2, iArr, g27Var, strArr, g, t04Var2, treeSet, v33Var, m4cVar2, z6cVar, iArr3, runnableArr, iArr2, i, l53Var, h);
        v33Var.run();
        n53 n53Var = new n53(zArr2, iArr, t04Var2, treeSet, strArr, m53Var, t04Var, iArr4, g27Var, g, z, i, user, zArr, cxcVar, h, l53Var, z6cVar, m4cVar2, context);
        t04Var2.d.addTextChangedListener(new o53(yz2Var, m53Var));
        yz2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            m53Var.run();
        }
        t04Var2.d.setOnEditorActionListener(new t6(n53Var, (byte) 12));
        d81Var.setOnClickListener(new mi(h, (byte) 5));
        g.setEnabled(false);
        g.setOnClickListener(new x91(n53Var, (byte) 24));
        h.setOnDismissListener(new k53(zArr2, g27Var, zArr, cxcVar, iArr, i));
        h.show();
    }
}
