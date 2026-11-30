package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class cgc extends dgc {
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

    public cgc(cgc cgcVar, ps psVar) {
        egc egcVar;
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
        this.c = cgcVar.c;
        this.d = cgcVar.d;
        this.e = cgcVar.e;
        this.f = cgcVar.f;
        this.g = cgcVar.g;
        this.h = cgcVar.h;
        this.i = cgcVar.i;
        String str = cgcVar.k;
        this.k = str;
        if (str != null) {
            psVar.put(str, this);
        }
        matrix.set(cgcVar.j);
        ArrayList arrayList = cgcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof cgc) {
                this.b.add(new cgc((cgc) obj, psVar));
            } else {
                if (obj instanceof bgc) {
                    bgc bgcVar = (bgc) obj;
                    ?? egcVar2 = new egc(bgcVar);
                    egcVar2.e = 0.0f;
                    egcVar2.g = 1.0f;
                    egcVar2.h = 1.0f;
                    egcVar2.i = 0.0f;
                    egcVar2.j = 1.0f;
                    egcVar2.k = 0.0f;
                    egcVar2.l = Paint.Cap.BUTT;
                    egcVar2.m = Paint.Join.MITER;
                    egcVar2.n = 4.0f;
                    egcVar2.d = bgcVar.d;
                    egcVar2.e = bgcVar.e;
                    egcVar2.g = bgcVar.g;
                    egcVar2.f = bgcVar.f;
                    egcVar2.c = bgcVar.c;
                    egcVar2.h = bgcVar.h;
                    egcVar2.i = bgcVar.i;
                    egcVar2.j = bgcVar.j;
                    egcVar2.k = bgcVar.k;
                    egcVar2.l = bgcVar.l;
                    egcVar2.m = bgcVar.m;
                    egcVar2.n = bgcVar.n;
                    egcVar = egcVar2;
                } else if (obj instanceof agc) {
                    egcVar = new egc((agc) obj);
                } else {
                    wtb.i("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(egcVar);
                Object obj2 = egcVar.b;
                if (obj2 != null) {
                    psVar.put(obj2, egcVar);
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
            if (((dgc) arrayList.get(i)).a()) {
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
                z |= ((dgc) arrayList.get(i)).b(iArr);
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

    public cgc() {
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
