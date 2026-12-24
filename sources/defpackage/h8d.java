package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class h8d implements View.OnClickListener {
    public final byte a;
    public final m8d b;

    public h8d(m8d m8dVar, byte b) {
        this.a = b;
        this.b = m8dVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m8d m8dVar = this.b;
        switch (b) {
            case 0:
                if (m8dVar.y != null) {
                    bm.x1(m8dVar.O);
                    m8dVar.m0(m8dVar.y, null);
                    return;
                }
                return;
            case 1:
                if (m8dVar.y != null) {
                    bm.x1(m8dVar.O);
                    m8dVar.m0(m8dVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) m8dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(m8dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            m8dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = m8dVar.O;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        m8dVar.T = false;
                        m8dVar.q0(true);
                        return;
                    }
                    m8dVar.T = false;
                    m8dVar.q0(true);
                    return;
                }
                m8dVar.T = false;
                m8dVar.q0(true);
                return;
            default:
                m8dVar.i0();
                return;
        }
    }
}
