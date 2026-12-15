package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class e15 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public e15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                j15 j15Var = (j15) obj;
                if (!z) {
                    j15Var.i(editTextBoldCursor.getText().toString());
                }
                j15Var.m();
                if (j15Var.B != z) {
                    j15Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                    if (z) {
                        i = bm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    j15Var.o.animate().cancel();
                    ImageView imageView = j15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        j15Var.o.setAlpha(0.0f);
                        j15Var.o.setScaleX(0.6f);
                        j15Var.o.setScaleY(0.6f);
                        j15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new a15(j15Var, (byte) 1)).start();
                    }
                }
                j15Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
