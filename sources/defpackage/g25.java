package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class g25 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;
    public final EditTextBoldCursor c;

    public g25(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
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
                m25 m25Var = (m25) obj;
                if (!z) {
                    m25Var.i(editTextBoldCursor.getText().toString());
                }
                m25Var.m();
                if (m25Var.B != z) {
                    m25Var.B = z;
                    EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                    if (z) {
                        i = nm.M(28.0f);
                    } else {
                        i = 0;
                    }
                    editTextBoldCursor2.setPadding(0, 0, i, 0);
                    m25Var.o.animate().cancel();
                    ImageView imageView = m25Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        m25Var.o.setAlpha(0.0f);
                        m25Var.o.setScaleX(0.6f);
                        m25Var.o.setScaleY(0.6f);
                        m25Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(h63.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(h63.h).withEndAction(new c25(m25Var, (byte) 1)).start();
                    }
                }
                m25Var.l();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((hm2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                return;
        }
    }
}
