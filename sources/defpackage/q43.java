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
public abstract class q43 {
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
            String k = y40.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = on6.a0(null, null, 2131751678, str2, k);
            } else {
                str2 = on6.a0(null, null, 2131751680, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, k43 k43Var, f6c f6cVar) {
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
                    return on6.a0(null, null, 2131751684, Integer.valueOf(ep7.s1(i).q4.b0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = on6.M0(2131751682, null);
                    } else {
                        a0 = on6.a0(null, null, 2131751683, c2);
                    }
                    return cm.P2(a0, j6c.Rc, f6cVar, k43Var, false);
                case 2:
                    return on6.a0(null, null, 2131751681, b(treeSet));
                case 3:
                    return on6.M0(2131743178, null);
                case 4:
                case 5:
                    return on6.M0(2131743180, null);
                case 6:
                    return on6.M0(2131751687, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, yvc yvcVar, f6c f6cVar, d51 d51Var) {
        String str;
        boolean[] zArr;
        byte b;
        CharSequence P2;
        d51 d51Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (d51Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    yvcVar.a(null);
                    return;
                }
                d51Var2 = d51.b0(S);
            } else {
                d51Var2 = d51Var;
            }
            if (!TextUtils.isEmpty(muc.p(user))) {
                r = "@" + muc.p(user);
            } else {
                r = muc.r(user);
            }
            d51Var2.Q(2131624012, 36, cm.O2(j6c.u0(j6c.pj, f6cVar), on6.a0(null, null, 2131751689, r))).j();
            yvcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = ep7.s1(i).q4.w0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        jz0 i2 = le9.i(1, f6cVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        i2.Q = linearLayout;
        xf0 xf0Var = new xf0(context);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        xf0Var.g(user, ld0Var);
        xf0Var.setRoundRadius(cm.M(40.0f));
        linearLayout.addView(xf0Var, zdf.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        xv2.q(20.0f, 1, 2131751690, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, zdf.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, i3, f6cVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = on6.a0(null, null, 2131751691, muc.r(user));
        int i4 = j6c.Rc;
        textView2.setText(cm.P2(a0, i4, f6cVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, zdf.t(-1, -2, 55, 16, 0, 16, 22));
        nz3 nz3Var = new nz3(context, on6.M0(2131751693, null), false, false, -1, f6cVar);
        nz3Var.d.setImeOptions(5);
        int M = cm.M(16.0f);
        int i5 = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i5, f6cVar));
        i7c M2 = m7c.M(i5);
        nz3Var.setBackground(Y);
        m7c.j(nz3Var, Y, M2, null, f6cVar);
        nz3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(nz3Var, zdf.t(-1, -2, 55, 12, 0, 12, 0));
        r3c r3cVar = new r3c(context, f6cVar);
        r3cVar.setText(on6.M0(2131751692, null));
        linearLayout.addView(r3cVar, zdf.t(-1, -2, 55, 9, 0, 9, 0));
        nz3 nz3Var2 = new nz3(context, on6.M0(2131751688, null), false, false, 32, f6cVar);
        LinearLayout k = le9.k(context, 0);
        nz3Var2.removeView(nz3Var2.d);
        m7c.A(nz3Var2.d, j6c.B6, f6cVar);
        nz3Var2.d.setPadding(0, cm.M(15.0f), cm.M(63.0f), cm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        m7c.X(textView3, i3, f6cVar);
        textView3.setGravity(17);
        textView3.setPadding(0, cm.M(15.0f), 0, cm.M(15.0f));
        k.addView(textView3, zdf.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        k.addView(nz3Var2.d, zdf.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        nz3Var2.addView(k, zdf.c(-1.0f, -1));
        Drawable Y2 = j6c.Y(cm.M(16.0f), j6c.u0(i5, f6cVar));
        i7c M3 = m7c.M(i5);
        nz3Var2.setBackground(Y2);
        m7c.j(nz3Var2, Y2, M3, null, f6cVar);
        nz3Var2.d.setImeOptions(6);
        nz3Var2.d.setInputType(145);
        nz3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        nz3Var2.setText(str3);
        linearLayout.addView(nz3Var2, zdf.t(-1, -2, 55, 12, 0, 12, 0));
        nz3Var.d.setOnEditorActionListener(new t6(nz3Var2, (byte) 10));
        r3c r3cVar2 = new r3c(context, f6cVar);
        linearLayout.addView(r3cVar2, zdf.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, zdf.o(-1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        f71Var.e();
        f71Var.setColor(j6c.p1(0.1f, j6c.u0(i3, f6cVar)));
        if (f71Var.getBackground() != null) {
            Drawable background = f71Var.getBackground();
            i7c K = m7c.K(0.1f, i3);
            f71Var.setBackground(background);
            str = null;
            m7c.j(f71Var, background, K, null, f6cVar);
        } else {
            str = null;
        }
        f71Var.setText(on6.M0(2131752564, str));
        linearLayout2.addView(f71Var, zdf.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.setText(on6.M0(2131751700, null));
        linearLayout2.addView(f, zdf.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        i2.U0 = false;
        i2.R0 = true;
        i2.n = true;
        i2.o0(j6c.U6);
        i2.D();
        new WeakReference(i2);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        k43 k43Var = new k43(i2, i, (byte) 0);
        String b2 = b(treeSet);
        if (TextUtils.isEmpty(b2)) {
            P2 = on6.M0(2131751685, null);
            zArr = zArr2;
            b = 0;
        } else {
            zArr = zArr2;
            b = 0;
            P2 = cm.P2(on6.a0(null, null, 2131751679, b2), i4, f6cVar, k43Var, false);
        }
        l43 l43Var = new l43(r3cVar2, P2, f6cVar, b);
        i17 i17Var = new i17(iArr3, runnableArr, iArr2, i, (byte) 19);
        xy2 xy2Var = new xy2(nz3Var2, treeSet, (byte) 8);
        m43 m43Var = new m43(zArr3, iArr, i17Var, strArr, f, nz3Var2, treeSet, l43Var, r3cVar2, f6cVar, iArr3, runnableArr, iArr2, i, k43Var, i2);
        l43Var.run();
        boolean[] zArr4 = zArr;
        n43 n43Var = new n43(zArr3, iArr, nz3Var2, treeSet, strArr, m43Var, nz3Var, iArr4, i17Var, f, z, i, user, zArr4, yvcVar, i2, k43Var, f6cVar, r3cVar2, context);
        nz3Var2.d.addTextChangedListener(new o43(xy2Var, m43Var));
        xy2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            m43Var.run();
        }
        nz3Var2.d.setOnEditorActionListener(new t6(n43Var, (byte) 11));
        f71Var.setOnClickListener(new mh(i2, (byte) 5));
        f.setEnabled(false);
        f.setOnClickListener(new o91(n43Var, (byte) 23));
        i2.setOnDismissListener(new j43(zArr3, i17Var, zArr4, yvcVar, iArr, i));
        i2.show();
    }
}
