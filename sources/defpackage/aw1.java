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

    public aw1(ew1 ew1Var, c24 c24Var, boolean z, un7 un7Var, int i) {
        this.c = ew1Var;
        this.d = c24Var;
        this.b = z;
        this.e = un7Var;
        this.a = i;
    }

    @Override
    public final void o(de deVar, int i) {
        String charSequence;
        lb4 lb4Var = (lb4) this.c;
        hb4 hb4Var = (hb4) this.d;
        xa7 xa7Var = (xa7) this.e;
        if (hb4Var.getText().toString().length() > this.a) {
            bm.C3(hb4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {hb4Var.getText()};
        tL_textWithEntities.entities = my6.d0(lb4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        lb4Var.a(xa7Var, tL_textWithEntities, this.b);
        deVar.dismiss();
    }

    @Override
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.c;
        c24 c24Var = (c24) this.d;
        un7 un7Var = (un7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((n5d) pair.second).a;
            c24 c24Var2 = ew1Var.f;
            if (c24Var2 != null && longValue == c24Var2.h(ew1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = ew1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = c24Var.j(this.b ? 1 : 0).settings.intensity;
                un7Var.J = ((n5d) pair.second).b;
                un7Var.i();
                long j = ew1Var.z.tb;
                if (un7Var.J != null) {
                    un7Var.K = new Random(j).nextInt(un7Var.J.size());
                    un7Var.i();
                }
                un7Var.v(i, bitmap);
                un7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ew1Var.i = ofFloat;
                ofFloat.addUpdateListener(new zv1(un7Var, (byte) 2));
                ew1Var.i.setDuration(250L);
                ew1Var.i.start();
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public aw1(lb4 lb4Var, hb4 hb4Var, int i, xa7 xa7Var, boolean z) {
        this.c = lb4Var;
        this.d = hb4Var;
        this.a = i;
        this.e = xa7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
