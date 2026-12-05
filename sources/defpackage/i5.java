package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = bjc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(kh7.s1(i).n4.k3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        hvb hvbVar;
        if (!a && nic.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                hvbVar = S.getResourceProvider();
            } else {
                hvbVar = null;
            }
            c(i, hvbVar, context);
        }
    }

    public static void c(int i, hvb hvbVar, Context context) {
        if (a) {
            return;
        }
        ly0 h = io9.h(1, hvbVar, context, false);
        qj7 qj7Var = new qj7(i, context, r5, (byte) 1);
        LinearLayout i2 = io9.i(context, 1);
        i2.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, pl.M(115.0f), pl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, j0f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 20.0f);
        xq8.x(textView, lvb.G6, hvbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, j0f.t(-1, -2, 17, 0, 0, 0, 23));
        l94 l94Var = new l94(1, hvbVar, context);
        l94Var.a(2131232076, ag6.M0(2131754702, null), ag6.M0(2131754703, null));
        i2.addView(l94Var, j0f.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var2 = new l94(1, hvbVar, context);
        l94Var2.a(2131231867, ag6.M0(2131754700, null), ag6.M0(2131754701, null));
        i2.addView(l94Var2, j0f.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var3 = new l94(1, hvbVar, context);
        l94Var3.a(2131231810, ag6.M0(2131754698, null), pl.P2(ag6.a0(null, null, 2131754699, ag6.f0(kh7.s1(i).n4.j3.f())), -1, 0, new c1(qj7Var, (byte) 2), null));
        i2.addView(l94Var3, j0f.t(-1, -2, 17, 0, 0, 0, 0));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.i(ag6.M0(2131754693, null), false, true);
        b61Var.setOnClickListener(new k1(qj7Var, (byte) 1));
        i2.addView(b61Var, j0f.t(-1, 48, 7, 0, 13, 0, 4));
        b61 b61Var2 = new b61(hvbVar, context, false);
        b61Var2.i(ag6.M0(2131754692, null), false, true);
        b61Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(b61Var2, j0f.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = i2;
        ly0[] ly0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        ly0VarArr[0].show();
        ly0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
