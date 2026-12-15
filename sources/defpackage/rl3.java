package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class rl3 extends sl8 {
    public final boolean[] a;
    public final om3 b;

    public rl3(om3 om3Var, boolean[] zArr) {
        this.b = om3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        om3 om3Var = this.b;
        if (i >= 0 && i < om3Var.F2.size() && ((uu6) om3Var.F2.get(i)).b) {
            return null;
        }
        return om3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        om3 om3Var = this.b;
        coa coaVar = om3Var.I2;
        if (coaVar != null) {
            i = ((e) om3Var).currentAccount;
            coaVar.i(i, om3Var.F2);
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
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        om3 om3Var = this.b;
        ArrayList arrayList2 = om3Var.K2;
        if (om3Var.D1 != null && (arrayList = om3Var.F2) != null && !arrayList.isEmpty()) {
            wk3 wk3Var = om3Var.D1;
            CharSequence charSequence = ((uu6) om3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            wk3Var.setFieldText(charSequence);
        }
        coa coaVar = om3Var.I2;
        if (coaVar != null) {
            i4 = ((e) om3Var).currentAccount;
            coaVar.i(i4, om3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && om3Var.E2 != null && !arrayList2.isEmpty()) {
            om3Var.L2 = z;
            om3Var.M2 = i2;
            om3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(zl7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().A(true, false);
            om3Var.E2.r(om3Var, arrayList3, om3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().A(true, false);
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        om3 om3Var = this.b;
        coa coaVar = om3Var.I2;
        if (coaVar != null) {
            mf0Var = coaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        zl8 zl8Var = new zl8();
        zl8Var.b = iArr[0];
        zl8Var.c = iArr[1];
        zl8Var.d = om3Var.I2;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        zl8Var.a = imageReceiver;
        zl8Var.e = imageReceiver.p();
        zl8Var.k = mf0Var.getScaleX();
        zl8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return zl8Var;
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
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!si3.B(longValue)) {
                    if (om3Var.getMessagesController().M1(longValue) > 0) {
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
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = om3Var.F2.size();
        ArrayList arrayList2 = om3Var.F2;
        if (size == 1) {
            if (((uu6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return ii6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((uu6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return ii6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return ii6.G(size, "ShareSendVideos", new Object[0]);
        }
        return ii6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        om3 om3Var = this.b;
        wk3 wk3Var = om3Var.D1;
        if (wk3Var != null) {
            wk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            mj7 messagesController = om3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (si3.D(l.longValue())) {
                    TLRPC.User X1 = messagesController.X1(l);
                    if (X1 != null) {
                        if (!X1.bot) {
                            if (tlc.D(X1)) {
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
    public final wt5 k(int i) {
        mf0 mf0Var;
        coa coaVar = this.b.I2;
        if (coaVar != null) {
            mf0Var = coaVar.f(i);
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
        wk3 wk3Var;
        hd1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        om3 om3Var = this.b;
        if (charSequence != null && (wk3Var = om3Var.D1) != null) {
            wk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, zoc zocVar) {
        return i;
    }
}
