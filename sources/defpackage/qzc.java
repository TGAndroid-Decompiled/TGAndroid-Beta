package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class qzc implements View.OnClickListener {
    public final byte a;
    public final vzc b;

    public qzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                if (vzcVar.y != null) {
                    gl.u1(vzcVar.O);
                    vzcVar.l0(vzcVar.y, null);
                    return;
                }
                return;
            case 1:
                if (vzcVar.y != null) {
                    gl.u1(vzcVar.O);
                    vzcVar.l0(vzcVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) vzcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(vzcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            vzcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = vzcVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        vzcVar.T = false;
                        vzcVar.o0(true);
                        return;
                    }
                    vzcVar.T = false;
                    vzcVar.o0(true);
                    return;
                }
                vzcVar.T = false;
                vzcVar.o0(true);
                return;
            default:
                vzcVar.h0();
                return;
        }
    }
}
