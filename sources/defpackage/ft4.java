package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ft4 implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final wue c;
    public final sy0 d;
    public final View e;
    public final Object f;
    public final Serializable h;
    public final Context n;
    public final Object r;

    public ft4(jt4 jt4Var, ImageView imageView, wue wueVar, boolean[] zArr, int i, String str, Activity activity, gjd gjdVar) {
        this.d = jt4Var;
        this.e = imageView;
        this.c = wueVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = gjdVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        double parseDouble;
        byte b = this.a;
        Object obj = this.r;
        Context context = this.n;
        Serializable serializable = this.h;
        Object obj2 = this.f;
        View view2 = this.e;
        sy0 sy0Var = this.d;
        switch (b) {
            case 0:
                jt4 jt4Var = (jt4) sy0Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) serializable;
                Activity activity = (Activity) context;
                gjd gjdVar = (gjd) obj;
                jy0 jy0Var = jt4Var.c;
                wue wueVar = this.c;
                wx5 I = wx5.I(jy0Var, wueVar, imageView);
                boolean z2 = ((boolean[]) obj2)[0];
                int i = this.b;
                if (!z2) {
                    gjd gjdVar2 = jt4Var.k1;
                    Pattern pattern = bjf.a;
                    if ((gjdVar2 != null && gjdVar2.is_assigned_to_my_wallet) || bjf.f(i, str) != null) {
                        z = true;
                        I.l(2131231919, rf6.M0(2131750432, null), new ht4(activity, i, jt4Var, str, wueVar, (byte) 1), z);
                        I.b(2131232280, rf6.M0(2131750394, null), new it4(activity, gjdVar, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        jt4Var.w0(imageView, I, true);
                        return;
                    }
                }
                z = false;
                I.l(2131231919, rf6.M0(2131750432, null), new ht4(activity, i, jt4Var, str, wueVar, (byte) 1), z);
                I.b(2131232280, rf6.M0(2131750394, null), new it4(activity, gjdVar, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                jt4Var.w0(imageView, I, true);
                return;
            default:
                vta vtaVar = (vta) sy0Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                m08 m08Var = (m08) obj2;
                int[] iArr = (int[]) serializable;
                x0 x0Var = (x0) obj;
                Editable text = editTextBoldCursor.getText();
                try {
                    if (TextUtils.isEmpty(text)) {
                        parseDouble = 0.0d;
                    } else {
                        parseDouble = Double.parseDouble(text.toString());
                    }
                    int i2 = this.b;
                    if (parseDouble > gg7.w1(i2).r4.f3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(gg7.w1(i2).r4.f3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i3 = -iArr[0];
                        iArr[0] = i3;
                        pm.F3(i3, m08Var, null);
                        return;
                    } else if (!TextUtils.isEmpty(text) && parseDouble < gg7.w1(i2).r4.e3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(gg7.w1(i2).r4.e3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        pm.F3(i4, m08Var, null);
                        return;
                    } else if (zbi.d(l0b.v(i2, true).f) < parseDouble) {
                        new yoe(context, this.c, wk.j((long) (parseDouble * 1.0E9d), xk.b), new ud((byte) 10));
                        return;
                    } else {
                        x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                        vtaVar.dismiss();
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public ft4(vta vtaVar, EditTextBoldCursor editTextBoldCursor, int i, m08 m08Var, int[] iArr, Context context, wue wueVar, x0 x0Var) {
        this.d = vtaVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = m08Var;
        this.h = iArr;
        this.n = context;
        this.c = wueVar;
        this.r = x0Var;
    }
}
