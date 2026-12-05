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
public final class pl9 implements zv3, cm9, dkc, ll3, nd, j5a, ms9, ah0, lm0, qr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, jd9, ih9, id9, tdb, fi2, yj7 {
    public final byte a;
    public final Object b;

    public pl9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        bqa bqaVar = ((cna) this.b).d;
        bqa.b(bqaVar).q(bqaVar.m1, str, new sma(bqaVar, (byte) 1));
    }

    @Override
    public final void b() {
        ila ilaVar = (ila) this.b;
        float progress = 1.0f - (ilaVar.d.getProgress() * 0.143f);
        bf0 bf0Var = ilaVar.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ilaVar.invalidate();
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zx9 zx9Var = (zx9) this.b;
        if (z && !z2) {
            zx9Var.a();
        }
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                r2a r2aVar = (r2a) obj;
                my0 my0Var = r2aVar.c;
                e97 E = my0Var.E(i);
                r2a r2aVar2 = (r2a) my0Var.d;
                if (E == null) {
                    return false;
                }
                if (!r2aVar.J.A0()) {
                    r2aVar.J.j();
                    my0Var.m(0, r2aVar2.r);
                }
                if (r2aVar.J.A0()) {
                    r2aVar.J.n(E, view, 0);
                    if (!r2aVar.J.A0()) {
                        my0Var.m(0, r2aVar2.r);
                    }
                    wj4 wj4Var = r2aVar.K;
                    int f1 = E.f1();
                    wj4Var.a = e97.B0(E.k);
                    wj4Var.b = f1;
                }
                return true;
            default:
                return ((c9a) obj).U0(i, view);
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

    @Override
    public final ny5 d(tm9 tm9Var) {
        return ny5.K((nn9) ((e59) this.b).b, tm9Var);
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
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                hm9 hm9Var = (hm9) obj;
                tm9 tm9Var = hm9Var.d;
                kl0 kl0Var = hm9Var.f;
                if (kl0Var != null) {
                    kl0Var.s = true;
                    kl0Var.r = tm9Var.r2;
                }
                if (kl0Var != null) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = bt9.f(tm9Var.getText());
                    }
                }
                mo9 mo9Var = hm9Var.h;
                if (mo9Var != null && hm9Var.f != null) {
                    mo9Var.a.c4();
                    return;
                }
                return;
            case 7:
                ((ds9) obj).g();
                return;
            default:
                ls9 ls9Var = (ls9) obj;
                kl0 kl0Var2 = ls9Var.a;
                if (kl0Var2 != null) {
                    kl0Var2.s = true;
                    kl0Var2.r = ls9Var.r.r2;
                }
                ls9Var.w();
                lo9 lo9Var = ls9Var.F;
                if (lo9Var != null && ls9Var.a != null) {
                    lo9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl9.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void g(float f) {
        e97 e97Var = ((qq9) this.b).Z;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(e97Var, f);
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                qaa qaaVar = (qaa) obj;
                if (qaaVar != null) {
                    qaaVar.c();
                    return;
                }
                return;
            default:
                fdb fdbVar = (fdb) obj;
                if (z) {
                    fdbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((dp9[]) this.b)[0] != null && (view instanceof zs9)) {
            ((zs9) view).A();
        }
    }

    @Override
    public final int k(hvb hvbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(int i) {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.c = i;
        ql9Var.e(i);
    }

    public final void m(Canvas canvas) {
        vx9 vx9Var = (vx9) this.b;
        Paint paint = vx9Var.K;
        RectF rectF = vx9Var.d;
        vx9Var.d(canvas);
        wx9 wx9Var = vx9Var.P;
        FrameLayout frameLayout = wx9Var.h;
        TextureView textureView = wx9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - wx9Var.U) * pl.M(12.0f);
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
    public final void n(qd qdVar, int i) {
        ((ag7) this.b).run();
    }

    @Override
    public final void q(long j, l48 l48Var) {
        v3e.a(j, l48Var, ((h6a) this.b).c);
    }

    @Override
    public final boolean r(defpackage.rl3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.f7c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl9.r(rl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, f7c):boolean");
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
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
