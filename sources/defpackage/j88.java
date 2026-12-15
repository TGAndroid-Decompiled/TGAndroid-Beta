package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j88 implements vd, a13 {
    public final byte a;
    public final r98 b;

    public j88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void m(x03 x03Var) {
        String str;
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 2:
                r98Var.Z[5].setText(x03Var.a);
                r98Var.s = x03Var.d;
                return;
            default:
                r98Var.Z[0].setText(x03Var.a);
                if (r98Var.V0.indexOf(x03Var.a) != -1) {
                    r98Var.a1 = true;
                    String str2 = (String) r98Var.W0.get(x03Var.a);
                    r98Var.Z[1].setText(str2);
                    String str3 = (String) r98Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = r98Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    r98Var.a1 = false;
                }
                bm.g3(new g88(r98Var, (byte) 3), 300L);
                r98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = r98Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    r98Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                r98Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                r98Var.r1();
                return;
            case 4:
                r98Var.s1();
                return;
        }
    }
}
