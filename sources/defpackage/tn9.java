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
public final class tn9 implements vw3, go9, vmc, im3, vd, o7a, tu9, lh0, wm0, xt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, tf9, vz7, sj9, sf9, igb, aj2 {
    public final byte a;
    public final Object b;

    public tn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a() {
        wna wnaVar = (wna) this.b;
        float progress = 1.0f - (wnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = wnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        wnaVar.invalidate();
    }

    public final void b(int i) {
        un9 un9Var = (un9) this.b;
        un9Var.c = i;
        un9Var.e(i);
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                x4a x4aVar = (x4a) obj;
                wy0 wy0Var = x4aVar.c;
                ab7 E = wy0Var.E(i);
                x4a x4aVar2 = (x4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!x4aVar.J.u()) {
                    x4aVar.J.h();
                    wy0Var.m(0, x4aVar2.r);
                }
                if (x4aVar.J.u()) {
                    x4aVar.J.i(E, view, 0);
                    if (!x4aVar.J.u()) {
                        wy0Var.m(0, x4aVar2.r);
                    }
                    qk4 qk4Var = x4aVar.K;
                    int f1 = E.f1();
                    qk4Var.a = ab7.B0(E.k);
                    qk4Var.b = f1;
                }
                return true;
            default:
                return ((iba) obj).U0(i, view);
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
    public final s06 d(yo9 yo9Var) {
        return s06.K((tp9) ((kx8) this.b).b, yo9Var);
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
                lo9 lo9Var = (lo9) obj;
                yo9 yo9Var = lo9Var.d;
                wl0 wl0Var = lo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = yo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = hv9.f(yo9Var.getText());
                    }
                }
                sq9 sq9Var = lo9Var.h;
                if (sq9Var != null && lo9Var.f != null) {
                    sq9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((ku9) obj).g();
                return;
            default:
                su9 su9Var = (su9) obj;
                wl0 wl0Var2 = su9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = su9Var.r.r2;
                }
                su9Var.w();
                rq9 rq9Var = su9Var.F;
                if (rq9Var != null && su9Var.a != null) {
                    rq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(float f) {
        ab7 ab7Var = ((xs9) this.b).Z;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
        MediaController.y().f0(ab7Var, f);
    }

    @Override
    public final void g(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn9.g(float, float, int, android.view.View):void");
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                wca wcaVar = (wca) obj;
                if (wcaVar != null) {
                    wcaVar.c();
                    return;
                }
                return;
            default:
                ufb ufbVar = (ufb) obj;
                if (z) {
                    ufbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((jr9[]) this.b)[0] != null && (view instanceof fv9)) {
            ((fv9) view).A();
        }
    }

    public final void k(Canvas canvas) {
        b0a b0aVar = (b0a) this.b;
        Paint paint = b0aVar.K;
        RectF rectF = b0aVar.d;
        b0aVar.d(canvas);
        c0a c0aVar = b0aVar.P;
        FrameLayout frameLayout = c0aVar.h;
        TextureView textureView = c0aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - c0aVar.U) * bm.M(12.0f);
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
    public final int m(yxb yxbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void o(de deVar, int i) {
        ((ni7) this.b).run();
    }

    @Override
    public final boolean r(defpackage.om3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.z9c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn9.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, z9c):boolean");
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        ((m7a) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return ndd.b;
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
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        e0a e0aVar = (e0a) this.b;
        if (z && !z2) {
            e0aVar.a();
        }
    }

    @Override
    public final void u(long j, s68 s68Var) {
        o6e.a(j, s68Var, ((m8a) this.b).c);
    }

    @Override
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
