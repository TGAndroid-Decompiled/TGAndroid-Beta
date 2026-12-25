package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class by0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final r04 c;
    public final ef d;

    public by0(boolean[] zArr, JsPromptResult jsPromptResult, r04 r04Var, ef efVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = r04Var;
        this.d = efVar;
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
