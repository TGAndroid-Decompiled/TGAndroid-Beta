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
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class tb9 implements af9, b8f, lx3, mn9, tm3, re, w6a, vt9, bi0, mn0, du5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, c08, zi9 {
    public final byte a;
    public final Object b;

    public tb9(ii3 ii3Var, kh9 kh9Var) {
        this.a = (byte) 2;
        this.b = ii3Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        mz9 mz9Var = (mz9) this.b;
        if (z && !z2) {
            mz9Var.a();
        }
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    public final void a(int i) {
        an9 an9Var = (an9) this.b;
        an9Var.c = i;
        an9Var.e(i);
    }

    @Override
    public final g16 b(do9 do9Var) {
        return g16.K((xo9) ((q19) this.b).b, do9Var);
    }

    public final void c(Canvas canvas) {
        jz9 jz9Var = (jz9) this.b;
        Paint paint = jz9Var.N;
        RectF rectF = jz9Var.d;
        jz9Var.d(canvas);
        kz9 kz9Var = jz9Var.S;
        FrameLayout frameLayout = kz9Var.h;
        TextureView textureView = kz9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - kz9Var.X) * nm.M(12.0f);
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
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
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
            case 22:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final boolean f(int i, View view) {
        cc9 cc9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dc9 dc9Var = (dc9) obj;
                ArrayList arrayList = dc9Var.n;
                if (dc9Var.f.d(i) == 0 && (cc9Var = dc9Var.J) != null) {
                    cc9Var.e(xa7.G1(((kfc) arrayList.get(i)).peer_id), (kfc) arrayList.get(i));
                }
                return true;
            case 25:
                e4a e4aVar = (e4a) obj;
                vc vcVar = e4aVar.c;
                xa7 E = vcVar.E(i);
                e4a e4aVar2 = (e4a) vcVar.d;
                if (E == null) {
                    return false;
                }
                if (!e4aVar.M.q()) {
                    e4aVar.M.g();
                    vcVar.m(0, e4aVar2.r);
                }
                if (!e4aVar.M.q()) {
                    return true;
                }
                e4aVar.M.i(E, view, 0);
                if (!e4aVar.M.q()) {
                    vcVar.m(0, e4aVar2.r);
                }
                nl4 nl4Var = e4aVar.N;
                int j1 = E.j1();
                nl4Var.a = xa7.E0(E.k);
                nl4Var.b = j1;
                return true;
            default:
                return ((laa) obj).V0(i, view);
        }
    }

    @Override
    public final void g(float f) {
        xa7 xa7Var = ((as9) this.b).c0;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(xa7Var, f);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((kf9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 2:
            default:
                d3f d3fVar = (d3f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((mq9[]) obj3)[0] != null && (view instanceof hu9)) {
                    ((hu9) view).A();
                    return;
                }
                return;
            case 3:
                tj9 tj9Var = (tj9) obj3;
                d3f d3fVar2 = (d3f) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                uj9 uj9Var = tj9Var.w;
                if (d3fVar2.a == 30) {
                    r6d r6dVar = tj9Var.b;
                    if (r6dVar != null) {
                        cpc cpcVar = r6dVar.options.get(d3fVar2.d);
                        if (cpcVar != null) {
                            String str = cpcVar.text;
                            byte[] bArr = cpcVar.option;
                            int i = uj9.u1;
                            uj9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    qlc qlcVar = tj9Var.c;
                    if (qlcVar != null) {
                        yfc yfcVar = qlcVar.options.get(d3fVar2.d);
                        if (yfcVar != null) {
                            String str2 = yfcVar.text;
                            byte[] bArr2 = yfcVar.option;
                            int i2 = uj9.u1;
                            uj9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    plc plcVar = tj9Var.d;
                    if (plcVar != null) {
                        byte[] bArr3 = plcVar.option;
                        if (bArr3 != null) {
                            int i3 = uj9.u1;
                            uj9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = d3fVar2.m;
                    int i4 = uj9.u1;
                    uj9Var.G0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                rn9 rn9Var = (rn9) obj;
                do9 do9Var = rn9Var.d;
                nm0 nm0Var = rn9Var.f;
                if (nm0Var != null) {
                    nm0Var.s = true;
                    nm0Var.r = do9Var.u2;
                }
                if (nm0Var != null) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ju9.f(do9Var.getText());
                    }
                }
                vp9 vp9Var = rn9Var.h;
                if (vp9Var != null && rn9Var.f != null) {
                    vp9Var.a.f4();
                    return;
                }
                return;
            case 11:
                ((nt9) obj).g();
                return;
            default:
                ut9 ut9Var = (ut9) obj;
                nm0 nm0Var2 = ut9Var.a;
                if (nm0Var2 != null) {
                    nm0Var2.s = true;
                    nm0Var2.r = ut9Var.r.u2;
                }
                ut9Var.w();
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null) {
                    up9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        ((u6a) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return g0g.b;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final void s(long j, z68 z68Var) {
        lug.a(j, z68Var, ((w7a) this.b).c);
    }

    @Override
    public final boolean t(defpackage.zm3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.uue r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb9.t(zm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, uue):boolean");
    }

    @Override
    public final void u(ze zeVar, int i) {
        ((ki7) this.b).run();
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public tb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
