package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class oa2 extends m9a {
    public boolean f2;
    public final qa2 g2;

    public oa2(qa2 qa2Var, qa2 qa2Var2, Activity activity, iwb iwbVar, int i) {
        super(qa2Var2, activity, false, null, 6, false, iwbVar, 16, i);
        this.g2 = qa2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        qa2 qa2Var = this.g2;
        int i = qa2Var.O;
        ArrayList arrayList = qa2Var.J;
        LinkedHashMap linkedHashMap = qa2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            bn bnVar = (bn) linkedHashMap.remove(l);
            bnVar.setRemoved(new kz1(this, bnVar, (byte) 24));
            qa2Var.c0(bnVar);
            qa2Var.b.x(l, true);
            qa2Var.e0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            m41.b0(qa2Var).t(kh6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                bn e = ed9.e(document, l, qa2Var.h.getFontMetricsInt());
                e.cacheType = qm.f();
                e.setAdded();
                arrayList.add(r2f.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                qa2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                qa2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                qa2Var.b.x(l, true);
                qa2Var.e0(true);
                qa2Var.c0(e);
            } catch (Exception e2) {
                mf4.g(e2, true);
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
