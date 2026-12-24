package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class sx1 implements ResultCallback, we {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sx1(wx1 wx1Var, h64 h64Var, boolean z, dv7 dv7Var, int i) {
        this.c = wx1Var;
        this.d = h64Var;
        this.b = z;
        this.e = dv7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        wx1 wx1Var = (wx1) this.c;
        h64 h64Var = (h64) this.d;
        dv7 dv7Var = (dv7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((xid) pair.second).a;
            h64 h64Var2 = wx1Var.f;
            if (h64Var2 != null && longValue == h64Var2.i(wx1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = wx1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = h64Var.k(this.b ? 1 : 0).settings.intensity;
                dv7Var.J = ((xid) pair.second).b;
                dv7Var.i();
                long j = wx1Var.B.zb;
                if (dv7Var.J != null) {
                    dv7Var.K = new Random(j).nextInt(dv7Var.J.size());
                    dv7Var.i();
                }
                dv7Var.v(i, bitmap);
                dv7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                wx1Var.i = ofFloat;
                ofFloat.addUpdateListener(new rx1(dv7Var, (byte) 2));
                wx1Var.i.setDuration(250L);
                wx1Var.i.start();
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        String charSequence;
        fg4 fg4Var = (fg4) this.c;
        bg4 bg4Var = (bg4) this.d;
        fi7 fi7Var = (fi7) this.e;
        if (bg4Var.getText().toString().length() > this.a) {
            cn.D3(bg4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {bg4Var.getText()};
        tL_textWithEntities.entities = x57.e0(fg4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        fg4Var.a(fi7Var, tL_textWithEntities, this.b);
        efVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public sx1(fg4 fg4Var, bg4 bg4Var, int i, fi7 fi7Var, boolean z) {
        this.c = fg4Var;
        this.d = bg4Var;
        this.a = i;
        this.e = fi7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
