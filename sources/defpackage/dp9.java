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
public final class dp9 implements wvc, jz3, gv9, vo3, wd, ifa, u1a, wh0, mn0, uy5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, rm9, i68, sq9, qm9, cob {
    public final byte a;
    public final Object b;

    public dp9(hk3 hk3Var, cp9 cp9Var) {
        this.a = (byte) 0;
        this.b = hk3Var;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        ((gfa) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return cod.b;
    }

    public final void a(int i) {
        uu9 uu9Var = (uu9) this.b;
        uu9Var.c = i;
        uu9Var.e(i);
    }

    public final void b(Canvas canvas) {
        q7a q7aVar = (q7a) this.b;
        Paint paint = q7aVar.N;
        RectF rectF = q7aVar.d;
        q7aVar.d(canvas);
        r7a r7aVar = q7aVar.S;
        FrameLayout frameLayout = r7aVar.h;
        TextureView textureView = r7aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - r7aVar.X) * cm.M(12.0f);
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
    public final y56 c(yv9 yv9Var) {
        return y56.K((tw9) ((kf8) this.b).b, yv9Var);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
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
            case 23:
                rca rcaVar = (rca) obj;
                kz0 kz0Var = rcaVar.c;
                ug7 E = kz0Var.E(i);
                rca rcaVar2 = (rca) kz0Var.d;
                if (E == null) {
                    return false;
                }
                if (!rcaVar.M.k()) {
                    rcaVar.M.c();
                    kz0Var.m(0, rcaVar2.r);
                }
                if (rcaVar.M.k()) {
                    rcaVar.M.g(E, view, 0);
                    if (!rcaVar.M.k()) {
                        kz0Var.m(0, rcaVar2.r);
                    }
                    ho4 ho4Var = rcaVar.N;
                    int f1 = E.f1();
                    ho4Var.a = ug7.B0(E.k);
                    ho4Var.b = f1;
                }
                return true;
            default:
                return ((eja) obj).U0(i, view);
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final void e(float f) {
        ug7 ug7Var = ((xz9) this.b).c0;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(ug7Var, f);
    }

    @Override
    public final void f(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp9.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void h(boolean z) {
        tka tkaVar = (tka) this.b;
        if (tkaVar != null) {
            tkaVar.c();
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                lv9 lv9Var = (lv9) obj;
                yv9 yv9Var = lv9Var.d;
                mm0 mm0Var = lv9Var.f;
                if (mm0Var != null) {
                    mm0Var.s = true;
                    mm0Var.r = yv9Var.u2;
                }
                if (mm0Var != null) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = i2a.f(yv9Var.getText());
                    }
                }
                sx9 sx9Var = lv9Var.h;
                if (sx9Var != null && lv9Var.f != null) {
                    sx9Var.a.d4();
                    return;
                }
                return;
            case 9:
                ((l1a) obj).g();
                return;
            default:
                t1a t1aVar = (t1a) obj;
                mm0 mm0Var2 = t1aVar.a;
                if (mm0Var2 != null) {
                    mm0Var2.s = true;
                    mm0Var2.r = t1aVar.r.u2;
                }
                t1aVar.w();
                rx9 rx9Var = t1aVar.I;
                if (rx9Var != null && t1aVar.a != null) {
                    rx9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(long j, jd8 jd8Var) {
        khe.a(j, jd8Var, ((jga) this.b).c);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                nr9 nr9Var = (nr9) obj3;
                zqc zqcVar = (zqc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                or9 or9Var = nr9Var.w;
                if (zqcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = nr9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(zqcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = or9.u1;
                            or9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = nr9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(zqcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = or9.u1;
                            or9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = nr9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = or9.u1;
                            or9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = zqcVar.m;
                    int i4 = or9.u1;
                    or9Var.F0(charSequence, null, null);
                    return;
                }
                return;
            default:
                zqc zqcVar2 = (zqc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                if (((ky9[]) obj3)[0] != null && (view2 instanceof g2a)) {
                    ((g2a) view2).A();
                    return;
                }
                return;
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void p(ee eeVar, int i) {
        ((ho7) this.b).run();
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(defpackage.bp3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.lic r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp9.t(bp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, lic):boolean");
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        t7a t7aVar = (t7a) this.b;
        if (z && !z2) {
            t7aVar.a();
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public dp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
