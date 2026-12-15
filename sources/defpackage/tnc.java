package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class tnc extends unc {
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

    public tnc(tnc tncVar, pt ptVar) {
        vnc vncVar;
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
        this.c = tncVar.c;
        this.d = tncVar.d;
        this.e = tncVar.e;
        this.f = tncVar.f;
        this.g = tncVar.g;
        this.h = tncVar.h;
        this.i = tncVar.i;
        String str = tncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(tncVar.j);
        ArrayList arrayList = tncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof tnc) {
                this.b.add(new tnc((tnc) obj, ptVar));
            } else {
                if (obj instanceof snc) {
                    snc sncVar = (snc) obj;
                    ?? vncVar2 = new vnc(sncVar);
                    vncVar2.e = 0.0f;
                    vncVar2.g = 1.0f;
                    vncVar2.h = 1.0f;
                    vncVar2.i = 0.0f;
                    vncVar2.j = 1.0f;
                    vncVar2.k = 0.0f;
                    vncVar2.l = Paint.Cap.BUTT;
                    vncVar2.m = Paint.Join.MITER;
                    vncVar2.n = 4.0f;
                    vncVar2.d = sncVar.d;
                    vncVar2.e = sncVar.e;
                    vncVar2.g = sncVar.g;
                    vncVar2.f = sncVar.f;
                    vncVar2.c = sncVar.c;
                    vncVar2.h = sncVar.h;
                    vncVar2.i = sncVar.i;
                    vncVar2.j = sncVar.j;
                    vncVar2.k = sncVar.k;
                    vncVar2.l = sncVar.l;
                    vncVar2.m = sncVar.m;
                    vncVar2.n = sncVar.n;
                    vncVar = vncVar2;
                } else if (obj instanceof rnc) {
                    vncVar = new vnc((rnc) obj);
                } else {
                    prb.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(vncVar);
                Object obj2 = vncVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, vncVar);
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
            if (((unc) arrayList.get(i)).a()) {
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
                z |= ((unc) arrayList.get(i)).b(iArr);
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

    public tnc() {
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
