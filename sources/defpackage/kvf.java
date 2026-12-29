package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class kvf implements View.OnClickListener {
    public final byte a;
    public final pvf b;

    public kvf(pvf pvfVar, byte b) {
        this.a = b;
        this.b = pvfVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pvf pvfVar = this.b;
        switch (b) {
            case 0:
                if (pvfVar.y != null) {
                    nm.x1(pvfVar.R);
                    pvfVar.u0(null, pvfVar.y);
                    return;
                }
                return;
            case 1:
                if (pvfVar.y != null) {
                    nm.x1(pvfVar.R);
                    pvfVar.u0(null, pvfVar.y);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) pvfVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(pvfVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            pvfVar.R.setText(coerceToText.toString().trim());
                            l7 l7Var = pvfVar.R;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        pvfVar.W = false;
                        pvfVar.x0(true);
                        return;
                    }
                    pvfVar.W = false;
                    pvfVar.x0(true);
                    return;
                }
                pvfVar.W = false;
                pvfVar.x0(true);
                return;
            default:
                pvfVar.q0();
                return;
        }
    }
}
