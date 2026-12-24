package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class jt3 {
    public final lt3 a;
    public final ft3 b;
    public final String c;
    public final xg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public it3 h;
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
    public ou3 s;
    public dt3 t;

    public jt3(lt3 lt3Var, b73 b73Var, it3 it3Var, xg xgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = lt3Var;
        this.b = (ft3) b73Var.b;
        this.c = (String) b73Var.c;
        this.d = xgVar;
        if (it3Var != null && !TextUtils.isEmpty(it3Var.a)) {
            sb.append(it3Var.a);
            int[] iArr = it3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = yz6.e(iArr[i], i, 1, this.f);
            }
            this.g = it3Var.b;
            this.h = it3Var;
            this.q = it3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt3.a(java.lang.String):void");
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
                jt3 jt3Var = jt3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!jt3Var.p) {
                    jt3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        jt3Var.h = new it3(i3, str3, iArr2);
                    }
                    xg xgVar = jt3Var.d;
                    xu3 xu3Var = (xu3) xgVar.c;
                    int i5 = xgVar.b;
                    b73 b73Var = (b73) xgVar.d;
                    if (!xu3Var.i && i5 == xu3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        xu3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            jt3 jt3Var2 = xu3Var.o;
                            if (jt3Var2 != null) {
                                str2 = jt3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = b73Var.o();
                            }
                            xu3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!xu3Var.h) {
                            xu3Var.d.k(length, xu3Var.r);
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
