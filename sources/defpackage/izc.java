package defpackage;
public abstract class izc extends hzc {
    public mi8[] a;
    public String b;
    public int c;

    public izc(izc izcVar) {
        this.a = null;
        this.c = 0;
        this.b = izcVar.b;
        this.a = dkf.e(izcVar.a);
    }

    public mi8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(mi8[] mi8VarArr) {
        if (!dkf.a(this.a, mi8VarArr)) {
            this.a = dkf.e(mi8VarArr);
            return;
        }
        mi8[] mi8VarArr2 = this.a;
        for (int i = 0; i < mi8VarArr.length; i++) {
            mi8VarArr2[i].a = mi8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = mi8VarArr[i].b;
                if (i2 < fArr.length) {
                    mi8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public izc() {
        this.a = null;
        this.c = 0;
    }
}
