package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class al3 extends qj8 {
    public final boolean[] a;
    public final xl3 b;

    public al3(xl3 xl3Var, boolean[] zArr) {
        this.b = xl3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        xl3 xl3Var = this.b;
        if (i >= 0 && i < xl3Var.F2.size() && ((ct6) xl3Var.F2.get(i)).b) {
            return null;
        }
        return xl3Var.D2();
    }

    @Override
    public final void C() {
        int i;
        xl3 xl3Var = this.b;
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            i = ((e) xl3Var).currentAccount;
            zlaVar.i(i, xl3Var.F2);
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
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        xl3 xl3Var = this.b;
        ArrayList arrayList2 = xl3Var.K2;
        if (xl3Var.D1 != null && (arrayList = xl3Var.F2) != null && !arrayList.isEmpty()) {
            fk3 fk3Var = xl3Var.D1;
            CharSequence charSequence = ((ct6) xl3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            fk3Var.setFieldText(charSequence);
        }
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            i4 = ((e) xl3Var).currentAccount;
            zlaVar.i(i4, xl3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && xl3Var.E2 != null && !arrayList2.isEmpty()) {
            xl3Var.L2 = z;
            xl3Var.M2 = i2;
            xl3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(fk7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().B(true, false);
            xl3Var.E2.s(xl3Var, arrayList3, xl3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().B(true, false);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gf0 gf0Var;
        xl3 xl3Var = this.b;
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            gf0Var = zlaVar.f(i);
        } else {
            gf0Var = null;
        }
        if (gf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        gf0Var.getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = xl3Var.I2;
        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
        xj8Var.a = imageReceiver;
        xj8Var.e = imageReceiver.p();
        xj8Var.k = gf0Var.getScaleX();
        xj8Var.h = new int[]{ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f)};
        return xj8Var;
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
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!ai3.B(longValue)) {
                    if (xl3Var.getMessagesController().M1(longValue) > 0) {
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
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = xl3Var.F2.size();
        ArrayList arrayList2 = xl3Var.F2;
        if (size == 1) {
            if (((ct6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return fg6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((ct6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return fg6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return fg6.G(size, "ShareSendVideos", new Object[0]);
        }
        return fg6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        xl3 xl3Var = this.b;
        fk3 fk3Var = xl3Var.D1;
        if (fk3Var != null) {
            fk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = xl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ct6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.K2;
        if (!arrayList.isEmpty()) {
            qh7 messagesController = xl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (ai3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (ijc.D(X1)) {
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
    public final vr5 k(int i) {
        gf0 gf0Var;
        zla zlaVar = this.b.I2;
        if (zlaVar != null) {
            gf0Var = zlaVar.f(i);
        } else {
            gf0Var = null;
        }
        if (gf0Var == null) {
            return null;
        }
        return gf0Var.getImageReceiver().p();
    }

    @Override
    public final void r() {
        fk3 fk3Var;
        zc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        xl3 xl3Var = this.b;
        if (charSequence != null && (fk3Var = xl3Var.D1) != null) {
            fk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = xl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ct6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, lmc lmcVar) {
        return i;
    }
}
