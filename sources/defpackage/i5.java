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
        if (user != null && (p = lvc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(cq7.w1(i).r4.o3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        z6c z6cVar;
        if (!a && yuc.w0 == i) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                z6cVar = T.getResourceProvider();
            } else {
                z6cVar = null;
            }
            c(i, z6cVar, context);
        }
    }

    public static void c(int i, z6c z6cVar, Context context) {
        if (a) {
            return;
        }
        h01 h = hd9.h(1, z6cVar, context, false);
        gs7 gs7Var = new gs7(i, context, r5, (byte) 1);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624106, cn.M(115.0f), cn.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, eff.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        k09.w(textView, 1, 20.0f);
        k09.y(textView, d7c.A6, z6cVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, eff.t(-1, -2, 17, 0, 0, 0, 23));
        re4 re4Var = new re4(1, z6cVar, context);
        re4Var.a(2131232083, uo6.M0(2131754702, null), uo6.M0(2131754703, null));
        j.addView(re4Var, eff.t(-1, -2, 17, 0, 0, 0, 0));
        re4 re4Var2 = new re4(1, z6cVar, context);
        re4Var2.a(2131231873, uo6.M0(2131754700, null), uo6.M0(2131754701, null));
        j.addView(re4Var2, eff.t(-1, -2, 17, 0, 0, 0, 0));
        re4 re4Var3 = new re4(1, z6cVar, context);
        re4Var3.a(2131231816, uo6.M0(2131754698, null), cn.R2(uo6.a0(null, null, 2131754699, uo6.f0(cq7.w1(i).r4.n3.f())), -1, 0, new b1(gs7Var, (byte) 2), null));
        j.addView(re4Var3, eff.t(-1, -2, 17, 0, 0, 0, 0));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.i(uo6.M0(2131754693, null), false, true);
        d81Var.setOnClickListener(new j1(gs7Var, (byte) 1));
        j.addView(d81Var, eff.t(-1, 48, 7, 0, 13, 0, 4));
        d81 d81Var2 = new d81(z6cVar, context, false);
        d81Var2.i(uo6.M0(2131754692, null), false, true);
        d81Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(d81Var2, eff.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        h01[] h01VarArr = {h};
        h.U0 = false;
        h.E();
        a = true;
        h01VarArr[0].show();
        h01VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
