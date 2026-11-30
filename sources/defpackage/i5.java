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
        if (user != null && (p = cec.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ce7.s1(i).l4.h3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        kqb kqbVar;
        if (!a && pdc.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                kqbVar = S.getResourceProvider();
            } else {
                kqbVar = null;
            }
            c(i, kqbVar, context);
        }
    }

    public static void c(int i, kqb kqbVar, Context context) {
        if (a) {
            return;
        }
        nx0 h = ck9.h(1, kqbVar, context, false);
        ig7 ig7Var = new ig7(i, context, r5, (byte) 1);
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, gl.M(115.0f), gl.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, que.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        km8.v(textView, 1, 20.0f);
        km8.x(textView, pqb.G6, kqbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, que.t(-1, -2, 17, 0, 0, 0, 23));
        t74 t74Var = new t74(1, kqbVar, context);
        t74Var.a(2131232076, sc6.M0(2131754702, null), sc6.M0(2131754703, null));
        j.addView(t74Var, que.t(-1, -2, 17, 0, 0, 0, 0));
        t74 t74Var2 = new t74(1, kqbVar, context);
        t74Var2.a(2131231867, sc6.M0(2131754700, null), sc6.M0(2131754701, null));
        j.addView(t74Var2, que.t(-1, -2, 17, 0, 0, 0, 0));
        t74 t74Var3 = new t74(1, kqbVar, context);
        t74Var3.a(2131231810, sc6.M0(2131754698, null), gl.O2(sc6.a0(null, null, 2131754699, sc6.f0(ce7.s1(i).l4.g3.f())), -1, 0, new c1(ig7Var, (byte) 2), null));
        j.addView(t74Var3, que.t(-1, -2, 17, 0, 0, 0, 0));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.i(sc6.M0(2131754693, null), false, true);
        d51Var.setOnClickListener(new k1(ig7Var, (byte) 1));
        j.addView(d51Var, que.t(-1, 48, 7, 0, 13, 0, 4));
        d51 d51Var2 = new d51(kqbVar, context, false);
        d51Var2.i(sc6.M0(2131754692, null), false, true);
        d51Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(d51Var2, que.t(-1, 48, 7, 0, 0, 0, 0));
        h.O = j;
        nx0[] nx0VarArr = {h};
        h.T0 = false;
        h.J();
        a = true;
        nx0VarArr[0].show();
        nx0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
