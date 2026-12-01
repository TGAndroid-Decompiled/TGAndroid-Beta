package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d48 implements ed, nz2 {
    public final byte a;
    public final j58 b;

    public d48(j58 j58Var, byte b) {
        this.a = b;
        this.b = j58Var;
    }

    @Override
    public final void l(kz2 kz2Var) {
        String str;
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 2:
                j58Var.Z[5].setText(kz2Var.a);
                j58Var.s = kz2Var.d;
                return;
            default:
                j58Var.Z[0].setText(kz2Var.a);
                if (j58Var.V0.indexOf(kz2Var.a) != -1) {
                    j58Var.a1 = true;
                    String str2 = (String) j58Var.W0.get(kz2Var.a);
                    j58Var.Z[1].setText(str2);
                    String str3 = (String) j58Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = j58Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    j58Var.a1 = false;
                }
                gl.e3(new a48(j58Var, (byte) 3), 300L);
                j58Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = j58Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        j58 j58Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    j58Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                j58Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                j58Var.p1();
                return;
            case 4:
                j58Var.q1();
                return;
        }
    }
}
