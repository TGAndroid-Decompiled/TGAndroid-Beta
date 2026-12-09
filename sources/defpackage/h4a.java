package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class h4a implements TextView.OnEditorActionListener {
    public final g4a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final de[] d;
    public final View e;

    public h4a(g4a g4aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = g4aVar;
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
        g4a g4aVar = this.a;
        String obj = g4aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(g4aVar);
            return true;
        }
        xi7.s1(this.b).x4(bd9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == m4a.I) {
            m4a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
