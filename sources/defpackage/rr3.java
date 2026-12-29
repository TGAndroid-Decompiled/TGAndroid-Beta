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
public final class rr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public eq3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final pr3 I;
    public long J;
    public final pr3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final qr3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final xr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public eq3 l;
    public cl2 m;
    public boolean n;
    public cq3 o;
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

    public rr3(Context context, int i, long j, boolean z, qr3 qr3Var) {
        xr3 xr3Var = new xr3();
        this.g = xr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new pr3(this, (byte) 0);
        this.K = new pr3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = qr3Var;
        xr3Var.g = new ic3((byte) 28);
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
        this.f.postAtTime(new ah3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        cq3 cq3Var = this.o;
        if (cq3Var != null) {
            cq3Var.p = true;
        }
        eq3 eq3Var = this.l;
        if (eq3Var != null) {
            eq3Var.d();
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
        cq3 cq3Var = this.o;
        if (cq3Var != null) {
            cq3Var.p = true;
        }
        eq3 eq3Var = this.l;
        if (eq3Var != null) {
            eq3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = nu8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        ug4.b(p.toString());
        this.d.g(m, str);
    }

    public final void e() {
        cq3 cq3Var = this.o;
        if (cq3Var == null) {
            eq3 eq3Var = this.l;
            if (eq3Var != null) {
                eq3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        cq3Var.s = new ir3(this, (byte) 1);
        cq3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            xr3 xr3Var = this.g;
            boolean g = xr3Var.g(i);
            StringBuilder m = mob.m(i, "Dictation: session ", " final ");
            m.append(xr3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            y69.r(str2, m);
            if (g) {
                if (!xr3Var.g(i)) {
                    StringBuilder m2 = mob.m(i, "session ", " STALE final ignored (current ");
                    m2.append(xr3Var.e);
                    m2.append(", open ");
                    m2.append(xr3Var.f);
                    m2.append("): ");
                    m2.append(xr3.b(str));
                    xr3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = xr3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = xr3.n(trim);
                        ArrayList n2 = xr3.n(xr3Var.b);
                        if (!n2.isEmpty() && xr3.l(n, n2, Math.min(3, n2.size()))) {
                            xr3Var.b = "";
                            xr3Var.c = trim;
                        } else {
                            xr3Var.a(trim, xr3Var.d);
                        }
                    }
                    xr3Var.c("final");
                    z = !m3.equals(xr3Var.m());
                }
                if (z) {
                    this.d.l(xr3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            xr3 xr3Var = this.g;
            boolean z = false;
            if (!xr3Var.g(i)) {
                StringBuilder m = mob.m(i, "session ", " STALE partial ignored (current ");
                m.append(xr3Var.e);
                m.append(", open ");
                m.append(xr3Var.f);
                m.append("): ");
                m.append(xr3.b(str));
                xr3Var.i(m.toString());
            } else {
                String m2 = xr3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                xr3Var.a(trim, z);
                z = !m2.equals(xr3Var.m());
            }
            if (z && !this.h) {
                this.d.l(xr3Var.m());
            }
        }
    }

    public final cl2 h() {
        yp3 j0;
        ArrayList h = tq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new cl2(j0, language, this.k, (byte) 8);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            eq3 eq3Var = this.B;
            if (eq3Var != null) {
                this.l = eq3Var;
                eq3Var.g = new mr3(this, (byte) 0);
                this.m = DictationAsr.w0(tq3.f(this.a, this.b, this.c));
                return;
            }
            cl2 w0 = DictationAsr.w0(tq3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                eq3 eq3Var2 = new eq3();
                this.l = eq3Var2;
                mr3 mr3Var = new mr3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    eq3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = eq3Var2.e;
                } catch (Exception e) {
                    ug4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = eq3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    eq3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    eq3Var2.e = null;
                    ug4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new ah3(eq3Var2, mr3Var, (byte) 17), "DictationAudio");
                eq3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(cl2 cl2Var) {
        k(cl2Var, this.A);
    }

    public final void k(final cl2 cl2Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = cl2Var;
        final String str = ((yp3) cl2Var.b).a + ":" + ((String) cl2Var.c);
        DictationAsr.O0((yp3) cl2Var.b, z, new zp3() {
            @Override
            public final void a(boolean z2) {
                bq3 bq3Var;
                int i2;
                String str2;
                bq3 bq3Var2;
                bq3 bq3Var3;
                rr3 rr3Var = rr3.this;
                int i3 = i;
                String str3 = str;
                cl2 cl2Var2 = cl2Var;
                if (!rr3Var.i && i3 == rr3Var.s) {
                    if (!z2) {
                        rr3Var.d("speech model download failed");
                        return;
                    }
                    if (rr3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = rr3Var.p) != null && (bq3Var2 = rr3Var.o.h) != null && ((bq3Var3 = (bq3) rr3Var.q.get(str2)) == null || bq3Var2.c >= bq3Var3.c)) {
                            rr3Var.q.put(rr3Var.p, bq3Var2);
                        }
                        rr3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        bq3Var = (bq3) rr3Var.q.get(str3);
                    } else {
                        bq3Var = null;
                    }
                    rr3Var.p = str3;
                    cq3 cq3Var = new cq3(rr3Var.l, cl2Var2, bq3Var, new tg(rr3Var, i3, cl2Var2, (byte) 4));
                    rr3Var.o = cq3Var;
                    cq3Var.t = DictationAsr.z(rr3Var.b, rr3Var.c, null);
                    if (bq3Var != null) {
                        StringBuilder p = nu8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(bq3Var.a.length());
                        p.append(" chars) from ");
                        p.append(bq3Var.c / 32);
                        p.append(" ms");
                        ug4.b(p.toString());
                    }
                    cq3 cq3Var2 = rr3Var.o;
                    if (bq3Var != null) {
                        i2 = bq3Var.c;
                    } else {
                        i2 = 0;
                    }
                    cq3Var2.getClass();
                    new Thread(new l23(cq3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (rr3Var.h) {
                        rr3Var.e();
                    }
                }
            }
        });
    }

    public final void l(zq3 zq3Var) {
        String str = this.H;
        if (str != null && zq3Var != null && str.equals(zq3Var.a) && zq3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(mk7.g1().getString("tinylid_lang", null))) {
                mk7.g1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        yp3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new cl2(j0, str, this.k, (byte) 8), true);
        }
    }

    public final void n(String str) {
        if (str != null && !tq3.i(str, this.C)) {
            this.C = str;
            this.d.I(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        cl2 cl2Var;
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
        y69.r(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new sd((byte) 10), 500L);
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
                    public final rr3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        rr3 rr3Var = this.b;
                        switch (b6) {
                            case 0:
                                rr3Var.j = i4;
                                xr3 xr3Var = rr3Var.g;
                                if (xr3Var.f) {
                                    xr3Var.c("superseded");
                                }
                                xr3Var.e = i4;
                                xr3Var.f = true;
                                xr3Var.b = "";
                                xr3Var.c = "";
                                xr3Var.d = false;
                                xr3Var.i("session " + i4 + " begin");
                                ug4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                xr3 xr3Var2 = rr3Var.g;
                                if (!rr3Var.i) {
                                    if (!xr3Var2.g(i4) && i4 != rr3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder m = mob.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    y69.r(str6, m);
                                    if (z3) {
                                        xr3Var2.f(i4, "no match");
                                        rr3Var.d.l(xr3Var2.m());
                                        if (rr3Var.h) {
                                            rr3Var.d(null);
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
                    b(new ir3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final rr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            rr3 rr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    rr3Var.j = i42;
                                    xr3 xr3Var = rr3Var.g;
                                    if (xr3Var.f) {
                                        xr3Var.c("superseded");
                                    }
                                    xr3Var.e = i42;
                                    xr3Var.f = true;
                                    xr3Var.b = "";
                                    xr3Var.c = "";
                                    xr3Var.d = false;
                                    xr3Var.i("session " + i42 + " begin");
                                    ug4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    xr3 xr3Var2 = rr3Var.g;
                                    if (!rr3Var.i) {
                                        if (!xr3Var2.g(i42) && i42 != rr3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder m = mob.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        y69.r(str6, m);
                                        if (z3) {
                                            xr3Var2.f(i42, "no match");
                                            rr3Var.d.l(xr3Var2.m());
                                            if (rr3Var.h) {
                                                rr3Var.d(null);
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
                                        public final rr3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            rr3 rr3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    rr3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    rr3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    rr3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    rr3Var.g(i7, str6);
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
                                public final rr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    rr3 rr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            rr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i7, str6);
                                            return;
                                        default:
                                            rr3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final rr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    rr3 rr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            rr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            rr3Var.g(i7, str6);
                                            return;
                                        default:
                                            rr3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new sd((byte) 10), 650L);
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
                        public final rr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            rr3 rr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    rr3Var.g(i7, str6);
                                    return;
                                case 1:
                                    rr3Var.f(i7, str6);
                                    return;
                                case 2:
                                    rr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    rr3Var.g(i7, str6);
                                    return;
                                default:
                                    rr3Var.g(i7, str6);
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
            b(new ir3(this, (byte) 0), 1300L);
            return;
        }
        int i7 = 0;
        if (this.l == null) {
            i();
        }
        int i8 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = tq3.f(context, i8, j4);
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
                        yp3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length3) {
                                yp3 yp3Var = k0[i9];
                                if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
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
                if (M && DictationAsr.P()) {
                    String string = mk7.g1().getString("tinylid_lang", null);
                    if (string != null) {
                        cl2Var = DictationAsr.z0(string, this.m);
                    } else {
                        cl2Var = null;
                    }
                    if (cl2Var != null) {
                        this.m = cl2Var;
                    }
                } else {
                    ArrayList h = tq3.h(context);
                    int size = h.size();
                    cl2 cl2Var2 = null;
                    while (i7 < size) {
                        Object obj = h.get(i7);
                        i7++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (cl2Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (cl2Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = mk7.g1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            cl2Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (cl2Var2 == null) {
                        cl2 cl2Var3 = this.m;
                        cl2Var2 = new cl2((yp3) cl2Var3.b, cl2Var3.o(), (List) this.m.d, (byte) 8);
                    }
                    this.m = cl2Var2;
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
            sb4.append(mk7.g1().getString("tinylid_lang", null));
            sb4.append(")");
            ug4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((yp3) this.m.b) && !DictationAsr.N((yp3) this.m.b)) {
                y69.r(((yp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        cl2 h;
        eq3 eq3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        ug4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.l(this.g.m());
            handler.postDelayed(new ir3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final zq3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (eq3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                eq3Var.d();
                eq3 eq3Var2 = this.l;
                final byte[] b = eq3Var2.b(0, eq3Var2.c());
                final jr3 jr3Var = new jr3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new ah3(b, new ubf() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            rr3 rr3Var = rr3.this;
                            if (!rr3Var.i) {
                                if (i2 == rr3Var.s) {
                                    if (z2 && num.intValue() - rr3Var.E < 1000) {
                                        rr3Var.l(n);
                                        rr3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = rr3Var.E;
                                    jr3 jr3Var2 = jr3Var;
                                    if (intValue <= i4) {
                                        jr3Var2.d(i4, 0L, rr3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, jr3Var2, rr3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 21));
                    return;
                } else {
                    DictationLid.j(i3, jr3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                eq3 eq3Var3 = this.l;
                if (eq3Var3 != null) {
                    eq3Var3.d();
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
