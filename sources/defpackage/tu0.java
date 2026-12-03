package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class tu0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, ou0 ou0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j2));
            str = lhc.l(X1);
            user = X1;
        } else {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j2));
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
        int M = ol.M(28.0f);
        int M2 = ol.M(28.0f);
        int i4 = wtb.Ti;
        ShapeDrawable c0 = wtb.c0(M, M2, wtb.w0(null, i4, false));
        qub M3 = uub.M(i4);
        frameLayout2.setBackground(c0);
        uub.j(frameLayout2, c0, M3, null, null);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(28.0f));
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(user);
        af0Var.g(user, oc0Var);
        frameLayout2.addView(af0Var, sye.e(28, 28, 51));
        af0 af0Var2 = new af0(activity);
        af0Var2.setEmojiColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.z9, false), PorterDuff.Mode.SRC_IN));
        af0Var2.setAnimatedEmojiDrawable(dm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(af0Var2, sye.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        tra traVar = new tra(activity);
        uub.W(traVar, wtb.j5, null);
        traVar.setTextSize(13);
        traVar.setEllipsizeByGradient(true);
        traVar.l(str, false);
        traVar.setWidthWrapContent(true);
        frameLayout2.addView(traVar, sye.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, sye.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = of6.M0(2131752970, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        if (i3 >= 0) {
            i2 = 2131752971;
        } else {
            i2 = 2131752972;
        }
        pdVar.U = of6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131746035, null), new ru0(zArr, i, j, j2, ou0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
