package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class ht3 {
    public final jt3 a;
    public final dt3 b;
    public final String c;
    public final xg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public gt3 h;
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
    public mu3 s;
    public bt3 t;

    public ht3(jt3 jt3Var, z63 z63Var, gt3 gt3Var, xg xgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = jt3Var;
        this.b = (dt3) z63Var.b;
        this.c = (String) z63Var.c;
        this.d = xgVar;
        if (gt3Var != null && !TextUtils.isEmpty(gt3Var.a)) {
            sb.append(gt3Var.a);
            int[] iArr = gt3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = jz6.f(iArr[i], i, 1, this.f);
            }
            this.g = gt3Var.b;
            this.h = gt3Var;
            this.q = gt3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht3.a(java.lang.String):void");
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
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                ht3 ht3Var = ht3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!ht3Var.p) {
                    ht3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        ht3Var.h = new gt3(i3, str3, iArr2);
                    }
                    xg xgVar = ht3Var.d;
                    vu3 vu3Var = (vu3) xgVar.c;
                    int i5 = xgVar.b;
                    z63 z63Var = (z63) xgVar.d;
                    if (!vu3Var.i && i5 == vu3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        vu3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            ht3 ht3Var2 = vu3Var.o;
                            if (ht3Var2 != null) {
                                str2 = ht3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = z63Var.o();
                            }
                            vu3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!vu3Var.h) {
                            vu3Var.d.k(length, vu3Var.r);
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
