package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class n58 {
    public final long a;
    public final float b;
    public final float c;
    public final ic9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final mie g;
    public boolean h;
    public final sn i;
    public final sn j;

    public n58(o58 o58Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        c5g c5gVar = Utilities.c;
        this.b = Utilities.l(c5gVar.nextFloat());
        this.c = Utilities.l(c5gVar.nextFloat());
        if (z) {
            int[] iArr = o58Var.f;
            ic9 ic9Var = new ic9(iArr[c5gVar.nextInt(iArr.length)], nm.M(70.0f), nm.M(70.0f));
            this.d = ic9Var;
            ic9Var.N(view);
            ic9Var.F(true);
            ic9Var.G(0);
            ic9Var.start();
        }
        TLObject f2 = mk7.w1(i).f2(j);
        sd0 sd0Var = new sd0((ule) null);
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
        to2 to2Var = new to2(2131232787, 0);
        to2Var.K = 0.875f;
        spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) fj6.E(i2, ','));
        this.g = new mie(spannableStringBuilder, 10.0f, nm.r1("fonts/num.otf"));
        sn snVar = new sn(2000L, view, new LinearInterpolator());
        this.i = snVar;
        snVar.f(true, 0.0f);
        snVar.f(false, 1.0f);
        this.j = new sn(view, 350L, 240L, i63.h);
    }
}
