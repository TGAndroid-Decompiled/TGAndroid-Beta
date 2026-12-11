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
        oc7 oc7Var;
        yba ybaVar;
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
                fu0 fu0Var2 = ((sk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                fu0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((qo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((so2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                la2 la2Var = (la2) obj;
                if (z) {
                    la2Var.L(true);
                    Runnable runnable = la2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                la2Var.K();
                return;
            case 5:
                am3 am3Var = (am3) obj;
                if (z) {
                    am3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                nn6 nn6Var = ((zk6) obj).a0;
                if (z) {
                    nn6Var.c.setEditText((EditText) view);
                    nn6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                r18 r18Var = (r18) obj;
                if (z) {
                    f = 1.0f;
                }
                r18Var.b(f, f, true);
                return;
            case 8:
                r18 r18Var2 = ((hl6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                r18Var2.b(f, f, true);
                return;
            case 9:
                r18 r18Var3 = ((ol6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                r18Var3.b(f, f, true);
                return;
            case 10:
                nn6 nn6Var2 = ((sl6) obj).E;
                if (z) {
                    nn6Var2.c.setEditText((EditText) view);
                    nn6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                r18 r18Var4 = ((cm6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                r18Var4.b(f, f, true);
                return;
            case 12:
                nn6 nn6Var3 = ((qm6) obj).v0;
                if (z) {
                    nn6Var3.c.setEditText((EditText) view);
                    nn6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                r18 r18Var5 = ((mn6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                r18Var5.b(f, f, true);
                return;
            case 14:
                ((oc7) obj).k1.c(z, !TextUtils.isEmpty(oc7Var.l1.getText()));
                return;
            case 15:
                ms7 ms7Var = (ms7) obj;
                if (z && ms7Var.E != null) {
                    ms7Var.S1(true);
                    ms7Var.E.setCloseButtonVisible(true);
                    if (!ms7Var.E.r.isFocused()) {
                        ms7Var.E.r.requestFocus();
                    }
                    am.H3(ms7Var.E.r);
                    return;
                }
                return;
            case 16:
                r18 r18Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                r18Var6.b(f, f, true);
                return;
            case 17:
                ((xt9) obj).o(z);
                return;
            case 18:
                ((yba) obj).h1.c(z, !TextUtils.isEmpty(ybaVar.i1.getText()));
                return;
            case 19:
                rtb rtbVar = ((hzb) obj).d;
                if (z) {
                    rtbVar.setText(am.V2(jh6.M0(2131743756, null)));
                    return;
                } else {
                    rtbVar.setText(am.V2(jh6.M0(2131743757, null)));
                    return;
                }
            case 20:
                tfc tfcVar = (tfc) obj;
                if (z) {
                    tfcVar.b0.setEditText((EditText) view);
                    tfcVar.b0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                t3d t3dVar = (t3d) obj;
                if (z) {
                    t3dVar.setError(false);
                    t3dVar.e();
                    String lowerCase = t3dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        t3dVar.a();
                    } else {
                        t3dVar.f(lowerCase);
                    }
                } else {
                    t3dVar.a();
                    if (!t3dVar.w && !t3dVar.b()) {
                        t3dVar.setError(true);
                    }
                }
                t3dVar.d();
                return;
        }
    }
}
