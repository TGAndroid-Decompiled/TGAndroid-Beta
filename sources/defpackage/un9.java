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
public final class un9 implements ww3, ho9, xmc, im3, vd, p7a, uu9, lh0, wm0, yt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, uf9, wz7, tj9, tf9, jgb, aj2 {
    public final byte a;
    public final Object b;

    public un9(Object obj, byte b) {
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
        xna xnaVar = (xna) this.b;
        float progress = 1.0f - (xnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = xnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        xnaVar.invalidate();
    }

    public final void b(int i) {
        vn9 vn9Var = (vn9) this.b;
        vn9Var.c = i;
        vn9Var.e(i);
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                y4a y4aVar = (y4a) obj;
                wy0 wy0Var = y4aVar.c;
                bb7 E = wy0Var.E(i);
                y4a y4aVar2 = (y4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!y4aVar.J.u()) {
                    y4aVar.J.h();
                    wy0Var.m(0, y4aVar2.r);
                }
                if (y4aVar.J.u()) {
                    y4aVar.J.i(E, view, 0);
                    if (!y4aVar.J.u()) {
                        wy0Var.m(0, y4aVar2.r);
                    }
                    rk4 rk4Var = y4aVar.K;
                    int f1 = E.f1();
                    rk4Var.a = bb7.B0(E.k);
                    rk4Var.b = f1;
                }
                return true;
            default:
                return ((jba) obj).U0(i, view);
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
    public final t06 d(zo9 zo9Var) {
        return t06.K((up9) ((lx8) this.b).b, zo9Var);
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
                mo9 mo9Var = (mo9) obj;
                zo9 zo9Var = mo9Var.d;
                wl0 wl0Var = mo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = zo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = iv9.f(zo9Var.getText());
                    }
                }
                tq9 tq9Var = mo9Var.h;
                if (tq9Var != null && mo9Var.f != null) {
                    tq9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((lu9) obj).g();
                return;
            default:
                tu9 tu9Var = (tu9) obj;
                wl0 wl0Var2 = tu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = tu9Var.r.r2;
                }
                tu9Var.w();
                sq9 sq9Var = tu9Var.F;
                if (sq9Var != null && tu9Var.a != null) {
                    sq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(float f) {
        bb7 bb7Var = ((ys9) this.b).Z;
        if (bb7Var == null) {
            return;
        }
        bb7Var.b0 = f;
        MediaController.y().f0(bb7Var, f);
    }

    @Override
    public final void g(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un9.g(float, float, int, android.view.View):void");
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                xca xcaVar = (xca) obj;
                if (xcaVar != null) {
                    xcaVar.c();
                    return;
                }
                return;
            default:
                vfb vfbVar = (vfb) obj;
                if (z) {
                    vfbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((kr9[]) this.b)[0] != null && (view instanceof gv9)) {
            ((gv9) view).A();
        }
    }

    public final void k(Canvas canvas) {
        c0a c0aVar = (c0a) this.b;
        Paint paint = c0aVar.K;
        RectF rectF = c0aVar.d;
        c0aVar.d(canvas);
        d0a d0aVar = c0aVar.P;
        FrameLayout frameLayout = d0aVar.h;
        TextureView textureView = d0aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - d0aVar.U) * bm.M(12.0f);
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
    public final int m(ayb aybVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void o(de deVar, int i) {
        ((oi7) this.b).run();
    }

    @Override
    public final boolean r(defpackage.om3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.bac r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un9.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, bac):boolean");
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        ((n7a) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return pdd.b;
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
        f0a f0aVar = (f0a) this.b;
        if (z && !z2) {
            f0aVar.a();
        }
    }

    @Override
    public final void u(long j, t68 t68Var) {
        q6e.a(j, t68Var, ((n8a) this.b).c);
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
