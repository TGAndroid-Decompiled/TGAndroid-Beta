package defpackage;
public abstract class pgc extends ogc {
    public y38[] a;
    public String b;
    public int c;

    public pgc(pgc pgcVar) {
        this.a = null;
        this.c = 0;
        this.b = pgcVar.b;
        this.a = rye.e(pgcVar.a);
    }

    public y38[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(y38[] y38VarArr) {
        if (!rye.a(this.a, y38VarArr)) {
            this.a = rye.e(y38VarArr);
            return;
        }
        y38[] y38VarArr2 = this.a;
        for (int i = 0; i < y38VarArr.length; i++) {
            y38VarArr2[i].a = y38VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = y38VarArr[i].b;
                if (i2 < fArr.length) {
                    y38VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public pgc() {
        this.a = null;
        this.c = 0;
    }
}
