package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class mab extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, lab labVar) {
        htc M = htc.M(mab.class);
        M.v = 1;
        M.A = i;
        M.H = labVar;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        String str;
        nab nabVar = (nab) view;
        lab labVar = (lab) htcVar.H;
        int i = htcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nabVar.s = z2;
        yg0 yg0Var = nabVar.d;
        TextView textView = nabVar.e;
        t85 t85Var = nabVar.c;
        nabVar.w = labVar;
        if (i == 0) {
            t85Var.d(null);
            t85Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = labVar.c;
            textView.setText(stargiftattributemodel.name);
            nabVar.b(80, htcVar.H, stargiftattributemodel.document, true);
            yg0Var.setColorFilter(null);
            t85Var.A = l8c.xi;
            str = meb.y1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = labVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = labVar.b;
            t85Var.d(stargiftattributebackdrop);
            t85Var.e(stargiftattributepattern);
            t85Var.A = l8c.X5;
            textView.setText(stargiftattributebackdrop.name);
            nabVar.b(48, htcVar.H, stargiftattributepattern.document, false);
            yg0Var.setColorFilter(new PorterDuffColorFilter(or2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = meb.y1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = labVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = labVar.b;
            t85Var.d(stargiftattributebackdrop2);
            t85Var.e(stargiftattributepattern2);
            t85Var.A = l8c.X5;
            textView.setText(stargiftattributepattern2.name);
            nabVar.b(64, htcVar.H, stargiftattributepattern2.document, false);
            yg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = meb.y1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            n9c.X(textView, l8c.d5, nabVar.a);
        } else {
            n9c.q(textView);
            textView.setTextColor(-1);
        }
        nabVar.f.setText(str);
        nabVar.h = numArr[0];
        nabVar.a();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new nab(context, h8cVar);
    }
}
