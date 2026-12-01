package defpackage;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class jp3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final hp3 A;
    public long B;
    public final hp3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final ip3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final pp3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public yn3 k;
    public vn3 l;
    public boolean m;
    public wn3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public yn3 w;
    public String x;
    public int y;
    public int z;

    public jp3(Context context, int i, long j, boolean z, ip3 ip3Var) {
        pp3 pp3Var = new pp3();
        this.f = pp3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new hp3(this, (byte) 0);
        this.C = new hp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = ip3Var;
        pp3Var.g = new jb3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        vn3 vn3Var = this.l;
        tn3[] tn3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) vn3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, vn3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.E += j;
        this.e.postAtTime(new bi3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.E);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        wn3 wn3Var = this.n;
        if (wn3Var != null) {
            wn3Var.l = true;
        }
        yn3 yn3Var = this.k;
        if (yn3Var != null) {
            yn3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        String m;
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        wn3 wn3Var = this.n;
        if (wn3Var != null) {
            wn3Var.l = true;
        }
        yn3 yn3Var = this.k;
        if (yn3Var != null) {
            yn3Var.d();
            this.k = null;
        }
        if (this.m) {
            m = this.o;
        } else {
            m = this.f.m();
        }
        StringBuilder p = yo8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        wn3 wn3Var = this.n;
        if (wn3Var == null) {
            yn3 yn3Var = this.k;
            if (yn3Var != null) {
                yn3Var.d();
                return;
            }
            return;
        }
        wn3Var.o = new ap3(this, (byte) 2);
        wn3Var.k = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.h) {
            pp3 pp3Var = this.f;
            boolean g = pp3Var.g(i);
            StringBuilder l = mm9.l(i, "session ", " final ");
            l.append(pp3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            et2.w(l, str2, "Dictation");
            if (g) {
                if (!pp3Var.g(i)) {
                    StringBuilder l2 = mm9.l(i, "session ", " STALE final ignored (current ");
                    l2.append(pp3Var.e);
                    l2.append(", open ");
                    l2.append(pp3Var.f);
                    l2.append("): ");
                    l2.append(pp3.b(str));
                    pp3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = pp3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = pp3.n(trim);
                        ArrayList n2 = pp3.n(pp3Var.b);
                        if (!n2.isEmpty() && pp3.l(n, n2, Math.min(3, n2.size()))) {
                            pp3Var.b = "";
                            pp3Var.c = trim;
                        } else {
                            pp3Var.a(trim, pp3Var.d);
                        }
                    }
                    pp3Var.c("final");
                    z = !m.equals(pp3Var.m());
                }
                if (z) {
                    this.c.f(pp3Var.m());
                }
                if (this.g) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.h) {
            pp3 pp3Var = this.f;
            boolean z = false;
            if (!pp3Var.g(i)) {
                StringBuilder l = mm9.l(i, "session ", " STALE partial ignored (current ");
                l.append(pp3Var.e);
                l.append(", open ");
                l.append(pp3Var.f);
                l.append("): ");
                l.append(pp3.b(str));
                pp3Var.i(l.toString());
            } else {
                String m = pp3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                pp3Var.a(trim, z);
                z = !m.equals(pp3Var.m());
            }
            if (z && !this.g) {
                this.c.f(pp3Var.m());
            }
        }
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (!this.d && this.k == null && !this.h) {
            yn3 yn3Var = this.w;
            if (yn3Var != null) {
                this.k = yn3Var;
                yn3Var.g = new ep3(this, (byte) 0);
                this.l = DictationAsr.Y(po3.c(this.a, this.b));
                return;
            }
            vn3 Y = DictationAsr.Y(po3.c(this.a, this.b));
            this.l = Y;
            if (Y != null) {
                yn3 yn3Var2 = new yn3();
                this.k = yn3Var2;
                ep3 ep3Var = new ep3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    yn3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = yn3Var2.e;
                } catch (Exception e) {
                    Log.e("Dictation", "audio capture", e);
                    AudioRecord audioRecord3 = yn3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    yn3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    yn3Var2.e = null;
                    Log.d("Dictation", "own audio capture unavailable");
                    this.k = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new bi3(yn3Var2, ep3Var, (byte) 15), "DictationAudio");
                yn3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void i(final vn3 vn3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = vn3Var;
        DictationAsr.l0((tn3) vn3Var.b, false, new un3() {
            @Override
            public final void a(boolean z) {
                jp3 jp3Var = jp3.this;
                int i2 = i;
                vn3 vn3Var2 = vn3Var;
                if (!jp3Var.h && i2 == jp3Var.p) {
                    if (!z) {
                        jp3Var.d("speech model download failed");
                        return;
                    }
                    wn3 wn3Var = jp3Var.n;
                    if (wn3Var != null) {
                        wn3Var.l = true;
                    }
                    wn3 wn3Var2 = new wn3(jp3Var.k, vn3Var2, new af(jp3Var, i2, vn3Var2, (byte) 4));
                    jp3Var.n = wn3Var2;
                    new Thread(new ie3(wn3Var2, (byte) 15), "DictationAsr").start();
                    if (jp3Var.g) {
                        jp3Var.e();
                    }
                }
            }
        });
    }

    public final void j(String str) {
        tn3 N;
        if (!this.h && this.m && this.k != null && (N = DictationAsr.N(str)) != null) {
            this.q = false;
            this.e.removeCallbacks(this.A);
            k(str);
            i(new vn3(N, str, this.j, (byte) 0));
        }
    }

    public final void k(String str) {
        boolean equals;
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = po3.a;
            if (str2 == null) {
                equals = false;
            } else {
                equals = Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage());
            }
            if (!equals) {
                this.x = str;
                this.c.h(str);
            }
        }
    }

    public final void l() {
        String str;
        String str2;
        vn3 vn3Var;
        vn3 vn3Var2;
        tn3 M;
        long j;
        byte b;
        String[] strArr;
        long j2;
        String str3;
        byte b2;
        StringBuilder sb = new StringBuilder("start ");
        boolean z = this.d;
        if (z) {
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
        if (this.k != null) {
            str2 = " (captured " + (this.k.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        et2.w(sb, str2, "Dictation");
        final byte b3 = 0;
        Handler handler = this.e;
        final byte b4 = 1;
        if (z) {
            this.D = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.E = 0L;
            handler.post(this.C);
            b(new jc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr2 = G[i];
                String str4 = strArr2[b3];
                final String str5 = strArr2[b4];
                if (i == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final jp3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b5 = b3;
                        String str6 = "";
                        boolean z2 = true;
                        int i3 = i2;
                        jp3 jp3Var = this.b;
                        switch (b5) {
                            case 0:
                                jp3Var.i = i3;
                                pp3 pp3Var = jp3Var.f;
                                if (pp3Var.f) {
                                    pp3Var.c("superseded");
                                }
                                pp3Var.e = i3;
                                pp3Var.f = true;
                                pp3Var.b = "";
                                pp3Var.c = "";
                                pp3Var.d = false;
                                pp3Var.i("session " + i3 + " begin");
                                Log.d("Dictation", "session " + i3 + " start (simulated)");
                                return;
                            default:
                                pp3 pp3Var2 = jp3Var.f;
                                if (!jp3Var.h) {
                                    if (!pp3Var2.g(i3) && i3 != jp3Var.i) {
                                        z2 = false;
                                    }
                                    StringBuilder l = mm9.l(i3, "session ", " no match");
                                    if (!z2) {
                                        str6 = " (stale, ignored)";
                                    }
                                    et2.w(l, str6, "Dictation");
                                    if (z2) {
                                        pp3Var2.f(i3, "no match");
                                        jp3Var.c.f(pp3Var2.m());
                                        if (jp3Var.g) {
                                            jp3Var.d(null);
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
                if (i == 2) {
                    b(new ap3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final jp3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b5 = b4;
                            String str6 = "";
                            boolean z2 = true;
                            int i3 = i2;
                            jp3 jp3Var = this.b;
                            switch (b5) {
                                case 0:
                                    jp3Var.i = i3;
                                    pp3 pp3Var = jp3Var.f;
                                    if (pp3Var.f) {
                                        pp3Var.c("superseded");
                                    }
                                    pp3Var.e = i3;
                                    pp3Var.f = true;
                                    pp3Var.b = "";
                                    pp3Var.c = "";
                                    pp3Var.d = false;
                                    pp3Var.i("session " + i3 + " begin");
                                    Log.d("Dictation", "session " + i3 + " start (simulated)");
                                    return;
                                default:
                                    pp3 pp3Var2 = jp3Var.f;
                                    if (!jp3Var.h) {
                                        if (!pp3Var2.g(i3) && i3 != jp3Var.i) {
                                            z2 = false;
                                        }
                                        StringBuilder l = mm9.l(i3, "session ", " no match");
                                        if (!z2) {
                                            str6 = " (stale, ignored)";
                                        }
                                        et2.w(l, str6, "Dictation");
                                        if (z2) {
                                            pp3Var2.f(i3, "no match");
                                            jp3Var.c.f(pp3Var2.m());
                                            if (jp3Var.g) {
                                                jp3Var.d(null);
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
                    b = b4;
                } else {
                    String[] split = str4.split(" \\| ");
                    int length = split.length;
                    int i3 = b3;
                    while (i3 < length) {
                        String[] split2 = split[i3].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = b3;
                        while (i4 < split2.length) {
                            if (i4 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i4]);
                            final String sb3 = sb2.toString();
                            if (i == 3) {
                                if (split2[i4].equals("now")) {
                                    b2 = 300;
                                } else if (split2[i4].equals("text")) {
                                    b2 = 800;
                                } else if (split2[i4].equals("word")) {
                                    b2 = 1100;
                                } else if (split2[i4].equals("pause")) {
                                    b2 = 1500;
                                } else {
                                    b2 = b3;
                                }
                                strArr = split2;
                                j2 = b2;
                            } else {
                                strArr = split2;
                                j2 = 0;
                            }
                            int i5 = i;
                            long length2 = (strArr[i4].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!strArr[i4].equals("feature") && !strArr[i4].equals("office")) {
                                b(new Runnable(this) {
                                    public final jp3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = sb3;
                                        int i6 = i2;
                                        jp3 jp3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                jp3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                jp3Var.g(i6, str6);
                                                return;
                                            default:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                        }
                                    }
                                }, length2);
                            } else {
                                String substring = sb3.substring(0, sb3.length() - strArr[i4].length());
                                if (strArr[i4].equals("feature")) {
                                    str3 = "feet";
                                } else {
                                    str3 = "offers";
                                }
                                final String concat = substring.concat(str3);
                                b(new Runnable(this) {
                                    public final jp3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = concat;
                                        int i6 = i2;
                                        jp3 jp3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                jp3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                jp3Var.g(i6, str6);
                                                return;
                                            default:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                        }
                                    }
                                }, length2);
                                b(new Runnable(this) {
                                    public final jp3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = sb3;
                                        int i6 = i2;
                                        jp3 jp3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                jp3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                jp3Var.g(i6, str6);
                                                return;
                                            default:
                                                jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                                jp3Var.g(i6, str6);
                                                return;
                                        }
                                    }
                                }, 180L);
                            }
                            i4++;
                            split2 = strArr;
                            i = i5;
                            b3 = 0;
                            c = ' ';
                        }
                        b(new jc((byte) 10), 650L);
                        i3++;
                        i = i;
                        b3 = 0;
                        c = ' ';
                    }
                    b = 1;
                    if (str5.startsWith("!")) {
                        str5 = str5.substring(1);
                    }
                    b(new Runnable(this) {
                        public final jp3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b5 = r4;
                            String str6 = str5;
                            int i6 = i2;
                            jp3 jp3Var = this.b;
                            switch (b5) {
                                case 0:
                                    jp3Var.f(i6, str6);
                                    return;
                                case 1:
                                    jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                    jp3Var.g(i6, str6);
                                    return;
                                case 2:
                                    jp3Var.g(i6, str6);
                                    return;
                                default:
                                    jp3Var.B = SystemClock.elapsedRealtime() + 400;
                                    jp3Var.g(i6, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i = i2;
                b4 = b;
                b3 = 0;
                c = ' ';
                j3 = 0;
            }
            b(new ap3(this, b4), 1300L);
            return;
        }
        if (this.k == null) {
            h();
        }
        long j4 = this.b;
        Context context = this.a;
        this.j = po3.c(context, j4);
        if (this.l == null) {
            d("speech recognition unavailable");
        } else if (this.k == null) {
            d("microphone error");
        } else {
            this.m = true;
            boolean y = DictationAsr.y();
            this.q = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    DictationLid.a(context);
                }
                String string = fg7.e1().getString("tinylid_lang", null);
                if (string != null && (M = DictationAsr.M(string, (vn3Var2 = this.l), false, false)) != null) {
                    vn3Var = new vn3(M, string, (ArrayList) vn3Var2.d, (byte) 0);
                } else {
                    vn3Var = null;
                }
                if (vn3Var != null) {
                    this.l = vn3Var;
                }
                handler.postDelayed(this.A, 700L);
            } else {
                k(this.l.u());
            }
            StringBuilder sb4 = new StringBuilder("tinyasr route: ");
            sb4.append(this.l);
            sb4.append(" (candidates ");
            sb4.append(this.j);
            sb4.append(", last sure ");
            ExecutorService executorService2 = DictationLid.a;
            sb4.append(fg7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            Log.d("Dictation", sb4.toString());
            i(this.l);
        }
    }

    public final void m() {
        yn3 yn3Var;
        if (this.h) {
            return;
        }
        this.g = true;
        Log.d("Dictation", "stop requested (session " + this.i + ")");
        if (this.d) {
            Handler handler = this.e;
            handler.removeCallbacksAndMessages(null);
            this.f.f(this.i, "stop");
            this.c.f(this.f.m());
            handler.postDelayed(new ap3(this, (byte) 0), 350L);
        } else if (this.m) {
            if (this.q && !this.s && !this.t && DictationLid.c != 0 && (yn3Var = this.k) != null) {
                this.t = true;
                int i = this.p;
                yn3Var.d();
                yn3 yn3Var2 = this.k;
                DictationLid.i(500, new vg(this, i, (byte) 7), a(), yn3Var2.b(0, yn3Var2.c()));
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
