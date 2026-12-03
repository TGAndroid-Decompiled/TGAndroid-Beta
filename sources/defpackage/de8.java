package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class de8 extends ai8 {
    public final je8 a;

    public de8(je8 je8Var) {
        this.a = je8Var;
    }

    @Override
    public final int D(int i, okc okcVar) {
        int b0;
        boolean z;
        je8 je8Var = this.a;
        ArrayList arrayList = je8Var.f;
        ArrayList arrayList2 = je8Var.c;
        as6 as6Var = je8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (as6Var != null) {
            if (i >= 0 && i < as6Var.e.size()) {
                ks6 ks6Var = (ks6) as6Var.e.get(i);
                b0 = je8Var.b0(-1, ks6Var);
                if (b0 == -1) {
                    ks6Var.s = okcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ks6Var.C));
                    z = true;
                } else {
                    ks6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            os6 os6Var = (os6) arrayList.get(i);
            b0 = je8Var.b0(-1, os6Var);
            if (b0 == -1) {
                os6Var.s = okcVar;
                b0 = arrayList2.indexOf(os6Var.B);
                z = true;
            } else {
                os6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = je8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = je8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                cd8 cd8Var = (cd8) childAt;
                if (je8Var.e) {
                    i2 = b0;
                }
                cd8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        je8Var.n0(i3);
        je8Var.t0.b();
        return b0;
    }

    @Override
    public final void F() {
        je8 je8Var = this.a;
        int childCount = je8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = je8Var.L.getChildAt(i);
            if (childAt instanceof cd8) {
                ((cd8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        je8 je8Var = this.a;
        ArrayList arrayList = je8Var.f;
        as6 as6Var = je8Var.K;
        if (je8Var.b.isEmpty()) {
            if (as6Var != null) {
                if (i >= 0 && i < as6Var.e.size()) {
                    ks6 ks6Var = (ks6) as6Var.e.get(i);
                    ks6Var.s = okcVar;
                    je8Var.b0(-1, ks6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                os6 os6Var = (os6) arrayList.get(i);
                os6Var.s = okcVar;
                je8Var.b0(-1, os6Var);
            } else {
                return;
            }
        }
        je8Var.j0(i2, z);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        je8 je8Var = this.a;
        cd8 d0 = je8Var.d0(i);
        if (d0 != null) {
            af0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            hi8 hi8Var = new hi8();
            hi8Var.b = iArr[0];
            hi8Var.c = iArr[1];
            hi8Var.d = je8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            hi8Var.a = imageReceiver;
            hi8Var.e = imageReceiver.p();
            hi8Var.k = d0.getScale();
            d0.h(false);
            return hi8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        je8 je8Var = this.a;
        ArrayList arrayList = je8Var.c;
        HashMap hashMap = je8Var.b;
        if (obj instanceof ks6) {
            obj2 = Integer.valueOf(((ks6) obj).C);
        } else if (obj instanceof os6) {
            obj2 = ((os6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (je8Var.e) {
                je8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        je8 je8Var = this.a;
        as6 as6Var = je8Var.K;
        cd8 d0 = je8Var.d0(i);
        if (d0 != null) {
            if (as6Var != null) {
                af0 imageView = d0.getImageView();
                imageView.r();
                ks6 ks6Var = (ks6) as6Var.e.get(i);
                String str = ks6Var.c;
                int i2 = ks6Var.C;
                if (str != null) {
                    imageView.p(str, null, wtb.R4);
                    return;
                } else if (ks6Var.I != null) {
                    imageView.s(ks6Var.J, ks6Var.K, true);
                    if (ks6Var.b && !ks6Var.d()) {
                        StringBuilder m = cn9.m(i2, "vthumb://", ":");
                        m.append(ks6Var.I);
                        imageView.p(m.toString(), null, wtb.R4);
                        return;
                    }
                    StringBuilder m2 = cn9.m(i2, "thumb://", ":");
                    m2.append(ks6Var.I);
                    imageView.p(m2.toString(), null, wtb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(wtb.R4);
                    return;
                }
            }
            d0.f((os6) je8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        je8 je8Var = this.a;
        int childCount = je8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = je8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                cd8 cd8Var = (cd8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                as6 as6Var = je8Var.K;
                if (as6Var == null ? !(intValue < 0 || intValue >= je8Var.f.size()) : !(intValue < 0 || intValue >= as6Var.e.size())) {
                    if (intValue == i) {
                        cd8Var.h(true);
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
    public final fr5 k(int i) {
        cd8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        je8 je8Var = this.a;
        je8Var.t0.s(0, true, true);
        je8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        je8 je8Var = this.a;
        ArrayList arrayList = je8Var.f;
        HashMap hashMap = je8Var.b;
        as6 as6Var = je8Var.K;
        if (as6Var != null) {
            if (i >= 0 && i < as6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ks6) as6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((os6) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.F;
    }
}
