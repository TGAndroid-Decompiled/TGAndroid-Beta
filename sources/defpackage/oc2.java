package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class oc2 implements kyc {
    public final byte a;
    public final vc2 b;

    public oc2(vc2 vc2Var, byte b) {
        this.a = b;
        this.b = vc2Var;
    }

    @Override
    public final void a(Object obj) {
        co[] coVarArr;
        g5c g5cVar;
        long j;
        byte b = this.a;
        vc2 vc2Var = this.b;
        switch (b) {
            case 0:
                vc2Var.a0 = (TL_stories.TL_premium_boostsStatus) obj;
                if (!vc2Var.L.keySet().equals(vc2Var.N.keySet())) {
                    vc2Var.l0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                nc2 nc2Var = vc2Var.e0;
                if (!vc2Var.n0()) {
                    int editTextSelectionEnd = vc2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vc2Var.h.getText());
                    for (co coVar : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                        if (spannableStringBuilder.getSpanEnd(coVar) == editTextSelectionEnd) {
                            vc2Var.L.remove(Long.valueOf(coVar.documentId));
                            vc2Var.M.remove(Long.valueOf(coVar.documentId));
                            vc2Var.b.z(Long.valueOf(coVar.documentId));
                            if (coVar.documentId == -1 && (g5cVar = vc2Var.r) != null) {
                                g5cVar.setChecked(false);
                                vc2Var.h.setMaxLength(vc2Var.R);
                            }
                            if (bool.booleanValue()) {
                                vc2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                cn.r(nc2Var);
                                cn.h3(nc2Var, 350L);
                                return;
                            }
                            coVar.setRemoved(new us7(vc2Var, coVar, editTextSelectionEnd, (byte) 17));
                            vc2Var.j0(coVar);
                            vc2Var.l0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!vc2Var.isFinishing()) {
                    vc2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        vc2Var.finishFragment();
                        return;
                    }
                    c12 c12Var = new c12(vc2Var, tL_error, (byte) 23);
                    if (vc2Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    cn.h3(c12Var, j);
                    return;
                }
                return;
            default:
                vc2Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
