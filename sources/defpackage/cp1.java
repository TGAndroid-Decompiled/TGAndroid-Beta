package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
public final class cp1 implements View.OnClickListener {
    public final byte a;
    public final wu1 b;
    public final int c;
    public final ArrayList d;
    public final String e;
    public final String f;
    public final Serializable h;
    public final h4c n;
    public final int[] r;
    public final boolean s;
    public final bp1 w;
    public final Object x;

    public cp1(wu1 wu1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, h4c h4cVar, int[] iArr, CharSequence charSequence, boolean z, bp1 bp1Var) {
        this.a = (byte) 2;
        this.b = wu1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = h4cVar;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = bp1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                this.b.F8(this.c, this.d, this.e, this.f, (String) serializable, this.n, this.r, (trc) obj, this.s, this.w);
                return;
            case 1:
                this.b.G8(this.c, this.d, this.e, this.f, (String) serializable, this.n, this.r, (CharSequence) obj, this.s, this.w);
                return;
            default:
                boolean z = this.s;
                bp1 bp1Var = this.w;
                this.b.H8(this.c, this.d, (String[]) serializable, this.e, this.f, this.n, this.r, (CharSequence) obj, z, bp1Var);
                return;
        }
    }

    public cp1(wu1 wu1Var, int i, ArrayList arrayList, String str, String str2, String str3, h4c h4cVar, int[] iArr, Object obj, boolean z, bp1 bp1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = h4cVar;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = bp1Var;
    }
}
