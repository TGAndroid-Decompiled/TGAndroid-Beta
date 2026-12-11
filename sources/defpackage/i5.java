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
        if (user != null && (p = rjc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(li7.s1(i).n4.j3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        ewb ewbVar;
        if (!a && djc.t0 == i) {
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                ewbVar = S.getResourceProvider();
            } else {
                ewbVar = null;
            }
            c(i, ewbVar, context);
        }
    }

    public static void c(int i, ewb ewbVar, Context context) {
        if (a) {
            return;
        }
        vy0 h = gp9.h(1, ewbVar, context, false);
        pk7 pk7Var = new pk7(i, context, r5, (byte) 1);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624089, am.M(115.0f), am.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, b1f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 20.0f);
        zr8.x(textView, jwb.G6, ewbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, b1f.t(-1, -2, 17, 0, 0, 0, 23));
        s94 s94Var = new s94(1, ewbVar, context);
        s94Var.a(2131232078, jh6.M0(2131754702, null), jh6.M0(2131754703, null));
        j.addView(s94Var, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        s94 s94Var2 = new s94(1, ewbVar, context);
        s94Var2.a(2131231868, jh6.M0(2131754700, null), jh6.M0(2131754701, null));
        j.addView(s94Var2, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        s94 s94Var3 = new s94(1, ewbVar, context);
        s94Var3.a(2131231811, jh6.M0(2131754698, null), am.Q2(jh6.a0(null, null, 2131754699, jh6.f0(li7.s1(i).n4.i3.f())), -1, 0, new c1(pk7Var, (byte) 2), null));
        j.addView(s94Var3, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131754693, null), false, true);
        l61Var.setOnClickListener(new k1(pk7Var, (byte) 1));
        j.addView(l61Var, b1f.t(-1, 48, 7, 0, 13, 0, 4));
        l61 l61Var2 = new l61(ewbVar, context, false);
        l61Var2.i(jh6.M0(2131754692, null), false, true);
        l61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(l61Var2, b1f.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        vy0[] vy0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
