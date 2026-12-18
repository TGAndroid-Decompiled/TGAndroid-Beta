package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bf8 implements wd, f23 {
    public final byte a;
    public final lg8 b;

    public bf8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lg8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                lg8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                lg8Var.y1();
                return;
            case 4:
                lg8Var.z1();
                return;
        }
    }

    @Override
    public final void q0(c23 c23Var) {
        String str;
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 2:
                lg8Var.c0[5].setText(c23Var.a);
                lg8Var.s = c23Var.d;
                return;
            default:
                lg8Var.c0[0].setText(c23Var.a);
                if (lg8Var.Y0.indexOf(c23Var.a) != -1) {
                    lg8Var.d1 = true;
                    String str2 = (String) lg8Var.Z0.get(c23Var.a);
                    lg8Var.c0[1].setText(str2);
                    String str3 = (String) lg8Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = lg8Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    lg8Var.d1 = false;
                }
                cm.g3(new ye8(lg8Var, (byte) 3), 300L);
                lg8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = lg8Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }
}
