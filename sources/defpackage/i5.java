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
        if (user != null && (p = mhc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ah7.s1(i).n4.j3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        stb stbVar;
        if (!a && ygc.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                stbVar = S.getResourceProvider();
            } else {
                stbVar = null;
            }
            c(i, stbVar, context);
        }
    }

    public static void c(int i, stb stbVar, Context context) {
        if (a) {
            return;
        }
        ly0 g = ep9.g(1, stbVar, context, false);
        fj7 fj7Var = new fj7(i, context, r5, (byte) 1);
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, pl.M(115.0f), pl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, sye.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 20.0f);
        op8.x(textView, wtb.G6, stbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, sye.t(-1, -2, 17, 0, 0, 0, 23));
        m94 m94Var = new m94(1, stbVar, context);
        m94Var.a(2131232076, qf6.M0(2131754702, null), qf6.M0(2131754703, null));
        i2.addView(m94Var, sye.t(-1, -2, 17, 0, 0, 0, 0));
        m94 m94Var2 = new m94(1, stbVar, context);
        m94Var2.a(2131231867, qf6.M0(2131754700, null), qf6.M0(2131754701, null));
        i2.addView(m94Var2, sye.t(-1, -2, 17, 0, 0, 0, 0));
        m94 m94Var3 = new m94(1, stbVar, context);
        m94Var3.a(2131231810, qf6.M0(2131754698, null), pl.P2(qf6.a0(null, null, 2131754699, qf6.f0(ah7.s1(i).n4.i3.f())), -1, 0, new c1(fj7Var, (byte) 2), null));
        i2.addView(m94Var3, sye.t(-1, -2, 17, 0, 0, 0, 0));
        b61 b61Var = new b61(stbVar, context, true);
        b61Var.i(qf6.M0(2131754693, null), false, true);
        b61Var.setOnClickListener(new k1(fj7Var, (byte) 1));
        i2.addView(b61Var, sye.t(-1, 48, 7, 0, 13, 0, 4));
        b61 b61Var2 = new b61(stbVar, context, false);
        b61Var2.i(qf6.M0(2131754692, null), false, true);
        b61Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(b61Var2, sye.t(-1, 48, 7, 0, 0, 0, 0));
        g.N = i2;
        ly0[] ly0VarArr = {g};
        g.R0 = false;
        g.F();
        a = true;
        ly0VarArr[0].show();
        ly0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
