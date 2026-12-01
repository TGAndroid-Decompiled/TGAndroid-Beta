package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class ul9 implements Runnable {
    public final byte a;
    public final ar9 b;

    public ul9(ar9 ar9Var, byte b) {
        this.a = b;
        this.b = ar9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                ar9 ar9Var = this.b;
                ar9Var.H = null;
                xk0 xk0Var = ar9Var.y;
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = ar9Var.f.getText().toString();
                        if (!obj.equals(ar9Var.I)) {
                            xk0 xk0Var2 = ar9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) xk0Var2.b).language;
                            int i = ar9Var.J + 1;
                            ar9Var.J = i;
                            cq2 cq2Var = new cq2(ar9Var, i, xk0Var2, obj, (byte) 6);
                            kr8 kr8Var = pl2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = kr8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                pl2.a.d(spannableString.toString(), b, new r82(spannableString, cq2Var, (byte) 8));
                                return;
                            } else {
                                gl.d3(new kb2(cq2Var, spannableString, (byte) 19));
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
