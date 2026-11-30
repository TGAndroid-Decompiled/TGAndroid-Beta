package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class pta extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, ota otaVar) {
        tac K = tac.K(pta.class);
        K.v = 1;
        K.A = i;
        K.H = otaVar;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        String str;
        qta qtaVar = (qta) view;
        ota otaVar = (ota) tacVar.H;
        int i = tacVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qtaVar.s = z2;
        de0 de0Var = qtaVar.d;
        TextView textView = qtaVar.e;
        my4 my4Var = qtaVar.c;
        qtaVar.w = otaVar;
        if (i == 0) {
            my4Var.d(null);
            my4Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = otaVar.c;
            textView.setText(stargiftattributemodel.name);
            qtaVar.b(80, tacVar.H, stargiftattributemodel.document, true);
            de0Var.setColorFilter(null);
            my4Var.z = pqb.Fi;
            str = kxa.A1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = otaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = otaVar.b;
            my4Var.d(stargiftattributebackdrop);
            my4Var.e(stargiftattributepattern);
            my4Var.z = pqb.d6;
            textView.setText(stargiftattributebackdrop.name);
            qtaVar.b(48, tacVar.H, stargiftattributepattern.document, false);
            de0Var.setColorFilter(new PorterDuffColorFilter(en2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = kxa.A1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = otaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = otaVar.b;
            my4Var.d(stargiftattributebackdrop2);
            my4Var.e(stargiftattributepattern2);
            my4Var.z = pqb.d6;
            textView.setText(stargiftattributepattern2.name);
            qtaVar.b(64, tacVar.H, stargiftattributepattern2.document, false);
            de0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = kxa.A1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            nrb.X(textView, pqb.j5, qtaVar.a);
        } else {
            nrb.q(textView);
            textView.setTextColor(-1);
        }
        qtaVar.f.setText(str);
        qtaVar.h = numArr[0];
        qtaVar.a();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new qta(context, kqbVar);
    }
}
