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
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(zg7.s1(i).l4.i3.f);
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
        ky0 h = dn9.h(1, stbVar, context, false);
        fj7 fj7Var = new fj7(i, context, r5, (byte) 1);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, ol.M(115.0f), ol.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, tye.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 20.0f);
        op8.x(textView, xtb.G6, stbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, tye.t(-1, -2, 17, 0, 0, 0, 23));
        l94 l94Var = new l94(1, stbVar, context);
        l94Var.a(2131232076, pf6.M0(2131754702, null), pf6.M0(2131754703, null));
        j.addView(l94Var, tye.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var2 = new l94(1, stbVar, context);
        l94Var2.a(2131231867, pf6.M0(2131754700, null), pf6.M0(2131754701, null));
        j.addView(l94Var2, tye.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var3 = new l94(1, stbVar, context);
        l94Var3.a(2131231810, pf6.M0(2131754698, null), ol.O2(pf6.a0(null, null, 2131754699, pf6.f0(zg7.s1(i).l4.h3.f())), -1, 0, new c1(fj7Var, (byte) 2), null));
        j.addView(l94Var3, tye.t(-1, -2, 17, 0, 0, 0, 0));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.i(pf6.M0(2131754693, null), false, true);
        a61Var.setOnClickListener(new k1(fj7Var, (byte) 1));
        j.addView(a61Var, tye.t(-1, 48, 7, 0, 13, 0, 4));
        a61 a61Var2 = new a61(stbVar, context, false);
        a61Var2.i(pf6.M0(2131754692, null), false, true);
        a61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(a61Var2, tye.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        ky0[] ky0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        ky0VarArr[0].show();
        ky0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
