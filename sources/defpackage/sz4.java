package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sz4 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final krd c;
    public final d01 d;
    public final View e;
    public final Object f;
    public final Serializable h;
    public final Context n;
    public final Object r;

    public sz4(wz4 wz4Var, ImageView imageView, krd krdVar, boolean[] zArr, int i, String str, Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo) {
        this.d = wz4Var;
        this.e = imageView;
        this.c = krdVar;
        this.f = zArr;
        this.b = i;
        this.h = str;
        this.n = activity;
        this.r = tL_collectibleInfo;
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
        d01 d01Var = this.d;
        switch (b) {
            case 0:
                wz4 wz4Var = (wz4) d01Var;
                ImageView imageView = (ImageView) view2;
                String str = (String) serializable;
                Activity activity = (Activity) context;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                uz0 uz0Var = wz4Var.c;
                krd krdVar = this.c;
                y66 I = y66.I(uz0Var, krdVar, imageView);
                boolean z2 = ((boolean[]) obj2)[0];
                int i = this.b;
                if (!z2) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = wz4Var.k1;
                    Pattern pattern = tge.a;
                    if ((tL_collectibleInfo2 != null && tL_collectibleInfo2.is_assigned_to_my_wallet) || tge.f(i, str) != null) {
                        z = true;
                        I.l(2131231919, qo6.M0(2131750432, null), new uz4(activity, i, wz4Var, str, krdVar, (byte) 1), z);
                        I.b(2131232280, qo6.M0(2131750394, null), new vz4(activity, tL_collectibleInfo, (byte) 1), false);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        wz4Var.x0(imageView, I, true);
                        return;
                    }
                }
                z = false;
                I.l(2131231919, qo6.M0(2131750432, null), new uz4(activity, i, wz4Var, str, krdVar, (byte) 1), z);
                I.b(2131232280, qo6.M0(2131750394, null), new vz4(activity, tL_collectibleInfo, (byte) 1), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                wz4Var.x0(imageView, I, true);
                return;
            default:
                u9b u9bVar = (u9b) d01Var;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view2;
                wa8 wa8Var = (wa8) obj2;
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
                    if (parseDouble > kq7.w1(i2).r4.e3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(kq7.w1(i2).r4.e3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i3 = -iArr[0];
                        iArr[0] = i3;
                        an.F3(i3, wa8Var, null);
                        return;
                    } else if (!TextUtils.isEmpty(text) && parseDouble < kq7.w1(i2).r4.d3.f() / 1.0E9d) {
                        editTextBoldCursor.setText(Double.toString(kq7.w1(i2).r4.d3.f() / 1.0E9d));
                        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                        int i4 = -iArr[0];
                        iArr[0] = i4;
                        an.F3(i4, wa8Var, null);
                        return;
                    } else if (sgb.v(i2, true).f.toDouble() < parseDouble) {
                        new hld(context, this.c, hl.j((long) (parseDouble * 1.0E9d), il.b), new wd((byte) 10));
                        return;
                    } else {
                        x0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                        u9bVar.dismiss();
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
        }
    }

    public sz4(u9b u9bVar, EditTextBoldCursor editTextBoldCursor, int i, wa8 wa8Var, int[] iArr, Context context, krd krdVar, x0 x0Var) {
        this.d = u9bVar;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = wa8Var;
        this.h = iArr;
        this.n = context;
        this.c = krdVar;
        this.r = x0Var;
    }
}
