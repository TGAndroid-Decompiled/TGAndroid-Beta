package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class aa2 implements fkc {
    public final byte a;
    public final ha2 b;

    public aa2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override
    public final void a(Object obj) {
        pm[] pmVarArr;
        hsb hsbVar;
        long j;
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ha2Var.I.keySet().equals(ha2Var.K.keySet())) {
                    ha2Var.e0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                z92 z92Var = ha2Var.b0;
                if (!ha2Var.g0()) {
                    int editTextSelectionEnd = ha2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ha2Var.h.getText());
                    for (pm pmVar : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                        if (spannableStringBuilder.getSpanEnd(pmVar) == editTextSelectionEnd) {
                            ha2Var.I.remove(Long.valueOf(pmVar.documentId));
                            ha2Var.J.remove(Long.valueOf(pmVar.documentId));
                            ha2Var.b.A(Long.valueOf(pmVar.documentId));
                            if (pmVar.documentId == -1 && (hsbVar = ha2Var.r) != null) {
                                hsbVar.setChecked(false);
                                ha2Var.h.setMaxLength(ha2Var.O);
                            }
                            if (bool.booleanValue()) {
                                ha2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                pl.r(z92Var);
                                pl.f3(z92Var, 350L);
                                return;
                            }
                            pmVar.setRemoved(new qj7(ha2Var, pmVar, editTextSelectionEnd, (byte) 17));
                            ha2Var.c0(pmVar);
                            ha2Var.e0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ha2Var.isFinishing()) {
                    ha2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ha2Var.finishFragment();
                        return;
                    }
                    fz1 fz1Var = new fz1(ha2Var, tL_error, (byte) 22);
                    if (ha2Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    pl.f3(fz1Var, j);
                    return;
                }
                return;
            default:
                ha2Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
