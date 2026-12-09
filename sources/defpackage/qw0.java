package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class qw0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final jw3 c;
    public final de d;

    public qw0(boolean[] zArr, JsPromptResult jsPromptResult, jw3 jw3Var, de deVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = jw3Var;
        this.d = deVar;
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
