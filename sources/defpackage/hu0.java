package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class hu0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, cu0 cu0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j2));
            str = rgc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j2));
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
        int M = gl.M(28.0f);
        int M2 = gl.M(28.0f);
        int i4 = etb.Ti;
        ShapeDrawable c0 = etb.c0(M, M2, etb.w0(null, i4, false));
        ytb M3 = cub.M(i4);
        frameLayout2.setBackground(c0);
        cub.j(frameLayout2, c0, M3, null, null);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setRoundRadius(gl.M(28.0f));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(user);
        ne0Var.g(user, bc0Var);
        frameLayout2.addView(ne0Var, vxe.e(28, 28, 51));
        ne0 ne0Var2 = new ne0(activity);
        ne0Var2.setEmojiColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.z9, false), PorterDuff.Mode.SRC_IN));
        ne0Var2.setAnimatedEmojiDrawable(vl.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(ne0Var2, vxe.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        era eraVar = new era(activity);
        cub.W(eraVar, etb.j5, null);
        eraVar.setTextSize(13);
        eraVar.setEllipsizeByGradient(true);
        eraVar.l(str, false);
        eraVar.setWidthWrapContent(true);
        frameLayout2.addView(eraVar, vxe.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, vxe.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ue6.M0(2131752970, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752971;
        } else {
            i2 = 2131752972;
        }
        hdVar.U = ue6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131746038, null), new fu0(zArr, i, j, j2, cu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
