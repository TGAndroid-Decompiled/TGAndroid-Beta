package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class jog {
    public static boolean a;

    public static boolean a(int i, qzc qzcVar) {
        String p;
        if (qzcVar != null && (p = n6f.p(qzcVar)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher((String) gj7.w1(i).r4.p3.g);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        wie wieVar;
        if (!a && b6f.w0 == i) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                wieVar = T.getResourceProvider();
            } else {
                wieVar = null;
            }
            c(i, wieVar, context);
        }
    }

    public static void c(int i, wie wieVar, Context context) {
        if (a) {
            return;
        }
        dz0 h = g59.h(1, wieVar, context, false);
        ll7 ll7Var = new ll7(i, context, r5, (byte) 1);
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624106, nm.M(115.0f), nm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, nqh.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 20.0f);
        vs8.y(textView, aje.A6, wieVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, nqh.t(-1, -2, 17, 0, 0, 0, 23));
        xa4 xa4Var = new xa4(1, wieVar, context);
        xa4Var.a(2131232083, ki6.M0(2131754702, null), ki6.M0(2131754703, null));
        j.addView(xa4Var, nqh.t(-1, -2, 17, 0, 0, 0, 0));
        xa4 xa4Var2 = new xa4(1, wieVar, context);
        xa4Var2.a(2131231873, ki6.M0(2131754700, null), ki6.M0(2131754701, null));
        j.addView(xa4Var2, nqh.t(-1, -2, 17, 0, 0, 0, 0));
        xa4 xa4Var3 = new xa4(1, wieVar, context);
        xa4Var3.a(2131231816, ki6.M0(2131754698, null), nm.S2(ki6.a0(null, null, 2131754699, ki6.f0(gj7.w1(i).r4.o3.f())), -1, 0, new b1(ll7Var, (byte) 2), null));
        j.addView(xa4Var3, nqh.t(-1, -2, 17, 0, 0, 0, 0));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.i(ki6.M0(2131754693, null), false, true);
        v61Var.setOnClickListener(new j1(ll7Var, (byte) 1));
        j.addView(v61Var, nqh.t(-1, 48, 7, 0, 13, 0, 4));
        v61 v61Var2 = new v61(wieVar, context, false);
        v61Var2.i(ki6.M0(2131754692, null), false, true);
        v61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(v61Var2, nqh.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        dz0[] dz0VarArr = {h};
        h.U0 = false;
        h.D();
        a = true;
        dz0VarArr[0].show();
        dz0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
