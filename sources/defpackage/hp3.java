package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class hp3 extends ws8 {
    public final boolean[] a;
    public final eq3 b;

    public hp3(eq3 eq3Var, boolean[] zArr) {
        this.b = eq3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        eq3 eq3Var = this.b;
        if (i >= 0 && i < eq3Var.I2.size() && ((l17) eq3Var.I2.get(i)).b) {
            return null;
        }
        return eq3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        eq3 eq3Var = this.b;
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            i = ((e) eq3Var).currentAccount;
            swaVar.i(i, eq3Var.I2);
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
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        eq3 eq3Var = this.b;
        ArrayList arrayList2 = eq3Var.N2;
        if (eq3Var.G1 != null && (arrayList = eq3Var.I2) != null && !arrayList.isEmpty()) {
            mo3 mo3Var = eq3Var.G1;
            CharSequence charSequence = ((l17) eq3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            mo3Var.setFieldText(charSequence);
        }
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            i4 = ((e) eq3Var).currentAccount;
            swaVar.i(i4, eq3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && eq3Var.H2 != null && !arrayList2.isEmpty()) {
            eq3Var.O2 = z;
            eq3Var.P2 = i2;
            eq3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(ps7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.r0().C(true, false);
            eq3Var.H2.t(eq3Var, arrayList3, eq3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.r0().C(true, false);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var;
        eq3 eq3Var = this.b;
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            yg0Var = swaVar.f(i);
        } else {
            yg0Var = null;
        }
        if (yg0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        yg0Var.getLocationInWindow(iArr);
        dt8 dt8Var = new dt8();
        dt8Var.b = iArr[0];
        dt8Var.c = iArr[1];
        dt8Var.d = eq3Var.L2;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        dt8Var.a = imageReceiver;
        dt8Var.e = imageReceiver.o();
        dt8Var.k = yg0Var.getScaleX();
        dt8Var.h = new int[]{cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f)};
        return dt8Var;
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
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!im3.B(longValue)) {
                    if (eq3Var.getMessagesController().Q1(longValue) > 0) {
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
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = eq3Var.I2.size();
        ArrayList arrayList2 = eq3Var.I2;
        if (size == 1) {
            if (((l17) arrayList2.get(0)).b) {
                i2 = 2131753886;
            } else {
                i2 = 2131753901;
            }
            return uo6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((l17) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return uo6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return uo6.G(size, "ShareSendVideos", new Object[0]);
        }
        return uo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        eq3 eq3Var = this.b;
        mo3 mo3Var = eq3Var.G1;
        if (mo3Var != null) {
            mo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = eq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((l17) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.N2;
        if (!arrayList.isEmpty()) {
            cq7 messagesController = eq3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (im3.D(l.longValue())) {
                    TLRPC.User b2 = messagesController.b2(l);
                    if (b2 != null) {
                        if (!b2.bot) {
                            if (lvc.D(b2)) {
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
    public final vz5 k(int i) {
        yg0 yg0Var;
        swa swaVar = this.b.L2;
        if (swaVar != null) {
            yg0Var = swaVar.f(i);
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
        mo3 mo3Var;
        ve1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.W0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        eq3 eq3Var = this.b;
        if (charSequence != null && (mo3Var = eq3Var.G1) != null) {
            mo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = eq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((l17) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, bzc bzcVar) {
        return i;
    }
}
