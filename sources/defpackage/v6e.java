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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public abstract class v6e {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static ff1 X;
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
    public final go j;
    public boolean k;
    public final go l;
    public int m;
    public final qj9 n;
    public int o;
    public final qj9 p;
    public e4a q;
    public final wf2 r;
    public final yga s;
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
    public final fg4 C = new fg4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public v6e(wf2 wf2Var, yga ygaVar) {
        boolean z = false;
        this.r = wf2Var;
        this.s = ygaVar;
        Rect rect = new Rect(0, 0, an.M(30.0f), an.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(an.M(8.0f), an.M(8.0f));
        qj9 qj9Var = new qj9(2131624314, an.M(26.0f), an.M(26.0f));
        this.p = qj9Var;
        qj9Var.I(0);
        qj9Var.setCallback(wf2Var);
        qj9Var.O(19, new Runnable(this) {
            public final v6e b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                v6e v6eVar = this.b;
                switch (b) {
                    case 0:
                        v6eVar.p.stop();
                        qj9 qj9Var2 = v6eVar.n;
                        qj9Var2.stop();
                        v6eVar.z = true;
                        v6eVar.y = true;
                        qj9Var2.I(0);
                        return;
                    default:
                        v6eVar.n.stop();
                        qj9 qj9Var3 = v6eVar.p;
                        qj9Var3.stop();
                        v6eVar.z = false;
                        v6eVar.y = false;
                        qj9Var3.I(0);
                        return;
                }
            }
        });
        qj9Var.F(true);
        qj9 qj9Var2 = new qj9(2131624313, an.M(26.0f), an.M(26.0f));
        this.n = qj9Var2;
        qj9Var2.I(0);
        qj9Var2.setCallback(wf2Var);
        qj9Var2.N(wf2Var);
        qj9Var2.O(19, new Runnable(this) {
            public final v6e b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                v6e v6eVar = this.b;
                switch (b) {
                    case 0:
                        v6eVar.p.stop();
                        qj9 qj9Var22 = v6eVar.n;
                        qj9Var22.stop();
                        v6eVar.z = true;
                        v6eVar.y = true;
                        qj9Var22.I(0);
                        return;
                    default:
                        v6eVar.n.stop();
                        qj9 qj9Var3 = v6eVar.p;
                        qj9Var3.stop();
                        v6eVar.z = false;
                        v6eVar.y = false;
                        qj9Var3.I(0);
                        return;
                }
            }
        });
        qj9Var2.F(true);
        this.y = false;
        this.z = false;
        if (wf2Var.getMessageObject() != null && mfe.h(wf2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        d93 d93Var = d93.h;
        this.l = new go(250L, wf2Var, d93Var);
        this.j = new go(250L, wf2Var, d93Var);
    }

    public static boolean A(vh7 vh7Var) {
        if (vh7Var != null) {
            int i = vh7Var.K1;
            if (vh7Var.k == null || l(vh7Var) || F(vh7Var) || !TextUtils.isEmpty(vh7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            kq7 w1 = kq7.w1(i);
            if (!mfe.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(vh7 vh7Var) {
        Integer valueOf = Integer.valueOf(v(vh7Var));
        vh7 vh7Var2 = (vh7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (vh7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        vh7[] vh7VarArr = {vh7Var2, vh7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = vh7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (a41.a) {
            mk4.b("local transcription of msg_id=" + vh7Var.i1() + " stopped");
        }
        e38.f(vh7Var2.K1).k(e38.C1, vh7Var2);
    }

    public static void C(vh7 vh7Var, pf2 pf2Var) {
        int i = vh7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(vh7Var));
        R.put(valueOf, vh7Var);
        U.put(valueOf, vh7Var);
        hk4.I(i);
        File P2 = hk4.P(vh7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(vh7Var, P2.getAbsolutePath());
            return;
        }
        String t = hk4.t(null, vh7Var.I0());
        e38 f = e38.f(i);
        s6e s6eVar = new s6e(t, f, vh7Var, pf2Var);
        f.a(s6eVar, e38.a2);
        f.a(s6eVar, e38.b2);
        V.put(valueOf, new rud(f, s6eVar, (byte) 12));
        hk4.I(i).a0(vh7Var.I0(), vh7Var, 3, 0);
    }

    public static void D(vh7 vh7Var, String str) {
        boolean z;
        int i = vh7Var.K1;
        long E0 = vh7.E0(vh7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final t63 w0 = DictationAsr.w0(tt3.g(E0));
        if (a41.a) {
            mk4.b("local transcription of msg_id=" + vh7Var.i1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(vh7Var));
        ws3 y = DictationAsr.y(i, E0, vh7Var);
        HashMap hashMap = V;
        t6e t6eVar = new t6e(valueOf, vh7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        ys3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                ys3 ys3Var = k0[i2];
                if (DictationAsr.N(ys3Var) && DictationAsr.V(ys3Var)) {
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
        if (w0 != null && !DictationAsr.S((ys3) w0.b) && DictationAsr.N((ys3) w0.b)) {
            DictationAsr.O0((ys3) w0.b, false, new zs3() {
                @Override
                public final void a(boolean z2) {
                    t63 t63Var = t63.this;
                    ys3[] ys3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new ns3(t63Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new yn7(str, zArr, t6eVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new jp1(zArr, (byte) 2));
    }

    public static void E(final vh7 vh7Var, boolean z, final pf2 pf2Var) {
        String str;
        if (vh7Var != null && vh7Var.k != null && vh7Var.B4()) {
            final int i = vh7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer q1 = kq7.w1(i).q1(vh7Var.k.peer_id);
            final long m = dm3.m(q1);
            TLRPC.Message message = vh7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                message.voiceTranscriptionExpanded = true;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(vh7Var))) {
                    u(vh7Var);
                    vh7Var.k.voiceTranscriptionOpen = true;
                    at7.b0(i).i2(m, i2, vh7Var.k);
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            vh7 vh7Var2 = vh7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    e38 f = e38.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, vh7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    e38.f(i4).k(118, vh7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(vh7Var)) {
                    t63 w0 = DictationAsr.w0(tt3.g(vh7.E0(vh7Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((ys3) w0.b)) {
                            str = w0.o();
                        } else {
                            C(vh7Var, pf2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(vh7Var, str);
                    return;
                } else if (m(vh7Var)) {
                    r(vh7Var);
                    return;
                } else {
                    if (a41.a) {
                        mk4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    at7.b0(i).i2(m, i2, vh7Var.k);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = q1;
                    tLMethod.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(vh7Var));
                    R.put(valueOf, vh7Var);
                    T.remove(valueOf);
                    if (!mfe.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = v6e.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (a41.a) {
                                    mk4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            pf2 pf2Var2 = pf2Var;
                            vh7 vh7Var2 = vh7Var;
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
                                    kq7 w1 = kq7.w1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != w1.O3) {
                                        w1.O3 = i6;
                                        w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                                    }
                                    kq7 w12 = kq7.w1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != w12.N3) {
                                        w12.N3 = i7;
                                        w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                                        an.h3(new sl7(w12, (byte) 9));
                                    }
                                    an.h3(new rud(pf2Var2, tL_messages_transcribedAudio, (byte) 11));
                                }
                                HashMap hashMap = v6e.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    v6e.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), vh7Var2);
                                vh7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                kq7 w13 = kq7.w1(i5);
                                if (w13.O3 != 0) {
                                    w13.O3 = 0;
                                    w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                                }
                                kq7 w14 = kq7.w1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != w14.N3) {
                                    w14.N3 = intValue;
                                    w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                                    an.h3(new sl7(w14, (byte) 9));
                                }
                                an.h3(new uud(vh7Var2, pf2Var2, i5, (byte) 3));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            v6e.u(vh7Var2);
                            TLRPC.Message message2 = vh7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (a41.a) {
                                mk4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            at7 b0 = at7.b0(i5);
                            b0.a.b(new k10(b0, i4, m, vh7Var2.k, str5, (byte) 6));
                            if (z2) {
                                an.i3(new o6e(vh7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(vh7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(vh7Var)));
            }
            TLRPC.Message message2 = vh7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            at7.b0(i).i2(m, i2, vh7Var.k);
            an.h3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    vh7 vh7Var2 = vh7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            e38 f = e38.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, vh7Var2, null, null, bool, bool);
                            return;
                        default:
                            e38.f(i4).k(118, vh7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(vh7 vh7Var) {
        if (vh7Var != null) {
            int i = vh7Var.K1;
            if ((vh7.d5(vh7Var.k) || vh7Var.s4()) && ((m(vh7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && vh7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = x0h.a(f, 0.0f, 1.0f);
        float a2 = x0h.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            an.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            an.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            an.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            an.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(an.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = x0h.a(f, 0.0f, 1.0f);
            float a2 = x0h.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(an.Y1(a, i, i3), an.Y1(a, i2, i4));
            path.lineTo(an.Y1(a2, i, i3), an.Y1(a2, i2, i4));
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

    public static boolean e(vh7 vh7Var) {
        if (vh7Var != null) {
            int i = vh7Var.K1;
            if (vh7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                kq7 w1 = kq7.w1(i);
                if (!l(vh7Var)) {
                    if (w1.M3 > 0 && vh7Var.P0() <= w1.r4.g2.f()) {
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

    public static void f(vh7 vh7Var) {
        if (k(vh7Var)) {
            int i = vh7Var.K1;
            Integer valueOf = Integer.valueOf(v(vh7Var));
            TLRPC.Message message = vh7Var.k;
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
            at7 b0 = at7.b0(i);
            b0.a.b(new k10(b0, vh7Var.i1(), vh7.E0(vh7Var.k), message, (Object) null, (byte) 6));
            if (a41.a) {
                mk4.b("server transcription of msg_id=" + vh7Var.i1() + " pending while on-device now: transcribing on the device");
            }
            t63 w0 = DictationAsr.w0(tt3.g(vh7.E0(vh7Var.k)));
            int i2 = e38.C1;
            if (w0 != null && !DictationAsr.m0((ys3) w0.b)) {
                C(vh7Var, null);
                e38.f(i).k(i2, vh7Var);
                return;
            }
            e38.f(i).k(i2, vh7Var, null, null, Boolean.FALSE, null);
        } else if (!n(vh7Var)) {
        } else {
            E(vh7Var, false, null);
        }
    }

    public static boolean h(vh7 vh7Var, long j, String str) {
        vh7 vh7Var2;
        vh7 vh7Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                vh7Var2 = (vh7) Q.remove(Long.valueOf(j));
            } else {
                vh7Var2 = null;
            }
            if (vh7Var == null) {
                vh7Var3 = vh7Var2;
            } else {
                vh7Var3 = vh7Var;
            }
            if (vh7Var3 != null && vh7Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(vh7Var3)));
                }
                TLRPC.Message message = vh7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                at7 b0 = at7.b0(vh7Var3.K1);
                b0.a.b(new k10(b0, vh7Var3.i1(), vh7.E0(vh7Var3.k), vh7Var3.k, str, (byte) 6));
                an.h3(new o6e(vh7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        kq7 w1 = kq7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3) {
            return w1.O3;
        }
        return w1.M3;
    }

    public static boolean k(vh7 vh7Var) {
        if (vh7Var != null && vh7Var.k != null && F(vh7Var) && !m(vh7Var)) {
            TLRPC.Message message = vh7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(vh7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(vh7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(vh7 vh7Var) {
        if (vh7Var != null && vh7Var.k != null) {
            kq7 w1 = kq7.w1(vh7Var.K1);
            TLRPC.Chat O0 = w1.O0(Long.valueOf(vh7Var.y0()));
            if (yg2.n0(O0) && O0.level >= w1.r4.q2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(vh7 vh7Var) {
        if (vh7Var != null && dm3.B(vh7.E0(vh7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(vh7 vh7Var) {
        TLRPC.Message message;
        if (vh7Var != null && (message = vh7Var.k) != null && ((vh7.d5(message) || vh7Var.s4()) && vh7Var.B4())) {
            TLRPC.Message message2 = vh7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(vh7Var) && ((mfe.h(vh7Var.K1).p() || e(vh7Var)) && !o(vh7Var))) {
                return true;
            }
        }
        if (k(vh7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(vh7 vh7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(vh7Var) && !R.containsKey(Integer.valueOf(v(vh7Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && vh7Var != null && (message = vh7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(vh7 vh7Var) {
        if (vh7Var.s4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(vh7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        ff1 ff1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (ff1Var = X) != null) {
            ff1Var.e();
            X = null;
        }
    }

    public static void r(vh7 vh7Var) {
        q(Integer.valueOf(v(vh7Var)));
        U.remove(Integer.valueOf(v(vh7Var)));
        V.remove(Integer.valueOf(v(vh7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(vh7Var)));
        }
        if (a41.a) {
            mk4.b("local transcription of msg_id=" + vh7Var.i1() + " failed");
        }
        e38.f(vh7Var.K1).k(e38.C1, vh7Var);
    }

    public static void s(vh7 vh7Var, String str) {
        r(vh7Var);
        if (a41.a) {
            mk4.b("local transcription of msg_id=" + vh7Var.i1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new z7b(str));
        }
    }

    public static void u(vh7 vh7Var) {
        if (vh7Var != null && !p(vh7Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(vh7Var)));
        }
    }

    public static int v(vh7 vh7Var) {
        if (vh7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(vh7Var.K1), Long.valueOf(vh7.E0(vh7Var.k)), Integer.valueOf(vh7Var.i1()));
    }

    public static void z(vh7 vh7Var, boolean z) {
        TLRPC.Message message = vh7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            at7.b0(vh7Var.K1).i2(vh7.E0(vh7Var.k), vh7Var.i1(), vh7Var.k);
            if (z) {
                an.h3(new rv1(vh7Var, (byte) 4));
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
        Paint h2;
        Rect rect = this.u;
        this.v.set(rect.left - an.M(8.0f), rect.top - an.M(8.0f), an.M(8.0f) + rect.right, an.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = an.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f5 = this.F;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            wf2 wf2Var = ((cf2) this).Y.a;
            wf2Var.Q3();
            if (wf2Var.W5.d6()) {
                h2 = wf2Var.e2(1.0f, 1);
            } else {
                h2 = wf2Var.h2("paintChatTimeBackground");
            }
            int alpha = h2.getAlpha();
            h2.setAlpha((int) (alpha * f6));
            canvas.drawRect(rect, h2);
            h2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        e4a e4aVar = this.q;
        if (e4aVar != null) {
            e4aVar.setBounds(rect);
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
                fg4 fg4Var = this.C;
                fArr[1] = (fg4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (fg4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            this.g.setStrokeWidth(an.M(1.5f));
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
        canvas.translate(an.M(-13.0f) + rect.centerX(), an.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, an.M(26.0f), an.M(26.0f), 255, 31);
        if (this.y) {
            qj9 qj9Var = this.n;
            qj9Var.setAlpha((int) (this.m * f));
            qj9Var.draw(canvas);
        } else {
            qj9 qj9Var2 = this.p;
            qj9Var2.setAlpha((int) (this.o * f));
            qj9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float e = this.j.e(z);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(an.M(18.0f), an.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = an.P;
            rectF2.set(0.0f, -an.M(0.4f), an.M(6.666f), an.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, an.M(2.0f), an.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, an.M(3.33f), an.M(6.666f), an.M(8.33f));
            canvas.drawRoundRect(rectF2, an.M(1.33f), an.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - an.p) > 0.1f) {
                this.M = an.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(an.M(1.66f), an.M(3.33f));
                this.N.lineTo(an.M(1.66f), an.M(2.0f));
                rectF2.set(an.M(1.66f), an.M(0.33f), an.M(4.99f), an.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, c);
                this.N.lineTo(an.M(5.0f), an.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(an.M(f3));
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
        wf2 wf2Var = this.r;
        if (wf2Var != null) {
            this.w = false;
            vh7 messageObject = wf2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                e4a e4aVar = this.q;
                if (e4aVar != null) {
                    e4aVar.setState(StateSet.NOTHING);
                    wf2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                at7.b0(i).i2(vh7.E0(messageObject.k), messageObject.i1(), messageObject.k);
                e38 f = e38.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(e38.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(wf2Var.getMessageObject()) || F(wf2Var.getMessageObject())) && wf2Var.getMessageObject().B4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            e4a e4aVar2 = this.q;
            if (e4aVar2 != null) {
                e4aVar2.setState(StateSet.NOTHING);
                wf2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(wf2Var.getMessageObject()) && !F(wf2Var.getMessageObject()) && (wf2Var.getMessageObject() == null || wf2Var.getMessageObject().k == null || TextUtils.isEmpty(wf2Var.getMessageObject().k.voiceTranscription))) {
                        if (wf2Var.getDelegate() != null) {
                            if (kq7.w1(wf2Var.g6).M3 > 0) {
                                wf2Var.getDelegate().Z(3);
                                return;
                            } else {
                                wf2Var.getDelegate().Z(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(wf2Var.getMessageObject(), z3, wf2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(wf2Var.getMessageObject(), z3, wf2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        yga ygaVar = this.s;
        if (!ygaVar.z && z && ygaVar.B.c <= 0.0f) {
            ygaVar.A = SystemClock.elapsedRealtime();
        }
        ygaVar.z = z;
        wf2 wf2Var = ygaVar.n;
        if (wf2Var != null) {
            wf2Var.invalidate();
        }
        go goVar = this.l;
        if (!z2) {
            goVar.g(this.k, true);
        } else if (goVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        wf2 wf2Var2 = this.r;
        if (wf2Var2 != null) {
            wf2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        wf2 wf2Var;
        if (this.i != z && (wf2Var = this.r) != null) {
            wf2Var.invalidate();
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
            ((cf2) this).Y.a.W2 = true;
        }
        this.z = z;
        qj9 qj9Var = this.p;
        qj9 qj9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    qj9Var2.I(0);
                    qj9Var.I(0);
                    qj9Var.start();
                }
            } else if (z3) {
                this.y = true;
                qj9Var.I(0);
                qj9Var2.I(0);
                qj9Var2.start();
            }
        } else {
            this.y = z;
            qj9Var2.stop();
            qj9Var.stop();
            qj9Var2.I(0);
            qj9Var.I(0);
        }
        wf2 wf2Var = this.r;
        if (wf2Var != null) {
            wf2Var.invalidate();
        }
    }
}
