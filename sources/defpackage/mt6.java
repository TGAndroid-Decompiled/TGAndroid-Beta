package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
public final class mt6 implements wd, OnCompleteListener, z9c, py, kx2, mb7, qo7, qm9, aj3, f23, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                pb7 pb7Var = (pb7) obj3;
                wkc wkcVar = (wkc) obj2;
                cw8 cw8Var = (cw8) obj;
                yz5 yz5Var = wkcVar.H;
                if (!yz5Var.isEmpty()) {
                    vkc c = wkcVar.a().c();
                    xsc n = yz5Var.values().n();
                    while (n.hasNext()) {
                        tkc tkcVar = (tkc) n.next();
                        nkc nkcVar = (nkc) pb7Var.d.n.get(tkcVar.a.b);
                        if (nkcVar != null && tkcVar.a.a == nkcVar.a) {
                            c.a(new tkc(nkcVar, tkcVar.b));
                        } else {
                            c.a(tkcVar);
                        }
                    }
                    wkcVar = c.b();
                }
                cw8Var.M(wkcVar);
                return;
            case 5:
                pb7 pb7Var2 = (pb7) obj3;
                Surface surface = (Surface) obj2;
                cw8 cw8Var2 = (cw8) obj;
                ((w97) pb7Var2.a.get()).getClass();
                if (surface == null) {
                    cw8Var2.Q(null);
                    pb7Var2.n = null;
                    return;
                }
                nb7 nb7Var = new nb7(surface);
                pb7Var2.n = nb7Var;
                cw8Var2.Q(nb7Var);
                return;
            case 6:
            case 7:
            default:
                lq lqVar = (lq) obj3;
                ((wb7) obj).i(lqVar.b, (sb7) lqVar.c, (k57) obj2);
                return;
            case 8:
                v87 v87Var = (v87) obj2;
                cw8 cw8Var3 = (cw8) obj;
                w97 w97Var = (w97) ((pb7) obj3).a.get();
                if (w97Var != null && !w97Var.i()) {
                    jz5 c2 = l9f.c(Boolean.TRUE);
                    s97 s97Var = new s97(w97Var, v87Var, false);
                    c2.b(new a15(c2, s97Var, (byte) 0), new zh2(w97Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final uj6 apply(Object obj) {
        t87 t87Var = (t87) obj;
        ((w97) this.b).s((v87) this.c, t87Var);
        return l9f.c(t87Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        lx2 lx2Var = (lx2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (lx2Var != null) {
            lx2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 23:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 26:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 28:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void g(vc9 vc9Var) {
        ((aj3) this.b).g(vc9Var);
        ((aj3) this.c).g(vc9Var);
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        mb7 mb7Var = (mb7) this.b;
        switch (b) {
            case 6:
                bb7 bb7Var = (bb7) obj;
                if (w97Var.i()) {
                    return l9f.c(new lra(-100));
                }
                return ovc.m0((uj6) mb7Var.i(w97Var, v87Var, i), new by2(w97Var, v87Var, bb7Var, (byte) 16));
            default:
                kb7 kb7Var = (kb7) obj;
                if (w97Var.i()) {
                    return l9f.c(new lra(-100));
                }
                return ovc.m0((uj6) mb7Var.i(w97Var, v87Var, i), new by2(w97Var, v87Var, kb7Var, (byte) 17));
        }
    }

    @Override
    public final void onComplete(Task task) {
        tt6 tt6Var = (tt6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        ee eeVar = tt6Var.f0;
        if (eeVar != null) {
            eeVar.dismiss();
            tt6Var.f0 = null;
        }
        if (tt6Var.e0 == cancellationTokenSource) {
            tt6Var.e0 = null;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tt6 tt6Var = (tt6) obj2;
                ((boolean[]) obj)[0] = true;
                if (tt6Var.o()) {
                    tc tcVar = new tc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    tt6Var.e0 = cancellationTokenSource;
                    Context context = tt6Var.getContext();
                    int s1 = ut6.s1(tt6Var.k0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    ps6 ps6Var = new ps6(tt6Var, cancellationTokenSource, (byte) 6);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    f63 f63Var = new f63(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new b04(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = g31.d;
                    tL_auth_initFirebasePnvLogin.api_hash = g31.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 4; i2++) {
                        ztc h = ztc.h(i2);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList;
                    runnableArr[0] = new vw2(s1, ConnectionsManager.getInstance(s1).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc((byte) 0), new sq4(token, taskCompletionSource, runnableArr, f63Var, context, ps6Var, s1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new mt6(tt6Var, cancellationTokenSource, (byte) 1)).addOnSuccessListener(tcVar, new pt6(tt6Var)).addOnFailureListener(tcVar, new pt6(tt6Var));
                    return;
                }
                return;
            case 10:
                ((boolean[]) obj)[0] = true;
                ((pd7) obj2).Q();
                return;
            case 13:
                ((a88) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 15:
                lg8 lg8Var = (lg8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!lg8Var.z0) {
                    lg8Var.w1.clear();
                }
                lg8Var.x1.clear();
                qf8 qf8Var = lg8Var.F1;
                qf8Var.d.k1(lg8Var.I, lg8Var.J, lg8Var.K, zArr[0], null, null, qf8Var.b);
                lg8Var.finishFragment();
                return;
            case 16:
                int[] iArr = ((lg8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(on6.M0(2131747100, null));
                return;
            case 18:
                ((lg8) obj2).C1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            default:
                p pVar = (p) obj2;
                pVar.f0 = true;
                pVar.e0.email_unconfirmed_pattern = (String) obj;
                pVar.X0();
                return;
        }
    }

    @Override
    public final void q0(c23 c23Var) {
        lg8 lg8Var = (lg8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = lg8Var.c0[intValue];
        String str = c23Var.d;
        if (intValue == 5) {
            lg8Var.s = str;
        } else {
            lg8Var.w = str;
        }
        editTextBoldCursor.setText(c23Var.a);
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                gz6 gz6Var = (gz6) obj2;
                gz6Var.W.set(gz6Var.A((bb4) obj, gz6Var.Q, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 20:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 21:
            case 23:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 22:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 24:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
