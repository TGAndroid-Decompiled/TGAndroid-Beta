package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class su1 implements ResultCallback, te {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public su1(uu1 uu1Var, e14 e14Var, boolean z, vk7 vk7Var, int i) {
        this.c = uu1Var;
        this.d = e14Var;
        this.b = z;
        this.e = vk7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        uu1 uu1Var = (uu1) this.c;
        e14 e14Var = (e14) this.d;
        vk7 vk7Var = (vk7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((e4g) pair.second).a;
            e14 e14Var2 = uu1Var.f;
            if (e14Var2 != null && longValue == e14Var2.i(uu1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = uu1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = e14Var.k(this.b ? 1 : 0).settings.intensity;
                vk7Var.J = ((e4g) pair.second).b;
                vk7Var.i();
                long j = uu1Var.B.Ab;
                if (vk7Var.J != null) {
                    vk7Var.K = new Random(j).nextInt(vk7Var.J.size());
                    vk7Var.i();
                }
                vk7Var.v(i, bitmap);
                vk7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                uu1Var.i = ofFloat;
                ofFloat.addUpdateListener(new qu1(vk7Var, (byte) 2));
                uu1Var.i.setDuration(250L);
                uu1Var.i.start();
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        String charSequence;
        ia4 ia4Var = (ia4) this.c;
        ea4 ea4Var = (ea4) this.d;
        z77 z77Var = (z77) this.e;
        if (ea4Var.getText().toString().length() > this.a) {
            pm.E3(ea4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ea4Var.getText()};
        tL_textWithEntities.entities = cw6.e0(ia4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ia4Var.a(z77Var, tL_textWithEntities, this.b);
        bfVar.dismiss();
    }

    @Override
    public final void onError(Throwable th) {
    }

    public su1(ia4 ia4Var, ea4 ea4Var, int i, z77 z77Var, boolean z) {
        this.c = ia4Var;
        this.d = ea4Var;
        this.a = i;
        this.e = z77Var;
        this.b = z;
    }

    @Override
    public final void onError(jxb jxbVar) {
    }
}
