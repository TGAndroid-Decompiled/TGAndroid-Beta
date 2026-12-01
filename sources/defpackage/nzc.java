package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class nzc implements View.OnClickListener {
    public final byte a;
    public final szc b;

    public nzc(szc szcVar, byte b) {
        this.a = b;
        this.b = szcVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        szc szcVar = this.b;
        switch (b) {
            case 0:
                if (szcVar.y != null) {
                    gl.u1(szcVar.O);
                    szcVar.l0(szcVar.y, null);
                    return;
                }
                return;
            case 1:
                if (szcVar.y != null) {
                    gl.u1(szcVar.O);
                    szcVar.l0(szcVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) szcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(szcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            szcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = szcVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        szcVar.T = false;
                        szcVar.o0(true);
                        return;
                    }
                    szcVar.T = false;
                    szcVar.o0(true);
                    return;
                }
                szcVar.T = false;
                szcVar.o0(true);
                return;
            default:
                szcVar.h0();
                return;
        }
    }
}
