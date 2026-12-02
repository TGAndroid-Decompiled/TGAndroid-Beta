package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class n0d implements View.OnClickListener {
    public final byte a;
    public final s0d b;

    public n0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                if (s0dVar.y != null) {
                    ol.u1(s0dVar.O);
                    s0dVar.m0(s0dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (s0dVar.y != null) {
                    ol.u1(s0dVar.O);
                    s0dVar.m0(s0dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) s0dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(s0dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            s0dVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = s0dVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        s0dVar.T = false;
                        s0dVar.p0(true);
                        return;
                    }
                    s0dVar.T = false;
                    s0dVar.p0(true);
                    return;
                }
                s0dVar.T = false;
                s0dVar.p0(true);
                return;
            default:
                s0dVar.i0();
                return;
        }
    }
}
