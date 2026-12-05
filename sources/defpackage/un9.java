package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class un9 implements Runnable {
    public final byte a;
    public final zs9 b;

    public un9(zs9 zs9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                zs9 zs9Var = this.b;
                zs9Var.H = null;
                kl0 kl0Var = zs9Var.y;
                if (kl0Var != null) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = zs9Var.f.getText().toString();
                        if (!obj.equals(zs9Var.I)) {
                            kl0 kl0Var2 = zs9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) kl0Var2.b).language;
                            int i = zs9Var.J + 1;
                            zs9Var.J = i;
                            qq2 qq2Var = new qq2(zs9Var, i, kl0Var2, obj, (byte) 6);
                            nt8 nt8Var = cm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = nt8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                cm2.a.d(spannableString.toString(), b, new e92(spannableString, qq2Var, (byte) 8));
                                return;
                            } else {
                                pl.e3(new xb2(qq2Var, spannableString, (byte) 19));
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
