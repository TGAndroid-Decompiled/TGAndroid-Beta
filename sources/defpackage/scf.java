package defpackage;
public abstract class scf extends rcf {
    public bc8[] a;
    public String b;
    public int c;

    public scf(scf scfVar) {
        this.a = null;
        this.c = 0;
        this.b = scfVar.b;
        this.a = dyh.e(scfVar.a);
    }

    public bc8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(bc8[] bc8VarArr) {
        if (!dyh.a(this.a, bc8VarArr)) {
            this.a = dyh.e(bc8VarArr);
            return;
        }
        bc8[] bc8VarArr2 = this.a;
        for (int i = 0; i < bc8VarArr.length; i++) {
            bc8VarArr2[i].a = bc8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = bc8VarArr[i].b;
                if (i2 < fArr.length) {
                    bc8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public scf() {
        this.a = null;
        this.c = 0;
    }
}
