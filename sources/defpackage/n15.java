package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class n15 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public n15(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                s15 s15Var = (s15) obj;
                if (!z) {
                    s15Var.i(editTextBoldCursor.getText().toString());
                }
                s15Var.m();
                if (s15Var.B != z) {
                    s15Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                    if (z) {
                        i = bm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    s15Var.o.animate().cancel();
                    ImageView imageView = s15Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        s15Var.o.setAlpha(0.0f);
                        s15Var.o.setScaleX(0.6f);
                        s15Var.o.setScaleY(0.6f);
                        s15Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(a73.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(a73.h).withEndAction(new j15(s15Var, (byte) 1)).start();
                    }
                }
                s15Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((ym2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
