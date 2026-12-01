package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class iv1 implements ResultCallback, ed {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public iv1(mv1 mv1Var, m04 m04Var, boolean z, sk7 sk7Var, int i) {
        this.c = mv1Var;
        this.d = m04Var;
        this.b = z;
        this.e = sk7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        mv1 mv1Var = (mv1) this.c;
        m04 m04Var = (m04) this.d;
        sk7 sk7Var = (sk7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((n0d) pair.second).a;
            m04 m04Var2 = mv1Var.f;
            if (m04Var2 != null && longValue == m04Var2.h(mv1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = mv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = m04Var.j(this.b ? 1 : 0).settings.intensity;
                List list = ((n0d) pair.second).b;
                sk7Var.R = list;
                long j = mv1Var.G.qb;
                if (list != null) {
                    sk7Var.S = new Random(j).nextInt(sk7Var.R.size());
                }
                sk7Var.r(i, bitmap);
                sk7Var.s(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new hv1(sk7Var, (byte) 2));
                mv1Var.i.setDuration(250L);
                mv1Var.i.start();
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        String charSequence;
        w94 w94Var = (w94) this.c;
        s94 s94Var = (s94) this.d;
        z77 z77Var = (z77) this.e;
        if (s94Var.getText().toString().length() > this.a) {
            gl.A3(s94Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {s94Var.getText()};
        tL_textWithEntities.entities = nv6.d0(w94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        w94Var.a(z77Var, tL_textWithEntities, this.b);
        hdVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public iv1(w94 w94Var, s94 s94Var, int i, z77 z77Var, boolean z) {
        this.c = w94Var;
        this.d = s94Var;
        this.a = i;
        this.e = z77Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
