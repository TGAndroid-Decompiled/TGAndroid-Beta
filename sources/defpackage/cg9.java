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
public final class cg9 implements nhc, dv3, ck9, sk3, ed, h3a, oq9, mg0, yl0, nq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, gb9, jf9, fb9, hbb, sh2 {
    public final byte a;
    public final Object b;

    public cg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a() {
        ija ijaVar = (ija) this.b;
        float progress = 1.0f - (ijaVar.d.getProgress() * 0.143f);
        ne0 ne0Var = ijaVar.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        ijaVar.invalidate();
    }

    @Override
    public final hx5 b(tk9 tk9Var) {
        return hx5.K((nl9) ((xb9) this.b).b, tk9Var);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        xv9 xv9Var = (xv9) this.b;
        if (z && !z2) {
            xv9Var.a();
        }
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                r0a r0aVar = (r0a) obj;
                zx0 zx0Var = r0aVar.c;
                z77 E = zx0Var.E(i);
                r0a r0aVar2 = (r0a) zx0Var.d;
                if (E == null) {
                    return false;
                }
                if (!r0aVar.J.j0()) {
                    r0aVar.J.i();
                    zx0Var.l(0, r0aVar2.r);
                }
                if (r0aVar.J.j0()) {
                    r0aVar.J.s(E, view, 0);
                    if (!r0aVar.J.j0()) {
                        zx0Var.l(0, r0aVar2.r);
                    }
                    ri4 ri4Var = r0aVar.K;
                    int e1 = E.e1();
                    ri4Var.a = z77.B0(E.k);
                    ri4Var.b = e1;
                }
                return true;
            default:
                return ((c7a) obj).U0(i, view);
        }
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

    public final void d(int i) {
        qj9 qj9Var = (qj9) this.b;
        qj9Var.c = i;
        qj9Var.e(i);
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
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                hk9 hk9Var = (hk9) obj;
                tk9 tk9Var = hk9Var.d;
                xk0 xk0Var = hk9Var.f;
                if (xk0Var != null) {
                    xk0Var.s = true;
                    xk0Var.r = tk9Var.r2;
                }
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = cr9.f(tk9Var.getText());
                    }
                }
                nm9 nm9Var = hk9Var.h;
                if (nm9Var != null && hk9Var.f != null) {
                    nm9Var.a.c4();
                    return;
                }
                return;
            case 8:
                ((eq9) obj).g();
                return;
            default:
                nq9 nq9Var = (nq9) obj;
                xk0 xk0Var2 = nq9Var.a;
                if (xk0Var2 != null) {
                    xk0Var2.s = true;
                    xk0Var2.r = nq9Var.r.r2;
                }
                nq9Var.w();
                mm9 mm9Var = nq9Var.F;
                if (mm9Var != null && nq9Var.a != null) {
                    mm9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(long j, j28 j28Var) {
        c1e.a(j, j28Var, ((f4a) this.b).c);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        z77 z77Var = ((ro9) this.b).Z;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(z77Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                q8a q8aVar = (q8a) obj;
                if (q8aVar != null) {
                    q8aVar.c();
                    return;
                }
                return;
            default:
                tab tabVar = (tab) obj;
                if (z) {
                    tabVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                eg9 eg9Var = (eg9) obj3;
                cdc cdcVar = (cdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                fg9 fg9Var = eg9Var.w;
                if (cdcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = eg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(cdcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = fg9.r1;
                            fg9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = eg9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(cdcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = fg9.r1;
                            fg9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = eg9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = fg9.r1;
                            fg9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = cdcVar.m;
                    int i4 = fg9.r1;
                    fg9Var.F0(charSequence, null, null);
                    return;
                }
                return;
            default:
                cdc cdcVar2 = (cdc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((en9[]) obj3)[0] != null && (view2 instanceof ar9)) {
                    ((ar9) view2).A();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(vsb vsbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void m(Canvas canvas) {
        tv9 tv9Var = (tv9) this.b;
        Paint paint = tv9Var.K;
        RectF rectF = tv9Var.d;
        tv9Var.d(canvas);
        uv9 uv9Var = tv9Var.P;
        FrameLayout frameLayout = uv9Var.h;
        TextureView textureView = uv9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - uv9Var.U) * gl.M(12.0f);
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
    public final boolean q(defpackage.yk3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.t4c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg9.q(yk3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, t4c):boolean");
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
            case 16:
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
