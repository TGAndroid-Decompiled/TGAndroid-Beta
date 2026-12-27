package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class kg8 implements ve, z23 {
    public final byte a;
    public final rh8 b;

    public kg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void D0(w23 w23Var) {
        String str;
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 2:
                rh8Var.c0[5].setText(w23Var.a);
                rh8Var.s = w23Var.d;
                return;
            default:
                rh8Var.c0[0].setText(w23Var.a);
                if (rh8Var.Y0.indexOf(w23Var.a) != -1) {
                    rh8Var.d1 = true;
                    String str2 = (String) rh8Var.Z0.get(w23Var.a);
                    rh8Var.c0[1].setText(str2);
                    String str3 = (String) rh8Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = rh8Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    rh8Var.d1 = false;
                }
                an.i3(new hg8(rh8Var, (byte) 3), 300L);
                rh8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = rh8Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rh8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                rh8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                rh8Var.y1();
                return;
            case 4:
                rh8Var.z1();
                return;
        }
    }
}
