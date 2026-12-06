package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class sya extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, rya ryaVar) {
        yfc L = yfc.L(sya.class);
        L.v = 1;
        L.A = i;
        L.H = ryaVar;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        String str;
        tya tyaVar = (tya) view;
        rya ryaVar = (rya) yfcVar.H;
        int i = yfcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        tyaVar.s = z2;
        gf0 gf0Var = tyaVar.d;
        TextView textView = tyaVar.e;
        n15 n15Var = tyaVar.c;
        tyaVar.w = ryaVar;
        if (i == 0) {
            n15Var.e(null);
            n15Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = ryaVar.c;
            textView.setText(stargiftattributemodel.name);
            tyaVar.b(80, yfcVar.H, stargiftattributemodel.document, true);
            gf0Var.setColorFilter(null);
            n15Var.B = svb.Di;
            str = m2b.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = ryaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = ryaVar.b;
            n15Var.e(stargiftattributebackdrop);
            n15Var.f(stargiftattributepattern);
            n15Var.B = svb.d6;
            textView.setText(stargiftattributebackdrop.name);
            tyaVar.b(48, yfcVar.H, stargiftattributepattern.document, false);
            gf0Var.setColorFilter(new PorterDuffColorFilter(qo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = m2b.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = ryaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = ryaVar.b;
            n15Var.e(stargiftattributebackdrop2);
            n15Var.f(stargiftattributepattern2);
            n15Var.B = svb.d6;
            textView.setText(stargiftattributepattern2.name);
            tyaVar.b(64, yfcVar.H, stargiftattributepattern2.document, false);
            gf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = m2b.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            qwb.X(textView, svb.j5, tyaVar.a);
        } else {
            qwb.q(textView);
            textView.setTextColor(-1);
        }
        tyaVar.f.setText(str);
        tyaVar.h = numArr[0];
        tyaVar.a();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new tya(context, nvbVar);
    }
}
