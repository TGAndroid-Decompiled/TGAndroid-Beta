package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class q8b extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, p8b p8bVar) {
        zqc M = zqc.M(q8b.class);
        M.v = 1;
        M.A = i;
        M.H = p8bVar;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        String str;
        r8b r8bVar = (r8b) view;
        p8b p8bVar = (p8b) zqcVar.H;
        int i = zqcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        r8bVar.s = z2;
        xf0 xf0Var = r8bVar.d;
        TextView textView = r8bVar.e;
        l75 l75Var = r8bVar.c;
        r8bVar.w = p8bVar;
        if (i == 0) {
            l75Var.e(null);
            l75Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = p8bVar.c;
            textView.setText(stargiftattributemodel.name);
            r8bVar.b(80, zqcVar.H, stargiftattributemodel.document, true);
            xf0Var.setColorFilter(null);
            l75Var.B = j6c.xi;
            str = pcb.w1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = p8bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = p8bVar.b;
            l75Var.e(stargiftattributebackdrop);
            l75Var.f(stargiftattributepattern);
            l75Var.B = j6c.X5;
            textView.setText(stargiftattributebackdrop.name);
            r8bVar.b(48, zqcVar.H, stargiftattributepattern.document, false);
            xf0Var.setColorFilter(new PorterDuffColorFilter(lq2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = pcb.w1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = p8bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = p8bVar.b;
            l75Var.e(stargiftattributebackdrop2);
            l75Var.f(stargiftattributepattern2);
            l75Var.B = j6c.X5;
            textView.setText(stargiftattributepattern2.name);
            r8bVar.b(64, zqcVar.H, stargiftattributepattern2.document, false);
            xf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = pcb.w1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            m7c.X(textView, j6c.d5, r8bVar.a);
        } else {
            m7c.q(textView);
            textView.setTextColor(-1);
        }
        r8bVar.f.setText(str);
        r8bVar.h = numArr[0];
        r8bVar.a();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new r8b(context, f6cVar);
    }
}
