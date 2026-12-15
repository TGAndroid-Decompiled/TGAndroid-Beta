package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g88 implements vd, a13 {
    public final byte a;
    public final o98 b;

    public g88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void m(x03 x03Var) {
        String str;
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 2:
                o98Var.Z[5].setText(x03Var.a);
                o98Var.s = x03Var.d;
                return;
            default:
                o98Var.Z[0].setText(x03Var.a);
                if (o98Var.V0.indexOf(x03Var.a) != -1) {
                    o98Var.a1 = true;
                    String str2 = (String) o98Var.W0.get(x03Var.a);
                    o98Var.Z[1].setText(str2);
                    String str3 = (String) o98Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = o98Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    o98Var.a1 = false;
                }
                bm.g3(new d88(o98Var, (byte) 3), 300L);
                o98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = o98Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    o98Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                o98Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                o98Var.r1();
                return;
            case 4:
                o98Var.s1();
                return;
        }
    }
}
