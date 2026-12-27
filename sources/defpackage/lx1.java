package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class lx1 implements ResultCallback, ve {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lx1(px1 px1Var, b64 b64Var, boolean z, zu7 zu7Var, int i) {
        this.c = px1Var;
        this.d = b64Var;
        this.b = z;
        this.e = zu7Var;
        this.a = i;
    }

    @Override
    public final void o(df dfVar, int i) {
        String charSequence;
        yf4 yf4Var = (yf4) this.c;
        uf4 uf4Var = (uf4) this.d;
        vh7 vh7Var = (vh7) this.e;
        if (uf4Var.getText().toString().length() > this.a) {
            an.E3(uf4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {uf4Var.getText()};
        tL_textWithEntities.entities = q57.e0(yf4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        yf4Var.a(vh7Var, tL_textWithEntities, this.b);
        dfVar.dismiss();
    }

    @Override
    public final void onComplete(Object obj) {
        px1 px1Var = (px1) this.c;
        b64 b64Var = (b64) this.d;
        zu7 zu7Var = (zu7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((f2f) pair.second).a;
            b64 b64Var2 = px1Var.f;
            if (b64Var2 != null && longValue == b64Var2.i(px1Var.j ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = px1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = b64Var.k(this.b ? 1 : 0).settings.intensity;
                zu7Var.J = ((f2f) pair.second).b;
                zu7Var.i();
                long j = px1Var.B.Ab;
                if (zu7Var.J != null) {
                    zu7Var.K = new Random(j).nextInt(zu7Var.J.size());
                    zu7Var.i();
                }
                zu7Var.v(i, bitmap);
                zu7Var.w(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                px1Var.i = ofFloat;
                ofFloat.addUpdateListener(new kx1(zu7Var, (byte) 2));
                px1Var.i.setDuration(250L);
                px1Var.i.start();
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public lx1(yf4 yf4Var, uf4 uf4Var, int i, vh7 vh7Var, boolean z) {
        this.c = yf4Var;
        this.d = uf4Var;
        this.a = i;
        this.e = vh7Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
