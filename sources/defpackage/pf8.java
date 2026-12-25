package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pf8 implements we, f33 {
    public final byte a;
    public final wg8 b;

    public pf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final void n0(c33 c33Var) {
        String str;
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 2:
                wg8Var.c0[5].setText(c33Var.a);
                wg8Var.s = c33Var.d;
                return;
            default:
                wg8Var.c0[0].setText(c33Var.a);
                if (wg8Var.Y0.indexOf(c33Var.a) != -1) {
                    wg8Var.d1 = true;
                    String str2 = (String) wg8Var.Z0.get(c33Var.a);
                    wg8Var.c0[1].setText(str2);
                    String str3 = (String) wg8Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = wg8Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    wg8Var.d1 = false;
                }
                cn.h3(new mf8(wg8Var, (byte) 3), 300L);
                wg8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = wg8Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wg8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                wg8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                wg8Var.y1();
                return;
            case 4:
                wg8Var.z1();
                return;
        }
    }
}
