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
        if (user != null && (p = muc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ep7.s1(i).q4.j3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        f6c f6cVar;
        if (!a && ztc.w0 == i) {
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = a.b;
            }
            if (context == null) {
                return;
            }
            e S = LaunchActivity.S();
            if (S != null) {
                f6cVar = S.getResourceProvider();
            } else {
                f6cVar = null;
            }
            c(i, f6cVar, context);
        }
    }

    public static void c(int i, f6c f6cVar, Context context) {
        if (a) {
            return;
        }
        jz0 i2 = le9.i(1, f6cVar, context, false);
        ir7 ir7Var = new ir7(i, context, r5, (byte) 1);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        ?? imageView = new ImageView(context);
        imageView.f(2131624105, cm.M(115.0f), cm.M(115.0f), null);
        imageView.d();
        k.addView((View) imageView, zdf.t(115, 115, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 20.0f);
        wz8.y(textView, j6c.A6, f6cVar, null, 2131754691);
        textView.setGravity(17);
        k.addView(textView, zdf.t(-1, -2, 17, 0, 0, 0, 23));
        od4 od4Var = new od4(1, f6cVar, context);
        od4Var.a(2131232082, on6.M0(2131754702, null), on6.M0(2131754703, null));
        k.addView(od4Var, zdf.t(-1, -2, 17, 0, 0, 0, 0));
        od4 od4Var2 = new od4(1, f6cVar, context);
        od4Var2.a(2131231872, on6.M0(2131754700, null), on6.M0(2131754701, null));
        k.addView(od4Var2, zdf.t(-1, -2, 17, 0, 0, 0, 0));
        od4 od4Var3 = new od4(1, f6cVar, context);
        od4Var3.a(2131231815, on6.M0(2131754698, null), cm.Q2(on6.a0(null, null, 2131754699, on6.f0(ep7.s1(i).q4.i3.f())), -1, 0, new b1(ir7Var, (byte) 2), null));
        k.addView(od4Var3, zdf.t(-1, -2, 17, 0, 0, 0, 0));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.i(on6.M0(2131754693, null), false, true);
        f71Var.setOnClickListener(new j1(ir7Var, (byte) 1));
        k.addView(f71Var, zdf.t(-1, 48, 7, 0, 13, 0, 4));
        f71 f71Var2 = new f71(f6cVar, context, false);
        f71Var2.i(on6.M0(2131754692, null), false, true);
        f71Var2.setOnClickListener(new g5(r5, (byte) 0));
        k.addView(f71Var2, zdf.t(-1, 48, 7, 0, 0, 0, 0));
        i2.Q = k;
        jz0[] jz0VarArr = {i2};
        i2.U0 = false;
        i2.D();
        a = true;
        jz0VarArr[0].show();
        jz0VarArr[0].setOnDismissListener(new h5((byte) 0));
    }
}
