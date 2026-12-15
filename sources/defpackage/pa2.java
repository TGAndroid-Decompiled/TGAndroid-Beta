package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pa2 extends naa {
    public boolean f2;
    public final ra2 g2;

    public pa2(ra2 ra2Var, ra2 ra2Var2, Activity activity, ayb aybVar, int i) {
        super(ra2Var2, activity, false, null, 6, false, aybVar, 16, i);
        this.g2 = ra2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ra2 ra2Var = this.g2;
        int i = ra2Var.O;
        ArrayList arrayList = ra2Var.J;
        LinkedHashMap linkedHashMap = ra2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            bn bnVar = (bn) linkedHashMap.remove(l);
            bnVar.setRemoved(new kz1(this, bnVar, (byte) 22));
            ra2Var.d0(bnVar);
            ra2Var.b.x(l, true);
            ra2Var.f0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            m41.b0(ra2Var).t(ii6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = ra2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                bn e = be9.e(document, l, ra2Var.h.getFontMetricsInt());
                e.cacheType = qm.f();
                e.setAdded();
                arrayList.add(o4f.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                ra2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                ra2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                ra2Var.b.x(l, true);
                ra2Var.f0(true);
                ra2Var.d0(e);
            } catch (Exception e2) {
                cg4.g(e2, true);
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
