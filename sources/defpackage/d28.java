package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d28 implements fe, pz2 {
    public final byte a;
    public final j38 b;

    public d28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void E(mz2 mz2Var) {
        String str;
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 2:
                j38Var.Z[5].setText(mz2Var.a);
                j38Var.s = mz2Var.d;
                return;
            default:
                j38Var.Z[0].setText(mz2Var.a);
                if (j38Var.V0.indexOf(mz2Var.a) != -1) {
                    j38Var.a1 = true;
                    String str2 = (String) j38Var.W0.get(mz2Var.a);
                    j38Var.Z[1].setText(str2);
                    String str3 = (String) j38Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = j38Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    j38Var.a1 = false;
                }
                hm.d3(new a28(j38Var, (byte) 3), 300L);
                j38Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = j38Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    j38Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                j38Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                j38Var.q1();
                return;
            case 4:
                j38Var.r1();
                return;
        }
    }
}
