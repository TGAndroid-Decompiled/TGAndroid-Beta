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
public abstract class a33 {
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
            String k = k10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = kh6.a0(null, null, 2131751677, str2, k);
            } else {
                str2 = kh6.a0(null, null, 2131751679, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, v23 v23Var, iwb iwbVar) {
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
                    return kh6.a0(null, null, 2131751683, Integer.valueOf(xi7.s1(i).n4.a0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = kh6.M0(2131751681, null);
                    } else {
                        a0 = kh6.a0(null, null, 2131751682, c2);
                    }
                    return bm.P2(a0, nwb.Xc, iwbVar, v23Var, false);
                case 2:
                    return kh6.a0(null, null, 2131751680, b(treeSet));
                case 3:
                    return kh6.M0(2131743244, null);
                case 4:
                case 5:
                    return kh6.M0(2131743246, null);
                case 6:
                    return kh6.M0(2131751686, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, glc glcVar, iwb iwbVar, m41 m41Var) {
        String str;
        boolean[] zArr;
        CharSequence P2;
        m41 m41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (m41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    glcVar.a(null);
                    return;
                }
                m41Var2 = m41.b0(S);
            } else {
                m41Var2 = m41Var;
            }
            if (!TextUtils.isEmpty(bkc.p(user))) {
                r = "@" + bkc.p(user);
            } else {
                r = bkc.r(user);
            }
            m41Var2.Q(2131624012, 36, bm.O2(nwb.w0(nwb.vj, iwbVar), kh6.a0(null, null, 2131751688, r))).j();
            glcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = xi7.s1(i).n4.w0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        vy0 h = op9.h(1, iwbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        lf0 lf0Var = new lf0(context);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        lf0Var.g(user, zc0Var);
        lf0Var.setRoundRadius(bm.M(40.0f));
        linearLayout.addView(lf0Var, k1f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        lu2.q(20.0f, 1, 2131751689, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, k1f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        lxb.X(textView2, i2, iwbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = kh6.a0(null, null, 2131751690, bkc.r(user));
        int i3 = nwb.Xc;
        textView2.setText(bm.P2(a0, i3, iwbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, k1f.t(-1, -2, 55, 16, 0, 16, 22));
        lw3 lw3Var = new lw3(context, kh6.M0(2131751692, null), false, false, -1, iwbVar);
        lw3Var.d.setImeOptions(5);
        int M = bm.M(16.0f);
        int i4 = nwb.d6;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i4, iwbVar));
        hxb M2 = lxb.M(i4);
        lw3Var.setBackground(b0);
        lxb.j(lw3Var, b0, M2, null, iwbVar);
        lw3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(lw3Var, k1f.t(-1, -2, 55, 12, 0, 12, 0));
        wtb wtbVar = new wtb(context, iwbVar);
        wtbVar.setText(kh6.M0(2131751691, null));
        linearLayout.addView(wtbVar, k1f.t(-1, -2, 55, 9, 0, 9, 0));
        lw3 lw3Var2 = new lw3(context, kh6.M0(2131751687, null), false, false, 32, iwbVar);
        LinearLayout j = op9.j(context, 0);
        lw3Var2.removeView(lw3Var2.d);
        lxb.A(lw3Var2.d, nwb.H6, iwbVar);
        lw3Var2.d.setPadding(0, bm.M(15.0f), bm.M(63.0f), bm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        lxb.X(textView3, i2, iwbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, bm.M(15.0f), 0, bm.M(15.0f));
        j.addView(textView3, k1f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(lw3Var2.d, k1f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        lw3Var2.addView(j, k1f.c(-1.0f, -1));
        Drawable b02 = nwb.b0(bm.M(16.0f), nwb.w0(i4, iwbVar));
        hxb M3 = lxb.M(i4);
        lw3Var2.setBackground(b02);
        lxb.j(lw3Var2, b02, M3, null, iwbVar);
        lw3Var2.d.setImeOptions(6);
        lw3Var2.d.setInputType(145);
        lw3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        lw3Var2.setText(str3);
        linearLayout.addView(lw3Var2, k1f.t(-1, -2, 55, 12, 0, 12, 0));
        lw3Var.d.setOnEditorActionListener(new t6(lw3Var2, (byte) 9));
        wtb wtbVar2 = new wtb(context, iwbVar);
        linearLayout.addView(wtbVar2, k1f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, k1f.o(-1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setColor(nwb.r1(0.1f, nwb.w0(i2, iwbVar)));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            hxb K = lxb.K(0.1f, i2);
            l61Var.setBackground(background);
            str = null;
            lxb.j(l61Var, background, K, null, iwbVar);
        } else {
            str = null;
        }
        l61Var.setText(kh6.M0(2131752563, str));
        linearLayout2.addView(l61Var, k1f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        l61 i5 = kwb.i(24, iwbVar, context, true);
        i5.setText(kh6.M0(2131751699, null));
        linearLayout2.addView(i5, k1f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(nwb.a7);
        h.G();
        new WeakReference(h);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        v23 v23Var = new v23(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            P2 = kh6.M0(2131751684, null);
            zArr = zArr2;
        } else {
            zArr = zArr2;
            P2 = bm.P2(kh6.a0(null, null, 2131751678, b), i3, iwbVar, v23Var, false);
        }
        nx2 nx2Var = new nx2(wtbVar2, P2, iwbVar, (byte) 2);
        av6 av6Var = new av6(iArr3, runnableArr, iArr2, i, (byte) 19);
        ix2 ix2Var = new ix2(lw3Var2, treeSet, (byte) 9);
        w23 w23Var = new w23(zArr3, iArr, av6Var, strArr, i5, lw3Var2, treeSet, nx2Var, wtbVar2, iwbVar, iArr3, runnableArr, iArr2, i, v23Var, h);
        nx2Var.run();
        boolean[] zArr4 = zArr;
        x23 x23Var = new x23(zArr3, iArr, lw3Var2, treeSet, strArr, w23Var, lw3Var, iArr4, av6Var, i5, z, i, user, zArr4, glcVar, h, v23Var, iwbVar, wtbVar2, context);
        lw3Var2.d.addTextChangedListener(new y23(ix2Var, w23Var));
        ix2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            w23Var.run();
        }
        lw3Var2.d.setOnEditorActionListener(new t6(x23Var, (byte) 10));
        l61Var.setOnClickListener(new lh(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new u81(x23Var, (byte) 23));
        h.setOnDismissListener(new u23(zArr3, av6Var, zArr4, glcVar, iArr, i));
        h.show();
    }
}
