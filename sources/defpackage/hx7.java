package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class hx7 {
    public final long a;
    public final float b;
    public final float c;
    public final q49 d;
    public final Paint e;
    public final ImageReceiver f;
    public final qnb g;
    public boolean h;
    public final mn i;
    public final mn j;

    public hx7(ix7 ix7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        y6d y6dVar = Utilities.c;
        this.b = Utilities.l(y6dVar.nextFloat());
        this.c = Utilities.l(y6dVar.nextFloat());
        if (z) {
            int[] iArr = ix7Var.f;
            q49 q49Var = new q49(iArr[y6dVar.nextInt(iArr.length)], hm.L(70.0f), hm.L(70.0f));
            this.d = q49Var;
            q49Var.M(view);
            q49Var.E(true);
            q49Var.F(0);
            q49Var.start();
        }
        TLObject c2 = ye7.t1(i).c2(j);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(c2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(hm.L(2.0f), hm.L(2.0f), hm.L(14.0f), hm.L(14.0f));
        imageReceiver.q0(hm.L(7.0f));
        imageReceiver.U(c2, rc0Var, null);
        view.addOnAttachStateChangeListener(new xd(this, (byte) 11));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        do2 do2Var = new do2(2131232772, 0);
        do2Var.H = 0.875f;
        spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) nd6.E(i2, ','));
        this.g = new qnb(spannableStringBuilder, 10.0f, hm.n1("fonts/num.otf"));
        mn mnVar = new mn(2000L, view, new LinearInterpolator());
        this.i = mnVar;
        mnVar.e(true, 0.0f);
        mnVar.e(false, 1.0f);
        this.j = new mn(view, 350L, 240L, r53.h);
    }
}
