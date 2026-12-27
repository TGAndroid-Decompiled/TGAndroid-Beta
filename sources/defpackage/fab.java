package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class fab extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(int i, eab eabVar) {
        lce M = lce.M(fab.class);
        M.v = 1;
        M.A = i;
        M.H = eabVar;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        String str;
        gab gabVar = (gab) view;
        eab eabVar = (eab) lceVar.H;
        int i = lceVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        gabVar.s = z2;
        vg0 vg0Var = gabVar.d;
        TextView textView = gabVar.e;
        o85 o85Var = gabVar.c;
        gabVar.w = eabVar;
        if (i == 0) {
            o85Var.d(null);
            o85Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = eabVar.c;
            textView.setText(stargiftattributemodel.name);
            gabVar.b(80, lceVar.H, stargiftattributemodel.document, true);
            vg0Var.setColorFilter(null);
            o85Var.A = ord.xi;
            str = geb.y1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = eabVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = eabVar.b;
            o85Var.d(stargiftattributebackdrop);
            o85Var.e(stargiftattributepattern);
            o85Var.A = ord.X5;
            textView.setText(stargiftattributebackdrop.name);
            gabVar.b(48, lceVar.H, stargiftattributepattern.document, false);
            vg0Var.setColorFilter(new PorterDuffColorFilter(gr2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = geb.y1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = eabVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = eabVar.b;
            o85Var.d(stargiftattributebackdrop2);
            o85Var.e(stargiftattributepattern2);
            o85Var.A = ord.X5;
            textView.setText(stargiftattributepattern2.name);
            gabVar.b(64, lceVar.H, stargiftattributepattern2.document, false);
            vg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = geb.y1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            qsd.X(textView, ord.d5, gabVar.a);
        } else {
            qsd.q(textView);
            textView.setTextColor(-1);
        }
        gabVar.f.setText(str);
        gabVar.h = numArr[0];
        gabVar.a();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gab(context, krdVar);
    }
}
