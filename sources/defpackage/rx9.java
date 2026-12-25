package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class rx9 implements Runnable {
    public final byte a;
    public final v2a b;

    public rx9(v2a v2aVar, byte b) {
        this.a = b;
        this.b = v2aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                v2a v2aVar = this.b;
                v2aVar.K = null;
                mn0 mn0Var = v2aVar.y;
                if (mn0Var != null) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = v2aVar.f.getText().toString();
                        if (!obj.equals(v2aVar.L)) {
                            mn0 mn0Var2 = v2aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) mn0Var2.b).language;
                            int i = v2aVar.M + 1;
                            v2aVar.M = i;
                            qt2 qt2Var = new qt2(v2aVar, i, mn0Var2, obj, (byte) 6);
                            c39 c39Var = ap2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = c39.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                ap2.a.e(spannableString.toString(), b, new jb2(spannableString, qt2Var, (byte) 8));
                                return;
                            } else {
                                cn.g3(new je2(qt2Var, spannableString, (byte) 20));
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
