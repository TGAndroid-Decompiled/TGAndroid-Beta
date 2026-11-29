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
        if (user != null && (p = nec.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ye7.t1(i).m4.h3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        wqb wqbVar;
        if (!a && aec.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                wqbVar = S.getResourceProvider();
            } else {
                wqbVar = null;
            }
            c(i, wqbVar, context);
        }
    }

    public static void c(int i, wqb wqbVar, Context context) {
        if (a) {
            return;
        }
        my0 h = mk9.h(1, wqbVar, context, false);
        eh7 eh7Var = new eh7(i, context, r5, (byte) 1);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, hm.L(115.0f), hm.L(115.0f), null);
        imageView.d();
        j.addView((View) imageView, dve.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        um8.v(textView, 1, 20.0f);
        um8.x(textView, brb.G6, wqbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, dve.t(-1, -2, 17, 0, 0, 0, 23));
        n84 n84Var = new n84(1, wqbVar, context);
        n84Var.a(2131232074, nd6.M0(2131754702, null), nd6.M0(2131754703, null));
        j.addView(n84Var, dve.t(-1, -2, 17, 0, 0, 0, 0));
        n84 n84Var2 = new n84(1, wqbVar, context);
        n84Var2.a(2131231865, nd6.M0(2131754700, null), nd6.M0(2131754701, null));
        j.addView(n84Var2, dve.t(-1, -2, 17, 0, 0, 0, 0));
        n84 n84Var3 = new n84(1, wqbVar, context);
        n84Var3.a(2131231808, nd6.M0(2131754698, null), hm.N2(nd6.a0(null, null, 2131754699, nd6.f0(ye7.t1(i).m4.g3.f())), -1, 0, new c1(eh7Var, (byte) 2), null));
        j.addView(n84Var3, dve.t(-1, -2, 17, 0, 0, 0, 0));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131754693, null), false, true);
        c61Var.setOnClickListener(new k1(eh7Var, (byte) 1));
        j.addView(c61Var, dve.t(-1, 48, 7, 0, 13, 0, 4));
        c61 c61Var2 = new c61(wqbVar, context, false);
        c61Var2.i(nd6.M0(2131754692, null), false, true);
        c61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(c61Var2, dve.t(-1, 48, 7, 0, 0, 0, 0));
        h.O = j;
        my0[] my0VarArr = {h};
        h.T0 = false;
        h.J();
        a = true;
        my0VarArr[0].show();
        my0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
