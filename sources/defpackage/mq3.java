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
public final class mq3 {
    public static final int[] M = {1000, 2000, 5000, 10000};
    public static final String[][] N = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public cp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public final kq3 H;
    public long I;
    public final kq3 J;
    public long K;
    public long L;
    public final Context a;
    public final int b;
    public final long c;
    public final lq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final sq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public cp3 l;
    public xo3 m;
    public boolean n;
    public ap3 o;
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

    public mq3(Context context, int i, long j, boolean z, lq3 lq3Var) {
        sq3 sq3Var = new sq3();
        this.g = sq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.H = new kq3(this, (byte) 0);
        this.J = new kq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = lq3Var;
        sq3Var.g = new mc3((byte) 23);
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
        xo3 xo3Var = this.m;
        vo3[] vo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) xo3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.U(str, xo3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.L += j;
        this.f.postAtTime(new gg3(this, runnable, (byte) 21), SystemClock.uptimeMillis() + this.L);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ap3 ap3Var = this.o;
        if (ap3Var != null) {
            ap3Var.p = true;
        }
        cp3 cp3Var = this.l;
        if (cp3Var != null) {
            cp3Var.d();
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
        ap3 ap3Var = this.o;
        if (ap3Var != null) {
            ap3Var.p = true;
        }
        cp3 cp3Var = this.l;
        if (cp3Var != null) {
            cp3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = js8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        mf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        ap3 ap3Var = this.o;
        if (ap3Var == null) {
            cp3 cp3Var = this.l;
            if (cp3Var != null) {
                cp3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        ap3Var.s = new eq3(this, (byte) 1);
        ap3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            sq3 sq3Var = this.g;
            boolean g = sq3Var.g(i);
            StringBuilder m = op9.m(i, "Dictation: session ", " final ");
            m.append(sq3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            op9.s(str2, m);
            if (g) {
                if (!sq3Var.g(i)) {
                    StringBuilder m2 = op9.m(i, "session ", " STALE final ignored (current ");
                    m2.append(sq3Var.e);
                    m2.append(", open ");
                    m2.append(sq3Var.f);
                    m2.append("): ");
                    m2.append(sq3.b(str));
                    sq3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = sq3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = sq3.n(trim);
                        ArrayList n2 = sq3.n(sq3Var.b);
                        if (!n2.isEmpty() && sq3.l(n, n2, Math.min(3, n2.size()))) {
                            sq3Var.b = "";
                            sq3Var.c = trim;
                        } else {
                            sq3Var.a(trim, sq3Var.d);
                        }
                    }
                    sq3Var.c("final");
                    z = !m3.equals(sq3Var.m());
                }
                if (z) {
                    this.d.g(sq3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            sq3 sq3Var = this.g;
            boolean z = false;
            if (!sq3Var.g(i)) {
                StringBuilder m = op9.m(i, "session ", " STALE partial ignored (current ");
                m.append(sq3Var.e);
                m.append(", open ");
                m.append(sq3Var.f);
                m.append("): ");
                m.append(sq3.b(str));
                sq3Var.i(m.toString());
            } else {
                String m2 = sq3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                sq3Var.a(trim, z);
                z = !m2.equals(sq3Var.m());
            }
            if (z && !this.h) {
                this.d.g(sq3Var.m());
            }
        }
    }

    public final xo3 h() {
        vo3 V;
        ArrayList f = rp3.f(this.a);
        int size = f.size();
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (V = DictationAsr.V(language)) != null) {
                return new xo3(V, language, this.k, (byte) 0);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            cp3 cp3Var = this.B;
            if (cp3Var != null) {
                this.l = cp3Var;
                cp3Var.g = new hq3(this, (byte) 0);
                this.m = DictationAsr.h0(rp3.d(this.a, this.b, this.c));
                return;
            }
            xo3 h0 = DictationAsr.h0(rp3.d(this.a, this.b, this.c));
            this.m = h0;
            if (h0 != null) {
                cp3 cp3Var2 = new cp3();
                this.l = cp3Var2;
                hq3 hq3Var = new hq3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    cp3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = cp3Var2.e;
                } catch (Exception e) {
                    mf4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = cp3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    cp3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    cp3Var2.e = null;
                    mf4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new gg3(cp3Var2, hq3Var, (byte) 16), "DictationAudio");
                cp3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(xo3 xo3Var) {
        k(xo3Var, this.A);
    }

    public final void k(final xo3 xo3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = xo3Var;
        final String str = ((vo3) xo3Var.b).a + ":" + ((String) xo3Var.c);
        DictationAsr.x0((vo3) xo3Var.b, z, new wo3() {
            @Override
            public final void a(boolean z2) {
                zo3 zo3Var;
                int i2;
                String str2;
                zo3 zo3Var2;
                zo3 zo3Var3;
                mq3 mq3Var = mq3.this;
                int i3 = i;
                String str3 = str;
                xo3 xo3Var2 = xo3Var;
                if (!mq3Var.i && i3 == mq3Var.s) {
                    if (!z2) {
                        mq3Var.d("speech model download failed");
                        return;
                    }
                    if (mq3Var.o != null) {
                        if (!DictationAsr.D() && (str2 = mq3Var.p) != null && (zo3Var2 = mq3Var.o.h) != null && ((zo3Var3 = (zo3) mq3Var.q.get(str2)) == null || zo3Var2.c >= zo3Var3.c)) {
                            mq3Var.q.put(mq3Var.p, zo3Var2);
                        }
                        mq3Var.o.p = true;
                    }
                    if (!DictationAsr.D()) {
                        zo3Var = (zo3) mq3Var.q.get(str3);
                    } else {
                        zo3Var = null;
                    }
                    mq3Var.p = str3;
                    mq3Var.o = new ap3(mq3Var.l, xo3Var2, zo3Var, new wf(mq3Var, i3, xo3Var2, (byte) 4));
                    if (zo3Var != null) {
                        StringBuilder p = js8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(zo3Var.a.length());
                        p.append(" chars) from ");
                        p.append(zo3Var.c / 32);
                        p.append(" ms");
                        mf4.b(p.toString());
                    }
                    ap3 ap3Var = mq3Var.o;
                    if (zo3Var != null) {
                        i2 = zo3Var.c;
                    } else {
                        i2 = 0;
                    }
                    ap3Var.getClass();
                    new Thread(new v23(ap3Var, i2, (byte) 2), "DictationAsr").start();
                    if (mq3Var.h) {
                        mq3Var.e();
                    }
                }
            }
        });
    }

    public final void l(String str) {
        vo3 V;
        if (!this.i && this.n && this.l != null && (V = DictationAsr.V(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.H);
            m(str);
            k(new xo3(V, str, this.k, (byte) 0), true);
        }
    }

    public final void m(String str) {
        if (str != null && !rp3.g(str, this.C)) {
            this.C = str;
            this.d.j(str);
        }
    }

    public final void n() {
        String str;
        String str2;
        boolean z;
        xo3 xo3Var;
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
        op9.s(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.K = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.L = 0L;
            handler.post(this.J);
            b(new vc((byte) 10), 500L);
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
                    public final mq3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        mq3 mq3Var = this.b;
                        switch (b6) {
                            case 0:
                                mq3Var.j = i4;
                                sq3 sq3Var = mq3Var.g;
                                if (sq3Var.f) {
                                    sq3Var.c("superseded");
                                }
                                sq3Var.e = i4;
                                sq3Var.f = true;
                                sq3Var.b = "";
                                sq3Var.c = "";
                                sq3Var.d = false;
                                sq3Var.i("session " + i4 + " begin");
                                mf4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                sq3 sq3Var2 = mq3Var.g;
                                if (!mq3Var.i) {
                                    if (!sq3Var2.g(i4) && i4 != mq3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder m = op9.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    op9.s(str6, m);
                                    if (z3) {
                                        sq3Var2.f(i4, "no match");
                                        mq3Var.d.g(sq3Var2.m());
                                        if (mq3Var.h) {
                                            mq3Var.d(null);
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
                    b(new eq3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final mq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            mq3 mq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    mq3Var.j = i42;
                                    sq3 sq3Var = mq3Var.g;
                                    if (sq3Var.f) {
                                        sq3Var.c("superseded");
                                    }
                                    sq3Var.e = i42;
                                    sq3Var.f = true;
                                    sq3Var.b = "";
                                    sq3Var.c = "";
                                    sq3Var.d = false;
                                    sq3Var.i("session " + i42 + " begin");
                                    mf4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    sq3 sq3Var2 = mq3Var.g;
                                    if (!mq3Var.i) {
                                        if (!sq3Var2.g(i42) && i42 != mq3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder m = op9.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        op9.s(str6, m);
                                        if (z3) {
                                            sq3Var2.f(i42, "no match");
                                            mq3Var.d.g(sq3Var2.m());
                                            if (mq3Var.h) {
                                                mq3Var.d(null);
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
                                        public final mq3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            mq3 mq3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                    mq3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    mq3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                                    mq3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    mq3Var.g(i7, str6);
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
                                public final mq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    mq3 mq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            mq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i7, str6);
                                            return;
                                        default:
                                            mq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final mq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    mq3 mq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            mq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                            mq3Var.g(i7, str6);
                                            return;
                                        default:
                                            mq3Var.g(i7, str6);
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
                        public final mq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            mq3 mq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    mq3Var.g(i7, str6);
                                    return;
                                case 1:
                                    mq3Var.f(i7, str6);
                                    return;
                                case 2:
                                    mq3Var.I = SystemClock.elapsedRealtime() + 400;
                                    mq3Var.g(i7, str6);
                                    return;
                                default:
                                    mq3Var.g(i7, str6);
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
            b(new eq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = rp3.d(context, i7, j4);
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
                        vo3[] W = DictationAsr.W();
                        int length3 = W.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length3) {
                                vo3 vo3Var = W[i8];
                                if (DictationAsr.B(vo3Var) && DictationAsr.I(vo3Var)) {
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
                    String string = xi7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        xo3Var = DictationAsr.j0(string, this.m);
                    } else {
                        xo3Var = null;
                    }
                    if (xo3Var != null) {
                        this.m = xo3Var;
                    }
                } else {
                    ArrayList f = rp3.f(context);
                    int size = f.size();
                    xo3 xo3Var2 = null;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = f.get(i9);
                        i9++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (xo3Var2 = DictationAsr.j0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (xo3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = xi7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            xo3Var2 = DictationAsr.j0(string2, this.m);
                        }
                    }
                    if (xo3Var2 == null) {
                        xo3 xo3Var3 = this.m;
                        xo3Var2 = new xo3((vo3) xo3Var3.b, xo3Var3.t(), (ArrayList) this.m.d, (byte) 0);
                    }
                    this.m = xo3Var2;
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
            sb4.append(xi7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            mf4.b(sb4.toString());
            if (this.t && !DictationAsr.F((vo3) this.m.b) && !DictationAsr.B((vo3) this.m.b)) {
                op9.s(((vo3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void o() {
        xo3 h;
        cp3 cp3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        mf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.g(this.g.m());
            handler.postDelayed(new eq3(this, (byte) 2), 350L);
        } else if (this.n) {
            if (this.t && !this.w && !this.x && DictationLid.c != 0 && (cp3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                cp3Var.d();
                cp3 cp3Var2 = this.l;
                final byte[] b = cp3Var2.b(0, cp3Var2.c());
                final qh qhVar = new qh(this, i2, (byte) 7);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new gg3(b, new glc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            mq3 mq3Var = mq3.this;
                            if (!mq3Var.i) {
                                if (i2 == mq3Var.s) {
                                    int intValue = num.intValue();
                                    int i4 = mq3Var.E;
                                    qh qhVar2 = qhVar;
                                    if (intValue <= i4) {
                                        qhVar2.a(mq3Var.G, 0L, i4);
                                        return;
                                    }
                                    DictationLid.i(i3, qhVar2, mq3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 20));
                } else {
                    DictationLid.i(i3, qhVar, a(), b);
                }
            } else if (!this.u && (h = h()) != null) {
                cp3 cp3Var3 = this.l;
                if (cp3Var3 != null) {
                    cp3Var3.d();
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
