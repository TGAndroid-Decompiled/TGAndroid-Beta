package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class vk3 extends bi8 {
    public final boolean[] a;
    public final sl3 b;

    public vk3(sl3 sl3Var, boolean[] zArr) {
        this.b = sl3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        sl3 sl3Var = this.b;
        if (i >= 0 && i < sl3Var.F2.size() && ((ms6) sl3Var.F2.get(i)).b) {
            return null;
        }
        return sl3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        sl3 sl3Var = this.b;
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            i = ((e) sl3Var).currentAccount;
            hkaVar.i(i, sl3Var.F2);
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
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        sl3 sl3Var = this.b;
        ArrayList arrayList2 = sl3Var.K2;
        if (sl3Var.D1 != null && (arrayList = sl3Var.F2) != null && !arrayList.isEmpty()) {
            ak3 ak3Var = sl3Var.D1;
            CharSequence charSequence = ((ms6) sl3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            ak3Var.setFieldText(charSequence);
        }
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            i4 = ((e) sl3Var).currentAccount;
            hkaVar.i(i4, sl3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && sl3Var.E2 != null && !arrayList2.isEmpty()) {
            sl3Var.L2 = z;
            sl3Var.M2 = i2;
            sl3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(oj7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().z(true, false);
            sl3Var.E2.r(sl3Var, arrayList3, sl3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().z(true, false);
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bf0 bf0Var;
        sl3 sl3Var = this.b;
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            bf0Var = hkaVar.f(i);
        } else {
            bf0Var = null;
        }
        if (bf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        bf0Var.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = sl3Var.I2;
        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = bf0Var.getScaleX();
        ii8Var.h = new int[]{pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f)};
        return ii8Var;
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
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!vh3.B(longValue)) {
                    if (sl3Var.getMessagesController().M1(longValue) > 0) {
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
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = sl3Var.F2.size();
        ArrayList arrayList2 = sl3Var.F2;
        if (size == 1) {
            if (((ms6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return qf6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((ms6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return qf6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return qf6.G(size, "ShareSendVideos", new Object[0]);
        }
        return qf6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        sl3 sl3Var = this.b;
        ak3 ak3Var = sl3Var.D1;
        if (ak3Var != null) {
            ak3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = sl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ms6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.K2;
        if (!arrayList.isEmpty()) {
            ah7 messagesController = sl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (vh3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (mhc.D(X1)) {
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
    public final hr5 k(int i) {
        bf0 bf0Var;
        hka hkaVar = this.b.I2;
        if (hkaVar != null) {
            bf0Var = hkaVar.f(i);
        } else {
            bf0Var = null;
        }
        if (bf0Var == null) {
            return null;
        }
        return bf0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        ak3 ak3Var;
        uc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        sl3 sl3Var = this.b;
        if (charSequence != null && (ak3Var = sl3Var.D1) != null) {
            ak3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = sl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ms6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, pkc pkcVar) {
        return i;
    }
}
