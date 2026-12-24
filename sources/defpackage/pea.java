package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class pea implements TextView.OnEditorActionListener {
    public final oea a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ef[] d;
    public final View e;

    public pea(oea oeaVar, int i, TLRPC.Reaction reaction, ef[] efVarArr, View view) {
        this.a = oeaVar;
        this.b = i;
        this.c = reaction;
        this.d = efVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        oea oeaVar = this.a;
        String obj = oeaVar.getText().toString();
        if (obj.length() > 12) {
            cn.D3(oeaVar);
            return true;
        }
        pq7.v1(this.b).B4(pm9.d(this.c), obj);
        ef[] efVarArr = this.d;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == uea.L) {
            uea.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
