package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class d15 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public d15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                i15 i15Var = (i15) obj;
                if (!z) {
                    i15Var.i(editTextBoldCursor.getText().toString());
                }
                i15Var.m();
                if (i15Var.B != z) {
                    i15Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = i15Var.m;
                    if (z) {
                        i = bm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    i15Var.o.animate().cancel();
                    ImageView imageView = i15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        i15Var.o.setAlpha(0.0f);
                        i15Var.o.setScaleX(0.6f);
                        i15Var.o.setScaleY(0.6f);
                        i15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(f73.h).withEndAction(new z05(i15Var, (byte) 1)).start();
                    }
                }
                i15Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
