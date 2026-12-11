package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class f78 implements ud, n03 {
    public final byte a;
    public final m88 b;

    public f78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void D(k03 k03Var) {
        String str;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 2:
                m88Var.Z[5].setText(k03Var.a);
                m88Var.s = k03Var.d;
                return;
            default:
                m88Var.Z[0].setText(k03Var.a);
                if (m88Var.V0.indexOf(k03Var.a) != -1) {
                    m88Var.a1 = true;
                    String str2 = (String) m88Var.W0.get(k03Var.a);
                    m88Var.Z[1].setText(str2);
                    String str3 = (String) m88Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = m88Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    m88Var.a1 = false;
                }
                am.g3(new c78(m88Var, (byte) 3), 300L);
                m88Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = m88Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    m88Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                m88Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                m88Var.r1();
                return;
            case 4:
                m88Var.s1();
                return;
        }
    }
}
