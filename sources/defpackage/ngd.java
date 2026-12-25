package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class ngd implements View.OnClickListener {
    public final byte a;
    public final tgd b;

    public ngd(tgd tgdVar, byte b) {
        this.a = b;
        this.b = tgdVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tgd tgdVar = this.b;
        switch (b) {
            case 0:
                if (tgdVar.y != null) {
                    cn.x1(tgdVar.R);
                    tgdVar.t0(tgdVar.y, null);
                    return;
                }
                return;
            case 1:
                if (tgdVar.y != null) {
                    cn.x1(tgdVar.R);
                    tgdVar.t0(tgdVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) tgdVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(tgdVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            tgdVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = tgdVar.R;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        tgdVar.W = false;
                        tgdVar.x0(true);
                        return;
                    }
                    tgdVar.W = false;
                    tgdVar.x0(true);
                    return;
                }
                tgdVar.W = false;
                tgdVar.x0(true);
                return;
            default:
                tgdVar.p0();
                return;
        }
    }
}
