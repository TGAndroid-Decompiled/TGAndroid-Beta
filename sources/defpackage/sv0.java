package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class sv0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, nv0 nv0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j2));
            str = muc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j2));
            if (M0 == null) {
                str = "";
                user = M0;
            } else {
                str = M0.title;
                user = M0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cm.M(28.0f);
        int M2 = cm.M(28.0f);
        int i4 = j6c.Li;
        ShapeDrawable Z = j6c.Z(M, M2, j6c.v0(null, i4, false));
        i7c M3 = m7c.M(i4);
        frameLayout2.setBackground(Z);
        m7c.j(frameLayout2, Z, M3, null, null);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(28.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(user);
        xf0Var.g(user, ld0Var);
        frameLayout2.addView(xf0Var, zdf.e(28, 28, 51));
        xf0 xf0Var2 = new xf0(activity);
        xf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.t9, false), PorterDuff.Mode.SRC_IN));
        xf0Var2.setAnimatedEmojiDrawable(rm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(xf0Var2, zdf.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        m7c.W(t3bVar, j6c.d5, null);
        t3bVar.setTextSize(13);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.l(str, false);
        t3bVar.setWidthWrapContent(true);
        frameLayout2.addView(t3bVar, zdf.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, zdf.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = on6.M0(2131752972, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
        if (i3 >= 0) {
            i2 = 2131752973;
        } else {
            i2 = 2131752974;
        }
        eeVar.X = on6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131745927, null), new qv0(zArr, i, j, j2, nv0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
