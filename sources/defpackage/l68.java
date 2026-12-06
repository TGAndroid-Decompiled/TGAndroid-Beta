package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l68 implements td, l03 {
    public final byte a;
    public final r78 b;

    public l68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void C(i03 i03Var) {
        String str;
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 2:
                r78Var.Z[5].setText(i03Var.a);
                r78Var.s = i03Var.d;
                return;
            default:
                r78Var.Z[0].setText(i03Var.a);
                if (r78Var.V0.indexOf(i03Var.a) != -1) {
                    r78Var.a1 = true;
                    String str2 = (String) r78Var.W0.get(i03Var.a);
                    r78Var.Z[1].setText(str2);
                    String str3 = (String) r78Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = r78Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    r78Var.a1 = false;
                }
                ul.f3(new i68(r78Var, (byte) 3), 300L);
                r78Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = r78Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    r78Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                r78Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                r78Var.q1();
                return;
            case 4:
                r78Var.r1();
                return;
        }
    }
}
