package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mb8 extends if8 {
    public final sb8 a;

    public mb8(sb8 sb8Var) {
        this.a = sb8Var;
    }

    @Override
    public final int D(int i, qhc qhcVar) {
        int b0;
        boolean z;
        sb8 sb8Var = this.a;
        ArrayList arrayList = sb8Var.f;
        ArrayList arrayList2 = sb8Var.c;
        bq6 bq6Var = sb8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (bq6Var != null) {
            if (i >= 0 && i < bq6Var.e.size()) {
                lq6 lq6Var = (lq6) bq6Var.e.get(i);
                b0 = sb8Var.b0(-1, lq6Var);
                if (b0 == -1) {
                    lq6Var.s = qhcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(lq6Var.C));
                    z = true;
                } else {
                    lq6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            pq6 pq6Var = (pq6) arrayList.get(i);
            b0 = sb8Var.b0(-1, pq6Var);
            if (b0 == -1) {
                pq6Var.s = qhcVar;
                b0 = arrayList2.indexOf(pq6Var.B);
                z = true;
            } else {
                pq6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = sb8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = sb8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ma8 ma8Var = (ma8) childAt;
                if (sb8Var.e) {
                    i2 = b0;
                }
                ma8Var.b(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        sb8Var.n0(i3);
        sb8Var.t0.k();
        return b0;
    }

    @Override
    public final void F() {
        sb8 sb8Var = this.a;
        int childCount = sb8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sb8Var.L.getChildAt(i);
            if (childAt instanceof ma8) {
                ((ma8) childAt).g(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        sb8 sb8Var = this.a;
        ArrayList arrayList = sb8Var.f;
        bq6 bq6Var = sb8Var.K;
        if (sb8Var.b.isEmpty()) {
            if (bq6Var != null) {
                if (i >= 0 && i < bq6Var.e.size()) {
                    lq6 lq6Var = (lq6) bq6Var.e.get(i);
                    lq6Var.s = qhcVar;
                    sb8Var.b0(-1, lq6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                pq6 pq6Var = (pq6) arrayList.get(i);
                pq6Var.s = qhcVar;
                sb8Var.b0(-1, pq6Var);
            } else {
                return;
            }
        }
        sb8Var.j0(i2, z);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sb8 sb8Var = this.a;
        ma8 d0 = sb8Var.d0(i);
        if (d0 != null) {
            df0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            pf8 pf8Var = new pf8();
            pf8Var.b = iArr[0];
            pf8Var.c = iArr[1];
            pf8Var.d = sb8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            pf8Var.a = imageReceiver;
            pf8Var.e = imageReceiver.p();
            pf8Var.k = d0.getScale();
            d0.g(false);
            return pf8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        sb8 sb8Var = this.a;
        ArrayList arrayList = sb8Var.c;
        HashMap hashMap = sb8Var.b;
        if (obj instanceof lq6) {
            obj2 = Integer.valueOf(((lq6) obj).C);
        } else if (obj instanceof pq6) {
            obj2 = ((pq6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (sb8Var.e) {
                sb8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        sb8 sb8Var = this.a;
        bq6 bq6Var = sb8Var.K;
        ma8 d0 = sb8Var.d0(i);
        if (d0 != null) {
            if (bq6Var != null) {
                df0 imageView = d0.getImageView();
                imageView.r();
                lq6 lq6Var = (lq6) bq6Var.e.get(i);
                String str = lq6Var.c;
                int i2 = lq6Var.C;
                if (str != null) {
                    imageView.p(str, null, brb.R4);
                    return;
                } else if (lq6Var.I != null) {
                    imageView.s(lq6Var.J, lq6Var.K, true);
                    if (lq6Var.b && !lq6Var.d()) {
                        StringBuilder m = mk9.m(i2, "vthumb://", ":");
                        m.append(lq6Var.I);
                        imageView.p(m.toString(), null, brb.R4);
                        return;
                    }
                    StringBuilder m2 = mk9.m(i2, "thumb://", ":");
                    m2.append(lq6Var.I);
                    imageView.p(m2.toString(), null, brb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(brb.R4);
                    return;
                }
            }
            d0.e((pq6) sb8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        sb8 sb8Var = this.a;
        int childCount = sb8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = sb8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                ma8 ma8Var = (ma8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                bq6 bq6Var = sb8Var.K;
                if (bq6Var == null ? !(intValue < 0 || intValue >= sb8Var.f.size()) : !(intValue < 0 || intValue >= bq6Var.e.size())) {
                    if (intValue == i) {
                        ma8Var.g(true);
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
    public final hp5 k(int i) {
        ma8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        sb8 sb8Var = this.a;
        sb8Var.t0.s(0, true, true);
        sb8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        sb8 sb8Var = this.a;
        ArrayList arrayList = sb8Var.f;
        HashMap hashMap = sb8Var.b;
        bq6 bq6Var = sb8Var.K;
        if (bq6Var != null) {
            if (i >= 0 && i < bq6Var.e.size() && hashMap.containsKey(Integer.valueOf(((lq6) bq6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((pq6) arrayList.get(i)).B)) {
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
