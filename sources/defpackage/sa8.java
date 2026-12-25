package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class sa8 {
    public final long a;
    public final float b;
    public final float c;
    public final vi9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final t3c g;
    public boolean h;
    public final io i;
    public final io j;

    public sa8(ta8 ta8Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        jqd jqdVar = Utilities.c;
        this.b = Utilities.l(jqdVar.nextFloat());
        this.c = Utilities.l(jqdVar.nextFloat());
        if (z) {
            int[] iArr = ta8Var.f;
            vi9 vi9Var = new vi9(iArr[jqdVar.nextInt(iArr.length)], cn.M(70.0f), cn.M(70.0f));
            this.d = vi9Var;
            vi9Var.N(view);
            vi9Var.F(true);
            vi9Var.G(0);
            vi9Var.start();
        }
        TLObject f2 = cq7.w1(i).f2(j);
        le0 le0Var = new le0((z6c) null);
        le0Var.k(f2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.h0(cn.M(2.0f), cn.M(2.0f), cn.M(14.0f), cn.M(14.0f));
        imageReceiver.p0(cn.M(7.0f));
        imageReceiver.T(f2, le0Var, null);
        view.addOnAttachStateChangeListener(new ke(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        nr2 nr2Var = new nr2(2131232787, 0);
        nr2Var.K = 0.875f;
        spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) uo6.E(i2, ','));
        this.g = new t3c(spannableStringBuilder, 10.0f, cn.r1("fonts/num.otf"));
        io ioVar = new io(2000L, view, new LinearInterpolator());
        this.i = ioVar;
        ioVar.f(true, 0.0f);
        ioVar.f(false, 1.0f);
        this.j = new io(view, 350L, 240L, k93.h);
    }
}
