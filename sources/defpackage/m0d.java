package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class m0d implements View.OnClickListener {
    public final byte a;
    public final r0d b;

    public m0d(r0d r0dVar, byte b) {
        this.a = b;
        this.b = r0dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r0d r0dVar = this.b;
        switch (b) {
            case 0:
                if (r0dVar.y != null) {
                    ol.u1(r0dVar.O);
                    r0dVar.m0(r0dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (r0dVar.y != null) {
                    ol.u1(r0dVar.O);
                    r0dVar.m0(r0dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) r0dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(r0dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            r0dVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = r0dVar.O;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        r0dVar.T = false;
                        r0dVar.p0(true);
                        return;
                    }
                    r0dVar.T = false;
                    r0dVar.p0(true);
                    return;
                }
                r0dVar.T = false;
                r0dVar.p0(true);
                return;
            default:
                r0dVar.i0();
                return;
        }
    }
}
