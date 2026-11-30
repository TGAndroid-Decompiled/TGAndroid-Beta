package defpackage;
public abstract class egc extends dgc {
    public o38[] a;
    public String b;
    public int c;

    public egc(egc egcVar) {
        this.a = null;
        this.c = 0;
        this.b = egcVar.b;
        this.a = fye.e(egcVar.a);
    }

    public o38[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(o38[] o38VarArr) {
        if (!fye.a(this.a, o38VarArr)) {
            this.a = fye.e(o38VarArr);
            return;
        }
        o38[] o38VarArr2 = this.a;
        for (int i = 0; i < o38VarArr.length; i++) {
            o38VarArr2[i].a = o38VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = o38VarArr[i].b;
                if (i2 < fArr.length) {
                    o38VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public egc() {
        this.a = null;
        this.c = 0;
    }
}
