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
public abstract class l33 {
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
            String l = o40.l(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = l;
            } else if (i == arrayList.size() - 1) {
                str2 = ki6.a0(null, null, 2131751678, str2, l);
            } else {
                str2 = ki6.a0(null, null, 2131751680, str2, l);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, f33 f33Var, cyb cybVar) {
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
                    return ki6.a0(null, null, 2131751684, Integer.valueOf(oj7.s1(i).n4.a0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = ki6.M0(2131751682, null);
                    } else {
                        a0 = ki6.a0(null, null, 2131751683, c2);
                    }
                    return bm.P2(a0, gyb.Rc, cybVar, f33Var, false);
                case 2:
                    return ki6.a0(null, null, 2131751681, b(treeSet));
                case 3:
                    return ki6.M0(2131743214, null);
                case 4:
                case 5:
                    return ki6.M0(2131743216, null);
                case 6:
                    return ki6.M0(2131751687, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, cnc cncVar, cyb cybVar, m41 m41Var) {
        String str;
        boolean[] zArr;
        byte b;
        CharSequence P2;
        m41 m41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (m41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    cncVar.a(null);
                    return;
                }
                m41Var2 = m41.b0(S);
            } else {
                m41Var2 = m41Var;
            }
            if (!TextUtils.isEmpty(wlc.p(user))) {
                r = "@" + wlc.p(user);
            } else {
                r = wlc.r(user);
            }
            m41Var2.Q(2131624012, 36, bm.O2(gyb.u0(gyb.pj, cybVar), ki6.a0(null, null, 2131751689, r))).j();
            cncVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = oj7.s1(i).n4.v0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        vy0 g = ss9.g(1, cybVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        g.N = linearLayout;
        mf0 mf0Var = new mf0(context);
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(40.0f));
        linearLayout.addView(mf0Var, l3f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        int i2 = gyb.A6;
        izb.X(textView, i2, cybVar);
        zu2.p(20.0f, 1, 2131751690, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, l3f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        izb.X(textView2, i2, cybVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ki6.a0(null, null, 2131751691, wlc.r(user));
        int i3 = gyb.Rc;
        textView2.setText(bm.P2(a0, i3, cybVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, l3f.t(-1, -2, 55, 16, 0, 16, 22));
        ax3 ax3Var = new ax3(context, ki6.M0(2131751693, null), false, false, -1, cybVar);
        ax3Var.d.setImeOptions(5);
        int M = bm.M(16.0f);
        int i4 = gyb.X5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i4, cybVar));
        ezb M2 = izb.M(i4);
        ax3Var.setBackground(Y);
        izb.j(ax3Var, Y, M2, null, cybVar);
        ax3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(ax3Var, l3f.t(-1, -2, 55, 12, 0, 12, 0));
        qvb qvbVar = new qvb(context, cybVar);
        qvbVar.setText(ki6.M0(2131751692, null));
        linearLayout.addView(qvbVar, l3f.t(-1, -2, 55, 9, 0, 9, 0));
        ax3 ax3Var2 = new ax3(context, ki6.M0(2131751688, null), false, false, 32, cybVar);
        LinearLayout i5 = ss9.i(context, 0);
        ax3Var2.removeView(ax3Var2.d);
        izb.A(ax3Var2.d, gyb.B6, cybVar);
        ax3Var2.d.setPadding(0, bm.M(15.0f), bm.M(63.0f), bm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        izb.X(textView3, i2, cybVar);
        textView3.setGravity(17);
        textView3.setPadding(0, bm.M(15.0f), 0, bm.M(15.0f));
        i5.addView(textView3, l3f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(ax3Var2.d, l3f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        ax3Var2.addView(i5, l3f.c(-1.0f, -1));
        Drawable Y2 = gyb.Y(bm.M(16.0f), gyb.u0(i4, cybVar));
        ezb M3 = izb.M(i4);
        ax3Var2.setBackground(Y2);
        izb.j(ax3Var2, Y2, M3, null, cybVar);
        ax3Var2.d.setImeOptions(6);
        ax3Var2.d.setInputType(145);
        ax3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        ax3Var2.setText(str3);
        linearLayout.addView(ax3Var2, l3f.t(-1, -2, 55, 12, 0, 12, 0));
        ax3Var.d.setOnEditorActionListener(new t6(ax3Var2, (byte) 10));
        qvb qvbVar2 = new qvb(context, cybVar);
        linearLayout.addView(qvbVar2, l3f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, l3f.o(-1, -2));
        o61 o61Var = new o61(cybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setColor(gyb.p1(0.1f, gyb.u0(i2, cybVar)));
        if (o61Var.getBackground() != null) {
            Drawable background = o61Var.getBackground();
            ezb K = izb.K(0.1f, i2);
            o61Var.setBackground(background);
            str = null;
            izb.j(o61Var, background, K, null, cybVar);
        } else {
            str = null;
        }
        o61Var.setText(ki6.M0(2131752564, str));
        linearLayout2.addView(o61Var, l3f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o61 i6 = n4c.i(24, cybVar, context, true);
        i6.setText(ki6.M0(2131751700, null));
        linearLayout2.addView(i6, l3f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.R0 = false;
        g.O0 = true;
        g.n = true;
        g.p0(gyb.U6);
        g.G();
        new WeakReference(g);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        f33 f33Var = new f33(g, i, (byte) 0);
        String b2 = b(treeSet);
        if (TextUtils.isEmpty(b2)) {
            P2 = ki6.M0(2131751685, null);
            zArr = zArr2;
            b = 0;
        } else {
            zArr = zArr2;
            b = 0;
            P2 = bm.P2(ki6.a0(null, null, 2131751679, b2), i3, cybVar, f33Var, false);
        }
        g33 g33Var = new g33(qvbVar2, P2, cybVar, b);
        pv6 pv6Var = new pv6(iArr3, runnableArr, iArr2, i, (byte) 19);
        ty2 ty2Var = new ty2(ax3Var2, treeSet, (byte) 7);
        h33 h33Var = new h33(zArr3, iArr, pv6Var, strArr, i6, ax3Var2, treeSet, g33Var, qvbVar2, cybVar, iArr3, runnableArr, iArr2, i, f33Var, g);
        g33Var.run();
        boolean[] zArr4 = zArr;
        i33 i33Var = new i33(zArr3, iArr, ax3Var2, treeSet, strArr, h33Var, ax3Var, iArr4, pv6Var, i6, z, i, user, zArr4, cncVar, g, f33Var, cybVar, qvbVar2, context);
        ax3Var2.d.addTextChangedListener(new j33(ty2Var, h33Var));
        ty2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            h33Var.run();
        }
        ax3Var2.d.setOnEditorActionListener(new t6(i33Var, (byte) 11));
        o61Var.setOnClickListener(new lh(g, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new x81(i33Var, (byte) 23));
        g.setOnDismissListener(new e33(zArr3, pv6Var, zArr4, cncVar, iArr, i));
        g.show();
    }
}
