package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class mw0 {
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, hw0 hw0Var) {
        String str;
        TLRPC.User user;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j2));
            str = zfe.l(b2);
            user = b2;
        } else {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                user = O0;
            } else {
                str = O0.title;
                user = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(28.0f);
        int M2 = an.M(28.0f);
        int i4 = ord.Li;
        ShapeDrawable a0 = ord.a0(M, M2, ord.v0(null, i4, false));
        msd M3 = qsd.M(i4);
        frameLayout2.setBackground(a0);
        qsd.j(frameLayout2, a0, M3, null, null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.k(user);
        vg0Var.g(user, je0Var);
        frameLayout2.addView(vg0Var, tzg.e(28, 28, 51));
        vg0 vg0Var2 = new vg0(activity);
        vg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.t9, false), PorterDuff.Mode.SRC_IN));
        vg0Var2.setAnimatedEmojiDrawable(pn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(vg0Var2, tzg.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        qsd.W(i5bVar, ord.d5, null);
        i5bVar.setTextSize(13);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.l(str, false);
        i5bVar.setWidthWrapContent(true);
        frameLayout2.addView(i5bVar, tzg.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, tzg.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = qo6.M0(2131752940, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        if (i3 >= 0) {
            i2 = 2131752941;
        } else {
            i2 = 2131752942;
        }
        dfVar.X = qo6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131745885, null), new kw0(zArr, i, j, j2, hw0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
