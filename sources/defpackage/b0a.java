package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b0a implements TextView.OnEditorActionListener {
    public final a0a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final id[] d;
    public final View e;

    public b0a(a0a a0aVar, int i, TLRPC.Reaction reaction, id[] idVarArr, View view) {
        this.a = a0aVar;
        this.b = i;
        this.c = reaction;
        this.d = idVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a0a a0aVar = this.a;
        String obj = a0aVar.getText().toString();
        if (obj.length() > 12) {
            hl.A3(a0aVar);
            return true;
        }
        ef7.s1(this.b).w4(k89.d(this.c), obj);
        id[] idVarArr = this.d;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
        }
        if (idVarArr[0] == g0a.I) {
            g0a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
