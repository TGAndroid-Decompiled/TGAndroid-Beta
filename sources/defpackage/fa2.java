package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class fa2 implements mkc {
    public final byte a;
    public final ma2 b;

    public fa2(ma2 ma2Var, byte b) {
        this.a = b;
        this.b = ma2Var;
    }

    @Override
    public final void a(Object obj) {
        um[] umVarArr;
        osb osbVar;
        long j;
        byte b = this.a;
        ma2 ma2Var = this.b;
        switch (b) {
            case 0:
                ma2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ma2Var.I.keySet().equals(ma2Var.K.keySet())) {
                    ma2Var.e0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                ea2 ea2Var = ma2Var.b0;
                if (!ma2Var.g0()) {
                    int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                    for (um umVar : (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class)) {
                        if (spannableStringBuilder.getSpanEnd(umVar) == editTextSelectionEnd) {
                            ma2Var.I.remove(Long.valueOf(umVar.documentId));
                            ma2Var.J.remove(Long.valueOf(umVar.documentId));
                            ma2Var.b.A(Long.valueOf(umVar.documentId));
                            if (umVar.documentId == -1 && (osbVar = ma2Var.r) != null) {
                                osbVar.setChecked(false);
                                ma2Var.h.setMaxLength(ma2Var.O);
                            }
                            if (bool.booleanValue()) {
                                ma2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                ul.r(ea2Var);
                                ul.f3(ea2Var, 350L);
                                return;
                            }
                            umVar.setRemoved(new wj7(ma2Var, umVar, editTextSelectionEnd, (byte) 17));
                            ma2Var.c0(umVar);
                            ma2Var.e0(false);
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
                    kz1 kz1Var = new kz1(ma2Var, tL_error, (byte) 22);
                    if (ma2Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    ul.f3(kz1Var, j);
                    return;
                }
                return;
            default:
                ma2Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
