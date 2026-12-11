package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class s2d implements View.OnClickListener {
    public final byte a;
    public final x2d b;

    public s2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                if (x2dVar.y != null) {
                    am.w1(x2dVar.O);
                    x2dVar.n0(x2dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (x2dVar.y != null) {
                    am.w1(x2dVar.O);
                    x2dVar.n0(x2dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) x2dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(x2dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            x2dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = x2dVar.O;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        x2dVar.T = false;
                        x2dVar.q0(true);
                        return;
                    }
                    x2dVar.T = false;
                    x2dVar.q0(true);
                    return;
                }
                x2dVar.T = false;
                x2dVar.q0(true);
                return;
            default:
                x2dVar.j0();
                return;
        }
    }
}
