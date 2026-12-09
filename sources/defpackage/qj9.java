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
public final class qj9 implements elc, hw3, hn9, vl3, vd, n6a, st9, kh0, vm0, bt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, xe9, wi9, we9, yeb, oi2 {
    public final byte a;
    public final Object b;

    public qj9(Object obj, byte b) {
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
        qma qmaVar = (qma) this.b;
        float progress = 1.0f - (qmaVar.d.getProgress() * 0.143f);
        lf0 lf0Var = qmaVar.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        qmaVar.invalidate();
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        fz9 fz9Var = (fz9) this.b;
        if (z && !z2) {
            fz9Var.a();
        }
    }

    public final void b(int i) {
        vm9 vm9Var = (vm9) this.b;
        vm9Var.c = i;
        vm9Var.e(i);
    }

    @Override
    public final void c(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj9.c(float, float, int, android.view.View):void");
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
                y3a y3aVar = (y3a) obj;
                wy0 wy0Var = y3aVar.c;
                pa7 E = wy0Var.E(i);
                y3a y3aVar2 = (y3a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!y3aVar.J.x()) {
                    y3aVar.J.j();
                    wy0Var.m(0, y3aVar2.r);
                }
                if (y3aVar.J.x()) {
                    y3aVar.J.n(E, view, 0);
                    if (!y3aVar.J.x()) {
                        wy0Var.m(0, y3aVar2.r);
                    }
                    ck4 ck4Var = y3aVar.K;
                    int f1 = E.f1();
                    ck4Var.a = pa7.B0(E.k);
                    ck4Var.b = f1;
                }
                return true;
            default:
                return ((iaa) obj).U0(i, view);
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
    public final wz5 e(yn9 yn9Var) {
        return wz5.K((so9) ((wl8) this.b).b, yn9Var);
    }

    @Override
    public final void f(float f) {
        pa7 pa7Var = ((wr9) this.b).Z;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(pa7Var, f);
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                wba wbaVar = (wba) obj;
                if (wbaVar != null) {
                    wbaVar.c();
                    return;
                }
                return;
            default:
                keb kebVar = (keb) obj;
                if (z) {
                    kebVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                sj9 sj9Var = (sj9) obj3;
                sgc sgcVar = (sgc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                tj9 tj9Var = sj9Var.w;
                if (sgcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = sj9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(sgcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = tj9.r1;
                            tj9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = sj9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(sgcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = tj9.r1;
                            tj9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = sj9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = tj9.r1;
                            tj9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = sgcVar.m;
                    int i4 = tj9.r1;
                    tj9Var.F0(charSequence, null, null);
                    return;
                }
                return;
            default:
                sgc sgcVar2 = (sgc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((jq9[]) obj3)[0] != null && (view2 instanceof fu9)) {
                    ((fu9) view2).A();
                    return;
                }
                return;
        }
    }

    public final void j(Canvas canvas) {
        cz9 cz9Var = (cz9) this.b;
        Paint paint = cz9Var.K;
        RectF rectF = cz9Var.d;
        cz9Var.d(canvas);
        dz9 dz9Var = cz9Var.P;
        FrameLayout frameLayout = dz9Var.h;
        TextureView textureView = dz9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - dz9Var.U) * bm.M(12.0f);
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
    public final int l(iwb iwbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void m(de deVar, int i) {
        ((nh7) this.b).run();
    }

    @Override
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                mn9 mn9Var = (mn9) obj;
                yn9 yn9Var = mn9Var.d;
                vl0 vl0Var = mn9Var.f;
                if (vl0Var != null) {
                    vl0Var.s = true;
                    vl0Var.r = yn9Var.r2;
                }
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = hu9.f(yn9Var.getText());
                    }
                }
                sp9 sp9Var = mn9Var.h;
                if (sp9Var != null && mn9Var.f != null) {
                    sp9Var.a.d4();
                    return;
                }
                return;
            case 8:
                ((jt9) obj).g();
                return;
            default:
                rt9 rt9Var = (rt9) obj;
                vl0 vl0Var2 = rt9Var.a;
                if (vl0Var2 != null) {
                    vl0Var2.s = true;
                    vl0Var2.r = rt9Var.r.r2;
                }
                rt9Var.w();
                rp9 rp9Var = rt9Var.F;
                if (rp9Var != null && rt9Var.a != null) {
                    rp9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void q(long j, z58 z58Var) {
        t4e.a(j, z58Var, ((l7a) this.b).c);
    }

    @Override
    public final boolean r(defpackage.bm3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.f8c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj9.r(bm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, f8c):boolean");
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
    public final boolean u(bm3 bm3Var) {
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
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
