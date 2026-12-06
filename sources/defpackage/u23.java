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
public abstract class u23 {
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
            String k = f10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = fg6.a0(null, null, 2131751677, str2, k);
            } else {
                str2 = fg6.a0(null, null, 2131751679, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, ne neVar, nvb nvbVar) {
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
                    return fg6.a0(null, null, 2131751683, Integer.valueOf(qh7.s1(i).n4.a0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = fg6.M0(2131751681, null);
                    } else {
                        a0 = fg6.a0(null, null, 2131751682, c2);
                    }
                    return ul.O2(a0, svb.Xc, nvbVar, neVar, false);
                case 2:
                    return fg6.a0(null, null, 2131751680, b(treeSet));
                case 3:
                    return fg6.M0(2131743253, null);
                case 4:
                case 5:
                    return fg6.M0(2131743255, null);
                case 6:
                    return fg6.M0(2131751686, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, mkc mkcVar, nvb nvbVar, h41 h41Var) {
        String str;
        int[] iArr;
        hw3 hw3Var;
        Object O2;
        h41 h41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (h41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    mkcVar.a(null);
                    return;
                }
                h41Var2 = h41.b0(S);
            } else {
                h41Var2 = h41Var;
            }
            if (!TextUtils.isEmpty(ijc.p(user))) {
                r = "@" + ijc.p(user);
            } else {
                r = ijc.r(user);
            }
            h41Var2.Q(2131624012, 36, ul.N2(svb.w0(svb.vj, nvbVar), fg6.a0(null, null, 2131751688, r))).j();
            mkcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = qh7.s1(i).n4.w0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        qy0 h = to9.h(1, nvbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        gf0 gf0Var = new gf0(context);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        gf0Var.g(user, uc0Var);
        gf0Var.setRoundRadius(ul.M(40.0f));
        linearLayout.addView(gf0Var, n0f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        gu2.q(20.0f, 1, 2131751689, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, n0f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, i2, nvbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = fg6.a0(null, null, 2131751690, ijc.r(user));
        int i3 = svb.Xc;
        textView2.setText(ul.O2(a0, i3, nvbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, n0f.t(-1, -2, 55, 16, 0, 16, 22));
        hw3 hw3Var2 = new hw3(context, fg6.M0(2131751692, null), false, false, -1, nvbVar);
        hw3Var2.d.setImeOptions(5);
        int M = ul.M(16.0f);
        int i4 = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i4, nvbVar));
        mwb M2 = qwb.M(i4);
        hw3Var2.setBackground(b0);
        qwb.j(hw3Var2, b0, M2, null, nvbVar);
        hw3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(hw3Var2, n0f.t(-1, -2, 55, 12, 0, 12, 0));
        atb atbVar = new atb(context, nvbVar);
        atbVar.setText(fg6.M0(2131751691, null));
        linearLayout.addView(atbVar, n0f.t(-1, -2, 55, 9, 0, 9, 0));
        hw3 hw3Var3 = new hw3(context, fg6.M0(2131751687, null), false, false, 32, nvbVar);
        LinearLayout j = to9.j(context, 0);
        hw3Var3.removeView(hw3Var3.d);
        qwb.A(hw3Var3.d, svb.H6, nvbVar);
        hw3Var3.d.setPadding(0, ul.M(15.0f), ul.M(63.0f), ul.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        qwb.X(textView3, i2, nvbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, ul.M(15.0f), 0, ul.M(15.0f));
        j.addView(textView3, n0f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(hw3Var3.d, n0f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        hw3Var3.addView(j, n0f.c(-1.0f, -1));
        Drawable b02 = svb.b0(ul.M(16.0f), svb.w0(i4, nvbVar));
        mwb M3 = qwb.M(i4);
        hw3Var3.setBackground(b02);
        qwb.j(hw3Var3, b02, M3, null, nvbVar);
        hw3Var3.d.setImeOptions(6);
        hw3Var3.d.setInputType(145);
        hw3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        hw3Var3.setText(str3);
        linearLayout.addView(hw3Var3, n0f.t(-1, -2, 55, 12, 0, 12, 0));
        hw3Var2.d.setOnEditorActionListener(new t6(hw3Var3, (byte) 9));
        atb atbVar2 = new atb(context, nvbVar);
        linearLayout.addView(atbVar2, n0f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, n0f.o(-1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.setRoundRadius(24);
        g61Var.e();
        g61Var.setColor(svb.r1(0.1f, svb.w0(i2, nvbVar)));
        if (g61Var.getBackground() != null) {
            Drawable background = g61Var.getBackground();
            mwb K = qwb.K(0.1f, i2);
            g61Var.setBackground(background);
            str = null;
            qwb.j(g61Var, background, K, null, nvbVar);
        } else {
            str = null;
        }
        g61Var.setText(fg6.M0(2131752563, str));
        linearLayout2.addView(g61Var, n0f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        g61 i5 = pvb.i(24, nvbVar, context, true);
        i5.setText(fg6.M0(2131751699, null));
        linearLayout2.addView(i5, n0f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(svb.a7);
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
        ne neVar = new ne(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            O2 = fg6.M0(2131751684, null);
            iArr = iArr5;
            hw3Var = hw3Var2;
        } else {
            iArr = iArr5;
            hw3Var = hw3Var2;
            O2 = ul.O2(fg6.a0(null, null, 2131751678, b), i3, nvbVar, neVar, false);
        }
        ix2 ix2Var = new ix2(atbVar2, O2, nvbVar, (byte) 2);
        vt6 vt6Var = new vt6(iArr4, runnableArr, iArr3, i, (byte) 19);
        dx2 dx2Var = new dx2(hw3Var3, treeSet, (byte) 8);
        q23 q23Var = new q23(zArr2, iArr2, vt6Var, strArr, i5, hw3Var3, treeSet, ix2Var, atbVar2, nvbVar, iArr4, runnableArr, iArr3, i, neVar, h);
        ix2Var.run();
        r23 r23Var = new r23(zArr2, iArr2, hw3Var3, treeSet, strArr, q23Var, hw3Var, iArr, vt6Var, i5, z, i, user, zArr, mkcVar, h, neVar, nvbVar, atbVar2, context);
        hw3Var3.d.addTextChangedListener(new s23(dx2Var, q23Var));
        dx2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            q23Var.run();
        }
        hw3Var3.d.setOnEditorActionListener(new t6(r23Var, (byte) 10));
        g61Var.setOnClickListener(new fh(h, (byte) 5));
        i5.setEnabled(false);
        i5.setOnClickListener(new x91(r23Var, (byte) 22));
        h.setOnDismissListener(new p23(zArr2, vt6Var, zArr, mkcVar, iArr2, i));
        h.show();
    }
}
