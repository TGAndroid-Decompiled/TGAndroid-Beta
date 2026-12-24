package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.StateSet;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_transcribeAudio;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public abstract class rnc {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static lf1 X;
    private Path D;
    private Path E;
    public int F;
    public int G;
    public float H;
    public float I;
    public Paint J;
    public Paint K;
    public Paint L;
    public float M;
    private Path N;
    public float[] O;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final io j;
    public boolean k;
    public final io l;
    public int m;
    public final vj9 n;
    public int o;
    public final vj9 p;
    public l4a q;
    public final eg2 r;
    public final gha s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] P = {16842910, 16842919};
    public static final Set T = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public static final HashMap W = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public float B = 0.156f;
    public final mg4 C = new mg4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public rnc(eg2 eg2Var, gha ghaVar) {
        boolean z = false;
        this.r = eg2Var;
        this.s = ghaVar;
        Rect rect = new Rect(0, 0, cn.M(30.0f), cn.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(cn.M(8.0f), cn.M(8.0f));
        vj9 vj9Var = new vj9(2131624314, cn.M(26.0f), cn.M(26.0f));
        this.p = vj9Var;
        vj9Var.I(0);
        vj9Var.setCallback(eg2Var);
        vj9Var.O(19, new Runnable(this) {
            public final rnc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rnc rncVar = this.b;
                switch (b) {
                    case 0:
                        rncVar.p.stop();
                        vj9 vj9Var2 = rncVar.n;
                        vj9Var2.stop();
                        rncVar.z = true;
                        rncVar.y = true;
                        vj9Var2.I(0);
                        return;
                    default:
                        rncVar.n.stop();
                        vj9 vj9Var3 = rncVar.p;
                        vj9Var3.stop();
                        rncVar.z = false;
                        rncVar.y = false;
                        vj9Var3.I(0);
                        return;
                }
            }
        });
        vj9Var.F(true);
        vj9 vj9Var2 = new vj9(2131624313, cn.M(26.0f), cn.M(26.0f));
        this.n = vj9Var2;
        vj9Var2.I(0);
        vj9Var2.setCallback(eg2Var);
        vj9Var2.N(eg2Var);
        vj9Var2.O(19, new Runnable(this) {
            public final rnc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rnc rncVar = this.b;
                switch (b) {
                    case 0:
                        rncVar.p.stop();
                        vj9 vj9Var22 = rncVar.n;
                        vj9Var22.stop();
                        rncVar.z = true;
                        rncVar.y = true;
                        vj9Var22.I(0);
                        return;
                    default:
                        rncVar.n.stop();
                        vj9 vj9Var3 = rncVar.p;
                        vj9Var3.stop();
                        rncVar.z = false;
                        rncVar.y = false;
                        vj9Var3.I(0);
                        return;
                }
            }
        });
        vj9Var2.F(true);
        this.y = false;
        this.z = false;
        if (eg2Var.getMessageObject() != null && hwc.h(eg2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        m93 m93Var = m93.h;
        this.l = new io(250L, eg2Var, m93Var);
        this.j = new io(250L, eg2Var, m93Var);
    }

    public static boolean A(fi7 fi7Var) {
        if (fi7Var != null) {
            int i = fi7Var.K1;
            if (fi7Var.k == null || l(fi7Var) || F(fi7Var) || !TextUtils.isEmpty(fi7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            pq7 v1 = pq7.v1(i);
            if (!hwc.h(i).p() && v1.N3 != 0 && connectionsManager.getCurrentTime() <= v1.N3 && v1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(fi7 fi7Var) {
        Integer valueOf = Integer.valueOf(v(fi7Var));
        fi7 fi7Var2 = (fi7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (fi7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        fi7[] fi7VarArr = {fi7Var2, fi7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = fi7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (g41.a) {
            tk4.b("local transcription of msg_id=" + fi7Var.i1() + " stopped");
        }
        j38.f(fi7Var2.K1).k(j38.C1, fi7Var2);
    }

    public static void C(fi7 fi7Var, xf2 xf2Var) {
        int i = fi7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(fi7Var));
        R.put(valueOf, fi7Var);
        U.put(valueOf, fi7Var);
        ok4.I(i);
        File P2 = ok4.P(fi7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(fi7Var, P2.getAbsolutePath());
            return;
        }
        String t = ok4.t(null, fi7Var.I0());
        j38 f = j38.f(i);
        onc oncVar = new onc(t, f, fi7Var, xf2Var);
        f.a(oncVar, j38.a2);
        f.a(oncVar, j38.b2);
        V.put(valueOf, new y9c(f, oncVar, (byte) 14));
        ok4.I(i).a0(fi7Var.I0(), fi7Var, 3, 0);
    }

    public static void D(fi7 fi7Var, String str) {
        boolean z;
        int i = fi7Var.K1;
        long E0 = fi7.E0(fi7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final b73 w0 = DictationAsr.w0(au3.g(E0));
        if (g41.a) {
            tk4.b("local transcription of msg_id=" + fi7Var.i1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(fi7Var));
        dt3 y = DictationAsr.y(i, E0, fi7Var);
        HashMap hashMap = V;
        pnc pncVar = new pnc(valueOf, fi7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        ft3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                ft3 ft3Var = k0[i2];
                if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                z = false;
                break;
            }
        }
        DictationLid.a(context, z, true);
        if (w0 != null && !DictationAsr.S((ft3) w0.b) && DictationAsr.N((ft3) w0.b)) {
            DictationAsr.O0((ft3) w0.b, false, new gt3() {
                @Override
                public final void a(boolean z2) {
                    b73 b73Var = b73.this;
                    ft3[] ft3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new ts3(b73Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new fo7(str, zArr, pncVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new pp1(zArr, (byte) 2));
    }

    public static void E(final fi7 fi7Var, boolean z, final xf2 xf2Var) {
        String str;
        if (fi7Var != null && fi7Var.k != null && fi7Var.B4()) {
            final int i = fi7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer p1 = pq7.v1(i).p1(fi7Var.k.peer_id);
            final long m = km3.m(p1);
            TLRPC.Message message = fi7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                message.voiceTranscriptionExpanded = true;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(fi7Var))) {
                    u(fi7Var);
                    fi7Var.k.voiceTranscriptionOpen = true;
                    et7.a0(i).h2(m, i2, fi7Var.k);
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            fi7 fi7Var2 = fi7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    j38 f = j38.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, fi7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    j38.f(i4).k(118, fi7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(fi7Var)) {
                    b73 w0 = DictationAsr.w0(au3.g(fi7.E0(fi7Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((ft3) w0.b)) {
                            str = w0.o();
                        } else {
                            C(fi7Var, xf2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(fi7Var, str);
                    return;
                } else if (m(fi7Var)) {
                    r(fi7Var);
                    return;
                } else {
                    if (g41.a) {
                        tk4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    et7.a0(i).h2(m, i2, fi7Var.k);
                    TLMethod_messages_transcribeAudio tLMethod_messages_transcribeAudio = new TLMethod_messages_transcribeAudio();
                    tLMethod_messages_transcribeAudio.peer = p1;
                    tLMethod_messages_transcribeAudio.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(fi7Var));
                    R.put(valueOf, fi7Var);
                    T.remove(valueOf);
                    if (!hwc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = rnc.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (g41.a) {
                                    tk4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            xf2 xf2Var2 = xf2Var;
                            fi7 fi7Var2 = fi7Var;
                            String str3 = "";
                            if (z3) {
                                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                                String str4 = tL_messages_transcribedAudio.text;
                                long j2 = tL_messages_transcribedAudio.transcription_id;
                                boolean z4 = tL_messages_transcribedAudio.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str4)) {
                                    if (z4) {
                                        str3 = null;
                                    }
                                } else {
                                    str3 = str4;
                                }
                                if ((tL_messages_transcribedAudio.flags & 2) != 0) {
                                    pq7 v1 = pq7.v1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != v1.O3) {
                                        v1.O3 = i6;
                                        v1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", v1.O3).apply();
                                    }
                                    pq7 v12 = pq7.v1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != v12.N3) {
                                        v12.N3 = i7;
                                        v12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", v12.N3).apply();
                                        cn.g3(new cm7(v12, (byte) 9));
                                    }
                                    cn.g3(new y9c(xf2Var2, tL_messages_transcribedAudio, (byte) 13));
                                }
                                HashMap hashMap = rnc.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    rnc.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), fi7Var2);
                                fi7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                pq7 v13 = pq7.v1(i5);
                                if (v13.O3 != 0) {
                                    v13.O3 = 0;
                                    v13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", v13.O3).apply();
                                }
                                pq7 v14 = pq7.v1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != v14.N3) {
                                    v14.N3 = intValue;
                                    v14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", v14.N3).apply();
                                    cn.g3(new cm7(v14, (byte) 9));
                                }
                                cn.g3(new fec(fi7Var2, xf2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            rnc.u(fi7Var2);
                            TLRPC.Message message2 = fi7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (g41.a) {
                                tk4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            et7 a0 = et7.a0(i5);
                            a0.a.b(new m10(a0, i4, m, fi7Var2.k, str5, (byte) 6));
                            if (z2) {
                                cn.h3(new knc(fi7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(fi7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(fi7Var)));
            }
            TLRPC.Message message2 = fi7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            et7.a0(i).h2(m, i2, fi7Var.k);
            cn.g3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    fi7 fi7Var2 = fi7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            j38 f = j38.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, fi7Var2, null, null, bool, bool);
                            return;
                        default:
                            j38.f(i4).k(118, fi7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(fi7 fi7Var) {
        if (fi7Var != null) {
            int i = fi7Var.K1;
            if ((fi7.d5(fi7Var.k) || fi7Var.s4()) && ((m(fi7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && fi7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = qhf.a(f, 0.0f, 1.0f);
        float a2 = qhf.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            cn.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            cn.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            cn.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            cn.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(cn.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
    }

    public static void b(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (f > f2) {
            float f5 = f4 - f3;
            a(path, i, i2, i3, i4, (f - f3) / f5, 1.0f);
            a(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f5);
            return;
        }
        float f6 = f4 - f3;
        a(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f6, (Math.min(f2, f4) - f3) / f6);
    }

    public static void c(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        if (i != i3 || i2 != i4) {
            float a = qhf.a(f, 0.0f, 1.0f);
            float a2 = qhf.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(cn.Y1(a, i, i3), cn.Y1(a, i2, i4));
            path.lineTo(cn.Y1(a2, i, i3), cn.Y1(a2, i2, i4));
        }
    }

    public static void d(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        if (f > f2) {
            float f5 = f4 - f3;
            c(path, i, i2, i3, i4, (f - f3) / f5, 1.0f);
            c(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f5);
            return;
        }
        float f6 = f4 - f3;
        c(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f6, (Math.min(f2, f4) - f3) / f6);
    }

    public static boolean e(fi7 fi7Var) {
        if (fi7Var != null) {
            int i = fi7Var.K1;
            if (fi7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                pq7 v1 = pq7.v1(i);
                if (!l(fi7Var)) {
                    if (v1.M3 > 0 && fi7Var.P0() <= v1.r4.e2.f()) {
                        if (v1.N3 == 0 || connectionsManager.getCurrentTime() > v1.N3 || v1.O3 > 0) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static void f(fi7 fi7Var) {
        if (k(fi7Var)) {
            int i = fi7Var.K1;
            Integer valueOf = Integer.valueOf(v(fi7Var));
            TLRPC.Message message = fi7Var.k;
            HashMap hashMap = R;
            if (hashMap != null && hashMap.remove(valueOf) != null) {
                T.add(valueOf);
            }
            HashMap hashMap2 = Q;
            if (hashMap2 != null) {
                long j = message.voiceTranscriptionId;
                if (j != 0) {
                    hashMap2.remove(Long.valueOf(j));
                }
            }
            message.voiceTranscription = null;
            message.voiceTranscriptionWords = null;
            message.voiceTranscriptionId = 0L;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = false;
            et7 a0 = et7.a0(i);
            a0.a.b(new m10(a0, fi7Var.i1(), fi7.E0(fi7Var.k), message, (Object) null, (byte) 6));
            if (g41.a) {
                tk4.b("server transcription of msg_id=" + fi7Var.i1() + " pending while on-device now: transcribing on the device");
            }
            b73 w0 = DictationAsr.w0(au3.g(fi7.E0(fi7Var.k)));
            int i2 = j38.C1;
            if (w0 != null && !DictationAsr.m0((ft3) w0.b)) {
                C(fi7Var, null);
                j38.f(i).k(i2, fi7Var);
                return;
            }
            j38.f(i).k(i2, fi7Var, null, null, Boolean.FALSE, null);
        } else if (!n(fi7Var)) {
        } else {
            E(fi7Var, false, null);
        }
    }

    public static boolean h(fi7 fi7Var, long j, String str) {
        fi7 fi7Var2;
        fi7 fi7Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                fi7Var2 = (fi7) Q.remove(Long.valueOf(j));
            } else {
                fi7Var2 = null;
            }
            if (fi7Var == null) {
                fi7Var3 = fi7Var2;
            } else {
                fi7Var3 = fi7Var;
            }
            if (fi7Var3 != null && fi7Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(fi7Var3)));
                }
                TLRPC.Message message = fi7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                et7 a0 = et7.a0(fi7Var3.K1);
                a0.a.b(new m10(a0, fi7Var3.i1(), fi7.E0(fi7Var3.k), fi7Var3.k, str, (byte) 6));
                cn.g3(new knc(fi7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        pq7 v1 = pq7.v1(i);
        if (v1.M3 <= 0) {
            return 0;
        }
        if (v1.N3 != 0 && connectionsManager.getCurrentTime() <= v1.N3) {
            return v1.O3;
        }
        return v1.M3;
    }

    public static boolean k(fi7 fi7Var) {
        if (fi7Var != null && fi7Var.k != null && F(fi7Var) && !m(fi7Var)) {
            TLRPC.Message message = fi7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(fi7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(fi7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(fi7 fi7Var) {
        if (fi7Var != null && fi7Var.k != null) {
            pq7 v1 = pq7.v1(fi7Var.K1);
            TLRPC.Chat N0 = v1.N0(Long.valueOf(fi7Var.y0()));
            if (hh2.n0(N0) && N0.level >= v1.r4.o2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(fi7 fi7Var) {
        if (fi7Var != null && km3.B(fi7.E0(fi7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(fi7 fi7Var) {
        TLRPC.Message message;
        if (fi7Var != null && (message = fi7Var.k) != null && ((fi7.d5(message) || fi7Var.s4()) && fi7Var.B4())) {
            TLRPC.Message message2 = fi7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(fi7Var) && ((hwc.h(fi7Var.K1).p() || e(fi7Var)) && !o(fi7Var))) {
                return true;
            }
        }
        if (k(fi7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(fi7 fi7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(fi7Var) && !R.containsKey(Integer.valueOf(v(fi7Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && fi7Var != null && (message = fi7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(fi7 fi7Var) {
        if (fi7Var.s4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(fi7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        lf1 lf1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (lf1Var = X) != null) {
            lf1Var.e();
            X = null;
        }
    }

    public static void r(fi7 fi7Var) {
        q(Integer.valueOf(v(fi7Var)));
        U.remove(Integer.valueOf(v(fi7Var)));
        V.remove(Integer.valueOf(v(fi7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(fi7Var)));
        }
        if (g41.a) {
            tk4.b("local transcription of msg_id=" + fi7Var.i1() + " failed");
        }
        j38.f(fi7Var.K1).k(j38.C1, fi7Var);
    }

    public static void s(fi7 fi7Var, String str) {
        r(fi7Var);
        if (g41.a) {
            tk4.b("local transcription of msg_id=" + fi7Var.i1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new g8b(str));
        }
    }

    public static void u(fi7 fi7Var) {
        if (fi7Var != null && !p(fi7Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(fi7Var)));
        }
    }

    public static int v(fi7 fi7Var) {
        if (fi7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(fi7Var.K1), Long.valueOf(fi7.E0(fi7Var.k)), Integer.valueOf(fi7Var.i1()));
    }

    public static void z(fi7 fi7Var, boolean z) {
        TLRPC.Message message = fi7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            et7.a0(fi7Var.K1).h2(fi7.E0(fi7Var.k), fi7Var.i1(), fi7Var.k);
            if (z) {
                cn.g3(new yv1(fi7Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        float f2;
        float f3;
        char c;
        boolean z;
        float[] fArr;
        float f4;
        int i;
        Paint g2;
        Rect rect = this.u;
        this.v.set(rect.left - cn.M(8.0f), rect.top - cn.M(8.0f), cn.M(8.0f) + rect.right, cn.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = cn.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f5 = this.F;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            eg2 eg2Var = ((kf2) this).Y.a;
            eg2Var.P3();
            if (eg2Var.W5.d6()) {
                g2 = eg2Var.d2(1.0f, 1);
            } else {
                g2 = eg2Var.g2("paintChatTimeBackground");
            }
            int alpha = g2.getAlpha();
            g2.setAlpha((int) (alpha * f6));
            canvas.drawRect(rect, g2);
            g2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        l4a l4aVar = this.q;
        if (l4aVar != null) {
            l4aVar.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        if (this.k) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        char c2 = 0;
        float f8 = this.l.f(false, f2);
        if (f8 > 0.0f) {
            long elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.t)) * 0.75f;
            float[] fArr2 = this.O;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.O = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f9 = ((float) (1520 * j)) / 5400.0f;
            fArr2[0] = f9 - 20.0f;
            fArr2[1] = f9;
            int i2 = 0;
            while (true) {
                fArr = this.O;
                if (i2 >= 4) {
                    break;
                }
                char c3 = c2;
                mg4 mg4Var = this.C;
                fArr[1] = (mg4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (mg4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
                i2++;
                f7 = f7;
                c2 = c3;
            }
            f3 = f7;
            c = c2;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * f8, fArr[1] - fArr[c]);
            float f10 = fArr[c];
            float f11 = (f3 - f8) * max;
            if (this.k) {
                f4 = 0.0f;
            } else {
                f4 = f3;
            }
            float f12 = (f11 * f4) + f10;
            float f13 = (max * f8) + f12;
            float f14 = f12 % 360.0f;
            float f15 = f13 % 360.0f;
            if (f14 < 0.0f) {
                f14 += 360.0f;
            }
            float f16 = f14;
            if (f15 < 0.0f) {
                f15 += 360.0f;
            }
            float f17 = f15;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.F, i3, f16, f17, 0.0f, this.H);
            b(this.h, rect.right, rect.top, this.G, 1, f16, f17, this.H, this.I);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.F;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f18 = this.I;
            d(path5, i4, i7, i4, i8, f16, f17, f18, 180.0f - f18);
            b(this.h, rect.right, rect.bottom, this.G, 2, f16, f17, 180.0f - this.I, 180.0f - this.H);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.F;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f19 = this.H;
            d(path6, i11, i12, i13, i12, f16, f17, 180.0f - f19, f19 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.G, 3, f16, f17, this.H + 180.0f, this.I + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.F;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f20 = this.I;
            d(path7, i14, i17, i14, i18, f16, f17, f20 + 180.0f, 360.0f - f20);
            b(this.h, rect.left, rect.top, this.G, 4, f16, f17, 360.0f - this.I, 360.0f - this.H);
            d(this.h, rect.left + this.F, rect.top, rect.centerX(), rect.top, f16, f17, 360.0f - this.H, 360.0f);
            this.g.setStrokeWidth(cn.M(1.5f));
            int alpha3 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha3 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha3);
            this.r.invalidate();
        } else {
            f3 = 1.0f;
            c = 0;
        }
        canvas.save();
        canvas.translate(cn.M(-13.0f) + rect.centerX(), cn.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, cn.M(26.0f), cn.M(26.0f), 255, 31);
        if (this.y) {
            vj9 vj9Var = this.n;
            vj9Var.setAlpha((int) (this.m * f));
            vj9Var.draw(canvas);
        } else {
            vj9 vj9Var2 = this.p;
            vj9Var2.setAlpha((int) (this.o * f));
            vj9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float e = this.j.e(z);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(cn.M(18.0f), cn.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, -cn.M(0.4f), cn.M(6.666f), cn.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, cn.M(2.0f), cn.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, cn.M(3.33f), cn.M(6.666f), cn.M(8.33f));
            canvas.drawRoundRect(rectF2, cn.M(1.33f), cn.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - cn.p) > 0.1f) {
                this.M = cn.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(cn.M(1.66f), cn.M(3.33f));
                this.N.lineTo(cn.M(1.66f), cn.M(2.0f));
                rectF2.set(cn.M(1.66f), cn.M(0.33f), cn.M(4.99f), cn.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, c);
                this.N.lineTo(cn.M(5.0f), cn.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(cn.M(f3));
            this.L.setColor(this.c);
            this.L.setAlpha(i19);
            canvas.drawPath(this.N, this.L);
            canvas.restore();
        }
        canvas.restore();
        canvas.restore();
    }

    public final int j() {
        return this.u.height();
    }

    public final void t() {
        boolean z;
        TLRPC.Message message;
        eg2 eg2Var = this.r;
        if (eg2Var != null) {
            this.w = false;
            fi7 messageObject = eg2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                l4a l4aVar = this.q;
                if (l4aVar != null) {
                    l4aVar.setState(StateSet.NOTHING);
                    eg2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                et7.a0(i).h2(fi7.E0(messageObject.k), messageObject.i1(), messageObject.k);
                j38 f = j38.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(j38.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(eg2Var.getMessageObject()) || F(eg2Var.getMessageObject())) && eg2Var.getMessageObject().B4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            l4a l4aVar2 = this.q;
            if (l4aVar2 != null) {
                l4aVar2.setState(StateSet.NOTHING);
                eg2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(eg2Var.getMessageObject()) && !F(eg2Var.getMessageObject()) && (eg2Var.getMessageObject() == null || eg2Var.getMessageObject().k == null || TextUtils.isEmpty(eg2Var.getMessageObject().k.voiceTranscription))) {
                        if (eg2Var.getDelegate() != null) {
                            if (pq7.v1(eg2Var.g6).M3 > 0) {
                                eg2Var.getDelegate().W(3);
                                return;
                            } else {
                                eg2Var.getDelegate().W(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(eg2Var.getMessageObject(), z3, eg2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(eg2Var.getMessageObject(), z3, eg2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        gha ghaVar = this.s;
        if (!ghaVar.z && z && ghaVar.B.c <= 0.0f) {
            ghaVar.A = SystemClock.elapsedRealtime();
        }
        ghaVar.z = z;
        eg2 eg2Var = ghaVar.n;
        if (eg2Var != null) {
            eg2Var.invalidate();
        }
        io ioVar = this.l;
        if (!z2) {
            ioVar.g(this.k, true);
        } else if (ioVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        eg2 eg2Var2 = this.r;
        if (eg2Var2 != null) {
            eg2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        eg2 eg2Var;
        if (this.i != z && (eg2Var = this.r) != null) {
            eg2Var.invalidate();
        }
        this.i = z;
        if (!z2) {
            this.j.g(z, true);
        }
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((kf2) this).Y.a.W2 = true;
        }
        this.z = z;
        vj9 vj9Var = this.p;
        vj9 vj9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    vj9Var2.I(0);
                    vj9Var.I(0);
                    vj9Var.start();
                }
            } else if (z3) {
                this.y = true;
                vj9Var.I(0);
                vj9Var2.I(0);
                vj9Var2.start();
            }
        } else {
            this.y = z;
            vj9Var2.stop();
            vj9Var.stop();
            vj9Var2.I(0);
            vj9Var.I(0);
        }
        eg2 eg2Var = this.r;
        if (eg2Var != null) {
            eg2Var.invalidate();
        }
    }
}
