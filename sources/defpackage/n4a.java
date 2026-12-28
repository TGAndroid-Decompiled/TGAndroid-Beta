package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class n4a implements TextView.OnEditorActionListener {
    public final m4a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ze[] d;
    public final View e;

    public n4a(m4a m4aVar, int i, TLRPC.Reaction reaction, ze[] zeVarArr, View view) {
        this.a = m4aVar;
        this.b = i;
        this.c = reaction;
        this.d = zeVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        m4a m4aVar = this.a;
        String obj = m4aVar.getText().toString();
        if (obj.length() > 12) {
            nm.E3(m4aVar);
            return true;
        }
        gj7.w1(this.b).D4(id9.e(this.c), obj);
        ze[] zeVarArr = this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == r4a.L) {
            r4a.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
