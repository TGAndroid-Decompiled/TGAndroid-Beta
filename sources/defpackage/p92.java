package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class p92 implements rfc {
    public final byte a;
    public final w92 b;

    public p92(w92 w92Var, byte b) {
        this.a = b;
        this.b = w92Var;
    }

    @Override
    public final void a(Object obj) {
        hn[] hnVarArr;
        xnb xnbVar;
        long j;
        byte b = this.a;
        w92 w92Var = this.b;
        switch (b) {
            case 0:
                w92Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!w92Var.I.keySet().equals(w92Var.K.keySet())) {
                    w92Var.e0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                o92 o92Var = w92Var.b0;
                if (!w92Var.g0()) {
                    int editTextSelectionEnd = w92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w92Var.h.getText());
                    for (hn hnVar : (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class)) {
                        if (spannableStringBuilder.getSpanEnd(hnVar) == editTextSelectionEnd) {
                            w92Var.I.remove(Long.valueOf(hnVar.documentId));
                            w92Var.J.remove(Long.valueOf(hnVar.documentId));
                            w92Var.b.A(Long.valueOf(hnVar.documentId));
                            if (hnVar.documentId == -1 && (xnbVar = w92Var.r) != null) {
                                xnbVar.setChecked(false);
                                w92Var.h.setMaxLength(w92Var.O);
                            }
                            if (bool.booleanValue()) {
                                w92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                hm.r(o92Var);
                                hm.d3(o92Var, 350L);
                                return;
                            }
                            hnVar.setRemoved(new eh7(w92Var, hnVar, editTextSelectionEnd, (byte) 17));
                            w92Var.c0(hnVar);
                            w92Var.e0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!w92Var.isFinishing()) {
                    w92Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        w92Var.finishFragment();
                        return;
                    }
                    zy1 zy1Var = new zy1(w92Var, tL_error, (byte) 24);
                    if (w92Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    hm.d3(zy1Var, j);
                    return;
                }
                return;
            default:
                w92Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
