package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class nj9 implements Runnable {
    public final byte a;
    public final so9 b;

    public nj9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                so9 so9Var = this.b;
                so9Var.H = null;
                mk0 mk0Var = so9Var.y;
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = so9Var.f.getText().toString();
                        if (!obj.equals(so9Var.I)) {
                            mk0 mk0Var2 = so9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) mk0Var2.b).language;
                            int i = so9Var.J + 1;
                            so9Var.J = i;
                            ip2 ip2Var = new ip2(so9Var, i, mk0Var2, obj, (byte) 6);
                            bp8 bp8Var = vk2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = bp8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                vk2.a.d(spannableString.toString(), b, new w72(spannableString, ip2Var, (byte) 8));
                                return;
                            } else {
                                gl.d3(new la2(ip2Var, spannableString, (byte) 20));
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
