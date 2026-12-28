package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class u38 {
    public final long a;
    public final float b;
    public final float c;
    public final pa9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final qfe g;
    public boolean h;
    public final sn i;
    public final sn j;

    public u38(v38 v38Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        h1g h1gVar = Utilities.c;
        this.b = Utilities.l(h1gVar.nextFloat());
        this.c = Utilities.l(h1gVar.nextFloat());
        if (z) {
            int[] iArr = v38Var.f;
            pa9 pa9Var = new pa9(iArr[h1gVar.nextInt(iArr.length)], nm.M(70.0f), nm.M(70.0f));
            this.d = pa9Var;
            pa9Var.N(view);
            pa9Var.F(true);
            pa9Var.G(0);
            pa9Var.start();
        }
        TLObject f2 = gj7.w1(i).f2(j);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(f2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.g0(nm.M(2.0f), nm.M(2.0f), nm.M(14.0f), nm.M(14.0f));
        imageReceiver.o0(nm.M(7.0f));
        imageReceiver.S(f2, sd0Var, null);
        view.addOnAttachStateChangeListener(new ge(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        so2 so2Var = new so2(2131232787, 0);
        so2Var.K = 0.875f;
        spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ki6.E(i2, ','));
        this.g = new qfe(spannableStringBuilder, 10.0f, nm.r1("fonts/num.otf"));
        sn snVar = new sn(2000L, view, new LinearInterpolator());
        this.i = snVar;
        snVar.f(true, 0.0f);
        snVar.f(false, 1.0f);
        this.j = new sn(view, 350L, 240L, h63.h);
    }
}
