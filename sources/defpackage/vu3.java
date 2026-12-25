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
public final class vu3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public jt3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final tu3 I;
    public long J;
    public final tu3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final uu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final bv3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public jt3 l;
    public z63 m;
    public boolean n;
    public ht3 o;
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

    public vu3(Context context, int i, long j, boolean z, uu3 uu3Var) {
        bv3 bv3Var = new bv3();
        this.g = bv3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new tu3(this, (byte) 0);
        this.K = new tu3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = uu3Var;
        bv3Var.g = new kf3((byte) 28);
    }

    public final String a() {
        if (!this.u && DictationAsr.M()) {
            String[] c0 = DictationAsr.c0();
            if (c0.length == 0) {
                return null;
            }
            return TextUtils.join(",", c0);
        }
        return DictationAsr.d0(DictationLid.d, this.m);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new bk3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ht3 ht3Var = this.o;
        if (ht3Var != null) {
            ht3Var.p = true;
        }
        jt3 jt3Var = this.l;
        if (jt3Var != null) {
            jt3Var.d();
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
        ht3 ht3Var = this.o;
        if (ht3Var != null) {
            ht3Var.p = true;
        }
        jt3 jt3Var = this.l;
        if (jt3Var != null) {
            jt3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = k09.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        rk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        ht3 ht3Var = this.o;
        if (ht3Var == null) {
            jt3 jt3Var = this.l;
            if (jt3Var != null) {
                jt3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        ht3Var.s = new mu3(this, (byte) 1);
        ht3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            bv3 bv3Var = this.g;
            boolean g = bv3Var.g(i);
            StringBuilder l = bxb.l(i, "Dictation: session ", " final ");
            l.append(bv3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            hd9.r(str2, l);
            if (g) {
                if (!bv3Var.g(i)) {
                    StringBuilder l2 = bxb.l(i, "session ", " STALE final ignored (current ");
                    l2.append(bv3Var.e);
                    l2.append(", open ");
                    l2.append(bv3Var.f);
                    l2.append("): ");
                    l2.append(bv3.b(str));
                    bv3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = bv3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = bv3.n(trim);
                        ArrayList n2 = bv3.n(bv3Var.b);
                        if (!n2.isEmpty() && bv3.l(n, n2, Math.min(3, n2.size()))) {
                            bv3Var.b = "";
                            bv3Var.c = trim;
                        } else {
                            bv3Var.a(trim, bv3Var.d);
                        }
                    }
                    bv3Var.c("final");
                    z = !m.equals(bv3Var.m());
                }
                if (z) {
                    this.d.i(bv3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            bv3 bv3Var = this.g;
            boolean z = false;
            if (!bv3Var.g(i)) {
                StringBuilder l = bxb.l(i, "session ", " STALE partial ignored (current ");
                l.append(bv3Var.e);
                l.append(", open ");
                l.append(bv3Var.f);
                l.append("): ");
                l.append(bv3.b(str));
                bv3Var.i(l.toString());
            } else {
                String m = bv3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                bv3Var.a(trim, z);
                z = !m.equals(bv3Var.m());
            }
            if (z && !this.h) {
                this.d.i(bv3Var.m());
            }
        }
    }

    public final z63 h() {
        dt3 j0;
        ArrayList h = yt3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new z63(j0, language, this.k, (byte) 5);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            jt3 jt3Var = this.B;
            if (jt3Var != null) {
                this.l = jt3Var;
                jt3Var.g = new qu3(this, (byte) 0);
                this.m = DictationAsr.w0(yt3.f(this.a, this.b, this.c));
                return;
            }
            z63 w0 = DictationAsr.w0(yt3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                jt3 jt3Var2 = new jt3();
                this.l = jt3Var2;
                qu3 qu3Var = new qu3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    jt3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = jt3Var2.e;
                } catch (Exception e) {
                    rk4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = jt3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    jt3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    jt3Var2.e = null;
                    rk4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new bk3(jt3Var2, qu3Var, (byte) 17), "DictationAudio");
                jt3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(z63 z63Var) {
        k(z63Var, this.A);
    }

    public final void k(final z63 z63Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = z63Var;
        final String str = ((dt3) z63Var.b).a + ":" + ((String) z63Var.c);
        DictationAsr.O0((dt3) z63Var.b, z, new et3() {
            @Override
            public final void a(boolean z2) {
                gt3 gt3Var;
                int i2;
                String str2;
                gt3 gt3Var2;
                gt3 gt3Var3;
                vu3 vu3Var = vu3.this;
                int i3 = i;
                String str3 = str;
                z63 z63Var2 = z63Var;
                if (!vu3Var.i && i3 == vu3Var.s) {
                    if (!z2) {
                        vu3Var.d("speech model download failed");
                        return;
                    }
                    if (vu3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = vu3Var.p) != null && (gt3Var2 = vu3Var.o.h) != null && ((gt3Var3 = (gt3) vu3Var.q.get(str2)) == null || gt3Var2.c >= gt3Var3.c)) {
                            vu3Var.q.put(vu3Var.p, gt3Var2);
                        }
                        vu3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        gt3Var = (gt3) vu3Var.q.get(str3);
                    } else {
                        gt3Var = null;
                    }
                    vu3Var.p = str3;
                    ht3 ht3Var = new ht3(vu3Var.l, z63Var2, gt3Var, new xg(vu3Var, i3, z63Var2, (byte) 4));
                    vu3Var.o = ht3Var;
                    ht3Var.t = DictationAsr.z(vu3Var.b, vu3Var.c, null);
                    if (gt3Var != null) {
                        StringBuilder p = k09.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(gt3Var.a.length());
                        p.append(" chars) from ");
                        p.append(gt3Var.c / 32);
                        p.append(" ms");
                        rk4.b(p.toString());
                    }
                    ht3 ht3Var2 = vu3Var.o;
                    if (gt3Var != null) {
                        i2 = gt3Var.c;
                    } else {
                        i2 = 0;
                    }
                    ht3Var2.getClass();
                    new Thread(new l53(ht3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (vu3Var.h) {
                        vu3Var.e();
                    }
                }
            }
        });
    }

    public final void l(du3 du3Var) {
        String str = this.H;
        if (str != null && du3Var != null && str.equals(du3Var.a) && du3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(cq7.g1().getString("tinylid_lang", null))) {
                cq7.g1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        dt3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new z63(j0, str, this.k, (byte) 5), true);
        }
    }

    public final void n(String str) {
        if (str != null && !yt3.i(str, this.C)) {
            this.C = str;
            this.d.o(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        z63 z63Var;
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
        hd9.r(str2, sb);
        int i2 = 5;
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new wd((byte) 10), 500L);
            int i3 = 0;
            while (i3 < i2) {
                final int i4 = i3 + 1;
                String[] strArr = O[i3];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i3 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final vu3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i5 = i4;
                        vu3 vu3Var = this.b;
                        switch (b6) {
                            case 0:
                                vu3Var.j = i5;
                                bv3 bv3Var = vu3Var.g;
                                if (bv3Var.f) {
                                    bv3Var.c("superseded");
                                }
                                bv3Var.e = i5;
                                bv3Var.f = true;
                                bv3Var.b = "";
                                bv3Var.c = "";
                                bv3Var.d = false;
                                bv3Var.i("session " + i5 + " begin");
                                rk4.b("Dictation: session " + i5 + " start (simulated)");
                                return;
                            default:
                                bv3 bv3Var2 = vu3Var.g;
                                if (!vu3Var.i) {
                                    if (!bv3Var2.g(i5) && i5 != vu3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder l = bxb.l(i5, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    hd9.r(str6, l);
                                    if (z3) {
                                        bv3Var2.f(i5, "no match");
                                        vu3Var.d.i(bv3Var2.m());
                                        if (vu3Var.h) {
                                            vu3Var.d(null);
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
                int i5 = 3;
                if (i3 == 2) {
                    b(new mu3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final vu3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i52 = i4;
                            vu3 vu3Var = this.b;
                            switch (b6) {
                                case 0:
                                    vu3Var.j = i52;
                                    bv3 bv3Var = vu3Var.g;
                                    if (bv3Var.f) {
                                        bv3Var.c("superseded");
                                    }
                                    bv3Var.e = i52;
                                    bv3Var.f = true;
                                    bv3Var.b = "";
                                    bv3Var.c = "";
                                    bv3Var.d = false;
                                    bv3Var.i("session " + i52 + " begin");
                                    rk4.b("Dictation: session " + i52 + " start (simulated)");
                                    return;
                                default:
                                    bv3 bv3Var2 = vu3Var.g;
                                    if (!vu3Var.i) {
                                        if (!bv3Var2.g(i52) && i52 != vu3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder l = bxb.l(i52, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        hd9.r(str6, l);
                                        if (z3) {
                                            bv3Var2.f(i52, "no match");
                                            vu3Var.d.i(bv3Var2.m());
                                            if (vu3Var.h) {
                                                vu3Var.d(null);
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
                    int i6 = b4;
                    while (i6 < length) {
                        String[] split2 = split[i6].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i7 = b4;
                        while (i7 < split2.length) {
                            if (i7 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i7]);
                            final String sb3 = sb2.toString();
                            if (i3 == i5) {
                                if (split2[i7].equals("now")) {
                                    b3 = 300;
                                } else if (split2[i7].equals("text")) {
                                    b3 = 800;
                                } else if (split2[i7].equals("word")) {
                                    b3 = 1100;
                                } else if (split2[i7].equals("pause")) {
                                    b3 = 1500;
                                } else {
                                    b3 = b4;
                                }
                                j2 = b3;
                            } else {
                                j2 = 0;
                            }
                            long length2 = (split2[i7].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i7].equals("feature")) {
                                if (split2[i7].equals("office")) {
                                    b2 = 0;
                                } else {
                                    b(new Runnable(this) {
                                        public final vu3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i8 = i4;
                                            vu3 vu3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    vu3Var.g(i8, str6);
                                                    return;
                                                case 1:
                                                    vu3Var.f(i8, str6);
                                                    return;
                                                case 2:
                                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    vu3Var.g(i8, str6);
                                                    return;
                                                default:
                                                    vu3Var.g(i8, str6);
                                                    return;
                                            }
                                        }
                                    }, length2);
                                    i = 3;
                                    i7++;
                                    i5 = i;
                                    b4 = 0;
                                    c = ' ';
                                }
                            } else {
                                b2 = b4;
                            }
                            String substring = sb3.substring(b2, sb3.length() - split2[i7].length());
                            if (split2[i7].equals("feature")) {
                                str3 = "feet";
                            } else {
                                str3 = "offers";
                            }
                            final String concat = substring.concat(str3);
                            b(new Runnable(this) {
                                public final vu3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i8 = i4;
                                    vu3 vu3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            vu3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i8, str6);
                                            return;
                                        default:
                                            vu3Var.g(i8, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final vu3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i8 = i4;
                                    vu3 vu3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            vu3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i8, str6);
                                            return;
                                        default:
                                            vu3Var.g(i8, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i7++;
                            i5 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new wd((byte) 10), 650L);
                        i6++;
                        i5 = i5;
                        c = ' ';
                        b4 = 0;
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final vu3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i8 = i4;
                            vu3 vu3Var = this.b;
                            switch (b6) {
                                case 0:
                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    vu3Var.g(i8, str6);
                                    return;
                                case 1:
                                    vu3Var.f(i8, str6);
                                    return;
                                case 2:
                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    vu3Var.g(i8, str6);
                                    return;
                                default:
                                    vu3Var.g(i8, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i3 = i4;
                i2 = 5;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j3 = 0;
            }
            b(new mu3(this, (byte) 0), 1300L);
            return;
        }
        int i8 = 0;
        if (this.l == null) {
            i();
        }
        int i9 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = yt3.f(context, i9, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean M = DictationAsr.M();
            boolean R = DictationAsr.R();
            this.t = R;
            if (R) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.R()) {
                        dt3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length3) {
                                dt3 dt3Var = k0[i10];
                                if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
                                    z = true;
                                    break;
                                }
                                i10++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (M && DictationAsr.P()) {
                    String string = cq7.g1().getString("tinylid_lang", null);
                    if (string != null) {
                        z63Var = DictationAsr.z0(string, this.m);
                    } else {
                        z63Var = null;
                    }
                    if (z63Var != null) {
                        this.m = z63Var;
                    }
                } else {
                    ArrayList h = yt3.h(context);
                    int size = h.size();
                    z63 z63Var2 = null;
                    while (i8 < size) {
                        Object obj = h.get(i8);
                        i8++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (z63Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (z63Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = cq7.g1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            z63Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (z63Var2 == null) {
                        z63 z63Var3 = this.m;
                        z63Var2 = new z63((dt3) z63Var3.b, z63Var3.o(), (List) this.m.d, (byte) 5);
                    }
                    this.m = z63Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.o());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(cq7.g1().getString("tinylid_lang", null));
            sb4.append(")");
            rk4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((dt3) this.m.b) && !DictationAsr.N((dt3) this.m.b)) {
                hd9.r(((dt3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        z63 h;
        jt3 jt3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        rk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new mu3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final du3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (jt3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                jt3Var.d();
                jt3 jt3Var2 = this.l;
                final byte[] b = jt3Var2.b(0, jt3Var2.c());
                final nu3 nu3Var = new nu3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new bk3(b, new cxc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            vu3 vu3Var = vu3.this;
                            if (!vu3Var.i) {
                                if (i2 == vu3Var.s) {
                                    if (z2 && num.intValue() - vu3Var.E < 1000) {
                                        vu3Var.l(n);
                                        vu3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = vu3Var.E;
                                    nu3 nu3Var2 = nu3Var;
                                    if (intValue <= i4) {
                                        nu3Var2.d(i4, 0L, vu3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, nu3Var2, vu3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 21));
                    return;
                } else {
                    DictationLid.j(i3, nu3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                jt3 jt3Var3 = this.l;
                if (jt3Var3 != null) {
                    jt3Var3.d();
                }
                n(h.o());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
