package defpackage;
public abstract class ayc extends zxc {
    public mh8[] a;
    public String b;
    public int c;

    public ayc(ayc aycVar) {
        this.a = null;
        this.c = 0;
        this.b = aycVar.b;
        this.a = xif.e(aycVar.a);
    }

    public mh8[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(mh8[] mh8VarArr) {
        if (!xif.a(this.a, mh8VarArr)) {
            this.a = xif.e(mh8VarArr);
            return;
        }
        mh8[] mh8VarArr2 = this.a;
        for (int i = 0; i < mh8VarArr.length; i++) {
            mh8VarArr2[i].a = mh8VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = mh8VarArr[i].b;
                if (i2 < fArr.length) {
                    mh8VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public ayc() {
        this.a = null;
        this.c = 0;
    }
}
