package defpackage;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class jq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public zo3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final hq3 H;
    public long I;
    public final hq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final iq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final pq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public zo3 l;
    public uo3 m;
    public boolean n;
    public xo3 o;
    public String p;
    public final HashMap q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public jq3(Context context, int i, long j, boolean z, iq3 iq3Var) {
        pq3 pq3Var = new pq3();
        this.g = pq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new hq3(this, (byte) 0);
        this.J = new hq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = iq3Var;
        pq3Var.g = new hc3((byte) 23);
    }

    public final String a() {
        if (!this.u) {
            String[] P = DictationAsr.P();
            if (P.length == 0) {
                return null;
            }
            return TextUtils.join(",", P);
        }
        String[] strArr = DictationLid.d;
        uo3 uo3Var = this.m;
        so3[] so3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) uo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.U(str, uo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new aj3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        xo3 xo3Var = this.o;
        if (xo3Var != null) {
            xo3Var.p = true;
        }
        zo3 zo3Var = this.l;
        if (zo3Var != null) {
            zo3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        String m;
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        xo3 xo3Var = this.o;
        if (xo3Var != null) {
            xo3Var.p = true;
        }
        zo3 zo3Var = this.l;
        if (zo3Var != null) {
            zo3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = er8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        if4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        xo3 xo3Var = this.o;
        if (xo3Var == null) {
            zo3 zo3Var = this.l;
            if (zo3Var != null) {
                zo3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        xo3Var.s = new bq3(this, (byte) 1);
        xo3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            pq3 pq3Var = this.g;
            boolean g = pq3Var.g(i);
            StringBuilder m = to9.m(i, "Dictation: session ", " final ");
            m.append(pq3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            to9.s(str2, m);
            if (g) {
                if (!pq3Var.g(i)) {
                    StringBuilder m2 = to9.m(i, "session ", " STALE final ignored (current ");
                    m2.append(pq3Var.e);
                    m2.append(", open ");
                    m2.append(pq3Var.f);
                    m2.append("): ");
                    m2.append(pq3.b(str));
                    pq3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = pq3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = pq3.n(trim);
                        ArrayList n2 = pq3.n(pq3Var.b);
                        if (!n2.isEmpty() && pq3.l(n, n2, Math.min(3, n2.size()))) {
                            pq3Var.b = "";
                            pq3Var.c = trim;
                        } else {
                            pq3Var.a(trim, pq3Var.d);
                        }
                    }
                    pq3Var.c("final");
                    z = !m3.equals(pq3Var.m());
                }
                if (z) {
                    this.d.f(pq3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            pq3 pq3Var = this.g;
            boolean z = false;
            if (!pq3Var.g(i)) {
                StringBuilder m = to9.m(i, "session ", " STALE partial ignored (current ");
                m.append(pq3Var.e);
                m.append(", open ");
                m.append(pq3Var.f);
                m.append("): ");
                m.append(pq3.b(str));
                pq3Var.i(m.toString());
            } else {
                String m2 = pq3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                pq3Var.a(trim, z);
                z = !m2.equals(pq3Var.m());
            }
            if (z && !this.h) {
                this.d.f(pq3Var.m());
            }
        }
    }

    public final uo3 h() {
        so3 V;
        ArrayList f = op3.f(this.a);
        int size = f.size();
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (V = DictationAsr.V(language)) != null) {
                return new uo3(V, language, this.k, (byte) 0);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            zo3 zo3Var = this.B;
            if (zo3Var != null) {
                this.l = zo3Var;
                zo3Var.g = new eq3(this, (byte) 0);
                this.m = DictationAsr.h0(op3.d(this.a, this.b, this.c));
                return;
            }
            uo3 h0 = DictationAsr.h0(op3.d(this.a, this.b, this.c));
            this.m = h0;
            if (h0 != null) {
                zo3 zo3Var2 = new zo3();
                this.l = zo3Var2;
                eq3 eq3Var = new eq3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    zo3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = zo3Var2.e;
                } catch (Exception e) {
                    if4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = zo3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    zo3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    zo3Var2.e = null;
                    if4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new aj3(zo3Var2, eq3Var, (byte) 15), "DictationAudio");
                zo3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(uo3 uo3Var) {
        k(uo3Var, this.A);
    }

    public final void k(final uo3 uo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = uo3Var;
        final String str = ((so3) uo3Var.b).a + ":" + ((String) uo3Var.c);
        DictationAsr.x0((so3) uo3Var.b, z, new to3() {
            @Override
            public final void a(boolean z2) {
                wo3 wo3Var;
                int i2;
                String str2;
                wo3 wo3Var2;
                wo3 wo3Var3;
                jq3 jq3Var = jq3.this;
                int i3 = i;
                String str3 = str;
                uo3 uo3Var2 = uo3Var;
                if (!jq3Var.i && i3 == jq3Var.s) {
                    if (!z2) {
                        jq3Var.d("speech model download failed");
                        return;
                    }
                    if (jq3Var.o != null) {
                        if (!DictationAsr.D() && (str2 = jq3Var.p) != null && (wo3Var2 = jq3Var.o.h) != null && ((wo3Var3 = (wo3) jq3Var.q.get(str2)) == null || wo3Var2.c >= wo3Var3.c)) {
                            jq3Var.q.put(jq3Var.p, wo3Var2);
                        }
                        jq3Var.o.p = true;
                    }
                    if (!DictationAsr.D()) {
                        wo3Var = (wo3) jq3Var.q.get(str3);
                    } else {
                        wo3Var = null;
                    }
                    jq3Var.p = str3;
                    jq3Var.o = new xo3(jq3Var.l, uo3Var2, wo3Var, new qf(jq3Var, i3, uo3Var2, (byte) 4));
                    if (wo3Var != null) {
                        StringBuilder p = er8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(wo3Var.a.length());
                        p.append(" chars) from ");
                        p.append(wo3Var.c / 32);
                        p.append(" ms");
                        if4.b(p.toString());
                    }
                    xo3 xo3Var = jq3Var.o;
                    if (wo3Var != null) {
                        i2 = wo3Var.c;
                    } else {
                        i2 = 0;
                    }
                    xo3Var.getClass();
                    new Thread(new kn3(xo3Var, i2, (byte) 1), "DictationAsr").start();
                    if (jq3Var.h) {
                        jq3Var.e();
                    }
                }
            }
        });
    }

    public final void l(String str) {
        so3 V;
        if (!this.i && this.n && this.l != null && (V = DictationAsr.V(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.H);
            m(str);
            k(new uo3(V, str, this.k, (byte) 0), true);
        }
    }

    public final void m(String str) {
        if (str != null && !op3.g(str, this.C)) {
            this.C = str;
            this.d.i(str);
        }
    }

    public final void n() {
        String str;
        String str2;
        boolean z;
        uo3 uo3Var;
        long j;
        final byte b;
        long j2;
        byte b2;
        int i;
        String str3;
        byte b3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.e;
        if (z2) {
            str = "SIMULATED";
        } else {
            str = "real";
        }
        sb.append(str);
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.l != null) {
            str2 = " (captured " + (this.l.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        to9.s(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new uc((byte) 10), 500L);
            int i2 = 0;
            while (i2 < 5) {
                final int i3 = i2 + 1;
                String[] strArr = N[i2];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i2 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final jq3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        jq3 jq3Var = this.b;
                        switch (b6) {
                            case 0:
                                jq3Var.j = i4;
                                pq3 pq3Var = jq3Var.g;
                                if (pq3Var.f) {
                                    pq3Var.c("superseded");
                                }
                                pq3Var.e = i4;
                                pq3Var.f = true;
                                pq3Var.b = "";
                                pq3Var.c = "";
                                pq3Var.d = false;
                                pq3Var.i("session " + i4 + " begin");
                                if4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                pq3 pq3Var2 = jq3Var.g;
                                if (!jq3Var.i) {
                                    if (!pq3Var2.g(i4) && i4 != jq3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder m = to9.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    to9.s(str6, m);
                                    if (z3) {
                                        pq3Var2.f(i4, "no match");
                                        jq3Var.d.f(pq3Var2.m());
                                        if (jq3Var.h) {
                                            jq3Var.d(null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, j);
                int i4 = 3;
                if (i2 == 2) {
                    b(new bq3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final jq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            jq3 jq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    jq3Var.j = i42;
                                    pq3 pq3Var = jq3Var.g;
                                    if (pq3Var.f) {
                                        pq3Var.c("superseded");
                                    }
                                    pq3Var.e = i42;
                                    pq3Var.f = true;
                                    pq3Var.b = "";
                                    pq3Var.c = "";
                                    pq3Var.d = false;
                                    pq3Var.i("session " + i42 + " begin");
                                    if4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    pq3 pq3Var2 = jq3Var.g;
                                    if (!jq3Var.i) {
                                        if (!pq3Var2.g(i42) && i42 != jq3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder m = to9.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        to9.s(str6, m);
                                        if (z3) {
                                            pq3Var2.f(i42, "no match");
                                            jq3Var.d.f(pq3Var2.m());
                                            if (jq3Var.h) {
                                                jq3Var.d(null);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, 5000L);
                } else {
                    String[] split = str4.split(" \\| ");
                    int length = split.length;
                    int i5 = b4;
                    while (i5 < length) {
                        String[] split2 = split[i5].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = b4;
                        while (i6 < split2.length) {
                            if (i6 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i6]);
                            final String sb3 = sb2.toString();
                            if (i2 == i4) {
                                if (split2[i6].equals("now")) {
                                    b3 = 300;
                                } else if (split2[i6].equals("text")) {
                                    b3 = 800;
                                } else if (split2[i6].equals("word")) {
                                    b3 = 1100;
                                } else if (split2[i6].equals("pause")) {
                                    b3 = 1500;
                                } else {
                                    b3 = b4;
                                }
                                j2 = b3;
                            } else {
                                j2 = 0;
                            }
                            long length2 = (split2[i6].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i6].equals("feature")) {
                                if (split2[i6].equals("office")) {
                                    b2 = 0;
                                } else {
                                    b(new Runnable(this) {
                                        public final jq3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            jq3 jq3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                    jq3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    jq3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                    jq3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    jq3Var.g(i7, str6);
                                                    return;
                                            }
                                        }
                                    }, length2);
                                    i = 3;
                                    i6++;
                                    i4 = i;
                                    b4 = 0;
                                    c = ' ';
                                }
                            } else {
                                b2 = b4;
                            }
                            String substring = sb3.substring(b2, sb3.length() - split2[i6].length());
                            if (split2[i6].equals("feature")) {
                                str3 = "feet";
                            } else {
                                str3 = "offers";
                            }
                            final String concat = substring.concat(str3);
                            b(new Runnable(this) {
                                public final jq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    jq3 jq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            jq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i7, str6);
                                            return;
                                        default:
                                            jq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final jq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    jq3 jq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            jq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            jq3Var.g(i7, str6);
                                            return;
                                        default:
                                            jq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new uc((byte) 10), 650L);
                        i5++;
                        b4 = 0;
                        c = ' ';
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final jq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            jq3 jq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    jq3Var.g(i7, str6);
                                    return;
                                case 1:
                                    jq3Var.f(i7, str6);
                                    return;
                                case 2:
                                    jq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    jq3Var.g(i7, str6);
                                    return;
                                default:
                                    jq3Var.g(i7, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i2 = i3;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j3 = 0;
            }
            b(new bq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = op3.d(context, i7, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean A = DictationAsr.A();
            this.t = A;
            if (A) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.A()) {
                        so3[] W = DictationAsr.W();
                        int length3 = W.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length3) {
                                so3 so3Var = W[i8];
                                if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
                                    z = true;
                                    break;
                                }
                                i8++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (DictationAsr.D()) {
                    String string = qh7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        uo3Var = DictationAsr.j0(string, this.m);
                    } else {
                        uo3Var = null;
                    }
                    if (uo3Var != null) {
                        this.m = uo3Var;
                    }
                } else {
                    ArrayList f = op3.f(context);
                    int size = f.size();
                    uo3 uo3Var2 = null;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = f.get(i9);
                        i9++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (uo3Var2 = DictationAsr.j0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (uo3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = qh7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            uo3Var2 = DictationAsr.j0(string2, this.m);
                        }
                    }
                    if (uo3Var2 == null) {
                        uo3 uo3Var3 = this.m;
                        uo3Var2 = new uo3((so3) uo3Var3.b, uo3Var3.t(), (ArrayList) this.m.d, (byte) 0);
                    }
                    this.m = uo3Var2;
                }
                handler.postDelayed(this.H, 700L);
            } else {
                m(this.m.t());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(qh7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            if4.b(sb4.toString());
            if (this.t && !DictationAsr.F((so3) this.m.b) && !DictationAsr.B((so3) this.m.b)) {
                to9.s(((so3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void o() {
        uo3 h;
        zo3 zo3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        if4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new bq3(this, (byte) 2), 350L);
        } else if (this.n) {
            if (this.t && !this.w && !this.x && DictationLid.c != 0 && (zo3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                zo3Var.d();
                zo3 zo3Var2 = this.l;
                final byte[] b = zo3Var2.b(0, zo3Var2.c());
                final kh khVar = new kh(this, i2, (byte) 7);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new aj3(b, new mkc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            jq3 jq3Var = jq3.this;
                            if (!jq3Var.i) {
                                if (i2 == jq3Var.s) {
                                    int intValue = num.intValue();
                                    int i4 = jq3Var.E;
                                    kh khVar2 = khVar;
                                    if (intValue <= i4) {
                                        khVar2.a(jq3Var.G, 0L, i4);
                                        return;
                                    }
                                    DictationLid.i(i3, khVar2, jq3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 19));
                } else {
                    DictationLid.i(i3, khVar, a(), b);
                }
            } else if (!this.u && (h = h()) != null) {
                zo3 zo3Var3 = this.l;
                if (zo3Var3 != null) {
                    zo3Var3.d();
                }
                m(h.t());
                j(h);
            } else {
                e();
            }
        } else {
            d(null);
        }
    }
}
