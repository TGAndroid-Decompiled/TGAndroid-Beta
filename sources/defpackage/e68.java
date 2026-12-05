package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e68 implements nd, g03 {
    public final byte a;
    public final k78 b;

    public e68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void F(d03 d03Var) {
        String str;
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 2:
                k78Var.Z[5].setText(d03Var.a);
                k78Var.s = d03Var.d;
                return;
            default:
                k78Var.Z[0].setText(d03Var.a);
                if (k78Var.V0.indexOf(d03Var.a) != -1) {
                    k78Var.a1 = true;
                    String str2 = (String) k78Var.W0.get(d03Var.a);
                    k78Var.Z[1].setText(str2);
                    String str3 = (String) k78Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = k78Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    k78Var.a1 = false;
                }
                pl.f3(new b68(k78Var, (byte) 3), 300L);
                k78Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = k78Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    k78Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                k78Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                k78Var.q1();
                return;
            case 4:
                k78Var.r1();
                return;
        }
    }
}
