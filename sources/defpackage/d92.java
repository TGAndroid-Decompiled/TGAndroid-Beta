package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
public final class d92 extends q5a {
    public boolean i2;
    public final f92 j2;

    public d92(f92 f92Var, f92 f92Var2, Activity activity, wue wueVar, int i) {
        super(f92Var2, activity, false, null, 6, false, wueVar, 16, i);
        this.j2 = f92Var;
        this.i2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        f92 f92Var = this.j2;
        int i = f92Var.R;
        ArrayList arrayList = f92Var.M;
        LinkedHashMap linkedHashMap = f92Var.L;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            pn pnVar = (pn) linkedHashMap.remove(l);
            pnVar.setRemoved(new ay1(this, pnVar, (byte) 24));
            f92Var.j0(pnVar);
            f92Var.b.w(l, true);
            f92Var.l0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            j41.b0(f92Var).t(rf6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = f92Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                pn e = s99.e(document, l, f92Var.h.getFontMetricsInt());
                e.cacheType = en.f();
                e.setAdded();
                arrayList.add(o3i.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                f92Var.h.getText().insert(editTextSelectionEnd, spannableString);
                f92Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                f92Var.b.w(l, true);
                f92Var.l0(true);
                f92Var.j0(e);
            } catch (Exception e2) {
                qe4.g(e2, true);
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
