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
import org.telegram.tgnet.TLMethod;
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
public final class jk6 implements OnCompleteListener, te, eye, uy, zt2, f37, sf7, gb9, lf3, ry2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jk6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                i37 i37Var = (i37) obj3;
                r8f r8fVar = (r8f) obj2;
                yl8 yl8Var = (yl8) obj;
                zr5 zr5Var = r8fVar.H;
                if (!zr5Var.isEmpty()) {
                    q8f c = r8fVar.a().c();
                    vgf n = zr5Var.values().n();
                    while (n.hasNext()) {
                        o8f o8fVar = (o8f) n.next();
                        i8f i8fVar = (i8f) i37Var.d.n.get(o8fVar.a.b);
                        if (i8fVar != null && o8fVar.a.a == i8fVar.a) {
                            c.a(new o8f(i8fVar, o8fVar.b));
                        } else {
                            c.a(o8fVar);
                        }
                    }
                    r8fVar = c.b();
                }
                yl8Var.M(r8fVar);
                return;
            case 7:
                i37 i37Var2 = (i37) obj3;
                Surface surface = (Surface) obj2;
                yl8 yl8Var2 = (yl8) obj;
                ((n17) i37Var2.a.get()).getClass();
                if (surface == null) {
                    yl8Var2.Q(null);
                    i37Var2.n = null;
                    return;
                }
                g37 g37Var = new g37(surface);
                i37Var2.n = g37Var;
                yl8Var2.Q(g37Var);
                return;
            case 8:
            case 9:
            default:
                yq yqVar = (yq) obj3;
                ((o37) obj).b(yqVar.b, (k37) yqVar.c, (ax6) obj2);
                return;
            case 10:
                l07 l07Var = (l07) obj2;
                yl8 yl8Var3 = (yl8) obj;
                n17 n17Var = (n17) ((i37) obj3).a.get();
                if (n17Var != null && !n17Var.i()) {
                    lr5 c2 = hyh.c(Boolean.TRUE);
                    j17 j17Var = new j17(n17Var, l07Var, false);
                    c2.b(new kv4(c2, j17Var, (byte) 0), new xe2(n17Var, (byte) 2));
                    return;
                }
                return;
        }
    }

    @Override
    public final ib6 apply(Object obj) {
        j07 j07Var = (j07) obj;
        ((n17) this.b).s((l07) this.c, j07Var);
        return hyh.c(j07Var);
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
        ((NotificationsCustomSettingsActivity) this.b).r0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final void g(x19 x19Var) {
        ((lf3) this.b).g(x19Var);
        ((lf3) this.c).g(x19Var);
    }

    @Override
    public final boolean i(jxb jxbVar) {
        au2 au2Var = (au2) this.b;
        s8d s8dVar = (s8d) this.c;
        if (au2Var != null) {
            au2Var.accept(s8dVar);
        }
        if (jxbVar != null && "USER_PRIVACY_RESTRICTED".equals(jxbVar.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        f37 f37Var = (f37) this.b;
        switch (b) {
            case 8:
                u27 u27Var = (u27) obj;
                if (n17Var.i()) {
                    return hyh.c(new yda(-100));
                }
                return pjf.m0((ib6) f37Var.m(n17Var, l07Var, i), new qu2(n17Var, l07Var, u27Var, (byte) 16));
            default:
                d37 d37Var = (d37) obj;
                if (n17Var.i()) {
                    return hyh.c(new yda(-100));
                }
                return pjf.m0((ib6) f37Var.m(n17Var, l07Var, i), new qu2(n17Var, l07Var, d37Var, (byte) 17));
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fd4 fd4Var = (fd4) obj;
                tl6 tl6Var = ((kk6) obj2).I;
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing()) {
                    tl6Var.getParentActivity().startActivityForResult(fd4Var.h(), 200);
                    return;
                }
                return;
            default:
                sl6 sl6Var = (sl6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                bf bfVar = sl6Var.i0;
                if (bfVar != null) {
                    bfVar.dismiss();
                    sl6Var.i0 = null;
                }
                if (sl6Var.h0 == cancellationTokenSource) {
                    sl6Var.h0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((yk6) obj2).u((Context) obj);
                return;
            case 2:
                sl6 sl6Var = (sl6) obj2;
                ((boolean[]) obj)[0] = true;
                if (sl6Var.o()) {
                    mc mcVar = new mc((byte) 0);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    sl6Var.h0 = cancellationTokenSource;
                    Context context = sl6Var.getContext();
                    int A1 = tl6.A1(sl6Var.n0);
                    CancellationToken token = cancellationTokenSource.getToken();
                    mj6 mj6Var = new mj6(sl6Var, cancellationTokenSource, (byte) 10);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    wk0 wk0Var = new wk0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new et3(runnableArr, (byte) 24));
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = n21.d;
                    tLMethod.api_hash = n21.e;
                    ArrayList<Long> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < 4; i2++) {
                        zhf h = zhf.h(i2);
                        if (h.o()) {
                            arrayList.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod.except_ids = arrayList;
                    runnableArr[0] = new pt2(A1, ConnectionsManager.getInstance(A1).sendRequestTyped(tLMethod, new mc((byte) 0), new jl4(token, taskCompletionSource, runnableArr, wk0Var, context, mj6Var, A1), 8), (byte) 2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(mcVar, new jk6(sl6Var, cancellationTokenSource, (byte) 3)).addOnSuccessListener(mcVar, new ol6(sl6Var)).addOnFailureListener(mcVar, new ol6(sl6Var));
                    return;
                }
                return;
            case 12:
                ((boolean[]) obj)[0] = true;
                ((d57) obj2).Q();
                return;
            case 15:
                ((cz7) obj2).a((nxc) obj);
                return;
            case 17:
                x68 x68Var = (x68) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!x68Var.z0) {
                    x68Var.w1.clear();
                }
                x68Var.x1.clear();
                a01 a01Var = x68Var.F1;
                ((x68) a01Var.e).k1(x68Var.I, x68Var.J, x68Var.K, zArr[0], null, null, a01Var.b);
                x68Var.finishFragment();
                return;
            case 18:
                int[] iArr = ((x68) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(rf6.M0(2131747026, null));
                return;
            case 20:
                ((x68) obj2).C1((mgd) obj);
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
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                vq6 vq6Var = (vq6) obj2;
                vq6Var.W.set(vq6Var.A((oj3) obj, vq6Var.Q, 0));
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
    public final void v(oy2 oy2Var) {
        x68 x68Var = (x68) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = x68Var.c0[intValue];
        String str = oy2Var.d;
        if (intValue == 5) {
            x68Var.s = str;
        } else {
            x68Var.w = str;
        }
        editTextBoldCursor.setText(oy2Var.a);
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
    public final void o(View view, float f, float f2) {
    }
}
