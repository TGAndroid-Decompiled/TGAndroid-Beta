package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class g28 {
    public final long a;
    public final float b;
    public final float c;
    public final z99 d;
    public final Paint e;
    public final ImageReceiver f;
    public final ysb g;
    public boolean h;
    public final fn i;
    public final fn j;

    public g28(h28 h28Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        mcd mcdVar = Utilities.c;
        this.b = Utilities.l(mcdVar.nextFloat());
        this.c = Utilities.l(mcdVar.nextFloat());
        if (z) {
            int[] iArr = h28Var.f;
            z99 z99Var = new z99(iArr[mcdVar.nextInt(iArr.length)], am.M(70.0f), am.M(70.0f));
            this.d = z99Var;
            z99Var.N(view);
            z99Var.F(true);
            z99Var.G(0);
            z99Var.start();
        }
        TLObject b2 = li7.s1(i).b2(j);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(am.M(2.0f), am.M(2.0f), am.M(14.0f), am.M(14.0f));
        imageReceiver.q0(am.M(7.0f));
        imageReceiver.U(b2, zc0Var, null);
        view.addOnAttachStateChangeListener(new hd(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        wo2 wo2Var = new wo2(2131232782, 0);
        wo2Var.H = 0.875f;
        spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) jh6.E(i2, ','));
        this.g = new ysb(spannableStringBuilder, 10.0f, am.q1("fonts/num.otf"));
        fn fnVar = new fn(2000L, view, new LinearInterpolator());
        this.i = fnVar;
        fnVar.e(true, 0.0f);
        fnVar.e(false, 1.0f);
        this.j = new fn(view, 350L, 240L, r63.h);
    }
}
