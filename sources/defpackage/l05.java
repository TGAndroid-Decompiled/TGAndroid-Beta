package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class l05 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public l05(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                q05 q05Var = (q05) obj;
                if (!z) {
                    q05Var.i(editTextBoldCursor.getText().toString());
                }
                q05Var.m();
                if (q05Var.B != z) {
                    q05Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                    if (z) {
                        i = am.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    q05Var.o.animate().cancel();
                    ImageView imageView = q05Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        q05Var.o.setAlpha(0.0f);
                        q05Var.o.setScaleX(0.6f);
                        q05Var.o.setScaleY(0.6f);
                        q05Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(r63.h).withEndAction(new h05(q05Var, (byte) 1)).start();
                    }
                }
                q05Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((nm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
