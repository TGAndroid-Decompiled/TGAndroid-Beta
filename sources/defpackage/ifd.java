package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class ifd implements View.OnClickListener {
    public final byte a;
    public final nfd b;

    public ifd(nfd nfdVar, byte b) {
        this.a = b;
        this.b = nfdVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nfd nfdVar = this.b;
        switch (b) {
            case 0:
                if (nfdVar.y != null) {
                    cm.w1(nfdVar.R);
                    nfdVar.t0(nfdVar.y, null);
                    return;
                }
                return;
            case 1:
                if (nfdVar.y != null) {
                    cm.w1(nfdVar.R);
                    nfdVar.t0(nfdVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) nfdVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(nfdVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            nfdVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = nfdVar.R;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        nfdVar.W = false;
                        nfdVar.w0(true);
                        return;
                    }
                    nfdVar.W = false;
                    nfdVar.w0(true);
                    return;
                }
                nfdVar.W = false;
                nfdVar.w0(true);
                return;
            default:
                nfdVar.p0();
                return;
        }
    }
}
