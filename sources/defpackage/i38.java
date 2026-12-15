package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class i38 {
    public final long a;
    public final float b;
    public final float c;
    public final ab9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final mub g;
    public boolean h;
    public final gn i;
    public final gn j;

    public i38(j38 j38Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        fed fedVar = Utilities.c;
        this.b = Utilities.l(fedVar.nextFloat());
        this.c = Utilities.l(fedVar.nextFloat());
        if (z) {
            int[] iArr = j38Var.f;
            ab9 ab9Var = new ab9(iArr[fedVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
            this.d = ab9Var;
            ab9Var.N(view);
            ab9Var.F(true);
            ab9Var.G(0);
            ab9Var.start();
        }
        TLObject b2 = ij7.s1(i).b2(j);
        ad0 ad0Var = new ad0((rxb) null);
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
        spannableStringBuilder.append((CharSequence) fi6.E(i2, ','));
        this.g = new mub(spannableStringBuilder, 10.0f, bm.q1("fonts/num.otf"));
        gn gnVar = new gn(2000L, view, new LinearInterpolator());
        this.i = gnVar;
        gnVar.e(true, 0.0f);
        gnVar.e(false, 1.0f);
        this.j = new gn(view, 350L, 240L, f73.h);
    }
}
