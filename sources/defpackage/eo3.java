package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class eo3 extends js8 {
    public final boolean[] a;
    public final bp3 b;

    public eo3(bp3 bp3Var, boolean[] zArr) {
        this.b = bp3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        bp3 bp3Var = this.b;
        if (i >= 0 && i < bp3Var.I2.size() && ((p07) bp3Var.I2.get(i)).b) {
            return null;
        }
        return bp3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        bp3 bp3Var = this.b;
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            i = ((e) bp3Var).currentAccount;
            cwaVar.i(i, bp3Var.I2);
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
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        bp3 bp3Var = this.b;
        ArrayList arrayList2 = bp3Var.N2;
        if (bp3Var.G1 != null && (arrayList = bp3Var.I2) != null && !arrayList.isEmpty()) {
            jn3 jn3Var = bp3Var.G1;
            CharSequence charSequence = ((p07) bp3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            jn3Var.setFieldText(charSequence);
        }
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            i4 = ((e) bp3Var).currentAccount;
            cwaVar.i(i4, bp3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && bp3Var.H2 != null && !arrayList2.isEmpty()) {
            bp3Var.O2 = z;
            bp3Var.P2 = i2;
            bp3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(rr7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.q0().A(true, false);
            bp3Var.H2.t(bp3Var, arrayList3, bp3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.q0().A(true, false);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xf0 xf0Var;
        bp3 bp3Var = this.b;
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            xf0Var = cwaVar.f(i);
        } else {
            xf0Var = null;
        }
        if (xf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        xf0Var.getLocationInWindow(iArr);
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = bp3Var.L2;
        ImageReceiver imageReceiver = xf0Var.getImageReceiver();
        qs8Var.a = imageReceiver;
        qs8Var.e = imageReceiver.o();
        qs8Var.k = xf0Var.getScaleX();
        qs8Var.h = new int[]{cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f)};
        return qs8Var;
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
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!gl3.B(longValue)) {
                    if (bp3Var.getMessagesController().M1(longValue) > 0) {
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
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = bp3Var.I2.size();
        ArrayList arrayList2 = bp3Var.I2;
        if (size == 1) {
            if (((p07) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return on6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((p07) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return on6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return on6.G(size, "ShareSendVideos", new Object[0]);
        }
        return on6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        bp3 bp3Var = this.b;
        jn3 jn3Var = bp3Var.G1;
        if (jn3Var != null) {
            jn3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((p07) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.N2;
        if (!arrayList.isEmpty()) {
            ep7 messagesController = bp3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (gl3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (muc.D(X1)) {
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
    public final sy5 k(int i) {
        xf0 xf0Var;
        cwa cwaVar = this.b.L2;
        if (cwaVar != null) {
            xf0Var = cwaVar.f(i);
        } else {
            xf0Var = null;
        }
        if (xf0Var == null) {
            return null;
        }
        return xf0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        jn3 jn3Var;
        yd1 c0;
        PhotoViewer q0 = PhotoViewer.q0();
        CharSequence charSequence = null;
        if (q0.V0() && (c0 = q0.c0()) != null) {
            charSequence = c0.getText();
        }
        bp3 bp3Var = this.b;
        if (charSequence != null && (jn3Var = bp3Var.G1) != null) {
            jn3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((p07) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, byc bycVar) {
        return i;
    }
}
