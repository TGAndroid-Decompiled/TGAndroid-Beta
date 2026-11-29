package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class tv1 implements ResultCallback, fe {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tv1(xv1 xv1Var, j04 j04Var, boolean z, lj7 lj7Var, int i) {
        this.c = xv1Var;
        this.d = j04Var;
        this.b = z;
        this.e = lj7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        xv1 xv1Var = (xv1) this.c;
        j04 j04Var = (j04) this.d;
        lj7 lj7Var = (lj7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((fyc) pair.second).a;
            j04 j04Var2 = xv1Var.f;
            if (j04Var2 != null && longValue == j04Var2.h(xv1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = xv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = j04Var.j(this.b ? 1 : 0).settings.intensity;
                List list = ((fyc) pair.second).b;
                lj7Var.R = list;
                long j = xv1Var.G.pb;
                if (list != null) {
                    lj7Var.S = new Random(j).nextInt(lj7Var.R.size());
                }
                lj7Var.r(i, bitmap);
                lj7Var.s(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new sv1(lj7Var, (byte) 2));
                xv1Var.i.setDuration(250L);
                xv1Var.i.start();
            }
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        String charSequence;
        t94 t94Var = (t94) this.c;
        p94 p94Var = (p94) this.d;
        s67 s67Var = (s67) this.e;
        if (p94Var.getText().toString().length() > this.a) {
            hm.z3(p94Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {p94Var.getText()};
        tL_textWithEntities.entities = iu6.d0(t94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        t94Var.a(s67Var, tL_textWithEntities, this.b);
        ieVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public tv1(t94 t94Var, p94 p94Var, int i, s67 s67Var, boolean z) {
        this.c = t94Var;
        this.d = p94Var;
        this.a = i;
        this.e = s67Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
