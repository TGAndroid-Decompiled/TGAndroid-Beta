package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u58 implements te, ry2 {
    public final byte a;
    public final x68 b;

    public u58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    x68Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                x68Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                x68Var.y1();
                return;
            case 4:
                x68Var.z1();
                return;
        }
    }

    @Override
    public final void v(oy2 oy2Var) {
        String str;
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 2:
                x68Var.c0[5].setText(oy2Var.a);
                x68Var.s = oy2Var.d;
                return;
            default:
                x68Var.c0[0].setText(oy2Var.a);
                if (x68Var.Y0.indexOf(oy2Var.a) != -1) {
                    x68Var.d1 = true;
                    String str2 = (String) x68Var.Z0.get(oy2Var.a);
                    x68Var.c0[1].setText(str2);
                    String str3 = (String) x68Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = x68Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    x68Var.d1 = false;
                }
                pm.i3(new r58(x68Var, (byte) 3), 300L);
                x68Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = x68Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }
}
