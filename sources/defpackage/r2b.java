package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class r2b extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, q2b q2bVar) {
        ykc M = ykc.M(r2b.class);
        M.v = 1;
        M.A = i;
        M.H = q2bVar;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        String str;
        s2b s2bVar = (s2b) view;
        q2b q2bVar = (q2b) ykcVar.H;
        int i = ykcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        s2bVar.s = z2;
        mf0 mf0Var = s2bVar.d;
        TextView textView = s2bVar.e;
        r35 r35Var = s2bVar.c;
        s2bVar.w = q2bVar;
        if (i == 0) {
            r35Var.d(null);
            r35Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = q2bVar.c;
            textView.setText(stargiftattributemodel.name);
            s2bVar.b(80, ykcVar.H, stargiftattributemodel.document, true);
            mf0Var.setColorFilter(null);
            r35Var.A = p0c.xi;
            str = o6b.y1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = q2bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = q2bVar.b;
            r35Var.d(stargiftattributebackdrop);
            r35Var.e(stargiftattributepattern);
            r35Var.A = p0c.X5;
            textView.setText(stargiftattributebackdrop.name);
            s2bVar.b(48, ykcVar.H, stargiftattributepattern.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(fp2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = o6b.y1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = q2bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = q2bVar.b;
            r35Var.d(stargiftattributebackdrop2);
            r35Var.e(stargiftattributepattern2);
            r35Var.A = p0c.X5;
            textView.setText(stargiftattributepattern2.name);
            s2bVar.b(64, ykcVar.H, stargiftattributepattern2.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = o6b.y1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            r1c.X(textView, p0c.d5, s2bVar.a);
        } else {
            r1c.q(textView);
            textView.setTextColor(-1);
        }
        s2bVar.f.setText(str);
        s2bVar.h = numArr[0];
        s2bVar.a();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new s2b(context, k0cVar);
    }
}
