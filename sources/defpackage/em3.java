package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class em3 extends zm8 {
    public final boolean[] a;
    public final an3 b;

    public em3(an3 an3Var, boolean[] zArr) {
        this.b = an3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        an3 an3Var = this.b;
        if (i >= 0 && i < an3Var.I2.size() && ((bw6) an3Var.I2.get(i)).b) {
            return null;
        }
        return an3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        an3 an3Var = this.b;
        voa voaVar = an3Var.L2;
        if (voaVar != null) {
            i = ((e) an3Var).currentAccount;
            voaVar.i(i, an3Var.I2);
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
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        an3 an3Var = this.b;
        ArrayList arrayList2 = an3Var.N2;
        if (an3Var.G1 != null && (arrayList = an3Var.I2) != null && !arrayList.isEmpty()) {
            kl3 kl3Var = an3Var.G1;
            CharSequence charSequence = ((bw6) an3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            kl3Var.setFieldText(charSequence);
        }
        voa voaVar = an3Var.L2;
        if (voaVar != null) {
            i4 = ((e) an3Var).currentAccount;
            voaVar.i(i4, an3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && an3Var.H2 != null && !arrayList2.isEmpty()) {
            an3Var.O2 = z;
            an3Var.P2 = i2;
            an3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(bn7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.s0().A(true, false);
            an3Var.H2.t(an3Var, arrayList3, an3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.s0().A(true, false);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        cg0 cg0Var;
        an3 an3Var = this.b;
        voa voaVar = an3Var.L2;
        if (voaVar != null) {
            cg0Var = voaVar.f(i);
        } else {
            cg0Var = null;
        }
        if (cg0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        cg0Var.getLocationInWindow(iArr);
        gn8 gn8Var = new gn8();
        gn8Var.b = iArr[0];
        gn8Var.c = iArr[1];
        gn8Var.d = an3Var.L2;
        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
        gn8Var.a = imageReceiver;
        gn8Var.e = imageReceiver.o();
        gn8Var.k = cg0Var.getScaleX();
        gn8Var.h = new int[]{nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f)};
        return gn8Var;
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
        an3 an3Var = this.b;
        ArrayList arrayList = an3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!gj3.B(longValue)) {
                    if (an3Var.getMessagesController().Q1(longValue) > 0) {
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
        an3 an3Var = this.b;
        ArrayList arrayList = an3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = an3Var.I2.size();
        ArrayList arrayList2 = an3Var.I2;
        if (size == 1) {
            if (((bw6) arrayList2.get(0)).b) {
                i2 = 2131753886;
            } else {
                i2 = 2131753901;
            }
            return fj6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((bw6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return fj6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return fj6.G(size, "ShareSendVideos", new Object[0]);
        }
        return fj6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        an3 an3Var = this.b;
        kl3 kl3Var = an3Var.G1;
        if (kl3Var != null) {
            kl3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = an3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bw6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        an3 an3Var = this.b;
        ArrayList arrayList = an3Var.N2;
        if (!arrayList.isEmpty()) {
            mk7 messagesController = an3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (gj3.D(l.longValue())) {
                    k2d b2 = messagesController.b2(l);
                    if (b2 != null) {
                        if (!b2.bot) {
                            if (faf.D(b2)) {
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
    public final cu5 k(int i) {
        cg0 cg0Var;
        voa voaVar = this.b.L2;
        if (voaVar != null) {
            cg0Var = voaVar.f(i);
        } else {
            cg0Var = null;
        }
        if (cg0Var == null) {
            return null;
        }
        return cg0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        kl3 kl3Var;
        jd1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        an3 an3Var = this.b;
        if (charSequence != null && (kl3Var = an3Var.G1) != null) {
            kl3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = an3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bw6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, ydf ydfVar) {
        return i;
    }
}
