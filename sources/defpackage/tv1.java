package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class tv1 implements ResultCallback, vd {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tv1(xv1 xv1Var, e24 e24Var, boolean z, cp7 cp7Var, int i) {
        this.c = xv1Var;
        this.d = e24Var;
        this.b = z;
        this.e = cp7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        xv1 xv1Var = (xv1) this.c;
        e24 e24Var = (e24) this.d;
        cp7 cp7Var = (cp7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((i9d) pair.second).a;
            e24 e24Var2 = xv1Var.f;
            if (e24Var2 != null && longValue == e24Var2.h(xv1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = xv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = e24Var.j(this.b ? 1 : 0).settings.intensity;
                cp7Var.J = ((i9d) pair.second).b;
                cp7Var.i();
                long j = xv1Var.z.vb;
                if (cp7Var.J != null) {
                    cp7Var.K = new Random(j).nextInt(cp7Var.J.size());
                    cp7Var.i();
                }
                cp7Var.v(i, bitmap);
                cp7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new sv1(cp7Var, (byte) 2));
                xv1Var.i.setDuration(250L);
                xv1Var.i.start();
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        String charSequence;
        lb4 lb4Var = (lb4) this.c;
        hb4 hb4Var = (hb4) this.d;
        fc7 fc7Var = (fc7) this.e;
        if (hb4Var.getText().toString().length() > this.a) {
            bm.D3(hb4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {hb4Var.getText()};
        tL_textWithEntities.entities = uz6.e0(lb4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        lb4Var.a(fc7Var, tL_textWithEntities, this.b);
        deVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public tv1(lb4 lb4Var, hb4 hb4Var, int i, fc7 fc7Var, boolean z) {
        this.c = lb4Var;
        this.d = hb4Var;
        this.a = i;
        this.e = fc7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
