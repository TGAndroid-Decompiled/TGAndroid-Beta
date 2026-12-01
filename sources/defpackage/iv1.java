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

    public iv1(mv1 mv1Var, n04 n04Var, boolean z, tk7 tk7Var, int i) {
        this.c = mv1Var;
        this.d = n04Var;
        this.b = z;
        this.e = tk7Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        mv1 mv1Var = (mv1) this.c;
        n04 n04Var = (n04) this.d;
        tk7 tk7Var = (tk7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((q0d) pair.second).a;
            n04 n04Var2 = mv1Var.f;
            if (n04Var2 != null && longValue == n04Var2.h(mv1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = mv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = n04Var.j(this.b ? 1 : 0).settings.intensity;
                List list = ((q0d) pair.second).b;
                tk7Var.R = list;
                long j = mv1Var.G.qb;
                if (list != null) {
                    tk7Var.S = new Random(j).nextInt(tk7Var.R.size());
                }
                tk7Var.r(i, bitmap);
                tk7Var.s(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new hv1(tk7Var, (byte) 2));
                mv1Var.i.setDuration(250L);
                mv1Var.i.start();
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        String charSequence;
        x94 x94Var = (x94) this.c;
        t94 t94Var = (t94) this.d;
        a87 a87Var = (a87) this.e;
        if (t94Var.getText().toString().length() > this.a) {
            gl.A3(t94Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {t94Var.getText()};
        tL_textWithEntities.entities = ov6.d0(x94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        x94Var.a(a87Var, tL_textWithEntities, this.b);
        hdVar.dismiss();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public iv1(x94 x94Var, t94 t94Var, int i, a87 a87Var, boolean z) {
        this.c = x94Var;
        this.d = t94Var;
        this.a = i;
        this.e = a87Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
