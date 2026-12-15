package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class h5a implements TextView.OnEditorActionListener {
    public final g5a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final de[] d;
    public final View e;

    public h5a(g5a g5aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = g5aVar;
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
        g5a g5aVar = this.a;
        String obj = g5aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(g5aVar);
            return true;
        }
        mj7.s1(this.b).x4(yd9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == m5a.I) {
            m5a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
