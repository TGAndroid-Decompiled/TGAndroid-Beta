package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class uu0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, pu0 pu0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j2));
            str = bjc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j2));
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
        int M = pl.M(28.0f);
        int M2 = pl.M(28.0f);
        int i4 = lvb.Ti;
        ShapeDrawable c0 = lvb.c0(M, M2, lvb.w0(null, i4, false));
        fwb M3 = jwb.M(i4);
        frameLayout2.setBackground(c0);
        jwb.j(frameLayout2, c0, M3, null, null);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(user);
        bf0Var.g(user, pc0Var);
        frameLayout2.addView(bf0Var, j0f.e(28, 28, 51));
        bf0 bf0Var2 = new bf0(activity);
        bf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.z9, false), PorterDuff.Mode.SRC_IN));
        bf0Var2.setAnimatedEmojiDrawable(em.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(bf0Var2, j0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        gta gtaVar = new gta(activity);
        jwb.W(gtaVar, lvb.j5, null);
        gtaVar.setTextSize(13);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.l(str, false);
        gtaVar.setWidthWrapContent(true);
        frameLayout2.addView(gtaVar, j0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, j0f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ag6.M0(2131752970, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752971;
        } else {
            i2 = 2131752972;
        }
        qdVar.U = ag6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.j(ag6.M0(2131745995, null), new su0(zArr, i, j, j2, pu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
