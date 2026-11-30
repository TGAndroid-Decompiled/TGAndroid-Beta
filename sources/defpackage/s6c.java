package defpackage;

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
public abstract class s6c {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static jc1 W;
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
    public final mm j;
    public boolean k;
    public final mm l;
    public int m;
    public final p59 n;
    public int o;
    public final p59 p;
    public hf0 q;
    public final fc2 r;
    public final p2a s;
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
    public final i94 B = new i94();
    public long t = SystemClock.elapsedRealtime();

    public s6c(fc2 fc2Var, p2a p2aVar) {
        boolean z = false;
        this.r = fc2Var;
        this.s = p2aVar;
        Rect rect = new Rect(0, 0, hl.M(30.0f), hl.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(hl.M(8.0f), hl.M(8.0f));
        p59 p59Var = new p59(2131624299, hl.M(26.0f), hl.M(26.0f));
        this.p = p59Var;
        p59Var.H(0);
        p59Var.setCallback(fc2Var);
        p59Var.N(19, new Runnable(this) {
            public final s6c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                s6c s6cVar = this.b;
                switch (b) {
                    case 0:
                        s6cVar.p.stop();
                        p59 p59Var2 = s6cVar.n;
                        p59Var2.stop();
                        s6cVar.z = true;
                        s6cVar.y = true;
                        p59Var2.H(0);
                        return;
                    default:
                        s6cVar.n.stop();
                        p59 p59Var3 = s6cVar.p;
                        p59Var3.stop();
                        s6cVar.z = false;
                        s6cVar.y = false;
                        p59Var3.H(0);
                        return;
                }
            }
        });
        p59Var.E(true);
        p59 p59Var2 = new p59(2131624298, hl.M(26.0f), hl.M(26.0f));
        this.n = p59Var2;
        p59Var2.H(0);
        p59Var2.setCallback(fc2Var);
        p59Var2.M(fc2Var);
        p59Var2.N(19, new Runnable(this) {
            public final s6c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                s6c s6cVar = this.b;
                switch (b) {
                    case 0:
                        s6cVar.p.stop();
                        p59 p59Var22 = s6cVar.n;
                        p59Var22.stop();
                        s6cVar.z = true;
                        s6cVar.y = true;
                        p59Var22.H(0);
                        return;
                    default:
                        s6cVar.n.stop();
                        p59 p59Var3 = s6cVar.p;
                        p59Var3.stop();
                        s6cVar.z = false;
                        s6cVar.y = false;
                        p59Var3.H(0);
                        return;
                }
            }
        });
        p59Var2.E(true);
        this.y = false;
        this.z = false;
        if (fc2Var.getMessageObject() != null && wec.h(fc2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        v43 v43Var = v43.h;
        this.l = new mm(250L, fc2Var, v43Var);
        this.j = new mm(250L, fc2Var, v43Var);
    }

    public static boolean A(a77 a77Var) {
        if (a77Var != null) {
            int i = a77Var.K1;
            if (a77Var.k == null || l(a77Var) || F(a77Var) || !TextUtils.isEmpty(a77Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ef7 s1 = ef7.s1(i);
            if (!wec.h(i).p() && s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3 && s1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(a77 a77Var) {
        Integer valueOf = Integer.valueOf(v(a77Var));
        a77 a77Var2 = (a77) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (a77Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        a77[] a77VarArr = {a77Var2, a77Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = a77VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (g11.a) {
            ed4.b("local transcription of msg_id=" + a77Var.e1() + " stopped");
        }
        lq7.f(a77Var2.K1).k(lq7.A1, a77Var2);
    }

    public static void C(a77 a77Var, zb2 zb2Var) {
        int i = a77Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(a77Var));
        Q.put(valueOf, a77Var);
        T.put(valueOf, a77Var);
        zc4.H(i);
        File N = zc4.N(a77Var.k, false, true);
        if (N != null && N.exists()) {
            D(a77Var, N.getAbsolutePath());
            return;
        }
        String s = zc4.s(null, a77Var.F0());
        lq7 f = lq7.f(i);
        p6c p6cVar = new p6c(s, f, a77Var, zb2Var);
        f.a(p6cVar, lq7.Y1);
        f.a(p6cVar, lq7.Z1);
        U.put(valueOf, new pcb(f, p6cVar, (byte) 26));
        zc4.H(i).Y(a77Var.F0(), a77Var, 3, 0);
    }

    public static void D(a77 a77Var, String str) {
        int i = a77Var.K1;
        long B0 = a77.B0(a77Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        cn3 Y = DictationAsr.Y(vn3.d(B0));
        if (g11.a) {
            ed4.b("local transcription of msg_id=" + a77Var.e1() + " with " + Y);
        }
        Integer valueOf = Integer.valueOf(v(a77Var));
        HashMap hashMap = U;
        q6c q6cVar = new q6c(valueOf, a77Var, i, B0, elapsedRealtime);
        boolean[] zArr = {false};
        DictationLid.a(a.b);
        new Thread(new co1(str, zArr, q6cVar, Y, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new qm1(zArr, (byte) 2));
    }

    public static void E(final a77 a77Var, boolean z, final zb2 zb2Var) {
        if (a77Var != null && a77Var.k != null && a77Var.p4()) {
            final int i = a77Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = ef7.s1(i).m1(a77Var.k.peer_id);
            final long m = ig3.m(m1);
            TLRPC.Message message = a77Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(a77Var))) {
                    u(a77Var);
                    a77Var.k.voiceTranscriptionOpen = true;
                    uh7 a0 = uh7.a0(i);
                    a0.a.c(new aa7(a0, i2, m, a77Var.k, (byte) 11));
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            a77 a77Var2 = a77Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    lq7 f = lq7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(116, a77Var2, null, null, bool, bool);
                                    return;
                                default:
                                    lq7.f(i4).k(116, a77Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(a77Var)) {
                    cn3 Y = DictationAsr.Y(vn3.d(a77.B0(a77Var.k)));
                    if (Y != null && !DictationAsr.Q((an3) Y.b)) {
                        C(a77Var, zb2Var);
                        return;
                    } else {
                        s(a77Var);
                        return;
                    }
                } else if (m(a77Var)) {
                    r(a77Var);
                    return;
                } else {
                    if (g11.a) {
                        ed4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(a77Var));
                    Q.put(valueOf, a77Var);
                    S.remove(valueOf);
                    if (!wec.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str;
                            boolean remove = s6c.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (g11.a) {
                                    ed4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            zb2 zb2Var2 = zb2Var;
                            a77 a77Var2 = a77Var;
                            String str2 = "";
                            if (z3) {
                                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                                String str3 = tL_messages_transcribedAudio.text;
                                long j2 = tL_messages_transcribedAudio.transcription_id;
                                boolean z4 = tL_messages_transcribedAudio.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str3)) {
                                    if (z4) {
                                        str2 = null;
                                    }
                                } else {
                                    str2 = str3;
                                }
                                if ((tL_messages_transcribedAudio.flags & 2) != 0) {
                                    ef7 s1 = ef7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.J3) {
                                        s1.J3 = i6;
                                        s1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s1.J3).apply();
                                    }
                                    ef7 s12 = ef7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.I3) {
                                        s12.I3 = i7;
                                        s12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s12.I3).apply();
                                        hl.d3(new ua7(s12, (byte) 8));
                                    }
                                    hl.d3(new pcb(zb2Var2, tL_messages_transcribedAudio, (byte) 25));
                                }
                                HashMap hashMap = s6c.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    s6c.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), a77Var2);
                                a77Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                                ef7 s13 = ef7.s1(i5);
                                if (s13.J3 != 0) {
                                    s13.J3 = 0;
                                    s13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s13.J3).apply();
                                }
                                ef7 s14 = ef7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.I3) {
                                    s14.I3 = intValue;
                                    s14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s14.I3).apply();
                                    hl.d3(new ua7(s14, (byte) 8));
                                }
                                hl.d3(new o69(a77Var2, zb2Var2, i5, (byte) 28));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str4 = str2;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            s6c.u(a77Var2);
                            TLRPC.Message message2 = a77Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (g11.a) {
                                ed4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str4);
                            }
                            uh7 a02 = uh7.a0(i5);
                            a02.a.c(new vy(a02, i4, m, a77Var2.k, str4, (byte) 6));
                            if (z2) {
                                hl.e3(new l6c(a77Var2, j, str4, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(a77Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(a77Var)));
            }
            a77Var.k.voiceTranscriptionOpen = false;
            uh7 a02 = uh7.a0(i);
            a02.a.c(new aa7(a02, i2, m, a77Var.k, (byte) 11));
            hl.d3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    a77 a77Var2 = a77Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            lq7 f = lq7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(116, a77Var2, null, null, bool, bool);
                            return;
                        default:
                            lq7.f(i4).k(116, a77Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(a77 a77Var) {
        if (a77Var != null) {
            int i = a77Var.K1;
            if ((a77.Q4(a77Var.k) || a77Var.g4()) && ((m(a77Var) || DictationAsr.C(i)) && DictationAsr.x(i) && do3.h() && a77Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = xxe.a(f, 0.0f, 1.0f);
        float a2 = xxe.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            hl.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            hl.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            hl.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            hl.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(hl.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = xxe.a(f, 0.0f, 1.0f);
            float a2 = xxe.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(hl.V1(a, i, i3), hl.V1(a, i2, i4));
            path.lineTo(hl.V1(a2, i, i3), hl.V1(a2, i2, i4));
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

    public static boolean e(a77 a77Var) {
        if (a77Var != null) {
            int i = a77Var.K1;
            if (a77Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                ef7 s1 = ef7.s1(i);
                if (!l(a77Var)) {
                    if (s1.H3 > 0 && a77Var.L0() <= s1.l4.Y1.f()) {
                        if (s1.I3 == 0 || connectionsManager.getCurrentTime() > s1.I3 || s1.J3 > 0) {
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

    public static void f(a77 a77Var) {
        if (k(a77Var)) {
            int i = a77Var.K1;
            Integer valueOf = Integer.valueOf(v(a77Var));
            TLRPC.Message message = a77Var.k;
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
            uh7 a0 = uh7.a0(i);
            a0.a.c(new vy(a0, a77Var.e1(), a77.B0(a77Var.k), message, (Object) null, (byte) 6));
            if (g11.a) {
                ed4.b("server transcription of msg_id=" + a77Var.e1() + " pending while on-device now: transcribing on the device");
            }
            cn3 Y = DictationAsr.Y(vn3.d(a77.B0(a77Var.k)));
            int i2 = lq7.A1;
            if (Y != null && !DictationAsr.Q((an3) Y.b)) {
                C(a77Var, null);
                lq7.f(i).k(i2, a77Var);
                return;
            }
            lq7.f(i).k(i2, a77Var, null, null, Boolean.FALSE, null);
        } else if (!n(a77Var)) {
        } else {
            E(a77Var, false, null);
        }
    }

    public static boolean h(a77 a77Var, long j, String str) {
        a77 a77Var2;
        a77 a77Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                a77Var2 = (a77) P.remove(Long.valueOf(j));
            } else {
                a77Var2 = null;
            }
            if (a77Var == null) {
                a77Var3 = a77Var2;
            } else {
                a77Var3 = a77Var;
            }
            if (a77Var3 != null && a77Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(a77Var3)));
                }
                TLRPC.Message message = a77Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                uh7 a0 = uh7.a0(a77Var3.K1);
                a0.a.c(new vy(a0, a77Var3.e1(), a77.B0(a77Var3.k), a77Var3.k, str, (byte) 6));
                hl.d3(new l6c(a77Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ef7 s1 = ef7.s1(i);
        if (s1.H3 <= 0) {
            return 0;
        }
        if (s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3) {
            return s1.J3;
        }
        return s1.H3;
    }

    public static boolean k(a77 a77Var) {
        if (a77Var != null && a77Var.k != null && F(a77Var) && !m(a77Var)) {
            TLRPC.Message message = a77Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(a77Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(a77Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(a77 a77Var) {
        if (a77Var != null && a77Var.k != null) {
            ef7 s1 = ef7.s1(a77Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(a77Var.x0()));
            if (gd2.n0(M0) && M0.level >= s1.l4.i2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(a77 a77Var) {
        if (a77Var != null && ig3.B(a77.B0(a77Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(a77 a77Var) {
        TLRPC.Message message;
        if (a77Var != null && (message = a77Var.k) != null && ((a77.Q4(message) || a77Var.g4()) && a77Var.p4())) {
            TLRPC.Message message2 = a77Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(a77Var) && ((wec.h(a77Var.K1).p() || e(a77Var)) && !o(a77Var))) {
                return true;
            }
        }
        if (k(a77Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(a77 a77Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(a77Var) && !Q.containsKey(Integer.valueOf(v(a77Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && a77Var != null && (message = a77Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(a77 a77Var) {
        if (R != null) {
            if (!a77Var.g4() || R.contains(Integer.valueOf(v(a77Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void q(Integer num) {
        jc1 jc1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (jc1Var = W) != null) {
            jc1Var.e();
            W = null;
        }
    }

    public static void r(a77 a77Var) {
        q(Integer.valueOf(v(a77Var)));
        T.remove(Integer.valueOf(v(a77Var)));
        U.remove(Integer.valueOf(v(a77Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(a77Var)));
        }
        if (g11.a) {
            ed4.b("local transcription of msg_id=" + a77Var.e1() + " failed");
        }
        lq7.f(a77Var.K1).k(lq7.A1, a77Var);
    }

    public static void s(a77 a77Var) {
        r(a77Var);
        if (g11.a) {
            ed4.b("local transcription of msg_id=" + a77Var.e1() + ": no model and no auto-download, opening speech settings");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new qsa());
        }
    }

    public static void u(a77 a77Var) {
        if (a77Var != null && !p(a77Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(a77Var)));
        }
    }

    public static int v(a77 a77Var) {
        if (a77Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(a77Var.K1), Long.valueOf(a77.B0(a77Var.k)), Integer.valueOf(a77Var.e1()));
    }

    public static void z(a77 a77Var, boolean z) {
        TLRPC.Message message = a77Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            uh7 a0 = uh7.a0(a77Var.K1);
            long B0 = a77.B0(a77Var.k);
            a0.a.c(new aa7(a0, a77Var.e1(), B0, a77Var.k, (byte) 11));
            if (z) {
                hl.d3(new et1(a77Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        float f2;
        char c;
        float f3;
        boolean z;
        float[] fArr;
        float f4;
        int i;
        Paint c2;
        Rect rect = this.u;
        this.v.set(rect.left - hl.M(8.0f), rect.top - hl.M(8.0f), hl.M(8.0f) + rect.right, hl.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = hl.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        if (f6 > 0.0f) {
            fc2 fc2Var = ((ob2) this).X.a;
            if (fc2Var.Q5.O5()) {
                c2 = fc2Var.c2("paintChatActionBackground");
            } else {
                c2 = fc2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            fc2Var.z();
            canvas.drawRect(rect, c2);
            if (c2 == fc2Var.c2("paintChatActionBackground") && fc2Var.i2()) {
                int alpha2 = xrb.h2.getAlpha();
                xrb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, xrb.h2);
                xrb.h2.setAlpha(alpha2);
            }
            c2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        hf0 hf0Var = this.q;
        if (hf0Var != null) {
            hf0Var.setBounds(rect);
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
            float f7 = ((float) (1520 * j)) / 5400.0f;
            fArr2[0] = f7 - 20.0f;
            fArr2[1] = f7;
            int i2 = 0;
            while (true) {
                fArr = this.N;
                if (i2 >= 4) {
                    break;
                }
                char c4 = c3;
                i94 i94Var = this.B;
                fArr[1] = (i94Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (i94Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
                i2++;
                c3 = c4;
            }
            c = c3;
            f3 = 1.0f;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * e, fArr[1] - fArr[c]);
            float f8 = fArr[c];
            float f9 = (1.0f - e) * max;
            if (this.k) {
                f4 = 0.0f;
            } else {
                f4 = 1.0f;
            }
            float f10 = (f9 * f4) + f8;
            float f11 = (max * e) + f10;
            float f12 = f10 % 360.0f;
            float f13 = f11 % 360.0f;
            if (f12 < 0.0f) {
                f12 += 360.0f;
            }
            float f14 = f12;
            if (f13 < 0.0f) {
                f13 += 360.0f;
            }
            float f15 = f13;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.E, i3, f14, f15, 0.0f, this.G);
            b(this.h, rect.right, rect.top, this.F, 1, f14, f15, this.G, this.H);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.E;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f16 = this.H;
            d(path5, i4, i7, i4, i8, f14, f15, f16, 180.0f - f16);
            b(this.h, rect.right, rect.bottom, this.F, 2, f14, f15, 180.0f - this.H, 180.0f - this.G);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.E;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f17 = this.G;
            d(path6, i11, i12, i13, i12, f14, f15, 180.0f - f17, f17 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.F, 3, f14, f15, this.G + 180.0f, this.H + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.E;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f18 = this.H;
            d(path7, i14, i17, i14, i18, f14, f15, f18 + 180.0f, 360.0f - f18);
            b(this.h, rect.left, rect.top, this.F, 4, f14, f15, 360.0f - this.H, 360.0f - this.G);
            d(this.h, rect.left + this.E, rect.top, rect.centerX(), rect.top, f14, f15, 360.0f - this.G, 360.0f);
            this.g.setStrokeWidth(hl.M(1.5f));
            int alpha4 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha4 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha4);
            this.r.invalidate();
        } else {
            c = 0;
            f3 = 1.0f;
        }
        canvas.save();
        canvas.translate(hl.M(-13.0f) + rect.centerX(), hl.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, hl.M(26.0f), hl.M(26.0f), 255, 31);
        if (this.y) {
            p59 p59Var = this.n;
            p59Var.setAlpha((int) (this.m * f));
            p59Var.draw(canvas);
        } else {
            p59 p59Var2 = this.p;
            p59Var2.setAlpha((int) (this.o * f));
            p59Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(hl.M(18.0f), hl.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, -hl.M(0.4f), hl.M(6.666f), hl.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, hl.M(2.0f), hl.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, hl.M(3.33f), hl.M(6.666f), hl.M(8.33f));
            canvas.drawRoundRect(rectF2, hl.M(1.33f), hl.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - hl.p) > 0.1f) {
                this.L = hl.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(hl.M(1.66f), hl.M(3.33f));
                this.M.lineTo(hl.M(1.66f), hl.M(2.0f));
                rectF2.set(hl.M(1.66f), hl.M(0.33f), hl.M(4.99f), hl.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(hl.M(5.0f), hl.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(hl.M(f3));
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
        fc2 fc2Var = this.r;
        if (fc2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(fc2Var.getMessageObject()) || F(fc2Var.getMessageObject())) && fc2Var.getMessageObject().p4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            hf0 hf0Var = this.q;
            if (hf0Var != null) {
                hf0Var.setState(StateSet.NOTHING);
                fc2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(fc2Var.getMessageObject()) && !F(fc2Var.getMessageObject()) && (fc2Var.getMessageObject() == null || fc2Var.getMessageObject().k == null || TextUtils.isEmpty(fc2Var.getMessageObject().k.voiceTranscription))) {
                        if (fc2Var.getDelegate() != null) {
                            if (ef7.s1(fc2Var.a6).H3 > 0) {
                                fc2Var.getDelegate().Y(3);
                                return;
                            } else {
                                fc2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(fc2Var.getMessageObject(), z3, fc2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(fc2Var.getMessageObject(), z3, fc2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        p2a p2aVar = this.s;
        if (!p2aVar.z && z && p2aVar.B.c <= 0.0f) {
            p2aVar.A = SystemClock.elapsedRealtime();
        }
        p2aVar.z = z;
        fc2 fc2Var = p2aVar.n;
        if (fc2Var != null) {
            fc2Var.invalidate();
        }
        mm mmVar = this.l;
        if (!z2) {
            mmVar.f(this.k, true);
        } else if (mmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        fc2 fc2Var2 = this.r;
        if (fc2Var2 != null) {
            fc2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        fc2 fc2Var;
        if (this.i != z && (fc2Var = this.r) != null) {
            fc2Var.invalidate();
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
            ((ob2) this).X.a.T2 = true;
        }
        this.z = z;
        p59 p59Var = this.p;
        p59 p59Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    p59Var2.H(0);
                    p59Var.H(0);
                    p59Var.start();
                }
            } else if (z3) {
                this.y = true;
                p59Var.H(0);
                p59Var2.H(0);
                p59Var2.start();
            }
        } else {
            this.y = z;
            p59Var2.stop();
            p59Var.stop();
            p59Var2.H(0);
            p59Var.H(0);
        }
        fc2 fc2Var = this.r;
        if (fc2Var != null) {
            fc2Var.invalidate();
        }
    }
}
