package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class tc2 extends xja {
    public boolean i2;
    public final vc2 j2;

    public tc2(vc2 vc2Var, vc2 vc2Var2, Activity activity, h8c h8cVar, int i) {
        super(vc2Var2, activity, false, null, 6, false, h8cVar, 16, i);
        this.j2 = vc2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        vc2 vc2Var = this.j2;
        int i = vc2Var.R;
        ArrayList arrayList = vc2Var.M;
        LinkedHashMap linkedHashMap = vc2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            co coVar = (co) linkedHashMap.remove(l);
            coVar.setRemoved(new c12(this, coVar, (byte) 24));
            vc2Var.j0(coVar);
            vc2Var.b.w(l, true);
            vc2Var.l0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            d61.b0(vc2Var).t(xo6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = vc2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                co e = sm9.e(document, l, vc2Var.h.getFontMetricsInt());
                e.cacheType = rn.f();
                e.setAdded();
                arrayList.add(qhf.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                vc2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                vc2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                vc2Var.b.w(l, true);
                vc2Var.l0(true);
                vc2Var.j0(e);
            } catch (Exception e2) {
                tk4.g(e2, true);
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
