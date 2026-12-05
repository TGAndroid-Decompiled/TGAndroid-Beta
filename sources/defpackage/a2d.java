package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class a2d implements View.OnClickListener {
    public final byte a;
    public final f2d b;

    public a2d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                if (f2dVar.y != null) {
                    pl.v1(f2dVar.O);
                    f2dVar.m0(f2dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (f2dVar.y != null) {
                    pl.v1(f2dVar.O);
                    f2dVar.m0(f2dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) f2dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(f2dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            f2dVar.O.setText(coerceToText.toString().trim());
                            m7 m7Var = f2dVar.O;
                            m7Var.setSelection(m7Var.length());
                            return;
                        }
                        f2dVar.T = false;
                        f2dVar.p0(true);
                        return;
                    }
                    f2dVar.T = false;
                    f2dVar.p0(true);
                    return;
                }
                f2dVar.T = false;
                f2dVar.p0(true);
                return;
            default:
                f2dVar.i0();
                return;
        }
    }
}
