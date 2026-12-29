package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class h25 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public h25(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = obj;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        int i;
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                n25 n25Var = (n25) obj;
                if (!z) {
                    n25Var.i(editTextBoldCursor.getText().toString());
                }
                n25Var.m();
                if (n25Var.B != z) {
                    n25Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                    if (z) {
                        i = nm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    n25Var.o.animate().cancel();
                    ImageView imageView = n25Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        n25Var.o.setAlpha(0.0f);
                        n25Var.o.setScaleX(0.6f);
                        n25Var.o.setScaleY(0.6f);
                        n25Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(i63.h).withEndAction(new d25(n25Var, (byte) 1)).start();
                    }
                }
                n25Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((im2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
