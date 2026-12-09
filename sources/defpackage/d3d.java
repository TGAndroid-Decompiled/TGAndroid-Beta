package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class d3d implements View.OnClickListener {
    public final byte a;
    public final i3d b;

    public d3d(i3d i3dVar, byte b) {
        this.a = b;
        this.b = i3dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i3d i3dVar = this.b;
        switch (b) {
            case 0:
                if (i3dVar.y != null) {
                    bm.w1(i3dVar.O);
                    i3dVar.m0(i3dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (i3dVar.y != null) {
                    bm.w1(i3dVar.O);
                    i3dVar.m0(i3dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) i3dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(i3dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            i3dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = i3dVar.O;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        i3dVar.T = false;
                        i3dVar.p0(true);
                        return;
                    }
                    i3dVar.T = false;
                    i3dVar.p0(true);
                    return;
                }
                i3dVar.T = false;
                i3dVar.p0(true);
                return;
            default:
                i3dVar.i0();
                return;
        }
    }
}
