package defpackage;
public abstract class emc extends dmc {
    public l98[] a;
    public String b;
    public int c;

    public emc(emc emcVar) {
        this.a = null;
        this.c = 0;
        this.b = emcVar.b;
        this.a = x4f.e(emcVar.a);
    }

    public l98[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(l98[] l98VarArr) {
        if (!x4f.a(this.a, l98VarArr)) {
            this.a = x4f.e(l98VarArr);
            return;
        }
        l98[] l98VarArr2 = this.a;
        for (int i = 0; i < l98VarArr.length; i++) {
            l98VarArr2[i].a = l98VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = l98VarArr[i].b;
                if (i2 < fArr.length) {
                    l98VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public emc() {
        this.a = null;
        this.c = 0;
    }
}
