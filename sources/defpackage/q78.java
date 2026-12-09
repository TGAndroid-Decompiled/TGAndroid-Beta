package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q78 implements vd, q03 {
    public final byte a;
    public final w88 b;

    public q78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final void G(n03 n03Var) {
        String str;
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 2:
                w88Var.Z[5].setText(n03Var.a);
                w88Var.s = n03Var.d;
                return;
            default:
                w88Var.Z[0].setText(n03Var.a);
                if (w88Var.V0.indexOf(n03Var.a) != -1) {
                    w88Var.a1 = true;
                    String str2 = (String) w88Var.W0.get(n03Var.a);
                    w88Var.Z[1].setText(str2);
                    String str3 = (String) w88Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = w88Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    w88Var.a1 = false;
                }
                bm.g3(new n78(w88Var, (byte) 3), 300L);
                w88Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = w88Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    w88Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                w88Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                w88Var.q1();
                return;
            case 4:
                w88Var.r1();
                return;
        }
    }
}
