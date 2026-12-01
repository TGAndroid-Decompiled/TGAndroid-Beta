package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class cwa extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, bwa bwaVar) {
        hdc L = hdc.L(cwa.class);
        L.v = 1;
        L.A = i;
        L.H = bwaVar;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        String str;
        dwa dwaVar = (dwa) view;
        bwa bwaVar = (bwa) hdcVar.H;
        int i = hdcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dwaVar.s = z2;
        ne0 ne0Var = dwaVar.d;
        TextView textView = dwaVar.e;
        d05 d05Var = dwaVar.c;
        dwaVar.w = bwaVar;
        if (i == 0) {
            d05Var.d(null);
            d05Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = bwaVar.c;
            textView.setText(stargiftattributemodel.name);
            dwaVar.b(80, hdcVar.H, stargiftattributemodel.document, true);
            ne0Var.setColorFilter(null);
            d05Var.z = etb.Fi;
            str = xza.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = bwaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = bwaVar.b;
            d05Var.d(stargiftattributebackdrop);
            d05Var.e(stargiftattributepattern);
            d05Var.z = etb.d6;
            textView.setText(stargiftattributebackdrop.name);
            dwaVar.b(48, hdcVar.H, stargiftattributepattern.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(yn2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = xza.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = bwaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = bwaVar.b;
            d05Var.d(stargiftattributebackdrop2);
            d05Var.e(stargiftattributepattern2);
            d05Var.z = etb.d6;
            textView.setText(stargiftattributepattern2.name);
            dwaVar.b(64, hdcVar.H, stargiftattributepattern2.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = xza.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            cub.X(textView, etb.j5, dwaVar.a);
        } else {
            cub.q(textView);
            textView.setTextColor(-1);
        }
        dwaVar.f.setText(str);
        dwaVar.h = numArr[0];
        dwaVar.a();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new dwa(context, atbVar);
    }
}
