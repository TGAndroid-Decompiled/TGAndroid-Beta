package defpackage;
public abstract class vlc extends ulc {
    public b98[] a;
    public String b;
    public int c;

    public vlc(vlc vlcVar) {
        this.a = null;
        this.c = 0;
        this.b = vlcVar.b;
        this.a = o4f.e(vlcVar.a);
    }

    public b98[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(b98[] b98VarArr) {
        if (!o4f.a(this.a, b98VarArr)) {
            this.a = o4f.e(b98VarArr);
            return;
        }
        b98[] b98VarArr2 = this.a;
        for (int i = 0; i < b98VarArr.length; i++) {
            b98VarArr2[i].a = b98VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = b98VarArr[i].b;
                if (i2 < fArr.length) {
                    b98VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public vlc() {
        this.a = null;
        this.c = 0;
    }
}
