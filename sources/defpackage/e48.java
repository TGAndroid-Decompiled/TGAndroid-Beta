package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e48 implements ed, nz2 {
    public final byte a;
    public final l58 b;

    public e48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override
    public final void l(kz2 kz2Var) {
        String str;
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 2:
                l58Var.Z[5].setText(kz2Var.a);
                l58Var.s = kz2Var.d;
                return;
            default:
                l58Var.Z[0].setText(kz2Var.a);
                if (l58Var.V0.indexOf(kz2Var.a) != -1) {
                    l58Var.a1 = true;
                    String str2 = (String) l58Var.W0.get(kz2Var.a);
                    l58Var.Z[1].setText(str2);
                    String str3 = (String) l58Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = l58Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    l58Var.a1 = false;
                }
                gl.e3(new b48(l58Var, (byte) 3), 300L);
                l58Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = l58Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    l58Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                l58Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                l58Var.q1();
                return;
            case 4:
                l58Var.r1();
                return;
        }
    }
}
