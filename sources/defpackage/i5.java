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
        if (user != null && (p = moc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(pk7.u1(i).n4.o3.f);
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
        k0c k0cVar;
        if (!a && znc.t0 == i) {
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                k0cVar = T.getResourceProvider();
            } else {
                k0cVar = null;
            }
            c(i, k0cVar, context);
        }
    }

    public static void c(int i, k0c k0cVar, Context context) {
        if (a) {
            return;
        }
        ry0 g = nu9.g(1, k0cVar, context, false);
        um7 um7Var = new um7(i, context, r5, (byte) 1);
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624090, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, o6f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 20.0f);
        vu8.y(textView, p0c.A6, k0cVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, o6f.t(-1, -2, 17, 0, 0, 0, 23));
        ga4 ga4Var = new ga4(1, k0cVar, context);
        ga4Var.a(2131232082, wi6.M0(2131754702, null), wi6.M0(2131754703, null));
        i2.addView(ga4Var, o6f.t(-1, -2, 17, 0, 0, 0, 0));
        ga4 ga4Var2 = new ga4(1, k0cVar, context);
        ga4Var2.a(2131231872, wi6.M0(2131754700, null), wi6.M0(2131754701, null));
        i2.addView(ga4Var2, o6f.t(-1, -2, 17, 0, 0, 0, 0));
        ga4 ga4Var3 = new ga4(1, k0cVar, context);
        ga4Var3.a(2131231815, wi6.M0(2131754698, null), bm.R2(wi6.a0(null, null, 2131754699, wi6.f0(pk7.u1(i).n4.n3.f())), -1, 0, new c1(um7Var, (byte) 2), null));
        i2.addView(ga4Var3, o6f.t(-1, -2, 17, 0, 0, 0, 0));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.i(wi6.M0(2131754693, null), false, true);
        l61Var.setOnClickListener(new k1(um7Var, (byte) 1));
        i2.addView(l61Var, o6f.t(-1, 48, 7, 0, 13, 0, 4));
        l61 l61Var2 = new l61(k0cVar, context, false);
        l61Var2.i(wi6.M0(2131754692, null), false, true);
        l61Var2.setOnClickListener(new g5(r5, (byte) 0));
        i2.addView(l61Var2, o6f.t(-1, 48, 7, 0, 0, 0, 0));
        g.N = i2;
        ry0[] ry0VarArr = {g};
        g.R0 = false;
        g.F();
        a = true;
        ry0VarArr[0].show();
        ry0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
