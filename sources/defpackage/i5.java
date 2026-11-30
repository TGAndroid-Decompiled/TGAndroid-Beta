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
        if (user != null && (p = jfc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ef7.s1(i).l4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        trb trbVar;
        if (!a && wec.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                trbVar = S.getResourceProvider();
            } else {
                trbVar = null;
            }
            c(i, trbVar, context);
        }
    }

    public static void c(int i, trb trbVar, Context context) {
        if (a) {
            return;
        }
        nx0 h = jl9.h(1, trbVar, context, false);
        lh7 lh7Var = new lh7(i, context, r5, (byte) 1);
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, hl.M(115.0f), hl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, rwe.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 20.0f);
        tn8.x(textView, xrb.G6, trbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, rwe.t(-1, -2, 17, 0, 0, 0, 23));
        v74 v74Var = new v74(1, trbVar, context);
        v74Var.a(2131232076, xd6.M0(2131754702, null), xd6.M0(2131754703, null));
        i2.addView(v74Var, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        v74 v74Var2 = new v74(1, trbVar, context);
        v74Var2.a(2131231867, xd6.M0(2131754700, null), xd6.M0(2131754701, null));
        i2.addView(v74Var2, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        v74 v74Var3 = new v74(1, trbVar, context);
        v74Var3.a(2131231810, xd6.M0(2131754698, null), hl.O2(xd6.a0(null, null, 2131754699, xd6.f0(ef7.s1(i).l4.h3.f())), -1, 0, new c1(lh7Var, (byte) 2), null));
        i2.addView(v74Var3, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.i(xd6.M0(2131754693, null), false, true);
        d51Var.setOnClickListener(new k1(lh7Var, (byte) 1));
        i2.addView(d51Var, rwe.t(-1, 48, 7, 0, 13, 0, 4));
        d51 d51Var2 = new d51(trbVar, context, false);
        d51Var2.i(xd6.M0(2131754692, null), false, true);
        d51Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(d51Var2, rwe.t(-1, 48, 7, 0, 0, 0, 0));
        h.O = i2;
        nx0[] nx0VarArr = {h};
        h.T0 = false;
        h.J();
        a = true;
        nx0VarArr[0].show();
        nx0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
