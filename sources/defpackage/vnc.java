package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class vnc extends wnc {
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

    public vnc(vnc vncVar, pt ptVar) {
        xnc xncVar;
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
        this.c = vncVar.c;
        this.d = vncVar.d;
        this.e = vncVar.e;
        this.f = vncVar.f;
        this.g = vncVar.g;
        this.h = vncVar.h;
        this.i = vncVar.i;
        String str = vncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(vncVar.j);
        ArrayList arrayList = vncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof vnc) {
                this.b.add(new vnc((vnc) obj, ptVar));
            } else {
                if (obj instanceof unc) {
                    unc uncVar = (unc) obj;
                    ?? xncVar2 = new xnc(uncVar);
                    xncVar2.e = 0.0f;
                    xncVar2.g = 1.0f;
                    xncVar2.h = 1.0f;
                    xncVar2.i = 0.0f;
                    xncVar2.j = 1.0f;
                    xncVar2.k = 0.0f;
                    xncVar2.l = Paint.Cap.BUTT;
                    xncVar2.m = Paint.Join.MITER;
                    xncVar2.n = 4.0f;
                    xncVar2.d = uncVar.d;
                    xncVar2.e = uncVar.e;
                    xncVar2.g = uncVar.g;
                    xncVar2.f = uncVar.f;
                    xncVar2.c = uncVar.c;
                    xncVar2.h = uncVar.h;
                    xncVar2.i = uncVar.i;
                    xncVar2.j = uncVar.j;
                    xncVar2.k = uncVar.k;
                    xncVar2.l = uncVar.l;
                    xncVar2.m = uncVar.m;
                    xncVar2.n = uncVar.n;
                    xncVar = xncVar2;
                } else if (obj instanceof tnc) {
                    xncVar = new xnc((tnc) obj);
                } else {
                    trb.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(xncVar);
                Object obj2 = xncVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, xncVar);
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
            if (((wnc) arrayList.get(i)).a()) {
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
                z |= ((wnc) arrayList.get(i)).b(iArr);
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

    public vnc() {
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
