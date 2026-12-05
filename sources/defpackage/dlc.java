package defpackage;
public abstract class dlc extends clc {
    public z78[] a;
    public String b;
    public int c;

    public dlc(dlc dlcVar) {
        this.a = null;
        this.c = 0;
        this.b = dlcVar.b;
        this.a = y3f.e(dlcVar.a);
    }

    public z78[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(z78[] z78VarArr) {
        if (!y3f.a(this.a, z78VarArr)) {
            this.a = y3f.e(z78VarArr);
            return;
        }
        z78[] z78VarArr2 = this.a;
        for (int i = 0; i < z78VarArr.length; i++) {
            z78VarArr2[i].a = z78VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = z78VarArr[i].b;
                if (i2 < fArr.length) {
                    z78VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public dlc() {
        this.a = null;
        this.c = 0;
    }
}
