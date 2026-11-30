package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class nyc implements View.OnClickListener {
    public final byte a;
    public final syc b;

    public nyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                if (sycVar.y != null) {
                    hl.u1(sycVar.O);
                    sycVar.l0(sycVar.y, null);
                    return;
                }
                return;
            case 1:
                if (sycVar.y != null) {
                    hl.u1(sycVar.O);
                    sycVar.l0(sycVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) sycVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(sycVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            sycVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = sycVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        sycVar.T = false;
                        sycVar.o0(true);
                        return;
                    }
                    sycVar.T = false;
                    sycVar.o0(true);
                    return;
                }
                sycVar.T = false;
                sycVar.o0(true);
                return;
            default:
                sycVar.h0();
                return;
        }
    }
}
