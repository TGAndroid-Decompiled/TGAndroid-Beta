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
public abstract class gbc {
    public static HashMap P;
    public static HashMap Q;
    public static ArrayList R;
    public static rd1 W;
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
    public final ia9 n;
    public int o;
    public final ia9 p;
    public pg0 q;
    public final vd2 r;
    public final u6a s;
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
    public final fb4 B = new fb4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public gbc(vd2 vd2Var, u6a u6aVar) {
        boolean z = false;
        this.r = vd2Var;
        this.s = u6aVar;
        Rect rect = new Rect(0, 0, bm.M(30.0f), bm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(bm.M(8.0f), bm.M(8.0f));
        ia9 ia9Var = new ia9(2131624300, bm.M(26.0f), bm.M(26.0f));
        this.p = ia9Var;
        ia9Var.I(0);
        ia9Var.setCallback(vd2Var);
        ia9Var.O(19, new Runnable(this) {
            public final gbc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gbc gbcVar = this.b;
                switch (b) {
                    case 0:
                        gbcVar.p.stop();
                        ia9 ia9Var2 = gbcVar.n;
                        ia9Var2.stop();
                        gbcVar.z = true;
                        gbcVar.y = true;
                        ia9Var2.I(0);
                        return;
                    default:
                        gbcVar.n.stop();
                        ia9 ia9Var3 = gbcVar.p;
                        ia9Var3.stop();
                        gbcVar.z = false;
                        gbcVar.y = false;
                        ia9Var3.I(0);
                        return;
                }
            }
        });
        ia9Var.F(true);
        ia9 ia9Var2 = new ia9(2131624299, bm.M(26.0f), bm.M(26.0f));
        this.n = ia9Var2;
        ia9Var2.I(0);
        ia9Var2.setCallback(vd2Var);
        ia9Var2.N(vd2Var);
        ia9Var2.O(19, new Runnable(this) {
            public final gbc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gbc gbcVar = this.b;
                switch (b) {
                    case 0:
                        gbcVar.p.stop();
                        ia9 ia9Var22 = gbcVar.n;
                        ia9Var22.stop();
                        gbcVar.z = true;
                        gbcVar.y = true;
                        ia9Var22.I(0);
                        return;
                    default:
                        gbcVar.n.stop();
                        ia9 ia9Var3 = gbcVar.p;
                        ia9Var3.stop();
                        gbcVar.z = false;
                        gbcVar.y = false;
                        ia9Var3.I(0);
                        return;
                }
            }
        });
        ia9Var2.F(true);
        this.y = false;
        this.z = false;
        if (vd2Var.getMessageObject() != null && njc.h(vd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        t63 t63Var = t63.h;
        this.l = new gn(250L, vd2Var, t63Var);
        this.j = new gn(250L, vd2Var, t63Var);
    }

    public static boolean A(pa7 pa7Var) {
        if (pa7Var != null) {
            int i = pa7Var.K1;
            if (pa7Var.k == null || l(pa7Var) || F(pa7Var) || !TextUtils.isEmpty(pa7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            xi7 s1 = xi7.s1(i);
            if (!njc.h(i).p() && s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3 && s1.L3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(pa7 pa7Var) {
        Integer valueOf = Integer.valueOf(v(pa7Var));
        pa7 pa7Var2 = (pa7) T.remove(valueOf);
        Runnable runnable = (Runnable) U.remove(valueOf);
        q(valueOf);
        if (pa7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        pa7[] pa7VarArr = {pa7Var2, pa7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = pa7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (o21.a) {
            mf4.b("local transcription of msg_id=" + pa7Var.f1() + " stopped");
        }
        dv7.f(pa7Var2.K1).k(dv7.C1, pa7Var2);
    }

    public static void C(pa7 pa7Var, pd2 pd2Var) {
        int i = pa7Var.K1;
        if (Q == null) {
            Q = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(pa7Var));
        Q.put(valueOf, pa7Var);
        T.put(valueOf, pa7Var);
        hf4.H(i);
        File O2 = hf4.O(pa7Var.k, false, true);
        if (O2 != null && O2.exists()) {
            D(pa7Var, O2.getAbsolutePath());
            return;
        }
        String s = hf4.s(null, pa7Var.F0());
        dv7 f = dv7.f(i);
        dbc dbcVar = new dbc(s, f, pa7Var, pd2Var);
        f.a(dbcVar, dv7.a2);
        f.a(dbcVar, dv7.b2);
        U.put(valueOf, new rqb(f, dbcVar, (byte) 18));
        hf4.H(i).Z(pa7Var.F0(), pa7Var, 3, 0);
    }

    public static void D(pa7 pa7Var, String str) {
        int i = pa7Var.K1;
        long B0 = pa7.B0(pa7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xo3 h0 = DictationAsr.h0(rp3.e(B0));
        if (o21.a) {
            mf4.b("local transcription of msg_id=" + pa7Var.f1() + " with " + h0);
        }
        Integer valueOf = Integer.valueOf(v(pa7Var));
        HashMap hashMap = U;
        ebc ebcVar = new ebc(valueOf, pa7Var, i, B0, elapsedRealtime);
        boolean z = false;
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        vo3[] W2 = DictationAsr.W();
        int length = W2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            vo3 vo3Var = W2[i2];
            if (DictationAsr.B(vo3Var) && DictationAsr.I(vo3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        new Thread(new np1(str, zArr, ebcVar, h0, (byte) 14), "DictationAsrFile").start();
        hashMap.put(valueOf, new ao1(zArr, (byte) 2));
    }

    public static void E(final pa7 pa7Var, boolean z, final pd2 pd2Var) {
        String str;
        if (pa7Var != null && pa7Var.k != null && pa7Var.q4()) {
            final int i = pa7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.InputPeer m1 = xi7.s1(i).m1(pa7Var.k.peer_id);
            final long m = gi3.m(m1);
            TLRPC.Message message = pa7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(pa7Var))) {
                    u(pa7Var);
                    pa7Var.k.voiceTranscriptionOpen = true;
                    ml7 a0 = ml7.a0(i);
                    a0.a.b(new sd7(a0, i2, m, pa7Var.k, (byte) 11));
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            pa7 pa7Var2 = pa7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    dv7 f = dv7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, pa7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    dv7.f(i4).k(118, pa7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(pa7Var)) {
                    xo3 h0 = DictationAsr.h0(rp3.e(pa7.B0(pa7Var.k)));
                    if (h0 != null) {
                        if (DictationAsr.Y((vo3) h0.b)) {
                            str = h0.t();
                        } else {
                            C(pa7Var, pd2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(pa7Var, str);
                    return;
                } else if (m(pa7Var)) {
                    r(pa7Var);
                    return;
                } else {
                    if (o21.a) {
                        mf4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    TLRPC.TL_messages_transcribeAudio tL_messages_transcribeAudio = new TLRPC.TL_messages_transcribeAudio();
                    tL_messages_transcribeAudio.peer = m1;
                    tL_messages_transcribeAudio.msg_id = i2;
                    if (Q == null) {
                        Q = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(pa7Var));
                    Q.put(valueOf, pa7Var);
                    S.remove(valueOf);
                    if (!njc.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tL_messages_transcribeAudio, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = gbc.S.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (o21.a) {
                                    mf4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof TLRPC.TL_messages_transcribedAudio;
                            int i5 = i;
                            pd2 pd2Var2 = pd2Var;
                            pa7 pa7Var2 = pa7Var;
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
                                    xi7 s1 = xi7.s1(i5);
                                    int i6 = tL_messages_transcribedAudio.trial_remains_num;
                                    if (i6 != s1.L3) {
                                        s1.L3 = i6;
                                        s1.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s1.L3).apply();
                                    }
                                    xi7 s12 = xi7.s1(i5);
                                    int i7 = tL_messages_transcribedAudio.trial_remains_until_date;
                                    if (i7 != s12.K3) {
                                        s12.K3 = i7;
                                        s12.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s12.K3).apply();
                                        bm.f3(new je7(s12, (byte) 8));
                                    }
                                    bm.f3(new rqb(pd2Var2, tL_messages_transcribedAudio, (byte) 17));
                                }
                                HashMap hashMap = gbc.P;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    gbc.P = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), pa7Var2);
                                pa7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                xi7 s13 = xi7.s1(i5);
                                if (s13.L3 != 0) {
                                    s13.L3 = 0;
                                    s13.a4.edit().putInt("transcribeAudioTrialCurrentNumber", s13.L3).apply();
                                }
                                xi7 s14 = xi7.s1(i5);
                                int intValue = Utilities.z(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != s14.K3) {
                                    s14.K3 = intValue;
                                    s14.a4.edit().putInt("transcribeAudioTrialCooldownUntil", s14.K3).apply();
                                    bm.f3(new je7(s14, (byte) 8));
                                }
                                bm.f3(new u1c(pa7Var2, pd2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            gbc.u(pa7Var2);
                            TLRPC.Message message2 = pa7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (o21.a) {
                                mf4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            ml7 a02 = ml7.a0(i5);
                            a02.a.b(new g00(a02, i4, m, pa7Var2.k, str5, (byte) 6));
                            if (z2) {
                                bm.g3(new zac(pa7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(pa7Var);
            HashMap hashMap = Q;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(pa7Var)));
            }
            pa7Var.k.voiceTranscriptionOpen = false;
            ml7 a02 = ml7.a0(i);
            a02.a.b(new sd7(a02, i2, m, pa7Var.k, (byte) 11));
            bm.f3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    pa7 pa7Var2 = pa7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            dv7 f = dv7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, pa7Var2, null, null, bool, bool);
                            return;
                        default:
                            dv7.f(i4).k(118, pa7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(pa7 pa7Var) {
        if (pa7Var != null) {
            int i = pa7Var.K1;
            if ((pa7.R4(pa7Var.k) || pa7Var.h4()) && ((m(pa7Var) || DictationAsr.G(i)) && DictationAsr.H(i) && pa7Var.M0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = r2f.a(f, 0.0f, 1.0f);
        float a2 = r2f.a(f2, 0.0f, 1.0f) - a;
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
            float a = r2f.a(f, 0.0f, 1.0f);
            float a2 = r2f.a(f2, 0.0f, 1.0f);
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

    public static boolean e(pa7 pa7Var) {
        if (pa7Var != null) {
            int i = pa7Var.K1;
            if (pa7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                xi7 s1 = xi7.s1(i);
                if (!l(pa7Var)) {
                    if (s1.J3 > 0 && pa7Var.M0() <= s1.n4.a2.f()) {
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

    public static void f(pa7 pa7Var) {
        if (k(pa7Var)) {
            int i = pa7Var.K1;
            Integer valueOf = Integer.valueOf(v(pa7Var));
            TLRPC.Message message = pa7Var.k;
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
            ml7 a0 = ml7.a0(i);
            a0.a.b(new g00(a0, pa7Var.f1(), pa7.B0(pa7Var.k), message, (Object) null, (byte) 6));
            if (o21.a) {
                mf4.b("server transcription of msg_id=" + pa7Var.f1() + " pending while on-device now: transcribing on the device");
            }
            xo3 h0 = DictationAsr.h0(rp3.e(pa7.B0(pa7Var.k)));
            int i2 = dv7.C1;
            if (h0 != null && !DictationAsr.Y((vo3) h0.b)) {
                C(pa7Var, null);
                dv7.f(i).k(i2, pa7Var);
                return;
            }
            dv7.f(i).k(i2, pa7Var, null, null, Boolean.FALSE, null);
        } else if (!n(pa7Var)) {
        } else {
            E(pa7Var, false, null);
        }
    }

    public static boolean h(pa7 pa7Var, long j, String str) {
        pa7 pa7Var2;
        pa7 pa7Var3;
        try {
            HashMap hashMap = P;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                pa7Var2 = (pa7) P.remove(Long.valueOf(j));
            } else {
                pa7Var2 = null;
            }
            if (pa7Var == null) {
                pa7Var3 = pa7Var2;
            } else {
                pa7Var3 = pa7Var;
            }
            if (pa7Var3 != null && pa7Var3.k != null) {
                HashMap hashMap2 = Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(pa7Var3)));
                }
                TLRPC.Message message = pa7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                ml7 a0 = ml7.a0(pa7Var3.K1);
                a0.a.b(new g00(a0, pa7Var3.f1(), pa7.B0(pa7Var3.k), pa7Var3.k, str, (byte) 6));
                bm.f3(new zac(pa7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        xi7 s1 = xi7.s1(i);
        if (s1.J3 <= 0) {
            return 0;
        }
        if (s1.K3 != 0 && connectionsManager.getCurrentTime() <= s1.K3) {
            return s1.L3;
        }
        return s1.J3;
    }

    public static boolean k(pa7 pa7Var) {
        if (pa7Var != null && pa7Var.k != null && F(pa7Var) && !m(pa7Var)) {
            TLRPC.Message message = pa7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!T.containsKey(Integer.valueOf(v(pa7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(pa7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(pa7 pa7Var) {
        if (pa7Var != null && pa7Var.k != null) {
            xi7 s1 = xi7.s1(pa7Var.K1);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(pa7Var.x0()));
            if (we2.n0(M0) && M0.level >= s1.n4.k2.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean m(pa7 pa7Var) {
        if (pa7Var != null && gi3.B(pa7.B0(pa7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(pa7 pa7Var) {
        TLRPC.Message message;
        if (pa7Var != null && (message = pa7Var.k) != null && ((pa7.R4(message) || pa7Var.h4()) && pa7Var.q4())) {
            TLRPC.Message message2 = pa7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(pa7Var) && ((njc.h(pa7Var.K1).p() || e(pa7Var)) && !o(pa7Var))) {
                return true;
            }
        }
        if (k(pa7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(pa7 pa7Var) {
        TLRPC.Message message;
        HashMap hashMap = Q;
        if (hashMap == null || (!hashMap.containsValue(pa7Var) && !Q.containsKey(Integer.valueOf(v(pa7Var))))) {
            HashMap hashMap2 = P;
            if (hashMap2 != null && pa7Var != null && (message = pa7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(pa7 pa7Var) {
        if (R != null) {
            if (!pa7Var.h4() || R.contains(Integer.valueOf(v(pa7Var)))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void q(Integer num) {
        rd1 rd1Var;
        HashMap hashMap = V;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (rd1Var = W) != null) {
            rd1Var.e();
            W = null;
        }
    }

    public static void r(pa7 pa7Var) {
        q(Integer.valueOf(v(pa7Var)));
        T.remove(Integer.valueOf(v(pa7Var)));
        U.remove(Integer.valueOf(v(pa7Var)));
        HashMap hashMap = Q;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(pa7Var)));
        }
        if (o21.a) {
            mf4.b("local transcription of msg_id=" + pa7Var.f1() + " failed");
        }
        dv7.f(pa7Var.K1).k(dv7.C1, pa7Var);
    }

    public static void s(pa7 pa7Var, String str) {
        r(pa7Var);
        if (o21.a) {
            mf4.b("local transcription of msg_id=" + pa7Var.f1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            S2.presentFragment(new fxa(str));
        }
    }

    public static void u(pa7 pa7Var) {
        if (pa7Var != null && !p(pa7Var)) {
            ArrayList arrayList = R;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                R = arrayList;
            }
            arrayList.add(Integer.valueOf(v(pa7Var)));
        }
    }

    public static int v(pa7 pa7Var) {
        if (pa7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(pa7Var.K1), Long.valueOf(pa7.B0(pa7Var.k)), Integer.valueOf(pa7Var.f1()));
    }

    public static void z(pa7 pa7Var, boolean z) {
        TLRPC.Message message = pa7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            ml7 a0 = ml7.a0(pa7Var.K1);
            long B0 = pa7.B0(pa7Var.k);
            a0.a.b(new sd7(a0, pa7Var.f1(), B0, pa7Var.k, (byte) 11));
            if (z) {
                bm.f3(new mu1(pa7Var, (byte) 4));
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
        Paint b2;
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
        if (f6 > 0.0f) {
            vd2 vd2Var = ((dd2) this).X.a;
            if (vd2Var.S5.Q5()) {
                b2 = vd2Var.b2("paintChatActionBackground");
            } else {
                b2 = vd2Var.b2("paintChatTimeBackground");
            }
            int alpha = b2.getAlpha();
            b2.setAlpha((int) (alpha * f6));
            vd2Var.x();
            canvas.drawRect(rect, b2);
            if (b2 == vd2Var.b2("paintChatActionBackground") && vd2Var.h2()) {
                int alpha2 = nwb.h2.getAlpha();
                nwb.h2.setAlpha((int) (alpha2 * f6));
                canvas.drawRect(rect, nwb.h2);
                nwb.h2.setAlpha(alpha2);
            }
            b2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha3 = paint.getAlpha();
            this.f.setAlpha((int) (alpha3 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha3);
        }
        pg0 pg0Var = this.q;
        if (pg0Var != null) {
            pg0Var.setBounds(rect);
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
            float f7 = ((float) (1520 * j)) / 5400.0f;
            fArr2[0] = f7 - 20.0f;
            fArr2[1] = f7;
            int i2 = 0;
            while (true) {
                fArr = this.N;
                if (i2 >= 4) {
                    break;
                }
                char c3 = c2;
                fb4 fb4Var = this.B;
                fArr[1] = (fb4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.N;
                fArr3[c3] = (fb4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
                i2++;
                c2 = c3;
            }
            c = c2;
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
            this.g.setStrokeWidth(bm.M(1.5f));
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
        canvas.translate(bm.M(-13.0f) + rect.centerX(), bm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, bm.M(26.0f), bm.M(26.0f), 255, 31);
        if (this.y) {
            ia9 ia9Var = this.n;
            ia9Var.setAlpha((int) (this.m * f));
            ia9Var.draw(canvas);
        } else {
            ia9 ia9Var2 = this.p;
            ia9Var2.setAlpha((int) (this.o * f));
            ia9Var2.draw(canvas);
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
        vd2 vd2Var = this.r;
        if (vd2Var != null) {
            this.w = false;
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(vd2Var.getMessageObject()) || F(vd2Var.getMessageObject())) && vd2Var.getMessageObject().q4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            pg0 pg0Var = this.q;
            if (pg0Var != null) {
                pg0Var.setState(StateSet.NOTHING);
                vd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(vd2Var.getMessageObject()) && !F(vd2Var.getMessageObject()) && (vd2Var.getMessageObject() == null || vd2Var.getMessageObject().k == null || TextUtils.isEmpty(vd2Var.getMessageObject().k.voiceTranscription))) {
                        if (vd2Var.getDelegate() != null) {
                            if (xi7.s1(vd2Var.c6).J3 > 0) {
                                vd2Var.getDelegate().X(3);
                                return;
                            } else {
                                vd2Var.getDelegate().X(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(vd2Var.getMessageObject(), z3, vd2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(vd2Var.getMessageObject(), z3, vd2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        u6a u6aVar = this.s;
        if (!u6aVar.z && z && u6aVar.B.c <= 0.0f) {
            u6aVar.A = SystemClock.elapsedRealtime();
        }
        u6aVar.z = z;
        vd2 vd2Var = u6aVar.n;
        if (vd2Var != null) {
            vd2Var.invalidate();
        }
        gn gnVar = this.l;
        if (!z2) {
            gnVar.f(this.k, true);
        } else if (gnVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        vd2 vd2Var2 = this.r;
        if (vd2Var2 != null) {
            vd2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        vd2 vd2Var;
        if (this.i != z && (vd2Var = this.r) != null) {
            vd2Var.invalidate();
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
            ((dd2) this).X.a.S2 = true;
        }
        this.z = z;
        ia9 ia9Var = this.p;
        ia9 ia9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    ia9Var2.I(0);
                    ia9Var.I(0);
                    ia9Var.start();
                }
            } else if (z3) {
                this.y = true;
                ia9Var.I(0);
                ia9Var2.I(0);
                ia9Var2.start();
            }
        } else {
            this.y = z;
            ia9Var2.stop();
            ia9Var.stop();
            ia9Var2.I(0);
            ia9Var.I(0);
        }
        vd2 vd2Var = this.r;
        if (vd2Var != null) {
            vd2Var.invalidate();
        }
    }
}
