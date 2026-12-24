package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class e58 {
    public final long a;
    public final float b;
    public final float c;
    public final cd9 d;
    public final Paint e;
    public final ImageReceiver f;
    public final dxb g;
    public boolean h;
    public final gn i;
    public final gn j;

    public e58(f58 f58Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        cid cidVar = Utilities.c;
        this.b = Utilities.l(cidVar.nextFloat());
        this.c = Utilities.l(cidVar.nextFloat());
        if (z) {
            int[] iArr = f58Var.f;
            cd9 cd9Var = new cd9(iArr[cidVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
            this.d = cd9Var;
            cd9Var.N(view);
            cd9Var.F(true);
            cd9Var.G(0);
            cd9Var.start();
        }
        TLObject d2 = pk7.u1(i).d2(j);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(d2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.g0(bm.M(2.0f), bm.M(2.0f), bm.M(14.0f), bm.M(14.0f));
        imageReceiver.o0(bm.M(7.0f));
        imageReceiver.S(d2, ad0Var, null);
        view.addOnAttachStateChangeListener(new id(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        gp2 gp2Var = new gp2(2131232786, 0);
        gp2Var.H = 0.875f;
        spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) wi6.E(i2, ','));
        this.g = new dxb(spannableStringBuilder, 10.0f, bm.r1("fonts/num.otf"));
        gn gnVar = new gn(2000L, view, new LinearInterpolator());
        this.i = gnVar;
        gnVar.f(true, 0.0f);
        gnVar.f(false, 1.0f);
        this.j = new gn(view, 350L, 240L, a73.h);
    }
}
