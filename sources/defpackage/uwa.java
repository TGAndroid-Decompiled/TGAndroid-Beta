package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class uwa extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, twa twaVar) {
        bec L = bec.L(uwa.class);
        L.v = 1;
        L.A = i;
        L.H = twaVar;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        String str;
        vwa vwaVar = (vwa) view;
        twa twaVar = (twa) becVar.H;
        int i = becVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vwaVar.s = z2;
        af0 af0Var = vwaVar.d;
        TextView textView = vwaVar.e;
        x05 x05Var = vwaVar.c;
        vwaVar.w = twaVar;
        if (i == 0) {
            x05Var.d(null);
            x05Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = twaVar.c;
            textView.setText(stargiftattributemodel.name);
            vwaVar.b(80, becVar.H, stargiftattributemodel.document, true);
            af0Var.setColorFilter(null);
            x05Var.z = wtb.Fi;
            str = p0b.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = twaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = twaVar.b;
            x05Var.d(stargiftattributebackdrop);
            x05Var.e(stargiftattributepattern);
            x05Var.z = wtb.d6;
            textView.setText(stargiftattributebackdrop.name);
            vwaVar.b(48, becVar.H, stargiftattributepattern.document, false);
            af0Var.setColorFilter(new PorterDuffColorFilter(lo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = p0b.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = twaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = twaVar.b;
            x05Var.d(stargiftattributebackdrop2);
            x05Var.e(stargiftattributepattern2);
            x05Var.z = wtb.d6;
            textView.setText(stargiftattributepattern2.name);
            vwaVar.b(64, becVar.H, stargiftattributepattern2.document, false);
            af0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = p0b.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            uub.X(textView, wtb.j5, vwaVar.a);
        } else {
            uub.q(textView);
            textView.setTextColor(-1);
        }
        vwaVar.f.setText(str);
        vwaVar.h = numArr[0];
        vwaVar.a();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new vwa(context, rtbVar);
    }
}
