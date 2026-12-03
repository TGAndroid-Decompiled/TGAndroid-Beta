package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fa2 extends x6a {
    public boolean f2;
    public final ha2 g2;

    public fa2(ha2 ha2Var, ha2 ha2Var2, Activity activity, rtb rtbVar, int i) {
        super(ha2Var2, activity, false, null, 6, false, rtbVar, 16, i);
        this.g2 = ha2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ha2 ha2Var = this.g2;
        int i = ha2Var.O;
        ArrayList arrayList = ha2Var.J;
        LinkedHashMap linkedHashMap = ha2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            om omVar = (om) linkedHashMap.remove(l);
            omVar.setRemoved(new fz1(this, omVar, (byte) 23));
            ha2Var.c0(omVar);
            ha2Var.b.x(l, true);
            ha2Var.e0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            b41.b0(ha2Var).t(of6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = ha2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                om e = ha9.e(document, l, ha2Var.h.getFontMetricsInt());
                e.cacheType = dm.f();
                e.setAdded();
                arrayList.add(yze.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                ha2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                ha2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                ha2Var.b.x(l, true);
                ha2Var.e0(true);
                ha2Var.c0(e);
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
