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
public final class jk9 implements xv3, wk9, oic, ll3, md, b4a, ir9, zg0, km0, ir5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, cc9, dg9, bc9, ecb, fi2, nj7 {
    public final byte a;
    public final Object b;

    public jk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        rw9 rw9Var = (rw9) this.b;
        if (z && !z2) {
            rw9Var.a();
        }
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        uoa uoaVar = ((tla) this.b).d;
        uoa.b(uoaVar).q(uoaVar.m1, str, new nla(uoaVar, (byte) 1));
    }

    @Override
    public final void b() {
        cka ckaVar = (cka) this.b;
        float progress = 1.0f - (ckaVar.d.getProgress() * 0.143f);
        af0 af0Var = ckaVar.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        ckaVar.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                l1a l1aVar = (l1a) obj;
                ly0 ly0Var = l1aVar.c;
                t87 E = ly0Var.E(i);
                l1a l1aVar2 = (l1a) ly0Var.d;
                if (E == null) {
                    return false;
                }
                if (!l1aVar.J.x0()) {
                    l1aVar.J.i();
                    ly0Var.m(0, l1aVar2.r);
                }
                if (l1aVar.J.x0()) {
                    l1aVar.J.s(E, view, 0);
                    if (!l1aVar.J.x0()) {
                        ly0Var.m(0, l1aVar2.r);
                    }
                    mj4 mj4Var = l1aVar.K;
                    int e1 = E.e1();
                    mj4Var.a = t87.B0(E.k);
                    mj4Var.b = e1;
                }
                return true;
            default:
                return ((v7a) obj).U0(i, view);
        }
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

    public final void d(int i) {
        kk9 kk9Var = (kk9) this.b;
        kk9Var.c = i;
        kk9Var.e(i);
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
    public final cy5 e(nl9 nl9Var) {
        return cy5.K((hm9) ((gw8) this.b).b, nl9Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((yn9[]) this.b)[0] != null && (view instanceof ur9)) {
            ((ur9) view).A();
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        t87 t87Var = ((mp9) this.b).Z;
        if (t87Var == null) {
            return;
        }
        t87Var.b0 = f;
        MediaController.y().j0(t87Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk9.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                j9a j9aVar = (j9a) obj;
                if (j9aVar != null) {
                    j9aVar.c();
                    return;
                }
                return;
            default:
                qbb qbbVar = (qbb) obj;
                if (z) {
                    qbbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    public final void k(Canvas canvas) {
        nw9 nw9Var = (nw9) this.b;
        Paint paint = nw9Var.K;
        RectF rectF = nw9Var.d;
        nw9Var.d(canvas);
        ow9 ow9Var = nw9Var.P;
        FrameLayout frameLayout = ow9Var.h;
        TextureView textureView = ow9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - ow9Var.U) * ol.M(12.0f);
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
    public final int l(stb stbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void n(pd pdVar, int i) {
        ((qf7) this.b).run();
    }

    @Override
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                bl9 bl9Var = (bl9) obj;
                nl9 nl9Var = bl9Var.d;
                jl0 jl0Var = bl9Var.f;
                if (jl0Var != null) {
                    jl0Var.s = true;
                    jl0Var.r = nl9Var.r2;
                }
                if (jl0Var != null) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = wr9.f(nl9Var.getText());
                    }
                }
                hn9 hn9Var = bl9Var.h;
                if (hn9Var != null && bl9Var.f != null) {
                    hn9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((zq9) obj).g();
                return;
            default:
                hr9 hr9Var = (hr9) obj;
                jl0 jl0Var2 = hr9Var.a;
                if (jl0Var2 != null) {
                    jl0Var2.s = true;
                    jl0Var2.r = hr9Var.r.r2;
                }
                hr9Var.w();
                gn9 gn9Var = hr9Var.F;
                if (gn9Var != null && hr9Var.a != null) {
                    gn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(long j, d38 d38Var) {
        g2e.a(j, d38Var, ((z4a) this.b).c);
    }

    @Override
    public final boolean r(defpackage.rl3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.r5c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk9.r(rl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, r5c):boolean");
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
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
