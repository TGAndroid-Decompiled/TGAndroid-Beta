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
public final class gh9 implements aqc, xw3, eq9, im3, vd, m9a, rw9, lh0, um0, ku5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, rh9, l18, ql9, qh9 {
    public final byte a;
    public final Object b;

    public gh9(qh3 qh3Var, ck9 ck9Var) {
        this.a = (byte) 1;
        this.b = qh3Var;
    }

    @Override
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        ((k9a) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return bhd.b;
    }

    public final void a(int i) {
        sp9 sp9Var = (sp9) this.b;
        sp9Var.c = i;
        sp9Var.e(i);
    }

    public final void b(Canvas canvas) {
        x1a x1aVar = (x1a) this.b;
        Paint paint = x1aVar.K;
        RectF rectF = x1aVar.d;
        x1aVar.d(canvas);
        y1a y1aVar = x1aVar.P;
        FrameLayout frameLayout = y1aVar.h;
        TextureView textureView = y1aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - y1aVar.U) * bm.M(12.0f);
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
    public final void c(float f) {
        fc7 fc7Var = ((vu9) this.b).Z;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(fc7Var, f);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final g16 d(wq9 wq9Var) {
        return g16.K((sr9) ((wh8) this.b).b, wq9Var);
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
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
            case 24:
                w6a w6aVar = (w6a) obj;
                sy0 sy0Var = w6aVar.c;
                fc7 E = sy0Var.E(i);
                w6a w6aVar2 = (w6a) sy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!w6aVar.J.m()) {
                    w6aVar.J.c();
                    sy0Var.m(0, w6aVar2.r);
                }
                if (w6aVar.J.m()) {
                    w6aVar.J.f(E, view, 0);
                    if (!w6aVar.J.m()) {
                        sy0Var.m(0, w6aVar2.r);
                    }
                    nk4 nk4Var = w6aVar.K;
                    int i1 = E.i1();
                    nk4Var.a = fc7.E0(E.k);
                    nk4Var.b = i1;
                }
                return true;
            default:
                return ((gda) obj).V0(i, view);
        }
    }

    @Override
    public final void f(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh9.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((bi9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 1:
            default:
                ykc ykcVar = (ykc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((ht9[]) obj3)[0] != null && (view instanceof dx9)) {
                    ((dx9) view).A();
                    return;
                }
                return;
            case 2:
                lm9 lm9Var = (lm9) obj3;
                ykc ykcVar2 = (ykc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                mm9 mm9Var = lm9Var.w;
                if (ykcVar2.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = lm9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ykcVar2.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = mm9.r1;
                            mm9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = lm9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ykcVar2.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = mm9.r1;
                            mm9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = lm9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = mm9.r1;
                            mm9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = ykcVar2.m;
                    int i4 = mm9.r1;
                    mm9Var.G0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void p() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jq9 jq9Var = (jq9) obj;
                wq9 wq9Var = jq9Var.d;
                vl0 vl0Var = jq9Var.f;
                if (vl0Var != null) {
                    vl0Var.s = true;
                    vl0Var.r = wq9Var.r2;
                }
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = fx9.f(wq9Var.getText());
                    }
                }
                qs9 qs9Var = jq9Var.h;
                if (qs9Var != null && jq9Var.f != null) {
                    qs9Var.a.e4();
                    return;
                }
                return;
            case 10:
                ((iw9) obj).g();
                return;
            default:
                qw9 qw9Var = (qw9) obj;
                vl0 vl0Var2 = qw9Var.a;
                if (vl0Var2 != null) {
                    vl0Var2.s = true;
                    vl0Var2.r = qw9Var.r.r2;
                }
                qw9Var.w();
                ps9 ps9Var = qw9Var.F;
                if (ps9Var != null && qw9Var.a != null) {
                    ps9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r(defpackage.om3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.scc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh9.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, scc):boolean");
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
        ((sj7) this.b).run();
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a2a a2aVar = (a2a) this.b;
        if (z && !z2) {
            a2aVar.a();
        }
    }

    @Override
    public final void x(long j, m88 m88Var) {
        w9e.a(j, m88Var, ((kaa) this.b).c);
    }

    public gh9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
