package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h6b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final zkc c;
    public final l61 d;
    public final EditTextBoldCursor e;
    public final vy0[] f;

    public h6b(boolean[] zArr, zkc zkcVar, l61 l61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = zkcVar;
        this.d = l61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        l61 l61Var = this.d;
        zkc zkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    zkcVar.a(Long.valueOf(j), new j6b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    zkcVar.a(0L, new n0b(zArr, editTextBoldCursor, vy0VarArr, (byte) 9));
                    return;
                }
                return;
        }
    }

    public h6b(boolean[] zArr, zkc zkcVar, EditTextBoldCursor editTextBoldCursor, l61 l61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = zkcVar;
        this.e = editTextBoldCursor;
        this.d = l61Var;
        this.f = vy0VarArr;
    }
}
