package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class rb8 {
    public final long a;
    public final float b;
    public final float c;
    public final vj9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final z4c g;
    public boolean h;
    public final io i;
    public final io j;

    public rb8(sb8 sb8Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        srd srdVar = Utilities.c;
        this.b = Utilities.l(srdVar.nextFloat());
        this.c = Utilities.l(srdVar.nextFloat());
        if (z) {
            int[] iArr = sb8Var.f;
            vj9 vj9Var = new vj9(iArr[srdVar.nextInt(iArr.length)], cn.M(70.0f), cn.M(70.0f));
            this.d = vj9Var;
            vj9Var.N(view);
            vj9Var.F(true);
            vj9Var.G(0);
            vj9Var.start();
        }
        TLObject e2 = pq7.v1(i).e2(j);
        le0 le0Var = new le0((h8c) null);
        le0Var.k(e2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.h0(cn.M(2.0f), cn.M(2.0f), cn.M(14.0f), cn.M(14.0f));
        imageReceiver.p0(cn.M(7.0f));
        imageReceiver.T(e2, le0Var, null);
        view.addOnAttachStateChangeListener(new ke(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        pr2 pr2Var = new pr2(2131232787, 0);
        pr2Var.K = 0.875f;
        spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) xo6.E(i2, ','));
        this.g = new z4c(spannableStringBuilder, 10.0f, cn.r1("fonts/num.otf"));
        io ioVar = new io(2000L, view, new LinearInterpolator());
        this.i = ioVar;
        ioVar.f(true, 0.0f);
        ioVar.f(false, 1.0f);
        this.j = new io(view, 350L, 240L, m93.h);
    }
}
