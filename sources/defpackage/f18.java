package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class f18 {
    public final long a;
    public final float b;
    public final float c;
    public final u89 d;
    public final Paint e;
    public final ImageReceiver f;
    public final asb g;
    public boolean h;
    public final um i;
    public final um j;

    public f18(g18 g18Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        vbd vbdVar = Utilities.c;
        this.b = Utilities.l(vbdVar.nextFloat());
        this.c = Utilities.l(vbdVar.nextFloat());
        if (z) {
            int[] iArr = g18Var.f;
            u89 u89Var = new u89(iArr[vbdVar.nextInt(iArr.length)], pl.M(70.0f), pl.M(70.0f));
            this.d = u89Var;
            u89Var.N(view);
            u89Var.F(true);
            u89Var.G(0);
            u89Var.start();
        }
        TLObject b2 = kh7.s1(i).b2(j);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(pl.M(2.0f), pl.M(2.0f), pl.M(14.0f), pl.M(14.0f));
        imageReceiver.q0(pl.M(7.0f));
        imageReceiver.U(b2, pc0Var, null);
        view.addOnAttachStateChangeListener(new fd(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        no2 no2Var = new no2(2131232779, 0);
        no2Var.H = 0.875f;
        spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ag6.E(i2, ','));
        this.g = new asb(spannableStringBuilder, 10.0f, pl.p1("fonts/num.otf"));
        um umVar = new um(2000L, view, new LinearInterpolator());
        this.i = umVar;
        umVar.e(true, 0.0f);
        umVar.e(false, 1.0f);
        this.j = new um(view, 350L, 240L, j63.h);
    }
}
