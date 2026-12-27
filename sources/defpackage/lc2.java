package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class lc2 extends pja {
    public boolean i2;
    public final nc2 j2;

    public lc2(nc2 nc2Var, nc2 nc2Var2, Activity activity, krd krdVar, int i) {
        super(nc2Var2, activity, false, null, 6, false, krdVar, 16, i);
        this.j2 = nc2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        nc2 nc2Var = this.j2;
        int i = nc2Var.R;
        ArrayList arrayList = nc2Var.M;
        LinkedHashMap linkedHashMap = nc2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            ao aoVar = (ao) linkedHashMap.remove(l);
            aoVar.setRemoved(new v02(this, aoVar, (byte) 24));
            nc2Var.k0(aoVar);
            nc2Var.b.w(l, true);
            nc2Var.m0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            x51.b0(nc2Var).t(qo6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = nc2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                ao e = mm9.e(document, l, nc2Var.h.getFontMetricsInt());
                e.cacheType = pn.f();
                e.setAdded();
                arrayList.add(x0h.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                nc2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                nc2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                nc2Var.b.w(l, true);
                nc2Var.m0(true);
                nc2Var.k0(e);
            } catch (Exception e2) {
                mk4.g(e2, true);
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
