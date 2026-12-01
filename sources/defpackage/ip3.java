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
public final class ip3 {
    public static final int[] F = {1000, 2000, 5000, 10000};
    public static final String[][] G = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public final gp3 A;
    public long B;
    public final gp3 C;
    public long D;
    public long E;
    public final Context a;
    public final long b;
    public final hp3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final op3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public xn3 k;
    public un3 l;
    public boolean m;
    public vn3 n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public xn3 w;
    public String x;
    public int y;
    public int z;

    public ip3(Context context, int i, long j, boolean z, hp3 hp3Var) {
        op3 op3Var = new op3();
        this.f = op3Var;
        this.j = new ArrayList();
        this.o = "";
        this.A = new gp3(this, (byte) 0);
        this.C = new gp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = hp3Var;
        op3Var.g = new jb3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        un3 un3Var = this.l;
        sn3[] sn3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) un3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.M(str, un3Var, false, false) != null) {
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
        vn3 vn3Var = this.n;
        if (vn3Var != null) {
            vn3Var.l = true;
        }
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            xn3Var.d();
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
        vn3 vn3Var = this.n;
        if (vn3Var != null) {
            vn3Var.l = true;
        }
        xn3 xn3Var = this.k;
        if (xn3Var != null) {
            xn3Var.d();
            this.k = null;
        }
        if (this.m) {
            m = this.o;
        } else {
            m = this.f.m();
        }
        StringBuilder p = zo8.p("finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        Log.d("Dictation", p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        vn3 vn3Var = this.n;
        if (vn3Var == null) {
            xn3 xn3Var = this.k;
            if (xn3Var != null) {
                xn3Var.d();
                return;
            }
            return;
        }
        vn3Var.o = new zo3(this, (byte) 2);
        vn3Var.k = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.h) {
            op3 op3Var = this.f;
            boolean g = op3Var.g(i);
            StringBuilder l = nm9.l(i, "session ", " final ");
            l.append(op3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            et2.w(l, str2, "Dictation");
            if (g) {
                if (!op3Var.g(i)) {
                    StringBuilder l2 = nm9.l(i, "session ", " STALE final ignored (current ");
                    l2.append(op3Var.e);
                    l2.append(", open ");
                    l2.append(op3Var.f);
                    l2.append("): ");
                    l2.append(op3.b(str));
                    op3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = op3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = op3.n(trim);
                        ArrayList n2 = op3.n(op3Var.b);
                        if (!n2.isEmpty() && op3.l(n, n2, Math.min(3, n2.size()))) {
                            op3Var.b = "";
                            op3Var.c = trim;
                        } else {
                            op3Var.a(trim, op3Var.d);
                        }
                    }
                    op3Var.c("final");
                    z = !m.equals(op3Var.m());
                }
                if (z) {
                    this.c.f(op3Var.m());
                }
                if (this.g) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.h) {
            op3 op3Var = this.f;
            boolean z = false;
            if (!op3Var.g(i)) {
                StringBuilder l = nm9.l(i, "session ", " STALE partial ignored (current ");
                l.append(op3Var.e);
                l.append(", open ");
                l.append(op3Var.f);
                l.append("): ");
                l.append(op3.b(str));
                op3Var.i(l.toString());
            } else {
                String m = op3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                op3Var.a(trim, z);
                z = !m.equals(op3Var.m());
            }
            if (z && !this.g) {
                this.c.f(op3Var.m());
            }
        }
    }

    public final void h() {
        int state;
        AudioRecord audioRecord;
        if (!this.d && this.k == null && !this.h) {
            xn3 xn3Var = this.w;
            if (xn3Var != null) {
                this.k = xn3Var;
                xn3Var.g = new dp3(this, (byte) 0);
                this.l = DictationAsr.Y(oo3.c(this.a, this.b));
                return;
            }
            un3 Y = DictationAsr.Y(oo3.c(this.a, this.b));
            this.l = Y;
            if (Y != null) {
                xn3 xn3Var2 = new xn3();
                this.k = xn3Var2;
                dp3 dp3Var = new dp3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    xn3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = xn3Var2.e;
                } catch (Exception e) {
                    Log.e("Dictation", "audio capture", e);
                    AudioRecord audioRecord3 = xn3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    xn3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    xn3Var2.e = null;
                    Log.d("Dictation", "own audio capture unavailable");
                    this.k = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new bi3(xn3Var2, dp3Var, (byte) 15), "DictationAudio");
                xn3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void i(final un3 un3Var) {
        final int i = this.p + 1;
        this.p = i;
        this.l = un3Var;
        DictationAsr.l0((sn3) un3Var.b, false, new tn3() {
            @Override
            public final void a(boolean z) {
                ip3 ip3Var = ip3.this;
                int i2 = i;
                un3 un3Var2 = un3Var;
                if (!ip3Var.h && i2 == ip3Var.p) {
                    if (!z) {
                        ip3Var.d("speech model download failed");
                        return;
                    }
                    vn3 vn3Var = ip3Var.n;
                    if (vn3Var != null) {
                        vn3Var.l = true;
                    }
                    vn3 vn3Var2 = new vn3(ip3Var.k, un3Var2, new af(ip3Var, i2, un3Var2, (byte) 4));
                    ip3Var.n = vn3Var2;
                    new Thread(new ie3(vn3Var2, (byte) 17), "DictationAsr").start();
                    if (ip3Var.g) {
                        ip3Var.e();
                    }
                }
            }
        });
    }

    public final void j(String str) {
        sn3 N;
        if (!this.h && this.m && this.k != null && (N = DictationAsr.N(str)) != null) {
            this.q = false;
            this.e.removeCallbacks(this.A);
            k(str);
            i(new un3(N, str, this.j, (byte) 0));
        }
    }

    public final void k(String str) {
        boolean equals;
        if (str != null) {
            String str2 = this.x;
            HashMap hashMap = oo3.a;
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
        un3 un3Var;
        un3 un3Var2;
        sn3 M;
        boolean z;
        long j;
        byte b;
        String[] strArr;
        long j2;
        String str3;
        byte b2;
        StringBuilder sb = new StringBuilder("start ");
        boolean z2 = this.d;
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
        if (this.k != null) {
            str2 = " (captured " + (this.k.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        et2.w(sb, str2, "Dictation");
        final byte b3 = 0;
        Handler handler = this.e;
        final byte b4 = 1;
        if (z2) {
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
                    public final ip3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b5 = b3;
                        String str6 = "";
                        boolean z3 = true;
                        int i3 = i2;
                        ip3 ip3Var = this.b;
                        switch (b5) {
                            case 0:
                                ip3Var.i = i3;
                                op3 op3Var = ip3Var.f;
                                if (op3Var.f) {
                                    op3Var.c("superseded");
                                }
                                op3Var.e = i3;
                                op3Var.f = true;
                                op3Var.b = "";
                                op3Var.c = "";
                                op3Var.d = false;
                                op3Var.i("session " + i3 + " begin");
                                Log.d("Dictation", "session " + i3 + " start (simulated)");
                                return;
                            default:
                                op3 op3Var2 = ip3Var.f;
                                if (!ip3Var.h) {
                                    if (!op3Var2.g(i3) && i3 != ip3Var.i) {
                                        z3 = false;
                                    }
                                    StringBuilder l = nm9.l(i3, "session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    et2.w(l, str6, "Dictation");
                                    if (z3) {
                                        op3Var2.f(i3, "no match");
                                        ip3Var.c.f(op3Var2.m());
                                        if (ip3Var.g) {
                                            ip3Var.d(null);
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
                    b(new zo3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final ip3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b5 = b4;
                            String str6 = "";
                            boolean z3 = true;
                            int i3 = i2;
                            ip3 ip3Var = this.b;
                            switch (b5) {
                                case 0:
                                    ip3Var.i = i3;
                                    op3 op3Var = ip3Var.f;
                                    if (op3Var.f) {
                                        op3Var.c("superseded");
                                    }
                                    op3Var.e = i3;
                                    op3Var.f = true;
                                    op3Var.b = "";
                                    op3Var.c = "";
                                    op3Var.d = false;
                                    op3Var.i("session " + i3 + " begin");
                                    Log.d("Dictation", "session " + i3 + " start (simulated)");
                                    return;
                                default:
                                    op3 op3Var2 = ip3Var.f;
                                    if (!ip3Var.h) {
                                        if (!op3Var2.g(i3) && i3 != ip3Var.i) {
                                            z3 = false;
                                        }
                                        StringBuilder l = nm9.l(i3, "session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        et2.w(l, str6, "Dictation");
                                        if (z3) {
                                            op3Var2.f(i3, "no match");
                                            ip3Var.c.f(op3Var2.m());
                                            if (ip3Var.g) {
                                                ip3Var.d(null);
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
                                    public final ip3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = sb3;
                                        int i6 = i2;
                                        ip3 ip3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                ip3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                ip3Var.g(i6, str6);
                                                return;
                                            default:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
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
                                    public final ip3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = concat;
                                        int i6 = i2;
                                        ip3 ip3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                ip3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                ip3Var.g(i6, str6);
                                                return;
                                            default:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
                                                return;
                                        }
                                    }
                                }, length2);
                                b(new Runnable(this) {
                                    public final ip3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b5 = r4;
                                        String str6 = sb3;
                                        int i6 = i2;
                                        ip3 ip3Var = this.b;
                                        switch (b5) {
                                            case 0:
                                                ip3Var.f(i6, str6);
                                                return;
                                            case 1:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
                                                return;
                                            case 2:
                                                ip3Var.g(i6, str6);
                                                return;
                                            default:
                                                ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                                ip3Var.g(i6, str6);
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
                        public final ip3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b5 = r4;
                            String str6 = str5;
                            int i6 = i2;
                            ip3 ip3Var = this.b;
                            switch (b5) {
                                case 0:
                                    ip3Var.f(i6, str6);
                                    return;
                                case 1:
                                    ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                    ip3Var.g(i6, str6);
                                    return;
                                case 2:
                                    ip3Var.g(i6, str6);
                                    return;
                                default:
                                    ip3Var.B = SystemClock.elapsedRealtime() + 400;
                                    ip3Var.g(i6, str6);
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
            b(new zo3(this, b4), 1300L);
            return;
        }
        if (this.k == null) {
            h();
        }
        long j4 = this.b;
        Context context = this.a;
        this.j = oo3.c(context, j4);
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
                    sn3[] O = DictationAsr.O();
                    int length3 = O.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length3) {
                            sn3 sn3Var = O[i6];
                            if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
                                z = true;
                                break;
                            }
                            i6++;
                        } else {
                            z = false;
                            break;
                        }
                    }
                    DictationLid.a(context, z, true);
                }
                String string = fg7.e1().getString("tinylid_lang", null);
                if (string != null && (M = DictationAsr.M(string, (un3Var2 = this.l), false, false)) != null) {
                    un3Var = new un3(M, string, (ArrayList) un3Var2.d, (byte) 0);
                } else {
                    un3Var = null;
                }
                if (un3Var != null) {
                    this.l = un3Var;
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
        xn3 xn3Var;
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
            handler.postDelayed(new zo3(this, (byte) 0), 350L);
        } else if (this.m) {
            if (this.q && !this.s && !this.t && DictationLid.c != 0 && (xn3Var = this.k) != null) {
                this.t = true;
                int i = this.p;
                xn3Var.d();
                xn3 xn3Var2 = this.k;
                DictationLid.i(500, new vg(this, i, (byte) 7), a(), xn3Var2.b(0, xn3Var2.c()));
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
