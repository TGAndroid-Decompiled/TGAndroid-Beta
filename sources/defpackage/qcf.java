package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class qcf extends rcf {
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

    public qcf(qcf qcfVar, bu buVar) {
        scf scfVar;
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
        this.c = qcfVar.c;
        this.d = qcfVar.d;
        this.e = qcfVar.e;
        this.f = qcfVar.f;
        this.g = qcfVar.g;
        this.h = qcfVar.h;
        this.i = qcfVar.i;
        String str = qcfVar.k;
        this.k = str;
        if (str != null) {
            buVar.put(str, this);
        }
        matrix.set(qcfVar.j);
        ArrayList arrayList = qcfVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof qcf) {
                this.b.add(new qcf((qcf) obj, buVar));
            } else {
                if (obj instanceof pcf) {
                    pcf pcfVar = (pcf) obj;
                    ?? scfVar2 = new scf(pcfVar);
                    scfVar2.e = 0.0f;
                    scfVar2.g = 1.0f;
                    scfVar2.h = 1.0f;
                    scfVar2.i = 0.0f;
                    scfVar2.j = 1.0f;
                    scfVar2.k = 0.0f;
                    scfVar2.l = Paint.Cap.BUTT;
                    scfVar2.m = Paint.Join.MITER;
                    scfVar2.n = 4.0f;
                    scfVar2.d = pcfVar.d;
                    scfVar2.e = pcfVar.e;
                    scfVar2.g = pcfVar.g;
                    scfVar2.f = pcfVar.f;
                    scfVar2.c = pcfVar.c;
                    scfVar2.h = pcfVar.h;
                    scfVar2.i = pcfVar.i;
                    scfVar2.j = pcfVar.j;
                    scfVar2.k = pcfVar.k;
                    scfVar2.l = pcfVar.l;
                    scfVar2.m = pcfVar.m;
                    scfVar2.n = pcfVar.n;
                    scfVar = scfVar2;
                } else if (obj instanceof ocf) {
                    scfVar = new scf((ocf) obj);
                } else {
                    rfe.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(scfVar);
                Object obj2 = scfVar.b;
                if (obj2 != null) {
                    buVar.put(obj2, scfVar);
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
            if (((rcf) arrayList.get(i)).a()) {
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
                z |= ((rcf) arrayList.get(i)).b(iArr);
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

    public qcf() {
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
