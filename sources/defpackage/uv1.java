package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class uv1 implements ResultCallback, re {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uv1(wv1 wv1Var, x24 x24Var, boolean z, wn7 wn7Var, int i) {
        this.c = wv1Var;
        this.d = x24Var;
        this.b = z;
        this.e = wn7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        wv1 wv1Var = (wv1) this.c;
        x24 x24Var = (x24) this.d;
        wn7 wn7Var = (wn7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((qsf) pair.second).a;
            x24 x24Var2 = wv1Var.f;
            if (x24Var2 != null && longValue == x24Var2.i(wv1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = wv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = x24Var.k(this.b ? 1 : 0).settings.intensity;
                wn7Var.J = ((qsf) pair.second).b;
                wn7Var.i();
                long j = wv1Var.B.Ab;
                if (wn7Var.J != null) {
                    wn7Var.K = new Random(j).nextInt(wn7Var.J.size());
                    wn7Var.i();
                }
                wn7Var.v(i, bitmap);
                wn7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                wv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new sv1(wn7Var, (byte) 2));
                wv1Var.i.setDuration(250L);
                wv1Var.i.start();
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        String charSequence;
        ic4 ic4Var = (ic4) this.c;
        ec4 ec4Var = (ec4) this.d;
        xa7 xa7Var = (xa7) this.e;
        if (ec4Var.getText().toString().length() > this.a) {
            nm.E3(ec4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ec4Var.getText()};
        tL_textWithEntities.entities = sy6.e0(ic4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ic4Var.a(xa7Var, tL_textWithEntities, this.b);
        zeVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public uv1(ic4 ic4Var, ec4 ec4Var, int i, xa7 xa7Var, boolean z) {
        this.c = ic4Var;
        this.d = ec4Var;
        this.a = i;
        this.e = xa7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
