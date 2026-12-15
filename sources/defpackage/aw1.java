package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class aw1 implements ResultCallback, vd {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public aw1(ew1 ew1Var, e24 e24Var, boolean z, xn7 xn7Var, int i) {
        this.c = ew1Var;
        this.d = e24Var;
        this.b = z;
        this.e = xn7Var;
        this.a = i;
    }

    @Override
    public final void o(de deVar, int i) {
        String charSequence;
        nb4 nb4Var = (nb4) this.c;
        jb4 jb4Var = (jb4) this.d;
        ab7 ab7Var = (ab7) this.e;
        if (jb4Var.getText().toString().length() > this.a) {
            bm.C3(jb4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {jb4Var.getText()};
        tL_textWithEntities.entities = py6.d0(nb4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        nb4Var.a(ab7Var, tL_textWithEntities, this.b);
        deVar.dismiss();
    }

    @Override
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.c;
        e24 e24Var = (e24) this.d;
        xn7 xn7Var = (xn7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((x5d) pair.second).a;
            e24 e24Var2 = ew1Var.f;
            if (e24Var2 != null && longValue == e24Var2.h(ew1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = ew1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = e24Var.j(this.b ? 1 : 0).settings.intensity;
                xn7Var.J = ((x5d) pair.second).b;
                xn7Var.i();
                long j = ew1Var.z.tb;
                if (xn7Var.J != null) {
                    xn7Var.K = new Random(j).nextInt(xn7Var.J.size());
                    xn7Var.i();
                }
                xn7Var.v(i, bitmap);
                xn7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ew1Var.i = ofFloat;
                ofFloat.addUpdateListener(new zv1(xn7Var, (byte) 2));
                ew1Var.i.setDuration(250L);
                ew1Var.i.start();
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public aw1(nb4 nb4Var, jb4 jb4Var, int i, ab7 ab7Var, boolean z) {
        this.c = nb4Var;
        this.d = jb4Var;
        this.a = i;
        this.e = ab7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
