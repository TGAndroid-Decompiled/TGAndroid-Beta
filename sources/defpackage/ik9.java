package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class ik9 implements xv3, vk9, nic, ll3, md, a4a, hr9, zg0, km0, hr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, bc9, cg9, ac9, dcb, fi2, mj7 {
    public final byte a;
    public final Object b;

    public ik9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qw9 qw9Var = (qw9) this.b;
        if (z && !z2) {
            qw9Var.a();
        }
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        toa toaVar = ((sla) this.b).d;
        toa.b(toaVar).q(toaVar.m1, str, new mla(toaVar, (byte) 1));
    }

    @Override
    public final void b() {
        bka bkaVar = (bka) this.b;
        float progress = 1.0f - (bkaVar.d.getProgress() * 0.143f);
        af0 af0Var = bkaVar.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        bkaVar.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                k1a k1aVar = (k1a) obj;
                ly0 ly0Var = k1aVar.c;
                s87 E = ly0Var.E(i);
                k1a k1aVar2 = (k1a) ly0Var.d;
                if (E == null) {
                    return false;
                }
                if (!k1aVar.J.x0()) {
                    k1aVar.J.i();
                    ly0Var.m(0, k1aVar2.r);
                }
                if (k1aVar.J.x0()) {
                    k1aVar.J.s(E, view, 0);
                    if (!k1aVar.J.x0()) {
                        ly0Var.m(0, k1aVar2.r);
                    }
                    lj4 lj4Var = k1aVar.K;
                    int e1 = E.e1();
                    lj4Var.a = s87.B0(E.k);
                    lj4Var.b = e1;
                }
                return true;
            default:
                return ((u7a) obj).U0(i, view);
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    public final void d(int i) {
        jk9 jk9Var = (jk9) this.b;
        jk9Var.c = i;
        jk9Var.e(i);
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final by5 e(ml9 ml9Var) {
        return by5.K((gm9) ((fw8) this.b).b, ml9Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((xn9[]) this.b)[0] != null && (view instanceof tr9)) {
            ((tr9) view).A();
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        s87 s87Var = ((lp9) this.b).Z;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(s87Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                i9a i9aVar = (i9a) obj;
                if (i9aVar != null) {
                    i9aVar.c();
                    return;
                }
                return;
            default:
                pbb pbbVar = (pbb) obj;
                if (z) {
                    pbbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    public final void k(Canvas canvas) {
        mw9 mw9Var = (mw9) this.b;
        Paint paint = mw9Var.K;
        RectF rectF = mw9Var.d;
        mw9Var.d(canvas);
        nw9 nw9Var = mw9Var.P;
        FrameLayout frameLayout = nw9Var.h;
        TextureView textureView = nw9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - nw9Var.U) * ol.M(12.0f);
            rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
            canvas.clipRect(rectF);
            paint.setColor(-16777216);
            canvas.drawRoundRect(rectF, M, M, paint);
            if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
                canvas.translate(textureView.getLeft(), textureView.getTop());
                canvas.concat(textureView.getMatrix());
                textureView.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final int l(rtb rtbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void n(pd pdVar, int i) {
        ((pf7) this.b).run();
    }

    @Override
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                al9 al9Var = (al9) obj;
                ml9 ml9Var = al9Var.d;
                jl0 jl0Var = al9Var.f;
                if (jl0Var != null) {
                    jl0Var.s = true;
                    jl0Var.r = ml9Var.r2;
                }
                if (jl0Var != null) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = vr9.f(ml9Var.getText());
                    }
                }
                gn9 gn9Var = al9Var.h;
                if (gn9Var != null && al9Var.f != null) {
                    gn9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((yq9) obj).g();
                return;
            default:
                gr9 gr9Var = (gr9) obj;
                jl0 jl0Var2 = gr9Var.a;
                if (jl0Var2 != null) {
                    jl0Var2.s = true;
                    jl0Var2.r = gr9Var.r.r2;
                }
                gr9Var.w();
                fn9 fn9Var = gr9Var.F;
                if (fn9Var != null && gr9Var.a != null) {
                    fn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(long j, c38 c38Var) {
        f2e.a(j, c38Var, ((y4a) this.b).c);
    }

    @Override
    public final boolean r(defpackage.rl3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.q5c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik9.r(rl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, q5c):boolean");
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
