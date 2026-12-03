package defpackage;
public abstract class ojc extends njc {
    public q68[] a;
    public String b;
    public int c;

    public ojc(ojc ojcVar) {
        this.a = null;
        this.c = 0;
        this.b = ojcVar.b;
        this.a = d2f.e(ojcVar.a);
    }

    public q68[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(q68[] q68VarArr) {
        if (!d2f.a(this.a, q68VarArr)) {
            this.a = d2f.e(q68VarArr);
            return;
        }
        q68[] q68VarArr2 = this.a;
        for (int i = 0; i < q68VarArr.length; i++) {
            q68VarArr2[i].a = q68VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = q68VarArr[i].b;
                if (i2 < fArr.length) {
                    q68VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public ojc() {
        this.a = null;
        this.c = 0;
    }
}
