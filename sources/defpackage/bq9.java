package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class bq9 implements Runnable {
    public final byte a;
    public final gv9 b;

    public bq9(gv9 gv9Var, byte b) {
        this.a = b;
        this.b = gv9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                gv9 gv9Var = this.b;
                gv9Var.H = null;
                wl0 wl0Var = gv9Var.y;
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = gv9Var.f.getText().toString();
                        if (!obj.equals(gv9Var.I)) {
                            wl0 wl0Var2 = gv9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) wl0Var2.b).language;
                            int i = gv9Var.J + 1;
                            gv9Var.J = i;
                            kr2 kr2Var = new kr2(gv9Var, i, wl0Var2, obj, (byte) 6);
                            uv8 uv8Var = xm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = uv8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                xm2.a.d(spannableString.toString(), b, new l92(spannableString, kr2Var, (byte) 8));
                                return;
                            } else {
                                bm.f3(new kc2(kr2Var, spannableString, (byte) 18));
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
