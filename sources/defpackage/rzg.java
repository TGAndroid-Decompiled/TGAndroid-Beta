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
public abstract class rzg {
    public static boolean a;

    public static boolean a(int i, s8d s8dVar) {
        String p;
        if (s8dVar != null && (p = iif.p(s8dVar)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher((String) gg7.w1(i).r4.r3.g);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        wue wueVar;
        if (!a && zhf.w0 == i) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                wueVar = T.getResourceProvider();
            } else {
                wueVar = null;
            }
            c(i, wueVar, context);
        }
    }

    public static void c(int i, wue wueVar, Context context) {
        if (a) {
            return;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        rg7 rg7Var = new rg7(i, context, r5, (byte) 1);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624106, pm.M(115.0f), pm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, g2i.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 20.0f);
        qp8.y(textView, ave.A6, wueVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, g2i.t(-1, -2, 17, 0, 0, 0, 23));
        x84 x84Var = new x84(1, wueVar, context);
        x84Var.a(2131232083, rf6.M0(2131754702, null), rf6.M0(2131754703, null));
        j.addView(x84Var, g2i.t(-1, -2, 17, 0, 0, 0, 0));
        x84 x84Var2 = new x84(1, wueVar, context);
        x84Var2.a(2131231873, rf6.M0(2131754700, null), rf6.M0(2131754701, null));
        j.addView(x84Var2, g2i.t(-1, -2, 17, 0, 0, 0, 0));
        x84 x84Var3 = new x84(1, wueVar, context);
        x84Var3.a(2131231816, rf6.M0(2131754698, null), pm.S2(rf6.a0(null, null, 2131754699, rf6.f0(gg7.w1(i).r4.q3.f())), -1, 0, new b1(rg7Var, (byte) 2), null));
        j.addView(x84Var3, g2i.t(-1, -2, 17, 0, 0, 0, 0));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131754693, null), false, true);
        k61Var.setOnClickListener(new j1(rg7Var, (byte) 1));
        j.addView(k61Var, g2i.t(-1, 48, 7, 0, 13, 0, 4));
        k61 k61Var2 = new k61(wueVar, context, false);
        k61Var2.i(rf6.M0(2131754692, null), false, true);
        k61Var2.setOnClickListener(new i5(r5, (byte) 0));
        j.addView(k61Var2, g2i.t(-1, 48, 7, 0, 0, 0, 0));
        g.Q = j;
        sy0[] sy0VarArr = {g};
        g.U0 = false;
        g.D();
        a = true;
        sy0VarArr[0].show();
        sy0VarArr[0].setOnDismissListener(new j5((byte) 0));
    }
}
