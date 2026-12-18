package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nb2 implements yvc {
    public final byte a;
    public final ub2 b;

    public nb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override
    public final void a(Object obj) {
        cn[] cnVarArr;
        f3c f3cVar;
        long j;
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                ub2Var.a0 = (TL_stories.TL_premium_boostsStatus) obj;
                if (!ub2Var.L.keySet().equals(ub2Var.N.keySet())) {
                    ub2Var.l0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                mb2 mb2Var = ub2Var.e0;
                if (!ub2Var.n0()) {
                    int editTextSelectionEnd = ub2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ub2Var.h.getText());
                    for (cn cnVar : (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class)) {
                        if (spannableStringBuilder.getSpanEnd(cnVar) == editTextSelectionEnd) {
                            ub2Var.L.remove(Long.valueOf(cnVar.documentId));
                            ub2Var.M.remove(Long.valueOf(cnVar.documentId));
                            ub2Var.b.z(Long.valueOf(cnVar.documentId));
                            if (cnVar.documentId == -1 && (f3cVar = ub2Var.r) != null) {
                                f3cVar.setChecked(false);
                                ub2Var.h.setMaxLength(ub2Var.R);
                            }
                            if (bool.booleanValue()) {
                                ub2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                cm.r(mb2Var);
                                cm.g3(mb2Var, 350L);
                                return;
                            }
                            cnVar.setRemoved(new ir7(ub2Var, cnVar, editTextSelectionEnd, (byte) 17));
                            ub2Var.j0(cnVar);
                            ub2Var.l0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!ub2Var.isFinishing()) {
                    ub2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        ub2Var.finishFragment();
                        return;
                    }
                    e02 e02Var = new e02(ub2Var, tL_error, (byte) 22);
                    if (ub2Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    cm.g3(e02Var, j);
                    return;
                }
                return;
            default:
                ub2Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
