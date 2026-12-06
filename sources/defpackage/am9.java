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
public final class am9 implements dw3, nm9, kkc, rl3, td, t5a, xs9, fh0, qm0, xr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, sd9, th9, rd9, ceb, ki2, ek7 {
    public final byte a;
    public final Object b;

    public am9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        oqa oqaVar = ((ona) this.b).d;
        oqa.b(oqaVar).q(oqaVar.m1, str, new hna(oqaVar, (byte) 1));
    }

    @Override
    public final void b() {
        tla tlaVar = (tla) this.b;
        float progress = 1.0f - (tlaVar.d.getProgress() * 0.143f);
        gf0 gf0Var = tlaVar.a;
        gf0Var.setScaleX(progress);
        gf0Var.setScaleY(progress);
        tlaVar.invalidate();
    }

    @Override
    public final void c(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am9.c(float, float, int, android.view.View):void");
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
                c3a c3aVar = (c3a) obj;
                ry0 ry0Var = c3aVar.c;
                k97 E = ry0Var.E(i);
                c3a c3aVar2 = (c3a) ry0Var.d;
                if (E == null) {
                    return false;
                }
                if (!c3aVar.J.v()) {
                    c3aVar.J.i();
                    ry0Var.m(0, c3aVar2.r);
                }
                if (c3aVar.J.v()) {
                    c3aVar.J.o(E, view, 0);
                    if (!c3aVar.J.v()) {
                        ry0Var.m(0, c3aVar2.r);
                    }
                    yj4 yj4Var = c3aVar.K;
                    int f1 = E.f1();
                    yj4Var.a = k97.B0(E.k);
                    yj4Var.b = f1;
                }
                return true;
            default:
                return ((n9a) obj).U0(i, view);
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
    public final sy5 e(en9 en9Var) {
        return sy5.K((yn9) ((n59) this.b).b, en9Var);
    }

    @Override
    public final void f(float f) {
        k97 k97Var = ((br9) this.b).Z;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(k97Var, f);
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                bba bbaVar = (bba) obj;
                if (bbaVar != null) {
                    bbaVar.c();
                    return;
                }
                return;
            default:
                odb odbVar = (odb) obj;
                if (z) {
                    odbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    public final void i(int i) {
        bm9 bm9Var = (bm9) this.b;
        bm9Var.c = i;
        bm9Var.e(i);
    }

    public final void j(Canvas canvas) {
        gy9 gy9Var = (gy9) this.b;
        Paint paint = gy9Var.K;
        RectF rectF = gy9Var.d;
        gy9Var.d(canvas);
        hy9 hy9Var = gy9Var.P;
        FrameLayout frameLayout = hy9Var.h;
        TextureView textureView = hy9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - hy9Var.U) * ul.M(12.0f);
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
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((op9[]) this.b)[0] != null && (view instanceof kt9)) {
            ((kt9) view).A();
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void m(long j, r48 r48Var) {
        a4e.a(j, r48Var, ((r6a) this.b).c);
    }

    @Override
    public final void n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                sm9 sm9Var = (sm9) obj;
                en9 en9Var = sm9Var.d;
                ql0 ql0Var = sm9Var.f;
                if (ql0Var != null) {
                    ql0Var.s = true;
                    ql0Var.r = en9Var.r2;
                }
                if (ql0Var != null) {
                    TL_iv.PageBlock pageBlock = ql0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = mt9.f(en9Var.getText());
                    }
                }
                xo9 xo9Var = sm9Var.h;
                if (xo9Var != null && sm9Var.f != null) {
                    xo9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((os9) obj).g();
                return;
            default:
                ws9 ws9Var = (ws9) obj;
                ql0 ql0Var2 = ws9Var.a;
                if (ql0Var2 != null) {
                    ql0Var2.s = true;
                    ql0Var2.r = ws9Var.r.r2;
                }
                ws9Var.w();
                wo9 wo9Var = ws9Var.F;
                if (wo9Var != null && ws9Var.a != null) {
                    wo9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        ((hg7) this.b).run();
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
    public final boolean s(defpackage.xl3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.l7c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am9.s(xl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, l7c):boolean");
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ky9 ky9Var = (ky9) this.b;
        if (z && !z2) {
            ky9Var.a();
        }
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
