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
public abstract class a1f {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static xd1 X;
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
    public final sn j;
    public boolean k;
    public final sn l;
    public int m;
    public final ic9 n;
    public int o;
    public final ic9 p;
    public qw9 q;
    public final pd2 r;
    public final z8a s;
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
    public final qc4 C = new qc4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public a1f(pd2 pd2Var, z8a z8aVar) {
        boolean z = false;
        this.r = pd2Var;
        this.s = z8aVar;
        Rect rect = new Rect(0, 0, nm.M(30.0f), nm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(nm.M(8.0f), nm.M(8.0f));
        ic9 ic9Var = new ic9(2131624314, nm.M(26.0f), nm.M(26.0f));
        this.p = ic9Var;
        ic9Var.I(0);
        ic9Var.setCallback(pd2Var);
        ic9Var.O(19, new Runnable(this) {
            public final a1f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                a1f a1fVar = this.b;
                switch (b) {
                    case 0:
                        a1fVar.p.stop();
                        ic9 ic9Var2 = a1fVar.n;
                        ic9Var2.stop();
                        a1fVar.z = true;
                        a1fVar.y = true;
                        ic9Var2.I(0);
                        return;
                    default:
                        a1fVar.n.stop();
                        ic9 ic9Var3 = a1fVar.p;
                        ic9Var3.stop();
                        a1fVar.z = false;
                        a1fVar.y = false;
                        ic9Var3.I(0);
                        return;
                }
            }
        });
        ic9Var.F(true);
        ic9 ic9Var2 = new ic9(2131624313, nm.M(26.0f), nm.M(26.0f));
        this.n = ic9Var2;
        ic9Var2.I(0);
        ic9Var2.setCallback(pd2Var);
        ic9Var2.N(pd2Var);
        ic9Var2.O(19, new Runnable(this) {
            public final a1f b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                a1f a1fVar = this.b;
                switch (b) {
                    case 0:
                        a1fVar.p.stop();
                        ic9 ic9Var22 = a1fVar.n;
                        ic9Var22.stop();
                        a1fVar.z = true;
                        a1fVar.y = true;
                        ic9Var22.I(0);
                        return;
                    default:
                        a1fVar.n.stop();
                        ic9 ic9Var3 = a1fVar.p;
                        ic9Var3.stop();
                        a1fVar.z = false;
                        a1fVar.y = false;
                        ic9Var3.I(0);
                        return;
                }
            }
        });
        ic9Var2.F(true);
        this.y = false;
        this.z = false;
        if (pd2Var.getMessageObject() != null && t9f.h(pd2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        i63 i63Var = i63.h;
        this.l = new sn(250L, pd2Var, i63Var);
        this.j = new sn(250L, pd2Var, i63Var);
    }

    public static boolean A(dc7 dc7Var) {
        if (dc7Var != null) {
            int i = dc7Var.K1;
            if (dc7Var.k == null || l(dc7Var) || F(dc7Var) || !TextUtils.isEmpty(dc7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            mk7 w1 = mk7.w1(i);
            if (!t9f.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(dc7 dc7Var) {
        Integer valueOf = Integer.valueOf(v(dc7Var));
        dc7 dc7Var2 = (dc7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (dc7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        dc7[] dc7VarArr = {dc7Var2, dc7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = dc7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (z21.a) {
            ug4.b("local transcription of msg_id=" + dc7Var.j1() + " stopped");
        }
        ex7.f(dc7Var2.K1).k(ex7.C1, dc7Var2);
    }

    public static void C(dc7 dc7Var, id2 id2Var) {
        int i = dc7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(dc7Var));
        R.put(valueOf, dc7Var);
        U.put(valueOf, dc7Var);
        pg4.I(i);
        File P2 = pg4.P(dc7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(dc7Var, P2.getAbsolutePath());
            return;
        }
        String t = pg4.t(null, dc7Var.I0());
        ex7 f = ex7.f(i);
        x0f x0fVar = new x0f(t, f, dc7Var, id2Var);
        f.a(x0fVar, ex7.a2);
        f.a(x0fVar, ex7.b2);
        V.put(valueOf, new lne(f, x0fVar, (byte) 14));
        pg4.I(i).a0(dc7Var.I0(), dc7Var, 3, 0);
    }

    public static void D(dc7 dc7Var, String str) {
        boolean z;
        int i = dc7Var.K1;
        long E0 = dc7.E0(dc7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final cl2 w0 = DictationAsr.w0(tq3.g(E0));
        if (z21.a) {
            ug4.b("local transcription of msg_id=" + dc7Var.j1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(dc7Var));
        wp3 y = DictationAsr.y(i, E0, dc7Var);
        HashMap hashMap = V;
        y0f y0fVar = new y0f(valueOf, dc7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        yp3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                yp3 yp3Var = k0[i2];
                if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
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
        if (w0 != null && !DictationAsr.S((yp3) w0.b) && DictationAsr.N((yp3) w0.b)) {
            DictationAsr.O0((yp3) w0.b, false, new zp3() {
                @Override
                public final void a(boolean z2) {
                    cl2 cl2Var = cl2.this;
                    yp3[] yp3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new np3(cl2Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new yh7(str, zArr, y0fVar, w0, y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new zn1(zArr, (byte) 2));
    }

    public static void E(final dc7 dc7Var, boolean z, final id2 id2Var) {
        String str;
        if (dc7Var != null && dc7Var.k != null && dc7Var.D4()) {
            final int i = dc7Var.K1;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            g8c p1 = mk7.w1(i).p1(dc7Var.k.peer_id);
            final long m = gj3.m(p1);
            TLRPC.Message message = dc7Var.k;
            final int i2 = message.id;
            int i3 = 0;
            if (z) {
                message.voiceTranscriptionExpanded = true;
                if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(dc7Var))) {
                    u(dc7Var);
                    dc7Var.k.voiceTranscriptionOpen = true;
                    cn7.c0(i).j2(m, i2, dc7Var.k);
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r3;
                            dc7 dc7Var2 = dc7Var;
                            int i4 = i;
                            switch (b) {
                                case 0:
                                    ex7 f = ex7.f(i4);
                                    Boolean bool = Boolean.TRUE;
                                    f.k(118, dc7Var2, null, null, bool, bool);
                                    return;
                                default:
                                    ex7.f(i4).k(118, dc7Var2, null, null, Boolean.FALSE, null);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (F(dc7Var)) {
                    cl2 w0 = DictationAsr.w0(tq3.g(dc7.E0(dc7Var.k)));
                    if (w0 != null) {
                        if (DictationAsr.m0((yp3) w0.b)) {
                            str = w0.o();
                        } else {
                            C(dc7Var, id2Var);
                            return;
                        }
                    } else {
                        str = null;
                    }
                    s(dc7Var, str);
                    return;
                } else if (m(dc7Var)) {
                    r(dc7Var);
                    return;
                } else {
                    if (z21.a) {
                        ug4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
                    }
                    cn7.c0(i).j2(m, i2, dc7Var.k);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = p1;
                    tLMethod.msg_id = i2;
                    if (R == null) {
                        R = new HashMap();
                    }
                    final Integer valueOf = Integer.valueOf(v(dc7Var));
                    R.put(valueOf, dc7Var);
                    T.remove(valueOf);
                    if (!t9f.h(i).p()) {
                        i3 = 1024;
                    }
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            long j;
                            boolean z2;
                            String str2;
                            boolean remove = a1f.T.remove(valueOf);
                            int i4 = i2;
                            if (remove) {
                                if (z21.a) {
                                    ug4.b("Transcription reply for msg_id=" + i4 + " dropped: on-device now");
                                    return;
                                }
                                return;
                            }
                            boolean z3 = tLObject instanceof ahd;
                            int i5 = i;
                            id2 id2Var2 = id2Var;
                            dc7 dc7Var2 = dc7Var;
                            String str3 = "";
                            if (z3) {
                                ahd ahdVar = (ahd) tLObject;
                                String str4 = ahdVar.text;
                                long j2 = ahdVar.transcription_id;
                                boolean z4 = ahdVar.pending;
                                boolean z5 = !z4;
                                if (TextUtils.isEmpty(str4)) {
                                    if (z4) {
                                        str3 = null;
                                    }
                                } else {
                                    str3 = str4;
                                }
                                if ((ahdVar.flags & 2) != 0) {
                                    mk7 w1 = mk7.w1(i5);
                                    int i6 = ahdVar.trial_remains_num;
                                    if (i6 != w1.O3) {
                                        w1.O3 = i6;
                                        w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                                    }
                                    mk7 w12 = mk7.w1(i5);
                                    int i7 = ahdVar.trial_remains_until_date;
                                    if (i7 != w12.N3) {
                                        w12.N3 = i7;
                                        w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                                        nm.h3(new ze7(w12, (byte) 8));
                                    }
                                    nm.h3(new lne(id2Var2, ahdVar, (byte) 13));
                                }
                                HashMap hashMap = a1f.Q;
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                    a1f.Q = hashMap;
                                }
                                hashMap.put(Long.valueOf(j2), dc7Var2);
                                dc7Var2.k.voiceTranscriptionId = j2;
                                j = j2;
                                z2 = z5;
                            } else if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                                mk7 w13 = mk7.w1(i5);
                                if (w13.O3 != 0) {
                                    w13.O3 = 0;
                                    w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                                }
                                mk7 w14 = mk7.w1(i5);
                                int intValue = Utilities.A(tL_error.text).intValue() + ConnectionsManager.getInstance(i5).getCurrentTime();
                                if (intValue != w14.N3) {
                                    w14.N3 = intValue;
                                    w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                                    nm.h3(new ze7(w14, (byte) 8));
                                }
                                nm.h3(new mre(dc7Var2, id2Var2, i5, (byte) 1));
                                return;
                            } else {
                                j = 0;
                                z2 = true;
                            }
                            String str5 = str3;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            a1f.u(dc7Var2);
                            TLRPC.Message message2 = dc7Var2.k;
                            message2.voiceTranscriptionOpen = true;
                            message2.voiceTranscriptionFinal = z2;
                            message2.voiceTranscriptionLocal = false;
                            message2.voiceTranscriptionWords = null;
                            if (z21.a) {
                                ug4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                            }
                            cn7 c0 = cn7.c0(i5);
                            c0.a.b(new v00(c0, i4, m, dc7Var2.k, str5, (byte) 6));
                            if (z2) {
                                nm.i3(new t0f(dc7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                            }
                        }
                    }, i3);
                    return;
                }
            }
            B(dc7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(dc7Var)));
            }
            TLRPC.Message message2 = dc7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            cn7.c0(i).j2(m, i2, dc7Var.k);
            nm.h3(new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    dc7 dc7Var2 = dc7Var;
                    int i4 = i;
                    switch (b) {
                        case 0:
                            ex7 f = ex7.f(i4);
                            Boolean bool = Boolean.TRUE;
                            f.k(118, dc7Var2, null, null, bool, bool);
                            return;
                        default:
                            ex7.f(i4).k(118, dc7Var2, null, null, Boolean.FALSE, null);
                            return;
                    }
                }
            });
        }
    }

    public static boolean F(dc7 dc7Var) {
        if (dc7Var != null) {
            int i = dc7Var.K1;
            if ((dc7.f5(dc7Var.k) || dc7Var.u4()) && ((m(dc7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && dc7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = mvh.a(f, 0.0f, 1.0f);
        float a2 = mvh.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            nm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            nm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            nm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            nm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(nm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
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
            float a = mvh.a(f, 0.0f, 1.0f);
            float a2 = mvh.a(f2, 0.0f, 1.0f);
            if (a2 - a <= 0.0f) {
                return;
            }
            path.moveTo(nm.Y1(a, i, i3), nm.Y1(a, i2, i4));
            path.lineTo(nm.Y1(a2, i, i3), nm.Y1(a2, i2, i4));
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

    public static boolean e(dc7 dc7Var) {
        if (dc7Var != null) {
            int i = dc7Var.K1;
            if (dc7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                mk7 w1 = mk7.w1(i);
                if (l(dc7Var)) {
                    return true;
                }
                if (w1.M3 > 0 && dc7Var.P0() <= w1.r4.h2.f()) {
                    if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void f(dc7 dc7Var) {
        if (k(dc7Var)) {
            int i = dc7Var.K1;
            Integer valueOf = Integer.valueOf(v(dc7Var));
            TLRPC.Message message = dc7Var.k;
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
            cn7 c0 = cn7.c0(i);
            c0.a.b(new v00(c0, dc7Var.j1(), dc7.E0(dc7Var.k), message, (Object) null, (byte) 6));
            if (z21.a) {
                ug4.b("server transcription of msg_id=" + dc7Var.j1() + " pending while on-device now: transcribing on the device");
            }
            cl2 w0 = DictationAsr.w0(tq3.g(dc7.E0(dc7Var.k)));
            int i2 = ex7.C1;
            if (w0 != null && !DictationAsr.m0((yp3) w0.b)) {
                C(dc7Var, null);
                ex7.f(i).k(i2, dc7Var);
                return;
            }
            ex7.f(i).k(i2, dc7Var, null, null, Boolean.FALSE, null);
        } else if (!n(dc7Var)) {
        } else {
            E(dc7Var, false, null);
        }
    }

    public static boolean h(dc7 dc7Var, long j, String str) {
        dc7 dc7Var2;
        dc7 dc7Var3;
        try {
            HashMap hashMap = Q;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                dc7Var2 = (dc7) Q.remove(Long.valueOf(j));
            } else {
                dc7Var2 = null;
            }
            if (dc7Var == null) {
                dc7Var3 = dc7Var2;
            } else {
                dc7Var3 = dc7Var;
            }
            if (dc7Var3 != null && dc7Var3.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(dc7Var3)));
                }
                TLRPC.Message message = dc7Var3.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                cn7 c0 = cn7.c0(dc7Var3.K1);
                c0.a.b(new v00(c0, dc7Var3.j1(), dc7.E0(dc7Var3.k), dc7Var3.k, str, (byte) 6));
                nm.h3(new t0f(dc7Var3, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        mk7 w1 = mk7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        if (w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3) {
            return w1.O3;
        }
        return w1.M3;
    }

    public static boolean k(dc7 dc7Var) {
        if (dc7Var != null && dc7Var.k != null && F(dc7Var) && !m(dc7Var)) {
            TLRPC.Message message = dc7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(dc7Var)))) {
                    if (!message.voiceTranscriptionOpen && !o(dc7Var)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(dc7 dc7Var) {
        if (dc7Var != null && dc7Var.k != null) {
            mk7 w1 = mk7.w1(dc7Var.K1);
            bxb O0 = w1.O0(Long.valueOf(dc7Var.y0()));
            if (qe2.n0(O0) && O0.level >= w1.r4.r2.f()) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(dc7 dc7Var) {
        if (dc7Var != null && gj3.B(dc7.E0(dc7Var.k))) {
            return true;
        }
        return false;
    }

    public static boolean n(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var != null && (message = dc7Var.k) != null && ((dc7.f5(message) || dc7Var.u4()) && dc7Var.D4())) {
            TLRPC.Message message2 = dc7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(dc7Var) && ((t9f.h(dc7Var.K1).p() || e(dc7Var)) && !o(dc7Var))) {
                return true;
            }
        }
        if (k(dc7Var)) {
            return true;
        }
        return false;
    }

    public static boolean o(dc7 dc7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap == null || (!hashMap.containsValue(dc7Var) && !R.containsKey(Integer.valueOf(v(dc7Var))))) {
            HashMap hashMap2 = Q;
            if (hashMap2 != null && dc7Var != null && (message = dc7Var.k) != null && hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean p(dc7 dc7Var) {
        if (dc7Var.u4()) {
            ArrayList arrayList = S;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(v(dc7Var)))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void q(Integer num) {
        xd1 xd1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (hashMap.isEmpty() && (xd1Var = X) != null) {
            xd1Var.b();
            X = null;
        }
    }

    public static void r(dc7 dc7Var) {
        q(Integer.valueOf(v(dc7Var)));
        U.remove(Integer.valueOf(v(dc7Var)));
        V.remove(Integer.valueOf(v(dc7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(dc7Var)));
        }
        if (z21.a) {
            ug4.b("local transcription of msg_id=" + dc7Var.j1() + " failed");
        }
        ex7.f(dc7Var.K1).k(ex7.C1, dc7Var);
    }

    public static void s(dc7 dc7Var, String str) {
        r(dc7Var);
        if (z21.a) {
            ug4.b("local transcription of msg_id=" + dc7Var.j1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new sya(str));
        }
    }

    public static void u(dc7 dc7Var) {
        if (dc7Var != null && !p(dc7Var)) {
            ArrayList arrayList = S;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                S = arrayList;
            }
            arrayList.add(Integer.valueOf(v(dc7Var)));
        }
    }

    public static int v(dc7 dc7Var) {
        if (dc7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(dc7Var.K1), Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()));
    }

    public static void z(dc7 dc7Var, boolean z) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            cn7.c0(dc7Var.K1).j2(dc7.E0(dc7Var.k), dc7Var.j1(), dc7Var.k);
            if (z) {
                nm.h3(new du1(dc7Var, (byte) 4));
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
        this.v.set(rect.left - nm.M(8.0f), rect.top - nm.M(8.0f), nm.M(8.0f) + rect.right, nm.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = nm.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f5 = this.F;
        path2.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f6 = this.e * f;
        float f7 = 1.0f;
        if (f6 > 0.0f) {
            pd2 pd2Var = ((vc2) this).Y.a;
            pd2Var.T3();
            if (pd2Var.W5.f6()) {
                j2 = pd2Var.g2(1.0f, 1);
            } else {
                j2 = pd2Var.j2("paintChatTimeBackground");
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
        qw9 qw9Var = this.q;
        if (qw9Var != null) {
            qw9Var.setBounds(rect);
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
                qc4 qc4Var = this.C;
                fArr[1] = (qc4Var.getInterpolation(((float) (j - (i2 * 1350))) / 667.0f) * 250.0f) + fArr[1];
                float[] fArr3 = this.O;
                fArr3[c3] = (qc4Var.getInterpolation(((float) (j - (i + 667))) / 667.0f) * 250.0f) + fArr3[c3];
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
            this.g.setStrokeWidth(nm.M(1.5f));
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
        canvas.translate(nm.M(-13.0f) + rect.centerX(), nm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, nm.M(26.0f), nm.M(26.0f), 255, 31);
        if (this.y) {
            ic9 ic9Var = this.n;
            ic9Var.setAlpha((int) (this.m * f));
            ic9Var.draw(canvas);
        } else {
            ic9 ic9Var2 = this.p;
            ic9Var2.setAlpha((int) (this.o * f));
            ic9Var2.draw(canvas);
        }
        if (this.i && !this.y && !this.k) {
            z = true;
        } else {
            z = c;
        }
        float e = this.j.e(z);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(nm.M(18.0f), nm.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, -nm.M(0.4f), nm.M(6.666f), nm.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, nm.M(2.0f), nm.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, nm.M(3.33f), nm.M(6.666f), nm.M(8.33f));
            canvas.drawRoundRect(rectF2, nm.M(1.33f), nm.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - nm.p) > 0.1f) {
                this.M = nm.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(nm.M(1.66f), nm.M(3.33f));
                this.N.lineTo(nm.M(1.66f), nm.M(2.0f));
                rectF2.set(nm.M(1.66f), nm.M(0.33f), nm.M(4.99f), nm.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, c);
                this.N.lineTo(nm.M(5.0f), nm.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(nm.M(f3));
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
        pd2 pd2Var = this.r;
        if (pd2Var != null) {
            this.w = false;
            dc7 messageObject = pd2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.S2 && messageObject.C()) {
                qw9 qw9Var = this.q;
                if (qw9Var != null) {
                    qw9Var.setState(StateSet.NOTHING);
                    pd2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                cn7.c0(i).j2(dc7.E0(messageObject.k), messageObject.j1(), messageObject.k);
                ex7 f = ex7.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(ex7.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (!z2) {
                z = !this.k;
                if ((z4 || e(pd2Var.getMessageObject()) || F(pd2Var.getMessageObject())) && pd2Var.getMessageObject().D4()) {
                    w(true, true);
                }
            } else {
                y(false, true);
                w(false, true);
                z = true;
            }
            qw9 qw9Var2 = this.q;
            if (qw9Var2 != null) {
                qw9Var2.setState(StateSet.NOTHING);
                pd2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (!z4 && !z2) {
                    if (!e(pd2Var.getMessageObject()) && !F(pd2Var.getMessageObject()) && (pd2Var.getMessageObject() == null || pd2Var.getMessageObject().k == null || TextUtils.isEmpty(pd2Var.getMessageObject().k.voiceTranscription))) {
                        if (pd2Var.getDelegate() != null) {
                            if (mk7.w1(pd2Var.g6).M3 > 0) {
                                pd2Var.getDelegate().W(3);
                                return;
                            } else {
                                pd2Var.getDelegate().W(0);
                                return;
                            }
                        }
                        return;
                    }
                    E(pd2Var.getMessageObject(), z3, pd2Var.getDelegate());
                    return;
                }
                if (!z2) {
                    this.w = true;
                }
                E(pd2Var.getMessageObject(), z3, pd2Var.getDelegate());
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        z8a z8aVar = this.s;
        if (!z8aVar.z && z && z8aVar.B.c <= 0.0f) {
            z8aVar.A = SystemClock.elapsedRealtime();
        }
        z8aVar.z = z;
        pd2 pd2Var = z8aVar.n;
        if (pd2Var != null) {
            pd2Var.invalidate();
        }
        sn snVar = this.l;
        if (!z2) {
            snVar.g(this.k, true);
        } else if (snVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        pd2 pd2Var2 = this.r;
        if (pd2Var2 != null) {
            pd2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        pd2 pd2Var;
        if (this.i != z && (pd2Var = this.r) != null) {
            pd2Var.invalidate();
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
            ((vc2) this).Y.a.W2 = true;
        }
        this.z = z;
        ic9 ic9Var = this.p;
        ic9 ic9Var2 = this.n;
        if (z2) {
            if (z) {
                if (!z3) {
                    this.y = false;
                    ic9Var2.I(0);
                    ic9Var.I(0);
                    ic9Var.start();
                }
            } else if (z3) {
                this.y = true;
                ic9Var.I(0);
                ic9Var2.I(0);
                ic9Var2.start();
            }
        } else {
            this.y = z;
            ic9Var2.stop();
            ic9Var.stop();
            ic9Var2.I(0);
            ic9Var.I(0);
        }
        pd2 pd2Var = this.r;
        if (pd2Var != null) {
            pd2Var.invalidate();
        }
    }
}
