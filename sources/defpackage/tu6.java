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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_initFirebasePnvLogin;
import org.telegram.ui.ActionBar.e;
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
public final class tu6 implements we, OnCompleteListener, tac, pz, ly2, kc7, op7, jn9, dk3, f33, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tu6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                nc7 nc7Var = (nc7) obj3;
                qlc qlcVar = (qlc) obj2;
                pw8 pw8Var = (pw8) obj;
                b16 b16Var = qlcVar.H;
                if (!b16Var.isEmpty()) {
                    plc c = qlcVar.a().c();
                    wtc n = b16Var.values().n();
                    while (n.hasNext()) {
                        nlc nlcVar = (nlc) n.next();
                        hlc hlcVar = (hlc) nc7Var.d.n.get(nlcVar.a.b);
                        if (hlcVar != null && nlcVar.a.a == hlcVar.a) {
                            c.a(new nlc(hlcVar, nlcVar.b));
                        } else {
                            c.a(nlcVar);
                        }
                    }
                    qlcVar = c.b();
                }
                pw8Var.M(qlcVar);
                return;
            case 6:
                nc7 nc7Var2 = (nc7) obj3;
                Surface surface = (Surface) obj2;
                pw8 pw8Var2 = (pw8) obj;
                ((ta7) nc7Var2.a.get()).getClass();
                if (surface == null) {
                    pw8Var2.Q(null);
                    nc7Var2.n = null;
                    return;
                }
                lc7 lc7Var = new lc7(surface);
                nc7Var2.n = lc7Var;
                pw8Var2.Q(lc7Var);
                return;
            case 7:
            case 8:
            default:
                lr lrVar = (lr) obj3;
                ((uc7) obj).i(lrVar.b, (qc7) lrVar.c, (h67) obj2);
                return;
            case 9:
                s97 s97Var = (s97) obj2;
                pw8 pw8Var3 = (pw8) obj;
                ta7 ta7Var = (ta7) ((nc7) obj3).a.get();
                if (ta7Var != null && !ta7Var.i()) {
                    m06 c2 = vaf.c(Boolean.TRUE);
                    pa7 pa7Var = new pa7(ta7Var, s97Var, false);
                    c2.b(new d25(c2, pa7Var, (byte) 0), new bj2(ta7Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final bl6 apply(Object obj) {
        q97 q97Var = (q97) obj;
        ((ta7) this.b).s((s97) this.c, q97Var);
        return vaf.c(q97Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        my2 my2Var = (my2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (my2Var != null) {
            my2Var.accept(user);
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
            case 22:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 24:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 27:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            default:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        kc7 kc7Var = (kc7) this.b;
        switch (b) {
            case 7:
                zb7 zb7Var = (zb7) obj;
                if (ta7Var.i()) {
                    return vaf.c(new csa(-100));
                }
                return swc.m0((bl6) kc7Var.j(ta7Var, s97Var, i), new cz2(ta7Var, s97Var, zb7Var, (byte) 16));
            default:
                ic7 ic7Var = (ic7) obj;
                if (ta7Var.i()) {
                    return vaf.c(new csa(-100));
                }
                return swc.m0((bl6) kc7Var.j(ta7Var, s97Var, i), new cz2(ta7Var, s97Var, ic7Var, (byte) 17));
        }
    }

    @Override
    public final void k(od9 od9Var) {
        ((dk3) this.b).k(od9Var);
        ((dk3) this.c).k(od9Var);
    }

    @Override
    public final void n0(c33 c33Var) {
        wg8 wg8Var = (wg8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = wg8Var.c0[intValue];
        String str = c33Var.d;
        if (intValue == 5) {
            wg8Var.s = str;
        } else {
            wg8Var.w = str;
        }
        editTextBoldCursor.setText(c33Var.a);
    }

    @Override
    public final void onComplete(Task task) {
        av6 av6Var = (av6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        ef efVar = av6Var.h0;
        if (efVar != null) {
            efVar.dismiss();
            av6Var.h0 = null;
        }
        if (av6Var.g0 == cancellationTokenSource) {
            av6Var.g0 = null;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                c07 c07Var = (c07) obj2;
                c07Var.W.set(c07Var.A((yi4) obj, c07Var.Q, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                av6 av6Var = (av6) obj2;
                ((boolean[]) obj)[0] = true;
                if (av6Var.o()) {
                    oc ocVar = new oc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    av6Var.g0 = cancellationTokenSource;
                    Context context = av6Var.getContext();
                    i2 = ((e) av6Var.m0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    ht6 ht6Var = new ht6(av6Var, cancellationTokenSource, (byte) 8);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    h73 h73Var = new h73(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new yx3(runnableArr, (byte) 24));
                    TLMethod_auth_initFirebasePnvLogin tLMethod_auth_initFirebasePnvLogin = new TLMethod_auth_initFirebasePnvLogin();
                    tLMethod_auth_initFirebasePnvLogin.api_id = e41.d;
                    tLMethod_auth_initFirebasePnvLogin.api_hash = e41.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < 4; i3++) {
                        yuc h = yuc.h(i3);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod_auth_initFirebasePnvLogin.except_ids = arrayList;
                    runnableArr[0] = new wx2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_auth_initFirebasePnvLogin, new oc((byte) 0), new xr4(token, taskCompletionSource, runnableArr, h73Var, context, ht6Var, i2), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(ocVar, new tu6(av6Var, cancellationTokenSource, (byte) 1)).addOnSuccessListener(ocVar, new wu6(av6Var)).addOnFailureListener(ocVar, new wu6(av6Var));
                    return;
                }
                return;
            case 2:
                Activity activity = (Activity) obj;
                ((av6) obj2).b0 = activity.shouldShowRequestPermissionRationale(p3b.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", p3b.c())).toArray(new String[0]), 241);
                return;
            case 11:
                ((boolean[]) obj)[0] = true;
                ((ne7) obj2).Q();
                return;
            case 14:
                ((t88) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 16:
                wg8 wg8Var = (wg8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!wg8Var.z0) {
                    wg8Var.w1.clear();
                }
                wg8Var.x1.clear();
                dg8 dg8Var = wg8Var.F1;
                dg8Var.d.k1(wg8Var.I, wg8Var.J, wg8Var.K, zArr[0], null, null, dg8Var.b);
                wg8Var.finishFragment();
                return;
            case 17:
                int[] iArr = ((wg8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(uo6.M0(2131747059, null));
                return;
            case 19:
                ((wg8) obj2).C1((TLRPC.TL_auth_passwordRecovery) obj);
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
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 21:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 22:
            case 24:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 23:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 25:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
