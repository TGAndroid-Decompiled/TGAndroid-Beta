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
public final class tj9 implements dv3, gk9, thc, sk3, ed, l3a, sq9, mg0, yl0, nq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, kb9, nf9, jb9, lbb, sh2, ti7 {
    public final byte a;
    public final Object b;

    public tj9(Object obj, byte b) {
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
        foa foaVar = ((ela) this.b).d;
        foa.b(foaVar).q(foaVar.m1, str, new yka(foaVar, (byte) 1));
    }

    @Override
    public final void b() {
        mja mjaVar = (mja) this.b;
        float progress = 1.0f - (mjaVar.d.getProgress() * 0.143f);
        ne0 ne0Var = mjaVar.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        mjaVar.invalidate();
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bw9 bw9Var = (bw9) this.b;
        if (z && !z2) {
            bw9Var.a();
        }
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                v0a v0aVar = (v0a) obj;
                zx0 zx0Var = v0aVar.c;
                z77 E = zx0Var.E(i);
                v0a v0aVar2 = (v0a) zx0Var.d;
                if (E == null) {
                    return false;
                }
                if (!v0aVar.J.j0()) {
                    v0aVar.J.i();
                    zx0Var.l(0, v0aVar2.r);
                }
                if (v0aVar.J.j0()) {
                    v0aVar.J.s(E, view, 0);
                    if (!v0aVar.J.j0()) {
                        zx0Var.l(0, v0aVar2.r);
                    }
                    ri4 ri4Var = v0aVar.K;
                    int e1 = E.e1();
                    ri4Var.a = z77.B0(E.k);
                    ri4Var.b = e1;
                }
                return true;
            default:
                return ((g7a) obj).U0(i, view);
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
        uj9 uj9Var = (uj9) this.b;
        uj9Var.c = i;
        uj9Var.e(i);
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
    public final hx5 e(xk9 xk9Var) {
        return hx5.K((rl9) ((bc9) this.b).b, xk9Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((in9[]) this.b)[0] != null && (view instanceof er9)) {
            ((er9) view).A();
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        z77 z77Var = ((wo9) this.b).Z;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(z77Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                u8a u8aVar = (u8a) obj;
                if (u8aVar != null) {
                    u8aVar.c();
                    return;
                }
                return;
            default:
                xab xabVar = (xab) obj;
                if (z) {
                    xabVar.p(30, false);
                    return;
                }
                return;
        }
    }

    public final void k(Canvas canvas) {
        xv9 xv9Var = (xv9) this.b;
        Paint paint = xv9Var.K;
        RectF rectF = xv9Var.d;
        xv9Var.d(canvas);
        yv9 yv9Var = xv9Var.P;
        FrameLayout frameLayout = yv9Var.h;
        TextureView textureView = yv9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - yv9Var.U) * gl.M(12.0f);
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
    public final int m(atb atbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void p() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lk9 lk9Var = (lk9) obj;
                xk9 xk9Var = lk9Var.d;
                xk0 xk0Var = lk9Var.f;
                if (xk0Var != null) {
                    xk0Var.s = true;
                    xk0Var.r = xk9Var.r2;
                }
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = gr9.f(xk9Var.getText());
                    }
                }
                rm9 rm9Var = lk9Var.h;
                if (rm9Var != null && lk9Var.f != null) {
                    rm9Var.a.c4();
                    return;
                }
                return;
            case 7:
                ((jq9) obj).g();
                return;
            default:
                rq9 rq9Var = (rq9) obj;
                xk0 xk0Var2 = rq9Var.a;
                if (xk0Var2 != null) {
                    xk0Var2.s = true;
                    xk0Var2.r = rq9Var.r.r2;
                }
                rq9Var.w();
                qm9 qm9Var = rq9Var.F;
                if (qm9Var != null && rq9Var.a != null) {
                    qm9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(defpackage.yk3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.y4c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj9.q(yk3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, y4c):boolean");
    }

    @Override
    public final void r(hd hdVar, int i) {
        ((we7) this.b).run();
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
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void t(long j, n28 n28Var) {
        g1e.a(j, n28Var, ((j4a) this.b).c);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
