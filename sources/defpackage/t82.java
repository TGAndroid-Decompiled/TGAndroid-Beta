package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class t82 implements ngc {
    public final byte a;
    public final a92 b;

    public t82(a92 a92Var, byte b) {
        this.a = b;
        this.b = a92Var;
    }

    @Override
    public final void a(Object obj) {
        hm[] hmVarArr;
        tob tobVar;
        long j;
        byte b = this.a;
        a92 a92Var = this.b;
        switch (b) {
            case 0:
                a92Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!a92Var.I.keySet().equals(a92Var.K.keySet())) {
                    a92Var.d0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                s82 s82Var = a92Var.b0;
                if (!a92Var.f0()) {
                    int editTextSelectionEnd = a92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a92Var.h.getText());
                    for (hm hmVar : (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class)) {
                        if (spannableStringBuilder.getSpanEnd(hmVar) == editTextSelectionEnd) {
                            a92Var.I.remove(Long.valueOf(hmVar.documentId));
                            a92Var.J.remove(Long.valueOf(hmVar.documentId));
                            a92Var.b.A(Long.valueOf(hmVar.documentId));
                            if (hmVar.documentId == -1 && (tobVar = a92Var.r) != null) {
                                tobVar.setChecked(false);
                                a92Var.h.setMaxLength(a92Var.O);
                            }
                            if (bool.booleanValue()) {
                                a92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                hl.r(s82Var);
                                hl.e3(s82Var, 350L);
                                return;
                            }
                            hmVar.setRemoved(new lh7(a92Var, hmVar, editTextSelectionEnd, (byte) 17));
                            a92Var.b0(hmVar);
                            a92Var.d0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!a92Var.isFinishing()) {
                    a92Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        a92Var.finishFragment();
                        return;
                    }
                    gy1 gy1Var = new gy1(a92Var, tL_error, (byte) 23);
                    if (a92Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    hl.e3(gy1Var, j);
                    return;
                }
                return;
            default:
                a92Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
