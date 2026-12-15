package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class m4d implements View.OnClickListener {
    public final byte a;
    public final r4d b;

    public m4d(r4d r4dVar, byte b) {
        this.a = b;
        this.b = r4dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r4d r4dVar = this.b;
        switch (b) {
            case 0:
                if (r4dVar.y != null) {
                    bm.w1(r4dVar.O);
                    r4dVar.n0(r4dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (r4dVar.y != null) {
                    bm.w1(r4dVar.O);
                    r4dVar.n0(r4dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) r4dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(r4dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            r4dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = r4dVar.O;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        r4dVar.T = false;
                        r4dVar.q0(true);
                        return;
                    }
                    r4dVar.T = false;
                    r4dVar.q0(true);
                    return;
                }
                r4dVar.T = false;
                r4dVar.q0(true);
                return;
            default:
                r4dVar.j0();
                return;
        }
    }
}
