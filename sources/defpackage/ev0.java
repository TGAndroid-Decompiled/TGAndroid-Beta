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
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j2));
            str = bkc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j2));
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
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i4 = nwb.Ri;
        ShapeDrawable c0 = nwb.c0(M, M2, nwb.x0(null, i4, false));
        hxb M3 = lxb.M(i4);
        frameLayout2.setBackground(c0);
        lxb.j(frameLayout2, c0, M3, null, null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(28.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(user);
        lf0Var.g(user, zc0Var);
        frameLayout2.addView(lf0Var, k1f.e(28, 28, 51));
        lf0 lf0Var2 = new lf0(activity);
        lf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.z9, false), PorterDuff.Mode.SRC_IN));
        lf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(lf0Var2, k1f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        qua quaVar = new qua(activity);
        lxb.W(quaVar, nwb.j5, null);
        quaVar.setTextSize(13);
        quaVar.setEllipsizeByGradient(true);
        quaVar.l(str, false);
        quaVar.setWidthWrapContent(true);
        frameLayout2.addView(quaVar, k1f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, k1f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = kh6.M0(2131752971, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752972;
        } else {
            i2 = 2131752973;
        }
        deVar.U = kh6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131745987, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
