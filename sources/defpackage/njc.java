package defpackage;
public abstract class njc extends mjc {
    public p68[] a;
    public String b;
    public int c;

    public njc(njc njcVar) {
        this.a = null;
        this.c = 0;
        this.b = njcVar.b;
        this.a = d2f.e(njcVar.a);
    }

    public p68[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(p68[] p68VarArr) {
        if (!d2f.a(this.a, p68VarArr)) {
            this.a = d2f.e(p68VarArr);
            return;
        }
        p68[] p68VarArr2 = this.a;
        for (int i = 0; i < p68VarArr.length; i++) {
            p68VarArr2[i].a = p68VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = p68VarArr[i].b;
                if (i2 < fArr.length) {
                    p68VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public njc() {
        this.a = null;
        this.c = 0;
    }
}
