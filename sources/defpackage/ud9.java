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
public final class ud9 implements efc, fu3, vh9, xj3, ed, b1a, go9, cg0, nl0, no5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, b99, bd9, a99, z8b, yg2 {
    public final byte a;
    public final Object b;

    public ud9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final gv5 a(mi9 mi9Var) {
        return gv5.K((gj9) ((r29) this.b).b, mi9Var);
    }

    @Override
    public final void b() {
        aha ahaVar = (aha) this.b;
        float progress = 1.0f - (ahaVar.d.getProgress() * 0.143f);
        de0 de0Var = ahaVar.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        ahaVar.invalidate();
    }

    @Override
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ai9 ai9Var = (ai9) obj;
                mi9 mi9Var = ai9Var.d;
                mk0 mk0Var = ai9Var.f;
                if (mk0Var != null) {
                    mk0Var.s = true;
                    mk0Var.r = mi9Var.r2;
                }
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = uo9.f(mi9Var.getText());
                    }
                }
                gk9 gk9Var = ai9Var.h;
                if (gk9Var != null && ai9Var.f != null) {
                    gk9Var.a.Z3();
                    return;
                }
                return;
            case 8:
                ((xn9) obj).g();
                return;
            default:
                fo9 fo9Var = (fo9) obj;
                mk0 mk0Var2 = fo9Var.a;
                if (mk0Var2 != null) {
                    mk0Var2.s = true;
                    mk0Var2.r = fo9Var.r.r2;
                }
                fo9Var.w();
                fk9 fk9Var = fo9Var.F;
                if (fk9Var != null && fo9Var.a != null) {
                    fk9Var.a.Z3();
                    return;
                }
                return;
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

    @Override
    public final void d(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud9.d(float, float, int, android.view.View):void");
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
    public final boolean e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ky9 ky9Var = (ky9) obj;
                ox0 ox0Var = ky9Var.c;
                y57 E = ox0Var.E(i);
                ky9 ky9Var2 = (ky9) ox0Var.d;
                if (E == null) {
                    return false;
                }
                if (!ky9Var.J.u()) {
                    ky9Var.J.e();
                    ox0Var.l(0, ky9Var2.r);
                }
                if (ky9Var.J.u()) {
                    ky9Var.J.h(E, view, 0);
                    if (!ky9Var.J.u()) {
                        ox0Var.l(0, ky9Var2.r);
                    }
                    nh4 nh4Var = ky9Var.K;
                    int e1 = E.e1();
                    nh4Var.a = y57.B0(E.k);
                    nh4Var.b = e1;
                }
                return true;
            default:
                return ((v4a) obj).a1(i, view);
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                j6a j6aVar = (j6a) obj;
                if (j6aVar != null) {
                    j6aVar.c();
                    return;
                }
                return;
            default:
                l8b l8bVar = (l8b) obj;
                if (z) {
                    l8bVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(float f) {
        y57 y57Var = ((km9) this.b).X;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(y57Var, f);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wd9 wd9Var = (wd9) obj3;
                tac tacVar = (tac) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                xd9 xd9Var = wd9Var.w;
                if (tacVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wd9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(tacVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = xd9.v1;
                            xd9Var.L0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wd9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(tacVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = xd9.v1;
                            xd9Var.L0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = wd9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = xd9.v1;
                            xd9Var.L0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = tacVar.m;
                    int i4 = xd9.v1;
                    xd9Var.L0(charSequence, null, null);
                    return;
                }
                return;
            default:
                tac tacVar2 = (tac) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((xk9[]) obj3)[0] != null && (view2 instanceof so9)) {
                    ((so9) view2).A();
                    return;
                }
                return;
        }
    }

    public final void j(int i) {
        jh9 jh9Var = (jh9) this.b;
        jh9Var.c = i;
        jh9Var.e(i);
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(Canvas canvas) {
        nt9 nt9Var = (nt9) this.b;
        Paint paint = nt9Var.K;
        RectF rectF = nt9Var.d;
        nt9Var.d(canvas);
        ot9 ot9Var = nt9Var.P;
        FrameLayout frameLayout = ot9Var.h;
        TextureView textureView = ot9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - ot9Var.U) * gl.M(12.0f);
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
    public final void m(long j, b08 b08Var) {
        fyd.a(j, b08Var, ((z1a) this.b).c);
    }

    @Override
    public final boolean q(defpackage.dk3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.k2c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud9.q(dk3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, k2c):boolean");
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
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qt9 qt9Var = (qt9) this.b;
        if (z && !z2) {
            qt9Var.a();
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        ((tc7) this.b).run();
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
