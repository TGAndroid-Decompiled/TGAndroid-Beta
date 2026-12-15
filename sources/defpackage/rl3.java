package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class rl3 extends rl8 {
    public final boolean[] a;
    public final om3 b;

    public rl3(om3 om3Var, boolean[] zArr) {
        this.b = om3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        om3 om3Var = this.b;
        if (i >= 0 && i < om3Var.F2.size() && ((tu6) om3Var.F2.get(i)).b) {
            return null;
        }
        return om3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        om3 om3Var = this.b;
        boa boaVar = om3Var.I2;
        if (boaVar != null) {
            i = ((e) om3Var).currentAccount;
            boaVar.i(i, om3Var.F2);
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
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        om3 om3Var = this.b;
        ArrayList arrayList2 = om3Var.K2;
        if (om3Var.D1 != null && (arrayList = om3Var.F2) != null && !arrayList.isEmpty()) {
            wk3 wk3Var = om3Var.D1;
            CharSequence charSequence = ((tu6) om3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            wk3Var.setFieldText(charSequence);
        }
        boa boaVar = om3Var.I2;
        if (boaVar != null) {
            i4 = ((e) om3Var).currentAccount;
            boaVar.i(i4, om3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && om3Var.E2 != null && !arrayList2.isEmpty()) {
            om3Var.L2 = z;
            om3Var.M2 = i2;
            om3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(yl7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().A(true, false);
            om3Var.E2.r(om3Var, arrayList3, om3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().A(true, false);
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        om3 om3Var = this.b;
        boa boaVar = om3Var.I2;
        if (boaVar != null) {
            mf0Var = boaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        yl8 yl8Var = new yl8();
        yl8Var.b = iArr[0];
        yl8Var.c = iArr[1];
        yl8Var.d = om3Var.I2;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        yl8Var.a = imageReceiver;
        yl8Var.e = imageReceiver.p();
        yl8Var.k = mf0Var.getScaleX();
        yl8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return yl8Var;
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
            if (((tu6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return hi6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((tu6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return hi6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return hi6.G(size, "ShareSendVideos", new Object[0]);
        }
        return hi6.G(size, "ShareSendItems", new Object[0]);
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
                ((tu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            lj7 messagesController = om3Var.getMessagesController();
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
                            if (rlc.D(X1)) {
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
    public final vt5 k(int i) {
        mf0 mf0Var;
        boa boaVar = this.b.I2;
        if (boaVar != null) {
            mf0Var = boaVar.f(i);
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
                ((tu6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, xoc xocVar) {
        return i;
    }
}
