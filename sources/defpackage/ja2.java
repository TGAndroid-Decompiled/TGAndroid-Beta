package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ja2 implements glc {
    public final byte a;
    public final qa2 b;

    public ja2(qa2 qa2Var, byte b) {
        this.a = b;
        this.b = qa2Var;
    }

    @Override
    public final void a(Object obj) {
        bn[] bnVarArr;
        ktb ktbVar;
        long j;
        byte b = this.a;
        qa2 qa2Var = this.b;
        switch (b) {
            case 0:
                qa2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!qa2Var.I.keySet().equals(qa2Var.K.keySet())) {
                    qa2Var.e0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                ia2 ia2Var = qa2Var.b0;
                if (!qa2Var.g0()) {
                    int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qa2Var.h.getText());
                    for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                        if (spannableStringBuilder.getSpanEnd(bnVar) == editTextSelectionEnd) {
                            qa2Var.I.remove(Long.valueOf(bnVar.documentId));
                            qa2Var.J.remove(Long.valueOf(bnVar.documentId));
                            qa2Var.b.A(Long.valueOf(bnVar.documentId));
                            if (bnVar.documentId == -1 && (ktbVar = qa2Var.r) != null) {
                                ktbVar.setChecked(false);
                                qa2Var.h.setMaxLength(qa2Var.O);
                            }
                            if (bool.booleanValue()) {
                                qa2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                bm.r(ia2Var);
                                bm.g3(ia2Var, 350L);
                                return;
                            }
                            bnVar.setRemoved(new cl7(qa2Var, bnVar, editTextSelectionEnd, (byte) 17));
                            qa2Var.c0(bnVar);
                            qa2Var.e0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!qa2Var.isFinishing()) {
                    qa2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        qa2Var.finishFragment();
                        return;
                    }
                    kz1 kz1Var = new kz1(qa2Var, tL_error, (byte) 23);
                    if (qa2Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    bm.g3(kz1Var, j);
                    return;
                }
                return;
            default:
                qa2Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
