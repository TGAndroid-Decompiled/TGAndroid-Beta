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
public abstract class s53 {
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
                str2 = xo6.a0(null, null, 2131751642, str2, k);
            } else {
                str2 = xo6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, n53 n53Var, h8c h8cVar) {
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
                    return xo6.a0(null, null, 2131751648, Integer.valueOf(pq7.v1(i).r4.f0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = xo6.M0(2131751646, null);
                    } else {
                        a0 = xo6.a0(null, null, 2131751647, c2);
                    }
                    return cn.Q2(a0, l8c.Rc, h8cVar, n53Var, false);
                case 2:
                    return xo6.a0(null, null, 2131751645, b(treeSet));
                case 3:
                    return xo6.M0(2131743102, null);
                case 4:
                case 5:
                    return xo6.M0(2131743104, null);
                case 6:
                    return xo6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, kyc kycVar, h8c h8cVar, d61 d61Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence Q2;
        d61 d61Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (d61Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    kycVar.a(null);
                    return;
                }
                d61Var2 = d61.b0(T);
            } else {
                d61Var2 = d61Var;
            }
            if (!TextUtils.isEmpty(uwc.p(user))) {
                r = "@" + uwc.p(user);
            } else {
                r = uwc.r(user);
            }
            d61Var2.Q(2131624012, 36, cn.P2(l8c.u0(l8c.pj, h8cVar), xo6.a0(null, null, 2131751653, r))).j();
            kycVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = pq7.v1(i).r4.A0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        i01 h = dg9.h(1, h8cVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.Q = linearLayout;
        yg0 yg0Var = new yg0(context);
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        yg0Var.g(user, le0Var);
        yg0Var.setRoundRadius(cn.M(40.0f));
        linearLayout.addView(yg0Var, mgf.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        ax2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, mgf.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, i2, h8cVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = xo6.a0(null, null, 2131751655, uwc.r(user));
        int i3 = l8c.Rc;
        textView2.setText(cn.Q2(a0, i3, h8cVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, mgf.t(-1, -2, 55, 16, 0, 16, 22));
        v04 v04Var = new v04(context, xo6.M0(2131751657, null), false, false, -1, h8cVar);
        v04Var.d.setImeOptions(5);
        int M = cn.M(16.0f);
        int i4 = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i4, h8cVar));
        j9c M2 = n9c.M(i4);
        v04Var.setBackground(Z);
        n9c.j(v04Var, Z, M2, null, h8cVar);
        v04Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(v04Var, mgf.t(-1, -2, 55, 12, 0, 12, 0));
        s5c s5cVar = new s5c(context, h8cVar);
        s5cVar.setText(xo6.M0(2131751656, null));
        linearLayout.addView(s5cVar, mgf.t(-1, -2, 55, 9, 0, 9, 0));
        v04 v04Var2 = new v04(context, xo6.M0(2131751652, null), false, false, 32, h8cVar);
        LinearLayout j = dg9.j(context, 0);
        v04Var2.removeView(v04Var2.d);
        n9c.A(v04Var2.d, l8c.B6, h8cVar);
        v04Var2.d.setPadding(0, cn.M(15.0f), cn.M(63.0f), cn.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        n9c.X(textView3, i2, h8cVar);
        textView3.setGravity(17);
        textView3.setPadding(0, cn.M(15.0f), 0, cn.M(15.0f));
        j.addView(textView3, mgf.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(v04Var2.d, mgf.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        v04Var2.addView(j, mgf.c(-1.0f, -1));
        Drawable Z2 = l8c.Z(cn.M(16.0f), l8c.u0(i4, h8cVar));
        j9c M3 = n9c.M(i4);
        v04Var2.setBackground(Z2);
        n9c.j(v04Var2, Z2, M3, null, h8cVar);
        v04Var2.d.setImeOptions(6);
        v04Var2.d.setInputType(145);
        v04Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        v04Var2.setText(str3);
        linearLayout.addView(v04Var2, mgf.t(-1, -2, 55, 12, 0, 12, 0));
        v04Var.d.setOnEditorActionListener(new t6(v04Var2, (byte) 11));
        s5c s5cVar2 = new s5c(context, h8cVar);
        linearLayout.addView(s5cVar2, mgf.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, mgf.o(-1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.setRoundRadius(24);
        f81Var.e();
        f81Var.setColor(l8c.q1(0.1f, l8c.u0(i2, h8cVar)));
        if (f81Var.getBackground() != null) {
            Drawable background = f81Var.getBackground();
            j9c K = n9c.K(0.1f, i2);
            f81Var.setBackground(background);
            str = null;
            n9c.j(f81Var, background, K, null, h8cVar);
        } else {
            str = null;
        }
        f81Var.setText(xo6.M0(2131752532, str));
        linearLayout2.addView(f81Var, mgf.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(xo6.M0(2131751664, null));
        linearLayout2.addView(g, mgf.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.p0(l8c.U6);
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
        n53 n53Var = new n53(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            Q2 = xo6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            Q2 = cn.Q2(xo6.a0(null, null, 2131751643, b), i3, h8cVar, n53Var, false);
        }
        x33 x33Var = new x33(s5cVar2, Q2, h8cVar, (byte) 1);
        u27 u27Var = new u27(iArr3, runnableArr, iArr2, i, (byte) 19);
        a03 a03Var = new a03(v04Var2, treeSet, (byte) 9);
        o53 o53Var = new o53(zArr2, iArr, u27Var, strArr, g, v04Var2, treeSet, x33Var, s5cVar2, h8cVar, iArr3, runnableArr, iArr2, i, n53Var, h);
        x33Var.run();
        p53 p53Var = new p53(zArr2, iArr, v04Var2, treeSet, strArr, o53Var, v04Var, iArr4, u27Var, g, z, i, user, zArr, kycVar, h, n53Var, h8cVar, s5cVar2, context);
        v04Var2.d.addTextChangedListener(new q53(a03Var, o53Var));
        a03Var.run();
        if (!TextUtils.isEmpty(str4)) {
            o53Var.run();
        }
        v04Var2.d.setOnEditorActionListener(new t6(p53Var, (byte) 12));
        f81Var.setOnClickListener(new mi(h, (byte) 5));
        g.setEnabled(false);
        g.setOnClickListener(new z91(p53Var, (byte) 24));
        h.setOnDismissListener(new m53(zArr2, u27Var, zArr, kycVar, iArr, i));
        h.show();
    }
}
