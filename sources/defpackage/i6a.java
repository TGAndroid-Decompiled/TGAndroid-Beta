package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class i6a implements TextView.OnEditorActionListener {
    public final h6a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ze[] d;
    public final View e;

    public i6a(h6a h6aVar, int i, TLRPC.Reaction reaction, ze[] zeVarArr, View view) {
        this.a = h6aVar;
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
        h6a h6aVar = this.a;
        String obj = h6aVar.getText().toString();
        if (obj.length() > 12) {
            nm.E3(h6aVar);
            return true;
        }
        mk7.w1(this.b).B4(af9.e(this.c), obj);
        ze[] zeVarArr = this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == m6a.L) {
            m6a.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
