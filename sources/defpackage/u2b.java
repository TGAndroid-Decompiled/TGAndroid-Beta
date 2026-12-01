package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u2b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final ihc c;
    public final o51 d;
    public final EditTextBoldCursor e;
    public final yx0[] f;

    public u2b(boolean[] zArr, ihc ihcVar, o51 o51Var, EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ihcVar;
        this.d = o51Var;
        this.e = editTextBoldCursor;
        this.f = yx0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        yx0[] yx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o51 o51Var = this.d;
        ihc ihcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    ihcVar.a(Long.valueOf(j), new w2b(editTextBoldCursor, yx0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    ihcVar.a(0L, new mxa(zArr, editTextBoldCursor, yx0VarArr, (byte) 6));
                    return;
                }
                return;
        }
    }

    public u2b(boolean[] zArr, ihc ihcVar, EditTextBoldCursor editTextBoldCursor, o51 o51Var, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ihcVar;
        this.e = editTextBoldCursor;
        this.d = o51Var;
        this.f = yx0VarArr;
    }
}
