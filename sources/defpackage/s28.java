package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class s28 {
    public final long a;
    public final float b;
    public final float c;
    public final ia9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final dtb g;
    public boolean h;
    public final gn i;
    public final gn j;

    public s28(t28 t28Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        ucd ucdVar = Utilities.c;
        this.b = Utilities.l(ucdVar.nextFloat());
        this.c = Utilities.l(ucdVar.nextFloat());
        if (z) {
            int[] iArr = t28Var.f;
            ia9 ia9Var = new ia9(iArr[ucdVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
            this.d = ia9Var;
            ia9Var.N(view);
            ia9Var.F(true);
            ia9Var.G(0);
            ia9Var.start();
        }
        TLObject b2 = xi7.s1(i).b2(j);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(bm.M(2.0f), bm.M(2.0f), bm.M(14.0f), bm.M(14.0f));
        imageReceiver.q0(bm.M(7.0f));
        imageReceiver.U(b2, zc0Var, null);
        view.addOnAttachStateChangeListener(new id(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        wo2 wo2Var = new wo2(2131232782, 0);
        wo2Var.H = 0.875f;
        spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) kh6.E(i2, ','));
        this.g = new dtb(spannableStringBuilder, 10.0f, bm.q1("fonts/num.otf"));
        gn gnVar = new gn(2000L, view, new LinearInterpolator());
        this.i = gnVar;
        gnVar.e(true, 0.0f);
        gnVar.e(false, 1.0f);
        this.j = new gn(view, 350L, 240L, t63.h);
    }
}
