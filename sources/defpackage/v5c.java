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
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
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
public abstract class v5c {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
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
    public final mn j;
    public boolean k;
    public final mn l;
    public int m;
    public final q49 n;
    public int o;
    public final q49 p;
    public hg0 q;
    public final bd2 r;
    public final q1a s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] O = {16842910, 16842919};
    public static final HashMap S = new HashMap();
    public static final HashMap T = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public final aa4 B = new aa4();
    public long t = SystemClock.elapsedRealtime();

    public v5c(bd2 bd2Var, q1a q1aVar) {
        boolean z = false;
        this.r = bd2Var;
        this.s = q1aVar;
        Rect rect = new Rect(0, 0, hm.L(30.0f), hm.L(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(hm.L(8.0f), hm.L(8.0f));
        q49 q49Var = new q49(2131624297, hm.L(26.0f), hm.L(26.0f));
        this.p = q49Var;
        q49Var.H(0);
        q49Var.setCallback(bd2Var);
        q49Var.N(19, new Runnable(this) {
            public final v5c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                v5c v5cVar = this.b;
                switch (b) {
                    case 0:
                        v5cVar.p.stop();
                        q49 q49Var2 = v5cVar.n;
                        q49Var2.stop();
                        v5cVar.z = true;
                        v5cVar.y = true;
                        q49Var2.H(0);
                        return;
                    default:
                        v5cVar.n.stop();
                        q49 q49Var3 = v5cVar.p;
                        q49Var3.stop();
                        v5cVar.z = false;
                        v5cVar.y = false;
                        q49Var3.H(0);
                        return;
                }
            }
        });
        q49Var.E(true);
        q49 q49Var2 = new q49(2131624296, hm.L(26.0f), hm.L(26.0f));
        this.n = q49Var2;
        q49Var2.H(0);
        q49Var2.setCallback(bd2Var);
        q49Var2.M(bd2Var);
        q49Var2.N(19, new Runnable(this) {
            public final v5c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                v5c v5cVar = this.b;
                switch (b) {
                    case 0:
                        v5cVar.p.stop();
                        q49 q49Var22 = v5cVar.n;
                        q49Var22.stop();
                        v5cVar.z = true;
                        v5cVar.y = true;
                        q49Var22.H(0);
                        return;
                    default:
                        v5cVar.n.stop();
                        q49 q49Var3 = v5cVar.p;
                        q49Var3.stop();
                        v5cVar.z = false;
                        v5cVar.y = false;
                        q49Var3.H(0);
                        return;
                }
            }
        });
        q49Var2.E(true);
        this.y = false;
        this.z = false;
        if (bd2Var.getMessageObject() != null && aec.h(bd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        r53 r53Var = r53.h;
        this.l = new mn(250L, bd2Var, r53Var);
        this.j = new mn(250L, bd2Var, r53Var);
    }

    public static void A(final s67 s67Var, boolean z, final vc2 vc2Var) {
        ArrayList arrayList;
        un3 un3Var;
        if (s67Var != null && s67Var.k != null && s67Var.p4()) {
            final int i = s67Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer n1 = ye7.t1(i).n1(s67Var.k.peer_id);
            final long m = fh3.m(n1);
            TLRPC.Message message = s67Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || B(s67Var))) {
                    r(s67Var);
                    s67Var.k.voiceTranscriptionOpen = true;
                    nh7 a0 = nh7.a0(i);
                    a0.a.c(new u97(a0, i2, m, s67Var.k, (byte) 11));
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            s67 s67Var2 = s67Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    op7 f = op7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(116, s67Var2, null, null, bool, bool);
                                    return;
                                default:
                                    op7.f(i4).k(116, s67Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (B(s67Var)) {
                    ArrayList arrayList2 = (ArrayList) po3.a.get(Long.valueOf(s67.B0(s67Var.k)));
                    if (arrayList2 != null) {
                        arrayList = new ArrayList(arrayList2);
                    } else {
                        arrayList = new ArrayList();
                    }
                    wn3 X = DictationAsr.X(arrayList);
                    if (X != null && ((un3Var = (un3) X.b) == null || un3Var.f != 0 || DictationAsr.z(un3Var) || xo3.b())) {
                        int i4 = s67Var.K1;
                        if (Q == null) {
                            Q = new HashMap();
                        }
                        Integer valueOf = Integer.valueOf(s(s67Var));
                        Q.put(valueOf, s67Var);
                        S.put(valueOf, s67Var);
                        ad4.G(i4);
                        File M = ad4.M(s67Var.k, false, true);
                        if (M != null && M.exists()) {
                            z(s67Var, M.getAbsolutePath());
                            return;
                        }
                        String r = ad4.r(null, s67Var.F0());
                        op7 f = op7.f(i4);
                        s5c s5cVar = new s5c(r, f, s67Var, vc2Var);
                        f.a(s5cVar, op7.Y1);
                        f.a(s5cVar, op7.Z1);
                        T.put(valueOf, new wbb(f, s5cVar, (byte) 23));
                        ad4.G(i4).X(s67Var.F0(), s67Var, 3, 0);
                        return;
                    }
                    p(s67Var);
                    return;
                } else if (k(s67Var)) {
                    o(s67Var);
                    return;
                } else {
                    if (f21.a) {
                        fd4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = n1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    HashMap hashMap = Q;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        Q = hashMap;
                    }
                    hashMap.put(Integer.valueOf(s(s67Var)), s67Var);
                    if (!aec.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            boolean z2;
                            long j;
                            String str;
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            vc2 vc2Var2 = vc2Var;
                            s67 s67Var2 = s67Var;
                            String str2 = "";
                            if (z3) {
                                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) tLObject;
                                String str3 = tL_messages_transcribedAudio.text;
                                j = tL_messages_transcribedAudio.transcription_id;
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
                                    ye7 t1 = ye7.t1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != t1.J3) {
                                        t1.J3 = i6;
                                        t1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", t1.J3).apply();
                                    }
                                    ye7 t12 = ye7.t1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != t12.I3) {
                                        t12.I3 = i7;
                                        t12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", t12.I3).apply();
                                        hm.c3(new oa7(t12, (byte) 8));
                                    }
                                    hm.c3(new wbb(vc2Var2, tL_messages_transcribedAudio, (byte) 22));
                                }
                                HashMap hashMap2 = v5c.P;
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                    v5c.P = hashMap2;
                                }
                                hashMap2.put(Long.valueOf(j), s67Var2);
                                s67Var2.k.voiceTranscriptionId = j;
                                z2 = z5;
                            } else if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                                ye7 t13 = ye7.t1(i5);
                                if (t13.J3 != 0) {
                                    t13.J3 = 0;
                                    t13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", t13.J3).apply();
                                }
                                ye7 t14 = ye7.t1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != t14.I3) {
                                    t14.I3 = intValue;
                                    t14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", t14.I3).apply();
                                    hm.c3(new oa7(t14, (byte) 8));
                                }
                                hm.c3(new p59(s67Var2, vc2Var2, i5, (byte) 28));
                                return;
                            } else {
                                z2 = true;
                                j = 0;
                            }
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            v5c.r(s67Var2);
                            TLRPC.Message message2 = s67Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (f21.a) {
                                fd4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str2);
                            }
                            nh7 a02 = nh7.a0(i5);
                            String str4 = str2;
                            a02.a.c(new vz(a02, i2, m, s67Var2.k, str4, (byte) 6));
                            if (z2) {
                                hm.d3(new o5c(s67Var2, j, str4, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            y(s67Var);
            HashMap hashMap2 = Q;
            if (hashMap2 != null) {
                hashMap2.remove(Integer.valueOf(s(s67Var)));
            }
            s67Var.k.voiceTranscriptionOpen = false;
            nh7 a02 = nh7.a0(i);
            a02.a.c(new u97(a02, i2, m, s67Var.k, (byte) 11));
            hm.c3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    s67 s67Var2 = s67Var;
                    int i42 = i;
                    switch (b) {
                        case 0:
                            op7 f2 = op7.f(i42);
                            Boolean bool = Boolean.TRUE;
                            f2.k(116, s67Var2, null, null, bool, bool);
                            return;
                        default:
                            op7.f(i42).k(116, s67Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean B(s67 s67Var) {
        if (s67Var != null) {
            int i = s67Var.K1;
            if (s67.Q4(s67Var.k) && ((k(s67Var) || DictationAsr.C(i)) && DictationAsr.x(i) && xo3.h() && s67Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = owe.a(f, 0.0f, 1.0f);
        float a2 = owe.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            hm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            hm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            hm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            hm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(hm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = owe.a(f, 0.0f, 1.0f);
            float a2 = owe.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(hm.U1(a, i, i3), hm.U1(a, i2, i4));
            path.lineTo(hm.U1(a2, i, i3), hm.U1(a2, i2, i4));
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

    public static boolean e(s67 s67Var) {
        if (s67Var != null) {
            int i = s67Var.K1;
            if (s67Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                ye7 t1 = ye7.t1(i);
                if (!j(s67Var)) {
                    if (t1.H3 > 0 && s67Var.L0() <= t1.m4.X1.f()) {
                        if (t1.I3 == 0 || connectionsManager.getCurrentTime() > t1.I3 || t1.J3 > 0) {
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

    public static boolean g(s67 s67Var, long j, String str) {
        s67 s67Var2;
        s67 s67Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                s67Var2 = (s67) P.remove(Long.valueOf(j));
            } else {
                s67Var2 = null;
            }
            if (s67Var == null) {
                s67Var3 = s67Var2;
            } else {
                s67Var3 = s67Var;
            }
            if (s67Var3 != null && s67Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(s(s67Var3)));
                }
                TLRPC.Message message = s67Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                nh7 a0 = nh7.a0(s67Var3.K1);
                a0.a.c(new vz(a0, s67Var3.e1(), s67.B0(s67Var3.k), s67Var3.k, str, (byte) 6));
                hm.c3(new o5c(s67Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int h(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ye7 t1 = ye7.t1(i);
        if (t1.H3 <= 0) {
            return 0;
        }
        if (t1.I3 != 0 && connectionsManager.getCurrentTime() <= t1.I3) {
            return t1.J3;
        }
        return t1.H3;
    }

    public static boolean j(s67 s67Var) {
        if (s67Var != null && s67Var.k != null) {
            ye7 t1 = ye7.t1(s67Var.K1);
            TLRPC.Chat N0 = t1.N0(Long.valueOf(s67Var.x0()));
            if (de2.n0(N0) && N0.level >= t1.m4.h2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean k(s67 s67Var) {
        if (s67Var != null && fh3.B(s67.B0(s67Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean l(s67 s67Var) {
        TLRPC.Message message;
        if (s67Var != null && (message = s67Var.k) != null && s67.Q4(message) && s67Var.p4()) {
            TLRPC.Message message2 = s67Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !B(s67Var)) {
                if ((aec.h(s67Var.K1).p() || e(s67Var)) && !m(s67Var)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean m(s67 s67Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(s67Var) && !Q.containsKey(Integer.valueOf(s(s67Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && s67Var != null && (message = s67Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean n(s67 s67Var) {
        if (R != null) {
            if (!s67Var.g4() || R.contains(Integer.valueOf(s(s67Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void o(s67 s67Var) {
        S.remove(Integer.valueOf(s(s67Var)));
        T.remove(Integer.valueOf(s(s67Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(s(s67Var)));
        }
        if (f21.a) {
            fd4.b("local transcription of msg_id=" + s67Var.e1() + " failed");
        }
        op7.f(s67Var.K1).k(op7.A1, s67Var);
    }

    public static void p(s67 s67Var) {
        o(s67Var);
        if (f21.a) {
            fd4.b("local transcription of msg_id=" + s67Var.e1() + ": no model and no auto-download, opening speech settings");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new rra());
        }
    }

    public static void r(s67 s67Var) {
        if (s67Var != null && !n(s67Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(s(s67Var)));
        }
    }

    public static int s(s67 s67Var) {
        if (s67Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(s67Var.K1), Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()));
    }

    public static void w(s67 s67Var, boolean z) {
        TLRPC.Message message = s67Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            nh7 a0 = nh7.a0(s67Var.K1);
            long B0 = s67.B0(s67Var.k);
            a0.a.c(new u97(a0, s67Var.e1(), B0, s67Var.k, (byte) 11));
            if (z) {
                hm.c3(new bu1(s67Var, (byte) 4));
            }
        }
    }

    public static boolean x(s67 s67Var) {
        if (s67Var != null) {
            int i = s67Var.K1;
            if (s67Var.k == null || j(s67Var) || B(s67Var) || !TextUtils.isEmpty(s67Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ye7 t1 = ye7.t1(i);
            if (!aec.h(i).p() && t1.I3 != 0 && connectionsManager.getCurrentTime() <= t1.I3 && t1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void y(s67 s67Var) {
        Integer valueOf = Integer.valueOf(s(s67Var));
        s67 s67Var2 = (s67) S.remove(valueOf);
        Runnable runnable = (Runnable) T.remove(valueOf);
        if (s67Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        s67[] s67VarArr = {s67Var2, s67Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = s67VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (f21.a) {
            fd4.b("local transcription of msg_id=" + s67Var.e1() + " stopped");
        }
        op7.f(s67Var2.K1).k(op7.A1, s67Var2);
    }

    public static void z(s67 s67Var, String str) {
        ArrayList arrayList;
        int i = s67Var.K1;
        long B0 = s67.B0(s67Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = (ArrayList) po3.a.get(Long.valueOf(B0));
        if (arrayList2 != null) {
            arrayList = new ArrayList(arrayList2);
        } else {
            arrayList = new ArrayList();
        }
        wn3 X = DictationAsr.X(arrayList);
        if (f21.a) {
            fd4.b("local transcription of msg_id=" + s67Var.e1() + " with " + X);
        }
        Integer valueOf = Integer.valueOf(s(s67Var));
        HashMap hashMap = T;
        t5c t5cVar = new t5c(valueOf, s67Var, i, B0, elapsedRealtime);
        boolean[] zArr = {false};
        DictationLid.a(a.b);
        new Thread(new bp1(str, zArr, t5cVar, X, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new on1(zArr, (byte) 2));
    }

    public final int C() {
        return this.u.width();
    }

    public final void f(Canvas canvas, float f) {
        float f2;
        char c;
        float f3;
        boolean z;
        float[] fArr;
        float f4;
        int i;
        Paint c2;
        Rect rect = this.u;
        this.v.set(rect.left - hm.L(8.0f), rect.top - hm.L(8.0f), hm.L(8.0f) + rect.right, hm.L(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = hm.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        if (f6 > 0.0f) {
            bd2 bd2Var = ((kc2) this).U.a;
            if (bd2Var.Q5.O5()) {
                c2 = bd2Var.c2("paintChatActionBackground");
            } else {
                c2 = bd2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            bd2Var.z();
            canvas.drawRect(rect, c2);
            if (c2 == bd2Var.c2("paintChatActionBackground") && bd2Var.i2()) {
                int alpha2 = brb.h2.getAlpha();
                brb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, brb.h2);
                brb.h2.setAlpha(alpha2);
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
        hg0 hg0Var = this.q;
        if (hg0Var != null) {
            hg0Var.setBounds(rect);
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
                aa4 aa4Var = this.B;
                fArr[1] = (aa4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (aa4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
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
            this.g.setStrokeWidth(hm.L(1.5f));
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
        canvas.translate(hm.L(-13.0f) + rect.centerX(), hm.L(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, hm.L(26.0f), hm.L(26.0f), 255, 31);
        if (this.y) {
            q49 q49Var = this.n;
            q49Var.setAlpha((int) (this.m * f));
            q49Var.draw(canvas);
        } else {
            q49 q49Var2 = this.p;
            q49Var2.setAlpha((int) (this.o * f));
            q49Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(hm.L(18.0f), hm.L(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = hm.P;
            rectF2.set(0.0f, -hm.L(0.4f), hm.L(6.666f), hm.L(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, hm.L(2.0f), hm.L(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, hm.L(3.33f), hm.L(6.666f), hm.L(8.33f));
            canvas.drawRoundRect(rectF2, hm.L(1.33f), hm.L(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - hm.p) > 0.1f) {
                this.L = hm.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(hm.L(1.66f), hm.L(3.33f));
                this.M.lineTo(hm.L(1.66f), hm.L(2.0f));
                rectF2.set(hm.L(1.66f), hm.L(0.33f), hm.L(4.99f), hm.L(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(hm.L(5.0f), hm.L(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(hm.L(f3));
            this.K.setColor(this.c);
            this.K.setAlpha(i19);
            canvas.drawPath(this.M, this.K);
            canvas.restore();
        }
        canvas.restore();
        canvas.restore();
    }

    public final int i() {
        return this.u.height();
    }

    public final void q() {
        boolean z;
        bd2 bd2Var = this.r;
        if (bd2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(bd2Var.getMessageObject()) || B(bd2Var.getMessageObject())) && bd2Var.getMessageObject().p4()) {
                    t(true, true);
                }
            } else {
                v(false, true);
                t(false, true);
                z = true;
            }
            hg0 hg0Var = this.q;
            if (hg0Var != null) {
                hg0Var.setState(StateSet.NOTHING);
                bd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(bd2Var.getMessageObject()) && !B(bd2Var.getMessageObject()) && (bd2Var.getMessageObject() == null || bd2Var.getMessageObject().k == null || TextUtils.isEmpty(bd2Var.getMessageObject().k.voiceTranscription))) {
                        if (bd2Var.getDelegate() != null) {
                            if (ye7.t1(bd2Var.a6).H3 > 0) {
                                bd2Var.getDelegate().Y(3);
                                return;
                            } else {
                                bd2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    A(bd2Var.getMessageObject(), z3, bd2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                A(bd2Var.getMessageObject(), z3, bd2Var.getDelegate());
            }
        }
    }

    public final void t(boolean z, boolean z2) {
        this.k = z;
        q1a q1aVar = this.s;
        if (!q1aVar.z && z && q1aVar.B.c <= 0.0f) {
            q1aVar.A = SystemClock.elapsedRealtime();
        }
        q1aVar.z = z;
        bd2 bd2Var = q1aVar.n;
        if (bd2Var != null) {
            bd2Var.invalidate();
        }
        mn mnVar = this.l;
        if (!z2) {
            mnVar.f(this.k, true);
        } else if (mnVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        bd2 bd2Var2 = this.r;
        if (bd2Var2 != null) {
            bd2Var2.invalidate();
        }
    }

    public final void u(boolean z, boolean z2) {
        bd2 bd2Var;
        if (this.i != z && (bd2Var = this.r) != null) {
            bd2Var.invalidate();
        }
        this.i = z;
        if (!z2) {
            this.j.f(z, true);
        }
    }

    public final void v(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((kc2) this).U.a.T2 = true;
        }
        this.z = z;
        q49 q49Var = this.p;
        q49 q49Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    q49Var2.H(0);
                    q49Var.H(0);
                    q49Var.start();
                }
            } else if (z3) {
                this.y = true;
                q49Var.H(0);
                q49Var2.H(0);
                q49Var2.start();
            }
        } else {
            this.y = z;
            q49Var2.stop();
            q49Var.stop();
            q49Var2.H(0);
            q49Var.H(0);
        }
        bd2 bd2Var = this.r;
        if (bd2Var != null) {
            bd2Var.invalidate();
        }
    }
}
