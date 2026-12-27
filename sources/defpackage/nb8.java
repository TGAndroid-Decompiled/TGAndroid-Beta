package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class nb8 {
    public final long a;
    public final float b;
    public final float c;
    public final qj9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final eod g;
    public boolean h;
    public final go i;
    public final go j;

    public nb8(ob8 ob8Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        xaf xafVar = Utilities.c;
        this.b = Utilities.l(xafVar.nextFloat());
        this.c = Utilities.l(xafVar.nextFloat());
        if (z) {
            int[] iArr = ob8Var.f;
            qj9 qj9Var = new qj9(iArr[xafVar.nextInt(iArr.length)], an.M(70.0f), an.M(70.0f));
            this.d = qj9Var;
            qj9Var.N(view);
            qj9Var.F(true);
            qj9Var.G(0);
            qj9Var.start();
        }
        TLObject f2 = kq7.w1(i).f2(j);
        je0 je0Var = new je0((krd) null);
        je0Var.k(f2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.h0(an.M(2.0f), an.M(2.0f), an.M(14.0f), an.M(14.0f));
        imageReceiver.p0(an.M(7.0f));
        imageReceiver.T(f2, je0Var, null);
        view.addOnAttachStateChangeListener(new ke(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        hr2 hr2Var = new hr2(2131232787, 0);
        hr2Var.K = 0.875f;
        spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) qo6.E(i2, ','));
        this.g = new eod(spannableStringBuilder, 10.0f, an.r1("fonts/num.otf"));
        go goVar = new go(2000L, view, new LinearInterpolator());
        this.i = goVar;
        goVar.f(true, 0.0f);
        goVar.f(false, 1.0f);
        this.j = new go(view, 350L, 240L, d93.h);
    }
}
