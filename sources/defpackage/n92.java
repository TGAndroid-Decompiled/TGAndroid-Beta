package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class n92 implements phc {
    public final byte a;
    public final u92 b;

    public n92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void a(Object obj) {
        gm[] gmVarArr;
        wpb wpbVar;
        long j;
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.X = (TL_stories.TL_premium_boostsStatus) obj;
                if (!u92Var.I.keySet().equals(u92Var.K.keySet())) {
                    u92Var.d0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                m92 m92Var = u92Var.b0;
                if (!u92Var.f0()) {
                    int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u92Var.h.getText());
                    for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                        if (spannableStringBuilder.getSpanEnd(gmVar) == editTextSelectionEnd) {
                            u92Var.I.remove(Long.valueOf(gmVar.documentId));
                            u92Var.J.remove(Long.valueOf(gmVar.documentId));
                            u92Var.b.A(Long.valueOf(gmVar.documentId));
                            if (gmVar.documentId == -1 && (wpbVar = u92Var.r) != null) {
                                wpbVar.setChecked(false);
                                u92Var.h.setMaxLength(u92Var.O);
                            }
                            if (bool.booleanValue()) {
                                u92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                gl.r(m92Var);
                                gl.e3(m92Var, 350L);
                                return;
                            }
                            gmVar.setRemoved(new li7(u92Var, gmVar, editTextSelectionEnd, (byte) 17));
                            u92Var.b0(gmVar);
                            u92Var.d0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!u92Var.isFinishing()) {
                    u92Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        u92Var.finishFragment();
                        return;
                    }
                    sy1 sy1Var = new sy1(u92Var, tL_error, (byte) 22);
                    if (u92Var.X == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    gl.e3(sy1Var, j);
                    return;
                }
                return;
            default:
                u92Var.V = ((Integer) obj).intValue();
                return;
        }
    }
}
