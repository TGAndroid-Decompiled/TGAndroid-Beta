package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class uk3 extends ai8 {
    public final boolean[] a;
    public final rl3 b;

    public uk3(rl3 rl3Var, boolean[] zArr) {
        this.b = rl3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        rl3 rl3Var = this.b;
        if (i >= 0 && i < rl3Var.F2.size() && ((ks6) rl3Var.F2.get(i)).b) {
            return null;
        }
        return rl3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        rl3 rl3Var = this.b;
        gka gkaVar = rl3Var.I2;
        if (gkaVar != null) {
            i = ((e) rl3Var).currentAccount;
            gkaVar.i(i, rl3Var.F2);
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
        return this.b.G2();
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        rl3 rl3Var = this.b;
        ArrayList arrayList2 = rl3Var.K2;
        if (rl3Var.D1 != null && (arrayList = rl3Var.F2) != null && !arrayList.isEmpty()) {
            zj3 zj3Var = rl3Var.D1;
            CharSequence charSequence = ((ks6) rl3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            zj3Var.setFieldText(charSequence);
        }
        gka gkaVar = rl3Var.I2;
        if (gkaVar != null) {
            i4 = ((e) rl3Var).currentAccount;
            gkaVar.i(i4, rl3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && rl3Var.E2 != null && !arrayList2.isEmpty()) {
            rl3Var.L2 = z;
            rl3Var.M2 = i2;
            rl3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(nj7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().z(true, false);
            rl3Var.E2.r(rl3Var, arrayList3, rl3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().z(true, false);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var;
        rl3 rl3Var = this.b;
        gka gkaVar = rl3Var.I2;
        if (gkaVar != null) {
            af0Var = gkaVar.f(i);
        } else {
            af0Var = null;
        }
        if (af0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        af0Var.getLocationInWindow(iArr);
        hi8 hi8Var = new hi8();
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = rl3Var.I2;
        ImageReceiver imageReceiver = af0Var.getImageReceiver();
        hi8Var.a = imageReceiver;
        hi8Var.e = imageReceiver.p();
        hi8Var.k = af0Var.getScaleX();
        hi8Var.h = new int[]{ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f)};
        return hi8Var;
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
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!uh3.B(longValue)) {
                    if (rl3Var.getMessagesController().M1(longValue) > 0) {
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
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = rl3Var.F2.size();
        ArrayList arrayList2 = rl3Var.F2;
        if (size == 1) {
            if (((ks6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return of6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((ks6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return of6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return of6.G(size, "ShareSendVideos", new Object[0]);
        }
        return of6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        rl3 rl3Var = this.b;
        zj3 zj3Var = rl3Var.D1;
        if (zj3Var != null) {
            zj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = rl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ks6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.K2;
        if (!arrayList.isEmpty()) {
            yg7 messagesController = rl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (uh3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (lhc.D(X1)) {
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
    public final fr5 k(int i) {
        af0 af0Var;
        gka gkaVar = this.b.I2;
        if (gkaVar != null) {
            af0Var = gkaVar.f(i);
        } else {
            af0Var = null;
        }
        if (af0Var == null) {
            return null;
        }
        return af0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        zj3 zj3Var;
        tc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        rl3 rl3Var = this.b;
        if (charSequence != null && (zj3Var = rl3Var.D1) != null) {
            zj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = rl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ks6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, okc okcVar) {
        return i;
    }
}
