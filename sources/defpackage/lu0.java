package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class lu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public lu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        gd7 gd7Var;
        kca kcaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ou0 ou0Var = ((ru0) obj).Z;
                if (z) {
                    f = 1.0f;
                }
                ou0Var.b(f, f, true);
                return;
            case 1:
                ou0 ou0Var2 = ((yk1) obj).N0;
                if (z) {
                    f = 1.0f;
                }
                ou0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((mo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((oo2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                ia2 ia2Var = (ia2) obj;
                if (z) {
                    ia2Var.L(true);
                    Runnable runnable = ia2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                ia2Var.K();
                return;
            case 5:
                zm3 zm3Var = (zm3) obj;
                if (z) {
                    zm3Var.c0.b(true);
                    return;
                }
                return;
            case 6:
                po6 po6Var = ((bm6) obj).d0;
                if (z) {
                    po6Var.c.setEditText((EditText) view);
                    po6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                f38 f38Var = (f38) obj;
                if (z) {
                    f = 1.0f;
                }
                f38Var.b(f, f, true);
                return;
            case 8:
                f38 f38Var2 = ((jm6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                f38Var2.b(f, f, true);
                return;
            case 9:
                f38 f38Var3 = ((qm6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                f38Var3.b(f, f, true);
                return;
            case 10:
                po6 po6Var2 = ((tm6) obj).H;
                if (z) {
                    po6Var2.c.setEditText((EditText) view);
                    po6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                f38 f38Var4 = ((en6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                f38Var4.b(f, f, true);
                return;
            case 12:
                po6 po6Var3 = ((un6) obj).y0;
                if (z) {
                    po6Var3.c.setEditText((EditText) view);
                    po6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                f38 f38Var5 = ((oo6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                f38Var5.b(f, f, true);
                return;
            case 14:
                ((gd7) obj).n1.c(z, !TextUtils.isEmpty(gd7Var.o1.getText()));
                return;
            case 15:
                st7 st7Var = (st7) obj;
                if (z && st7Var.H != null) {
                    st7Var.Y1(true);
                    st7Var.H.setCloseButtonVisible(true);
                    if (!st7Var.H.r.isFocused()) {
                        st7Var.H.r.requestFocus();
                    }
                    nm.J3(st7Var.H.r);
                    return;
                }
                return;
            case 16:
                f38 f38Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                f38Var6.b(f, f, true);
                return;
            case 17:
                ((hu9) obj).o(z);
                return;
            case 18:
                ((kca) obj).k1.c(z, !TextUtils.isEmpty(kcaVar.l1.getText()));
                return;
            case 19:
                jge jgeVar = ((zle) obj).d;
                if (z) {
                    jgeVar.setText(nm.X2(ki6.M0(2131743633, null)));
                    return;
                } else {
                    jgeVar.setText(nm.X2(ki6.M0(2131743634, null)));
                    return;
                }
            case 20:
                q2f q2fVar = (q2f) obj;
                if (z) {
                    q2fVar.e0.setEditText((EditText) view);
                    q2fVar.e0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                psf psfVar = (psf) obj;
                if (z) {
                    psfVar.setError(false);
                    psfVar.e();
                    String lowerCase = psfVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        psfVar.a();
                    } else {
                        psfVar.f(lowerCase);
                    }
                } else {
                    psfVar.a();
                    if (!psfVar.w && !psfVar.b()) {
                        psfVar.setError(true);
                    }
                }
                psfVar.d();
                return;
        }
    }
}
