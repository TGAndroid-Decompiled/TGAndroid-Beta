package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ga2 extends y6a {
    public boolean f2;
    public final ia2 g2;

    public ga2(ia2 ia2Var, ia2 ia2Var2, Activity activity, stb stbVar, int i) {
        super(ia2Var2, activity, false, null, 6, false, stbVar, 16, i);
        this.g2 = ia2Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ia2 ia2Var = this.g2;
        int i = ia2Var.O;
        ArrayList arrayList = ia2Var.J;
        LinkedHashMap linkedHashMap = ia2Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            pm pmVar = (pm) linkedHashMap.remove(l);
            pmVar.setRemoved(new gz1(this, pmVar, (byte) 23));
            ia2Var.c0(pmVar);
            ia2Var.b.x(l, true);
            ia2Var.e0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            c41.b0(ia2Var).t(qf6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = ia2Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                pm e = ja9.e(document, l, ia2Var.h.getFontMetricsInt());
                e.cacheType = em.f();
                e.setAdded();
                arrayList.add(yze.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                ia2Var.h.getText().insert(editTextSelectionEnd, spannableString);
                ia2Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                ia2Var.b.x(l, true);
                ia2Var.e0(true);
                ia2Var.c0(e);
            } catch (Exception e2) {
                ve4.g(e2, true);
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
