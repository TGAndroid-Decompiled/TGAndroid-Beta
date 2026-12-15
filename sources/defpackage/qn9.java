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
public final class qn9 implements tw3, do9, omc, hm3, vd, l7a, qu9, lh0, wm0, vt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, qf9, sz7, pj9, pf9, fgb, aj2 {
    public final byte a;
    public final Object b;

    public qn9(Object obj, byte b) {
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
        tna tnaVar = (tna) this.b;
        float progress = 1.0f - (tnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = tnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        tnaVar.invalidate();
    }

    public final void b(int i) {
        rn9 rn9Var = (rn9) this.b;
        rn9Var.c = i;
        rn9Var.e(i);
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                u4a u4aVar = (u4a) obj;
                wy0 wy0Var = u4aVar.c;
                xa7 E = wy0Var.E(i);
                u4a u4aVar2 = (u4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!u4aVar.J.u()) {
                    u4aVar.J.h();
                    wy0Var.m(0, u4aVar2.r);
                }
                if (u4aVar.J.u()) {
                    u4aVar.J.i(E, view, 0);
                    if (!u4aVar.J.u()) {
                        wy0Var.m(0, u4aVar2.r);
                    }
                    ok4 ok4Var = u4aVar.K;
                    int f1 = E.f1();
                    ok4Var.a = xa7.B0(E.k);
                    ok4Var.b = f1;
                }
                return true;
            default:
                return ((fba) obj).U0(i, view);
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
    public final q06 d(vo9 vo9Var) {
        return q06.K((pp9) ((hx8) this.b).b, vo9Var);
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
                io9 io9Var = (io9) obj;
                vo9 vo9Var = io9Var.d;
                wl0 wl0Var = io9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = vo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ev9.f(vo9Var.getText());
                    }
                }
                pq9 pq9Var = io9Var.h;
                if (pq9Var != null && io9Var.f != null) {
                    pq9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((hu9) obj).g();
                return;
            default:
                pu9 pu9Var = (pu9) obj;
                wl0 wl0Var2 = pu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = pu9Var.r.r2;
                }
                pu9Var.w();
                oq9 oq9Var = pu9Var.F;
                if (oq9Var != null && pu9Var.a != null) {
                    oq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(float f) {
        xa7 xa7Var = ((us9) this.b).Z;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.y().f0(xa7Var, f);
    }

    @Override
    public final void g(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn9.g(float, float, int, android.view.View):void");
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                tca tcaVar = (tca) obj;
                if (tcaVar != null) {
                    tcaVar.c();
                    return;
                }
                return;
            default:
                rfb rfbVar = (rfb) obj;
                if (z) {
                    rfbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((gr9[]) this.b)[0] != null && (view instanceof cv9)) {
            ((cv9) view).A();
        }
    }

    public final void k(Canvas canvas) {
        yz9 yz9Var = (yz9) this.b;
        Paint paint = yz9Var.K;
        RectF rectF = yz9Var.d;
        yz9Var.d(canvas);
        zz9 zz9Var = yz9Var.P;
        FrameLayout frameLayout = zz9Var.h;
        TextureView textureView = zz9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - zz9Var.U) * bm.M(12.0f);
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
    public final int m(rxb rxbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void o(de deVar, int i) {
        ((ki7) this.b).run();
    }

    @Override
    public final boolean r(defpackage.nm3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.s9c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn9.r(nm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, s9c):boolean");
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        ((j7a) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return edd.b;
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
        b0a b0aVar = (b0a) this.b;
        if (z && !z2) {
            b0aVar.a();
        }
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(long j, p68 p68Var) {
        e6e.a(j, p68Var, ((j8a) this.b).c);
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
