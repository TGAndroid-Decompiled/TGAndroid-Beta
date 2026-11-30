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
public abstract class l5c {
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
    public final lm j;
    public boolean k;
    public final lm l;
    public int m;
    public final j49 n;
    public int o;
    public final j49 p;
    public hf0 q;
    public final ec2 r;
    public final i1a s;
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
    public final g94 B = new g94();
    public long t = SystemClock.elapsedRealtime();

    public l5c(ec2 ec2Var, i1a i1aVar) {
        boolean z = false;
        this.r = ec2Var;
        this.s = i1aVar;
        Rect rect = new Rect(0, 0, gl.M(30.0f), gl.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(gl.M(8.0f), gl.M(8.0f));
        j49 j49Var = new j49(2131624299, gl.M(26.0f), gl.M(26.0f));
        this.p = j49Var;
        j49Var.H(0);
        j49Var.setCallback(ec2Var);
        j49Var.N(19, new Runnable(this) {
            public final l5c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                l5c l5cVar = this.b;
                switch (b) {
                    case 0:
                        l5cVar.p.stop();
                        j49 j49Var2 = l5cVar.n;
                        j49Var2.stop();
                        l5cVar.z = true;
                        l5cVar.y = true;
                        j49Var2.H(0);
                        return;
                    default:
                        l5cVar.n.stop();
                        j49 j49Var3 = l5cVar.p;
                        j49Var3.stop();
                        l5cVar.z = false;
                        l5cVar.y = false;
                        j49Var3.H(0);
                        return;
                }
            }
        });
        j49Var.E(true);
        j49 j49Var2 = new j49(2131624298, gl.M(26.0f), gl.M(26.0f));
        this.n = j49Var2;
        j49Var2.H(0);
        j49Var2.setCallback(ec2Var);
        j49Var2.M(ec2Var);
        j49Var2.N(19, new Runnable(this) {
            public final l5c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                l5c l5cVar = this.b;
                switch (b) {
                    case 0:
                        l5cVar.p.stop();
                        j49 j49Var22 = l5cVar.n;
                        j49Var22.stop();
                        l5cVar.z = true;
                        l5cVar.y = true;
                        j49Var22.H(0);
                        return;
                    default:
                        l5cVar.n.stop();
                        j49 j49Var3 = l5cVar.p;
                        j49Var3.stop();
                        l5cVar.z = false;
                        l5cVar.y = false;
                        j49Var3.H(0);
                        return;
                }
            }
        });
        j49Var2.E(true);
        this.y = false;
        this.z = false;
        if (ec2Var.getMessageObject() != null && pdc.h(ec2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        t43 t43Var = t43.h;
        this.l = new lm(250L, ec2Var, t43Var);
        this.j = new lm(250L, ec2Var, t43Var);
    }

    public static void A(final y57 y57Var, boolean z, final yb2 yb2Var) {
        ArrayList arrayList;
        xm3 xm3Var;
        if (y57Var != null && y57Var.k != null && y57Var.p4()) {
            final int i = y57Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = ce7.s1(i).m1(y57Var.k.peer_id);
            final long m = fg3.m(m1);
            TLRPC.Message message = y57Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || B(y57Var))) {
                    r(y57Var);
                    y57Var.k.voiceTranscriptionOpen = true;
                    rg7 a0 = rg7.a0(i);
                    a0.a.c(new y87(a0, i2, m, y57Var.k, (byte) 11));
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            y57 y57Var2 = y57Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    ep7 f = ep7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(116, y57Var2, null, null, bool, bool);
                                    return;
                                default:
                                    ep7.f(i4).k(116, y57Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (B(y57Var)) {
                    ArrayList arrayList2 = (ArrayList) sn3.a.get(Long.valueOf(y57.B0(y57Var.k)));
                    if (arrayList2 != null) {
                        arrayList = new ArrayList(arrayList2);
                    } else {
                        arrayList = new ArrayList();
                    }
                    zm3 X = DictationAsr.X(arrayList);
                    if (X != null && ((xm3Var = (xm3) X.b) == null || xm3Var.f != 0 || DictationAsr.z(xm3Var) || ao3.b())) {
                        int i4 = y57Var.K1;
                        if (Q == null) {
                            Q = new HashMap();
                        }
                        Integer valueOf = Integer.valueOf(s(y57Var));
                        Q.put(valueOf, y57Var);
                        S.put(valueOf, y57Var);
                        tc4.H(i4);
                        File N = tc4.N(y57Var.k, false, true);
                        if (N != null && N.exists()) {
                            z(y57Var, N.getAbsolutePath());
                            return;
                        }
                        String s = tc4.s(null, y57Var.F0());
                        ep7 f = ep7.f(i4);
                        i5c i5cVar = new i5c(s, f, y57Var, yb2Var);
                        f.a(i5cVar, ep7.Y1);
                        f.a(i5cVar, ep7.Z1);
                        T.put(valueOf, new pbb(f, i5cVar, (byte) 25));
                        tc4.H(i4).Y(y57Var.F0(), y57Var, 3, 0);
                        return;
                    }
                    p(y57Var);
                    return;
                } else if (k(y57Var)) {
                    o(y57Var);
                    return;
                } else {
                    if (g11.a) {
                        yc4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    HashMap hashMap = Q;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        Q = hashMap;
                    }
                    hashMap.put(Integer.valueOf(s(y57Var)), y57Var);
                    if (!pdc.h(i).p()) {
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
                            yb2 yb2Var2 = yb2Var;
                            y57 y57Var2 = y57Var;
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
                                    ce7 s1 = ce7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.J3) {
                                        s1.J3 = i6;
                                        s1.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s1.J3).apply();
                                    }
                                    ce7 s12 = ce7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.I3) {
                                        s12.I3 = i7;
                                        s12.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s12.I3).apply();
                                        gl.d3(new s97(s12, (byte) 8));
                                    }
                                    gl.d3(new pbb(yb2Var2, tL_messages_transcribedAudio, (byte) 24));
                                }
                                HashMap hashMap2 = l5c.P;
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                    l5c.P = hashMap2;
                                }
                                hashMap2.put(Long.valueOf(j), y57Var2);
                                y57Var2.k.voiceTranscriptionId = j;
                                z2 = z5;
                            } else if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                                ce7 s13 = ce7.s1(i5);
                                if (s13.J3 != 0) {
                                    s13.J3 = 0;
                                    s13.Y3.edit().putInt("transcribeAudioTrialCurrentNumber", s13.J3).apply();
                                }
                                ce7 s14 = ce7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.I3) {
                                    s14.I3 = intValue;
                                    s14.Y3.edit().putInt("transcribeAudioTrialCooldownUntil", s14.I3).apply();
                                    gl.d3(new s97(s14, (byte) 8));
                                }
                                gl.d3(new i59(y57Var2, yb2Var2, i5, (byte) 28));
                                return;
                            } else {
                                z2 = true;
                                j = 0;
                            }
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            l5c.r(y57Var2);
                            TLRPC.Message message2 = y57Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (g11.a) {
                                yc4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str2);
                            }
                            rg7 a02 = rg7.a0(i5);
                            String str4 = str2;
                            a02.a.c(new vy(a02, i2, m, y57Var2.k, str4, (byte) 6));
                            if (z2) {
                                gl.e3(new e5c(y57Var2, j, str4, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            y(y57Var);
            HashMap hashMap2 = Q;
            if (hashMap2 != null) {
                hashMap2.remove(Integer.valueOf(s(y57Var)));
            }
            y57Var.k.voiceTranscriptionOpen = false;
            rg7 a02 = rg7.a0(i);
            a02.a.c(new y87(a02, i2, m, y57Var.k, (byte) 11));
            gl.d3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    y57 y57Var2 = y57Var;
                    int i42 = i;
                    switch (b) {
                        case 0:
                            ep7 f2 = ep7.f(i42);
                            Boolean bool = Boolean.TRUE;
                            f2.k(116, y57Var2, null, null, bool, bool);
                            return;
                        default:
                            ep7.f(i42).k(116, y57Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean B(y57 y57Var) {
        if (y57Var != null) {
            int i = y57Var.K1;
            if (y57.Q4(y57Var.k) && ((k(y57Var) || DictationAsr.C(i)) && DictationAsr.x(i) && ao3.h() && y57Var.L0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = bwe.a(f, 0.0f, 1.0f);
        float a2 = bwe.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            gl.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            gl.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            gl.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            gl.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(gl.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = bwe.a(f, 0.0f, 1.0f);
            float a2 = bwe.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(gl.V1(a, i, i3), gl.V1(a, i2, i4));
            path.lineTo(gl.V1(a2, i, i3), gl.V1(a2, i2, i4));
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

    public static boolean e(y57 y57Var) {
        if (y57Var != null) {
            int i = y57Var.K1;
            if (y57Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                ce7 s1 = ce7.s1(i);
                if (!j(y57Var)) {
                    if (s1.H3 > 0 && y57Var.L0() <= s1.l4.X1.f()) {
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

    public static boolean g(y57 y57Var, long j, String str) {
        y57 y57Var2;
        y57 y57Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                y57Var2 = (y57) P.remove(Long.valueOf(j));
            } else {
                y57Var2 = null;
            }
            if (y57Var == null) {
                y57Var3 = y57Var2;
            } else {
                y57Var3 = y57Var;
            }
            if (y57Var3 != null && y57Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(s(y57Var3)));
                }
                TLRPC.Message message = y57Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                rg7 a0 = rg7.a0(y57Var3.K1);
                a0.a.c(new vy(a0, y57Var3.e1(), y57.B0(y57Var3.k), y57Var3.k, str, (byte) 6));
                gl.d3(new e5c(y57Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int h(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        ce7 s1 = ce7.s1(i);
        if (s1.H3 <= 0) {
            return 0;
        }
        if (s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3) {
            return s1.J3;
        }
        return s1.H3;
    }

    public static boolean j(y57 y57Var) {
        if (y57Var != null && y57Var.k != null) {
            ce7 s1 = ce7.s1(y57Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(y57Var.x0()));
            if (fd2.n0(M0) && M0.level >= s1.l4.h2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean k(y57 y57Var) {
        if (y57Var != null && fg3.B(y57.B0(y57Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean l(y57 y57Var) {
        TLRPC.Message message;
        if (y57Var != null && (message = y57Var.k) != null && y57.Q4(message) && y57Var.p4()) {
            TLRPC.Message message2 = y57Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !B(y57Var)) {
                if ((pdc.h(y57Var.K1).p() || e(y57Var)) && !m(y57Var)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean m(y57 y57Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(y57Var) && !Q.containsKey(Integer.valueOf(s(y57Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && y57Var != null && (message = y57Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean n(y57 y57Var) {
        if (R != null) {
            if (!y57Var.g4() || R.contains(Integer.valueOf(s(y57Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void o(y57 y57Var) {
        S.remove(Integer.valueOf(s(y57Var)));
        T.remove(Integer.valueOf(s(y57Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(s(y57Var)));
        }
        if (g11.a) {
            yc4.b("local transcription of msg_id=" + y57Var.e1() + " failed");
        }
        ep7.f(y57Var.K1).k(ep7.A1, y57Var);
    }

    public static void p(y57 y57Var) {
        o(y57Var);
        if (g11.a) {
            yc4.b("local transcription of msg_id=" + y57Var.e1() + ": no model and no auto-download, opening speech settings");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new ira());
        }
    }

    public static void r(y57 y57Var) {
        if (y57Var != null && !n(y57Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(s(y57Var)));
        }
    }

    public static int s(y57 y57Var) {
        if (y57Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(y57Var.K1), Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()));
    }

    public static void w(y57 y57Var, boolean z) {
        TLRPC.Message message = y57Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            rg7 a0 = rg7.a0(y57Var.K1);
            long B0 = y57.B0(y57Var.k);
            a0.a.c(new y87(a0, y57Var.e1(), B0, y57Var.k, (byte) 11));
            if (z) {
                gl.d3(new et1(y57Var, (byte) 4));
            }
        }
    }

    public static boolean x(y57 y57Var) {
        if (y57Var != null) {
            int i = y57Var.K1;
            if (y57Var.k == null || j(y57Var) || B(y57Var) || !TextUtils.isEmpty(y57Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            ce7 s1 = ce7.s1(i);
            if (!pdc.h(i).p() && s1.I3 != 0 && connectionsManager.getCurrentTime() <= s1.I3 && s1.J3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void y(y57 y57Var) {
        Integer valueOf = Integer.valueOf(s(y57Var));
        y57 y57Var2 = (y57) S.remove(valueOf);
        Runnable runnable = (Runnable) T.remove(valueOf);
        if (y57Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        y57[] y57VarArr = {y57Var2, y57Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = y57VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (g11.a) {
            yc4.b("local transcription of msg_id=" + y57Var.e1() + " stopped");
        }
        ep7.f(y57Var2.K1).k(ep7.A1, y57Var2);
    }

    public static void z(y57 y57Var, String str) {
        ArrayList arrayList;
        int i = y57Var.K1;
        long B0 = y57.B0(y57Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = (ArrayList) sn3.a.get(Long.valueOf(B0));
        if (arrayList2 != null) {
            arrayList = new ArrayList(arrayList2);
        } else {
            arrayList = new ArrayList();
        }
        zm3 X = DictationAsr.X(arrayList);
        if (g11.a) {
            yc4.b("local transcription of msg_id=" + y57Var.e1() + " with " + X);
        }
        Integer valueOf = Integer.valueOf(s(y57Var));
        HashMap hashMap = T;
        j5c j5cVar = new j5c(valueOf, y57Var, i, B0, elapsedRealtime);
        boolean[] zArr = {false};
        DictationLid.a(a.b);
        new Thread(new co1(str, zArr, j5cVar, X, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new qm1(zArr, (byte) 2));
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
        this.v.set(rect.left - gl.M(8.0f), rect.top - gl.M(8.0f), gl.M(8.0f) + rect.right, gl.M(8.0f) + rect.bottom);
        Path path = this.C;
        if (path == null) {
            this.C = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = gl.P;
        rectF.set(rect);
        Path path2 = this.C;
        float f5 = this.E;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.C);
        float f6 = this.e * f;
        if (f6 > 0.0f) {
            ec2 ec2Var = ((nb2) this).U.a;
            if (ec2Var.Q5.O5()) {
                c2 = ec2Var.c2("paintChatActionBackground");
            } else {
                c2 = ec2Var.c2("paintChatTimeBackground");
            }
            int alpha = c2.getAlpha();
            c2.setAlpha((int) (alpha * f6));
            ec2Var.C();
            canvas.drawRect(rect, c2);
            if (c2 == ec2Var.c2("paintChatActionBackground") && ec2Var.i2()) {
                int alpha2 = pqb.h2.getAlpha();
                pqb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, pqb.h2);
                pqb.h2.setAlpha(alpha2);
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
                g94 g94Var = this.B;
                fArr[1] = (g94Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c4] = (g94Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c4];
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
            this.g.setStrokeWidth(gl.M(1.5f));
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
        canvas.translate(gl.M(-13.0f) + rect.centerX(), gl.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, gl.M(26.0f), gl.M(26.0f), 255, 31);
        if (this.y) {
            j49 j49Var = this.n;
            j49Var.setAlpha((int) (this.m * f));
            j49Var.draw(canvas);
        } else {
            j49 j49Var2 = this.p;
            j49Var2.setAlpha((int) (this.o * f));
            j49Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float d = this.j.d(z);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(gl.M(18.0f), gl.M(12.0f));
            if (this.I == null) {
                Paint paint2 = new Paint(1);
                this.I = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, -gl.M(0.4f), gl.M(6.666f), gl.M(8.733f));
            canvas.scale(d, d, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, gl.M(2.0f), gl.M(2.0f), this.I);
            Paint paint3 = this.J;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.J = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (d * 255.0f);
            this.J.setAlpha(i19);
            rectF2.set(0.0f, gl.M(3.33f), gl.M(6.666f), gl.M(8.33f));
            canvas.drawRoundRect(rectF2, gl.M(1.33f), gl.M(1.33f), this.J);
            if (this.M == null || Math.abs(this.L - gl.p) > 0.1f) {
                this.L = gl.p;
                Path path8 = new Path();
                this.M = path8;
                path8.moveTo(gl.M(1.66f), gl.M(3.33f));
                this.M.lineTo(gl.M(1.66f), gl.M(2.0f));
                rectF2.set(gl.M(1.66f), gl.M(0.33f), gl.M(4.99f), gl.M(3.6599998f));
                this.M.arcTo(rectF2, -180.0f, 180.0f, c);
                this.M.lineTo(gl.M(5.0f), gl.M(3.33f));
            }
            if (this.K == null) {
                Paint paint4 = new Paint(1);
                this.K = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.K.setStrokeWidth(gl.M(f3));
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
        ec2 ec2Var = this.r;
        if (ec2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(ec2Var.getMessageObject()) || B(ec2Var.getMessageObject())) && ec2Var.getMessageObject().p4()) {
                    t(true, true);
                }
            } else {
                v(false, true);
                t(false, true);
                z = true;
            }
            hf0 hf0Var = this.q;
            if (hf0Var != null) {
                hf0Var.setState(StateSet.NOTHING);
                ec2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(ec2Var.getMessageObject()) && !B(ec2Var.getMessageObject()) && (ec2Var.getMessageObject() == null || ec2Var.getMessageObject().k == null || TextUtils.isEmpty(ec2Var.getMessageObject().k.voiceTranscription))) {
                        if (ec2Var.getDelegate() != null) {
                            if (ce7.s1(ec2Var.a6).H3 > 0) {
                                ec2Var.getDelegate().Y(3);
                                return;
                            } else {
                                ec2Var.getDelegate().Y(0);
                                return;
                            }
                        }
                        return;
                    }
                    A(ec2Var.getMessageObject(), z3, ec2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                A(ec2Var.getMessageObject(), z3, ec2Var.getDelegate());
            }
        }
    }

    public final void t(boolean z, boolean z2) {
        this.k = z;
        i1a i1aVar = this.s;
        if (!i1aVar.z && z && i1aVar.B.c <= 0.0f) {
            i1aVar.A = SystemClock.elapsedRealtime();
        }
        i1aVar.z = z;
        ec2 ec2Var = i1aVar.n;
        if (ec2Var != null) {
            ec2Var.invalidate();
        }
        lm lmVar = this.l;
        if (!z2) {
            lmVar.f(this.k, true);
        } else if (lmVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        ec2 ec2Var2 = this.r;
        if (ec2Var2 != null) {
            ec2Var2.invalidate();
        }
    }

    public final void u(boolean z, boolean z2) {
        ec2 ec2Var;
        if (this.i != z && (ec2Var = this.r) != null) {
            ec2Var.invalidate();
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
            ((nb2) this).U.a.T2 = true;
        }
        this.z = z;
        j49 j49Var = this.p;
        j49 j49Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    j49Var2.H(0);
                    j49Var.H(0);
                    j49Var.start();
                }
            } else if (z3) {
                this.y = true;
                j49Var.H(0);
                j49Var2.H(0);
                j49Var2.start();
            }
        } else {
            this.y = z;
            j49Var2.stop();
            j49Var.stop();
            j49Var2.H(0);
            j49Var.H(0);
        }
        ec2 ec2Var = this.r;
        if (ec2Var != null) {
            ec2Var.invalidate();
        }
    }
}
