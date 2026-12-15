package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m88 implements vd, a13 {
    public final byte a;
    public final u98 b;

    public m88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void m(x03 x03Var) {
        String str;
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 2:
                u98Var.Z[5].setText(x03Var.a);
                u98Var.s = x03Var.d;
                return;
            default:
                u98Var.Z[0].setText(x03Var.a);
                if (u98Var.V0.indexOf(x03Var.a) != -1) {
                    u98Var.a1 = true;
                    String str2 = (String) u98Var.W0.get(x03Var.a);
                    u98Var.Z[1].setText(str2);
                    String str3 = (String) u98Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = u98Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    u98Var.a1 = false;
                }
                bm.g3(new j88(u98Var, (byte) 3), 300L);
                u98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = u98Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    u98Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                u98Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                u98Var.r1();
                return;
            case 4:
                u98Var.s1();
                return;
        }
    }
}
