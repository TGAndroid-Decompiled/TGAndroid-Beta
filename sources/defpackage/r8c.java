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
public abstract class r8c {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static gd1 W;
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
    public final tm j;
    public boolean k;
    public final tm l;
    public int m;
    public final k79 n;
    public int o;
    public final k79 p;
    public eg0 q;
    public final ld2 r;
    public final h4a s;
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
    public final xa4 B = new xa4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public r8c(ld2 ld2Var, h4a h4aVar) {
        boolean z = false;
        this.r = ld2Var;
        this.s = h4aVar;
        Rect rect = new Rect(0, 0, ol.M(30.0f), ol.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(ol.M(8.0f), ol.M(8.0f));
        k79 k79Var = new k79(2131624299, ol.M(26.0f), ol.M(26.0f));
        this.p = k79Var;
        k79Var.I(0);
        k79Var.setCallback(ld2Var);
        k79Var.O(19, new Runnable(this) {
            public final r8c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r8c r8cVar = this.b;
                switch (b) {
                    case 0:
                        r8cVar.p.stop();
                        k79 k79Var2 = r8cVar.n;
                        k79Var2.stop();
                        r8cVar.z = true;
                        r8cVar.y = true;
                        k79Var2.I(0);
                        return;
                    default:
                        r8cVar.n.stop();
                        k79 k79Var3 = r8cVar.p;
                        k79Var3.stop();
                        r8cVar.z = false;
                        r8cVar.y = false;
                        k79Var3.I(0);
                        return;
                }
            }
        });
        k79Var.F(true);
        k79 k79Var2 = new k79(2131624298, ol.M(26.0f), ol.M(26.0f));
        this.n = k79Var2;
        k79Var2.I(0);
        k79Var2.setCallback(ld2Var);
        k79Var2.N(ld2Var);
        k79Var2.O(19, new Runnable(this) {
            public final r8c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                r8c r8cVar = this.b;
                switch (b) {
                    case 0:
                        r8cVar.p.stop();
                        k79 k79Var22 = r8cVar.n;
                        k79Var22.stop();
                        r8cVar.z = true;
                        r8cVar.y = true;
                        k79Var22.I(0);
                        return;
                    default:
                        r8cVar.n.stop();
                        k79 k79Var3 = r8cVar.p;
                        k79Var3.stop();
                        r8cVar.z = false;
                        r8cVar.y = false;
                        k79Var3.I(0);
                        return;
                }
            }
        });
        k79Var2.F(true);
        this.y = false;
        this.z = false;
        if (ld2Var.getMessageObject() != null && xgc.h(ld2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        j63 j63Var = j63.h;
        this.l = new tm(250L, ld2Var, j63Var);
        this.j = new tm(250L, ld2Var, j63Var);
    }

    public static boolean A(s87 s87Var) {
        if (s87Var != null) {
            int i = s87Var.K1;
            if (s87Var.k == null || l(s87Var) || F(s87Var) || !TextUtils.isEmpty(s87Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            yg7 s1 = yg7.s1(i);
            if (!xgc.h(i).p() && s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3 && s1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(s87 s87Var) {
        Integer valueOf = Integer.valueOf(v(s87Var));
        s87 s87Var2 = (s87) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (s87Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        s87[] s87VarArr = {s87Var2, s87Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = s87VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (d21.a) {
            ue4.b("local transcription of msg_id=" + s87Var.e1() + " stopped");
        }
        ds7.f(s87Var2.K1).k(ds7.A1, s87Var2);
    }

    public static void C(s87 s87Var, fd2 fd2Var) {
        int i = s87Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(s87Var));
        Q.put(valueOf, s87Var);
        T.put(valueOf, s87Var);
        pe4.H(i);
        File O2 = pe4.O(s87Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(s87Var, O2.getAbsolutePath());
            return;
        }
        String s = pe4.s(null, s87Var.F0());
        ds7 f = ds7.f(i);
        o8c o8cVar = new o8c(s, f, s87Var, fd2Var);
        f.a(o8cVar, ds7.Y1);
        f.a(o8cVar, ds7.Z1);
        U.put(valueOf, new heb(f, o8cVar, (byte) 27));
        pe4.H(i).Z(s87Var.F0(), s87Var, 3, 0);
    }

    public static void D(s87 s87Var, String str) {
        int i = s87Var.K1;
        long B0 = s87.B0(s87Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        no3 c0 = DictationAsr.c0(ip3.e(B0));
        if (d21.a) {
            ue4.b("local transcription of msg_id=" + s87Var.e1() + " with " + c0);
        }
        Integer valueOf = Integer.valueOf(v(s87Var));
        HashMap hashMap = U;
        p8c p8cVar = new p8c(valueOf, s87Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        lo3[] S2 = DictationAsr.S();
        int length = S2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            lo3 lo3Var = S2[i2];
            if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new cp1(str, zArr, p8cVar, c0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new pn1(zArr, (byte) 2));
    }

    public static void E(final s87 s87Var, boolean z, final fd2 fd2Var) {
        String str;
        if (s87Var != null && s87Var.k != null && s87Var.p4()) {
            final int i = s87Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = yg7.s1(i).m1(s87Var.k.peer_id);
            final long m = uh3.m(m1);
            TLRPC.Message message = s87Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(s87Var))) {
                    u(s87Var);
                    s87Var.k.voiceTranscriptionOpen = true;
                    oj7 a0 = oj7.a0(i);
                    a0.a.c(new tb7(a0, i2, m, s87Var.k, (byte) 11));
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            s87 s87Var2 = s87Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    ds7 f = ds7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(116, s87Var2, null, null, bool, bool);
                                    return;
                                default:
                                    ds7.f(i4).k(116, s87Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(s87Var)) {
                    no3 c0 = DictationAsr.c0(ip3.e(s87.B0(s87Var.k)));
                    if (c0 != null) {
                        if (DictationAsr.U((lo3) c0.b)) {
                            str = c0.t();
                        } else {
                            C(s87Var, fd2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(s87Var, str);
                    return;
                } else if (m(s87Var)) {
                    r(s87Var);
                    return;
                } else {
                    if (d21.a) {
                        ue4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(s87Var));
                    Q.put(valueOf, s87Var);
                    S.remove(valueOf);
                    if (!xgc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = r8c.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (d21.a) {
                                    ue4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            fd2 fd2Var2 = fd2Var;
                            s87 s87Var2 = s87Var;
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
                                    yg7 s1 = yg7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.J3) {
                                        s1.J3 = i6;
                                        s1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s1.J3).apply();
                                    }
                                    yg7 s12 = yg7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.I3) {
                                        s12.I3 = i7;
                                        s12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s12.I3).apply();
                                        ol.d3(new nc7(s12, (byte) 8));
                                    }
                                    ol.d3(new heb(fd2Var2, tL_messages_transcribedAudio, (byte) 26));
                                }
                                HashMap hashMap = r8c.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    r8c.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), s87Var2);
                                s87Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                yg7 s13 = yg7.s1(i5);
                                if (s13.J3 != 0) {
                                    s13.J3 = 0;
                                    s13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s13.J3).apply();
                                }
                                yg7 s14 = yg7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.I3) {
                                    s14.I3 = intValue;
                                    s14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s14.I3).apply();
                                    ol.d3(new nc7(s14, (byte) 8));
                                }
                                ol.d3(new p49(s87Var2, fd2Var2, i5, (byte) 29));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            r8c.u(s87Var2);
                            TLRPC.Message message2 = s87Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (d21.a) {
                                ue4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            oj7 a02 = oj7.a0(i5);
                            a02.a.c(new uz(a02, i4, m, s87Var2.k, str5, (byte) 6));
                            if (z2) {
                                ol.e3(new k8c(s87Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(s87Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(s87Var)));
            }
            s87Var.k.voiceTranscriptionOpen = false;
            oj7 a02 = oj7.a0(i);
            a02.a.c(new tb7(a02, i2, m, s87Var.k, (byte) 11));
            ol.d3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    s87 s87Var2 = s87Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            ds7 f = ds7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(116, s87Var2, null, null, bool, bool);
                            return;
                        default:
                            ds7.f(i4).k(116, s87Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(s87 s87Var) {
        if (s87Var != null) {
            int i = s87Var.K1;
            if ((s87.Q4(s87Var.k) || s87Var.g4()) && ((m(s87Var) || DictationAsr.E(i)) && DictationAsr.x(i) && qp3.h() && s87Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = yze.a(f, 0.0f, 1.0f);
        float a2 = yze.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            ol.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            ol.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            ol.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            ol.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(ol.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = yze.a(f, 0.0f, 1.0f);
            float a2 = yze.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(ol.V1(a, i, i3), ol.V1(a, i2, i4));
            path.lineTo(ol.V1(a2, i, i3), ol.V1(a2, i2, i4));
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

    public static boolean e(s87 s87Var) {
        if (s87Var != null) {
            int i = s87Var.K1;
            if (s87Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                yg7 s1 = yg7.s1(i);
                if (!l(s87Var)) {
                    if (s1.H3 > 0 && s87Var.L0() <= s1.l4.Z1.f()) {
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

    public static void f(s87 s87Var) {
        if (k(s87Var)) {
            int i = s87Var.K1;
            Integer valueOf = Integer.valueOf(v(s87Var));
            TLRPC.Message message = s87Var.k;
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
            oj7 a0 = oj7.a0(i);
            a0.a.c(new uz(a0, s87Var.e1(), s87.B0(s87Var.k), message, (Object) null, (byte) 6));
            if (d21.a) {
                ue4.b("server transcription of msg_id=" + s87Var.e1() + " pending while on-device now: transcribing on the device");
            }
            no3 c0 = DictationAsr.c0(ip3.e(s87.B0(s87Var.k)));
            int i2 = ds7.A1;
            if (c0 != null && !DictationAsr.U((lo3) c0.b)) {
                C(s87Var, null);
                ds7.f(i).k(i2, s87Var);
                return;
            }
            ds7.f(i).k(i2, s87Var, null, null, Boolean.FALSE, null);
        } else if (!n(s87Var)) {
        } else {
            E(s87Var, false, null);
        }
    }

    public static boolean h(s87 s87Var, long j, String str) {
        s87 s87Var2;
        s87 s87Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                s87Var2 = (s87) P.remove(Long.valueOf(j));
            } else {
                s87Var2 = null;
            }
            if (s87Var == null) {
                s87Var3 = s87Var2;
            } else {
                s87Var3 = s87Var;
            }
            if (s87Var3 != null && s87Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(s87Var3)));
                }
                TLRPC.Message message = s87Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                oj7 a0 = oj7.a0(s87Var3.K1);
                a0.a.c(new uz(a0, s87Var3.e1(), s87.B0(s87Var3.k), s87Var3.k, str, (byte) 6));
                ol.d3(new k8c(s87Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        yg7 s1 = yg7.s1(i);
        if (s1.H3 <= 0) {
            return 0;
        }
        if (s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3) {
            return s1.J3;
        }
        return s1.H3;
    }

    public static boolean k(s87 s87Var) {
        if (s87Var != null && s87Var.k != null && F(s87Var) && !m(s87Var)) {
            TLRPC.Message message = s87Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(s87Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(s87Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(s87 s87Var) {
        if (s87Var != null && s87Var.k != null) {
            yg7 s1 = yg7.s1(s87Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(s87Var.x0()));
            if (ne2.n0(M0) && M0.level >= s1.l4.j2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(s87 s87Var) {
        if (s87Var != null && uh3.B(s87.B0(s87Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(s87 s87Var) {
        TLRPC.Message message;
        if (s87Var != null && (message = s87Var.k) != null && ((s87.Q4(message) || s87Var.g4()) && s87Var.p4())) {
            TLRPC.Message message2 = s87Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(s87Var) && ((xgc.h(s87Var.K1).p() || e(s87Var)) && !o(s87Var))) {
                return true;
            }
        }
        if (k(s87Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(s87 s87Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(s87Var) && !Q.containsKey(Integer.valueOf(v(s87Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && s87Var != null && (message = s87Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(s87 s87Var) {
        if (R != null) {
            if (!s87Var.g4() || R.contains(Integer.valueOf(v(s87Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void q(Integer num) {
        gd1 gd1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (gd1Var = W) != null) {
            gd1Var.e();
            W = null;
        }
    }

    public static void r(s87 s87Var) {
        q(Integer.valueOf(v(s87Var)));
        T.remove(Integer.valueOf(v(s87Var)));
        U.remove(Integer.valueOf(v(s87Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(s87Var)));
        }
        if (d21.a) {
            ue4.b("local transcription of msg_id=" + s87Var.e1() + " failed");
        }
        ds7.f(s87Var.K1).k(ds7.A1, s87Var);
    }

    public static void s(s87 s87Var, String str) {
        r(s87Var);
        if (d21.a) {
            ue4.b("local transcription of msg_id=" + s87Var.e1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new nua(str));
        }
    }

    public static void u(s87 s87Var) {
        if (s87Var != null && !p(s87Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(s87Var)));
        }
    }

    public static int v(s87 s87Var) {
        if (s87Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(s87Var.K1), Long.valueOf(s87.B0(s87Var.k)), Integer.valueOf(s87Var.e1()));
    }

    public static void z(s87 s87Var, boolean z) {
        TLRPC.Message message = s87Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            oj7 a0 = oj7.a0(s87Var.K1);
            long B0 = s87.B0(s87Var.k);
            a0.a.c(new tb7(a0, s87Var.e1(), B0, s87Var.k, (byte) 11));
            if (z) {
                ol.d3(new du1(s87Var, (byte) 4));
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
        this.v.set(rect.left - ol.M(8.0f), rect.top - ol.M(8.0f), ol.M(8.0f) + rect.right, ol.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = ol.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        if (f6 > 0.0f) {
            ld2 ld2Var = ((tc2) this).X.a;
            if (ld2Var.T5.P5()) {
                c2 = ld2Var.c2("paintChatActionBackground");
            } else {
                c2 = ld2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            ld2Var.y();
            canvas.drawRect(rect, c2);
            if (c2 == ld2Var.c2("paintChatActionBackground") && ld2Var.i2()) {
                int alpha2 = wtb.h2.getAlpha();
                wtb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, wtb.h2);
                wtb.h2.setAlpha(alpha2);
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
        eg0 eg0Var = this.q;
        if (eg0Var != null) {
            eg0Var.setBounds(rect);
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
                xa4 xa4Var = this.B;
                fArr[1] = (xa4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (xa4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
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
            this.g.setStrokeWidth(ol.M(1.5f));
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
        canvas.translate(ol.M(-13.0f) + rect.centerX(), ol.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, ol.M(26.0f), ol.M(26.0f), 255, 31);
        if (this.y) {
            k79 k79Var = this.n;
            k79Var.setAlpha((int) (this.m * f));
            k79Var.draw(canvas);
        } else {
            k79 k79Var2 = this.p;
            k79Var2.setAlpha((int) (this.o * f));
            k79Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(ol.M(18.0f), ol.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, -ol.M(0.4f), ol.M(6.666f), ol.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, ol.M(2.0f), ol.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, ol.M(3.33f), ol.M(6.666f), ol.M(8.33f));
            canvas.drawRoundRect(rectF2, ol.M(1.33f), ol.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - ol.p) > 0.1f) {
                this.L = ol.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(ol.M(1.66f), ol.M(3.33f));
                this.M.lineTo(ol.M(1.66f), ol.M(2.0f));
                rectF2.set(ol.M(1.66f), ol.M(0.33f), ol.M(4.99f), ol.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(ol.M(5.0f), ol.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(ol.M(f3));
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
        ld2 ld2Var = this.r;
        if (ld2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(ld2Var.getMessageObject()) || F(ld2Var.getMessageObject())) && ld2Var.getMessageObject().p4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            eg0 eg0Var = this.q;
            if (eg0Var != null) {
                eg0Var.setState(StateSet.NOTHING);
                ld2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(ld2Var.getMessageObject()) && !F(ld2Var.getMessageObject()) && (ld2Var.getMessageObject() == null || ld2Var.getMessageObject().k == null || TextUtils.isEmpty(ld2Var.getMessageObject().k.voiceTranscription))) {
                        if (ld2Var.getDelegate() != null) {
                            if (yg7.s1(ld2Var.d6).H3 > 0) {
                                ld2Var.getDelegate().Y(3);
                                return;
                            } else {
                                ld2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(ld2Var.getMessageObject(), z3, ld2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(ld2Var.getMessageObject(), z3, ld2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        h4a h4aVar = this.s;
        if (!h4aVar.z && z && h4aVar.B.c <= 0.0f) {
            h4aVar.A = SystemClock.elapsedRealtime();
        }
        h4aVar.z = z;
        ld2 ld2Var = h4aVar.n;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
        tm tmVar = this.l;
        if (!z2) {
            tmVar.f(this.k, true);
        } else if (tmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        ld2 ld2Var2 = this.r;
        if (ld2Var2 != null) {
            ld2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        ld2 ld2Var;
        if (this.i != z && (ld2Var = this.r) != null) {
            ld2Var.invalidate();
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
            ((tc2) this).X.a.T2 = true;
        }
        this.z = z;
        k79 k79Var = this.p;
        k79 k79Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    k79Var2.I(0);
                    k79Var.I(0);
                    k79Var.start();
                }
            } else if (z3) {
                this.y = true;
                k79Var.I(0);
                k79Var2.I(0);
                k79Var2.start();
            }
        } else {
            this.y = z;
            k79Var2.stop();
            k79Var.stop();
            k79Var2.I(0);
            k79Var.I(0);
        }
        ld2 ld2Var = this.r;
        if (ld2Var != null) {
            ld2Var.invalidate();
        }
    }
}
