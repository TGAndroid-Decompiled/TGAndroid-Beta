package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class cxc implements View.OnClickListener {
    public final byte a;
    public final hxc b;

    public cxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                if (hxcVar.y != null) {
                    gl.u1(hxcVar.O);
                    hxcVar.k0(hxcVar.y, null);
                    return;
                }
                return;
            case 1:
                if (hxcVar.y != null) {
                    gl.u1(hxcVar.O);
                    hxcVar.k0(hxcVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) hxcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(hxcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            hxcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = hxcVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        hxcVar.T = false;
                        hxcVar.n0(true);
                        return;
                    }
                    hxcVar.T = false;
                    hxcVar.n0(true);
                    return;
                }
                hxcVar.T = false;
                hxcVar.n0(true);
                return;
            default:
                hxcVar.g0();
                return;
        }
    }
}
