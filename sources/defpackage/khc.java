package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class khc extends lhc {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public khc(khc khcVar, ps psVar) {
        mhc mhcVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = khcVar.c;
        this.d = khcVar.d;
        this.e = khcVar.e;
        this.f = khcVar.f;
        this.g = khcVar.g;
        this.h = khcVar.h;
        this.i = khcVar.i;
        String str = khcVar.k;
        this.k = str;
        if (str != null) {
            psVar.put(str, this);
        }
        matrix.set(khcVar.j);
        ArrayList arrayList = khcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof khc) {
                this.b.add(new khc((khc) obj, psVar));
            } else {
                if (obj instanceof jhc) {
                    jhc jhcVar = (jhc) obj;
                    ?? mhcVar2 = new mhc(jhcVar);
                    mhcVar2.e = 0.0f;
                    mhcVar2.g = 1.0f;
                    mhcVar2.h = 1.0f;
                    mhcVar2.i = 0.0f;
                    mhcVar2.j = 1.0f;
                    mhcVar2.k = 0.0f;
                    mhcVar2.l = Paint.Cap.BUTT;
                    mhcVar2.m = Paint.Join.MITER;
                    mhcVar2.n = 4.0f;
                    mhcVar2.d = jhcVar.d;
                    mhcVar2.e = jhcVar.e;
                    mhcVar2.g = jhcVar.g;
                    mhcVar2.f = jhcVar.f;
                    mhcVar2.c = jhcVar.c;
                    mhcVar2.h = jhcVar.h;
                    mhcVar2.i = jhcVar.i;
                    mhcVar2.j = jhcVar.j;
                    mhcVar2.k = jhcVar.k;
                    mhcVar2.l = jhcVar.l;
                    mhcVar2.m = jhcVar.m;
                    mhcVar2.n = jhcVar.n;
                    mhcVar = mhcVar2;
                } else if (obj instanceof ihc) {
                    mhcVar = new mhc((ihc) obj);
                } else {
                    llb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(mhcVar);
                Object obj2 = mhcVar.b;
                if (obj2 != null) {
                    psVar.put(obj2, mhcVar);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((lhc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                z |= ((lhc) arrayList.get(i)).b(iArr);
                i++;
            } else {
                return z;
            }
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public khc() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
