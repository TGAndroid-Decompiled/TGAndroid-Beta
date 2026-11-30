package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class uk9 implements Runnable {
    public final byte a;
    public final aq9 b;

    public uk9(aq9 aq9Var, byte b) {
        this.a = b;
        this.b = aq9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                aq9 aq9Var = this.b;
                aq9Var.H = null;
                mk0 mk0Var = aq9Var.y;
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = aq9Var.f.getText().toString();
                        if (!obj.equals(aq9Var.I)) {
                            mk0 mk0Var2 = aq9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) mk0Var2.b).language;
                            int i = aq9Var.J + 1;
                            aq9Var.J = i;
                            jp2 jp2Var = new jp2(aq9Var, i, mk0Var2, obj, (byte) 6);
                            jq8 jq8Var = wk2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = jq8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                wk2.a.d(spannableString.toString(), b, new x72(spannableString, jp2Var, (byte) 8));
                                return;
                            } else {
                                hl.d3(new ma2(jp2Var, spannableString, (byte) 20));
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
