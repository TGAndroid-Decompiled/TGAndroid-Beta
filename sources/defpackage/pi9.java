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
public final class pi9 implements ju3, cj9, lgc, ak3, fd, i2a, op9, cg0, nl0, rp5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, ha9, ie9, ga9, gab, zg2, sh7 {
    public final byte a;
    public final Object b;

    public pi9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        yma ymaVar = ((yja) this.b).d;
        yma.b(ymaVar).q(ymaVar.m1, str, new sja(ymaVar, (byte) 1));
    }

    @Override
    public final void b() {
        gia giaVar = (gia) this.b;
        float progress = 1.0f - (giaVar.d.getProgress() * 0.143f);
        de0 de0Var = giaVar.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        giaVar.invalidate();
    }

    public final void c(int i) {
        qi9 qi9Var = (qi9) this.b;
        qi9Var.c = i;
        qi9Var.e(i);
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
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                rz9 rz9Var = (rz9) obj;
                ox0 ox0Var = rz9Var.c;
                a77 E = ox0Var.E(i);
                rz9 rz9Var2 = (rz9) ox0Var.d;
                if (E == null) {
                    return false;
                }
                if (!rz9Var.J.u()) {
                    rz9Var.J.e();
                    ox0Var.l(0, rz9Var2.r);
                }
                if (rz9Var.J.u()) {
                    rz9Var.J.h(E, view, 0);
                    if (!rz9Var.J.u()) {
                        ox0Var.l(0, rz9Var2.r);
                    }
                    th4 th4Var = rz9Var.K;
                    int e1 = E.e1();
                    th4Var.a = a77.B0(E.k);
                    th4Var.b = e1;
                }
                return true;
            default:
                return ((c6a) obj).a1(i, view);
        }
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
    public final jw5 e(tj9 tj9Var) {
        return jw5.K((nk9) ((eb9) this.b).b, tj9Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((em9[]) this.b)[0] != null && (view instanceof aq9)) {
            ((aq9) view).A();
        }
    }

    @Override
    public final void g(float f) {
        a77 a77Var = ((rn9) this.b).Z;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(a77Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                q7a q7aVar = (q7a) obj;
                if (q7aVar != null) {
                    q7aVar.c();
                    return;
                }
                return;
            default:
                s9b s9bVar = (s9b) obj;
                if (z) {
                    s9bVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(trb trbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(Canvas canvas) {
        uu9 uu9Var = (uu9) this.b;
        Paint paint = uu9Var.K;
        RectF rectF = uu9Var.d;
        uu9Var.d(canvas);
        vu9 vu9Var = uu9Var.P;
        FrameLayout frameLayout = vu9Var.h;
        TextureView textureView = vu9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - vu9Var.U) * hl.M(12.0f);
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
    public final void n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                hj9 hj9Var = (hj9) obj;
                tj9 tj9Var = hj9Var.d;
                mk0 mk0Var = hj9Var.f;
                if (mk0Var != null) {
                    mk0Var.s = true;
                    mk0Var.r = tj9Var.r2;
                }
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = cq9.f(tj9Var.getText());
                    }
                }
                nl9 nl9Var = hj9Var.h;
                if (nl9Var != null && hj9Var.f != null) {
                    nl9Var.a.Z3();
                    return;
                }
                return;
            case 7:
                ((ep9) obj).g();
                return;
            default:
                np9 np9Var = (np9) obj;
                mk0 mk0Var2 = np9Var.a;
                if (mk0Var2 != null) {
                    mk0Var2.s = true;
                    mk0Var2.r = np9Var.r.r2;
                }
                np9Var.w();
                ml9 ml9Var = np9Var.F;
                if (ml9Var != null && np9Var.a != null) {
                    ml9Var.a.Z3();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q(defpackage.gk3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.r3c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi9.q(gk3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, r3c):boolean");
    }

    @Override
    public final boolean r(View view) {
        return false;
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
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        ((vd7) this.b).run();
    }

    @Override
    public final void v(long j, i18 i18Var) {
        c0e.a(j, i18Var, ((g3a) this.b).c);
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yu9 yu9Var = (yu9) this.b;
        if (z && !z2) {
            yu9Var.a();
        }
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
