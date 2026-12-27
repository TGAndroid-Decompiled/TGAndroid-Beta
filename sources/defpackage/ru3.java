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
public final class ru3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public et3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final pu3 I;
    public long J;
    public final pu3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final qu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final xu3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public et3 l;
    public t63 m;
    public boolean n;
    public ct3 o;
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

    public ru3(Context context, int i, long j, boolean z, qu3 qu3Var) {
        xu3 xu3Var = new xu3();
        this.g = xu3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new pu3(this, (byte) 0);
        this.K = new pu3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = qu3Var;
        xu3Var.g = new ef3((byte) 28);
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
        this.f.postAtTime(new uj3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ct3 ct3Var = this.o;
        if (ct3Var != null) {
            ct3Var.p = true;
        }
        et3 et3Var = this.l;
        if (et3Var != null) {
            et3Var.d();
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
        ct3 ct3Var = this.o;
        if (ct3Var != null) {
            ct3Var.p = true;
        }
        et3 et3Var = this.l;
        if (et3Var != null) {
            et3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = g19.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        mk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        ct3 ct3Var = this.o;
        if (ct3Var == null) {
            et3 et3Var = this.l;
            if (et3Var != null) {
                et3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        ct3Var.s = new iu3(this, (byte) 1);
        ct3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            xu3 xu3Var = this.g;
            boolean g = xu3Var.g(i);
            StringBuilder l = ayb.l(i, "Dictation: session ", " final ");
            l.append(xu3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            de9.r(str2, l);
            if (g) {
                if (!xu3Var.g(i)) {
                    StringBuilder l2 = ayb.l(i, "session ", " STALE final ignored (current ");
                    l2.append(xu3Var.e);
                    l2.append(", open ");
                    l2.append(xu3Var.f);
                    l2.append("): ");
                    l2.append(xu3.b(str));
                    xu3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = xu3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = xu3.n(trim);
                        ArrayList n2 = xu3.n(xu3Var.b);
                        if (!n2.isEmpty() && xu3.l(n, n2, Math.min(3, n2.size()))) {
                            xu3Var.b = "";
                            xu3Var.c = trim;
                        } else {
                            xu3Var.a(trim, xu3Var.d);
                        }
                    }
                    xu3Var.c("final");
                    z = !m.equals(xu3Var.m());
                }
                if (z) {
                    this.d.i(xu3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            xu3 xu3Var = this.g;
            boolean z = false;
            if (!xu3Var.g(i)) {
                StringBuilder l = ayb.l(i, "session ", " STALE partial ignored (current ");
                l.append(xu3Var.e);
                l.append(", open ");
                l.append(xu3Var.f);
                l.append("): ");
                l.append(xu3.b(str));
                xu3Var.i(l.toString());
            } else {
                String m = xu3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                xu3Var.a(trim, z);
                z = !m.equals(xu3Var.m());
            }
            if (z && !this.h) {
                this.d.i(xu3Var.m());
            }
        }
    }

    public final t63 h() {
        ys3 j0;
        ArrayList h = tt3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new t63(j0, language, this.k, (byte) 5);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            et3 et3Var = this.B;
            if (et3Var != null) {
                this.l = et3Var;
                et3Var.g = new mu3(this, (byte) 0);
                this.m = DictationAsr.w0(tt3.f(this.a, this.b, this.c));
                return;
            }
            t63 w0 = DictationAsr.w0(tt3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                et3 et3Var2 = new et3();
                this.l = et3Var2;
                mu3 mu3Var = new mu3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    et3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = et3Var2.e;
                } catch (Exception e) {
                    mk4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = et3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    et3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    et3Var2.e = null;
                    mk4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new uj3(et3Var2, mu3Var, (byte) 17), "DictationAudio");
                et3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(t63 t63Var) {
        k(t63Var, this.A);
    }

    public final void k(final t63 t63Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = t63Var;
        final String str = ((ys3) t63Var.b).a + ":" + ((String) t63Var.c);
        DictationAsr.O0((ys3) t63Var.b, z, new zs3() {
            @Override
            public final void a(boolean z2) {
                bt3 bt3Var;
                int i2;
                String str2;
                bt3 bt3Var2;
                bt3 bt3Var3;
                ru3 ru3Var = ru3.this;
                int i3 = i;
                String str3 = str;
                t63 t63Var2 = t63Var;
                if (!ru3Var.i && i3 == ru3Var.s) {
                    if (!z2) {
                        ru3Var.d("speech model download failed");
                        return;
                    }
                    if (ru3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = ru3Var.p) != null && (bt3Var2 = ru3Var.o.h) != null && ((bt3Var3 = (bt3) ru3Var.q.get(str2)) == null || bt3Var2.c >= bt3Var3.c)) {
                            ru3Var.q.put(ru3Var.p, bt3Var2);
                        }
                        ru3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        bt3Var = (bt3) ru3Var.q.get(str3);
                    } else {
                        bt3Var = null;
                    }
                    ru3Var.p = str3;
                    ct3 ct3Var = new ct3(ru3Var.l, t63Var2, bt3Var, new wg(ru3Var, i3, t63Var2, (byte) 4));
                    ru3Var.o = ct3Var;
                    ct3Var.t = DictationAsr.z(ru3Var.b, ru3Var.c, null);
                    if (bt3Var != null) {
                        StringBuilder p = g19.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(bt3Var.a.length());
                        p.append(" chars) from ");
                        p.append(bt3Var.c / 32);
                        p.append(" ms");
                        mk4.b(p.toString());
                    }
                    ct3 ct3Var2 = ru3Var.o;
                    if (bt3Var != null) {
                        i2 = bt3Var.c;
                    } else {
                        i2 = 0;
                    }
                    ct3Var2.getClass();
                    new Thread(new f53(ct3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (ru3Var.h) {
                        ru3Var.e();
                    }
                }
            }
        });
    }

    public final void l(zt3 zt3Var) {
        String str = this.H;
        if (str != null && zt3Var != null && str.equals(zt3Var.a) && zt3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(kq7.g1().getString("tinylid_lang", null))) {
                kq7.g1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        ys3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new t63(j0, str, this.k, (byte) 5), true);
        }
    }

    public final void n(String str) {
        if (str != null && !tt3.i(str, this.C)) {
            this.C = str;
            this.d.m(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        t63 t63Var;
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
        de9.r(str2, sb);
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
                    public final ru3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i5 = i4;
                        ru3 ru3Var = this.b;
                        switch (b6) {
                            case 0:
                                ru3Var.j = i5;
                                xu3 xu3Var = ru3Var.g;
                                if (xu3Var.f) {
                                    xu3Var.c("superseded");
                                }
                                xu3Var.e = i5;
                                xu3Var.f = true;
                                xu3Var.b = "";
                                xu3Var.c = "";
                                xu3Var.d = false;
                                xu3Var.i("session " + i5 + " begin");
                                mk4.b("Dictation: session " + i5 + " start (simulated)");
                                return;
                            default:
                                xu3 xu3Var2 = ru3Var.g;
                                if (!ru3Var.i) {
                                    if (!xu3Var2.g(i5) && i5 != ru3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder l = ayb.l(i5, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    de9.r(str6, l);
                                    if (z3) {
                                        xu3Var2.f(i5, "no match");
                                        ru3Var.d.i(xu3Var2.m());
                                        if (ru3Var.h) {
                                            ru3Var.d(null);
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
                    b(new iu3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final ru3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i52 = i4;
                            ru3 ru3Var = this.b;
                            switch (b6) {
                                case 0:
                                    ru3Var.j = i52;
                                    xu3 xu3Var = ru3Var.g;
                                    if (xu3Var.f) {
                                        xu3Var.c("superseded");
                                    }
                                    xu3Var.e = i52;
                                    xu3Var.f = true;
                                    xu3Var.b = "";
                                    xu3Var.c = "";
                                    xu3Var.d = false;
                                    xu3Var.i("session " + i52 + " begin");
                                    mk4.b("Dictation: session " + i52 + " start (simulated)");
                                    return;
                                default:
                                    xu3 xu3Var2 = ru3Var.g;
                                    if (!ru3Var.i) {
                                        if (!xu3Var2.g(i52) && i52 != ru3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder l = ayb.l(i52, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        de9.r(str6, l);
                                        if (z3) {
                                            xu3Var2.f(i52, "no match");
                                            ru3Var.d.i(xu3Var2.m());
                                            if (ru3Var.h) {
                                                ru3Var.d(null);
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
                                        public final ru3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i8 = i4;
                                            ru3 ru3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    ru3Var.g(i8, str6);
                                                    return;
                                                case 1:
                                                    ru3Var.f(i8, str6);
                                                    return;
                                                case 2:
                                                    ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    ru3Var.g(i8, str6);
                                                    return;
                                                default:
                                                    ru3Var.g(i8, str6);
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
                                public final ru3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i8 = i4;
                                    ru3 ru3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                            ru3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            ru3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                            ru3Var.g(i8, str6);
                                            return;
                                        default:
                                            ru3Var.g(i8, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final ru3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i8 = i4;
                                    ru3 ru3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                            ru3Var.g(i8, str6);
                                            return;
                                        case 1:
                                            ru3Var.f(i8, str6);
                                            return;
                                        case 2:
                                            ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                            ru3Var.g(i8, str6);
                                            return;
                                        default:
                                            ru3Var.g(i8, str6);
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
                        public final ru3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i8 = i4;
                            ru3 ru3Var = this.b;
                            switch (b6) {
                                case 0:
                                    ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                    ru3Var.g(i8, str6);
                                    return;
                                case 1:
                                    ru3Var.f(i8, str6);
                                    return;
                                case 2:
                                    ru3Var.J = SystemClock.elapsedRealtime() + 400;
                                    ru3Var.g(i8, str6);
                                    return;
                                default:
                                    ru3Var.g(i8, str6);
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
            b(new iu3(this, (byte) 0), 1300L);
            return;
        }
        int i8 = 0;
        if (this.l == null) {
            i();
        }
        int i9 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = tt3.f(context, i9, j4);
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
                        ys3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length3) {
                                ys3 ys3Var = k0[i10];
                                if (DictationAsr.N(ys3Var) && DictationAsr.V(ys3Var)) {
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
                    String string = kq7.g1().getString("tinylid_lang", null);
                    if (string != null) {
                        t63Var = DictationAsr.z0(string, this.m);
                    } else {
                        t63Var = null;
                    }
                    if (t63Var != null) {
                        this.m = t63Var;
                    }
                } else {
                    ArrayList h = tt3.h(context);
                    int size = h.size();
                    t63 t63Var2 = null;
                    while (i8 < size) {
                        Object obj = h.get(i8);
                        i8++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (t63Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (t63Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = kq7.g1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            t63Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (t63Var2 == null) {
                        t63 t63Var3 = this.m;
                        t63Var2 = new t63((ys3) t63Var3.b, t63Var3.o(), (List) this.m.d, (byte) 5);
                    }
                    this.m = t63Var2;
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
            sb4.append(kq7.g1().getString("tinylid_lang", null));
            sb4.append(")");
            mk4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((ys3) this.m.b) && !DictationAsr.N((ys3) this.m.b)) {
                de9.r(((ys3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        t63 h;
        et3 et3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        mk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new iu3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final zt3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (et3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                et3Var.d();
                et3 et3Var2 = this.l;
                final byte[] b = et3Var2.b(0, et3Var2.c());
                final ju3 ju3Var = new ju3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new uj3(b, new qhe() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            ru3 ru3Var = ru3.this;
                            if (!ru3Var.i) {
                                if (i2 == ru3Var.s) {
                                    if (z2 && num.intValue() - ru3Var.E < 1000) {
                                        ru3Var.l(n);
                                        ru3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = ru3Var.E;
                                    ju3 ju3Var2 = ju3Var;
                                    if (intValue <= i4) {
                                        ju3Var2.f(i4, 0L, ru3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, ju3Var2, ru3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 21));
                    return;
                } else {
                    DictationLid.j(i3, ju3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                et3 et3Var3 = this.l;
                if (et3Var3 != null) {
                    et3Var3.d();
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
