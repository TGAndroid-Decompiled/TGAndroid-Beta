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
public final class fg9 implements qhc, ev3, fk9, sk3, ed, k3a, rq9, mg0, yl0, oq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, jb9, mf9, ib9, kbb, sh2 {
    public final byte a;
    public final Object b;

    public fg9(Object obj, byte b) {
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
        lja ljaVar = (lja) this.b;
        float progress = 1.0f - (ljaVar.d.getProgress() * 0.143f);
        ne0 ne0Var = ljaVar.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        ljaVar.invalidate();
    }

    @Override
    public final ix5 b(wk9 wk9Var) {
        return ix5.K((ql9) ((ac9) this.b).b, wk9Var);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        aw9 aw9Var = (aw9) this.b;
        if (z && !z2) {
            aw9Var.a();
        }
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                t0a t0aVar = (t0a) obj;
                zx0 zx0Var = t0aVar.c;
                a87 E = zx0Var.E(i);
                t0a t0aVar2 = (t0a) zx0Var.d;
                if (E == null) {
                    return false;
                }
                if (!t0aVar.J.j0()) {
                    t0aVar.J.i();
                    zx0Var.l(0, t0aVar2.r);
                }
                if (t0aVar.J.j0()) {
                    t0aVar.J.s(E, view, 0);
                    if (!t0aVar.J.j0()) {
                        zx0Var.l(0, t0aVar2.r);
                    }
                    si4 si4Var = t0aVar.K;
                    int e1 = E.e1();
                    si4Var.a = a87.B0(E.k);
                    si4Var.b = e1;
                }
                return true;
            default:
                return ((f7a) obj).U0(i, view);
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
        tj9 tj9Var = (tj9) this.b;
        tj9Var.c = i;
        tj9Var.e(i);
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
                kk9 kk9Var = (kk9) obj;
                wk9 wk9Var = kk9Var.d;
                xk0 xk0Var = kk9Var.f;
                if (xk0Var != null) {
                    xk0Var.s = true;
                    xk0Var.r = wk9Var.r2;
                }
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = fr9.f(wk9Var.getText());
                    }
                }
                qm9 qm9Var = kk9Var.h;
                if (qm9Var != null && kk9Var.f != null) {
                    qm9Var.a.c4();
                    return;
                }
                return;
            case 8:
                ((hq9) obj).g();
                return;
            default:
                qq9 qq9Var = (qq9) obj;
                xk0 xk0Var2 = qq9Var.a;
                if (xk0Var2 != null) {
                    xk0Var2.s = true;
                    xk0Var2.r = qq9Var.r.r2;
                }
                qq9Var.w();
                pm9 pm9Var = qq9Var.F;
                if (pm9Var != null && qq9Var.a != null) {
                    pm9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(long j, m28 m28Var) {
        f1e.a(j, m28Var, ((i4a) this.b).c);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        a87 a87Var = ((uo9) this.b).Z;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
        MediaController.z().k0(a87Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                t8a t8aVar = (t8a) obj;
                if (t8aVar != null) {
                    t8aVar.c();
                    return;
                }
                return;
            default:
                wab wabVar = (wab) obj;
                if (z) {
                    wabVar.p(30, false);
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
                hg9 hg9Var = (hg9) obj3;
                fdc fdcVar = (fdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ig9 ig9Var = hg9Var.w;
                if (fdcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = hg9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(fdcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = ig9.r1;
                            ig9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = hg9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(fdcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = ig9.r1;
                            ig9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = hg9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = ig9.r1;
                            ig9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = fdcVar.m;
                    int i4 = ig9.r1;
                    ig9Var.F0(charSequence, null, null);
                    return;
                }
                return;
            default:
                fdc fdcVar2 = (fdc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((hn9[]) obj3)[0] != null && (view2 instanceof dr9)) {
                    ((dr9) view2).A();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(ysb ysbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void m(Canvas canvas) {
        wv9 wv9Var = (wv9) this.b;
        Paint paint = wv9Var.K;
        RectF rectF = wv9Var.d;
        wv9Var.d(canvas);
        xv9 xv9Var = wv9Var.P;
        FrameLayout frameLayout = xv9Var.h;
        TextureView textureView = xv9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - xv9Var.U) * gl.M(12.0f);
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
    public final boolean q(defpackage.yk3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.w4c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg9.q(yk3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, w4c):boolean");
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
