package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class n38 {
    public final long a;
    public final float b;
    public final float c;
    public final eb9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final vub g;
    public boolean h;
    public final gn i;
    public final gn j;

    public n38(o38 o38Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        qed qedVar = Utilities.c;
        this.b = Utilities.l(qedVar.nextFloat());
        this.c = Utilities.l(qedVar.nextFloat());
        if (z) {
            int[] iArr = o38Var.f;
            eb9 eb9Var = new eb9(iArr[qedVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
            this.d = eb9Var;
            eb9Var.N(view);
            eb9Var.F(true);
            eb9Var.G(0);
            eb9Var.start();
        }
        TLObject b2 = mj7.s1(i).b2(j);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(bm.M(2.0f), bm.M(2.0f), bm.M(14.0f), bm.M(14.0f));
        imageReceiver.q0(bm.M(7.0f));
        imageReceiver.U(b2, ad0Var, null);
        view.addOnAttachStateChangeListener(new id(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        ip2 ip2Var = new ip2(2131232782, 0);
        ip2Var.H = 0.875f;
        spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ii6.E(i2, ','));
        this.g = new vub(spannableStringBuilder, 10.0f, bm.q1("fonts/num.otf"));
        gn gnVar = new gn(2000L, view, new LinearInterpolator());
        this.i = gnVar;
        gnVar.e(true, 0.0f);
        gnVar.e(false, 1.0f);
        this.j = new gn(view, 350L, 240L, f73.h);
    }
}
