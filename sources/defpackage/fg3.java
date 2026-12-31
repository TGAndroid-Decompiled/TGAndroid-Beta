package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
public final class fg3 {
    public final byte a;
    public String b;
    public final ArrayList c;
    public final boolean[] d;
    public boolean[] e;
    public boolean f;
    public final int g;
    public int h;
    public int i;
    public final gg3 j;

    public fg3(gg3 gg3Var, int i, ArrayList arrayList) {
        this.j = gg3Var;
        this.a = i;
        int size = arrayList.size();
        this.g = size;
        this.i = 0;
        if (size > 0) {
            this.c = arrayList;
            this.d = new boolean[size];
            this.f = true;
            i();
        }
    }

    public final boolean a() {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (!this.d[i] || ((zArr = this.e) != null && !zArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void b(bkf bkfVar) {
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            if (zArr == null || zArr[i]) {
                bkfVar.d(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final void c(bkf bkfVar) {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (this.d[i] && ((zArr = this.e) == null || zArr[i])) {
                bkfVar.d(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final boolean d() {
        int i;
        if (this.e != null) {
            i = this.h;
        } else {
            i = this.g;
        }
        if (i > 1) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        int i;
        if (this.e != null) {
            i = this.h;
        } else {
            i = this.g;
        }
        if (i > 0) {
            return true;
        }
        return false;
    }

    public final void f() {
        boolean[] zArr;
        boolean[] zArr2;
        boolean z = false;
        int i = 0;
        while (true) {
            int i2 = this.g;
            zArr = this.d;
            if (i >= i2) {
                break;
            } else if (!zArr[i] || ((zArr2 = this.e) != null && !zArr2[i])) {
                i++;
            }
        }
        z = true;
        Arrays.fill(zArr, !z);
        h();
        this.j.R1.O(true);
    }

    public final void g(int i) {
        boolean[] zArr = this.e;
        if (zArr != null && !zArr[i]) {
            return;
        }
        boolean[] zArr2 = this.d;
        boolean z = zArr2[i];
        zArr2[i] = !z;
        int i2 = this.i;
        if (!z) {
            this.i = i2 + 1;
        } else {
            this.i = i2 - 1;
        }
        this.j.R1.O(true);
    }

    public final void h() {
        this.i = 0;
        this.h = 0;
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            boolean[] zArr2 = this.d;
            if (zArr == null) {
                if (zArr2[i]) {
                    this.i++;
                }
            } else if (zArr[i]) {
                this.h++;
                if (zArr2[i]) {
                    this.i++;
                }
            }
        }
    }

    public final void i() {
        TLObject tLObject;
        String p;
        String a0;
        String a02;
        String a03;
        String a04;
        int i = this.g;
        if (i != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                boolean[] zArr = this.e;
                if (zArr == null || zArr[i2]) {
                    tLObject = (TLObject) this.c.get(i2);
                    break;
                }
            }
            tLObject = null;
            if (tLObject instanceof s8d) {
                p = iif.l((s8d) tLObject);
            } else {
                p = uv2.p(tLObject);
            }
            byte b = this.a;
            if (b == 0) {
                this.b = rf6.M0(2131751425, null);
            } else if (b == 1) {
                if (d()) {
                    a04 = rf6.M0(2131751505, null);
                } else {
                    a04 = rf6.a0(null, null, 2131751510, p);
                }
                this.b = a04;
            } else if (b == 3) {
                if (d()) {
                    a03 = rf6.M0(2131751500, null);
                } else {
                    a03 = rf6.a0(null, null, 2131751501, p);
                }
                this.b = a03;
            } else if (b == 2) {
                if (this.j.a2) {
                    if (d()) {
                        a02 = rf6.M0(2131751423, null);
                    } else {
                        a02 = rf6.a0(null, null, 2131751424, p);
                    }
                    this.b = a02;
                    return;
                }
                if (d()) {
                    a0 = rf6.M0(2131751490, null);
                } else {
                    a0 = rf6.a0(null, null, 2131751491, p);
                }
                this.b = a0;
            }
        }
    }
}
