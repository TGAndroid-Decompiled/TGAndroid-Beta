package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p9b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final vpc c;
    public final l61 d;
    public final EditTextBoldCursor e;
    public final ry0[] f;

    public p9b(boolean[] zArr, vpc vpcVar, l61 l61Var, EditTextBoldCursor editTextBoldCursor, ry0[] ry0VarArr) {
        this.b = zArr;
        this.c = vpcVar;
        this.d = l61Var;
        this.e = editTextBoldCursor;
        this.f = ry0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        ry0[] ry0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        l61 l61Var = this.d;
        vpc vpcVar = this.c;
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
                    vpcVar.a(Long.valueOf(j), new r9b(editTextBoldCursor, ry0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    vpcVar.a(0L, new dra(zArr, editTextBoldCursor, ry0VarArr, (byte) 20));
                    return;
                }
                return;
        }
    }

    public p9b(boolean[] zArr, vpc vpcVar, EditTextBoldCursor editTextBoldCursor, l61 l61Var, ry0[] ry0VarArr) {
        this.b = zArr;
        this.c = vpcVar;
        this.e = editTextBoldCursor;
        this.d = l61Var;
        this.f = ry0VarArr;
    }
}
