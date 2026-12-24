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
public final class fr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public tp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final dr3 I;
    public long J;
    public final dr3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final er3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final lr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public tp3 l;
    public ue3 m;
    public boolean n;
    public rp3 o;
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

    public fr3(Context context, int i, long j, boolean z, er3 er3Var) {
        lr3 lr3Var = new lr3();
        this.g = lr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new dr3(this, (byte) 0);
        this.K = new dr3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = er3Var;
        lr3Var.g = new tc3((byte) 23);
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
        this.f.postAtTime(new uj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        rp3 rp3Var = this.o;
        if (rp3Var != null) {
            rp3Var.p = true;
        }
        tp3 tp3Var = this.l;
        if (tp3Var != null) {
            tp3Var.d();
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
        rp3 rp3Var = this.o;
        if (rp3Var != null) {
            rp3Var.p = true;
        }
        tp3 tp3Var = this.l;
        if (tp3Var != null) {
            tp3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = vu8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        zf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        rp3 rp3Var = this.o;
        if (rp3Var == null) {
            tp3 tp3Var = this.l;
            if (tp3Var != null) {
                tp3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        rp3Var.s = new wq3(this, (byte) 1);
        rp3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            lr3 lr3Var = this.g;
            boolean g = lr3Var.g(i);
            StringBuilder m = nu9.m(i, "Dictation: session ", " final ");
            m.append(lr3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            nu9.s(str2, m);
            if (g) {
                if (!lr3Var.g(i)) {
                    StringBuilder m2 = nu9.m(i, "session ", " STALE final ignored (current ");
                    m2.append(lr3Var.e);
                    m2.append(", open ");
                    m2.append(lr3Var.f);
                    m2.append("): ");
                    m2.append(lr3.b(str));
                    lr3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = lr3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = lr3.n(trim);
                        ArrayList n2 = lr3.n(lr3Var.b);
                        if (!n2.isEmpty() && lr3.l(n, n2, Math.min(3, n2.size()))) {
                            lr3Var.b = "";
                            lr3Var.c = trim;
                        } else {
                            lr3Var.a(trim, lr3Var.d);
                        }
                    }
                    lr3Var.c("final");
                    z = !m3.equals(lr3Var.m());
                }
                if (z) {
                    this.d.f(lr3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            lr3 lr3Var = this.g;
            boolean z = false;
            if (!lr3Var.g(i)) {
                StringBuilder m = nu9.m(i, "session ", " STALE partial ignored (current ");
                m.append(lr3Var.e);
                m.append(", open ");
                m.append(lr3Var.f);
                m.append("): ");
                m.append(lr3.b(str));
                lr3Var.i(m.toString());
            } else {
                String m2 = lr3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                lr3Var.a(trim, z);
                z = !m2.equals(lr3Var.m());
            }
            if (z && !this.h) {
                this.d.f(lr3Var.m());
            }
        }
    }

    public final ue3 h() {
        np3 j0;
        ArrayList h = iq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new ue3(j0, language, this.k, (byte) 1);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            tp3 tp3Var = this.B;
            if (tp3Var != null) {
                this.l = tp3Var;
                tp3Var.g = new ar3(this, (byte) 0);
                this.m = DictationAsr.w0(iq3.f(this.a, this.b, this.c));
                return;
            }
            ue3 w0 = DictationAsr.w0(iq3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                tp3 tp3Var2 = new tp3();
                this.l = tp3Var2;
                ar3 ar3Var = new ar3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    tp3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = tp3Var2.e;
                } catch (Exception e) {
                    zf4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = tp3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    tp3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    tp3Var2.e = null;
                    zf4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new uj3(tp3Var2, ar3Var, (byte) 14), "DictationAudio");
                tp3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(ue3 ue3Var) {
        k(ue3Var, this.A);
    }

    public final void k(final ue3 ue3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = ue3Var;
        final String str = ((np3) ue3Var.b).a + ":" + ((String) ue3Var.c);
        DictationAsr.O0((np3) ue3Var.b, z, new op3() {
            @Override
            public final void a(boolean z2) {
                qp3 qp3Var;
                int i2;
                String str2;
                qp3 qp3Var2;
                qp3 qp3Var3;
                fr3 fr3Var = fr3.this;
                int i3 = i;
                String str3 = str;
                ue3 ue3Var2 = ue3Var;
                if (!fr3Var.i && i3 == fr3Var.s) {
                    if (!z2) {
                        fr3Var.d("speech model download failed");
                        return;
                    }
                    if (fr3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = fr3Var.p) != null && (qp3Var2 = fr3Var.o.h) != null && ((qp3Var3 = (qp3) fr3Var.q.get(str2)) == null || qp3Var2.c >= qp3Var3.c)) {
                            fr3Var.q.put(fr3Var.p, qp3Var2);
                        }
                        fr3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        qp3Var = (qp3) fr3Var.q.get(str3);
                    } else {
                        qp3Var = null;
                    }
                    fr3Var.p = str3;
                    rp3 rp3Var = new rp3(fr3Var.l, ue3Var2, qp3Var, new wf(fr3Var, i3, ue3Var2, (byte) 4));
                    fr3Var.o = rp3Var;
                    rp3Var.t = DictationAsr.z(fr3Var.b, fr3Var.c, null);
                    if (qp3Var != null) {
                        StringBuilder p = vu8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(qp3Var.a.length());
                        p.append(" chars) from ");
                        p.append(qp3Var.c / 32);
                        p.append(" ms");
                        zf4.b(p.toString());
                    }
                    rp3 rp3Var2 = fr3Var.o;
                    if (qp3Var != null) {
                        i2 = qp3Var.c;
                    } else {
                        i2 = 0;
                    }
                    rp3Var2.getClass();
                    new Thread(new d33(rp3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (fr3Var.h) {
                        fr3Var.e();
                    }
                }
            }
        });
    }

    public final void l(nq3 nq3Var) {
        String str = this.H;
        if (str != null && nq3Var != null && str.equals(nq3Var.a) && nq3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(pk7.e1().getString("tinylid_lang", null))) {
                pk7.e1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        np3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new ue3(j0, str, this.k, (byte) 1), true);
        }
    }

    public final void n(String str) {
        if (str != null && !iq3.i(str, this.C)) {
            this.C = str;
            this.d.i(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        ue3 ue3Var;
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
        nu9.s(str2, sb);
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
                    public final fr3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        fr3 fr3Var = this.b;
                        switch (b6) {
                            case 0:
                                fr3Var.j = i4;
                                lr3 lr3Var = fr3Var.g;
                                if (lr3Var.f) {
                                    lr3Var.c("superseded");
                                }
                                lr3Var.e = i4;
                                lr3Var.f = true;
                                lr3Var.b = "";
                                lr3Var.c = "";
                                lr3Var.d = false;
                                lr3Var.i("session " + i4 + " begin");
                                zf4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                lr3 lr3Var2 = fr3Var.g;
                                if (!fr3Var.i) {
                                    if (!lr3Var2.g(i4) && i4 != fr3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder m = nu9.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    nu9.s(str6, m);
                                    if (z3) {
                                        lr3Var2.f(i4, "no match");
                                        fr3Var.d.f(lr3Var2.m());
                                        if (fr3Var.h) {
                                            fr3Var.d(null);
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
                    b(new wq3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final fr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            fr3 fr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    fr3Var.j = i42;
                                    lr3 lr3Var = fr3Var.g;
                                    if (lr3Var.f) {
                                        lr3Var.c("superseded");
                                    }
                                    lr3Var.e = i42;
                                    lr3Var.f = true;
                                    lr3Var.b = "";
                                    lr3Var.c = "";
                                    lr3Var.d = false;
                                    lr3Var.i("session " + i42 + " begin");
                                    zf4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    lr3 lr3Var2 = fr3Var.g;
                                    if (!fr3Var.i) {
                                        if (!lr3Var2.g(i42) && i42 != fr3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder m = nu9.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        nu9.s(str6, m);
                                        if (z3) {
                                            lr3Var2.f(i42, "no match");
                                            fr3Var.d.f(lr3Var2.m());
                                            if (fr3Var.h) {
                                                fr3Var.d(null);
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
                                        public final fr3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            fr3 fr3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    fr3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    fr3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    fr3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    fr3Var.g(i7, str6);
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
                                public final fr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    fr3 fr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            fr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i7, str6);
                                            return;
                                        default:
                                            fr3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final fr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    fr3 fr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            fr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            fr3Var.g(i7, str6);
                                            return;
                                        default:
                                            fr3Var.g(i7, str6);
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
                        public final fr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            fr3 fr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    fr3Var.g(i7, str6);
                                    return;
                                case 1:
                                    fr3Var.f(i7, str6);
                                    return;
                                case 2:
                                    fr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    fr3Var.g(i7, str6);
                                    return;
                                default:
                                    fr3Var.g(i7, str6);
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
            b(new wq3(this, (byte) 0), 1300L);
            return;
        }
        int i7 = 0;
        if (this.l == null) {
            i();
        }
        int i8 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = iq3.f(context, i8, j4);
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
                        np3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length3) {
                                np3 np3Var = k0[i9];
                                if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
                    String string = pk7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        ue3Var = DictationAsr.z0(string, this.m);
                    } else {
                        ue3Var = null;
                    }
                    if (ue3Var != null) {
                        this.m = ue3Var;
                    }
                } else {
                    ArrayList h = iq3.h(context);
                    int size = h.size();
                    ue3 ue3Var2 = null;
                    while (i7 < size) {
                        Object obj = h.get(i7);
                        i7++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (ue3Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (ue3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = pk7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            ue3Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (ue3Var2 == null) {
                        ue3 ue3Var3 = this.m;
                        ue3Var2 = new ue3((np3) ue3Var3.b, ue3Var3.s(), (List) this.m.d, (byte) 1);
                    }
                    this.m = ue3Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.s());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(pk7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            zf4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((np3) this.m.b) && !DictationAsr.N((np3) this.m.b)) {
                nu9.s(((np3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        ue3 h;
        tp3 tp3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        zf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new wq3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final nq3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (tp3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                tp3Var.d();
                tp3 tp3Var2 = this.l;
                final byte[] b = tp3Var2.b(0, tp3Var2.c());
                final xq3 xq3Var = new xq3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new uj3(b, new cqc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            fr3 fr3Var = fr3.this;
                            if (!fr3Var.i) {
                                if (i2 == fr3Var.s) {
                                    if (z2 && num.intValue() - fr3Var.E < 1000) {
                                        fr3Var.l(n);
                                        fr3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = fr3Var.E;
                                    xq3 xq3Var2 = xq3Var;
                                    if (intValue <= i4) {
                                        xq3Var2.a(fr3Var.G, 0L, i4);
                                        return;
                                    }
                                    DictationLid.j(i3, xq3Var2, fr3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 18));
                    return;
                } else {
                    DictationLid.j(i3, xq3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                tp3 tp3Var3 = this.l;
                if (tp3Var3 != null) {
                    tp3Var3.d();
                }
                n(h.s());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
