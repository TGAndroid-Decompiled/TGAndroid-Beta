package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class sb2 extends iia {
    public boolean i2;
    public final ub2 j2;

    public sb2(ub2 ub2Var, ub2 ub2Var2, Activity activity, f6c f6cVar, int i) {
        super(ub2Var2, activity, false, null, 6, false, f6cVar, 16, i);
        this.j2 = ub2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ub2 ub2Var = this.j2;
        int i = ub2Var.R;
        ArrayList arrayList = ub2Var.M;
        LinkedHashMap linkedHashMap = ub2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            cn cnVar = (cn) linkedHashMap.remove(l);
            cnVar.setRemoved(new e02(this, cnVar, (byte) 23));
            ub2Var.j0(cnVar);
            ub2Var.b.w(l, true);
            ub2Var.l0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            d51.b0(ub2Var).t(on6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = ub2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                cn e = yk9.e(document, l, ub2Var.h.getFontMetricsInt());
                e.cacheType = rm.f();
                e.setAdded();
                arrayList.add(dff.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                ub2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                ub2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                ub2Var.b.w(l, true);
                ub2Var.l0(true);
                ub2Var.j0(e);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
