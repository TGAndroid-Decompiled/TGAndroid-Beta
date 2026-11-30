package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m0b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final zec c;
    public final d51 d;
    public final EditTextBoldCursor e;
    public final nx0[] f;

    public m0b(boolean[] zArr, zec zecVar, d51 d51Var, EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = zecVar;
        this.d = d51Var;
        this.e = editTextBoldCursor;
        this.f = nx0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        nx0[] nx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d51 d51Var = this.d;
        zec zecVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    zecVar.a(Long.valueOf(j), new o0b(editTextBoldCursor, nx0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    zecVar.a(0L, new dva(zArr, editTextBoldCursor, nx0VarArr, (byte) 7));
                    return;
                }
                return;
        }
    }

    public m0b(boolean[] zArr, zec zecVar, EditTextBoldCursor editTextBoldCursor, d51 d51Var, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = zecVar;
        this.e = editTextBoldCursor;
        this.d = d51Var;
        this.f = nx0VarArr;
    }
}
