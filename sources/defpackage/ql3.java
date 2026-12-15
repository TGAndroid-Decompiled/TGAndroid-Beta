package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ql3 extends ol8 {
    public final boolean[] a;
    public final nm3 b;

    public ql3(nm3 nm3Var, boolean[] zArr) {
        this.b = nm3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        nm3 nm3Var = this.b;
        if (i >= 0 && i < nm3Var.F2.size() && ((qu6) nm3Var.F2.get(i)).b) {
            return null;
        }
        return nm3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        nm3 nm3Var = this.b;
        yna ynaVar = nm3Var.I2;
        if (ynaVar != null) {
            i = ((e) nm3Var).currentAccount;
            ynaVar.i(i, nm3Var.F2);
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
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        nm3 nm3Var = this.b;
        ArrayList arrayList2 = nm3Var.K2;
        if (nm3Var.D1 != null && (arrayList = nm3Var.F2) != null && !arrayList.isEmpty()) {
            vk3 vk3Var = nm3Var.D1;
            CharSequence charSequence = ((qu6) nm3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            vk3Var.setFieldText(charSequence);
        }
        yna ynaVar = nm3Var.I2;
        if (ynaVar != null) {
            i4 = ((e) nm3Var).currentAccount;
            ynaVar.i(i4, nm3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && nm3Var.E2 != null && !arrayList2.isEmpty()) {
            nm3Var.L2 = z;
            nm3Var.M2 = i2;
            nm3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(vl7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().A(true, false);
            nm3Var.E2.r(nm3Var, arrayList3, nm3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().A(true, false);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        nm3 nm3Var = this.b;
        yna ynaVar = nm3Var.I2;
        if (ynaVar != null) {
            mf0Var = ynaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        vl8 vl8Var = new vl8();
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = nm3Var.I2;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        vl8Var.a = imageReceiver;
        vl8Var.e = imageReceiver.p();
        vl8Var.k = mf0Var.getScaleX();
        vl8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return vl8Var;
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
        nm3 nm3Var = this.b;
        ArrayList arrayList = nm3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!ri3.B(longValue)) {
                    if (nm3Var.getMessagesController().M1(longValue) > 0) {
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
        nm3 nm3Var = this.b;
        ArrayList arrayList = nm3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = nm3Var.F2.size();
        ArrayList arrayList2 = nm3Var.F2;
        if (size == 1) {
            if (((qu6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return fi6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((qu6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return fi6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return fi6.G(size, "ShareSendVideos", new Object[0]);
        }
        return fi6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        nm3 nm3Var = this.b;
        vk3 vk3Var = nm3Var.D1;
        if (vk3Var != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = nm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        nm3 nm3Var = this.b;
        ArrayList arrayList = nm3Var.K2;
        if (!arrayList.isEmpty()) {
            ij7 messagesController = nm3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (ri3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (klc.D(X1)) {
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
    public final tt5 k(int i) {
        mf0 mf0Var;
        yna ynaVar = this.b.I2;
        if (ynaVar != null) {
            mf0Var = ynaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        return mf0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        vk3 vk3Var;
        hd1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        nm3 nm3Var = this.b;
        if (charSequence != null && (vk3Var = nm3Var.D1) != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = nm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, qoc qocVar) {
        return i;
    }
}
