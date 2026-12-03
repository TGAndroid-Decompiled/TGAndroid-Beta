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
        if (user != null && (p = lhc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(yg7.s1(i).l4.j3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        rtb rtbVar;
        if (!a && xgc.t0 == i) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                rtbVar = S.getResourceProvider();
            } else {
                rtbVar = null;
            }
            c(i, rtbVar, context);
        }
    }

    public static void c(int i, rtb rtbVar, Context context) {
        if (a) {
            return;
        }
        ky0 h = cn9.h(1, rtbVar, context, false);
        ej7 ej7Var = new ej7(i, context, r5, (byte) 1);
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624088, ol.M(115.0f), ol.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, sye.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        np8.v(textView, 1, 20.0f);
        np8.x(textView, wtb.G6, rtbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, sye.t(-1, -2, 17, 0, 0, 0, 23));
        l94 l94Var = new l94(1, rtbVar, context);
        l94Var.a(2131232076, of6.M0(2131754702, null), of6.M0(2131754703, null));
        j.addView(l94Var, sye.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var2 = new l94(1, rtbVar, context);
        l94Var2.a(2131231867, of6.M0(2131754700, null), of6.M0(2131754701, null));
        j.addView(l94Var2, sye.t(-1, -2, 17, 0, 0, 0, 0));
        l94 l94Var3 = new l94(1, rtbVar, context);
        l94Var3.a(2131231810, of6.M0(2131754698, null), ol.O2(of6.a0(null, null, 2131754699, of6.f0(yg7.s1(i).l4.i3.f())), -1, 0, new c1(ej7Var, (byte) 2), null));
        j.addView(l94Var3, sye.t(-1, -2, 17, 0, 0, 0, 0));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.i(of6.M0(2131754693, null), false, true);
        a61Var.setOnClickListener(new k1(ej7Var, (byte) 1));
        j.addView(a61Var, sye.t(-1, 48, 7, 0, 13, 0, 4));
        a61 a61Var2 = new a61(rtbVar, context, false);
        a61Var2.i(of6.M0(2131754692, null), false, true);
        a61Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(a61Var2, sye.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        ky0[] ky0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        ky0VarArr[0].show();
        ky0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
