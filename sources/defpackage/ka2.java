package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ka2 extends qba {
    public boolean i2;
    public final ma2 j2;

    public ka2(ma2 ma2Var, ma2 ma2Var2, Activity activity, ule uleVar, int i) {
        super(ma2Var2, activity, false, null, 6, false, uleVar, 16, i);
        this.j2 = ma2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ma2 ma2Var = this.j2;
        int i = ma2Var.R;
        ArrayList arrayList = ma2Var.M;
        LinkedHashMap linkedHashMap = ma2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            nn nnVar = (nn) linkedHashMap.remove(l);
            nnVar.setRemoved(new bz1(this, nnVar, (byte) 24));
            ma2Var.k0(nnVar);
            ma2Var.b.w(l, true);
            ma2Var.m0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            v41.b0(ma2Var).t(fj6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                nn e = df9.e(document, l, ma2Var.h.getFontMetricsInt());
                e.cacheType = cn.f();
                e.setAdded();
                arrayList.add(mvh.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                ma2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                ma2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                ma2Var.b.w(l, true);
                ma2Var.m0(true);
                ma2Var.k0(e);
            } catch (Exception e2) {
                ug4.g(e2, true);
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
