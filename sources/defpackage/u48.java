package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u48 implements nd, h03 {
    public final byte a;
    public final b68 b;

    public u48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void k(e03 e03Var) {
        String str;
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 2:
                b68Var.Z[5].setText(e03Var.a);
                b68Var.s = e03Var.d;
                return;
            default:
                b68Var.Z[0].setText(e03Var.a);
                if (b68Var.V0.indexOf(e03Var.a) != -1) {
                    b68Var.a1 = true;
                    String str2 = (String) b68Var.W0.get(e03Var.a);
                    b68Var.Z[1].setText(str2);
                    String str3 = (String) b68Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = b68Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    b68Var.a1 = false;
                }
                pl.f3(new r48(b68Var, (byte) 3), 300L);
                b68Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = b68Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    b68Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                b68Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                b68Var.q1();
                return;
            case 4:
                b68Var.r1();
                return;
        }
    }
}
