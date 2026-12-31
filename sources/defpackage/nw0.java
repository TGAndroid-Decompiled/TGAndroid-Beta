package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class nw0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final xv3 c;
    public final bf d;

    public nw0(boolean[] zArr, JsPromptResult jsPromptResult, xv3 xv3Var, bf bfVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = xv3Var;
        this.d = bfVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        boolean[] zArr = this.a;
        if (!zArr[0]) {
            zArr[0] = true;
            this.b.confirm(this.c.getText().toString());
            this.d.dismiss();
        }
        return true;
    }
}
