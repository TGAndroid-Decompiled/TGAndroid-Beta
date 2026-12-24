package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class jp3 extends wt8 {
    public final boolean[] a;
    public final gq3 b;

    public jp3(gq3 gq3Var, boolean[] zArr) {
        this.b = gq3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        gq3 gq3Var = this.b;
        if (i >= 0 && i < gq3Var.I2.size() && ((a27) gq3Var.I2.get(i)).b) {
            return null;
        }
        return gq3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        gq3 gq3Var = this.b;
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            i = ((e) gq3Var).currentAccount;
            txaVar.i(i, gq3Var.I2);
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
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        gq3 gq3Var = this.b;
        ArrayList arrayList2 = gq3Var.N2;
        if (gq3Var.G1 != null && (arrayList = gq3Var.I2) != null && !arrayList.isEmpty()) {
            oo3 oo3Var = gq3Var.G1;
            CharSequence charSequence = ((a27) gq3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            oo3Var.setFieldText(charSequence);
        }
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            i4 = ((e) gq3Var).currentAccount;
            txaVar.i(i4, gq3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && gq3Var.H2 != null && !arrayList2.isEmpty()) {
            gq3Var.O2 = z;
            gq3Var.P2 = i2;
            gq3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(dt7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().C(true, false);
            gq3Var.H2.t(gq3Var, arrayList3, gq3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().C(true, false);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var;
        gq3 gq3Var = this.b;
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            yg0Var = txaVar.f(i);
        } else {
            yg0Var = null;
        }
        if (yg0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        yg0Var.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = gq3Var.L2;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        du8Var.a = imageReceiver;
        du8Var.e = imageReceiver.o();
        du8Var.k = yg0Var.getScaleX();
        du8Var.h = new int[]{cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f)};
        return du8Var;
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
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!km3.B(longValue)) {
                    if (gq3Var.getMessagesController().P1(longValue) > 0) {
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
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = gq3Var.I2.size();
        ArrayList arrayList2 = gq3Var.I2;
        if (size == 1) {
            if (((a27) arrayList2.get(0)).b) {
                i2 = 2131753886;
            } else {
                i2 = 2131753901;
            }
            return xo6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((a27) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return xo6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return xo6.G(size, "ShareSendVideos", new Object[0]);
        }
        return xo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        gq3 gq3Var = this.b;
        oo3 oo3Var = gq3Var.G1;
        if (oo3Var != null) {
            oo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a27) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.N2;
        if (!arrayList.isEmpty()) {
            pq7 messagesController = gq3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (km3.D(l.longValue())) {
                    TLRPC.User a2 = messagesController.a2(l);
                    if (a2 != null) {
                        if (!a2.bot) {
                            if (uwc.D(a2)) {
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
    public final zz5 k(int i) {
        yg0 yg0Var;
        txa txaVar = this.b.L2;
        if (txaVar != null) {
            yg0Var = txaVar.f(i);
        } else {
            yg0Var = null;
        }
        if (yg0Var == null) {
            return null;
        }
        return yg0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        oo3 oo3Var;
        xe1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.W0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        gq3 gq3Var = this.b;
        if (charSequence != null && (oo3Var = gq3Var.G1) != null) {
            oo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a27) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, n0d n0dVar) {
        return i;
    }
}
