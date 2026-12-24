package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ql3 extends kn8 {
    public final boolean[] a;
    public final om3 b;

    public ql3(om3 om3Var, boolean[] zArr) {
        this.b = om3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        om3 om3Var = this.b;
        if (i >= 0 && i < om3Var.F2.size() && ((xv6) om3Var.F2.get(i)).b) {
            return null;
        }
        return om3Var.E2();
    }

    @Override
    public final void C() {
        int i;
        om3 om3Var = this.b;
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            i = ((e) om3Var).currentAccount;
            cqaVar.i(i, om3Var.F2);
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
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        om3 om3Var = this.b;
        ArrayList arrayList2 = om3Var.K2;
        if (om3Var.D1 != null && (arrayList = om3Var.F2) != null && !arrayList.isEmpty()) {
            vk3 vk3Var = om3Var.D1;
            CharSequence charSequence = ((xv6) om3Var.F2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            vk3Var.setFieldText(charSequence);
        }
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            i4 = ((e) om3Var).currentAccount;
            cqaVar.i(i4, om3Var.F2);
        }
        if ((!z || i2 != 0 || z2) && om3Var.E2 != null && !arrayList2.isEmpty()) {
            om3Var.L2 = z;
            om3Var.M2 = i2;
            om3Var.O2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(dn7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.s0().C(true, false);
            om3Var.E2.r(om3Var, arrayList3, om3Var.D1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.s0().C(true, false);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        om3 om3Var = this.b;
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            mf0Var = cqaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = om3Var.I2;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        rn8Var.k = mf0Var.getScaleX();
        rn8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return rn8Var;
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
                if (!qi3.B(longValue)) {
                    if (om3Var.getMessagesController().O1(longValue) > 0) {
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
            if (((xv6) arrayList2.get(0)).b) {
                i2 = 2131753918;
            } else {
                i2 = 2131753933;
            }
            return wi6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((xv6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return wi6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return wi6.G(size, "ShareSendVideos", new Object[0]);
        }
        return wi6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        om3 om3Var = this.b;
        vk3 vk3Var = om3Var.D1;
        if (vk3Var != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((xv6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            pk7 messagesController = om3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (qi3.D(l.longValue())) {
                    TLRPC.User Z1 = messagesController.Z1(l);
                    if (Z1 != null) {
                        if (!Z1.bot) {
                            if (moc.D(Z1)) {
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
    public final iu5 k(int i) {
        mf0 mf0Var;
        cqa cqaVar = this.b.I2;
        if (cqaVar != null) {
            mf0Var = cqaVar.f(i);
        } else {
            mf0Var = null;
        }
        if (mf0Var == null) {
            return null;
        }
        return mf0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        vk3 vk3Var;
        ed1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        om3 om3Var = this.b;
        if (charSequence != null && (vk3Var = om3Var.D1) != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((xv6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, fsc fscVar) {
        return i;
    }
}
