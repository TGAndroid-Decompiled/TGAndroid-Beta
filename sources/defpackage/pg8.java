package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pg8 implements we, h33 {
    public final byte a;
    public final wh8 b;

    public pg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void n0(e33 e33Var) {
        String str;
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 2:
                wh8Var.c0[5].setText(e33Var.a);
                wh8Var.s = e33Var.d;
                return;
            default:
                wh8Var.c0[0].setText(e33Var.a);
                if (wh8Var.Y0.indexOf(e33Var.a) != -1) {
                    wh8Var.d1 = true;
                    String str2 = (String) wh8Var.Z0.get(e33Var.a);
                    wh8Var.c0[1].setText(str2);
                    String str3 = (String) wh8Var.b1.get(str2);
                    EditTextBoldCursor editTextBoldCursor = wh8Var.c0[2];
                    if (str3 != null) {
                        str = str3.replace('X', (char) 8211);
                    } else {
                        str = null;
                    }
                    editTextBoldCursor.setHintText(str);
                    wh8Var.d1 = false;
                }
                cn.h3(new mg8(wh8Var, (byte) 3), 300L);
                wh8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor2 = wh8Var.c0[2];
                editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wh8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                wh8Var.finishFragment();
                return;
            case 2:
            case 3:
            default:
                wh8Var.y1();
                return;
            case 4:
                wh8Var.z1();
                return;
        }
    }
}
