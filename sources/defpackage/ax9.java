package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
public final class ax9 implements Runnable {
    public final byte a;
    public final g2a b;

    public ax9(g2a g2aVar, byte b) {
        this.a = b;
        this.b = g2aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                return;
            default:
                g2a g2aVar = this.b;
                g2aVar.K = null;
                mm0 mm0Var = g2aVar.y;
                if (mm0Var != null) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = g2aVar.f.getText().toString();
                        if (!obj.equals(g2aVar.L)) {
                            mm0 mm0Var2 = g2aVar.y;
                            String str = ((TL_iv.pageBlockPreformatted) mm0Var2.b).language;
                            int i = g2aVar.M + 1;
                            g2aVar.M = i;
                            ps2 ps2Var = new ps2(g2aVar, i, mm0Var2, obj, (byte) 6);
                            p29 p29Var = ao2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = p29.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                ao2.a.d(spannableString.toString(), b, new oa2(spannableString, ps2Var, (byte) 8));
                                return;
                            } else {
                                cm.f3(new nd2(ps2Var, spannableString, (byte) 19));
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
