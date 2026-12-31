package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class sz4 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public sz4(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                xz4 xz4Var = (xz4) obj;
                if (!z) {
                    xz4Var.i(editTextBoldCursor.getText().toString());
                }
                xz4Var.m();
                if (xz4Var.B != z) {
                    xz4Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                    if (z) {
                        i = pm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    xz4Var.o.animate().cancel();
                    ImageView imageView = xz4Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        xz4Var.o.setAlpha(0.0f);
                        xz4Var.o.setScaleX(0.6f);
                        xz4Var.o.setScaleY(0.6f);
                        xz4Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t43.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(t43.h).withEndAction(new oz4(xz4Var, (byte) 1)).start();
                    }
                }
                xz4Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((vk2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
