package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class l65 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public l65(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                q65 q65Var = (q65) obj;
                if (!z) {
                    q65Var.i(editTextBoldCursor.getText().toString());
                }
                q65Var.m();
                if (q65Var.B != z) {
                    q65Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                    if (z) {
                        i = cn.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    q65Var.o.animate().cancel();
                    ImageView imageView = q65Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        q65Var.o.setAlpha(0.0f);
                        q65Var.o.setScaleX(0.6f);
                        q65Var.o.setScaleY(0.6f);
                        q65Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(k93.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(k93.h).withEndAction(new h65(q65Var, (byte) 1)).start();
                    }
                }
                q65Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((cp2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
