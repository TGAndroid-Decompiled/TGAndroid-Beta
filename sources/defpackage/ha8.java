package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ha8 implements re, g03 {
    public final byte a;
    public final mb8 b;

    public ha8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    mb8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                mb8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                mb8Var.y1();
                return;
            case 4:
                mb8Var.z1();
                return;
        }
    }

    @Override
    public final void z0(d03 d03Var) {
        String str;
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 2:
                mb8Var.c0[5].setText(d03Var.a);
                mb8Var.s = d03Var.d;
                return;
            default:
                mb8Var.c0[0].setText(d03Var.a);
                if (mb8Var.Y0.indexOf(d03Var.a) != -1) {
                    mb8Var.d1 = true;
                    String str2 = (String) mb8Var.Z0.get(d03Var.a);
                    mb8Var.c0[1].setText(str2);
                    String str3 = (String) mb8Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = mb8Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    mb8Var.d1 = false;
                }
                nm.i3(new ea8(mb8Var, (byte) 3), 300L);
                mb8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = mb8Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }
}
