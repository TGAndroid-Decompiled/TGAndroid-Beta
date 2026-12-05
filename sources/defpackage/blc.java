package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class blc extends clc {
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

    public blc(blc blcVar, ct ctVar) {
        dlc dlcVar;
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
        this.c = blcVar.c;
        this.d = blcVar.d;
        this.e = blcVar.e;
        this.f = blcVar.f;
        this.g = blcVar.g;
        this.h = blcVar.h;
        this.i = blcVar.i;
        String str = blcVar.k;
        this.k = str;
        if (str != null) {
            ctVar.put(str, this);
        }
        matrix.set(blcVar.j);
        ArrayList arrayList = blcVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof blc) {
                this.b.add(new blc((blc) obj, ctVar));
            } else {
                if (obj instanceof alc) {
                    alc alcVar = (alc) obj;
                    ?? dlcVar2 = new dlc(alcVar);
                    dlcVar2.e = 0.0f;
                    dlcVar2.g = 1.0f;
                    dlcVar2.h = 1.0f;
                    dlcVar2.i = 0.0f;
                    dlcVar2.j = 1.0f;
                    dlcVar2.k = 0.0f;
                    dlcVar2.l = Paint.Cap.BUTT;
                    dlcVar2.m = Paint.Join.MITER;
                    dlcVar2.n = 4.0f;
                    dlcVar2.d = alcVar.d;
                    dlcVar2.e = alcVar.e;
                    dlcVar2.g = alcVar.g;
                    dlcVar2.f = alcVar.f;
                    dlcVar2.c = alcVar.c;
                    dlcVar2.h = alcVar.h;
                    dlcVar2.i = alcVar.i;
                    dlcVar2.j = alcVar.j;
                    dlcVar2.k = alcVar.k;
                    dlcVar2.l = alcVar.l;
                    dlcVar2.m = alcVar.m;
                    dlcVar2.n = alcVar.n;
                    dlcVar = dlcVar2;
                } else if (obj instanceof zkc) {
                    dlcVar = new dlc((zkc) obj);
                } else {
                    xob.c("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(dlcVar);
                Object obj2 = dlcVar.b;
                if (obj2 != null) {
                    ctVar.put(obj2, dlcVar);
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
            if (((clc) arrayList.get(i)).a()) {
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
                z |= ((clc) arrayList.get(i)).b(iArr);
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

    public blc() {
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
