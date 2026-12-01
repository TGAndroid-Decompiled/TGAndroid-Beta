package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class e1a implements TextView.OnEditorActionListener {
    public final d1a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final hd[] d;
    public final View e;

    public e1a(d1a d1aVar, int i, TLRPC.Reaction reaction, hd[] hdVarArr, View view) {
        this.a = d1aVar;
        this.b = i;
        this.c = reaction;
        this.d = hdVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        d1a d1aVar = this.a;
        String obj = d1aVar.getText().toString();
        if (obj.length() > 12) {
            gl.A3(d1aVar);
            return true;
        }
        fg7.s1(this.b).w4(m99.d(this.c), obj);
        hd[] hdVarArr = this.d;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == j1a.I) {
            j1a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
