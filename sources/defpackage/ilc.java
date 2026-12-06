package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class ilc extends jlc {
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

    public ilc(ilc ilcVar, ht htVar) {
        klc klcVar;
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
        this.c = ilcVar.c;
        this.d = ilcVar.d;
        this.e = ilcVar.e;
        this.f = ilcVar.f;
        this.g = ilcVar.g;
        this.h = ilcVar.h;
        this.i = ilcVar.i;
        String str = ilcVar.k;
        this.k = str;
        if (str != null) {
            htVar.put(str, this);
        }
        matrix.set(ilcVar.j);
        ArrayList arrayList = ilcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ilc) {
                this.b.add(new ilc((ilc) obj, htVar));
            } else {
                if (obj instanceof hlc) {
                    hlc hlcVar = (hlc) obj;
                    ?? klcVar2 = new klc(hlcVar);
                    klcVar2.e = 0.0f;
                    klcVar2.g = 1.0f;
                    klcVar2.h = 1.0f;
                    klcVar2.i = 0.0f;
                    klcVar2.j = 1.0f;
                    klcVar2.k = 0.0f;
                    klcVar2.l = Paint.Cap.BUTT;
                    klcVar2.m = Paint.Join.MITER;
                    klcVar2.n = 4.0f;
                    klcVar2.d = hlcVar.d;
                    klcVar2.e = hlcVar.e;
                    klcVar2.g = hlcVar.g;
                    klcVar2.f = hlcVar.f;
                    klcVar2.c = hlcVar.c;
                    klcVar2.h = hlcVar.h;
                    klcVar2.i = hlcVar.i;
                    klcVar2.j = hlcVar.j;
                    klcVar2.k = hlcVar.k;
                    klcVar2.l = hlcVar.l;
                    klcVar2.m = hlcVar.m;
                    klcVar2.n = hlcVar.n;
                    klcVar = klcVar2;
                } else if (obj instanceof glc) {
                    klcVar = new klc((glc) obj);
                } else {
                    fpb.c("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(klcVar);
                Object obj2 = klcVar.b;
                if (obj2 != null) {
                    htVar.put(obj2, klcVar);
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
            if (((jlc) arrayList.get(i)).a()) {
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
                z |= ((jlc) arrayList.get(i)).b(iArr);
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

    public ilc() {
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
