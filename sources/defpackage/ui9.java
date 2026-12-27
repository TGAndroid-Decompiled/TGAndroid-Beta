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
public final class ui9 implements un0, fk9, eo9, ohe, m04, rw9, tp3, ve, rga, d3a, ui0, io0, tz5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, s78 {
    public final byte a;
    public final Object b;

    public ui9(fl3 fl3Var, pq9 pq9Var) {
        this.a = (byte) 4;
        this.b = fl3Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        ((pga) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return w9f.b;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void Y(float f) {
        vh7 vh7Var = ((h1a) this.b).c0;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(vh7Var, f);
    }

    public final void a(int i) {
        fw9 fw9Var = (fw9) this.b;
        fw9Var.c = i;
        fw9Var.e(i);
    }

    public final void b(Canvas canvas) {
        x8a x8aVar = (x8a) this.b;
        Paint paint = x8aVar.N;
        RectF rectF = x8aVar.d;
        x8aVar.d(canvas);
        y8a y8aVar = x8aVar.S;
        FrameLayout frameLayout = y8aVar.h;
        TextureView textureView = y8aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - y8aVar.X) * an.M(12.0f);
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
    public final y66 c(ix9 ix9Var) {
        return y66.K((ey9) ((kc5) this.b).b, ix9Var);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        cl9 cl9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                dl9 dl9Var = (dl9) obj;
                ArrayList arrayList = dl9Var.n;
                if (dl9Var.f.d(i) == 0 && (cl9Var = dl9Var.J) != null) {
                    cl9Var.i(vh7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            default:
                yda ydaVar = (yda) obj;
                zc zcVar = ydaVar.c;
                vh7 E = zcVar.E(i);
                yda ydaVar2 = (yda) zcVar.d;
                if (E == null) {
                    return false;
                }
                if (!ydaVar.M.z()) {
                    ydaVar.M.c();
                    zcVar.m(0, ydaVar2.r);
                }
                if (!ydaVar.M.z()) {
                    return true;
                }
                ydaVar.M.l(E, view, 0);
                if (!ydaVar.M.z()) {
                    zcVar.m(0, ydaVar2.r);
                }
                gp4 gp4Var = ydaVar.N;
                int i1 = E.i1();
                gp4Var.a = vh7.E0(E.k);
                gp4Var.b = i1;
                return true;
        }
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void h() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ww9 ww9Var = (ww9) obj;
                ix9 ix9Var = ww9Var.d;
                jn0 jn0Var = ww9Var.f;
                if (jn0Var != null) {
                    jn0Var.s = true;
                    jn0Var.r = ix9Var.u2;
                }
                if (jn0Var != null) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = r3a.f(ix9Var.getText());
                    }
                }
                dz9 dz9Var = ww9Var.h;
                if (dz9Var != null && ww9Var.f != null) {
                    dz9Var.a.f4();
                    return;
                }
                return;
            case 13:
                ((u2a) obj).h();
                return;
            default:
                c3a c3aVar = (c3a) obj;
                jn0 jn0Var2 = c3aVar.a;
                if (jn0Var2 != null) {
                    jn0Var2.s = true;
                    jn0Var2.r = c3aVar.r.u2;
                }
                c3aVar.w();
                cz9 cz9Var = c3aVar.I;
                if (cz9Var != null && c3aVar.a != null) {
                    cz9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((oo9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 4:
            default:
                lce lceVar = (lce) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((uz9[]) obj3)[0] != null && (view instanceof p3a)) {
                    ((p3a) view).A();
                    return;
                }
                return;
            case 5:
                ys9 ys9Var = (ys9) obj3;
                lce lceVar2 = (lce) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                zs9 zs9Var = ys9Var.w;
                if (lceVar2.a == 30) {
                    tic ticVar = ys9Var.b;
                    if (ticVar != null) {
                        x8c x8cVar = ticVar.options.get(lceVar2.d);
                        if (x8cVar != null) {
                            String str = x8cVar.text;
                            byte[] bArr = x8cVar.option;
                            int i = zs9.u1;
                            zs9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    p7c p7cVar = ys9Var.c;
                    if (p7cVar != null) {
                        z5c z5cVar = p7cVar.options.get(lceVar2.d);
                        if (z5cVar != null) {
                            String str2 = z5cVar.text;
                            byte[] bArr2 = z5cVar.option;
                            int i2 = zs9.u1;
                            zs9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    o7c o7cVar = ys9Var.d;
                    if (o7cVar != null) {
                        byte[] bArr3 = o7cVar.option;
                        if (bArr3 != null) {
                            int i3 = zs9.u1;
                            zs9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = lceVar2.m;
                    int i4 = zs9.u1;
                    zs9Var.G0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(Canvas canvas, int i) {
        xi9 xi9Var = (xi9) this.b;
        canvas.save();
        RectF rectF = xi9Var.r;
        canvas.translate(-rectF.left, (-rectF.top) + an.M(30.0f));
        xi9Var.f(canvas, true, i);
        canvas.restore();
    }

    @Override
    public final void o(df dfVar, int i) {
        ((np7) this.b).run();
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(defpackage.zp3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.u3e r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui9.s(zp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, u3e):boolean");
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a9a a9aVar = (a9a) this.b;
        if (z && !z2) {
            a9aVar.a();
        }
    }

    public ui9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
