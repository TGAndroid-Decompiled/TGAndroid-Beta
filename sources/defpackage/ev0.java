package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class ev0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j2));
            str = rjc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j2));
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
        int M = am.M(28.0f);
        int M2 = am.M(28.0f);
        int i4 = jwb.Ri;
        ShapeDrawable c0 = jwb.c0(M, M2, jwb.x0(null, i4, false));
        dxb M3 = hxb.M(i4);
        frameLayout2.setBackground(c0);
        hxb.j(frameLayout2, c0, M3, null, null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(am.M(28.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(user);
        lf0Var.g(user, zc0Var);
        frameLayout2.addView(lf0Var, b1f.e(28, 28, 51));
        lf0 lf0Var2 = new lf0(activity);
        lf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.z9, false), PorterDuff.Mode.SRC_IN));
        lf0Var2.setAnimatedEmojiDrawable(pm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(lf0Var2, b1f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(activity);
        hxb.W(kuaVar, jwb.j5, null);
        kuaVar.setTextSize(13);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.l(str, false);
        kuaVar.setWidthWrapContent(true);
        frameLayout2.addView(kuaVar, b1f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, b1f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = jh6.M0(2131752972, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752973;
        } else {
            i2 = 2131752974;
        }
        ceVar.U = jh6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131745979, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
