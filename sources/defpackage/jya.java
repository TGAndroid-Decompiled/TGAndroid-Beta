package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class jya extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, iya iyaVar) {
        rfc L = rfc.L(jya.class);
        L.v = 1;
        L.A = i;
        L.H = iyaVar;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        String str;
        kya kyaVar = (kya) view;
        iya iyaVar = (iya) rfcVar.H;
        int i = rfcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        kyaVar.s = z2;
        bf0 bf0Var = kyaVar.d;
        TextView textView = kyaVar.e;
        h15 h15Var = kyaVar.c;
        kyaVar.w = iyaVar;
        if (i == 0) {
            h15Var.d(null);
            h15Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = iyaVar.c;
            textView.setText(stargiftattributemodel.name);
            kyaVar.b(80, rfcVar.H, stargiftattributemodel.document, true);
            bf0Var.setColorFilter(null);
            h15Var.z = lvb.Fi;
            str = d2b.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = iyaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = iyaVar.b;
            h15Var.d(stargiftattributebackdrop);
            h15Var.e(stargiftattributepattern);
            h15Var.z = lvb.d6;
            textView.setText(stargiftattributebackdrop.name);
            kyaVar.b(48, rfcVar.H, stargiftattributepattern.document, false);
            bf0Var.setColorFilter(new PorterDuffColorFilter(mo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = d2b.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = iyaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = iyaVar.b;
            h15Var.d(stargiftattributebackdrop2);
            h15Var.e(stargiftattributepattern2);
            h15Var.z = lvb.d6;
            textView.setText(stargiftattributepattern2.name);
            kyaVar.b(64, rfcVar.H, stargiftattributepattern2.document, false);
            bf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = d2b.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            jwb.X(textView, lvb.j5, kyaVar.a);
        } else {
            jwb.q(textView);
            textView.setTextColor(-1);
        }
        kyaVar.f.setText(str);
        kyaVar.h = numArr[0];
        kyaVar.a();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new kya(context, hvbVar);
    }
}
