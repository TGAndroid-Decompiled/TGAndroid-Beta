package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ij3 extends gg8 {
    public final boolean[] a;
    public final gk3 b;

    public ij3(gk3 gk3Var, boolean[] zArr) {
        this.b = gk3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        gk3 gk3Var = this.b;
        if (i >= 0 && i < gk3Var.F2.size() && ((uq6) gk3Var.F2.get(i)).b) {
            return null;
        }
        return gk3Var.D2();
    }

    @Override
    public final void C() {
        int i;
        gk3 gk3Var = this.b;
        lia liaVar = gk3Var.I2;
        if (liaVar != null) {
            i = ((e) gk3Var).currentAccount;
            liaVar.i(i, gk3Var.F2);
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
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        gk3 gk3Var = this.b;
        ArrayList arrayList2 = gk3Var.K2;
        if (gk3Var.D1 != null && (arrayList = gk3Var.F2) != null && !arrayList.isEmpty()) {
            ni3 ni3Var = gk3Var.D1;
            CharSequence charSequence = ((uq6) gk3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            ni3Var.setFieldText(charSequence);
        }
        lia liaVar = gk3Var.I2;
        if (liaVar != null) {
            i4 = ((e) gk3Var).currentAccount;
            liaVar.i(i4, gk3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && gk3Var.E2 != null && !arrayList2.isEmpty()) {
            gk3Var.L2 = z;
            gk3Var.M2 = i2;
            gk3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(th7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().z(true, false);
            gk3Var.E2.q(gk3Var, arrayList3, gk3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().z(true, false);
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var;
        gk3 gk3Var = this.b;
        lia liaVar = gk3Var.I2;
        if (liaVar != null) {
            de0Var = liaVar.f(i);
        } else {
            de0Var = null;
        }
        if (de0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        de0Var.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = gk3Var.I2;
        ImageReceiver imageReceiver = de0Var.getImageReceiver();
        ng8Var.a = imageReceiver;
        ng8Var.e = imageReceiver.p();
        ng8Var.k = de0Var.getScaleX();
        ng8Var.h = new int[]{hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f)};
        return ng8Var;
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
        gk3 gk3Var = this.b;
        ArrayList arrayList = gk3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!ig3.B(longValue)) {
                    if (gk3Var.getMessagesController().M1(longValue) > 0) {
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
        gk3 gk3Var = this.b;
        ArrayList arrayList = gk3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = gk3Var.F2.size();
        ArrayList arrayList2 = gk3Var.F2;
        if (size == 1) {
            if (((uq6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return xd6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((uq6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return xd6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return xd6.G(size, "ShareSendVideos", new Object[0]);
        }
        return xd6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        gk3 gk3Var = this.b;
        ni3 ni3Var = gk3Var.D1;
        if (ni3Var != null) {
            ni3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uq6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        gk3 gk3Var = this.b;
        ArrayList arrayList = gk3Var.K2;
        if (!arrayList.isEmpty()) {
            ef7 messagesController = gk3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (ig3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (jfc.D(X1)) {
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
    public final pp5 k(int i) {
        de0 de0Var;
        lia liaVar = this.b.I2;
        if (liaVar != null) {
            de0Var = liaVar.f(i);
        } else {
            de0Var = null;
        }
        if (de0Var == null) {
            return null;
        }
        return de0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        ni3 ni3Var;
        wb1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        gk3 gk3Var = this.b;
        if (charSequence != null && (ni3Var = gk3Var.D1) != null) {
            ni3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uq6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, nic nicVar) {
        return i;
    }
}
