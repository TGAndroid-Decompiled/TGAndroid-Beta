package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mc2 implements cxc {
    public final byte a;
    public final tc2 b;

    public mc2(tc2 tc2Var, byte b) {
        this.a = b;
        this.b = tc2Var;
    }

    @Override
    public final void a(Object obj) {
        co[] coVarArr;
        a4c a4cVar;
        long j;
        byte b = this.a;
        tc2 tc2Var = this.b;
        switch (b) {
            case 0:
                tc2Var.a0 = (TL_stories.TL_premium_boostsStatus) obj;
                if (!tc2Var.L.keySet().equals(tc2Var.N.keySet())) {
                    tc2Var.l0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                lc2 lc2Var = tc2Var.e0;
                if (!tc2Var.n0()) {
                    int editTextSelectionEnd = tc2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tc2Var.h.getText());
                    for (co coVar : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                        if (spannableStringBuilder.getSpanEnd(coVar) == editTextSelectionEnd) {
                            tc2Var.L.remove(Long.valueOf(coVar.documentId));
                            tc2Var.M.remove(Long.valueOf(coVar.documentId));
                            tc2Var.b.z(Long.valueOf(coVar.documentId));
                            if (coVar.documentId == -1 && (a4cVar = tc2Var.r) != null) {
                                a4cVar.setChecked(false);
                                tc2Var.h.setMaxLength(tc2Var.R);
                            }
                            if (bool.booleanValue()) {
                                tc2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                cn.r(lc2Var);
                                cn.h3(lc2Var, 350L);
                                return;
                            }
                            coVar.setRemoved(new gs7(tc2Var, coVar, editTextSelectionEnd, (byte) 17));
                            tc2Var.j0(coVar);
                            tc2Var.l0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!tc2Var.isFinishing()) {
                    tc2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        tc2Var.finishFragment();
                        return;
                    }
                    a12 a12Var = new a12(tc2Var, tL_error, (byte) 23);
                    if (tc2Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    cn.h3(a12Var, j);
                    return;
                }
                return;
            default:
                tc2Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
