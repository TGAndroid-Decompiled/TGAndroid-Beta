package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t0b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final kfc c;
    public final c61 d;
    public final EditTextBoldCursor e;
    public final my0[] f;

    public t0b(boolean[] zArr, kfc kfcVar, c61 c61Var, EditTextBoldCursor editTextBoldCursor, my0[] my0VarArr) {
        this.b = zArr;
        this.c = kfcVar;
        this.d = c61Var;
        this.e = editTextBoldCursor;
        this.f = my0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        my0[] my0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        c61 c61Var = this.d;
        kfc kfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    c61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    kfcVar.a(Long.valueOf(j), new v0b(editTextBoldCursor, my0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    c61Var.setLoading(true);
                    kfcVar.a(0L, new kza(zArr, editTextBoldCursor, my0VarArr, (byte) 1));
                    return;
                }
                return;
        }
    }

    public t0b(boolean[] zArr, kfc kfcVar, EditTextBoldCursor editTextBoldCursor, c61 c61Var, my0[] my0VarArr) {
        this.b = zArr;
        this.c = kfcVar;
        this.e = editTextBoldCursor;
        this.d = c61Var;
        this.f = my0VarArr;
    }
}
