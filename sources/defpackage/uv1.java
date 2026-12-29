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

    public uv1(wv1 wv1Var, y24 y24Var, boolean z, bp7 bp7Var, int i) {
        this.c = wv1Var;
        this.d = y24Var;
        this.b = z;
        this.e = bp7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        wv1 wv1Var = (wv1) this.c;
        y24 y24Var = (y24) this.d;
        bp7 bp7Var = (bp7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((kwf) pair.second).a;
            y24 y24Var2 = wv1Var.f;
            if (y24Var2 != null && longValue == y24Var2.i(wv1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = wv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = y24Var.k(this.b ? 1 : 0).settings.intensity;
                bp7Var.J = ((kwf) pair.second).b;
                bp7Var.i();
                long j = wv1Var.B.Ab;
                if (bp7Var.J != null) {
                    bp7Var.K = new Random(j).nextInt(bp7Var.J.size());
                    bp7Var.i();
                }
                bp7Var.v(i, bitmap);
                bp7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                wv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new sv1(bp7Var, (byte) 2));
                wv1Var.i.setDuration(250L);
                wv1Var.i.start();
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        String charSequence;
        jc4 jc4Var = (jc4) this.c;
        fc4 fc4Var = (fc4) this.d;
        dc7 dc7Var = (dc7) this.e;
        if (fc4Var.getText().toString().length() > this.a) {
            nm.E3(fc4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {fc4Var.getText()};
        tL_textWithEntities.entities = zz6.e0(jc4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        jc4Var.a(dc7Var, tL_textWithEntities, this.b);
        zeVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public uv1(jc4 jc4Var, fc4 fc4Var, int i, dc7 dc7Var, boolean z) {
        this.c = jc4Var;
        this.d = fc4Var;
        this.a = i;
        this.e = dc7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
