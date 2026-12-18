package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pfb implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final rvc c;
    public final f71 d;
    public final EditTextBoldCursor e;
    public final jz0[] f;

    public pfb(boolean[] zArr, rvc rvcVar, f71 f71Var, EditTextBoldCursor editTextBoldCursor, jz0[] jz0VarArr) {
        this.b = zArr;
        this.c = rvcVar;
        this.d = f71Var;
        this.e = editTextBoldCursor;
        this.f = jz0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        jz0[] jz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        f71 f71Var = this.d;
        rvc rvcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    f71Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    rvcVar.a(Long.valueOf(j), new rfb(editTextBoldCursor, jz0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    f71Var.setLoading(true);
                    rvcVar.a(0L, new eza(zArr, editTextBoldCursor, jz0VarArr, (byte) 15));
                    return;
                }
                return;
        }
    }

    public pfb(boolean[] zArr, rvc rvcVar, EditTextBoldCursor editTextBoldCursor, f71 f71Var, jz0[] jz0VarArr) {
        this.b = zArr;
        this.c = rvcVar;
        this.e = editTextBoldCursor;
        this.d = f71Var;
        this.f = jz0VarArr;
    }
}
