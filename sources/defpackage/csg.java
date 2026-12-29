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
public abstract class csg {
    public static boolean a;

    public static boolean a(int i, k2d k2dVar) {
        String p;
        if (k2dVar != null && (p = faf.p(k2dVar)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher((String) mk7.w1(i).r4.r3.g);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        ule uleVar;
        if (!a && t9f.w0 == i) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                uleVar = T.getResourceProvider();
            } else {
                uleVar = null;
            }
            c(i, uleVar, context);
        }
    }

    public static void c(int i, ule uleVar, Context context) {
        if (a) {
            return;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        qm7 qm7Var = new qm7(i, context, r5, (byte) 1);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624106, nm.M(115.0f), nm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, euh.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 20.0f);
        nu8.y(textView, yle.A6, uleVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, euh.t(-1, -2, 17, 0, 0, 0, 23));
        ya4 ya4Var = new ya4(1, uleVar, context);
        ya4Var.a(2131232083, fj6.M0(2131754702, null), fj6.M0(2131754703, null));
        j.addView(ya4Var, euh.t(-1, -2, 17, 0, 0, 0, 0));
        ya4 ya4Var2 = new ya4(1, uleVar, context);
        ya4Var2.a(2131231873, fj6.M0(2131754700, null), fj6.M0(2131754701, null));
        j.addView(ya4Var2, euh.t(-1, -2, 17, 0, 0, 0, 0));
        ya4 ya4Var3 = new ya4(1, uleVar, context);
        ya4Var3.a(2131231816, fj6.M0(2131754698, null), nm.S2(fj6.a0(null, null, 2131754699, fj6.f0(mk7.w1(i).r4.q3.f())), -1, 0, new b1(qm7Var, (byte) 2), null));
        j.addView(ya4Var3, euh.t(-1, -2, 17, 0, 0, 0, 0));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.i(fj6.M0(2131754693, null), false, true);
        w61Var.setOnClickListener(new j1(qm7Var, (byte) 1));
        j.addView(w61Var, euh.t(-1, 48, 7, 0, 13, 0, 4));
        w61 w61Var2 = new w61(uleVar, context, false);
        w61Var2.i(fj6.M0(2131754692, null), false, true);
        w61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(w61Var2, euh.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        dz0[] dz0VarArr = {h};
        h.U0 = false;
        h.D();
        a = true;
        dz0VarArr[0].show();
        dz0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
