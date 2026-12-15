package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class d5a implements TextView.OnEditorActionListener {
    public final c5a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final de[] d;
    public final View e;

    public d5a(c5a c5aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = c5aVar;
        this.b = i;
        this.c = reaction;
        this.d = deVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        c5a c5aVar = this.a;
        String obj = c5aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(c5aVar);
            return true;
        }
        ij7.s1(this.b).x4(ud9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == i5a.I) {
            i5a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
