package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a38 implements fd, uy2 {
    public final byte a;
    public final g48 b;

    public a38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    g48Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                g48Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                g48Var.p1();
                return;
            case 4:
                g48Var.q1();
                return;
        }
    }

    @Override
    public final void v(ry2 ry2Var) {
        String str;
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 2:
                g48Var.Z[5].setText(ry2Var.a);
                g48Var.s = ry2Var.d;
                return;
            default:
                g48Var.Z[0].setText(ry2Var.a);
                if (g48Var.V0.indexOf(ry2Var.a) != -1) {
                    g48Var.a1 = true;
                    String str2 = (String) g48Var.W0.get(ry2Var.a);
                    g48Var.Z[1].setText(str2);
                    String str3 = (String) g48Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = g48Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    g48Var.a1 = false;
                }
                hl.e3(new x28(g48Var, (byte) 3), 300L);
                g48Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = g48Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }
}
