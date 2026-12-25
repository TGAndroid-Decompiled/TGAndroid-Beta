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
public abstract class jmc {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static jf1 X;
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
    public final vi9 n;
    public int o;
    public final vi9 p;
    public k3a q;
    public final dg2 r;
    public final gga s;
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
    public final kg4 C = new kg4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public jmc(dg2 dg2Var, gga ggaVar) {
        boolean z = false;
        this.r = dg2Var;
        this.s = ggaVar;
        Rect rect = new Rect(0, 0, cn.M(30.0f), cn.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(cn.M(8.0f), cn.M(8.0f));
        vi9 vi9Var = new vi9(2131624314, cn.M(26.0f), cn.M(26.0f));
        this.p = vi9Var;
        vi9Var.I(0);
        vi9Var.setCallback(dg2Var);
        vi9Var.O(19, new Runnable(this) {
            public final jmc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                jmc jmcVar = this.b;
                switch (b) {
                    case 0:
                        jmcVar.p.stop();
                        vi9 vi9Var2 = jmcVar.n;
                        vi9Var2.stop();
                        jmcVar.z = true;
                        jmcVar.y = true;
                        vi9Var2.I(0);
                        return;
                    default:
                        jmcVar.n.stop();
                        vi9 vi9Var3 = jmcVar.p;
                        vi9Var3.stop();
                        jmcVar.z = false;
                        jmcVar.y = false;
                        vi9Var3.I(0);
                        return;
                }
            }
        });
        vi9Var.F(true);
        vi9 vi9Var2 = new vi9(2131624313, cn.M(26.0f), cn.M(26.0f));
        this.n = vi9Var2;
        vi9Var2.I(0);
        vi9Var2.setCallback(dg2Var);
        vi9Var2.N(dg2Var);
        vi9Var2.O(19, new Runnable(this) {
            public final jmc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                jmc jmcVar = this.b;
                switch (b) {
                    case 0:
                        jmcVar.p.stop();
                        vi9 vi9Var22 = jmcVar.n;
                        vi9Var22.stop();
                        jmcVar.z = true;
                        jmcVar.y = true;
                        vi9Var22.I(0);
                        return;
                    default:
                        jmcVar.n.stop();
                        vi9 vi9Var3 = jmcVar.p;
                        vi9Var3.stop();
                        jmcVar.z = false;
                        jmcVar.y = false;
                        vi9Var3.I(0);
                        return;
                }
            }
        });
        vi9Var2.F(true);
        this.y = false;
        this.z = false;
        if (dg2Var.getMessageObject() != null && yuc.h(dg2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        k93 k93Var = k93.h;
        this.l = new io(250L, dg2Var, k93Var);
        this.j = new io(250L, dg2Var, k93Var);
    }

    public static boolean A(qh7 qh7Var) {
        if (qh7Var != null) {
            int i = qh7Var.K1;
            if (qh7Var.k == null || l(qh7Var) || F(qh7Var) || !TextUtils.isEmpty(qh7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            cq7 w1 = cq7.w1(i);
            if (!yuc.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(qh7 qh7Var) {
        Integer valueOf = Integer.valueOf(v(qh7Var));
        qh7 qh7Var2 = (qh7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (qh7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        qh7[] qh7VarArr = {qh7Var2, qh7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = qh7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (e41.a) {
            rk4.b("local transcription of msg_id=" + qh7Var.i1() + " stopped");
        }
        v28.f(qh7Var2.K1).k(v28.C1, qh7Var2);
    }

    public static void C(qh7 qh7Var, wf2 wf2Var) {
        int i = qh7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(qh7Var));
        R.put(valueOf, qh7Var);
        U.put(valueOf, qh7Var);
        mk4.I(i);
        File P2 = mk4.P(qh7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(qh7Var, P2.getAbsolutePath());
            return;
        }
        String t = mk4.t(null, qh7Var.I0());
        v28 f = v28.f(i);
        gmc gmcVar = new gmc(t, f, qh7Var, wf2Var);
        f.a(gmcVar, v28.a2);
        f.a(gmcVar, v28.b2);
        V.put(valueOf, new wbc(f, gmcVar, (byte) 10));
        mk4.I(i).a0(qh7Var.I0(), qh7Var, 3, 0);
    }

    public static void D(qh7 qh7Var, String str) {
        boolean z;
        int i = qh7Var.K1;
        long E0 = qh7.E0(qh7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final z63 w0 = DictationAsr.w0(yt3.g(E0));
        if (e41.a) {
            rk4.b("local transcription of msg_id=" + qh7Var.i1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(qh7Var));
        bt3 y = DictationAsr.y(i, E0, qh7Var);
        HashMap hashMap = V;
        hmc hmcVar = new hmc(valueOf, qh7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        dt3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                dt3 dt3Var = k0[i2];
                if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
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
        if (w0 != null && !DictationAsr.S((dt3) w0.b) && DictationAsr.N((dt3) w0.b)) {
            DictationAsr.O0((dt3) w0.b, false, new et3() {
                @Override
                public final void a(boolean z2) {
                    z63 z63Var = z63.this;
                    dt3[] dt3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new rs3(z63Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new rn7(str, zArr, hmcVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new np1(zArr, (byte) 2));
    }

    public static void E(final qh7 qh7Var, boolean z, final wf2 wf2Var) {
        String str;
        if (qh7Var != null && qh7Var.k != null && qh7Var.B4()) {
            final int i = qh7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer q1 = cq7.w1(i).q1(qh7Var.k.peer_id);
            final long m = im3.m(q1);
            TLRPC.Message message = qh7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                message.voiceTranscriptionExpanded = true;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(qh7Var))) {
                    u(qh7Var);
                    qh7Var.k.voiceTranscriptionOpen = true;
                    qs7.a0(i).h2(m, i2, qh7Var.k);
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            qh7 qh7Var2 = qh7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    v28 f = v28.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, qh7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    v28.f(i4).k(118, qh7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(qh7Var)) {
                    z63 w0 = DictationAsr.w0(yt3.g(qh7.E0(qh7Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((dt3) w0.b)) {
                            str = w0.o();
                        } else {
                            C(qh7Var, wf2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(qh7Var, str);
                    return;
                } else if (m(qh7Var)) {
                    r(qh7Var);
                    return;
                } else {
                    if (e41.a) {
                        rk4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    qs7.a0(i).h2(m, i2, qh7Var.k);
                    TLMethod_messages_transcribeAudio tLMethod_messages_transcribeAudio = new TLMethod_messages_transcribeAudio();
                    tLMethod_messages_transcribeAudio.peer = q1;
                    tLMethod_messages_transcribeAudio.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(qh7Var));
                    R.put(valueOf, qh7Var);
                    T.remove(valueOf);
                    if (!yuc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = jmc.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (e41.a) {
                                    rk4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            wf2 wf2Var2 = wf2Var;
                            qh7 qh7Var2 = qh7Var;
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
                                    cq7 w1 = cq7.w1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != w1.O3) {
                                        w1.O3 = i6;
                                        w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                                    }
                                    cq7 w12 = cq7.w1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != w12.N3) {
                                        w12.N3 = i7;
                                        w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                                        cn.g3(new ml7(w12, (byte) 9));
                                    }
                                    cn.g3(new wbc(wf2Var2, tL_messages_transcribedAudio, (byte) 9));
                                }
                                HashMap hashMap = jmc.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    jmc.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), qh7Var2);
                                qh7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                cq7 w13 = cq7.w1(i5);
                                if (w13.O3 != 0) {
                                    w13.O3 = 0;
                                    w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                                }
                                cq7 w14 = cq7.w1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != w14.N3) {
                                    w14.N3 = intValue;
                                    w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                                    cn.g3(new ml7(w14, (byte) 9));
                                }
                                cn.g3(new vcc(qh7Var2, wf2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            jmc.u(qh7Var2);
                            TLRPC.Message message2 = qh7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (e41.a) {
                                rk4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            qs7 a0 = qs7.a0(i5);
                            a0.a.b(new m10(a0, i4, m, qh7Var2.k, str5, (byte) 6));
                            if (z2) {
                                cn.h3(new cmc(qh7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(qh7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(qh7Var)));
            }
            TLRPC.Message message2 = qh7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            qs7.a0(i).h2(m, i2, qh7Var.k);
            cn.g3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    qh7 qh7Var2 = qh7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            v28 f = v28.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, qh7Var2, null, null, bool, bool);
                            return;
                        default:
                            v28.f(i4).k(118, qh7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(qh7 qh7Var) {
        if (qh7Var != null) {
            int i = qh7Var.K1;
            if ((qh7.d5(qh7Var.k) || qh7Var.s4()) && ((m(qh7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && qh7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = igf.a(f, 0.0f, 1.0f);
        float a2 = igf.a(f2, 0.0f, 1.0f) - a;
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
            float a = igf.a(f, 0.0f, 1.0f);
            float a2 = igf.a(f2, 0.0f, 1.0f);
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

    public static boolean e(qh7 qh7Var) {
        if (qh7Var != null) {
            int i = qh7Var.K1;
            if (qh7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                cq7 w1 = cq7.w1(i);
                if (!l(qh7Var)) {
                    if (w1.M3 > 0 && qh7Var.P0() <= w1.r4.e2.f()) {
                        if (w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3 || w1.O3 > 0) {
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

    public static void f(qh7 qh7Var) {
        if (k(qh7Var)) {
            int i = qh7Var.K1;
            Integer valueOf = Integer.valueOf(v(qh7Var));
            TLRPC.Message message = qh7Var.k;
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
            qs7 a0 = qs7.a0(i);
            a0.a.b(new m10(a0, qh7Var.i1(), qh7.E0(qh7Var.k), message, (Object) null, (byte) 6));
            if (e41.a) {
                rk4.b("server transcription of msg_id=" + qh7Var.i1() + " pending while on-device now: transcribing on the device");
            }
            z63 w0 = DictationAsr.w0(yt3.g(qh7.E0(qh7Var.k)));
            int i2 = v28.C1;
            if (w0 != null && !DictationAsr.m0((dt3) w0.b)) {
                C(qh7Var, null);
                v28.f(i).k(i2, qh7Var);
                return;
            }
            v28.f(i).k(i2, qh7Var, null, null, Boolean.FALSE, null);
        } else if (!n(qh7Var)) {
        } else {
            E(qh7Var, false, null);
        }
    }

    public static boolean h(qh7 qh7Var, long j, String str) {
        qh7 qh7Var2;
        qh7 qh7Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                qh7Var2 = (qh7) Q.remove(Long.valueOf(j));
            } else {
                qh7Var2 = null;
            }
            if (qh7Var == null) {
                qh7Var3 = qh7Var2;
            } else {
                qh7Var3 = qh7Var;
            }
            if (qh7Var3 != null && qh7Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(qh7Var3)));
                }
                TLRPC.Message message = qh7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                qs7 a0 = qs7.a0(qh7Var3.K1);
                a0.a.b(new m10(a0, qh7Var3.i1(), qh7.E0(qh7Var3.k), qh7Var3.k, str, (byte) 6));
                cn.g3(new cmc(qh7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        cq7 w1 = cq7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3) {
            return w1.O3;
        }
        return w1.M3;
    }

    public static boolean k(qh7 qh7Var) {
        if (qh7Var != null && qh7Var.k != null && F(qh7Var) && !m(qh7Var)) {
            TLRPC.Message message = qh7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(qh7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(qh7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(qh7 qh7Var) {
        if (qh7Var != null && qh7Var.k != null) {
            cq7 w1 = cq7.w1(qh7Var.K1);
            TLRPC.Chat O0 = w1.O0(Long.valueOf(qh7Var.y0()));
            if (fh2.n0(O0) && O0.level >= w1.r4.o2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(qh7 qh7Var) {
        if (qh7Var != null && im3.B(qh7.E0(qh7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(qh7 qh7Var) {
        TLRPC.Message message;
        if (qh7Var != null && (message = qh7Var.k) != null && ((qh7.d5(message) || qh7Var.s4()) && qh7Var.B4())) {
            TLRPC.Message message2 = qh7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(qh7Var) && ((yuc.h(qh7Var.K1).p() || e(qh7Var)) && !o(qh7Var))) {
                return true;
            }
        }
        if (k(qh7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(qh7 qh7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(qh7Var) && !R.containsKey(Integer.valueOf(v(qh7Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && qh7Var != null && (message = qh7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(qh7 qh7Var) {
        if (qh7Var.s4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(qh7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        jf1 jf1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (jf1Var = X) != null) {
            jf1Var.e();
            X = null;
        }
    }

    public static void r(qh7 qh7Var) {
        q(Integer.valueOf(v(qh7Var)));
        U.remove(Integer.valueOf(v(qh7Var)));
        V.remove(Integer.valueOf(v(qh7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(qh7Var)));
        }
        if (e41.a) {
            rk4.b("local transcription of msg_id=" + qh7Var.i1() + " failed");
        }
        v28.f(qh7Var.K1).k(v28.C1, qh7Var);
    }

    public static void s(qh7 qh7Var, String str) {
        r(qh7Var);
        if (e41.a) {
            rk4.b("local transcription of msg_id=" + qh7Var.i1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new h7b(str));
        }
    }

    public static void u(qh7 qh7Var) {
        if (qh7Var != null && !p(qh7Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(qh7Var)));
        }
    }

    public static int v(qh7 qh7Var) {
        if (qh7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(qh7Var.K1), Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()));
    }

    public static void z(qh7 qh7Var, boolean z) {
        TLRPC.Message message = qh7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            qs7.a0(qh7Var.K1).h2(qh7.E0(qh7Var.k), qh7Var.i1(), qh7Var.k);
            if (z) {
                cn.g3(new wv1(qh7Var, (byte) 4));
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
            dg2 dg2Var = ((jf2) this).Y.a;
            dg2Var.P3();
            if (dg2Var.W5.d6()) {
                g2 = dg2Var.d2(1.0f, 1);
            } else {
                g2 = dg2Var.g2("paintChatTimeBackground");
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
        k3a k3aVar = this.q;
        if (k3aVar != null) {
            k3aVar.setBounds(rect);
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
                kg4 kg4Var = this.C;
                fArr[1] = (kg4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (kg4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            vi9 vi9Var = this.n;
            vi9Var.setAlpha((int) (this.m * f));
            vi9Var.draw(canvas);
        } else {
            vi9 vi9Var2 = this.p;
            vi9Var2.setAlpha((int) (this.o * f));
            vi9Var2.draw(canvas);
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
        dg2 dg2Var = this.r;
        if (dg2Var != null) {
            this.w = false;
            qh7 messageObject = dg2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                k3a k3aVar = this.q;
                if (k3aVar != null) {
                    k3aVar.setState(StateSet.NOTHING);
                    dg2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                qs7.a0(i).h2(qh7.E0(messageObject.k), messageObject.i1(), messageObject.k);
                v28 f = v28.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(v28.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(dg2Var.getMessageObject()) || F(dg2Var.getMessageObject())) && dg2Var.getMessageObject().B4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            k3a k3aVar2 = this.q;
            if (k3aVar2 != null) {
                k3aVar2.setState(StateSet.NOTHING);
                dg2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(dg2Var.getMessageObject()) && !F(dg2Var.getMessageObject()) && (dg2Var.getMessageObject() == null || dg2Var.getMessageObject().k == null || TextUtils.isEmpty(dg2Var.getMessageObject().k.voiceTranscription))) {
                        if (dg2Var.getDelegate() != null) {
                            if (cq7.w1(dg2Var.g6).M3 > 0) {
                                dg2Var.getDelegate().V(3);
                                return;
                            } else {
                                dg2Var.getDelegate().V(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(dg2Var.getMessageObject(), z3, dg2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(dg2Var.getMessageObject(), z3, dg2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        gga ggaVar = this.s;
        if (!ggaVar.z && z && ggaVar.B.c <= 0.0f) {
            ggaVar.A = SystemClock.elapsedRealtime();
        }
        ggaVar.z = z;
        dg2 dg2Var = ggaVar.n;
        if (dg2Var != null) {
            dg2Var.invalidate();
        }
        io ioVar = this.l;
        if (!z2) {
            ioVar.g(this.k, true);
        } else if (ioVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        dg2 dg2Var2 = this.r;
        if (dg2Var2 != null) {
            dg2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        dg2 dg2Var;
        if (this.i != z && (dg2Var = this.r) != null) {
            dg2Var.invalidate();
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
            ((jf2) this).Y.a.W2 = true;
        }
        this.z = z;
        vi9 vi9Var = this.p;
        vi9 vi9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    vi9Var2.I(0);
                    vi9Var.I(0);
                    vi9Var.start();
                }
            } else if (z3) {
                this.y = true;
                vi9Var.I(0);
                vi9Var2.I(0);
                vi9Var2.start();
            }
        } else {
            this.y = z;
            vi9Var2.stop();
            vi9Var.stop();
            vi9Var2.I(0);
            vi9Var.I(0);
        }
        dg2 dg2Var = this.r;
        if (dg2Var != null) {
            dg2Var.invalidate();
        }
    }
}
