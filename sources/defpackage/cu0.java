package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class cu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public cu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        ld7 ld7Var;
        cda cdaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                fu0 fu0Var = ((ju0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                fu0Var.b(f, f, true);
                return;
            case 1:
                fu0 fu0Var2 = ((vk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                fu0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((cp2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((ep2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                oa2 oa2Var = (oa2) obj;
                if (z) {
                    oa2Var.L(true);
                    Runnable runnable = oa2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                oa2Var.K();
                return;
            case 5:
                nm3 nm3Var = (nm3) obj;
                if (z) {
                    nm3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                io6 io6Var = ((vl6) obj).a0;
                if (z) {
                    io6Var.c.setEditText((EditText) view);
                    io6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                t28 t28Var = (t28) obj;
                if (z) {
                    f = 1.0f;
                }
                t28Var.b(f, f, true);
                return;
            case 8:
                t28 t28Var2 = ((dm6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                t28Var2.b(f, f, true);
                return;
            case 9:
                t28 t28Var3 = ((km6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                t28Var3.b(f, f, true);
                return;
            case 10:
                io6 io6Var2 = ((om6) obj).E;
                if (z) {
                    io6Var2.c.setEditText((EditText) view);
                    io6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                t28 t28Var4 = ((ym6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                t28Var4.b(f, f, true);
                return;
            case 12:
                io6 io6Var3 = ((mn6) obj).v0;
                if (z) {
                    io6Var3.c.setEditText((EditText) view);
                    io6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                t28 t28Var5 = ((ho6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                t28Var5.b(f, f, true);
                return;
            case 14:
                ((ld7) obj).k1.c(z, !TextUtils.isEmpty(ld7Var.l1.getText()));
                return;
            case 15:
                jt7 jt7Var = (jt7) obj;
                if (z && jt7Var.E != null) {
                    jt7Var.R1(true);
                    jt7Var.E.setCloseButtonVisible(true);
                    if (!jt7Var.E.r.isFocused()) {
                        jt7Var.E.r.requestFocus();
                    }
                    bm.H3(jt7Var.E.r);
                    return;
                }
                return;
            case 16:
                t28 t28Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                t28Var6.b(f, f, true);
                return;
            case 17:
                ((cv9) obj).o(z);
                return;
            case 18:
                ((cda) obj).h1.c(z, !TextUtils.isEmpty(cdaVar.i1.getText()));
                return;
            case 19:
                fvb fvbVar = ((y0c) obj).d;
                if (z) {
                    fvbVar.setText(bm.V2(fi6.M0(2131743740, null)));
                    return;
                } else {
                    fvbVar.setText(bm.V2(fi6.M0(2131743741, null)));
                    return;
                }
            case 20:
                mhc mhcVar = (mhc) obj;
                if (z) {
                    mhcVar.b0.setEditText((EditText) view);
                    mhcVar.b0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                m5d m5dVar = (m5d) obj;
                if (z) {
                    m5dVar.setError(false);
                    m5dVar.e();
                    String lowerCase = m5dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        m5dVar.a();
                    } else {
                        m5dVar.f(lowerCase);
                    }
                } else {
                    m5dVar.a();
                    if (!m5dVar.w && !m5dVar.b()) {
                        m5dVar.setError(true);
                    }
                }
                m5dVar.d();
                return;
        }
    }
}
