package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class bw1 implements ResultCallback, ud {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bw1(fw1 fw1Var, p14 p14Var, boolean z, xm7 xm7Var, int i) {
        this.c = fw1Var;
        this.d = p14Var;
        this.b = z;
        this.e = xm7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        fw1 fw1Var = (fw1) this.c;
        p14 p14Var = (p14) this.d;
        xm7 xm7Var = (xm7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((u3d) pair.second).a;
            p14 p14Var2 = fw1Var.f;
            if (p14Var2 != null && longValue == p14Var2.h(fw1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = fw1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = p14Var.j(this.b ? 1 : 0).settings.intensity;
                xm7Var.J = ((u3d) pair.second).b;
                xm7Var.h();
                long j = fw1Var.G.ub;
                if (xm7Var.J != null) {
                    xm7Var.K = new Random(j).nextInt(xm7Var.J.size());
                    xm7Var.h();
                }
                xm7Var.u(i, bitmap);
                xm7Var.v(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fw1Var.i = ofFloat;
                ofFloat.addUpdateListener(new aw1(xm7Var, (byte) 2));
                fw1Var.i.setDuration(250L);
                fw1Var.i.start();
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        String charSequence;
        xa4 xa4Var = (xa4) this.c;
        ta4 ta4Var = (ta4) this.d;
        ca7 ca7Var = (ca7) this.e;
        if (ta4Var.getText().toString().length() > this.a) {
            am.C3(ta4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ta4Var.getText()};
        tL_textWithEntities.entities = rx6.d0(xa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        xa4Var.a(ca7Var, tL_textWithEntities, this.b);
        ceVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public bw1(xa4 xa4Var, ta4 ta4Var, int i, ca7 ca7Var, boolean z) {
        this.c = xa4Var;
        this.d = ta4Var;
        this.a = i;
        this.e = ca7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
