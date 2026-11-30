package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class dy7 {
    public final long a;
    public final float b;
    public final float c;
    public final p59 d;
    public final Paint e;
    public final ImageReceiver f;
    public final mob g;
    public boolean h;
    public final mm i;
    public final mm j;

    public dy7(ey7 ey7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        e8d e8dVar = Utilities.c;
        this.b = Utilities.l(e8dVar.nextFloat());
        this.c = Utilities.l(e8dVar.nextFloat());
        if (z) {
            int[] iArr = ey7Var.f;
            p59 p59Var = new p59(iArr[e8dVar.nextInt(iArr.length)], hl.M(70.0f), hl.M(70.0f));
            this.d = p59Var;
            p59Var.M(view);
            p59Var.E(true);
            p59Var.F(0);
            p59Var.start();
        }
        TLObject b2 = ef7.s1(i).b2(j);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(hl.M(2.0f), hl.M(2.0f), hl.M(14.0f), hl.M(14.0f));
        imageReceiver.q0(hl.M(7.0f));
        imageReceiver.U(b2, rb0Var, null);
        view.addOnAttachStateChangeListener(new xc(this, (byte) 11));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        gn2 gn2Var = new gn2(2131232774, 0);
        gn2Var.H = 0.875f;
        spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) xd6.E(i2, ','));
        this.g = new mob(spannableStringBuilder, 10.0f, hl.o1("fonts/num.otf"));
        mm mmVar = new mm(2000L, view, new LinearInterpolator());
        this.i = mmVar;
        mmVar.e(true, 0.0f);
        mmVar.e(false, 1.0f);
        this.j = new mm(view, 350L, 240L, v43.h);
    }
}
