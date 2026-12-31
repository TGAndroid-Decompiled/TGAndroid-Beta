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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public abstract class k9f {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static id1 X;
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
    public final un j;
    public boolean k;
    public final un l;
    public int m;
    public final a79 n;
    public int o;
    public final a79 p;
    public rq9 q;
    public final hc2 r;
    public final y2a s;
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
    public final pa4 C = new pa4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public k9f(hc2 hc2Var, y2a y2aVar) {
        boolean z = false;
        this.r = hc2Var;
        this.s = y2aVar;
        Rect rect = new Rect(0, 0, pm.M(30.0f), pm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(pm.M(8.0f), pm.M(8.0f));
        a79 a79Var = new a79(2131624314, pm.M(26.0f), pm.M(26.0f));
        this.p = a79Var;
        a79Var.I(0);
        a79Var.setCallback(hc2Var);
        a79Var.O(19, new Runnable(this) {
            public final k9f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                k9f k9fVar = this.b;
                switch (b) {
                    case 0:
                        k9fVar.p.stop();
                        a79 a79Var2 = k9fVar.n;
                        a79Var2.stop();
                        k9fVar.z = true;
                        k9fVar.y = true;
                        a79Var2.I(0);
                        return;
                    default:
                        k9fVar.n.stop();
                        a79 a79Var3 = k9fVar.p;
                        a79Var3.stop();
                        k9fVar.z = false;
                        k9fVar.y = false;
                        a79Var3.I(0);
                        return;
                }
            }
        });
        a79Var.F(true);
        a79 a79Var2 = new a79(2131624313, pm.M(26.0f), pm.M(26.0f));
        this.n = a79Var2;
        a79Var2.I(0);
        a79Var2.setCallback(hc2Var);
        a79Var2.N(hc2Var);
        a79Var2.O(19, new Runnable(this) {
            public final k9f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                k9f k9fVar = this.b;
                switch (b) {
                    case 0:
                        k9fVar.p.stop();
                        a79 a79Var22 = k9fVar.n;
                        a79Var22.stop();
                        k9fVar.z = true;
                        k9fVar.y = true;
                        a79Var22.I(0);
                        return;
                    default:
                        k9fVar.n.stop();
                        a79 a79Var3 = k9fVar.p;
                        a79Var3.stop();
                        k9fVar.z = false;
                        k9fVar.y = false;
                        a79Var3.I(0);
                        return;
                }
            }
        });
        a79Var2.F(true);
        this.y = false;
        this.z = false;
        if (hc2Var.getMessageObject() != null && zhf.h(hc2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        t43 t43Var = t43.h;
        this.l = new un(250L, hc2Var, t43Var);
        this.j = new un(250L, hc2Var, t43Var);
    }

    public static boolean A(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if (z77Var.k == null || l(z77Var) || F(z77Var) || !TextUtils.isEmpty(z77Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            gg7 w1 = gg7.w1(i);
            if (!zhf.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(z77 z77Var) {
        Integer valueOf = Integer.valueOf(v(z77Var));
        z77 z77Var2 = (z77) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (z77Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        z77[] z77VarArr = {z77Var2, z77Var};
        for (int i = 0; i < 2; i++) {
            fac facVar = z77VarArr[i].k;
            if (facVar != null && facVar.voiceTranscriptionLocal && !facVar.voiceTranscriptionFinal) {
                facVar.voiceTranscription = null;
                facVar.voiceTranscriptionWords = null;
                facVar.voiceTranscriptionLocal = false;
                facVar.voiceTranscriptionOpen = false;
            }
        }
        if (n21.a) {
            qe4.b("local transcription of msg_id=" + z77Var.j1() + " stopped");
        }
        ws7.f(z77Var2.K1).k(ws7.C1, z77Var2);
    }

    public static void C(z77 z77Var, ac2 ac2Var) {
        int i = z77Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(z77Var));
        R.put(valueOf, z77Var);
        U.put(valueOf, z77Var);
        le4.I(i);
        File P2 = le4.P(z77Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(z77Var, P2.getAbsolutePath());
            return;
        }
        String t = le4.t(null, z77Var.I0());
        ws7 f = ws7.f(i);
        h9f h9fVar = new h9f(t, f, z77Var, ac2Var);
        f.a(h9fVar, ws7.a2);
        f.a(h9fVar, ws7.b2);
        V.put(valueOf, new mwe(f, h9fVar, (byte) 14));
        le4.I(i).a0(z77Var.I0(), z77Var, 3, 0);
    }

    public static void D(z77 z77Var, String str) {
        boolean z;
        int i = z77Var.K1;
        long E0 = z77.E0(z77Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final oh2 w0 = DictationAsr.w0(dp3.g(E0));
        if (n21.a) {
            qe4.b("local transcription of msg_id=" + z77Var.j1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(z77Var));
        go3 y = DictationAsr.y(i, E0, z77Var);
        HashMap hashMap = V;
        i9f i9fVar = new i9f(valueOf, z77Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        io3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                io3 io3Var = k0[i2];
                if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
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
        if (w0 != null && !DictationAsr.S((io3) w0.b) && DictationAsr.N((io3) w0.b)) {
            DictationAsr.O0((io3) w0.b, false, new jo3() {
                @Override
                public final void a(boolean z2) {
                    oh2 oh2Var = oh2.this;
                    io3[] io3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new xn3(oh2Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new vd7(str, zArr, i9fVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new an1(zArr, (byte) 2));
    }

    public static void E(final z77 z77Var, boolean z, final ac2 ac2Var) {
        String str;
        if (z77Var != null && z77Var.k != null && z77Var.D4()) {
            final int i = z77Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            h4c p1 = gg7.w1(i).p1(z77Var.k.peer_id);
            final long m = nth.m(p1);
            fac facVar = z77Var.k;
            final int i2 = facVar.id;
            int i3 = 0;
            if (z) {
                facVar.voiceTranscriptionExpanded = true;
                if (facVar.voiceTranscription != null && facVar.voiceTranscriptionFinal && (!facVar.voiceTranscriptionLocal || F(z77Var))) {
                    u(z77Var);
                    z77Var.k.voiceTranscriptionOpen = true;
                    wi7.c0(i).j2(m, i2, z77Var.k);
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            z77 z77Var2 = z77Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    ws7 f = ws7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, z77Var2, null, null, bool, bool);
                                    return;
                                default:
                                    ws7.f(i4).k(118, z77Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(z77Var)) {
                    oh2 w0 = DictationAsr.w0(dp3.g(z77.E0(z77Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((io3) w0.b)) {
                            str = w0.o();
                        } else {
                            C(z77Var, ac2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(z77Var, str);
                    return;
                } else if (m(z77Var)) {
                    r(z77Var);
                    return;
                } else {
                    if (n21.a) {
                        qe4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    wi7.c0(i).j2(m, i2, z77Var.k);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = p1;
                    tLMethod.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(z77Var));
                    R.put(valueOf, z77Var);
                    T.remove(valueOf);
                    if (!zhf.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = k9f.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (n21.a) {
                                    qe4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof npd;
                            int i5 = i;
                            ac2 ac2Var2 = ac2Var;
                            z77 z77Var2 = z77Var;
                            String str3 = "";
                            if (z3) {
                                npd npdVar = (npd) tLObject;
                                String str4 = npdVar.text;
                                long j2 = npdVar.transcription_id;
                                boolean z4 = npdVar.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str4)) {
                                    if (z4) {
                                        str3 = null;
                                    }
                                } else {
                                    str3 = str4;
                                }
                                if ((npdVar.flags & 2) != 0) {
                                    gg7 w1 = gg7.w1(i5);
                                    int i6 = npdVar.trial_remains_num;
                                    if (i6 != w1.O3) {
                                        w1.O3 = i6;
                                        w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                                    }
                                    gg7 w12 = gg7.w1(i5);
                                    int i7 = npdVar.trial_remains_until_date;
                                    if (i7 != w12.N3) {
                                        w12.N3 = i7;
                                        w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                                        pm.h3(new xa7(w12, (byte) 2));
                                    }
                                    pm.h3(new mwe(ac2Var2, npdVar, (byte) 13));
                                }
                                HashMap hashMap = k9f.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    k9f.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), z77Var2);
                                z77Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (jxbVar != null && (str2 = jxbVar.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                gg7 w13 = gg7.w1(i5);
                                if (w13.O3 != 0) {
                                    w13.O3 = 0;
                                    w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                                }
                                gg7 w14 = gg7.w1(i5);
                                int intValue = Utilities.A(jxbVar.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != w14.N3) {
                                    w14.N3 = intValue;
                                    w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                                    pm.h3(new xa7(w14, (byte) 2));
                                }
                                pm.h3(new i0f(z77Var2, ac2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            k9f.u(z77Var2);
                            fac facVar2 = z77Var2.k;
                            facVar2.voiceTranscriptionOpen = true;
                            facVar2.voiceTranscriptionFinal = z2;
                            facVar2.voiceTranscriptionLocal = false;
                            facVar2.voiceTranscriptionWords = null;
                            if (n21.a) {
                                qe4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            wi7 c0 = wi7.c0(i5);
                            c0.a.b(new t00(c0, i4, m, z77Var2.k, str5, (byte) 8));
                            if (z2) {
                                pm.i3(new d9f(z77Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(z77Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(z77Var)));
            }
            fac facVar2 = z77Var.k;
            facVar2.voiceTranscriptionOpen = false;
            facVar2.voiceTranscriptionExpanded = true;
            wi7.c0(i).j2(m, i2, z77Var.k);
            pm.h3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    z77 z77Var2 = z77Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            ws7 f = ws7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, z77Var2, null, null, bool, bool);
                            return;
                        default:
                            ws7.f(i4).k(118, z77Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if ((z77.f5(z77Var.k) || z77Var.u4()) && ((m(z77Var) || DictationAsr.T(i)) && DictationAsr.U(i) && z77Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = o3i.a(f, 0.0f, 1.0f);
        float a2 = o3i.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            pm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            pm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            pm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            pm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(pm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = o3i.a(f, 0.0f, 1.0f);
            float a2 = o3i.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(pm.Y1(a, i, i3), pm.Y1(a, i2, i4));
            path.lineTo(pm.Y1(a2, i, i3), pm.Y1(a2, i2, i4));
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

    public static boolean e(z77 z77Var) {
        if (z77Var != null) {
            int i = z77Var.K1;
            if (z77Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                gg7 w1 = gg7.w1(i);
                if (l(z77Var)) {
                    return true;
                }
                if (w1.M3 > 0 && z77Var.P0() <= w1.r4.h2.f()) {
                    if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void f(z77 z77Var) {
        if (k(z77Var)) {
            int i = z77Var.K1;
            Integer valueOf = Integer.valueOf(v(z77Var));
            fac facVar = z77Var.k;
            HashMap hashMap = R;
            if (hashMap != null && hashMap.remove(valueOf) != null) {
                T.add(valueOf);
            }
            HashMap hashMap2 = Q;
            if (hashMap2 != null) {
                long j = facVar.voiceTranscriptionId;
                if (j != 0) {
                    hashMap2.remove(Long.valueOf(j));
                }
            }
            facVar.voiceTranscription = null;
            facVar.voiceTranscriptionWords = null;
            facVar.voiceTranscriptionId = 0L;
            facVar.voiceTranscriptionFinal = false;
            facVar.voiceTranscriptionOpen = false;
            wi7 c0 = wi7.c0(i);
            c0.a.b(new t00(c0, z77Var.j1(), z77.E0(z77Var.k), facVar, (Object) null, (byte) 8));
            if (n21.a) {
                qe4.b("server transcription of msg_id=" + z77Var.j1() + " pending while on-device now: transcribing on the device");
            }
            oh2 w0 = DictationAsr.w0(dp3.g(z77.E0(z77Var.k)));
            int i2 = ws7.C1;
            if (w0 != null && !DictationAsr.m0((io3) w0.b)) {
                C(z77Var, null);
                ws7.f(i).k(i2, z77Var);
                return;
            }
            ws7.f(i).k(i2, z77Var, null, null, Boolean.FALSE, null);
        } else if (!n(z77Var)) {
        } else {
            E(z77Var, false, null);
        }
    }

    public static boolean h(z77 z77Var, long j, String str) {
        z77 z77Var2;
        z77 z77Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                z77Var2 = (z77) Q.remove(Long.valueOf(j));
            } else {
                z77Var2 = null;
            }
            if (z77Var == null) {
                z77Var3 = z77Var2;
            } else {
                z77Var3 = z77Var;
            }
            if (z77Var3 != null && z77Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(z77Var3)));
                }
                fac facVar = z77Var3.k;
                facVar.voiceTranscriptionFinal = true;
                facVar.voiceTranscriptionLocal = false;
                facVar.voiceTranscriptionWords = null;
                wi7 c0 = wi7.c0(z77Var3.K1);
                c0.a.b(new t00(c0, z77Var3.j1(), z77.E0(z77Var3.k), z77Var3.k, str, (byte) 8));
                pm.h3(new d9f(z77Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        gg7 w1 = gg7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3) {
            return w1.O3;
        }
        return w1.M3;
    }

    public static boolean k(z77 z77Var) {
        if (z77Var != null && z77Var.k != null && F(z77Var) && !m(z77Var)) {
            fac facVar = z77Var.k;
            if (!facVar.voiceTranscriptionLocal && !facVar.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(z77Var)))) {
                    if (!facVar.voiceTranscriptionOpen && !o(z77Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(z77 z77Var) {
        if (z77Var != null && z77Var.k != null) {
            gg7 w1 = gg7.w1(z77Var.K1);
            iqb O0 = w1.O0(Long.valueOf(z77Var.y0()));
            if (gd2.n0(O0) && O0.level >= w1.r4.r2.f()) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(z77 z77Var) {
        if (z77Var != null && nth.B(z77.E0(z77Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(z77 z77Var) {
        fac facVar;
        if (z77Var != null && (facVar = z77Var.k) != null && ((z77.f5(facVar) || z77Var.u4()) && z77Var.D4())) {
            fac facVar2 = z77Var.k;
            if (facVar2.voiceTranscriptionOpen && facVar2.voiceTranscriptionFinal && facVar2.voiceTranscription != null && facVar2.voiceTranscriptionLocal && !F(z77Var) && ((zhf.h(z77Var.K1).p() || e(z77Var)) && !o(z77Var))) {
                return true;
            }
        }
        if (k(z77Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(z77 z77Var) {
        fac facVar;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(z77Var) && !R.containsKey(Integer.valueOf(v(z77Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && z77Var != null && (facVar = z77Var.k) != null && hashMap2.containsKey(Long.valueOf(facVar.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(z77 z77Var) {
        if (z77Var.u4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(z77Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        id1 id1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (id1Var = X) != null) {
            id1Var.b();
            X = null;
        }
    }

    public static void r(z77 z77Var) {
        q(Integer.valueOf(v(z77Var)));
        U.remove(Integer.valueOf(v(z77Var)));
        V.remove(Integer.valueOf(v(z77Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(z77Var)));
        }
        if (n21.a) {
            qe4.b("local transcription of msg_id=" + z77Var.j1() + " failed");
        }
        ws7.f(z77Var.K1).k(ws7.C1, z77Var);
    }

    public static void s(z77 z77Var, String str) {
        r(z77Var);
        if (n21.a) {
            qe4.b("local transcription of msg_id=" + z77Var.j1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new asa(str));
        }
    }

    public static void u(z77 z77Var) {
        if (z77Var != null && !p(z77Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(z77Var)));
        }
    }

    public static int v(z77 z77Var) {
        if (z77Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(z77Var.K1), Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()));
    }

    public static void z(z77 z77Var, boolean z) {
        fac facVar = z77Var.k;
        if (facVar != null) {
            facVar.voiceTranscriptionForce = true;
            wi7.c0(z77Var.K1).j2(z77.E0(z77Var.k), z77Var.j1(), z77Var.k);
            if (z) {
                pm.h3(new ft1(z77Var, (byte) 4));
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
        Paint j2;
        Rect rect = this.u;
        this.v.set(rect.left - pm.M(8.0f), rect.top - pm.M(8.0f), pm.M(8.0f) + rect.right, pm.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = pm.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f5 = this.F;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            hc2 hc2Var = ((nb2) this).Y.a;
            hc2Var.T3();
            if (hc2Var.W5.f6()) {
                j2 = hc2Var.g2(1.0f, 1);
            } else {
                j2 = hc2Var.j2("paintChatTimeBackground");
            }
            int alpha = j2.getAlpha();
            j2.setAlpha((int) (alpha * f6));
            canvas.drawRect(rect, j2);
            j2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        rq9 rq9Var = this.q;
        if (rq9Var != null) {
            rq9Var.setBounds(rect);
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
                pa4 pa4Var = this.C;
                fArr[1] = (pa4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (pa4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            this.g.setStrokeWidth(pm.M(1.5f));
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
        canvas.translate(pm.M(-13.0f) + rect.centerX(), pm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, pm.M(26.0f), pm.M(26.0f), 255, 31);
        if (this.y) {
            a79 a79Var = this.n;
            a79Var.setAlpha((int) (this.m * f));
            a79Var.draw(canvas);
        } else {
            a79 a79Var2 = this.p;
            a79Var2.setAlpha((int) (this.o * f));
            a79Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float e = this.j.e(z);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(pm.M(18.0f), pm.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, -pm.M(0.4f), pm.M(6.666f), pm.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, pm.M(2.0f), pm.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, pm.M(3.33f), pm.M(6.666f), pm.M(8.33f));
            canvas.drawRoundRect(rectF2, pm.M(1.33f), pm.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - pm.p) > 0.1f) {
                this.M = pm.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(pm.M(1.66f), pm.M(3.33f));
                this.N.lineTo(pm.M(1.66f), pm.M(2.0f));
                rectF2.set(pm.M(1.66f), pm.M(0.33f), pm.M(4.99f), pm.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, c);
                this.N.lineTo(pm.M(5.0f), pm.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(pm.M(f3));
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
        fac facVar;
        hc2 hc2Var = this.r;
        if (hc2Var != null) {
            this.w = false;
            z77 messageObject = hc2Var.getMessageObject();
            if (this.z && messageObject != null && (facVar = messageObject.k) != null && facVar.voiceTranscriptionExpanded && messageObject.S2 && messageObject.C()) {
                rq9 rq9Var = this.q;
                if (rq9Var != null) {
                    rq9Var.setState(StateSet.NOTHING);
                    hc2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                wi7.c0(i).j2(z77.E0(messageObject.k), messageObject.j1(), messageObject.k);
                ws7 f = ws7.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(ws7.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(hc2Var.getMessageObject()) || F(hc2Var.getMessageObject())) && hc2Var.getMessageObject().D4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            rq9 rq9Var2 = this.q;
            if (rq9Var2 != null) {
                rq9Var2.setState(StateSet.NOTHING);
                hc2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(hc2Var.getMessageObject()) && !F(hc2Var.getMessageObject()) && (hc2Var.getMessageObject() == null || hc2Var.getMessageObject().k == null || TextUtils.isEmpty(hc2Var.getMessageObject().k.voiceTranscription))) {
                        if (hc2Var.getDelegate() != null) {
                            if (gg7.w1(hc2Var.g6).M3 > 0) {
                                hc2Var.getDelegate().W(3);
                                return;
                            } else {
                                hc2Var.getDelegate().W(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(hc2Var.getMessageObject(), z3, hc2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(hc2Var.getMessageObject(), z3, hc2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        y2a y2aVar = this.s;
        if (!y2aVar.z && z && y2aVar.B.c <= 0.0f) {
            y2aVar.A = SystemClock.elapsedRealtime();
        }
        y2aVar.z = z;
        hc2 hc2Var = y2aVar.n;
        if (hc2Var != null) {
            hc2Var.invalidate();
        }
        un unVar = this.l;
        if (!z2) {
            unVar.g(this.k, true);
        } else if (unVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        hc2 hc2Var2 = this.r;
        if (hc2Var2 != null) {
            hc2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        hc2 hc2Var;
        if (this.i != z && (hc2Var = this.r) != null) {
            hc2Var.invalidate();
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
            ((nb2) this).Y.a.W2 = true;
        }
        this.z = z;
        a79 a79Var = this.p;
        a79 a79Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    a79Var2.I(0);
                    a79Var.I(0);
                    a79Var.start();
                }
            } else if (z3) {
                this.y = true;
                a79Var.I(0);
                a79Var2.I(0);
                a79Var2.start();
            }
        } else {
            this.y = z;
            a79Var2.stop();
            a79Var.stop();
            a79Var2.I(0);
            a79Var.I(0);
        }
        hc2 hc2Var = this.r;
        if (hc2Var != null) {
            hc2Var.invalidate();
        }
    }
}
