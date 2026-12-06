package defpackage;
public abstract class klc extends jlc {
    public g88[] a;
    public String b;
    public int c;

    public klc(klc klcVar) {
        this.a = null;
        this.c = 0;
        this.b = klcVar.b;
        this.a = c4f.e(klcVar.a);
    }

    public g88[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(g88[] g88VarArr) {
        if (!c4f.a(this.a, g88VarArr)) {
            this.a = c4f.e(g88VarArr);
            return;
        }
        g88[] g88VarArr2 = this.a;
        for (int i = 0; i < g88VarArr.length; i++) {
            g88VarArr2[i].a = g88VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = g88VarArr[i].b;
                if (i2 < fArr.length) {
                    g88VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public klc() {
        this.a = null;
        this.c = 0;
    }
}
