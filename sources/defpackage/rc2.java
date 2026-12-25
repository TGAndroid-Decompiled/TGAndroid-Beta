package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class rc2 extends xia {
    public boolean i2;
    public final tc2 j2;

    public rc2(tc2 tc2Var, tc2 tc2Var2, Activity activity, z6c z6cVar, int i) {
        super(tc2Var2, activity, false, null, 6, false, z6cVar, 16, i);
        this.j2 = tc2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        tc2 tc2Var = this.j2;
        int i = tc2Var.R;
        ArrayList arrayList = tc2Var.M;
        LinkedHashMap linkedHashMap = tc2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            co coVar = (co) linkedHashMap.remove(l);
            coVar.setRemoved(new a12(this, coVar, (byte) 24));
            tc2Var.j0(coVar);
            tc2Var.b.w(l, true);
            tc2Var.l0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            b61.b0(tc2Var).t(uo6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = tc2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                co e = sl9.e(document, l, tc2Var.h.getFontMetricsInt());
                e.cacheType = rn.f();
                e.setAdded();
                arrayList.add(igf.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                tc2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                tc2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                tc2Var.b.w(l, true);
                tc2Var.l0(true);
                tc2Var.j0(e);
            } catch (Exception e2) {
                rk4.g(e2, true);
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
