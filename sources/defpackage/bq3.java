package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class bq3 {
    public final dq3 a;
    public final xp3 b;
    public final String c;
    public final tg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public aq3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public hr3 s;
    public vp3 t;

    public bq3(dq3 dq3Var, bl2 bl2Var, aq3 aq3Var, tg tgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = dq3Var;
        this.b = (xp3) bl2Var.b;
        this.c = (String) bl2Var.c;
        this.d = tgVar;
        if (aq3Var != null && !TextUtils.isEmpty(aq3Var.a)) {
            sb.append(aq3Var.a);
            int[] iArr = aq3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ss6.g(iArr[i], i, 1, this.f);
            }
            this.g = aq3Var.b;
            this.h = aq3Var;
            this.q = aq3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String w = DictationAsr.w(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                bq3 bq3Var = bq3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!bq3Var.p) {
                    bq3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        bq3Var.h = new aq3(i3, str3, iArr2);
                    }
                    tg tgVar = bq3Var.d;
                    qr3 qr3Var = (qr3) tgVar.c;
                    int i5 = tgVar.b;
                    bl2 bl2Var = (bl2) tgVar.d;
                    if (!qr3Var.i && i5 == qr3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        qr3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            bq3 bq3Var2 = qr3Var.o;
                            if (bq3Var2 != null) {
                                str2 = bq3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = bl2Var.o();
                            }
                            qr3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!qr3Var.h) {
                            qr3Var.d.I(length, qr3Var.r);
                        }
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
        });
    }
}
