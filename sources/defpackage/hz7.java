package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class hz7 {
    public final long a;
    public final float b;
    public final float c;
    public final r69 d;
    public final Paint e;
    public final ImageReceiver f;
    public final spb g;
    public boolean h;
    public final lm i;
    public final lm j;

    public hz7(iz7 iz7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        h9d h9dVar = Utilities.c;
        this.b = Utilities.l(h9dVar.nextFloat());
        this.c = Utilities.l(h9dVar.nextFloat());
        if (z) {
            int[] iArr = iz7Var.f;
            r69 r69Var = new r69(iArr[h9dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
            this.d = r69Var;
            r69Var.M(view);
            r69Var.E(true);
            r69Var.F(0);
            r69Var.start();
        }
        TLObject b2 = fg7.s1(i).b2(j);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.k(b2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.i0(gl.M(2.0f), gl.M(2.0f), gl.M(14.0f), gl.M(14.0f));
        imageReceiver.q0(gl.M(7.0f));
        imageReceiver.U(b2, bc0Var, null);
        view.addOnAttachStateChangeListener(new wc(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.I();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        zn2 zn2Var = new zn2(2131232774, 0);
        zn2Var.H = 0.875f;
        spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ve6.E(i2, ','));
        this.g = new spb(spannableStringBuilder, 10.0f, gl.o1("fonts/num.otf"));
        lm lmVar = new lm(2000L, view, new LinearInterpolator());
        this.i = lmVar;
        lmVar.e(true, 0.0f);
        lmVar.e(false, 1.0f);
        this.j = new lm(view, 350L, 240L, q53.h);
    }
}
