package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ha2 implements xkc {
    public final byte a;
    public final oa2 b;

    public ha2(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override
    public final void a(Object obj) {
        an[] anVarArr;
        ftb ftbVar;
        long j;
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!oa2Var.I.keySet().equals(oa2Var.K.keySet())) {
                    oa2Var.f0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                ga2 ga2Var = oa2Var.b0;
                if (!oa2Var.h0()) {
                    int editTextSelectionEnd = oa2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oa2Var.h.getText());
                    for (an anVar : (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class)) {
                        if (spannableStringBuilder.getSpanEnd(anVar) == editTextSelectionEnd) {
                            oa2Var.I.remove(Long.valueOf(anVar.documentId));
                            oa2Var.J.remove(Long.valueOf(anVar.documentId));
                            oa2Var.b.A(Long.valueOf(anVar.documentId));
                            if (anVar.documentId == -1 && (ftbVar = oa2Var.r) != null) {
                                ftbVar.setChecked(false);
                                oa2Var.h.setMaxLength(oa2Var.O);
                            }
                            if (bool.booleanValue()) {
                                oa2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                am.r(ga2Var);
                                am.g3(ga2Var, 350L);
                                return;
                            }
                            anVar.setRemoved(new pk7(oa2Var, anVar, editTextSelectionEnd, (byte) 17));
                            oa2Var.d0(anVar);
                            oa2Var.f0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!oa2Var.isFinishing()) {
                    oa2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        oa2Var.finishFragment();
                        return;
                    }
                    gz1 gz1Var = new gz1(oa2Var, tL_error, (byte) 23);
                    if (oa2Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    am.g3(gz1Var, j);
                    return;
                }
                return;
            default:
                oa2Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
