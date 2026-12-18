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
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class qt3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public es3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final ot3 I;
    public long J;
    public final ot3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final pt3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final wt3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public es3 l;
    public re3 m;
    public boolean n;
    public cs3 o;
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

    public qt3(Context context, int i, long j, boolean z, pt3 pt3Var) {
        wt3 wt3Var = new wt3();
        this.g = wt3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new ot3(this, (byte) 0);
        this.K = new ot3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = pt3Var;
        wt3Var.g = new ie3((byte) 28);
    }

    public final String a() {
        if (!this.u && DictationAsr.C()) {
            String[] S = DictationAsr.S();
            if (S.length == 0) {
                return null;
            }
            return TextUtils.join(",", S);
        }
        return DictationAsr.T(DictationLid.d, this.m);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new gj3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cs3 cs3Var = this.o;
        if (cs3Var != null) {
            cs3Var.p = true;
        }
        es3 es3Var = this.l;
        if (es3Var != null) {
            es3Var.d();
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
        cs3 cs3Var = this.o;
        if (cs3Var != null) {
            cs3Var.p = true;
        }
        es3 es3Var = this.l;
        if (es3Var != null) {
            es3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = wz8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        pj4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        cs3 cs3Var = this.o;
        if (cs3Var == null) {
            es3 es3Var = this.l;
            if (es3Var != null) {
                es3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        cs3Var.s = new ht3(this, (byte) 1);
        cs3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            wt3 wt3Var = this.g;
            boolean g = wt3Var.g(i);
            StringBuilder m = le9.m(i, "Dictation: session ", " final ");
            m.append(wt3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            le9.s(str2, m);
            if (g) {
                if (!wt3Var.g(i)) {
                    StringBuilder m2 = le9.m(i, "session ", " STALE final ignored (current ");
                    m2.append(wt3Var.e);
                    m2.append(", open ");
                    m2.append(wt3Var.f);
                    m2.append("): ");
                    m2.append(wt3.b(str));
                    wt3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = wt3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = wt3.n(trim);
                        ArrayList n2 = wt3.n(wt3Var.b);
                        if (!n2.isEmpty() && wt3.l(n, n2, Math.min(3, n2.size()))) {
                            wt3Var.b = "";
                            wt3Var.c = trim;
                        } else {
                            wt3Var.a(trim, wt3Var.d);
                        }
                    }
                    wt3Var.c("final");
                    z = !m3.equals(wt3Var.m());
                }
                if (z) {
                    this.d.i(wt3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            wt3 wt3Var = this.g;
            boolean z = false;
            if (!wt3Var.g(i)) {
                StringBuilder m = le9.m(i, "session ", " STALE partial ignored (current ");
                m.append(wt3Var.e);
                m.append(", open ");
                m.append(wt3Var.f);
                m.append("): ");
                m.append(wt3.b(str));
                wt3Var.i(m.toString());
            } else {
                String m2 = wt3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                wt3Var.a(trim, z);
                z = !m2.equals(wt3Var.m());
            }
            if (z && !this.h) {
                this.d.i(wt3Var.m());
            }
        }
    }

    public final re3 h() {
        yr3 Z;
        ArrayList h = ts3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (Z = DictationAsr.Z(language)) != null) {
                return new re3(Z, language, this.k, (byte) 4);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            es3 es3Var = this.B;
            if (es3Var != null) {
                this.l = es3Var;
                es3Var.g = new lt3(this, (byte) 0);
                this.m = DictationAsr.l0(ts3.f(this.a, this.b, this.c));
                return;
            }
            re3 l0 = DictationAsr.l0(ts3.f(this.a, this.b, this.c));
            this.m = l0;
            if (l0 != null) {
                es3 es3Var2 = new es3();
                this.l = es3Var2;
                lt3 lt3Var = new lt3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    es3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = es3Var2.e;
                } catch (Exception e) {
                    pj4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = es3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    es3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    es3Var2.e = null;
                    pj4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new gj3(es3Var2, lt3Var, (byte) 16), "DictationAudio");
                es3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(re3 re3Var) {
        k(re3Var, this.A);
    }

    public final void k(final re3 re3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = re3Var;
        final String str = ((yr3) re3Var.b).a + ":" + ((String) re3Var.c);
        DictationAsr.C0((yr3) re3Var.b, z, new zr3() {
            @Override
            public final void a(boolean z2) {
                bs3 bs3Var;
                int i2;
                String str2;
                bs3 bs3Var2;
                bs3 bs3Var3;
                qt3 qt3Var = qt3.this;
                int i3 = i;
                String str3 = str;
                re3 re3Var2 = re3Var;
                if (!qt3Var.i && i3 == qt3Var.s) {
                    if (!z2) {
                        qt3Var.d("speech model download failed");
                        return;
                    }
                    if (qt3Var.o != null) {
                        if (!DictationAsr.F() && (str2 = qt3Var.p) != null && (bs3Var2 = qt3Var.o.h) != null && ((bs3Var3 = (bs3) qt3Var.q.get(str2)) == null || bs3Var2.c >= bs3Var3.c)) {
                            qt3Var.q.put(qt3Var.p, bs3Var2);
                        }
                        qt3Var.o.p = true;
                    }
                    if (!DictationAsr.F()) {
                        bs3Var = (bs3) qt3Var.q.get(str3);
                    } else {
                        bs3Var = null;
                    }
                    qt3Var.p = str3;
                    qt3Var.o = new cs3(qt3Var.l, re3Var2, bs3Var, new xf(qt3Var, i3, re3Var2, (byte) 4));
                    if (bs3Var != null) {
                        StringBuilder p = wz8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(bs3Var.a.length());
                        p.append(" chars) from ");
                        p.append(bs3Var.c / 32);
                        p.append(" ms");
                        pj4.b(p.toString());
                    }
                    cs3 cs3Var = qt3Var.o;
                    if (bs3Var != null) {
                        i2 = bs3Var.c;
                    } else {
                        i2 = 0;
                    }
                    cs3Var.getClass();
                    new Thread(new k43(cs3Var, i2, (byte) 2), "DictationAsr").start();
                    if (qt3Var.h) {
                        qt3Var.e();
                    }
                }
            }
        });
    }

    public final void l(ys3 ys3Var) {
        String str = this.H;
        if (str != null && ys3Var != null && str.equals(ys3Var.a) && ys3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(ep7.e1().getString("tinylid_lang", null))) {
                ep7.e1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        yr3 Z;
        if (!this.i && this.n && this.l != null && (Z = DictationAsr.Z(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new re3(Z, str, this.k, (byte) 4), true);
        }
    }

    public final void n(String str) {
        if (str != null && !ts3.i(str, this.C)) {
            this.C = str;
            this.d.n(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        re3 re3Var;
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
        le9.s(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new vc((byte) 10), 500L);
            int i2 = 0;
            while (i2 < 5) {
                final int i3 = i2 + 1;
                String[] strArr = O[i2];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i2 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final qt3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        qt3 qt3Var = this.b;
                        switch (b6) {
                            case 0:
                                qt3Var.j = i4;
                                wt3 wt3Var = qt3Var.g;
                                if (wt3Var.f) {
                                    wt3Var.c("superseded");
                                }
                                wt3Var.e = i4;
                                wt3Var.f = true;
                                wt3Var.b = "";
                                wt3Var.c = "";
                                wt3Var.d = false;
                                wt3Var.i("session " + i4 + " begin");
                                pj4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                wt3 wt3Var2 = qt3Var.g;
                                if (!qt3Var.i) {
                                    if (!wt3Var2.g(i4) && i4 != qt3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder m = le9.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    le9.s(str6, m);
                                    if (z3) {
                                        wt3Var2.f(i4, "no match");
                                        qt3Var.d.i(wt3Var2.m());
                                        if (qt3Var.h) {
                                            qt3Var.d(null);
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
                    b(new ht3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final qt3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            qt3 qt3Var = this.b;
                            switch (b6) {
                                case 0:
                                    qt3Var.j = i42;
                                    wt3 wt3Var = qt3Var.g;
                                    if (wt3Var.f) {
                                        wt3Var.c("superseded");
                                    }
                                    wt3Var.e = i42;
                                    wt3Var.f = true;
                                    wt3Var.b = "";
                                    wt3Var.c = "";
                                    wt3Var.d = false;
                                    wt3Var.i("session " + i42 + " begin");
                                    pj4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    wt3 wt3Var2 = qt3Var.g;
                                    if (!qt3Var.i) {
                                        if (!wt3Var2.g(i42) && i42 != qt3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder m = le9.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        le9.s(str6, m);
                                        if (z3) {
                                            wt3Var2.f(i42, "no match");
                                            qt3Var.d.i(wt3Var2.m());
                                            if (qt3Var.h) {
                                                qt3Var.d(null);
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
                                        public final qt3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            qt3 qt3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    qt3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    qt3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    qt3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    qt3Var.g(i7, str6);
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
                                public final qt3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    qt3 qt3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qt3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            qt3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qt3Var.g(i7, str6);
                                            return;
                                        default:
                                            qt3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final qt3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    qt3 qt3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qt3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            qt3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                            qt3Var.g(i7, str6);
                                            return;
                                        default:
                                            qt3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new vc((byte) 10), 650L);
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
                        public final qt3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            qt3 qt3Var = this.b;
                            switch (b6) {
                                case 0:
                                    qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qt3Var.g(i7, str6);
                                    return;
                                case 1:
                                    qt3Var.f(i7, str6);
                                    return;
                                case 2:
                                    qt3Var.J = SystemClock.elapsedRealtime() + 400;
                                    qt3Var.g(i7, str6);
                                    return;
                                default:
                                    qt3Var.g(i7, str6);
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
            b(new ht3(this, (byte) 0), 1300L);
            return;
        }
        int i7 = 0;
        if (this.l == null) {
            i();
        }
        int i8 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = ts3.f(context, i8, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean C = DictationAsr.C();
            boolean H = DictationAsr.H();
            this.t = H;
            if (H) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.H()) {
                        yr3[] a0 = DictationAsr.a0();
                        int length3 = a0.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length3) {
                                yr3 yr3Var = a0[i9];
                                if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
                                    z = true;
                                    break;
                                }
                                i9++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (C && DictationAsr.F()) {
                    String string = ep7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        re3Var = DictationAsr.o0(string, this.m);
                    } else {
                        re3Var = null;
                    }
                    if (re3Var != null) {
                        this.m = re3Var;
                    }
                } else {
                    ArrayList h = ts3.h(context);
                    int size = h.size();
                    re3 re3Var2 = null;
                    while (i7 < size) {
                        Object obj = h.get(i7);
                        i7++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (re3Var2 = DictationAsr.o0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (re3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = ep7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            re3Var2 = DictationAsr.o0(string2, this.m);
                        }
                    }
                    if (re3Var2 == null) {
                        re3 re3Var3 = this.m;
                        re3Var2 = new re3((yr3) re3Var3.b, re3Var3.q(), (List) this.m.d, (byte) 4);
                    }
                    this.m = re3Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.q());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(ep7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            pj4.b(sb4.toString());
            if (this.t && C && !DictationAsr.I((yr3) this.m.b) && !DictationAsr.D((yr3) this.m.b)) {
                le9.s(((yr3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        re3 h;
        es3 es3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        pj4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new ht3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final ys3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (es3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                es3Var.d();
                es3 es3Var2 = this.l;
                final byte[] b = es3Var2.b(0, es3Var2.c());
                final it3 it3Var = new it3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new gj3(b, new yvc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            qt3 qt3Var = qt3.this;
                            if (!qt3Var.i) {
                                if (i2 == qt3Var.s) {
                                    if (z2 && num.intValue() - qt3Var.E < 1000) {
                                        qt3Var.l(n);
                                        qt3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = qt3Var.E;
                                    it3 it3Var2 = it3Var;
                                    if (intValue <= i4) {
                                        it3Var2.d(i4, 0L, qt3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, it3Var2, qt3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 20));
                    return;
                } else {
                    DictationLid.j(i3, it3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                es3 es3Var3 = this.l;
                if (es3Var3 != null) {
                    es3Var3.d();
                }
                n(h.q());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
