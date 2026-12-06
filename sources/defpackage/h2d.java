package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class h2d implements View.OnClickListener {
    public final byte a;
    public final m2d b;

    public h2d(m2d m2dVar, byte b) {
        this.a = b;
        this.b = m2dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m2d m2dVar = this.b;
        switch (b) {
            case 0:
                if (m2dVar.y != null) {
                    ul.v1(m2dVar.O);
                    m2dVar.m0(m2dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (m2dVar.y != null) {
                    ul.v1(m2dVar.O);
                    m2dVar.m0(m2dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) m2dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(m2dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            m2dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = m2dVar.O;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        m2dVar.T = false;
                        m2dVar.p0(true);
                        return;
                    }
                    m2dVar.T = false;
                    m2dVar.p0(true);
                    return;
                }
                m2dVar.T = false;
                m2dVar.p0(true);
                return;
            default:
                m2dVar.i0();
                return;
        }
    }
}
