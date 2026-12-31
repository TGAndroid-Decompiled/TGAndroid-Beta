package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class d18 {
    public final long a;
    public final float b;
    public final float c;
    public final a79 d;
    public final Paint e;
    public final ImageReceiver f;
    public final ore g;
    public boolean h;
    public final un i;
    public final un j;

    public d18(e18 e18Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        rcg rcgVar = Utilities.c;
        this.b = Utilities.l(rcgVar.nextFloat());
        this.c = Utilities.l(rcgVar.nextFloat());
        if (z) {
            int[] iArr = e18Var.f;
            a79 a79Var = new a79(iArr[rcgVar.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
            this.d = a79Var;
            a79Var.N(view);
            a79Var.F(true);
            a79Var.G(0);
            a79Var.start();
        }
        TLObject f2 = gg7.w1(i).f2(j);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(f2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.g0(pm.M(2.0f), pm.M(2.0f), pm.M(14.0f), pm.M(14.0f));
        imageReceiver.o0(pm.M(7.0f));
        imageReceiver.S(f2, nd0Var, null);
        view.addOnAttachStateChangeListener(new ie(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        fn2 fn2Var = new fn2(2131232787, 0);
        fn2Var.K = 0.875f;
        spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) rf6.E(i2, ','));
        this.g = new ore(spannableStringBuilder, 10.0f, pm.r1("fonts/num.otf"));
        un unVar = new un(2000L, view, new LinearInterpolator());
        this.i = unVar;
        unVar.f(true, 0.0f);
        unVar.f(false, 1.0f);
        this.j = new un(view, 350L, 240L, t43.h);
    }
}
