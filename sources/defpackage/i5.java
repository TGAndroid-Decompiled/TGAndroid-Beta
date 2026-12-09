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
        if (user != null && (p = bkc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(xi7.s1(i).n4.k3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        iwb iwbVar;
        if (!a && njc.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                iwbVar = S.getResourceProvider();
            } else {
                iwbVar = null;
            }
            c(i, iwbVar, context);
        }
    }

    public static void c(int i, iwb iwbVar, Context context) {
        if (a) {
            return;
        }
        vy0 h = op9.h(1, iwbVar, context, false);
        cl7 cl7Var = new cl7(i, context, r5, (byte) 1);
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624089, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, k1f.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        js8.v(textView, 1, 20.0f);
        js8.x(textView, nwb.G6, iwbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, k1f.t(-1, -2, 17, 0, 0, 0, 23));
        t94 t94Var = new t94(1, iwbVar, context);
        t94Var.a(2131232078, kh6.M0(2131754702, null), kh6.M0(2131754703, null));
        j.addView(t94Var, k1f.t(-1, -2, 17, 0, 0, 0, 0));
        t94 t94Var2 = new t94(1, iwbVar, context);
        t94Var2.a(2131231868, kh6.M0(2131754700, null), kh6.M0(2131754701, null));
        j.addView(t94Var2, k1f.t(-1, -2, 17, 0, 0, 0, 0));
        t94 t94Var3 = new t94(1, iwbVar, context);
        t94Var3.a(2131231811, kh6.M0(2131754698, null), bm.Q2(kh6.a0(null, null, 2131754699, kh6.f0(xi7.s1(i).n4.j3.f())), -1, 0, new c1(cl7Var, (byte) 2), null));
        j.addView(t94Var3, k1f.t(-1, -2, 17, 0, 0, 0, 0));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.i(kh6.M0(2131754693, null), false, true);
        l61Var.setOnClickListener(new k1(cl7Var, (byte) 1));
        j.addView(l61Var, k1f.t(-1, 48, 7, 0, 13, 0, 4));
        l61 l61Var2 = new l61(iwbVar, context, false);
        l61Var2.i(kh6.M0(2131754692, null), false, true);
        l61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(l61Var2, k1f.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        vy0[] vy0VarArr = {h};
        h.R0 = false;
        h.G();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
