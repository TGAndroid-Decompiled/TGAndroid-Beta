package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d5b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final yjc c;
    public final b61 d;
    public final EditTextBoldCursor e;
    public final ly0[] f;

    public d5b(boolean[] zArr, yjc yjcVar, b61 b61Var, EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = yjcVar;
        this.d = b61Var;
        this.e = editTextBoldCursor;
        this.f = ly0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        ly0[] ly0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        b61 b61Var = this.d;
        yjc yjcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    yjcVar.a(Long.valueOf(j), new f5b(editTextBoldCursor, ly0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    yjcVar.a(0L, new mza(zArr, editTextBoldCursor, ly0VarArr, (byte) 9));
                    return;
                }
                return;
        }
    }

    public d5b(boolean[] zArr, yjc yjcVar, EditTextBoldCursor editTextBoldCursor, b61 b61Var, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = yjcVar;
        this.e = editTextBoldCursor;
        this.d = b61Var;
        this.f = ly0VarArr;
    }
}
