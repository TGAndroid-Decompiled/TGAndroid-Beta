package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
public final class up1 implements View.OnClickListener {
    public final byte a;
    public final yv1 b;
    public final int c;
    public final ArrayList d;
    public final String e;
    public final String f;
    public final Serializable h;
    public final g8c n;
    public final int[] r;
    public final boolean s;
    public final tp1 w;
    public final Object x;

    public up1(yv1 yv1Var, int i, ArrayList arrayList, String[] strArr, String str, String str2, g8c g8cVar, int[] iArr, CharSequence charSequence, boolean z, tp1 tp1Var) {
        this.a = (byte) 2;
        this.b = yv1Var;
        this.c = i;
        this.d = arrayList;
        this.h = strArr;
        this.e = str;
        this.f = str2;
        this.n = g8cVar;
        this.r = iArr;
        this.x = charSequence;
        this.s = z;
        this.w = tp1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.x;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                this.b.F8(this.c, this.d, this.e, this.f, (String) serializable, this.n, this.r, (qoc) obj, this.s, this.w);
                return;
            case 1:
                this.b.G8(this.c, this.d, this.e, this.f, (String) serializable, this.n, this.r, (CharSequence) obj, this.s, this.w);
                return;
            default:
                boolean z = this.s;
                tp1 tp1Var = this.w;
                this.b.H8(this.c, this.d, (String[]) serializable, this.e, this.f, this.n, this.r, (CharSequence) obj, z, tp1Var);
                return;
        }
    }

    public up1(yv1 yv1Var, int i, ArrayList arrayList, String str, String str2, String str3, g8c g8cVar, int[] iArr, Object obj, boolean z, tp1 tp1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
        this.d = arrayList;
        this.e = str;
        this.f = str2;
        this.h = str3;
        this.n = g8cVar;
        this.r = iArr;
        this.x = obj;
        this.s = z;
        this.w = tp1Var;
    }
}
