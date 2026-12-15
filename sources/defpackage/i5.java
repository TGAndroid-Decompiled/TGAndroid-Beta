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
        if (user != null && (p = klc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ij7.s1(i).n4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        rxb rxbVar;
        if (!a && wkc.t0 == i) {
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                rxbVar = S.getResourceProvider();
            } else {
                rxbVar = null;
            }
            c(i, rxbVar, context);
        }
    }

    public static void c(int i, rxb rxbVar, Context context) {
        if (a) {
            return;
        }
        vy0 g = ms9.g(1, rxbVar, context, false);
        ml7 ml7Var = new ml7(i, context, r5, (byte) 1);
        LinearLayout i2 = ms9.i(context, 1);
        i2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624089, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, x2f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        zs8.w(textView, 1, 20.0f);
        zs8.y(textView, vxb.A6, rxbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, x2f.t(-1, -2, 17, 0, 0, 0, 23));
        ga4 ga4Var = new ga4(1, rxbVar, context);
        ga4Var.a(2131232078, fi6.M0(2131754702, null), fi6.M0(2131754703, null));
        i2.addView(ga4Var, x2f.t(-1, -2, 17, 0, 0, 0, 0));
        ga4 ga4Var2 = new ga4(1, rxbVar, context);
        ga4Var2.a(2131231868, fi6.M0(2131754700, null), fi6.M0(2131754701, null));
        i2.addView(ga4Var2, x2f.t(-1, -2, 17, 0, 0, 0, 0));
        ga4 ga4Var3 = new ga4(1, rxbVar, context);
        ga4Var3.a(2131231811, fi6.M0(2131754698, null), bm.Q2(fi6.a0(null, null, 2131754699, fi6.f0(ij7.s1(i).n4.h3.f())), -1, 0, new c1(ml7Var, (byte) 2), null));
        i2.addView(ga4Var3, x2f.t(-1, -2, 17, 0, 0, 0, 0));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.i(fi6.M0(2131754693, null), false, true);
        o61Var.setOnClickListener(new k1(ml7Var, (byte) 1));
        i2.addView(o61Var, x2f.t(-1, 48, 7, 0, 13, 0, 4));
        o61 o61Var2 = new o61(rxbVar, context, false);
        o61Var2.i(fi6.M0(2131754692, null), false, true);
        o61Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(o61Var2, x2f.t(-1, 48, 7, 0, 0, 0, 0));
        g.N = i2;
        vy0[] vy0VarArr = {g};
        g.R0 = false;
        g.G();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
