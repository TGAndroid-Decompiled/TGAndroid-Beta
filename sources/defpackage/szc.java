package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class szc implements View.OnClickListener {
    public final byte a;
    public final xzc b;

    public szc(xzc xzcVar, byte b) {
        this.a = b;
        this.b = xzcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xzc xzcVar = this.b;
        switch (b) {
            case 0:
                if (xzcVar.y != null) {
                    gl.u1(xzcVar.O);
                    xzcVar.m0(xzcVar.y, null);
                    return;
                }
                return;
            case 1:
                if (xzcVar.y != null) {
                    gl.u1(xzcVar.O);
                    xzcVar.m0(xzcVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) xzcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(xzcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            xzcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = xzcVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        xzcVar.T = false;
                        xzcVar.p0(true);
                        return;
                    }
                    xzcVar.T = false;
                    xzcVar.p0(true);
                    return;
                }
                xzcVar.T = false;
                xzcVar.p0(true);
                return;
            default:
                xzcVar.i0();
                return;
        }
    }
}
