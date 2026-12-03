package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u1a implements TextView.OnEditorActionListener {
    public final t1a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final pd[] d;
    public final View e;

    public u1a(t1a t1aVar, int i, TLRPC.Reaction reaction, pd[] pdVarArr, View view) {
        this.a = t1aVar;
        this.b = i;
        this.c = reaction;
        this.d = pdVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        t1a t1aVar = this.a;
        String obj = t1aVar.getText().toString();
        if (obj.length() > 12) {
            ol.A3(t1aVar);
            return true;
        }
        yg7.s1(this.b).v4(ea9.d(this.c), obj);
        pd[] pdVarArr = this.d;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == z1a.I) {
            z1a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
