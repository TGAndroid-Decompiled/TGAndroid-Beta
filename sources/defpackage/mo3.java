package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class mo3 {
    public final oo3 a;
    public final io3 b;
    public final String c;
    public final ug d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public lo3 h;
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
    public sp3 s;
    public go3 t;

    public mo3(oo3 oo3Var, oh2 oh2Var, lo3 lo3Var, ug ugVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = oo3Var;
        this.b = (io3) oh2Var.b;
        this.c = (String) oh2Var.c;
        this.d = ugVar;
        if (lo3Var != null && !TextUtils.isEmpty(lo3Var.a)) {
            sb.append(lo3Var.a);
            int[] iArr = lo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = zo6.h(iArr[i], i, 1, this.f);
            }
            this.g = lo3Var.b;
            this.h = lo3Var;
            this.q = lo3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo3.a(java.lang.String):void");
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
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                mo3 mo3Var = mo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!mo3Var.p) {
                    mo3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        mo3Var.h = new lo3(i3, str3, iArr2);
                    }
                    ug ugVar = mo3Var.d;
                    bq3 bq3Var = (bq3) ugVar.c;
                    int i5 = ugVar.b;
                    oh2 oh2Var = (oh2) ugVar.d;
                    if (!bq3Var.i && i5 == bq3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        bq3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            mo3 mo3Var2 = bq3Var.o;
                            if (mo3Var2 != null) {
                                str2 = mo3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = oh2Var.o();
                            }
                            bq3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!bq3Var.h) {
                            bq3Var.d.m(length, bq3Var.r);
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
