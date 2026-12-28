package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p88 implements re, e03 {
    public final byte a;
    public final u98 b;

    public p88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void B0(b03 b03Var) {
        String str;
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 2:
                u98Var.c0[5].setText(b03Var.a);
                u98Var.s = b03Var.d;
                return;
            default:
                u98Var.c0[0].setText(b03Var.a);
                if (u98Var.Y0.indexOf(b03Var.a) != -1) {
                    u98Var.d1 = true;
                    String str2 = (String) u98Var.Z0.get(b03Var.a);
                    u98Var.c0[1].setText(str2);
                    String str3 = (String) u98Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = u98Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    u98Var.d1 = false;
                }
                nm.i3(new m88(u98Var, (byte) 3), 300L);
                u98Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = u98Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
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
                    tg4.g(e, true);
                    return;
                }
            case 1:
                u98Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                u98Var.y1();
                return;
            case 4:
                u98Var.z1();
                return;
        }
    }
}
