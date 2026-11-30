package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t18 implements ed, sy2 {
    public final byte a;
    public final z28 b;

    public t18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override
    public final void B(py2 py2Var) {
        String str;
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 2:
                z28Var.Z[5].setText(py2Var.a);
                z28Var.s = py2Var.d;
                return;
            default:
                z28Var.Z[0].setText(py2Var.a);
                if (z28Var.V0.indexOf(py2Var.a) != -1) {
                    z28Var.a1 = true;
                    String str2 = (String) z28Var.W0.get(py2Var.a);
                    z28Var.Z[1].setText(str2);
                    String str3 = (String) z28Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = z28Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    z28Var.a1 = false;
                }
                gl.e3(new q18(z28Var, (byte) 3), 300L);
                z28Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = z28Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    z28Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                z28Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                z28Var.p1();
                return;
            case 4:
                z28Var.q1();
                return;
        }
    }
}
