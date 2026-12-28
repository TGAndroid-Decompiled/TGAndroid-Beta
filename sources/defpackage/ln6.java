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
import org.telegram.ui.m;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
public final class ln6 implements re, OnCompleteListener, kme, yy, nv2, u57, ti7, ze9, bh3, e03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ln6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void B0(b03 b03Var) {
        u98 u98Var = (u98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = u98Var.c0[intValue];
        String str = b03Var.d;
        if (intValue == 5) {
            u98Var.s = str;
        } else {
            u98Var.w = str;
        }
        editTextBoldCursor.setText(b03Var.a);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                x57 x57Var = (x57) obj3;
                fxe fxeVar = (fxe) obj2;
                ap8 ap8Var = (ap8) obj;
                hv5 hv5Var = fxeVar.H;
                if (!hv5Var.isEmpty()) {
                    exe c = fxeVar.a().c();
                    b5f n = hv5Var.values().n();
                    while (n.hasNext()) {
                        cxe cxeVar = (cxe) n.next();
                        wwe wweVar = (wwe) x57Var.d.n.get(cxeVar.a.b);
                        if (wweVar != null && cxeVar.a.a == wweVar.a) {
                            c.a(new cxe(wweVar, cxeVar.b));
                        } else {
                            c.a(cxeVar);
                        }
                    }
                    fxeVar = c.b();
                }
                ap8Var.M(fxeVar);
                return;
            case 7:
                x57 x57Var2 = (x57) obj3;
                Surface surface = (Surface) obj2;
                ap8 ap8Var2 = (ap8) obj;
                ((d47) x57Var2.a.get()).getClass();
                if (surface == null) {
                    ap8Var2.Q(null);
                    x57Var2.n = null;
                    return;
                }
                v57 v57Var = new v57(surface);
                x57Var2.n = v57Var;
                ap8Var2.Q(v57Var);
                return;
            case 8:
            case 9:
            default:
                wq wqVar = (wq) obj3;
                ((e67) obj).b(wqVar.b, (a67) wqVar.c, (rz6) obj2);
                return;
            case 10:
                c37 c37Var = (c37) obj2;
                ap8 ap8Var3 = (ap8) obj;
                d47 d47Var = (d47) ((x57) obj3).a.get();
                if (d47Var != null && !d47Var.i()) {
                    su5 c2 = bmh.c(Boolean.TRUE);
                    z37 z37Var = new z37(d47Var, c37Var, false);
                    c2.b(new zx4(c2, z37Var, (byte) 0), new ig2(d47Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final se6 apply(Object obj) {
        a37 a37Var = (a37) obj;
        ((d47) this.b).s((c37) this.c, a37Var);
        return bmh.c(a37Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ov2 ov2Var = (ov2) this.b;
        qzc qzcVar = (qzc) this.c;
        if (ov2Var != null) {
            ov2Var.accept(qzcVar);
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
    public final void e(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).s0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void g(n59 n59Var) {
        ((bh3) this.b).g(n59Var);
        ((bh3) this.c).g(n59Var);
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        u57 u57Var = (u57) this.b;
        switch (b) {
            case 8:
                j57 j57Var = (j57) obj;
                if (d47Var.i()) {
                    return bmh.c(new mia(-100));
                }
                return t7f.m0((se6) u57Var.h(d47Var, c37Var, i), new ew2(d47Var, c37Var, j57Var, (byte) 16));
            default:
                s57 s57Var = (s57) obj;
                if (d47Var.i()) {
                    return bmh.c(new mia(-100));
                }
                return t7f.m0((se6) u57Var.h(d47Var, c37Var, i), new ew2(d47Var, c37Var, s57Var, (byte) 17));
        }
    }

    @Override
    public final void onComplete(Task task) {
        oo6 oo6Var = (oo6) this.b;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
        ze zeVar = oo6Var.h0;
        if (zeVar != null) {
            zeVar.dismiss();
            oo6Var.h0 = null;
        }
        if (oo6Var.g0 == cancellationTokenSource) {
            oo6Var.g0 = null;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                lt6 lt6Var = (lt6) obj2;
                lt6Var.W.set(lt6Var.A((dy3) obj, lt6Var.Q, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((un6) obj2).v((Context) obj);
                return;
            case 1:
                oo6 oo6Var = (oo6) obj2;
                ((boolean[]) obj)[0] = true;
                if (oo6Var.o()) {
                    lc lcVar = new lc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    oo6Var.g0 = cancellationTokenSource;
                    Context context = oo6Var.getContext();
                    int A1 = po6.A1(oo6Var.m0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    vm6 vm6Var = new vm6(oo6Var, cancellationTokenSource, (byte) 8);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    d43 d43Var = new d43(context);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new tu3(runnableArr, (byte) 24));
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = y21.d;
                    tLMethod.api_hash = y21.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 4; i2++) {
                        b6f h = b6f.h(i2);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod.except_ids = arrayList;
                    runnableArr[0] = new dv2(A1, ConnectionsManager.getInstance(A1).sendRequestTyped(tLMethod, new lc((byte) 0), new vn4(token, taskCompletionSource, runnableArr, d43Var, context, vm6Var, A1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(lcVar, new ln6(oo6Var, cancellationTokenSource, (byte) 2)).addOnSuccessListener(lcVar, new ko6(oo6Var)).addOnFailureListener(lcVar, new ko6(oo6Var));
                    return;
                }
                return;
            case 3:
                Activity activity = (Activity) obj;
                ((oo6) obj2).b0 = activity.shouldShowRequestPermissionRationale(t4.l());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", t4.l())).toArray(new String[0]), 241);
                return;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((x77) obj2).Q();
                return;
            case 15:
                ((v18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 17:
                u98 u98Var = (u98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!u98Var.z0) {
                    u98Var.w1.clear();
                }
                u98Var.x1.clear();
                l01 l01Var = u98Var.F1;
                ((u98) l01Var.e).k1(u98Var.I, u98Var.J, u98Var.K, zArr[0], null, null, l01Var.b);
                u98Var.finishFragment();
                return;
            case 18:
                int[] iArr = ((u98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ki6.M0(2131747059, null));
                return;
            case 20:
                ((u98) obj2).C1((q5d) obj);
                return;
            default:
                m mVar = (m) obj2;
                mVar.f0 = true;
                mVar.e0.email_unconfirmed_pattern = (String) obj;
                mVar.X0();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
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
    public final void r(View view, float f, float f2) {
    }
}
