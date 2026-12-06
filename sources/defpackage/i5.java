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
        if (user != null && (p = ijc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(qh7.s1(i).n4.k3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        nvb nvbVar;
        if (!a && uic.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                nvbVar = S.getResourceProvider();
            } else {
                nvbVar = null;
            }
            c(i, nvbVar, context);
        }
    }

    public static void c(int i, nvb nvbVar, Context context) {
        if (a) {
            return;
        }
        qy0 h = to9.h(1, nvbVar, context, false);
        wj7 wj7Var = new wj7(i, context, r5, (byte) 1);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624089, ul.M(115.0f), ul.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, n0f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        er8.v(textView, 1, 20.0f);
        er8.x(textView, svb.G6, nvbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, n0f.t(-1, -2, 17, 0, 0, 0, 23));
        p94 p94Var = new p94(1, nvbVar, context);
        p94Var.a(2131232076, fg6.M0(2131754702, null), fg6.M0(2131754703, null));
        j.addView(p94Var, n0f.t(-1, -2, 17, 0, 0, 0, 0));
        p94 p94Var2 = new p94(1, nvbVar, context);
        p94Var2.a(2131231867, fg6.M0(2131754700, null), fg6.M0(2131754701, null));
        j.addView(p94Var2, n0f.t(-1, -2, 17, 0, 0, 0, 0));
        p94 p94Var3 = new p94(1, nvbVar, context);
        p94Var3.a(2131231810, fg6.M0(2131754698, null), ul.P2(fg6.a0(null, null, 2131754699, fg6.f0(qh7.s1(i).n4.j3.f())), -1, 0, new c1(wj7Var, (byte) 2), null));
        j.addView(p94Var3, n0f.t(-1, -2, 17, 0, 0, 0, 0));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.i(fg6.M0(2131754693, null), false, true);
        g61Var.setOnClickListener(new k1(wj7Var, (byte) 1));
        j.addView(g61Var, n0f.t(-1, 48, 7, 0, 13, 0, 4));
        g61 g61Var2 = new g61(nvbVar, context, false);
        g61Var2.i(fg6.M0(2131754692, null), false, true);
        g61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(g61Var2, n0f.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        qy0[] qy0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        qy0VarArr[0].show();
        qy0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
