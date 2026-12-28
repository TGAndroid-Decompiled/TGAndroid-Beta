package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class rrf implements View.OnClickListener {
    public final byte a;
    public final wrf b;

    public rrf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                if (wrfVar.y != null) {
                    nm.x1(wrfVar.R);
                    wrfVar.u0(null, wrfVar.y);
                    return;
                }
                return;
            case 1:
                if (wrfVar.y != null) {
                    nm.x1(wrfVar.R);
                    wrfVar.u0(null, wrfVar.y);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) wrfVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(wrfVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            wrfVar.R.setText(coerceToText.toString().trim());
                            l7 l7Var = wrfVar.R;
                            l7Var.setSelection(l7Var.length());
                            return;
                        }
                        wrfVar.W = false;
                        wrfVar.x0(true);
                        return;
                    }
                    wrfVar.W = false;
                    wrfVar.x0(true);
                    return;
                }
                wrfVar.W = false;
                wrfVar.x0(true);
                return;
            default:
                wrfVar.q0();
                return;
        }
    }
}
