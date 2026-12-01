package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class bwa extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, awa awaVar) {
        fdc L = fdc.L(bwa.class);
        L.v = 1;
        L.A = i;
        L.H = awaVar;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        String str;
        cwa cwaVar = (cwa) view;
        awa awaVar = (awa) fdcVar.H;
        int i = fdcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cwaVar.s = z2;
        ne0 ne0Var = cwaVar.d;
        TextView textView = cwaVar.e;
        e05 e05Var = cwaVar.c;
        cwaVar.w = awaVar;
        if (i == 0) {
            e05Var.d(null);
            e05Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = awaVar.c;
            textView.setText(stargiftattributemodel.name);
            cwaVar.b(80, fdcVar.H, stargiftattributemodel.document, true);
            ne0Var.setColorFilter(null);
            e05Var.z = ctb.Fi;
            str = wza.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = awaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = awaVar.b;
            e05Var.d(stargiftattributebackdrop);
            e05Var.e(stargiftattributepattern);
            e05Var.z = ctb.d6;
            textView.setText(stargiftattributebackdrop.name);
            cwaVar.b(48, fdcVar.H, stargiftattributepattern.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(yn2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = wza.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = awaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = awaVar.b;
            e05Var.d(stargiftattributebackdrop2);
            e05Var.e(stargiftattributepattern2);
            e05Var.z = ctb.d6;
            textView.setText(stargiftattributepattern2.name);
            cwaVar.b(64, fdcVar.H, stargiftattributepattern2.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = wza.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            aub.X(textView, ctb.j5, cwaVar.a);
        } else {
            aub.q(textView);
            textView.setTextColor(-1);
        }
        cwaVar.f.setText(str);
        cwaVar.h = numArr[0];
        cwaVar.a();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new cwa(context, ysbVar);
    }
}
