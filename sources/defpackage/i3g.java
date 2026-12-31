package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class i3g implements View.OnClickListener {
    public final byte a;
    public final m3g b;

    public i3g(m3g m3gVar, byte b) {
        this.a = b;
        this.b = m3gVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m3g m3gVar = this.b;
        switch (b) {
            case 0:
                if (m3gVar.y != null) {
                    pm.x1(m3gVar.R);
                    m3gVar.t0(null, m3gVar.y);
                    return;
                }
                return;
            case 1:
                if (m3gVar.y != null) {
                    pm.x1(m3gVar.R);
                    m3gVar.t0(null, m3gVar.y);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) m3gVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(m3gVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            m3gVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = m3gVar.R;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        m3gVar.W = false;
                        m3gVar.w0(true);
                        return;
                    }
                    m3gVar.W = false;
                    m3gVar.w0(true);
                    return;
                }
                m3gVar.W = false;
                m3gVar.w0(true);
                return;
            default:
                m3gVar.p0();
                return;
        }
    }
}
