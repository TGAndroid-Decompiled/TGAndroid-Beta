package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class mic extends nic {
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

    public mic(mic micVar, os osVar) {
        oic oicVar;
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
        this.c = micVar.c;
        this.d = micVar.d;
        this.e = micVar.e;
        this.f = micVar.f;
        this.g = micVar.g;
        this.h = micVar.h;
        this.i = micVar.i;
        String str = micVar.k;
        this.k = str;
        if (str != null) {
            osVar.put(str, this);
        }
        matrix.set(micVar.j);
        ArrayList arrayList = micVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof mic) {
                this.b.add(new mic((mic) obj, osVar));
            } else {
                if (obj instanceof lic) {
                    lic licVar = (lic) obj;
                    ?? oicVar2 = new oic(licVar);
                    oicVar2.e = 0.0f;
                    oicVar2.g = 1.0f;
                    oicVar2.h = 1.0f;
                    oicVar2.i = 0.0f;
                    oicVar2.j = 1.0f;
                    oicVar2.k = 0.0f;
                    oicVar2.l = Paint.Cap.BUTT;
                    oicVar2.m = Paint.Join.MITER;
                    oicVar2.n = 4.0f;
                    oicVar2.d = licVar.d;
                    oicVar2.e = licVar.e;
                    oicVar2.g = licVar.g;
                    oicVar2.f = licVar.f;
                    oicVar2.c = licVar.c;
                    oicVar2.h = licVar.h;
                    oicVar2.i = licVar.i;
                    oicVar2.j = licVar.j;
                    oicVar2.k = licVar.k;
                    oicVar2.l = licVar.l;
                    oicVar2.m = licVar.m;
                    oicVar2.n = licVar.n;
                    oicVar = oicVar2;
                } else if (obj instanceof kic) {
                    oicVar = new oic((kic) obj);
                } else {
                    nmb.g("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(oicVar);
                Object obj2 = oicVar.b;
                if (obj2 != null) {
                    osVar.put(obj2, oicVar);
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
            if (((nic) arrayList.get(i)).a()) {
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
                z |= ((nic) arrayList.get(i)).b(iArr);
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

    public mic() {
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
