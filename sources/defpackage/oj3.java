package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.m;
public final class oj3 implements ib9, vv3, yk5, v19, to4, bf9, ct5, w19, q88, hze, j49 {
    public final byte a;
    public Object b;
    public Object c;

    public oj3(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
            case 23:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                return;
            default:
                int i = hs5.c;
                this.c = new vpa(-2);
                this.b = new pr5(4);
                return;
        }
    }

    public static oj3 m(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        oj3 oj3Var = new oj3((byte) 20, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return oj3Var;
                }
                SerializedData serializedData = new SerializedData();
                serializedData.writeBytes(bArr2, 0, 16);
                serializedData.writeBytes(bArr, i2, 36);
                byte[] p = Utilities.p(serializedData.toByteArray());
                serializedData.cleanup();
                SerializedData serializedData2 = new SerializedData();
                serializedData2.writeBytes(bArr, i2 + 40, 36);
                serializedData2.writeBytes(bArr2, 0, 16);
                byte[] p2 = Utilities.p(serializedData2.toByteArray());
                serializedData2.cleanup();
                SerializedData serializedData3 = new SerializedData();
                serializedData3.writeBytes(p, 0, 8);
                serializedData3.writeBytes(p2, 8, 16);
                serializedData3.writeBytes(p, 24, 8);
                oj3Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(p2, 0, 8);
                serializedData4.writeBytes(p, 8, 16);
                serializedData4.writeBytes(p2, 24, 8);
                oj3Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return oj3Var;
            }
            SerializedData serializedData5 = new SerializedData();
            serializedData5.writeBytes(bArr2);
            serializedData5.writeBytes(bArr, i2, 32);
            byte[] n = Utilities.n(serializedData5.toByteArray());
            serializedData5.cleanup();
            SerializedData serializedData6 = new SerializedData();
            serializedData6.writeBytes(bArr, i2 + 32, 16);
            serializedData6.writeBytes(bArr2);
            serializedData6.writeBytes(bArr, i2 + 48, 16);
            byte[] n2 = Utilities.n(serializedData6.toByteArray());
            serializedData6.cleanup();
            SerializedData serializedData7 = new SerializedData();
            serializedData7.writeBytes(bArr, i2 + 64, 32);
            serializedData7.writeBytes(bArr2);
            byte[] n3 = Utilities.n(serializedData7.toByteArray());
            serializedData7.cleanup();
            SerializedData serializedData8 = new SerializedData();
            serializedData8.writeBytes(bArr2);
            serializedData8.writeBytes(bArr, i2 + 96, 32);
            byte[] n4 = Utilities.n(serializedData8.toByteArray());
            serializedData8.cleanup();
            SerializedData serializedData9 = new SerializedData();
            serializedData9.writeBytes(n, 0, 8);
            serializedData9.writeBytes(n2, 8, 12);
            serializedData9.writeBytes(n3, 4, 12);
            oj3Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            oj3Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return oj3Var;
        }
        oj3Var.c = null;
        oj3Var.b = null;
        return oj3Var;
    }

    public final void B(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeInt(i);
            xzhVar.V(R, 9);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final void B1() {
        oh8 oh8Var = (oh8) this.c;
        oh8Var.j0.a.p();
        oh8Var.P0.setViewHidden(false);
    }

    @Override
    public final void C1() {
        oh8 oh8Var = (oh8) this.c;
        if (oh8Var.w0 != null) {
            oh8Var.n0(null, true);
        }
        oh8Var.P0.setViewHidden(true);
    }

    @Override
    public final void F() {
        wb wbVar = ((oh8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void L() {
        oh8 oh8Var = (oh8) this.c;
        if (oh8Var.O0) {
            oh8Var.O0 = false;
            return;
        }
        oh8Var.X0.b(1);
        oh8Var.s((c21) c21.a.get(0));
    }

    @Override
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = ancVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = f4cVar;
        cse[] cseVarArr = mVar.c0;
        cse cseVar = cseVarArr[0];
        if (cseVar != null) {
            cseVar.setVisibility(0);
            cse cseVar2 = cseVarArr[0];
            String str4 = mVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            } else {
                str3 = mVar.B0;
            }
            cseVar2.b(2131232288, str3, rf6.M0(2131746946, null), true);
            cse cseVar3 = cseVarArr[1];
            if (cseVar3 != null) {
                cseVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override
    public final void T(l49 l49Var) {
        pm.F2(l49Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final l48 a(uk5 uk5Var, qk5 qk5Var) {
        ((qci) this.b).getClass();
        return new nw3(new xk5(uk5Var, qk5Var), (List) this.c, (byte) 5);
    }

    @Override
    public final void c(String str) {
        ((yjf) this.b).a(str);
    }

    @Override
    public final bt5 d(oj3 oj3Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) oj3Var.b;
        if (arrayList2 != null) {
            i = arrayList2.size();
        } else {
            i = 0;
        }
        if (i > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + i);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new mp6(oj3Var, (ArrayList) this.b, arrayList);
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        jl3 jl3Var = (jl3) this.c;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            if (hh3Var.r2) {
                jl3Var.r5(hh3Var.getDialogId(), view);
                return true;
            }
        }
        yk3 yk3Var = jl3Var.D0;
        if (yk3Var != null && yk3Var.getVisibility() == 0 && jl3Var.D0.n) {
            return false;
        }
        return jl3Var.L4(view, i, f, ((il3) this.b).d);
    }

    @Override
    public final l48 f() {
        return new nw3(((qci) this.b).f(), (List) this.c, (byte) 5);
    }

    @Override
    public final void g() {
        Point point = pm.q;
        if (point.x > point.y) {
            ((jl3) this.c).finishPreviewFragment();
        }
    }

    @Override
    public final boolean g0() {
        boolean z;
        oh8 oh8Var = (oh8) this.c;
        if (oh8Var.w0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            oh8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 8:
                Context context = (Context) ((v9) this.b).a;
                ux2 ux2Var = (ux2) ((v9) this.c).a;
                context.getClass();
                ux2Var.getClass();
                return ql4.a(yj2.d, new fx6(new vx2((byte) 1), (byte) 19), arh.a(ux2Var), new pl4(context, (byte) 0));
            default:
                return new jj7((Context) ((xt5) this.b).a, (oh2) ((j23) this.c).mo4get());
        }
    }

    @Override
    public final void h(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            ((jl3) this.c).movePreviewFragment(f);
        }
    }

    public final void j() {
        this.b = null;
        this.c = null;
    }

    public final byte[] k(l64 l64Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(l64Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(l64Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(l64Var.c);
            dataOutputStream.writeLong(l64Var.d);
            dataOutputStream.write(l64Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            une.c(e);
            return null;
        }
    }

    @Override
    public final void l() {
        ((nv3) this.c).b(((xv3) this.b).getText());
    }

    public final boolean n(k27 k27Var, String str) {
        int i = k27Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, k27Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, k27Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final java.lang.Object o(defpackage.uo4 r8, defpackage.hx2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj3.o(uo4, hx2):java.lang.Object");
    }

    public final void p(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        sb8 sb8Var = (sb8) this.c;
        efb efbVar = sb8Var.e;
        efb.E1 = f;
        dfb dfbVar = efbVar.D0;
        if (dfbVar != null) {
            dfbVar.setSpeed(f);
        }
        xb8 xb8Var = sb8Var.x;
        int i = xb8.I3;
        xb8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void r(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void s(String str, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        w34 w34Var = (w34) this.c;
        int i = w34Var.g1;
        String o = zo6.o("gif_search_", str, "_");
        if (!z || !w34Var.p0.containsKey(o)) {
            String str2 = str;
            tj1 tj1Var = new tj1(this, str2, z, o, (byte) 5);
            if (z) {
                arrayList.add(o);
                wi7.c0(i).P(o, tj1Var);
                return;
            }
            gg7 w1 = gg7.w1(i);
            TLObject g2 = w1.g2(w1.u3);
            if (!(g2 instanceof s8d)) {
                return;
            }
            arrayList.add(o);
            ?? tLMethod = new TLMethod();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod.query = str2;
            tLMethod.bot = w1.u1((s8d) g2);
            tLMethod.offset = "";
            tLMethod.peer = new TLObject();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, tj1Var, 2);
        }
    }

    public final void t() {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            xzhVar.V(xzhVar.R(), 1);
            ((p55) this.c).c.remove(gi2Var);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final void w(boolean z, float f) {
        ke8 ke8Var = (ke8) this.b;
        ri8 ri8Var = (ri8) this.c;
        bof bofVar = ri8Var.d;
        if (bofVar != null) {
            long U = bofVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ri8Var.e = j;
            ri8Var.d.p0(j, !z);
            if (!z) {
                pm.r(ke8Var);
                pm.i3(ke8Var, 120L);
            }
        }
    }

    public final void x(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeInt(i);
            xzhVar.V(R, 11);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void y(double d) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeDouble(d);
            xzhVar.V(R, 5);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final void z() {
        ((ef8) this.b).run();
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void D(float f) {
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void G0(fje fjeVar) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void P(long j) {
    }

    @Override
    public final void U(boolean z) {
    }

    @Override
    public final void Y(led ledVar) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d0(float f) {
    }

    @Override
    public final void f0(float f) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void m0(float f) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s0(float f) {
    }

    @Override
    public final void w0(long j) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void c0(float f, int i) {
    }

    @Override
    public final void i0(float f, int i) {
    }

    @Override
    public final void u(long j, boolean z) {
    }

    @Override
    public final void u0(int i, long j) {
    }

    public oj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public oj3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public oj3(byte[] bArr) {
        this.a = (byte) 18;
        this.b = bArr;
    }

    public oj3(ri8 ri8Var) {
        this.a = (byte) 27;
        this.c = ri8Var;
        this.b = new ke8(this, (byte) 14);
    }

    public oj3(Set set) {
        this.a = (byte) 2;
        a7i.q(!set.isEmpty());
        a7i.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", uw3.e.containsAll(set));
        this.c = hs5.q(set);
        this.b = new pr5(4);
    }

    public oj3(List list) {
        this.a = (byte) 2;
        int i = hs5.c;
        this.c = new vpa(-2);
        pr5 pr5Var = new pr5(4);
        pr5Var.d(list);
        this.b = pr5Var;
    }

    public oj3(byte b, boolean z) {
        this.a = b;
    }

    public oj3(e04 e04Var) {
        this.a = (byte) 3;
        this.c = e04Var;
    }

    public oj3(w34 w34Var) {
        this.a = (byte) 4;
        this.c = w34Var;
        this.b = new ArrayList();
    }
}
