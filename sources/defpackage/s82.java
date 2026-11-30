package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class s82 implements gfc {
    public final byte a;
    public final z82 b;

    public s82(z82 z82Var, byte b) {
        this.a = b;
        this.b = z82Var;
    }

    @Override
    public final void a(Object obj) {
        gm[] gmVarArr;
        lnb lnbVar;
        long j;
        byte b = this.a;
        z82 z82Var = this.b;
        switch (b) {
            case 0:
                z82Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!z82Var.I.keySet().equals(z82Var.K.keySet())) {
                    z82Var.c0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                r82 r82Var = z82Var.b0;
                if (!z82Var.e0()) {
                    int editTextSelectionEnd = z82Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z82Var.h.getText());
                    for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                        if (spannableStringBuilder.getSpanEnd(gmVar) == editTextSelectionEnd) {
                            z82Var.I.remove(Long.valueOf(gmVar.documentId));
                            z82Var.J.remove(Long.valueOf(gmVar.documentId));
                            z82Var.b.A(Long.valueOf(gmVar.documentId));
                            if (gmVar.documentId == -1 && (lnbVar = z82Var.r) != null) {
                                lnbVar.setChecked(false);
                                z82Var.h.setMaxLength(z82Var.O);
                            }
                            if (bool.booleanValue()) {
                                z82Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                gl.r(r82Var);
                                gl.e3(r82Var, 350L);
                                return;
                            }
                            gmVar.setRemoved(new ig7(z82Var, gmVar, editTextSelectionEnd, (byte) 17));
                            z82Var.a0(gmVar);
                            z82Var.c0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!z82Var.isFinishing()) {
                    z82Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        z82Var.finishFragment();
                        return;
                    }
                    gy1 gy1Var = new gy1(z82Var, tL_error, (byte) 23);
                    if (z82Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    gl.e3(gy1Var, j);
                    return;
                }
                return;
            default:
                z82Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
