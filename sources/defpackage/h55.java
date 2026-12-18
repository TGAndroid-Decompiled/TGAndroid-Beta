package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class h55 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public h55(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                m55 m55Var = (m55) obj;
                if (!z) {
                    m55Var.i(editTextBoldCursor.getText().toString());
                }
                m55Var.m();
                if (m55Var.B != z) {
                    m55Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                    if (z) {
                        i = cm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    m55Var.o.animate().cancel();
                    ImageView imageView = m55Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        m55Var.o.setAlpha(0.0f);
                        m55Var.o.setScaleX(0.6f);
                        m55Var.o.setScaleY(0.6f);
                        m55Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i83.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(i83.h).withEndAction(new d55(m55Var, (byte) 1)).start();
                    }
                }
                m55Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((co2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
