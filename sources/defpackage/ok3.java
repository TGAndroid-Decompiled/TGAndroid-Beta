package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ok3 extends ei8 {
    public final boolean[] a;
    public final jl3 b;

    public ok3(jl3 jl3Var, boolean[] zArr) {
        this.b = jl3Var;
        this.a = zArr;
    }

    @Override
    public final CharSequence B(int i) {
        jl3 jl3Var = this.b;
        if (i >= 0 && i < jl3Var.I2.size() && ((ds6) jl3Var.I2.get(i)).b) {
            return null;
        }
        return jl3Var.L2();
    }

    @Override
    public final void C() {
        int i;
        jl3 jl3Var = this.b;
        jia jiaVar = jl3Var.L2;
        if (jiaVar != null) {
            i = ((e) jl3Var).currentAccount;
            jiaVar.i(i, jl3Var.I2);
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
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        jl3 jl3Var = this.b;
        ArrayList arrayList2 = jl3Var.N2;
        if (jl3Var.G1 != null && (arrayList = jl3Var.I2) != null && !arrayList.isEmpty()) {
            uj3 uj3Var = jl3Var.G1;
            CharSequence charSequence = ((ds6) jl3Var.I2.get(0)).a;
            if (charSequence == null) {
                charSequence = "";
            }
            uj3Var.setFieldText(charSequence);
        }
        jia jiaVar = jl3Var.L2;
        if (jiaVar != null) {
            i4 = ((e) jl3Var).currentAccount;
            jiaVar.i(i4, jl3Var.I2);
        }
        if ((!z || i2 != 0 || z2) && jl3Var.H2 != null && !arrayList2.isEmpty()) {
            jl3Var.O2 = z;
            jl3Var.P2 = i2;
            jl3Var.R2 = z2;
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                arrayList3.add(vi7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
            }
            PhotoViewer.q0().A(true, false);
            jl3Var.H2.t(jl3Var, arrayList3, jl3Var.G1.getFieldText(), false, z, i2, i3, null);
            return;
        }
        PhotoViewer.q0().A(true, false);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wf0 wf0Var;
        jl3 jl3Var = this.b;
        jia jiaVar = jl3Var.L2;
        if (jiaVar != null) {
            wf0Var = jiaVar.f(i);
        } else {
            wf0Var = null;
        }
        if (wf0Var == null) {
            return null;
        }
        int[] iArr = new int[2];
        wf0Var.getLocationInWindow(iArr);
        li8 li8Var = new li8();
        li8Var.b = iArr[0];
        li8Var.c = iArr[1];
        li8Var.d = jl3Var.L2;
        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
        li8Var.a = imageReceiver;
        li8Var.e = imageReceiver.o();
        li8Var.k = wf0Var.getScaleX();
        li8Var.h = new int[]{pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f)};
        return li8Var;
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
        jl3 jl3Var = this.b;
        ArrayList arrayList = jl3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!nth.B(longValue)) {
                    if (jl3Var.getMessagesController().Q1(longValue) > 0) {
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
        jl3 jl3Var = this.b;
        ArrayList arrayList = jl3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = jl3Var.I2.size();
        ArrayList arrayList2 = jl3Var.I2;
        if (size == 1) {
            if (((ds6) arrayList2.get(0)).b) {
                i2 = 2131753886;
            } else {
                i2 = 2131753901;
            }
            return rf6.M0(i2, null);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList2.get(i5);
            i5++;
            if (((ds6) obj).b) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            return rf6.G(size, "ShareSendPhotos", new Object[0]);
        }
        if (i4 == 0) {
            return rf6.G(size, "ShareSendVideos", new Object[0]);
        }
        return rf6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override
    public final void f(CharSequence charSequence) {
        jl3 jl3Var = this.b;
        uj3 uj3Var = jl3Var.G1;
        if (uj3Var != null) {
            uj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = jl3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ds6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean i() {
        jl3 jl3Var = this.b;
        ArrayList arrayList = jl3Var.N2;
        if (!arrayList.isEmpty()) {
            gg7 messagesController = jl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (nth.D(l.longValue())) {
                    s8d b2 = messagesController.b2(l);
                    if (b2 != null) {
                        if (!b2.bot) {
                            if (iif.D(b2)) {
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
    public final vq5 k(int i) {
        wf0 wf0Var;
        jia jiaVar = this.b.L2;
        if (jiaVar != null) {
            wf0Var = jiaVar.f(i);
        } else {
            wf0Var = null;
        }
        if (wf0Var == null) {
            return null;
        }
        return wf0Var.getImageReceiver().o();
    }

    @Override
    public final void r() {
        uj3 uj3Var;
        uc1 c0;
        PhotoViewer q0 = PhotoViewer.q0();
        CharSequence charSequence = null;
        if (q0.W0() && (c0 = q0.c0()) != null) {
            charSequence = c0.getText();
        }
        jl3 jl3Var = this.b;
        if (charSequence != null && (uj3Var = jl3Var.G1) != null) {
            uj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = jl3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ds6) obj).a = charSequence;
            }
        }
    }

    @Override
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override
    public final int D(int i, bmf bmfVar) {
        return i;
    }
}
