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
        if (user != null && (p = uwc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(pq7.v1(i).r4.o3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        h8c h8cVar;
        if (!a && hwc.w0 == i) {
            Context context = LaunchActivity.O1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e T = LaunchActivity.T();
            if (T != null) {
                h8cVar = T.getResourceProvider();
            } else {
                h8cVar = null;
            }
            c(i, h8cVar, context);
        }
    }

    public static void c(int i, h8c h8cVar, Context context) {
        if (a) {
            return;
        }
        i01 h = dg9.h(1, h8cVar, context, false);
        us7 us7Var = new us7(i, context, r5, (byte) 1);
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624106, cn.M(115.0f), cn.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, mgf.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        j19.w(textView, 1, 20.0f);
        j19.y(textView, l8c.A6, h8cVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, mgf.t(-1, -2, 17, 0, 0, 0, 23));
        te4 te4Var = new te4(1, h8cVar, context);
        te4Var.a(2131232083, xo6.M0(2131754702, null), xo6.M0(2131754703, null));
        j.addView(te4Var, mgf.t(-1, -2, 17, 0, 0, 0, 0));
        te4 te4Var2 = new te4(1, h8cVar, context);
        te4Var2.a(2131231873, xo6.M0(2131754700, null), xo6.M0(2131754701, null));
        j.addView(te4Var2, mgf.t(-1, -2, 17, 0, 0, 0, 0));
        te4 te4Var3 = new te4(1, h8cVar, context);
        te4Var3.a(2131231816, xo6.M0(2131754698, null), cn.R2(xo6.a0(null, null, 2131754699, xo6.f0(pq7.v1(i).r4.n3.f())), -1, 0, new b1(us7Var, (byte) 2), null));
        j.addView(te4Var3, mgf.t(-1, -2, 17, 0, 0, 0, 0));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.i(xo6.M0(2131754693, null), false, true);
        f81Var.setOnClickListener(new j1(us7Var, (byte) 1));
        j.addView(f81Var, mgf.t(-1, 48, 7, 0, 13, 0, 4));
        f81 f81Var2 = new f81(h8cVar, context, false);
        f81Var2.i(xo6.M0(2131754692, null), false, true);
        f81Var2.setOnClickListener(new g5(r5, (byte) 0));
        j.addView(f81Var2, mgf.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        i01[] i01VarArr = {h};
        h.U0 = false;
        h.E();
        a = true;
        i01VarArr[0].show();
        i01VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
