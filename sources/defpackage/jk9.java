package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class jk9 implements lk9, ko9, iyc, r04, yw9, aq3, we, yga, k3a, xi0, mo0, b06, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, x78, ks9 {
    public final byte a;
    public final Object b;

    public jk9(ml3 ml3Var, vq9 vq9Var) {
        this.a = (byte) 3;
        this.b = ml3Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        ((wga) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return rqd.b;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void Z(float f) {
        fi7 fi7Var = ((o1a) this.b).c0;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(fi7Var, f);
    }

    public final void a(int i) {
        mw9 mw9Var = (mw9) this.b;
        mw9Var.c = i;
        mw9Var.e(i);
    }

    public final void b(Canvas canvas) {
        e9a e9aVar = (e9a) this.b;
        Paint paint = e9aVar.N;
        RectF rectF = e9aVar.d;
        e9aVar.d(canvas);
        f9a f9aVar = e9aVar.S;
        FrameLayout frameLayout = f9aVar.h;
        TextureView textureView = f9aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - f9aVar.X) * cn.M(12.0f);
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
    public final g76 c(px9 px9Var) {
        return g76.K((ly9) ((eg9) this.b).b, px9Var);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        il9 il9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                jl9 jl9Var = (jl9) obj;
                ArrayList arrayList = jl9Var.n;
                if (jl9Var.f.d(i) == 0 && (il9Var = jl9Var.J) != null) {
                    il9Var.h(fi7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            default:
                gea geaVar = (gea) obj;
                j01 j01Var = geaVar.c;
                fi7 E = j01Var.E(i);
                gea geaVar2 = (gea) j01Var.d;
                if (E == null) {
                    return false;
                }
                if (!geaVar.M.r()) {
                    geaVar.M.c();
                    j01Var.m(0, geaVar2.r);
                }
                if (!geaVar.M.r()) {
                    return true;
                }
                geaVar.M.g(E, view, 0);
                if (!geaVar.M.r()) {
                    j01Var.m(0, geaVar2.r);
                }
                op4 op4Var = geaVar.N;
                int i1 = E.i1();
                op4Var.a = fi7.E0(E.k);
                op4Var.b = i1;
                return true;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final void k(long j, ye8 ye8Var) {
        ake.a(j, ye8Var, ((yha) this.b).c);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ((uo9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 3:
            default:
                htc htcVar = (htc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((b0a[]) obj3)[0] != null && (view instanceof w3a)) {
                    ((w3a) view).A();
                    return;
                }
                return;
            case 4:
                ft9 ft9Var = (ft9) obj3;
                htc htcVar2 = (htc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                gt9 gt9Var = ft9Var.w;
                if (htcVar2.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ft9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(htcVar2.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = gt9.u1;
                            gt9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ft9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(htcVar2.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = gt9.u1;
                            gt9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ft9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = gt9.u1;
                            gt9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = htcVar2.m;
                    int i4 = gt9.u1;
                    gt9Var.G0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h9a h9aVar = (h9a) this.b;
        if (z && !z2) {
            h9aVar.a();
        }
    }

    @Override
    public final boolean t(defpackage.gq3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.qkc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk9.t(gq3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, qkc):boolean");
    }

    @Override
    public final void u() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                dx9 dx9Var = (dx9) obj;
                px9 px9Var = dx9Var.d;
                nn0 nn0Var = dx9Var.f;
                if (nn0Var != null) {
                    nn0Var.s = true;
                    nn0Var.r = px9Var.u2;
                }
                if (nn0Var != null) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = y3a.f(px9Var.getText());
                    }
                }
                kz9 kz9Var = dx9Var.h;
                if (kz9Var != null && dx9Var.f != null) {
                    kz9Var.a.e4();
                    return;
                }
                return;
            case 12:
                ((b3a) obj).h();
                return;
            default:
                j3a j3aVar = (j3a) obj;
                nn0 nn0Var2 = j3aVar.a;
                if (nn0Var2 != null) {
                    nn0Var2.s = true;
                    nn0Var2.r = j3aVar.r.u2;
                }
                j3aVar.w();
                jz9 jz9Var = j3aVar.I;
                if (jz9Var != null && j3aVar.a != null) {
                    jz9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        ((sp7) this.b).run();
    }

    public jk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
