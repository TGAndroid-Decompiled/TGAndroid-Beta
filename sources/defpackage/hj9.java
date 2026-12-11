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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class hj9 implements vkc, fw3, ym9, ul3, ud, h6a, lt9, lh0, wm0, at5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, oe9, ty7, ni9, ne9, teb, oi2 {
    public final byte a;
    public final Object b;

    public hj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        ((f6a) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return kbd.b;
    }

    @Override
    public final void a() {
        jma jmaVar = (jma) this.b;
        float progress = 1.0f - (jmaVar.d.getProgress() * 0.143f);
        lf0 lf0Var = jmaVar.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        jmaVar.invalidate();
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        wy9 wy9Var = (wy9) this.b;
        if (z && !z2) {
            wy9Var.a();
        }
    }

    public final void b(int i) {
        mm9 mm9Var = (mm9) this.b;
        mm9Var.c = i;
        mm9Var.e(i);
    }

    @Override
    public final void c(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj9.c(float, float, int, android.view.View):void");
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                p3a p3aVar = (p3a) obj;
                wy0 wy0Var = p3aVar.c;
                ca7 E = wy0Var.E(i);
                p3a p3aVar2 = (p3a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!p3aVar.J.U()) {
                    p3aVar.J.j();
                    wy0Var.m(0, p3aVar2.r);
                }
                if (p3aVar.J.U()) {
                    p3aVar.J.r(E, view, 0);
                    if (!p3aVar.J.U()) {
                        wy0Var.m(0, p3aVar2.r);
                    }
                    ck4 ck4Var = p3aVar.K;
                    int f1 = E.f1();
                    ck4Var.a = ca7.B0(E.k);
                    ck4Var.b = f1;
                }
                return true;
            default:
                return ((aaa) obj).U0(i, view);
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final uz5 e(pn9 pn9Var) {
        return uz5.K((ko9) ((tf8) this.b).b, pn9Var);
    }

    @Override
    public final void f(float f) {
        ca7 ca7Var = ((pr9) this.b).Z;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(ca7Var, f);
    }

    @Override
    public final void h(boolean z) {
        pba pbaVar = (pba) this.b;
        if (pbaVar != null) {
            pbaVar.c();
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = (jj9) obj3;
                ggc ggcVar = (ggc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                kj9 kj9Var = jj9Var.w;
                if (ggcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = jj9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ggcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = kj9.r1;
                            kj9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = jj9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ggcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = kj9.r1;
                            kj9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = jj9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = kj9.r1;
                            kj9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = ggcVar.m;
                    int i4 = kj9.r1;
                    kj9Var.F0(charSequence, null, null);
                    return;
                }
                return;
            default:
                ggc ggcVar2 = (ggc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((cq9[]) obj3)[0] != null && (view2 instanceof xt9)) {
                    ((xt9) view2).A();
                    return;
                }
                return;
        }
    }

    public final void j(Canvas canvas) {
        ty9 ty9Var = (ty9) this.b;
        Paint paint = ty9Var.K;
        RectF rectF = ty9Var.d;
        ty9Var.d(canvas);
        uy9 uy9Var = ty9Var.P;
        FrameLayout frameLayout = uy9Var.h;
        TextureView textureView = uy9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - uy9Var.U) * am.M(12.0f);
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
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                dn9 dn9Var = (dn9) obj;
                pn9 pn9Var = dn9Var.d;
                wl0 wl0Var = dn9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = pn9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = zt9.f(pn9Var.getText());
                    }
                }
                kp9 kp9Var = dn9Var.h;
                if (kp9Var != null && dn9Var.f != null) {
                    kp9Var.a.d4();
                    return;
                }
                return;
            case 8:
                ((ct9) obj).g();
                return;
            default:
                kt9 kt9Var = (kt9) obj;
                wl0 wl0Var2 = kt9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = kt9Var.r.r2;
                }
                kt9Var.w();
                jp9 jp9Var = kt9Var.F;
                if (jp9Var != null && kt9Var.a != null) {
                    jp9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        ((nh7) this.b).run();
    }

    @Override
    public final void q(long j, o58 o58Var) {
        m4e.a(j, o58Var, ((f7a) this.b).c);
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(defpackage.am3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.z7c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj9.t(am3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, z7c):boolean");
    }

    @Override
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
