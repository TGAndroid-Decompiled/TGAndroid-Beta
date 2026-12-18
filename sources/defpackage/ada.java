package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ada implements TextView.OnEditorActionListener {
    public final zca a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ee[] d;
    public final View e;

    public ada(zca zcaVar, int i, TLRPC.Reaction reaction, ee[] eeVarArr, View view) {
        this.a = zcaVar;
        this.b = i;
        this.c = reaction;
        this.d = eeVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        zca zcaVar = this.a;
        String obj = zcaVar.getText().toString();
        if (obj.length() > 12) {
            cm.C3(zcaVar);
            return true;
        }
        ep7.s1(this.b).x4(vk9.d(this.c), obj);
        ee[] eeVarArr = this.d;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (eeVarArr[0] == fda.L) {
            fda.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
