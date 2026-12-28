package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mh8 extends hl8 {
    public final sh8 a;

    public mh8(sh8 sh8Var) {
        this.a = sh8Var;
    }

    @Override
    public final int D(int i, daf dafVar) {
        int j0;
        boolean z;
        sh8 sh8Var = this.a;
        ArrayList arrayList = sh8Var.f;
        ArrayList arrayList2 = sh8Var.c;
        lu6 lu6Var = sh8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (lu6Var != null) {
            if (i >= 0 && i < lu6Var.e.size()) {
                uu6 uu6Var = (uu6) lu6Var.e.get(i);
                j0 = sh8Var.j0(-1, uu6Var);
                if (j0 == -1) {
                    uu6Var.s = dafVar;
                    j0 = arrayList2.indexOf(Integer.valueOf(uu6Var.C));
                    z = true;
                } else {
                    uu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            yu6 yu6Var = (yu6) arrayList.get(i);
            j0 = sh8Var.j0(-1, yu6Var);
            if (j0 == -1) {
                yu6Var.s = dafVar;
                j0 = arrayList2.indexOf(yu6Var.B);
                z = true;
            } else {
                yu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = sh8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = sh8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                lg8 lg8Var = (lg8) childAt;
                if (sh8Var.e) {
                    i2 = j0;
                }
                lg8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        sh8Var.v0(i3);
        sh8Var.w0.g();
        return j0;
    }

    @Override
    public final void F() {
        sh8 sh8Var = this.a;
        int childCount = sh8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sh8Var.O.getChildAt(i);
            if (childAt instanceof lg8) {
                ((lg8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        sh8 sh8Var = this.a;
        ArrayList arrayList = sh8Var.f;
        lu6 lu6Var = sh8Var.N;
        if (sh8Var.b.isEmpty()) {
            if (lu6Var != null) {
                if (i >= 0 && i < lu6Var.e.size()) {
                    uu6 uu6Var = (uu6) lu6Var.e.get(i);
                    uu6Var.s = dafVar;
                    sh8Var.j0(-1, uu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                yu6 yu6Var = (yu6) arrayList.get(i);
                yu6Var.s = dafVar;
                sh8Var.j0(-1, yu6Var);
            } else {
                return;
            }
        }
        sh8Var.r0(i2, z);
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sh8 sh8Var = this.a;
        lg8 l0 = sh8Var.l0(i);
        if (l0 != null) {
            cg0 imageView = l0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            ol8 ol8Var = new ol8();
            ol8Var.b = iArr[0];
            ol8Var.c = iArr[1];
            ol8Var.d = sh8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            ol8Var.a = imageReceiver;
            ol8Var.e = imageReceiver.o();
            ol8Var.k = l0.getScale();
            l0.k(false);
            return ol8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        sh8 sh8Var = this.a;
        ArrayList arrayList = sh8Var.c;
        HashMap hashMap = sh8Var.b;
        if (obj instanceof uu6) {
            obj2 = Integer.valueOf(((uu6) obj).C);
        } else if (obj instanceof yu6) {
            obj2 = ((yu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (sh8Var.e) {
                sh8Var.u0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        sh8 sh8Var = this.a;
        lu6 lu6Var = sh8Var.N;
        lg8 l0 = sh8Var.l0(i);
        if (l0 != null) {
            if (lu6Var != null) {
                cg0 imageView = l0.getImageView();
                imageView.r();
                uu6 uu6Var = (uu6) lu6Var.e.get(i);
                String str = uu6Var.c;
                int i2 = uu6Var.C;
                if (str != null) {
                    imageView.p(str, null, aje.L4);
                    return;
                } else if (uu6Var.I != null) {
                    imageView.s(uu6Var.J, uu6Var.K, true);
                    if (uu6Var.b && !uu6Var.d()) {
                        StringBuilder m = emb.m(i2, "vthumb://", ":");
                        m.append(uu6Var.I);
                        imageView.p(m.toString(), null, aje.L4);
                        return;
                    }
                    StringBuilder m2 = emb.m(i2, "thumb://", ":");
                    m2.append(uu6Var.I);
                    imageView.p(m2.toString(), null, aje.L4);
                    return;
                } else {
                    imageView.setImageDrawable(aje.L4);
                    return;
                }
            }
            l0.i((yu6) sh8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        sh8 sh8Var = this.a;
        int childCount = sh8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = sh8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                lg8 lg8Var = (lg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                lu6 lu6Var = sh8Var.N;
                if (lu6Var == null ? !(intValue < 0 || intValue >= sh8Var.f.size()) : !(intValue < 0 || intValue >= lu6Var.e.size())) {
                    if (intValue == i) {
                        lg8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final ArrayList d() {
        return this.a.c;
    }

    @Override
    public final au5 k(int i) {
        lg8 l0 = this.a.l0(i);
        if (l0 != null) {
            return l0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        sh8 sh8Var = this.a;
        sh8Var.w0.m(0, true, true);
        sh8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        sh8 sh8Var = this.a;
        ArrayList arrayList = sh8Var.f;
        HashMap hashMap = sh8Var.b;
        lu6 lu6Var = sh8Var.N;
        if (lu6Var != null) {
            if (i >= 0 && i < lu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((uu6) lu6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((yu6) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.I;
    }
}
