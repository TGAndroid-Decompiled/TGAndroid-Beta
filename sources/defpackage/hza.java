package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class hza extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, gza gzaVar) {
        ggc L = ggc.L(hza.class);
        L.v = 1;
        L.A = i;
        L.H = gzaVar;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        String str;
        iza izaVar = (iza) view;
        gza gzaVar = (gza) ggcVar.H;
        int i = ggcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        izaVar.s = z2;
        lf0 lf0Var = izaVar.d;
        TextView textView = izaVar.e;
        r25 r25Var = izaVar.c;
        izaVar.w = gzaVar;
        if (i == 0) {
            r25Var.e(null);
            r25Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = gzaVar.c;
            textView.setText(stargiftattributemodel.name);
            izaVar.b(80, ggcVar.H, stargiftattributemodel.document, true);
            lf0Var.setColorFilter(null);
            r25Var.B = jwb.Di;
            str = d3b.v1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = gzaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = gzaVar.b;
            r25Var.e(stargiftattributebackdrop);
            r25Var.f(stargiftattributepattern);
            r25Var.B = jwb.d6;
            textView.setText(stargiftattributebackdrop.name);
            izaVar.b(48, ggcVar.H, stargiftattributepattern.document, false);
            lf0Var.setColorFilter(new PorterDuffColorFilter(vo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = d3b.v1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = gzaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = gzaVar.b;
            r25Var.e(stargiftattributebackdrop2);
            r25Var.f(stargiftattributepattern2);
            r25Var.B = jwb.d6;
            textView.setText(stargiftattributepattern2.name);
            izaVar.b(64, ggcVar.H, stargiftattributepattern2.document, false);
            lf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = d3b.v1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            hxb.X(textView, jwb.j5, izaVar.a);
        } else {
            hxb.q(textView);
            textView.setTextColor(-1);
        }
        izaVar.f.setText(str);
        izaVar.h = numArr[0];
        izaVar.a();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new iza(context, ewbVar);
    }
}
