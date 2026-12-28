package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ja2 extends v9a {
    public boolean i2;
    public final la2 j2;

    public ja2(la2 la2Var, la2 la2Var2, Activity activity, wie wieVar, int i) {
        super(la2Var2, activity, false, null, 6, false, wieVar, 16, i);
        this.j2 = la2Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        la2 la2Var = this.j2;
        int i = la2Var.R;
        ArrayList arrayList = la2Var.M;
        LinkedHashMap linkedHashMap = la2Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            nn nnVar = (nn) linkedHashMap.remove(l);
            nnVar.setRemoved(new az1(this, nnVar, (byte) 24));
            la2Var.k0(nnVar);
            la2Var.b.w(l, true);
            la2Var.m0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            u41.b0(la2Var).t(ki6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = la2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                nn e = ld9.e(document, l, la2Var.h.getFontMetricsInt());
                e.cacheType = cn.f();
                e.setAdded();
                arrayList.add(trh.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                la2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                la2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                la2Var.b.w(l, true);
                la2Var.m0(true);
                la2Var.k0(e);
            } catch (Exception e2) {
                tg4.g(e2, true);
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
