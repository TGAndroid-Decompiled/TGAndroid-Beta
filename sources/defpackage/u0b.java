package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class u0b extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, t0b t0bVar) {
        gic M = gic.M(u0b.class);
        M.v = 1;
        M.A = i;
        M.H = t0bVar;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        String str;
        v0b v0bVar = (v0b) view;
        t0b t0bVar = (t0b) gicVar.H;
        int i = gicVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        v0bVar.s = z2;
        mf0 mf0Var = v0bVar.d;
        TextView textView = v0bVar.e;
        g35 g35Var = v0bVar.c;
        v0bVar.w = t0bVar;
        if (i == 0) {
            g35Var.e(null);
            g35Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = t0bVar.c;
            textView.setText(stargiftattributemodel.name);
            v0bVar.b(80, gicVar.H, stargiftattributemodel.document, true);
            mf0Var.setColorFilter(null);
            g35Var.B = cyb.xi;
            str = s4b.v1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = t0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = t0bVar.b;
            g35Var.e(stargiftattributebackdrop);
            g35Var.f(stargiftattributepattern);
            g35Var.B = cyb.X5;
            textView.setText(stargiftattributebackdrop.name);
            v0bVar.b(48, gicVar.H, stargiftattributepattern.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(hp2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = s4b.v1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = t0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = t0bVar.b;
            g35Var.e(stargiftattributebackdrop2);
            g35Var.f(stargiftattributepattern2);
            g35Var.B = cyb.X5;
            textView.setText(stargiftattributepattern2.name);
            v0bVar.b(64, gicVar.H, stargiftattributepattern2.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = s4b.v1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            ezb.X(textView, cyb.d5, v0bVar.a);
        } else {
            ezb.q(textView);
            textView.setTextColor(-1);
        }
        v0bVar.f.setText(str);
        v0bVar.h = numArr[0];
        v0bVar.a();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new v0b(context, yxbVar);
    }
}
