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
            String k = a10.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            if (i == 0) {
                str2 = k;
            } else if (i == arrayList.size() - 1) {
                str2 = ag6.a0(null, null, 2131751676, str2, k);
            } else {
                str2 = ag6.a0(null, null, 2131751678, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, he heVar, hvb hvbVar) {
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
                    return ag6.a0(null, null, 2131751682, Integer.valueOf(kh7.s1(i).n4.a0.f()), b(treeSet));
                case 1:
                    String c2 = c(str, treeSet);
                    if (c2 == null) {
                        a0 = ag6.M0(2131751680, null);
                    } else {
                        a0 = ag6.a0(null, null, 2131751681, c2);
                    }
                    return pl.O2(a0, lvb.Xc, hvbVar, heVar, false);
                case 2:
                    return ag6.a0(null, null, 2131751679, b(treeSet));
                case 3:
                    return ag6.M0(2131743252, null);
                case 4:
                case 5:
                    return ag6.M0(2131743254, null);
                case 6:
                    return ag6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, fkc fkcVar, hvb hvbVar, c41 c41Var) {
        String str;
        int[] iArr;
        dw3 dw3Var;
        Object O2;
        c41 c41Var2;
        String r;
        if (!user.bot_can_manage_bots) {
            if (c41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    fkcVar.a(null);
                    return;
                }
                c41Var2 = c41.b0(S);
            } else {
                c41Var2 = c41Var;
            }
            if (!TextUtils.isEmpty(bjc.p(user))) {
                r = "@" + bjc.p(user);
            } else {
                r = bjc.r(user);
            }
            c41Var2.Q(2131624012, 36, pl.N2(lvb.v0(lvb.xj, hvbVar), ag6.a0(null, null, 2131751687, r))).j();
            fkcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = kh7.s1(i).n4.w0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        ly0 h = io9.h(1, hvbVar, context, true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        h.N = linearLayout;
        bf0 bf0Var = new bf0(context);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(user);
        bf0Var.g(user, pc0Var);
        bf0Var.setRoundRadius(pl.M(40.0f));
        linearLayout.addView(bf0Var, j0f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        int i2 = lvb.G6;
        jwb.X(textView, i2, hvbVar);
        zt2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        linearLayout.addView(textView, j0f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        jwb.X(textView2, i2, hvbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ag6.a0(null, null, 2131751689, bjc.r(user));
        int i3 = lvb.Xc;
        textView2.setText(pl.O2(a0, i3, hvbVar, null, true));
        textView2.setGravity(17);
        linearLayout.addView(textView2, j0f.t(-1, -2, 55, 16, 0, 16, 22));
        dw3 dw3Var2 = new dw3(context, ag6.M0(2131751691, null), false, false, -1, hvbVar);
        dw3Var2.d.setImeOptions(5);
        int M = pl.M(16.0f);
        int i4 = lvb.d6;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i4, hvbVar));
        fwb M2 = jwb.M(i4);
        dw3Var2.setBackground(b0);
        jwb.j(dw3Var2, b0, M2, null, hvbVar);
        dw3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        linearLayout.addView(dw3Var2, j0f.t(-1, -2, 55, 12, 0, 12, 0));
        tsb tsbVar = new tsb(context, hvbVar);
        tsbVar.setText(ag6.M0(2131751690, null));
        linearLayout.addView(tsbVar, j0f.t(-1, -2, 55, 9, 0, 9, 0));
        dw3 dw3Var3 = new dw3(context, ag6.M0(2131751686, null), false, false, 32, hvbVar);
        LinearLayout i5 = io9.i(context, 0);
        dw3Var3.removeView(dw3Var3.d);
        jwb.A(dw3Var3.d, lvb.H6, hvbVar);
        dw3Var3.d.setPadding(0, pl.M(15.0f), pl.M(63.0f), pl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        jwb.X(textView3, i2, hvbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, pl.M(15.0f), 0, pl.M(15.0f));
        i5.addView(textView3, j0f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(dw3Var3.d, j0f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        dw3Var3.addView(i5, j0f.c(-1.0f, -1));
        Drawable b02 = lvb.b0(pl.M(16.0f), lvb.v0(i4, hvbVar));
        fwb M3 = jwb.M(i4);
        dw3Var3.setBackground(b02);
        jwb.j(dw3Var3, b02, M3, null, hvbVar);
        dw3Var3.d.setImeOptions(6);
        dw3Var3.d.setInputType(145);
        dw3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        dw3Var3.setText(str3);
        linearLayout.addView(dw3Var3, j0f.t(-1, -2, 55, 12, 0, 12, 0));
        dw3Var2.d.setOnEditorActionListener(new s6(dw3Var3, (byte) 9));
        tsb tsbVar2 = new tsb(context, hvbVar);
        linearLayout.addView(tsbVar2, j0f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        String str4 = str3;
        linearLayout2.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout.addView(linearLayout2, j0f.o(-1, -2));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setColor(lvb.p1(0.1f, lvb.v0(i2, hvbVar)));
        if (b61Var.getBackground() != null) {
            Drawable background = b61Var.getBackground();
            fwb K = jwb.K(0.1f, i2);
            b61Var.setBackground(background);
            str = null;
            jwb.j(b61Var, background, K, null, hvbVar);
        } else {
            str = null;
        }
        b61Var.setText(ag6.M0(2131752562, str));
        linearLayout2.addView(b61Var, j0f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        b61 i6 = wub.i(24, hvbVar, context, true);
        i6.setText(ag6.M0(2131751698, null));
        linearLayout2.addView(i6, j0f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(lvb.a7);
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
        he heVar = new he(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            O2 = ag6.M0(2131751683, null);
            iArr = iArr5;
            dw3Var = dw3Var2;
        } else {
            iArr = iArr5;
            dw3Var = dw3Var2;
            O2 = pl.O2(ag6.a0(null, null, 2131751677, b), i3, hvbVar, heVar, false);
        }
        dx2 dx2Var = new dx2(tsbVar2, O2, hvbVar, (byte) 2);
        pt6 pt6Var = new pt6(iArr4, runnableArr, iArr3, i, (byte) 19);
        yw2 yw2Var = new yw2(dw3Var3, treeSet, (byte) 8);
        l23 l23Var = new l23(zArr2, iArr2, pt6Var, strArr, i6, dw3Var3, treeSet, dx2Var, tsbVar2, hvbVar, iArr4, runnableArr, iArr3, i, heVar, h);
        dx2Var.run();
        m23 m23Var = new m23(zArr2, iArr2, dw3Var3, treeSet, strArr, l23Var, dw3Var, iArr, pt6Var, i6, z, i, user, zArr, fkcVar, h, heVar, hvbVar, tsbVar2, context);
        dw3Var3.d.addTextChangedListener(new n23(yw2Var, l23Var));
        yw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            l23Var.run();
        }
        dw3Var3.d.setOnEditorActionListener(new s6(m23Var, (byte) 10));
        b61Var.setOnClickListener(new zg(h, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new s91(m23Var, (byte) 22));
        h.setOnDismissListener(new k23(zArr2, pt6Var, zArr, fkcVar, iArr2, i));
        h.show();
    }
}
