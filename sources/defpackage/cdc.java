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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public abstract class cdc {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static ud1 W;
    private Path C;
    private Path D;
    public int E;
    public int F;
    public float G;
    public float H;
    public Paint I;
    public Paint J;
    public Paint K;
    public float L;
    private Path M;
    public float[] N;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final gn j;
    public boolean k;
    public final gn l;
    public int m;
    public final eb9 n;
    public int o;
    public final eb9 p;
    public xv9 q;
    public final yd2 r;
    public final w7a s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] O = {16842910, 16842919};
    public static final Set S = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap T = new HashMap();
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public final vb4 B = new vb4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public cdc(yd2 yd2Var, w7a w7aVar) {
        boolean z = false;
        this.r = yd2Var;
        this.s = w7aVar;
        Rect rect = new Rect(0, 0, bm.M(30.0f), bm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(bm.M(8.0f), bm.M(8.0f));
        eb9 eb9Var = new eb9(2131624300, bm.M(26.0f), bm.M(26.0f));
        this.p = eb9Var;
        eb9Var.I(0);
        eb9Var.setCallback(yd2Var);
        eb9Var.O(19, new Runnable(this) {
            public final cdc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cdc cdcVar = this.b;
                switch (b) {
                    case 0:
                        cdcVar.p.stop();
                        eb9 eb9Var2 = cdcVar.n;
                        eb9Var2.stop();
                        cdcVar.z = true;
                        cdcVar.y = true;
                        eb9Var2.I(0);
                        return;
                    default:
                        cdcVar.n.stop();
                        eb9 eb9Var3 = cdcVar.p;
                        eb9Var3.stop();
                        cdcVar.z = false;
                        cdcVar.y = false;
                        eb9Var3.I(0);
                        return;
                }
            }
        });
        eb9Var.F(true);
        eb9 eb9Var2 = new eb9(2131624299, bm.M(26.0f), bm.M(26.0f));
        this.n = eb9Var2;
        eb9Var2.I(0);
        eb9Var2.setCallback(yd2Var);
        eb9Var2.N(yd2Var);
        eb9Var2.O(19, new Runnable(this) {
            public final cdc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cdc cdcVar = this.b;
                switch (b) {
                    case 0:
                        cdcVar.p.stop();
                        eb9 eb9Var22 = cdcVar.n;
                        eb9Var22.stop();
                        cdcVar.z = true;
                        cdcVar.y = true;
                        eb9Var22.I(0);
                        return;
                    default:
                        cdcVar.n.stop();
                        eb9 eb9Var3 = cdcVar.p;
                        eb9Var3.stop();
                        cdcVar.z = false;
                        cdcVar.y = false;
                        eb9Var3.I(0);
                        return;
                }
            }
        });
        eb9Var2.F(true);
        this.y = false;
        this.z = false;
        if (yd2Var.getMessageObject() != null && glc.h(yd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        f73 f73Var = f73.h;
        this.l = new gn(250L, yd2Var, f73Var);
        this.j = new gn(250L, yd2Var, f73Var);
    }

    public static boolean A(bb7 bb7Var) {
        if (bb7Var != null) {
            int i = bb7Var.K1;
            if (bb7Var.k == null || l(bb7Var) || F(bb7Var) || !TextUtils.isEmpty(bb7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            mj7 s1 = mj7.s1(i);
            if (!glc.h(i).p() && s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3 && s1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(bb7 bb7Var) {
        Integer valueOf = Integer.valueOf(v(bb7Var));
        bb7 bb7Var2 = (bb7) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (bb7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        bb7[] bb7VarArr = {bb7Var2, bb7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = bb7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (o21.a) {
            cg4.b("local transcription of msg_id=" + bb7Var.f1() + " stopped");
        }
        sv7.f(bb7Var2.K1).k(sv7.C1, bb7Var2);
    }

    public static void C(bb7 bb7Var, sd2 sd2Var) {
        int i = bb7Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(bb7Var));
        Q.put(valueOf, bb7Var);
        T.put(valueOf, bb7Var);
        xf4.H(i);
        File O2 = xf4.O(bb7Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(bb7Var, O2.getAbsolutePath());
            return;
        }
        String s = xf4.s(null, bb7Var.F0());
        sv7 f = sv7.f(i);
        zcc zccVar = new zcc(s, f, bb7Var, sd2Var);
        f.a(zccVar, sv7.a2);
        f.a(zccVar, sv7.b2);
        U.put(valueOf, new apb(f, zccVar, (byte) 19));
        xf4.H(i).Z(bb7Var.F0(), bb7Var, 3, 0);
    }

    public static void D(bb7 bb7Var, String str) {
        boolean z;
        int i = bb7Var.K1;
        long B0 = bb7.B0(bb7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final lp3 l0 = DictationAsr.l0(fq3.g(B0));
        if (o21.a) {
            cg4.b("local transcription of msg_id=" + bb7Var.f1() + " with " + l0);
        }
        Integer valueOf = Integer.valueOf(v(bb7Var));
        HashMap hashMap = U;
        adc adcVar = new adc(valueOf, bb7Var, i, B0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        jp3[] a0 = DictationAsr.a0();
        int length = a0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                jp3 jp3Var = a0[i2];
                if (DictationAsr.D(jp3Var) && DictationAsr.L(jp3Var)) {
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
        if (l0 != null && !DictationAsr.I((jp3) l0.b) && DictationAsr.D((jp3) l0.b)) {
            DictationAsr.C0((jp3) l0.b, false, new kp3() {
                @Override
                public final void a(boolean z2) {
                    lp3 lp3Var = lp3.this;
                    jp3[] jp3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new zo3(lp3Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new kp1(str, zArr, adcVar, l0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new wn1(zArr, (byte) 1));
    }

    public static void E(final bb7 bb7Var, boolean z, final sd2 sd2Var) {
        String str;
        if (bb7Var != null && bb7Var.k != null && bb7Var.r4()) {
            final int i = bb7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = mj7.s1(i).m1(bb7Var.k.peer_id);
            final long m = si3.m(m1);
            TLRPC.Message message = bb7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(bb7Var))) {
                    u(bb7Var);
                    TLRPC.Message message2 = bb7Var.k;
                    message2.voiceTranscriptionOpen = true;
                    message2.voiceTranscriptionExpanded = true;
                    am7.a0(i).h2(m, i2, bb7Var.k);
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            bb7 bb7Var2 = bb7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    sv7 f = sv7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, bb7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    sv7.f(i4).k(118, bb7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(bb7Var)) {
                    lp3 l0 = DictationAsr.l0(fq3.g(bb7.B0(bb7Var.k)));
                    if (l0 != null) {
                        if (DictationAsr.c0((jp3) l0.b)) {
                            str = l0.s();
                        } else {
                            C(bb7Var, sd2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(bb7Var, str);
                    return;
                } else if (m(bb7Var)) {
                    r(bb7Var);
                    return;
                } else {
                    if (o21.a) {
                        cg4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(bb7Var));
                    Q.put(valueOf, bb7Var);
                    S.remove(valueOf);
                    if (!glc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            String str2;
                            boolean z2;
                            long j;
                            String str3;
                            boolean remove = cdc.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (o21.a) {
                                    cg4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            sd2 sd2Var2 = sd2Var;
                            bb7 bb7Var2 = bb7Var;
                            String str4 = "";
                            if (z3) {
                                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                                String str5 = tL_messages_transcribedAudio.text;
                                long j2 = tL_messages_transcribedAudio.transcription_id;
                                boolean z4 = tL_messages_transcribedAudio.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str5)) {
                                    if (z4) {
                                        str4 = null;
                                    }
                                } else {
                                    str4 = str5;
                                }
                                if ((tL_messages_transcribedAudio.flags & 2) != 0) {
                                    mj7 s1 = mj7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.L3) {
                                        s1.L3 = i6;
                                        s1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.L3).apply();
                                    }
                                    mj7 s12 = mj7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.K3) {
                                        s12.K3 = i7;
                                        s12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.K3).apply();
                                        bm.f3(new ye7(s12, (byte) 8));
                                    }
                                    bm.f3(new apb(sd2Var2, tL_messages_transcribedAudio, (byte) 18));
                                }
                                HashMap hashMap = cdc.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    cdc.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), bb7Var2);
                                bb7Var2.k.voiceTranscriptionId = j2;
                                str2 = str4;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error == null || (str3 = tL_error.text) == null || !str3.startsWith("FLOOD_WAIT_")) {
                                str2 = "";
                                z2 = true;
                                j = 0;
                            } else {
                                mj7 s13 = mj7.s1(i5);
                                if (s13.L3 != 0) {
                                    s13.L3 = 0;
                                    s13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.L3).apply();
                                }
                                mj7 s14 = mj7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.K3) {
                                    s14.K3 = intValue;
                                    s14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.K3).apply();
                                    bm.f3(new ye7(s14, (byte) 8));
                                }
                                bm.f3(new m2c(bb7Var2, sd2Var2, i5, (byte) 2));
                                return;
                            }
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            cdc.u(bb7Var2);
                            TLRPC.Message message3 = bb7Var2.k;
                            message3.voiceTranscriptionOpen = true;
                            message3.voiceTranscriptionFinal = z2;
                            message3.voiceTranscriptionLocal = false;
                            message3.voiceTranscriptionWords = null;
                            if (o21.a) {
                                cg4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str2);
                            }
                            am7 a0 = am7.a0(i5);
                            a0.a.b(new g00(a0, i4, m, bb7Var2.k, str2, (byte) 6));
                            if (z2) {
                                bm.g3(new vcc(bb7Var2, j, str2, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(bb7Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(bb7Var)));
            }
            TLRPC.Message message3 = bb7Var.k;
            message3.voiceTranscriptionOpen = false;
            if (bb7.A2(message3)) {
                bb7Var.k.voiceTranscriptionExpanded = true;
            }
            am7.a0(i).h2(m, i2, bb7Var.k);
            bm.f3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    bb7 bb7Var2 = bb7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            sv7 f = sv7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, bb7Var2, null, null, bool, bool);
                            return;
                        default:
                            sv7.f(i4).k(118, bb7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(bb7 bb7Var) {
        if (bb7Var != null) {
            int i = bb7Var.K1;
            if ((bb7.T4(bb7Var.k) || bb7Var.i4()) && ((m(bb7Var) || DictationAsr.J(i)) && DictationAsr.K(i) && bb7Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = o4f.a(f, 0.0f, 1.0f);
        float a2 = o4f.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            bm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            bm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            bm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            bm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(bm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = o4f.a(f, 0.0f, 1.0f);
            float a2 = o4f.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(bm.X1(a, i, i3), bm.X1(a, i2, i4));
            path.lineTo(bm.X1(a2, i, i3), bm.X1(a2, i2, i4));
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

    public static boolean e(bb7 bb7Var) {
        if (bb7Var != null) {
            int i = bb7Var.K1;
            if (bb7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                mj7 s1 = mj7.s1(i);
                if (!l(bb7Var)) {
                    if (s1.J3 > 0 && bb7Var.M0() <= s1.n4.Y1.f()) {
                        if (s1.K3 == 0 || connectionsManager.getCurrentTime() > s1.K3 || s1.L3 > 0) {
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

    public static void f(bb7 bb7Var) {
        if (k(bb7Var)) {
            int i = bb7Var.K1;
            Integer valueOf = Integer.valueOf(v(bb7Var));
            TLRPC.Message message = bb7Var.k;
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.remove(valueOf) != null) {
                S.add(valueOf);
            }
            HashMap hashMap2 = P;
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
            am7 a0 = am7.a0(i);
            a0.a.b(new g00(a0, bb7Var.f1(), bb7.B0(bb7Var.k), message, (Object) null, (byte) 6));
            if (o21.a) {
                cg4.b("server transcription of msg_id=" + bb7Var.f1() + " pending while on-device now: transcribing on the device");
            }
            lp3 l0 = DictationAsr.l0(fq3.g(bb7.B0(bb7Var.k)));
            int i2 = sv7.C1;
            if (l0 != null && !DictationAsr.c0((jp3) l0.b)) {
                C(bb7Var, null);
                sv7.f(i).k(i2, bb7Var);
                return;
            }
            sv7.f(i).k(i2, bb7Var, null, null, Boolean.FALSE, null);
        } else if (!n(bb7Var)) {
        } else {
            E(bb7Var, false, null);
        }
    }

    public static boolean h(bb7 bb7Var, long j, String str) {
        bb7 bb7Var2;
        bb7 bb7Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                bb7Var2 = (bb7) P.remove(Long.valueOf(j));
            } else {
                bb7Var2 = null;
            }
            if (bb7Var == null) {
                bb7Var3 = bb7Var2;
            } else {
                bb7Var3 = bb7Var;
            }
            if (bb7Var3 != null && bb7Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(bb7Var3)));
                }
                TLRPC.Message message = bb7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                am7 a0 = am7.a0(bb7Var3.K1);
                a0.a.b(new g00(a0, bb7Var3.f1(), bb7.B0(bb7Var3.k), bb7Var3.k, str, (byte) 6));
                bm.f3(new vcc(bb7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        mj7 s1 = mj7.s1(i);
        if (s1.J3 <= 0) {
            return 0;
        }
        if (s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3) {
            return s1.L3;
        }
        return s1.J3;
    }

    public static boolean k(bb7 bb7Var) {
        if (bb7Var != null && bb7Var.k != null && F(bb7Var) && !m(bb7Var)) {
            TLRPC.Message message = bb7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(bb7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(bb7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(bb7 bb7Var) {
        if (bb7Var != null && bb7Var.k != null) {
            mj7 s1 = mj7.s1(bb7Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(bb7Var.x0()));
            if (bf2.n0(M0) && M0.level >= s1.n4.i2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(bb7 bb7Var) {
        if (bb7Var != null && si3.B(bb7.B0(bb7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(bb7 bb7Var) {
        TLRPC.Message message;
        if (bb7Var != null && (message = bb7Var.k) != null && ((bb7.T4(message) || bb7Var.i4()) && bb7Var.r4())) {
            TLRPC.Message message2 = bb7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(bb7Var) && ((glc.h(bb7Var.K1).p() || e(bb7Var)) && !o(bb7Var))) {
                return true;
            }
        }
        if (k(bb7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(bb7 bb7Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(bb7Var) && !Q.containsKey(Integer.valueOf(v(bb7Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && bb7Var != null && (message = bb7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(bb7 bb7Var) {
        if (bb7Var.i4()) {
            ArrayList arrayList = R;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(bb7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        ud1 ud1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (ud1Var = W) != null) {
            ud1Var.e();
            W = null;
        }
    }

    public static void r(bb7 bb7Var) {
        q(Integer.valueOf(v(bb7Var)));
        T.remove(Integer.valueOf(v(bb7Var)));
        U.remove(Integer.valueOf(v(bb7Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(bb7Var)));
        }
        if (o21.a) {
            cg4.b("local transcription of msg_id=" + bb7Var.f1() + " failed");
        }
        sv7.f(bb7Var.K1).k(sv7.C1, bb7Var);
    }

    public static void s(bb7 bb7Var, String str) {
        r(bb7Var);
        if (o21.a) {
            cg4.b("local transcription of msg_id=" + bb7Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new mya(str));
        }
    }

    public static void u(bb7 bb7Var) {
        if (bb7Var != null && !p(bb7Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(bb7Var)));
        }
    }

    public static int v(bb7 bb7Var) {
        if (bb7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(bb7Var.K1), Long.valueOf(bb7.B0(bb7Var.k)), Integer.valueOf(bb7Var.f1()));
    }

    public static void z(bb7 bb7Var, boolean z) {
        TLRPC.Message message = bb7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            am7.a0(bb7Var.K1).h2(bb7.B0(bb7Var.k), bb7Var.f1(), bb7Var.k);
            if (z) {
                bm.f3(new iu1(bb7Var, (byte) 4));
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
        Paint c2;
        Rect rect = this.u;
        this.v.set(rect.left - bm.M(8.0f), rect.top - bm.M(8.0f), bm.M(8.0f) + rect.right, bm.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = bm.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            yd2 yd2Var = ((gd2) this).X.a;
            yd2Var.E3();
            if (yd2Var.T5.T5()) {
                c2 = yd2Var.Z1(1.0f, 1);
            } else {
                c2 = yd2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            canvas.drawRect(rect, c2);
            c2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        xv9 xv9Var = this.q;
        if (xv9Var != null) {
            xv9Var.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        if (this.k) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        char c3 = 0;
        float e = this.l.e(false, f2);
        if (e > 0.0f) {
            long elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - this.t)) * 0.75f;
            float[] fArr2 = this.N;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.N = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f8 = ((float) (1520 * j)) / 5400.0f;
            fArr2[0] = f8 - 20.0f;
            fArr2[1] = f8;
            int i2 = 0;
            while (true) {
                fArr = this.N;
                if (i2 >= 4) {
                    break;
                }
                char c4 = c3;
                vb4 vb4Var = this.B;
                fArr[1] = (vb4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (vb4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
                i2++;
                f7 = f7;
                c3 = c4;
            }
            f3 = f7;
            c = c3;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * e, fArr[1] - fArr[c]);
            float f9 = fArr[c];
            float f10 = (f3 - e) * max;
            if (this.k) {
                f4 = 0.0f;
            } else {
                f4 = f3;
            }
            float f11 = (f10 * f4) + f9;
            float f12 = (max * e) + f11;
            float f13 = f11 % 360.0f;
            float f14 = f12 % 360.0f;
            if (f13 < 0.0f) {
                f13 += 360.0f;
            }
            float f15 = f13;
            if (f14 < 0.0f) {
                f14 += 360.0f;
            }
            float f16 = f14;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.E, i3, f15, f16, 0.0f, this.G);
            b(this.h, rect.right, rect.top, this.F, 1, f15, f16, this.G, this.H);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.E;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f17 = this.H;
            d(path5, i4, i7, i4, i8, f15, f16, f17, 180.0f - f17);
            b(this.h, rect.right, rect.bottom, this.F, 2, f15, f16, 180.0f - this.H, 180.0f - this.G);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.E;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f18 = this.G;
            d(path6, i11, i12, i13, i12, f15, f16, 180.0f - f18, f18 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.F, 3, f15, f16, this.G + 180.0f, this.H + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.E;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f19 = this.H;
            d(path7, i14, i17, i14, i18, f15, f16, f19 + 180.0f, 360.0f - f19);
            b(this.h, rect.left, rect.top, this.F, 4, f15, f16, 360.0f - this.H, 360.0f - this.G);
            d(this.h, rect.left + this.E, rect.top, rect.centerX(), rect.top, f15, f16, 360.0f - this.G, 360.0f);
            this.g.setStrokeWidth(bm.M(1.5f));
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
        canvas.translate(bm.M(-13.0f) + rect.centerX(), bm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, bm.M(26.0f), bm.M(26.0f), 255, 31);
        if (this.y) {
            eb9 eb9Var = this.n;
            eb9Var.setAlpha((int) (this.m * f));
            eb9Var.draw(canvas);
        } else {
            eb9 eb9Var2 = this.p;
            eb9Var2.setAlpha((int) (this.o * f));
            eb9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(bm.M(18.0f), bm.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, -bm.M(0.4f), bm.M(6.666f), bm.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, bm.M(3.33f), bm.M(6.666f), bm.M(8.33f));
            canvas.drawRoundRect(rectF2, bm.M(1.33f), bm.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - bm.p) > 0.1f) {
                this.L = bm.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(bm.M(1.66f), bm.M(3.33f));
                this.M.lineTo(bm.M(1.66f), bm.M(2.0f));
                rectF2.set(bm.M(1.66f), bm.M(0.33f), bm.M(4.99f), bm.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(bm.M(5.0f), bm.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(bm.M(f3));
            this.K.setColor(this.c);
            this.K.setAlpha(i19);
            canvas.drawPath(this.M, this.K);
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
        yd2 yd2Var = this.r;
        if (yd2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(yd2Var.getMessageObject()) || F(yd2Var.getMessageObject())) && yd2Var.getMessageObject().r4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            xv9 xv9Var = this.q;
            if (xv9Var != null) {
                xv9Var.setState(StateSet.NOTHING);
                yd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(yd2Var.getMessageObject()) && !F(yd2Var.getMessageObject()) && (yd2Var.getMessageObject() == null || yd2Var.getMessageObject().k == null || TextUtils.isEmpty(yd2Var.getMessageObject().k.voiceTranscription))) {
                        if (yd2Var.getDelegate() != null) {
                            if (mj7.s1(yd2Var.d6).J3 > 0) {
                                yd2Var.getDelegate().e0(3);
                                return;
                            } else {
                                yd2Var.getDelegate().e0(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(yd2Var.getMessageObject(), z3, yd2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(yd2Var.getMessageObject(), z3, yd2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        w7a w7aVar = this.s;
        if (!w7aVar.z && z && w7aVar.B.c <= 0.0f) {
            w7aVar.A = SystemClock.elapsedRealtime();
        }
        w7aVar.z = z;
        yd2 yd2Var = w7aVar.n;
        if (yd2Var != null) {
            yd2Var.invalidate();
        }
        gn gnVar = this.l;
        if (!z2) {
            gnVar.f(this.k, true);
        } else if (gnVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        yd2 yd2Var2 = this.r;
        if (yd2Var2 != null) {
            yd2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        yd2 yd2Var;
        if (this.i != z && (yd2Var = this.r) != null) {
            yd2Var.invalidate();
        }
        this.i = z;
        if (!z2) {
            this.j.f(z, true);
        }
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((gd2) this).X.a.T2 = true;
        }
        this.z = z;
        eb9 eb9Var = this.p;
        eb9 eb9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    eb9Var2.I(0);
                    eb9Var.I(0);
                    eb9Var.start();
                }
            } else if (z3) {
                this.y = true;
                eb9Var.I(0);
                eb9Var2.I(0);
                eb9Var2.start();
            }
        } else {
            this.y = z;
            eb9Var2.stop();
            eb9Var.stop();
            eb9Var2.I(0);
            eb9Var.I(0);
        }
        yd2 yd2Var = this.r;
        if (yd2Var != null) {
            yd2Var.invalidate();
        }
    }
}
