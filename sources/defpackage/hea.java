package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class hea implements TextView.OnEditorActionListener {
    public final gea a;
    public final int b;
    public final TLRPC.Reaction c;
    public final df[] d;
    public final View e;

    public hea(gea geaVar, int i, TLRPC.Reaction reaction, df[] dfVarArr, View view) {
        this.a = geaVar;
        this.b = i;
        this.c = reaction;
        this.d = dfVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        gea geaVar = this.a;
        String obj = geaVar.getText().toString();
        if (obj.length() > 12) {
            an.E3(geaVar);
            return true;
        }
        kq7.w1(this.b).D4(jm9.d(this.c), obj);
        df[] dfVarArr = this.d;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == mea.L) {
            mea.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
