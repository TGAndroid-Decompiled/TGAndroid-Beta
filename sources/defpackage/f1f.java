package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class f1f implements View.OnClickListener {
    public final byte a;
    public final k1f b;

    public f1f(k1f k1fVar, byte b) {
        this.a = b;
        this.b = k1fVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k1f k1fVar = this.b;
        switch (b) {
            case 0:
                if (k1fVar.y != null) {
                    an.x1(k1fVar.R);
                    k1fVar.u0(k1fVar.y, null);
                    return;
                }
                return;
            case 1:
                if (k1fVar.y != null) {
                    an.x1(k1fVar.R);
                    k1fVar.u0(k1fVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) k1fVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(k1fVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            k1fVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = k1fVar.R;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        k1fVar.W = false;
                        k1fVar.x0(true);
                        return;
                    }
                    k1fVar.W = false;
                    k1fVar.x0(true);
                    return;
                }
                k1fVar.W = false;
                k1fVar.x0(true);
                return;
            default:
                k1fVar.q0();
                return;
        }
    }
}
