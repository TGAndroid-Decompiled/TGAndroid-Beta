package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t48 implements md, g03 {
    public final byte a;
    public final a68 b;

    public t48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override
    public final void k(d03 d03Var) {
        String str;
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 2:
                a68Var.Z[5].setText(d03Var.a);
                a68Var.s = d03Var.d;
                return;
            default:
                a68Var.Z[0].setText(d03Var.a);
                if (a68Var.V0.indexOf(d03Var.a) != -1) {
                    a68Var.a1 = true;
                    String str2 = (String) a68Var.W0.get(d03Var.a);
                    a68Var.Z[1].setText(str2);
                    String str3 = (String) a68Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = a68Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    a68Var.a1 = false;
                }
                ol.e3(new q48(a68Var, (byte) 3), 300L);
                a68Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = a68Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    a68Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                a68Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                a68Var.q1();
                return;
            case 4:
                a68Var.r1();
                return;
        }
    }
}
