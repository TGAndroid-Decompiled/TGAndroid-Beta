package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class mxc implements View.OnClickListener {
    public final byte a;
    public final rxc b;

    public mxc(rxc rxcVar, byte b) {
        this.a = b;
        this.b = rxcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                if (rxcVar.y != null) {
                    hm.t1(rxcVar.O);
                    rxcVar.m0(rxcVar.y, null);
                    return;
                }
                return;
            case 1:
                if (rxcVar.y != null) {
                    hm.t1(rxcVar.O);
                    rxcVar.m0(rxcVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) rxcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(rxcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            rxcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = rxcVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        rxcVar.T = false;
                        rxcVar.p0(true);
                        return;
                    }
                    rxcVar.T = false;
                    rxcVar.p0(true);
                    return;
                }
                rxcVar.T = false;
                rxcVar.p0(true);
                return;
            default:
                rxcVar.i0();
                return;
        }
    }
}
