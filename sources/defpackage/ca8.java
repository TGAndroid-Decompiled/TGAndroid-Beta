package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ca8 implements vd, x03 {
    public final byte a;
    public final jb8 b;

    public ca8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final void t(u03 u03Var) {
        String str;
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 2:
                jb8Var.Z[5].setText(u03Var.a);
                jb8Var.s = u03Var.d;
                return;
            default:
                jb8Var.Z[0].setText(u03Var.a);
                if (jb8Var.V0.indexOf(u03Var.a) != -1) {
                    jb8Var.a1 = true;
                    String str2 = (String) jb8Var.W0.get(u03Var.a);
                    jb8Var.Z[1].setText(str2);
                    String str3 = (String) jb8Var.Y0.get(str2);
                    EditTextBoldCursor editTextBoldCursor = jb8Var.Z[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    jb8Var.a1 = false;
                }
                bm.h3(new z98(jb8Var, (byte) 3), 300L);
                jb8Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = jb8Var.Z[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    jb8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                jb8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                jb8Var.r1();
                return;
            case 4:
                jb8Var.s1();
                return;
        }
    }
}
