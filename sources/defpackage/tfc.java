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
public abstract class tfc {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static rd1 X;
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
    public final gn j;
    public boolean k;
    public final gn l;
    public int m;
    public final cd9 n;
    public int o;
    public final cd9 p;
    public tx9 q;
    public final yd2 r;
    public final t9a s;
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
    public final sb4 C = new sb4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public tfc(yd2 yd2Var, t9a t9aVar) {
        boolean z = false;
        this.r = yd2Var;
        this.s = t9aVar;
        Rect rect = new Rect(0, 0, bm.M(30.0f), bm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(bm.M(8.0f), bm.M(8.0f));
        cd9 cd9Var = new cd9(2131624301, bm.M(26.0f), bm.M(26.0f));
        this.p = cd9Var;
        cd9Var.I(0);
        cd9Var.setCallback(yd2Var);
        cd9Var.O(19, new Runnable(this) {
            public final tfc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tfc tfcVar = this.b;
                switch (b) {
                    case 0:
                        tfcVar.p.stop();
                        cd9 cd9Var2 = tfcVar.n;
                        cd9Var2.stop();
                        tfcVar.z = true;
                        tfcVar.y = true;
                        cd9Var2.I(0);
                        return;
                    default:
                        tfcVar.n.stop();
                        cd9 cd9Var3 = tfcVar.p;
                        cd9Var3.stop();
                        tfcVar.z = false;
                        tfcVar.y = false;
                        cd9Var3.I(0);
                        return;
                }
            }
        });
        cd9Var.F(true);
        cd9 cd9Var2 = new cd9(2131624300, bm.M(26.0f), bm.M(26.0f));
        this.n = cd9Var2;
        cd9Var2.I(0);
        cd9Var2.setCallback(yd2Var);
        cd9Var2.N(yd2Var);
        cd9Var2.O(19, new Runnable(this) {
            public final tfc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tfc tfcVar = this.b;
                switch (b) {
                    case 0:
                        tfcVar.p.stop();
                        cd9 cd9Var22 = tfcVar.n;
                        cd9Var22.stop();
                        tfcVar.z = true;
                        tfcVar.y = true;
                        cd9Var22.I(0);
                        return;
                    default:
                        tfcVar.n.stop();
                        cd9 cd9Var3 = tfcVar.p;
                        cd9Var3.stop();
                        tfcVar.z = false;
                        tfcVar.y = false;
                        cd9Var3.I(0);
                        return;
                }
            }
        });
        cd9Var2.F(true);
        this.y = false;
        this.z = false;
        if (yd2Var.getMessageObject() != null && znc.h(yd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        a73 a73Var = a73.h;
        this.l = new gn(250L, yd2Var, a73Var);
        this.j = new gn(250L, yd2Var, a73Var);
    }

    public static boolean A(fc7 fc7Var) {
        if (fc7Var != null) {
            int i = fc7Var.K1;
            if (fc7Var.k == null || l(fc7Var) || F(fc7Var) || !TextUtils.isEmpty(fc7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            pk7 u1 = pk7.u1(i);
            if (!znc.h(i).p() && u1.K3 != 0 && connectionsManager.getCurrentTime() <= u1.K3 && u1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(fc7 fc7Var) {
        Integer valueOf = Integer.valueOf(v(fc7Var));
        fc7 fc7Var2 = (fc7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (fc7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        fc7[] fc7VarArr = {fc7Var2, fc7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = fc7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (l21.a) {
            zf4.b("local transcription of msg_id=" + fc7Var.i1() + " stopped");
        }
        xw7.f(fc7Var2.K1).k(xw7.C1, fc7Var2);
    }

    public static void C(fc7 fc7Var, rd2 rd2Var) {
        int i = fc7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(fc7Var));
        R.put(valueOf, fc7Var);
        U.put(valueOf, fc7Var);
        uf4.I(i);
        File P2 = uf4.P(fc7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(fc7Var, P2.getAbsolutePath());
            return;
        }
        String t = uf4.t(null, fc7Var.I0());
        xw7 f = xw7.f(i);
        qfc qfcVar = new qfc(t, f, fc7Var, rd2Var);
        f.a(qfcVar, xw7.a2);
        f.a(qfcVar, xw7.b2);
        V.put(valueOf, new pfc(f, qfcVar, (byte) 0));
        uf4.I(i).a0(fc7Var.I0(), fc7Var, 3, 0);
    }

    public static void D(fc7 fc7Var, String str) {
        boolean z;
        int i = fc7Var.K1;
        long E0 = fc7.E0(fc7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final ue3 w0 = DictationAsr.w0(iq3.g(E0));
        if (l21.a) {
            zf4.b("local transcription of msg_id=" + fc7Var.i1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(fc7Var));
        lp3 y = DictationAsr.y(i, E0, fc7Var);
        HashMap hashMap = V;
        rfc rfcVar = new rfc(valueOf, fc7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        np3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                np3 np3Var = k0[i2];
                if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
        if (w0 != null && !DictationAsr.S((np3) w0.b) && DictationAsr.N((np3) w0.b)) {
            DictationAsr.O0((np3) w0.b, false, new op3() {
                @Override
                public final void a(boolean z2) {
                    ue3 ue3Var = ue3.this;
                    np3[] np3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new bp3(ue3Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new di7(str, zArr, rfcVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new sn1(zArr, (byte) 2));
    }

    public static void E(final fc7 fc7Var, boolean z, final rd2 rd2Var) {
        String str;
        if (fc7Var != null && fc7Var.k != null && fc7Var.z4()) {
            final int i = fc7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer o1 = pk7.u1(i).o1(fc7Var.k.peer_id);
            final long m = qi3.m(o1);
            TLRPC.Message message = fc7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                message.voiceTranscriptionExpanded = true;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(fc7Var))) {
                    u(fc7Var);
                    fc7Var.k.voiceTranscriptionOpen = true;
                    en7.a0(i).h2(m, i2, fc7Var.k);
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            fc7 fc7Var2 = fc7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    xw7 f = xw7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, fc7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    xw7.f(i4).k(118, fc7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(fc7Var)) {
                    ue3 w0 = DictationAsr.w0(iq3.g(fc7.E0(fc7Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((np3) w0.b)) {
                            str = w0.s();
                        } else {
                            C(fc7Var, rd2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(fc7Var, str);
                    return;
                } else if (m(fc7Var)) {
                    r(fc7Var);
                    return;
                } else {
                    if (l21.a) {
                        zf4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLMethod_messages_transcribeAudio tLMethod_messages_transcribeAudio = new TLMethod_messages_transcribeAudio();
                    tLMethod_messages_transcribeAudio.peer = o1;
                    tLMethod_messages_transcribeAudio.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(fc7Var));
                    R.put(valueOf, fc7Var);
                    T.remove(valueOf);
                    if (!znc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = tfc.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (l21.a) {
                                    zf4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            rd2 rd2Var2 = rd2Var;
                            fc7 fc7Var2 = fc7Var;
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
                                    pk7 u1 = pk7.u1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != u1.L3) {
                                        u1.L3 = i6;
                                        u1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", u1.L3).apply();
                                    }
                                    pk7 u12 = pk7.u1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != u12.K3) {
                                        u12.K3 = i7;
                                        u12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", u12.K3).apply();
                                        bm.g3(new cg7(u12, (byte) 9));
                                    }
                                    bm.g3(new ijb(rd2Var2, tL_messages_transcribedAudio, (byte) 29));
                                }
                                HashMap hashMap = tfc.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    tfc.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), fc7Var2);
                                fc7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                pk7 u13 = pk7.u1(i5);
                                if (u13.L3 != 0) {
                                    u13.L3 = 0;
                                    u13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", u13.L3).apply();
                                }
                                pk7 u14 = pk7.u1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != u14.K3) {
                                    u14.K3 = intValue;
                                    u14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", u14.K3).apply();
                                    bm.g3(new cg7(u14, (byte) 9));
                                }
                                bm.g3(new h6c(fc7Var2, rd2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            tfc.u(fc7Var2);
                            TLRPC.Message message2 = fc7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (l21.a) {
                                zf4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            en7 a0 = en7.a0(i5);
                            a0.a.b(new h00(a0, i4, m, fc7Var2.k, str5, (byte) 6));
                            if (z2) {
                                bm.h3(new lfc(fc7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(fc7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(fc7Var)));
            }
            TLRPC.Message message2 = fc7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            en7.a0(i).h2(m, i2, fc7Var.k);
            bm.g3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    fc7 fc7Var2 = fc7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            xw7 f = xw7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, fc7Var2, null, null, bool, bool);
                            return;
                        default:
                            xw7.f(i4).k(118, fc7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(fc7 fc7Var) {
        if (fc7Var != null) {
            int i = fc7Var.K1;
            if ((fc7.b5(fc7Var.k) || fc7Var.q4()) && ((m(fc7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && fc7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = t7f.a(f, 0.0f, 1.0f);
        float a2 = t7f.a(f2, 0.0f, 1.0f) - a;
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
            float a = t7f.a(f, 0.0f, 1.0f);
            float a2 = t7f.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(bm.Y1(a, i, i3), bm.Y1(a, i2, i4));
            path.lineTo(bm.Y1(a2, i, i3), bm.Y1(a2, i2, i4));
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

    public static boolean e(fc7 fc7Var) {
        if (fc7Var != null) {
            int i = fc7Var.K1;
            if (fc7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                pk7 u1 = pk7.u1(i);
                if (!l(fc7Var)) {
                    if (u1.J3 > 0 && fc7Var.P0() <= u1.n4.e2.f()) {
                        if (u1.K3 == 0 || connectionsManager.getCurrentTime() > u1.K3 || u1.L3 > 0) {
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

    public static void f(fc7 fc7Var) {
        if (k(fc7Var)) {
            int i = fc7Var.K1;
            Integer valueOf = Integer.valueOf(v(fc7Var));
            TLRPC.Message message = fc7Var.k;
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
            en7 a0 = en7.a0(i);
            a0.a.b(new h00(a0, fc7Var.i1(), fc7.E0(fc7Var.k), message, (Object) null, (byte) 6));
            if (l21.a) {
                zf4.b("server transcription of msg_id=" + fc7Var.i1() + " pending while on-device now: transcribing on the device");
            }
            ue3 w0 = DictationAsr.w0(iq3.g(fc7.E0(fc7Var.k)));
            int i2 = xw7.C1;
            if (w0 != null && !DictationAsr.m0((np3) w0.b)) {
                C(fc7Var, null);
                xw7.f(i).k(i2, fc7Var);
                return;
            }
            xw7.f(i).k(i2, fc7Var, null, null, Boolean.FALSE, null);
        } else if (!n(fc7Var)) {
        } else {
            E(fc7Var, false, null);
        }
    }

    public static boolean h(fc7 fc7Var, long j, String str) {
        fc7 fc7Var2;
        fc7 fc7Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                fc7Var2 = (fc7) Q.remove(Long.valueOf(j));
            } else {
                fc7Var2 = null;
            }
            if (fc7Var == null) {
                fc7Var3 = fc7Var2;
            } else {
                fc7Var3 = fc7Var;
            }
            if (fc7Var3 != null && fc7Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(fc7Var3)));
                }
                TLRPC.Message message = fc7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                en7 a0 = en7.a0(fc7Var3.K1);
                a0.a.b(new h00(a0, fc7Var3.i1(), fc7.E0(fc7Var3.k), fc7Var3.k, str, (byte) 6));
                bm.g3(new lfc(fc7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        pk7 u1 = pk7.u1(i);
        if (u1.J3 <= 0) {
            return 0;
        }
        if (u1.K3 != 0 && connectionsManager.getCurrentTime() <= u1.K3) {
            return u1.L3;
        }
        return u1.J3;
    }

    public static boolean k(fc7 fc7Var) {
        if (fc7Var != null && fc7Var.k != null && F(fc7Var) && !m(fc7Var)) {
            TLRPC.Message message = fc7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(fc7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(fc7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(fc7 fc7Var) {
        if (fc7Var != null && fc7Var.k != null) {
            pk7 u1 = pk7.u1(fc7Var.K1);
            TLRPC.Chat M0 = u1.M0(Long.valueOf(fc7Var.y0()));
            if (bf2.n0(M0) && M0.level >= u1.n4.o2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(fc7 fc7Var) {
        if (fc7Var != null && qi3.B(fc7.E0(fc7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(fc7 fc7Var) {
        TLRPC.Message message;
        if (fc7Var != null && (message = fc7Var.k) != null && ((fc7.b5(message) || fc7Var.q4()) && fc7Var.z4())) {
            TLRPC.Message message2 = fc7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(fc7Var) && ((znc.h(fc7Var.K1).p() || e(fc7Var)) && !o(fc7Var))) {
                return true;
            }
        }
        if (k(fc7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(fc7 fc7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(fc7Var) && !R.containsKey(Integer.valueOf(v(fc7Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && fc7Var != null && (message = fc7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(fc7 fc7Var) {
        if (fc7Var.q4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(fc7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        rd1 rd1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (rd1Var = X) != null) {
            rd1Var.e();
            X = null;
        }
    }

    public static void r(fc7 fc7Var) {
        q(Integer.valueOf(v(fc7Var)));
        U.remove(Integer.valueOf(v(fc7Var)));
        V.remove(Integer.valueOf(v(fc7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(fc7Var)));
        }
        if (l21.a) {
            zf4.b("local transcription of msg_id=" + fc7Var.i1() + " failed");
        }
        xw7.f(fc7Var.K1).k(xw7.C1, fc7Var);
    }

    public static void s(fc7 fc7Var, String str) {
        r(fc7Var);
        if (l21.a) {
            zf4.b("local transcription of msg_id=" + fc7Var.i1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new m0b(str));
        }
    }

    public static void u(fc7 fc7Var) {
        if (fc7Var != null && !p(fc7Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(fc7Var)));
        }
    }

    public static int v(fc7 fc7Var) {
        if (fc7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(fc7Var.K1), Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()));
    }

    public static void z(fc7 fc7Var, boolean z) {
        TLRPC.Message message = fc7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            en7.a0(fc7Var.K1).h2(fc7.E0(fc7Var.k), fc7Var.i1(), fc7Var.k);
            if (z) {
                bm.g3(new bu1(fc7Var, (byte) 4));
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
        this.v.set(rect.left - bm.M(8.0f), rect.top - bm.M(8.0f), bm.M(8.0f) + rect.right, bm.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = bm.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f5 = this.F;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            yd2 yd2Var = ((fd2) this).Y.a;
            yd2Var.O3();
            if (yd2Var.T5.b6()) {
                g2 = yd2Var.d2(1.0f, 1);
            } else {
                g2 = yd2Var.g2("paintChatTimeBackground");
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
        tx9 tx9Var = this.q;
        if (tx9Var != null) {
            tx9Var.setBounds(rect);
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
                sb4 sb4Var = this.C;
                fArr[1] = (sb4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (sb4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            cd9 cd9Var = this.n;
            cd9Var.setAlpha((int) (this.m * f));
            cd9Var.draw(canvas);
        } else {
            cd9 cd9Var2 = this.p;
            cd9Var2.setAlpha((int) (this.o * f));
            cd9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float e = this.j.e(z);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(bm.M(18.0f), bm.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, -bm.M(0.4f), bm.M(6.666f), bm.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, bm.M(3.33f), bm.M(6.666f), bm.M(8.33f));
            canvas.drawRoundRect(rectF2, bm.M(1.33f), bm.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - bm.p) > 0.1f) {
                this.M = bm.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(bm.M(1.66f), bm.M(3.33f));
                this.N.lineTo(bm.M(1.66f), bm.M(2.0f));
                rectF2.set(bm.M(1.66f), bm.M(0.33f), bm.M(4.99f), bm.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, c);
                this.N.lineTo(bm.M(5.0f), bm.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(bm.M(f3));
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
        yd2 yd2Var = this.r;
        if (yd2Var != null) {
            this.w = false;
            fc7 messageObject = yd2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                tx9 tx9Var = this.q;
                if (tx9Var != null) {
                    tx9Var.setState(StateSet.NOTHING);
                    yd2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                en7.a0(i).h2(fc7.E0(messageObject.k), messageObject.i1(), messageObject.k);
                xw7 f = xw7.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(xw7.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(yd2Var.getMessageObject()) || F(yd2Var.getMessageObject())) && yd2Var.getMessageObject().z4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            tx9 tx9Var2 = this.q;
            if (tx9Var2 != null) {
                tx9Var2.setState(StateSet.NOTHING);
                yd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(yd2Var.getMessageObject()) && !F(yd2Var.getMessageObject()) && (yd2Var.getMessageObject() == null || yd2Var.getMessageObject().k == null || TextUtils.isEmpty(yd2Var.getMessageObject().k.voiceTranscription))) {
                        if (yd2Var.getDelegate() != null) {
                            if (pk7.u1(yd2Var.d6).J3 > 0) {
                                yd2Var.getDelegate().d0(3);
                                return;
                            } else {
                                yd2Var.getDelegate().d0(0);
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
        t9a t9aVar = this.s;
        if (!t9aVar.z && z && t9aVar.B.c <= 0.0f) {
            t9aVar.A = SystemClock.elapsedRealtime();
        }
        t9aVar.z = z;
        yd2 yd2Var = t9aVar.n;
        if (yd2Var != null) {
            yd2Var.invalidate();
        }
        gn gnVar = this.l;
        if (!z2) {
            gnVar.g(this.k, true);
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
            this.j.g(z, true);
        }
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((fd2) this).Y.a.T2 = true;
        }
        this.z = z;
        cd9 cd9Var = this.p;
        cd9 cd9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    cd9Var2.I(0);
                    cd9Var.I(0);
                    cd9Var.start();
                }
            } else if (z3) {
                this.y = true;
                cd9Var.I(0);
                cd9Var2.I(0);
                cd9Var2.start();
            }
        } else {
            this.y = z;
            cd9Var2.stop();
            cd9Var.stop();
            cd9Var2.I(0);
            cd9Var.I(0);
        }
        yd2 yd2Var = this.r;
        if (yd2Var != null) {
            yd2Var.invalidate();
        }
    }
}
