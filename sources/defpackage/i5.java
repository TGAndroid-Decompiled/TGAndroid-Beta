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
        if (user != null && (p = lgc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(fg7.s1(i).l4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        vsb vsbVar;
        if (!a && yfc.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                vsbVar = S.getResourceProvider();
            } else {
                vsbVar = null;
            }
            c(i, vsbVar, context);
        }
    }

    public static void c(int i, vsb vsbVar, Context context) {
        if (a) {
            return;
        }
        yx0 h = jm9.h(1, vsbVar, context, false);
        li7 li7Var = new li7(i, context, r5, (byte) 1);
        LinearLayout i2 = jm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, gl.M(115.0f), gl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, rxe.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        vo8.v(textView, 1, 20.0f);
        vo8.x(textView, zsb.G6, vsbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, rxe.t(-1, -2, 17, 0, 0, 0, 23));
        q84 q84Var = new q84(1, vsbVar, context);
        q84Var.a(2131232076, ue6.M0(2131754702, null), ue6.M0(2131754703, null));
        i2.addView(q84Var, rxe.t(-1, -2, 17, 0, 0, 0, 0));
        q84 q84Var2 = new q84(1, vsbVar, context);
        q84Var2.a(2131231867, ue6.M0(2131754700, null), ue6.M0(2131754701, null));
        i2.addView(q84Var2, rxe.t(-1, -2, 17, 0, 0, 0, 0));
        q84 q84Var3 = new q84(1, vsbVar, context);
        q84Var3.a(2131231810, ue6.M0(2131754698, null), gl.O2(ue6.a0(null, null, 2131754699, ue6.f0(fg7.s1(i).l4.h3.f())), -1, 0, new c1(li7Var, (byte) 2), null));
        i2.addView(q84Var3, rxe.t(-1, -2, 17, 0, 0, 0, 0));
        o51 o51Var = new o51(vsbVar, context, true);
        o51Var.i(ue6.M0(2131754693, null), false, true);
        o51Var.setOnClickListener(new k1(li7Var, (byte) 1));
        i2.addView(o51Var, rxe.t(-1, 48, 7, 0, 13, 0, 4));
        o51 o51Var2 = new o51(vsbVar, context, false);
        o51Var2.i(ue6.M0(2131754692, null), false, true);
        o51Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(o51Var2, rxe.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = i2;
        yx0[] yx0VarArr = {h};
        h.R0 = false;
        h.G();
        a = true;
        yx0VarArr[0].show();
        yx0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
