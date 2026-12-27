package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
public final class tt6 implements ve, OnCompleteListener, fvd, nz, fy2, rc7, wp7, do9, wj3, z23, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void D0(w23 w23Var) {
        rh8 rh8Var = (rh8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = rh8Var.c0[intValue];
        String str = w23Var.d;
        if (intValue == 5) {
            rh8Var.s = str;
        } else {
            rh8Var.w = str;
        }
        editTextBoldCursor.setText(w23Var.a);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                uc7 uc7Var = (uc7) obj3;
                e6e e6eVar = (e6e) obj2;
                kx8 kx8Var = (kx8) obj;
                x06 x06Var = e6eVar.H;
                if (!x06Var.isEmpty()) {
                    d6e c = e6eVar.a().c();
                    jee n = x06Var.values().n();
                    while (n.hasNext()) {
                        b6e b6eVar = (b6e) n.next();
                        v5e v5eVar = (v5e) uc7Var.d.n.get(b6eVar.a.b);
                        if (v5eVar != null && b6eVar.a.a == v5eVar.a) {
                            c.a(new b6e(v5eVar, b6eVar.b));
                        } else {
                            c.a(b6eVar);
                        }
                    }
                    e6eVar = c.b();
                }
                kx8Var.M(e6eVar);
                return;
            case 7:
                uc7 uc7Var2 = (uc7) obj3;
                Surface surface = (Surface) obj2;
                kx8 kx8Var2 = (kx8) obj;
                ((ab7) uc7Var2.a.get()).getClass();
                if (surface == null) {
                    kx8Var2.Q(null);
                    uc7Var2.n = null;
                    return;
                }
                sc7 sc7Var = new sc7(surface);
                uc7Var2.n = sc7Var;
                kx8Var2.Q(sc7Var);
                return;
            case 8:
            case 9:
            default:
                jr jrVar = (jr) obj3;
                ((bd7) obj).i(jrVar.b, (xc7) jrVar.c, (p67) obj2);
                return;
            case 10:
                z97 z97Var = (z97) obj2;
                kx8 kx8Var3 = (kx8) obj;
                ab7 ab7Var = (ab7) ((uc7) obj3).a.get();
                if (ab7Var != null && !ab7Var.i()) {
                    i06 c2 = kvg.c(Boolean.TRUE);
                    wa7 wa7Var = new wa7(ab7Var, z97Var, false);
                    c2.b(new z15(c2, wa7Var, (byte) 0), new ui2(ab7Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final xk6 apply(Object obj) {
        x97 x97Var = (x97) obj;
        ((ab7) this.b).s((z97) this.c, x97Var);
        return kvg.c(x97Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        gy2 gy2Var = (gy2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (gy2Var != null) {
            gy2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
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
            case 22:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 23:
            case 25:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 24:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 26:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).s0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void g(ke9 ke9Var) {
        ((wj3) this.b).g(ke9Var);
        ((wj3) this.c).g(ke9Var);
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        rc7 rc7Var = (rc7) this.b;
        switch (b) {
            case 8:
                gc7 gc7Var = (gc7) obj;
                if (ab7Var.i()) {
                    return kvg.c(new usa(-100));
                }
                return ghe.m0((xk6) rc7Var.l(ab7Var, z97Var, i), new wy2(ab7Var, z97Var, gc7Var, (byte) 16));
            default:
                pc7 pc7Var = (pc7) obj;
                if (ab7Var.i()) {
                    return kvg.c(new usa(-100));
                }
                return ghe.m0((xk6) rc7Var.l(ab7Var, z97Var, i), new wy2(ab7Var, z97Var, pc7Var, (byte) 17));
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((cu6) obj2).u((Context) obj);
                return;
            case 1:
                wu6 wu6Var = (wu6) obj2;
                ((boolean[]) obj)[0] = true;
                if (wu6Var.o()) {
                    oc ocVar = new oc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    wu6Var.g0 = cancellationTokenSource;
                    Context context = wu6Var.getContext();
                    int A1 = xu6.A1(wu6Var.m0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    dt6 dt6Var = new dt6(wu6Var, cancellationTokenSource, (byte) 8);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    om0 om0Var = new om0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ux3(runnableArr, (byte) 24));
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = a41.d;
                    tLMethod.api_hash = a41.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 4; i2++) {
                        mfe h = mfe.h(i2);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod.except_ids = arrayList;
                    runnableArr[0] = new vx2(A1, ConnectionsManager.getInstance(A1).sendRequestTyped(tLMethod, new oc((byte) 0), new qr4(token, taskCompletionSource, runnableArr, om0Var, context, dt6Var, A1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(ocVar, new tt6(wu6Var, cancellationTokenSource, (byte) 2)).addOnSuccessListener(ocVar, new su6(wu6Var)).addOnFailureListener(ocVar, new su6(wu6Var));
                    return;
                }
                return;
            case 3:
                Activity activity = (Activity) obj;
                ((wu6) obj2).b0 = activity.shouldShowRequestPermissionRationale(h4b.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", h4b.c())).toArray(new String[0]), 241);
                return;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((ue7) obj2).Q();
                return;
            case 15:
                ((l98) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 17:
                rh8 rh8Var = (rh8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!rh8Var.z0) {
                    rh8Var.w1.clear();
                }
                rh8Var.x1.clear();
                yg8 yg8Var = rh8Var.F1;
                yg8Var.d.k1(rh8Var.I, rh8Var.J, rh8Var.K, zArr[0], null, null, yg8Var.b);
                rh8Var.finishFragment();
                return;
            case 18:
                int[] iArr = ((rh8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(qo6.M0(2131747059, null));
                return;
            case 20:
                ((rh8) obj2).C1((kic) obj);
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
    public final void onComplete(Task task) {
        wu6 wu6Var = (wu6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        df dfVar = wu6Var.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            wu6Var.h0 = null;
        }
        if (wu6Var.g0 == cancellationTokenSource) {
            wu6Var.g0 = null;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                j07 j07Var = (j07) obj2;
                j07Var.W.set(j07Var.A((ti4) obj, j07Var.Q, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                lambda$getStats$31 = peerConnection.lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 24:
            default:
                lambda$addTransceiver$28 = peerConnection.lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                lambda$addTrack$24 = peerConnection.lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
