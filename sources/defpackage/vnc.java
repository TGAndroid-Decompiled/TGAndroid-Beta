package defpackage;
public abstract class vnc extends unc {
    public ga8[] a;
    public String b;
    public int c;

    public vnc(vnc vncVar) {
        this.a = null;
        this.c = 0;
        this.b = vncVar.b;
        this.a = v6f.e(vncVar.a);
    }

    public ga8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ga8[] ga8VarArr) {
        if (!v6f.a(this.a, ga8VarArr)) {
            this.a = v6f.e(ga8VarArr);
            return;
        }
        ga8[] ga8VarArr2 = this.a;
        for (int i = 0; i < ga8VarArr.length; i++) {
            ga8VarArr2[i].a = ga8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = ga8VarArr[i].b;
                if (i2 < fArr.length) {
                    ga8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public vnc() {
        this.a = null;
        this.c = 0;
    }
}
