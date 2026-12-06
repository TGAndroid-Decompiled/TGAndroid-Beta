package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class fo9 implements Runnable {
    public final byte a;
    public final kt9 b;

    public fo9(kt9 kt9Var, byte b) {
        this.a = b;
        this.b = kt9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                kt9 kt9Var = this.b;
                kt9Var.H = null;
                ql0 ql0Var = kt9Var.y;
                if (ql0Var != null) {
                    TL_iv.PageBlock pageBlock = ql0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = kt9Var.f.getText().toString();
                        if (!obj.equals(kt9Var.I)) {
                            ql0 ql0Var2 = kt9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) ql0Var2.b).language;
                            int i = kt9Var.J + 1;
                            kt9Var.J = i;
                            uq2 uq2Var = new uq2(kt9Var, i, ql0Var2, obj, (byte) 6);
                            tt8 tt8Var = hm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = tt8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                hm2.a.d(spannableString.toString(), b, new j92(spannableString, uq2Var, (byte) 8));
                                return;
                            } else {
                                ul.e3(new cc2(uq2Var, spannableString, (byte) 19));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
