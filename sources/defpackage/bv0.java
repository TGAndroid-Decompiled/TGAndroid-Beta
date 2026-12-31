package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class bv0 {
    public static void a(Activity activity, int i, long j, long j2, bnb bnbVar, wu0 wu0Var) {
        String str;
        s8d s8dVar;
        int i2;
        int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i3 >= 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j2));
            str = iif.l(b2);
            s8dVar = b2;
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                s8dVar = O0;
            } else {
                str = O0.title;
                s8dVar = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(28.0f);
        int M2 = pm.M(28.0f);
        int i4 = ave.Li;
        ShapeDrawable a0 = ave.a0(M, M2, ave.v0(null, i4, false));
        xve M3 = bwe.M(i4);
        frameLayout2.setBackground(a0);
        bwe.j(frameLayout2, a0, M3, null, null);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(28.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(s8dVar);
        wf0Var.g(s8dVar, nd0Var);
        frameLayout2.addView(wf0Var, g2i.e(28, 28, 51));
        wf0 wf0Var2 = new wf0(activity);
        wf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.t9, false), PorterDuff.Mode.SRC_IN));
        wf0Var2.setAnimatedEmojiDrawable(en.m(i, bnbVar.icon, null, 3));
        frameLayout2.addView(wf0Var2, g2i.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        bwe.W(kpaVar, ave.d5, null);
        kpaVar.setTextSize(13);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.l(str, false);
        kpaVar.setWidthWrapContent(true);
        frameLayout2.addView(kpaVar, g2i.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, g2i.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = rf6.M0(2131752940, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        if (i3 >= 0) {
            i2 = 2131752941;
        } else {
            i2 = 2131752942;
        }
        bfVar.X = rf6.M0(i2, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131745852, null), new zu0(zArr, i, j, j2, wu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
