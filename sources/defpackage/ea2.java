package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class ea2 implements d8f {
    public final byte a;
    public final la2 b;

    public ea2(la2 la2Var, byte b) {
        this.a = b;
        this.b = la2Var;
    }

    @Override
    public final void a(Object obj) {
        nn[] nnVarArr;
        xfe xfeVar;
        long j;
        byte b = this.a;
        la2 la2Var = this.b;
        switch (b) {
            case 0:
                la2Var.a0 = (ahd) obj;
                if (!la2Var.L.keySet().equals(la2Var.N.keySet())) {
                    la2Var.m0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                da2 da2Var = la2Var.e0;
                if (!la2Var.o0()) {
                    int editTextSelectionEnd = la2Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(la2Var.h.getText());
                    for (nn nnVar : (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class)) {
                        if (spannableStringBuilder.getSpanEnd(nnVar) == editTextSelectionEnd) {
                            la2Var.L.remove(Long.valueOf(nnVar.documentId));
                            la2Var.M.remove(Long.valueOf(nnVar.documentId));
                            la2Var.b.z(Long.valueOf(nnVar.documentId));
                            if (nnVar.documentId == -1 && (xfeVar = la2Var.r) != null) {
                                xfeVar.setChecked(false);
                                la2Var.h.setMaxLength(la2Var.R);
                            }
                            if (bool.booleanValue()) {
                                la2Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                nm.r(da2Var);
                                nm.i3(da2Var, 350L);
                                return;
                            }
                            nnVar.setRemoved(new ll7(la2Var, nnVar, editTextSelectionEnd, (byte) 17));
                            la2Var.k0(nnVar);
                            la2Var.m0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (!la2Var.isFinishing()) {
                    la2Var.s.setLoading(false);
                    if (tL_error.text.equals("CHAT_NOT_MODIFIED")) {
                        la2Var.finishFragment();
                        return;
                    }
                    az1 az1Var = new az1(la2Var, tL_error, (byte) 23);
                    if (la2Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    nm.i3(az1Var, j);
                    return;
                }
                return;
            default:
                la2Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
