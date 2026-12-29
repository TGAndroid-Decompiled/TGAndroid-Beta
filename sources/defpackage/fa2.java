package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class fa2 implements ubf {
    public final byte a;
    public final ma2 b;

    public fa2(ma2 ma2Var, byte b) {
        this.a = b;
        this.b = ma2Var;
    }

    @Override
    public final void a(Object obj) {
        nn[] nnVarArr;
        tie tieVar;
        long j;
        byte b = this.a;
        ma2 ma2Var = this.b;
        switch (b) {
            case 0:
                ma2Var.a0 = (ujd) obj;
                if (!ma2Var.L.keySet().equals(ma2Var.N.keySet())) {
                    ma2Var.m0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                ea2 ea2Var = ma2Var.e0;
                if (!ma2Var.o0()) {
                    int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                    for (nn nnVar : (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class)) {
                        if (spannableStringBuilder.getSpanEnd(nnVar) == editTextSelectionEnd) {
                            ma2Var.L.remove(Long.valueOf(nnVar.documentId));
                            ma2Var.M.remove(Long.valueOf(nnVar.documentId));
                            ma2Var.b.z(Long.valueOf(nnVar.documentId));
                            if (nnVar.documentId == -1 && (tieVar = ma2Var.r) != null) {
                                tieVar.setChecked(false);
                                ma2Var.h.setMaxLength(ma2Var.R);
                            }
                            if (bool.booleanValue()) {
                                ma2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                nm.r(ea2Var);
                                nm.i3(ea2Var, 350L);
                                return;
                            }
                            nnVar.setRemoved(new qm7(ma2Var, nnVar, editTextSelectionEnd, (byte) 17));
                            ma2Var.k0(nnVar);
                            ma2Var.m0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ma2Var.isFinishing()) {
                    ma2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ma2Var.finishFragment();
                        return;
                    }
                    bz1 bz1Var = new bz1(ma2Var, tL_error, (byte) 23);
                    if (ma2Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    nm.i3(bz1Var, j);
                    return;
                }
                return;
            default:
                ma2Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
