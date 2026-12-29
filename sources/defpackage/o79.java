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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class o79 implements re, ym0, xc9, sg9, sbf, mx3, fp9, um3, r8a, pv9, bi0, mn0, fu5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final byte a;
    public final Object b;

    public o79(ji3 ji3Var, cj9 cj9Var) {
        this.a = (byte) 6;
        this.b = ji3Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f1a f1aVar = (f1a) this.b;
        if (z && !z2) {
            f1aVar.a();
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final void a(int i) {
        to9 to9Var = (to9) this.b;
        to9Var.c = i;
        to9Var.e(i);
    }

    @Override
    public final h16 b(wp9 wp9Var) {
        return h16.K((qq9) ((h39) this.b).b, wp9Var);
    }

    public final void c(Canvas canvas) {
        c1a c1aVar = (c1a) this.b;
        Paint paint = c1aVar.N;
        RectF rectF = c1aVar.d;
        c1aVar.d(canvas);
        d1a d1aVar = c1aVar.S;
        FrameLayout frameLayout = d1aVar.h;
        TextureView textureView = d1aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - d1aVar.X) * nm.M(12.0f);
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
            case 25:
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
            case 26:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final int e(ule uleVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final boolean f(int i, View view) {
        ud9 ud9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                vd9 vd9Var = (vd9) obj;
                ArrayList arrayList = vd9Var.n;
                if (vd9Var.f.d(i) == 0 && (ud9Var = vd9Var.J) != null) {
                    ud9Var.e(dc7.G1(((cic) arrayList.get(i)).peer_id), (cic) arrayList.get(i));
                }
                return true;
            default:
                z5a z5aVar = (z5a) obj;
                vc vcVar = z5aVar.c;
                dc7 E = vcVar.E(i);
                z5a z5aVar2 = (z5a) vcVar.d;
                if (E == null) {
                    return false;
                }
                if (!z5aVar.M.q()) {
                    z5aVar.M.g();
                    vcVar.m(0, z5aVar2.r);
                }
                if (!z5aVar.M.q()) {
                    return true;
                }
                z5aVar.M.i(E, view, 0);
                if (!z5aVar.M.q()) {
                    vcVar.m(0, z5aVar2.r);
                }
                ol4 ol4Var = z5aVar.N;
                int j1 = E.j1();
                ol4Var.a = dc7.E0(E.k);
                ol4Var.b = j1;
                return true;
        }
    }

    @Override
    public final void g(float f) {
        dc7 dc7Var = ((st9) this.b).c0;
        if (dc7Var == null) {
            return;
        }
        dc7Var.b0 = f;
        MediaController.x().f0(dc7Var, f);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                ((ch9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 6:
            default:
                v6f v6fVar = (v6f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((fs9[]) obj3)[0] != null && (view instanceof bw9)) {
                    ((bw9) view).A();
                    return;
                }
                return;
            case 7:
                ll9 ll9Var = (ll9) obj3;
                v6f v6fVar2 = (v6f) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ml9 ml9Var = ll9Var.w;
                if (v6fVar2.a == 30) {
                    l9d l9dVar = ll9Var.b;
                    if (l9dVar != null) {
                        urc urcVar = l9dVar.options.get(v6fVar2.d);
                        if (urcVar != null) {
                            String str = urcVar.text;
                            byte[] bArr = urcVar.option;
                            int i = ml9.u1;
                            ml9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    ioc iocVar = ll9Var.c;
                    if (iocVar != null) {
                        qic qicVar = iocVar.options.get(v6fVar2.d);
                        if (qicVar != null) {
                            String str2 = qicVar.text;
                            byte[] bArr2 = qicVar.option;
                            int i2 = ml9.u1;
                            ml9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    hoc hocVar = ll9Var.d;
                    if (hocVar != null) {
                        byte[] bArr3 = hocVar.option;
                        if (bArr3 != null) {
                            int i3 = ml9.u1;
                            ml9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = v6fVar2.m;
                    int i4 = ml9.u1;
                    ml9Var.G0(charSequence, null, null);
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
            case 9:
                kp9 kp9Var = (kp9) obj;
                wp9 wp9Var = kp9Var.d;
                nm0 nm0Var = kp9Var.f;
                if (nm0Var != null) {
                    nm0Var.s = true;
                    nm0Var.r = wp9Var.u2;
                }
                if (nm0Var != null) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = dw9.f(wp9Var.getText());
                    }
                }
                or9 or9Var = kp9Var.h;
                if (or9Var != null && kp9Var.f != null) {
                    or9Var.a.f4();
                    return;
                }
                return;
            case 15:
                ((gv9) obj).g();
                return;
            default:
                ov9 ov9Var = (ov9) obj;
                nm0 nm0Var2 = ov9Var.a;
                if (nm0Var2 != null) {
                    nm0Var2.s = true;
                    nm0Var2.r = ov9Var.r.u2;
                }
                ov9Var.w();
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null) {
                    nr9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(Canvas canvas, int i) {
        pb9 pb9Var = (pb9) this.b;
        canvas.save();
        RectF rectF = pb9Var.r;
        canvas.translate(-rectF.left, (-rectF.top) + nm.M(30.0f));
        pb9Var.f(canvas, true, i);
        canvas.restore();
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        rs9 rs9Var = (rs9) this.b;
        if (arrayList.isEmpty() || ((bn7) arrayList.get(0)).a <= 0) {
            return false;
        }
        rs9Var.run(((bn7) arrayList.get(0)).a);
        an3Var.finishFragment();
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((hb2) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    apa.i((zoa) obj2);
                }
                if (apa.x1 == null) {
                    proxyListActivity.d = false;
                }
                ex7.e().n(proxyListActivity, 287);
                ex7.e().k(287, new Object[0]);
                ex7.e().b(proxyListActivity, 287);
                proxyListActivity.p0(true);
                n82 n82Var = proxyListActivity.a;
                if (n82Var != null) {
                    if (apa.x1 == null) {
                        n82Var.h(ProxyListActivity.i0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            case 1:
                fb9 fb9Var = (fb9) ((sv8) obj).b;
                jb9 f = jb9.f(fb9.k0(fb9Var));
                ArrayList arrayList2 = fb9Var.b;
                int i3 = f.a;
                int i4 = 0;
                while (i4 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i4)).intValue()) == null) {
                        arrayList2.remove(i4);
                        i4--;
                    }
                    i4++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        ib9 c = f.c(((Integer) arrayList2.get(i5)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        ?? tLMethod = new TLMethod();
                        tLMethod.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new bg1((byte) 8));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i3).sendRequest(new TLMethod<>(), null);
                            l2d c2 = mk7.w1(i3).c2(t9f.h(i3).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                cn7.c0(i3).r2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i3).sendRequest(new TLMethod<>(), null);
                            l2d c22 = mk7.w1(i3).c2(t9f.h(i3).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                cn7.c0(i3).r2(c22, true);
                            }
                        }
                    }
                    f.l();
                    cn7 c0 = cn7.c0(i3);
                    c0.a.b(new i61(c0, arrayList2, (byte) 24));
                    ex7.f(i3).k(124, new Object[0]);
                }
                fb9Var.m0();
                return;
            default:
                ((pj7) obj).run();
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    public o79(Object obj, byte b) {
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
