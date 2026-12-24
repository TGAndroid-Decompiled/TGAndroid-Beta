package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nhb implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final dyc c;
    public final f81 d;
    public final EditTextBoldCursor e;
    public final i01[] f;

    public nhb(boolean[] zArr, dyc dycVar, f81 f81Var, EditTextBoldCursor editTextBoldCursor, i01[] i01VarArr) {
        this.b = zArr;
        this.c = dycVar;
        this.d = f81Var;
        this.e = editTextBoldCursor;
        this.f = i01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        i01[] i01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        f81 f81Var = this.d;
        dyc dycVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    f81Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    dycVar.a(Long.valueOf(j), new phb(editTextBoldCursor, i01VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    f81Var.setLoading(true);
                    dycVar.a(0L, new sta(zArr, editTextBoldCursor, i01VarArr, (byte) 22));
                    return;
                }
                return;
        }
    }

    public nhb(boolean[] zArr, dyc dycVar, EditTextBoldCursor editTextBoldCursor, f81 f81Var, i01[] i01VarArr) {
        this.b = zArr;
        this.c = dycVar;
        this.e = editTextBoldCursor;
        this.d = f81Var;
        this.f = i01VarArr;
    }
}
