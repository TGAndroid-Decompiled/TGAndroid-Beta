package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b3a implements TextView.OnEditorActionListener {
    public final a3a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final qd[] d;
    public final View e;

    public b3a(a3a a3aVar, int i, TLRPC.Reaction reaction, qd[] qdVarArr, View view) {
        this.a = a3aVar;
        this.b = i;
        this.c = reaction;
        this.d = qdVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a3a a3aVar = this.a;
        String obj = a3aVar.getText().toString();
        if (obj.length() > 12) {
            pl.B3(a3aVar);
            return true;
        }
        kh7.s1(this.b).x4(nb9.d(this.c), obj);
        qd[] qdVarArr = this.d;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == g3a.I) {
            g3a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
