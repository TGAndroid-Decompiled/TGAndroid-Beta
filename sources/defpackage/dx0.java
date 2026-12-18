package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class dx0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final lz3 c;
    public final ee d;

    public dx0(boolean[] zArr, JsPromptResult jsPromptResult, lz3 lz3Var, ee eeVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = lz3Var;
        this.d = eeVar;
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
