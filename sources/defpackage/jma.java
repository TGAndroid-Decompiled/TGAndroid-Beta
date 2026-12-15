package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class jma implements View.OnClickListener {
    public final byte a;
    public final qna b;

    public jma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 0:
                qnaVar.K0(true);
                return;
            case 1:
                yi2 yi2Var = qnaVar.V1;
                yi2Var.a(!yi2Var.a.q, true);
                qnaVar.Q0();
                return;
            case 2:
                o8 o8Var = qnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    qnaVar.A2.d(true);
                }
                qnaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = qnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    qnaVar.A2.d(true);
                }
                qnaVar.K0(true);
                return;
            case 4:
                String[] strArr = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr[0] != null) {
                        qnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && qnaVar.c2) {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        qnaVar.getContext();
                        qnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr2[0] != null) {
                        qnaVar.dismiss();
                        if (strArr2[0] == null && qnaVar.c2) {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        qnaVar.getContext();
                        qnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr3[0] != null) {
                        qnaVar.dismiss();
                        if (strArr3[0] == null && qnaVar.c2) {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            return;
                        }
                        qnaVar.getContext();
                        qnaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
