package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class pw0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final hw3 c;
    public final ce d;

    public pw0(boolean[] zArr, JsPromptResult jsPromptResult, hw3 hw3Var, ce ceVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = hw3Var;
        this.d = ceVar;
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
