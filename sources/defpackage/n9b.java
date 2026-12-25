package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class n9b extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(int i, m9b m9bVar) {
        yrc M = yrc.M(n9b.class);
        M.v = 1;
        M.A = i;
        M.H = m9bVar;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        String str;
        o9b o9bVar = (o9b) view;
        m9b m9bVar = (m9b) yrcVar.H;
        int i = yrcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o9bVar.s = z2;
        yg0 yg0Var = o9bVar.d;
        TextView textView = o9bVar.e;
        r85 r85Var = o9bVar.c;
        o9bVar.w = m9bVar;
        if (i == 0) {
            r85Var.d(null);
            r85Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = m9bVar.c;
            textView.setText(stargiftattributemodel.name);
            o9bVar.b(80, yrcVar.H, stargiftattributemodel.document, true);
            yg0Var.setColorFilter(null);
            r85Var.A = d7c.xi;
            str = ndb.y1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = m9bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = m9bVar.b;
            r85Var.d(stargiftattributebackdrop);
            r85Var.e(stargiftattributepattern);
            r85Var.A = d7c.X5;
            textView.setText(stargiftattributebackdrop.name);
            o9bVar.b(48, yrcVar.H, stargiftattributepattern.document, false);
            yg0Var.setColorFilter(new PorterDuffColorFilter(mr2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = ndb.y1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = m9bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = m9bVar.b;
            r85Var.d(stargiftattributebackdrop2);
            r85Var.e(stargiftattributepattern2);
            r85Var.A = d7c.X5;
            textView.setText(stargiftattributepattern2.name);
            o9bVar.b(64, yrcVar.H, stargiftattributepattern2.document, false);
            yg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = ndb.y1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            f8c.X(textView, d7c.d5, o9bVar.a);
        } else {
            f8c.q(textView);
            textView.setTextColor(-1);
        }
        o9bVar.f.setText(str);
        o9bVar.h = numArr[0];
        o9bVar.a();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new o9b(context, z6cVar);
    }
}
