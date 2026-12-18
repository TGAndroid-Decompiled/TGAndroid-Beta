package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class ca8 {
    public final long a;
    public final float b;
    public final float c;
    public final bi9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final y2c g;
    public boolean h;
    public final hn i;
    public final hn j;

    public ca8(da8 da8Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        dpd dpdVar = Utilities.c;
        this.b = Utilities.l(dpdVar.nextFloat());
        this.c = Utilities.l(dpdVar.nextFloat());
        if (z) {
            int[] iArr = da8Var.f;
            bi9 bi9Var = new bi9(iArr[dpdVar.nextInt(iArr.length)], cm.M(70.0f), cm.M(70.0f));
            this.d = bi9Var;
            bi9Var.N(view);
            bi9Var.F(true);
            bi9Var.G(0);
            bi9Var.start();
        }
        TLObject b2 = ep7.s1(i).b2(j);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.h0(cm.M(2.0f), cm.M(2.0f), cm.M(14.0f), cm.M(14.0f));
        imageReceiver.p0(cm.M(7.0f));
        imageReceiver.T(b2, ld0Var, null);
        view.addOnAttachStateChangeListener(new jd(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        mq2 mq2Var = new mq2(2131232786, 0);
        mq2Var.K = 0.875f;
        spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) on6.E(i2, ','));
        this.g = new y2c(spannableStringBuilder, 10.0f, cm.q1("fonts/num.otf"));
        hn hnVar = new hn(2000L, view, new LinearInterpolator());
        this.i = hnVar;
        hnVar.e(true, 0.0f);
        hnVar.e(false, 1.0f);
        this.j = new hn(view, 350L, 240L, i83.h);
    }
}
