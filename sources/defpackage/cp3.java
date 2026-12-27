package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class cp3 extends st8 {
    public final boolean[] a;
    public final zp3 b;

    public cp3(zp3 zp3Var, boolean[] zArr) {
        this.b = zp3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        zp3 zp3Var = this.b;
        if (i >= 0 && i < zp3Var.I2.size() && ((t17) zp3Var.I2.get(i)).b) {
            return null;
        }
        return zp3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        zp3 zp3Var = this.b;
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            i = ((e) zp3Var).currentAccount;
            kxaVar.i(i, zp3Var.I2);
        }
    }

    @Override
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override
    public final boolean H() {
        return this.b.N2();
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        zp3 zp3Var = this.b;
        ArrayList arrayList2 = zp3Var.N2;
        if (zp3Var.G1 != null && (arrayList = zp3Var.I2) != null && !arrayList.isEmpty()) {
            ho3 ho3Var = zp3Var.G1;
            CharSequence charSequence = ((t17) zp3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            ho3Var.setFieldText(charSequence);
        }
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            i4 = ((e) zp3Var).currentAccount;
            kxaVar.i(i4, zp3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && zp3Var.H2 != null && !arrayList2.isEmpty()) {
            zp3Var.O2 = z;
            zp3Var.P2 = i2;
            zp3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(zs7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.s0().B(true, false);
            zp3Var.H2.s(zp3Var, arrayList3, zp3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.s0().B(true, false);
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var;
        zp3 zp3Var = this.b;
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            vg0Var = kxaVar.f(i);
        } else {
            vg0Var = null;
        }
        if (vg0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        vg0Var.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = zp3Var.L2;
        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
        zt8Var.a = imageReceiver;
        zt8Var.e = imageReceiver.o();
        zt8Var.k = vg0Var.getScaleX();
        zt8Var.h = new int[]{an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f)};
        return zt8Var;
    }

    @Override
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override
    public final boolean b() {
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!dm3.B(longValue)) {
                    if (zp3Var.getMessagesController().Q1(longValue) > 0) {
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
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = zp3Var.I2.size();
        ArrayList arrayList2 = zp3Var.I2;
        if (size == 1) {
            if (((t17) arrayList2.get(0)).b) {
                i2 = 2131753886;
            } else {
                i2 = 2131753901;
            }
            return qo6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((t17) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return qo6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return qo6.G(size, "ShareSendVideos", new Object[0]);
        }
        return qo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        zp3 zp3Var = this.b;
        ho3 ho3Var = zp3Var.G1;
        if (ho3Var != null) {
            ho3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((t17) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.N2;
        if (!arrayList.isEmpty()) {
            kq7 messagesController = zp3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (dm3.D(l.longValue())) {
                    TLRPC.User b2 = messagesController.b2(l);
                    if (b2 != null) {
                        if (!b2.bot) {
                            if (zfe.D(b2)) {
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
    public final qz5 k(int i) {
        vg0 vg0Var;
        kxa kxaVar = this.b.L2;
        if (kxaVar != null) {
            vg0Var = kxaVar.f(i);
        } else {
            vg0Var = null;
        }
        if (vg0Var == null) {
            return null;
        }
        return vg0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        ho3 ho3Var;
        re1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        zp3 zp3Var = this.b;
        if (charSequence != null && (ho3Var = zp3Var.G1) != null) {
            ho3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((t17) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, sje sjeVar) {
        return i;
    }
}
