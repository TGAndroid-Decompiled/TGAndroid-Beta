package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k88 implements vd, a13 {
    public final byte a;
    public final s98 b;

    public k88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override
    public final void m(x03 x03Var) {
        String str;
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 2:
                s98Var.Z[5].setText(x03Var.a);
                s98Var.s = x03Var.d;
                return;
            default:
                s98Var.Z[0].setText(x03Var.a);
                if (s98Var.V0.indexOf(x03Var.a) != -1) {
                    s98Var.a1 = true;
                    String str2 = (String) s98Var.W0.get(x03Var.a);
                    s98Var.Z[1].setText(str2);
                    String str3 = (String) s98Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = s98Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    s98Var.a1 = false;
                }
                bm.g3(new h88(s98Var, (byte) 3), 300L);
                s98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = s98Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    s98Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                s98Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                s98Var.r1();
                return;
            case 4:
                s98Var.s1();
                return;
        }
    }
}
