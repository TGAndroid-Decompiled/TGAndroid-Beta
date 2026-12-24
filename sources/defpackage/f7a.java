package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class f7a implements TextView.OnEditorActionListener {
    public final e7a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final de[] d;
    public final View e;

    public f7a(e7a e7aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = e7aVar;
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
        e7a e7aVar = this.a;
        String obj = e7aVar.getText().toString();
        if (obj.length() > 12) {
            bm.D3(e7aVar);
            return true;
        }
        pk7.u1(this.b).z4(vf9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == k7a.I) {
            k7a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
