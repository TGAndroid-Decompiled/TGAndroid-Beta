package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class el3 extends xk8 {
    public final boolean[] a;
    public final bm3 b;

    public el3(bm3 bm3Var, boolean[] zArr) {
        this.b = bm3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        bm3 bm3Var = this.b;
        if (i >= 0 && i < bm3Var.F2.size() && ((hu6) bm3Var.F2.get(i)).b) {
            return null;
        }
        return bm3Var.D2();
    }

    @Override
    public final void C() {
        int i;
        bm3 bm3Var = this.b;
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            i = ((e) bm3Var).currentAccount;
            vmaVar.i(i, bm3Var.F2);
        }
    }

    @Override
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override
    public final boolean H() {
        return this.b.F2();
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        bm3 bm3Var = this.b;
        ArrayList arrayList2 = bm3Var.K2;
        if (bm3Var.D1 != null && (arrayList = bm3Var.F2) != null && !arrayList.isEmpty()) {
            jk3 jk3Var = bm3Var.D1;
            CharSequence charSequence = ((hu6) bm3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            jk3Var.setFieldText(charSequence);
        }
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            i4 = ((e) bm3Var).currentAccount;
            vmaVar.i(i4, bm3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && bm3Var.E2 != null && !arrayList2.isEmpty()) {
            bm3Var.L2 = z;
            bm3Var.M2 = i2;
            bm3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(ll7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().B(true, false);
            bm3Var.E2.r(bm3Var, arrayList3, bm3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().B(true, false);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var;
        bm3 bm3Var = this.b;
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            lf0Var = vmaVar.f(i);
        } else {
            lf0Var = null;
        }
        if (lf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        lf0Var.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = bm3Var.I2;
        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
        el8Var.a = imageReceiver;
        el8Var.e = imageReceiver.p();
        el8Var.k = lf0Var.getScaleX();
        el8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return el8Var;
    }

    @Override
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override
    public final boolean b() {
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!gi3.B(longValue)) {
                    if (bm3Var.getMessagesController().M1(longValue) > 0) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final CharSequence d0(int i) {
        int i2;
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = bm3Var.F2.size();
        ArrayList arrayList2 = bm3Var.F2;
        if (size == 1) {
            if (((hu6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return kh6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((hu6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return kh6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return kh6.G(size, "ShareSendVideos", new Object[0]);
        }
        return kh6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        bm3 bm3Var = this.b;
        jk3 jk3Var = bm3Var.D1;
        if (jk3Var != null) {
            jk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.K2;
        if (!arrayList.isEmpty()) {
            xi7 messagesController = bm3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (gi3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (bkc.D(X1)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final zs5 k(int i) {
        lf0 lf0Var;
        vma vmaVar = this.b.I2;
        if (vmaVar != null) {
            lf0Var = vmaVar.f(i);
        } else {
            lf0Var = null;
        }
        if (lf0Var == null) {
            return null;
        }
        return lf0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        jk3 jk3Var;
        ed1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        bm3 bm3Var = this.b;
        if (charSequence != null && (jk3Var = bm3Var.D1) != null) {
            jk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, gnc gncVar) {
        return i;
    }
}
