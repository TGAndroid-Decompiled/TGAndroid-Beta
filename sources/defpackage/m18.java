package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class m18 {
    public final long a;
    public final float b;
    public final float c;
    public final d99 d;
    public final Paint e;
    public final ImageReceiver f;
    public final hsb g;
    public boolean h;
    public final zm i;
    public final zm j;

    public m18(n18 n18Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        bcd bcdVar = Utilities.c;
        this.b = Utilities.l(bcdVar.nextFloat());
        this.c = Utilities.l(bcdVar.nextFloat());
        if (z) {
            int[] iArr = n18Var.f;
            d99 d99Var = new d99(iArr[bcdVar.nextInt(iArr.length)], ul.M(70.0f), ul.M(70.0f));
            this.d = d99Var;
            d99Var.N(view);
            d99Var.F(true);
            d99Var.G(0);
            d99Var.start();
        }
        TLObject b2 = qh7.s1(i).b2(j);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(ul.M(2.0f), ul.M(2.0f), ul.M(14.0f), ul.M(14.0f));
        imageReceiver.q0(ul.M(7.0f));
        imageReceiver.U(b2, uc0Var, null);
        view.addOnAttachStateChangeListener(new jd(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        ro2 ro2Var = new ro2(2131232779, 0);
        ro2Var.H = 0.875f;
        spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) fg6.E(i2, ','));
        this.g = new hsb(spannableStringBuilder, 10.0f, ul.p1("fonts/num.otf"));
        zm zmVar = new zm(2000L, view, new LinearInterpolator());
        this.i = zmVar;
        zmVar.e(true, 0.0f);
        zmVar.e(false, 1.0f);
        this.j = new zm(view, 350L, 240L, n63.h);
    }
}
