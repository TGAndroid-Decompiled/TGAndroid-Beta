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
import java.io.Serializable;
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
public abstract class nlc {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static le1 W;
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
    public final hn j;
    public boolean k;
    public final hn l;
    public int m;
    public final bi9 n;
    public int o;
    public final bi9 p;
    public w2a q;
    public final bf2 r;
    public final qfa s;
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
    public final if4 B = new if4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public nlc(bf2 bf2Var, qfa qfaVar) {
        boolean z = false;
        this.r = bf2Var;
        this.s = qfaVar;
        Rect rect = new Rect(0, 0, cm.M(30.0f), cm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(cm.M(8.0f), cm.M(8.0f));
        bi9 bi9Var = new bi9(2131624313, cm.M(26.0f), cm.M(26.0f));
        this.p = bi9Var;
        bi9Var.I(0);
        bi9Var.setCallback(bf2Var);
        bi9Var.O(19, new Runnable(this) {
            public final nlc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nlc nlcVar = this.b;
                switch (b) {
                    case 0:
                        nlcVar.p.stop();
                        bi9 bi9Var2 = nlcVar.n;
                        bi9Var2.stop();
                        nlcVar.z = true;
                        nlcVar.y = true;
                        bi9Var2.I(0);
                        return;
                    default:
                        nlcVar.n.stop();
                        bi9 bi9Var3 = nlcVar.p;
                        bi9Var3.stop();
                        nlcVar.z = false;
                        nlcVar.y = false;
                        bi9Var3.I(0);
                        return;
                }
            }
        });
        bi9Var.F(true);
        bi9 bi9Var2 = new bi9(2131624312, cm.M(26.0f), cm.M(26.0f));
        this.n = bi9Var2;
        bi9Var2.I(0);
        bi9Var2.setCallback(bf2Var);
        bi9Var2.N(bf2Var);
        bi9Var2.O(19, new Runnable(this) {
            public final nlc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nlc nlcVar = this.b;
                switch (b) {
                    case 0:
                        nlcVar.p.stop();
                        bi9 bi9Var22 = nlcVar.n;
                        bi9Var22.stop();
                        nlcVar.z = true;
                        nlcVar.y = true;
                        bi9Var22.I(0);
                        return;
                    default:
                        nlcVar.n.stop();
                        bi9 bi9Var3 = nlcVar.p;
                        bi9Var3.stop();
                        nlcVar.z = false;
                        nlcVar.y = false;
                        bi9Var3.I(0);
                        return;
                }
            }
        });
        bi9Var2.F(true);
        this.y = false;
        this.z = false;
        if (bf2Var.getMessageObject() != null && ztc.h(bf2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        i83 i83Var = i83.h;
        this.l = new hn(250L, bf2Var, i83Var);
        this.j = new hn(250L, bf2Var, i83Var);
    }

    public static boolean A(ug7 ug7Var) {
        if (ug7Var != null) {
            int i = ug7Var.K1;
            if (ug7Var.k == null || l(ug7Var) || F(ug7Var) || !TextUtils.isEmpty(ug7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ep7 s1 = ep7.s1(i);
            if (!ztc.h(i).p() && s1.N3 != 0 && connectionsManager.getCurrentTime() <= s1.N3 && s1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(ug7 ug7Var) {
        Integer valueOf = Integer.valueOf(v(ug7Var));
        ug7 ug7Var2 = (ug7) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (ug7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        ug7[] ug7VarArr = {ug7Var2, ug7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = ug7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (g31.a) {
            pj4.b("local transcription of msg_id=" + ug7Var.f1() + " stopped");
        }
        v18.f(ug7Var2.K1).k(v18.C1, ug7Var2);
    }

    public static void C(ug7 ug7Var, ve2 ve2Var) {
        int i = ug7Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(ug7Var));
        Q.put(valueOf, ug7Var);
        T.put(valueOf, ug7Var);
        kj4.H(i);
        File O2 = kj4.O(ug7Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(ug7Var, O2.getAbsolutePath());
            return;
        }
        String s = kj4.s(null, ug7Var.F0());
        v18 f = v18.f(i);
        klc klcVar = new klc(s, f, ug7Var, ve2Var);
        f.a(klcVar, v18.a2);
        f.a(klcVar, v18.b2);
        U.put(valueOf, new nic(f, klcVar, (byte) 4));
        kj4.H(i).Z(ug7Var.F0(), ug7Var, 3, 0);
    }

    public static void D(ug7 ug7Var, String str) {
        boolean z;
        int i = ug7Var.K1;
        long B0 = ug7.B0(ug7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final re3 l0 = DictationAsr.l0(ts3.g(B0));
        if (g31.a) {
            pj4.b("local transcription of msg_id=" + ug7Var.f1() + " with " + l0);
        }
        Integer valueOf = Integer.valueOf(v(ug7Var));
        HashMap hashMap = U;
        llc llcVar = new llc(valueOf, ug7Var, i, B0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        yr3[] a0 = DictationAsr.a0();
        int length = a0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                yr3 yr3Var = a0[i2];
                if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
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
        if (l0 != null && !DictationAsr.I((yr3) l0.b) && DictationAsr.D((yr3) l0.b)) {
            DictationAsr.C0((yr3) l0.b, false, new zr3() {
                @Override
                public final void a(boolean z2) {
                    re3 re3Var = re3.this;
                    yr3[] yr3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new or3(re3Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new eq1((Serializable) str, zArr, (Object) llcVar, (Object) l0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new ro1(zArr, (byte) 2));
    }

    public static void E(final ug7 ug7Var, boolean z, final ve2 ve2Var) {
        String str;
        if (ug7Var != null && ug7Var.k != null && ug7Var.u4()) {
            final int i = ug7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = ep7.s1(i).m1(ug7Var.k.peer_id);
            final long m = gl3.m(m1);
            TLRPC.Message message = ug7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(ug7Var))) {
                    u(ug7Var);
                    TLRPC.Message message2 = ug7Var.k;
                    message2.voiceTranscriptionOpen = true;
                    message2.voiceTranscriptionExpanded = true;
                    sr7.a0(i).h2(m, i2, ug7Var.k);
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            ug7 ug7Var2 = ug7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    v18 f = v18.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, ug7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    v18.f(i4).k(118, ug7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(ug7Var)) {
                    re3 l0 = DictationAsr.l0(ts3.g(ug7.B0(ug7Var.k)));
                    if (l0 != null) {
                        if (DictationAsr.c0((yr3) l0.b)) {
                            str = l0.q();
                        } else {
                            C(ug7Var, ve2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(ug7Var, str);
                    return;
                } else if (m(ug7Var)) {
                    r(ug7Var);
                    return;
                } else {
                    if (g31.a) {
                        pj4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(ug7Var));
                    Q.put(valueOf, ug7Var);
                    S.remove(valueOf);
                    if (!ztc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            String str2;
                            boolean z2;
                            long j;
                            String str3;
                            boolean remove = nlc.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (g31.a) {
                                    pj4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            ve2 ve2Var2 = ve2Var;
                            ug7 ug7Var2 = ug7Var;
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
                                    ep7 s1 = ep7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.O3) {
                                        s1.O3 = i6;
                                        s1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.O3).apply();
                                    }
                                    ep7 s12 = ep7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.N3) {
                                        s12.N3 = i7;
                                        s12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.N3).apply();
                                        cm.f3(new qk7(s12, (byte) 8));
                                    }
                                    cm.f3(new nic(ve2Var2, tL_messages_transcribedAudio, (byte) 3));
                                }
                                HashMap hashMap = nlc.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    nlc.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), ug7Var2);
                                ug7Var2.k.voiceTranscriptionId = j2;
                                str2 = str4;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error == null || (str3 = tL_error.text) == null || !str3.startsWith("FLOOD_WAIT_")) {
                                str2 = "";
                                z2 = true;
                                j = 0;
                            } else {
                                ep7 s13 = ep7.s1(i5);
                                if (s13.O3 != 0) {
                                    s13.O3 = 0;
                                    s13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.O3).apply();
                                }
                                ep7 s14 = ep7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.N3) {
                                    s14.N3 = intValue;
                                    s14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.N3).apply();
                                    cm.f3(new qk7(s14, (byte) 8));
                                }
                                cm.f3(new xac(ug7Var2, ve2Var2, i5, (byte) 2));
                                return;
                            }
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            nlc.u(ug7Var2);
                            TLRPC.Message message3 = ug7Var2.k;
                            message3.voiceTranscriptionOpen = true;
                            message3.voiceTranscriptionFinal = z2;
                            message3.voiceTranscriptionLocal = false;
                            message3.voiceTranscriptionWords = null;
                            if (g31.a) {
                                pj4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str2);
                            }
                            sr7 a0 = sr7.a0(i5);
                            a0.a.b(new m00(a0, i4, m, ug7Var2.k, str2, (byte) 6));
                            if (z2) {
                                cm.g3(new glc(ug7Var2, j, str2, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(ug7Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(ug7Var)));
            }
            TLRPC.Message message3 = ug7Var.k;
            message3.voiceTranscriptionOpen = false;
            if (ug7.D2(message3)) {
                ug7Var.k.voiceTranscriptionExpanded = true;
            }
            sr7.a0(i).h2(m, i2, ug7Var.k);
            cm.f3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    ug7 ug7Var2 = ug7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            v18 f = v18.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, ug7Var2, null, null, bool, bool);
                            return;
                        default:
                            v18.f(i4).k(118, ug7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(ug7 ug7Var) {
        if (ug7Var != null) {
            int i = ug7Var.K1;
            if ((ug7.W4(ug7Var.k) || ug7Var.l4()) && ((m(ug7Var) || DictationAsr.J(i)) && DictationAsr.K(i) && ug7Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = dff.a(f, 0.0f, 1.0f);
        float a2 = dff.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            cm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            cm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            cm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            cm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(cm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = dff.a(f, 0.0f, 1.0f);
            float a2 = dff.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(cm.X1(a, i, i3), cm.X1(a, i2, i4));
            path.lineTo(cm.X1(a2, i, i3), cm.X1(a2, i2, i4));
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

    public static boolean e(ug7 ug7Var) {
        if (ug7Var != null) {
            int i = ug7Var.K1;
            if (ug7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                ep7 s1 = ep7.s1(i);
                if (!l(ug7Var)) {
                    if (s1.M3 > 0 && ug7Var.M0() <= s1.q4.Z1.f()) {
                        if (s1.N3 == 0 || connectionsManager.getCurrentTime() > s1.N3 || s1.O3 > 0) {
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

    public static void f(ug7 ug7Var) {
        if (k(ug7Var)) {
            int i = ug7Var.K1;
            Integer valueOf = Integer.valueOf(v(ug7Var));
            TLRPC.Message message = ug7Var.k;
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
            sr7 a0 = sr7.a0(i);
            a0.a.b(new m00(a0, ug7Var.f1(), ug7.B0(ug7Var.k), message, (Object) null, (byte) 6));
            if (g31.a) {
                pj4.b("server transcription of msg_id=" + ug7Var.f1() + " pending while on-device now: transcribing on the device");
            }
            re3 l0 = DictationAsr.l0(ts3.g(ug7.B0(ug7Var.k)));
            int i2 = v18.C1;
            if (l0 != null && !DictationAsr.c0((yr3) l0.b)) {
                C(ug7Var, null);
                v18.f(i).k(i2, ug7Var);
                return;
            }
            v18.f(i).k(i2, ug7Var, null, null, Boolean.FALSE, null);
        } else if (!n(ug7Var)) {
        } else {
            E(ug7Var, false, null);
        }
    }

    public static boolean h(ug7 ug7Var, long j, String str) {
        ug7 ug7Var2;
        ug7 ug7Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                ug7Var2 = (ug7) P.remove(Long.valueOf(j));
            } else {
                ug7Var2 = null;
            }
            if (ug7Var == null) {
                ug7Var3 = ug7Var2;
            } else {
                ug7Var3 = ug7Var;
            }
            if (ug7Var3 != null && ug7Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(ug7Var3)));
                }
                TLRPC.Message message = ug7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                sr7 a0 = sr7.a0(ug7Var3.K1);
                a0.a.b(new m00(a0, ug7Var3.f1(), ug7.B0(ug7Var3.k), ug7Var3.k, str, (byte) 6));
                cm.f3(new glc(ug7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ep7 s1 = ep7.s1(i);
        if (s1.M3 <= 0) {
            return 0;
        }
        if (s1.N3 != 0 && connectionsManager.getCurrentTime() <= s1.N3) {
            return s1.O3;
        }
        return s1.M3;
    }

    public static boolean k(ug7 ug7Var) {
        if (ug7Var != null && ug7Var.k != null && F(ug7Var) && !m(ug7Var)) {
            TLRPC.Message message = ug7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(ug7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(ug7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(ug7 ug7Var) {
        if (ug7Var != null && ug7Var.k != null) {
            ep7 s1 = ep7.s1(ug7Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(ug7Var.x0()));
            if (dg2.n0(M0) && M0.level >= s1.q4.j2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(ug7 ug7Var) {
        if (ug7Var != null && gl3.B(ug7.B0(ug7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(ug7 ug7Var) {
        TLRPC.Message message;
        if (ug7Var != null && (message = ug7Var.k) != null && ((ug7.W4(message) || ug7Var.l4()) && ug7Var.u4())) {
            TLRPC.Message message2 = ug7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(ug7Var) && ((ztc.h(ug7Var.K1).p() || e(ug7Var)) && !o(ug7Var))) {
                return true;
            }
        }
        if (k(ug7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(ug7 ug7Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(ug7Var) && !Q.containsKey(Integer.valueOf(v(ug7Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && ug7Var != null && (message = ug7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(ug7 ug7Var) {
        if (ug7Var.l4()) {
            ArrayList arrayList = R;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(ug7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        le1 le1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (le1Var = W) != null) {
            le1Var.e();
            W = null;
        }
    }

    public static void r(ug7 ug7Var) {
        q(Integer.valueOf(v(ug7Var)));
        T.remove(Integer.valueOf(v(ug7Var)));
        U.remove(Integer.valueOf(v(ug7Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(ug7Var)));
        }
        if (g31.a) {
            pj4.b("local transcription of msg_id=" + ug7Var.f1() + " failed");
        }
        v18.f(ug7Var.K1).k(v18.C1, ug7Var);
    }

    public static void s(ug7 ug7Var, String str) {
        r(ug7Var);
        if (g31.a) {
            pj4.b("local transcription of msg_id=" + ug7Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new k6b(str));
        }
    }

    public static void u(ug7 ug7Var) {
        if (ug7Var != null && !p(ug7Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(ug7Var)));
        }
    }

    public static int v(ug7 ug7Var) {
        if (ug7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(ug7Var.K1), Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(ug7Var.f1()));
    }

    public static void z(ug7 ug7Var, boolean z) {
        TLRPC.Message message = ug7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            sr7.a0(ug7Var.K1).h2(ug7.B0(ug7Var.k), ug7Var.f1(), ug7Var.k);
            if (z) {
                cm.f3(new av1(ug7Var, (byte) 4));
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
        Paint d2;
        Rect rect = this.u;
        this.v.set(rect.left - cm.M(8.0f), rect.top - cm.M(8.0f), cm.M(8.0f) + rect.right, cm.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = cm.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            bf2 bf2Var = ((je2) this).X.a;
            bf2Var.G3();
            if (bf2Var.W5.W5()) {
                d2 = bf2Var.a2(1.0f, 1);
            } else {
                d2 = bf2Var.d2("paintChatTimeBackground");
            }
            int alpha = d2.getAlpha();
            d2.setAlpha((int) (alpha * f6));
            canvas.drawRect(rect, d2);
            d2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        w2a w2aVar = this.q;
        if (w2aVar != null) {
            w2aVar.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        if (this.k) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        char c2 = 0;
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
                char c3 = c2;
                if4 if4Var = this.B;
                fArr[1] = (if4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c3] = (if4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            this.g.setStrokeWidth(cm.M(1.5f));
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
        canvas.translate(cm.M(-13.0f) + rect.centerX(), cm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, cm.M(26.0f), cm.M(26.0f), 255, 31);
        if (this.y) {
            bi9 bi9Var = this.n;
            bi9Var.setAlpha((int) (this.m * f));
            bi9Var.draw(canvas);
        } else {
            bi9 bi9Var2 = this.p;
            bi9Var2.setAlpha((int) (this.o * f));
            bi9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(cm.M(18.0f), cm.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, -cm.M(0.4f), cm.M(6.666f), cm.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, cm.M(2.0f), cm.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, cm.M(3.33f), cm.M(6.666f), cm.M(8.33f));
            canvas.drawRoundRect(rectF2, cm.M(1.33f), cm.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - cm.p) > 0.1f) {
                this.L = cm.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(cm.M(1.66f), cm.M(3.33f));
                this.M.lineTo(cm.M(1.66f), cm.M(2.0f));
                rectF2.set(cm.M(1.66f), cm.M(0.33f), cm.M(4.99f), cm.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(cm.M(5.0f), cm.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(cm.M(f3));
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
        bf2 bf2Var = this.r;
        if (bf2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(bf2Var.getMessageObject()) || F(bf2Var.getMessageObject())) && bf2Var.getMessageObject().u4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            w2a w2aVar = this.q;
            if (w2aVar != null) {
                w2aVar.setState(StateSet.NOTHING);
                bf2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(bf2Var.getMessageObject()) && !F(bf2Var.getMessageObject()) && (bf2Var.getMessageObject() == null || bf2Var.getMessageObject().k == null || TextUtils.isEmpty(bf2Var.getMessageObject().k.voiceTranscription))) {
                        if (bf2Var.getDelegate() != null) {
                            if (ep7.s1(bf2Var.g6).M3 > 0) {
                                bf2Var.getDelegate().Y(3);
                                return;
                            } else {
                                bf2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(bf2Var.getMessageObject(), z3, bf2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(bf2Var.getMessageObject(), z3, bf2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        qfa qfaVar = this.s;
        if (!qfaVar.z && z && qfaVar.B.c <= 0.0f) {
            qfaVar.A = SystemClock.elapsedRealtime();
        }
        qfaVar.z = z;
        bf2 bf2Var = qfaVar.n;
        if (bf2Var != null) {
            bf2Var.invalidate();
        }
        hn hnVar = this.l;
        if (!z2) {
            hnVar.f(this.k, true);
        } else if (hnVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        bf2 bf2Var2 = this.r;
        if (bf2Var2 != null) {
            bf2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        bf2 bf2Var;
        if (this.i != z && (bf2Var = this.r) != null) {
            bf2Var.invalidate();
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
            ((je2) this).X.a.W2 = true;
        }
        this.z = z;
        bi9 bi9Var = this.p;
        bi9 bi9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    bi9Var2.I(0);
                    bi9Var.I(0);
                    bi9Var.start();
                }
            } else if (z3) {
                this.y = true;
                bi9Var.I(0);
                bi9Var2.I(0);
                bi9Var2.start();
            }
        } else {
            this.y = z;
            bi9Var2.stop();
            bi9Var.stop();
            bi9Var2.I(0);
            bi9Var.I(0);
        }
        bf2 bf2Var = this.r;
        if (bf2Var != null) {
            bf2Var.invalidate();
        }
    }
}
