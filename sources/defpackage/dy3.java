package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;
public final class dy3 implements bf9, ao5, l59, er4, ti9, kw5, m59, lb8, jne, x79 {
    public final byte a;
    public Object b;
    public Object c;

    public dy3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        u24 u24Var = new u24(editText);
        this.c = u24Var;
        editText.addTextChangedListener(u24Var);
        if (g14.b == null) {
            synchronized (g14.a) {
                if (g14.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        g14.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, g14.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    g14.b = factory;
                }
            }
        }
        editText.setEditableFactory(g14.b);
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        z2f[] z2fVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (z2fVarArr = (z2f[]) editable.getSpans(selectionStart, selectionEnd, z2f.class)) != null && z2fVarArr.length > 0) {
                for (z2f z2fVar : z2fVarArr) {
                    int spanStart = editable.getSpanStart(z2fVar);
                    int spanEnd = editable.getSpanEnd(z2fVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static dy3 o(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        dy3 dy3Var = new dy3((byte) 18, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return dy3Var;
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
                dy3Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(p2, 0, 8);
                serializedData4.writeBytes(p, 8, 16);
                serializedData4.writeBytes(p2, 24, 8);
                dy3Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return dy3Var;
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
            dy3Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            dy3Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return dy3Var;
        }
        dy3Var.c = null;
        dy3Var.b = null;
        return dy3Var;
    }

    public static boolean q(defpackage.h14 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy3.q(h14, android.text.Editable, int, int, boolean):boolean");
    }

    public final void A(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void B() {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            pohVar.V(pohVar.R(), 1);
            ((j85) this.c).c.remove(rj2Var);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final void C() {
        ((hi8) this.b).run();
    }

    @Override
    public final void D() {
        ub ubVar = ((rk8) this.c).B0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    public final void E(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeInt(i);
            pohVar.V(R, 11);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final void G() {
        rk8 rk8Var = (rk8) this.c;
        if (rk8Var.O0) {
            rk8Var.O0 = false;
            return;
        }
        rk8Var.X0.b(1);
        rk8Var.s((n21) n21.a.get(0));
    }

    public final void I(double d) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeDouble(d);
            pohVar.V(R, 5);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void J(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeInt(i);
            pohVar.V(R, 9);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final void M(String str) {
        ((d8f) this.b).a(str);
    }

    @Override
    public final void N0() {
        rk8 rk8Var = (rk8) this.c;
        if (rk8Var.w0 != null) {
            rk8Var.n0(null, true);
        }
        rk8Var.P0.setViewHidden(true);
    }

    @Override
    public final boolean U() {
        boolean z;
        rk8 rk8Var = (rk8) this.c;
        if (rk8Var.w0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            rk8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final d78 a(wn5 wn5Var, sn5 sn5Var) {
        ((k1i) this.b).getClass();
        return new jf4(new zn5(wn5Var, sn5Var), (List) this.c, (byte) 1);
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final d78 c() {
        return new jf4(((k1i) this.b).c(), (List) this.c, (byte) 1);
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        hy3 hy3Var = (hy3) this.c;
        if (hy3Var.getParentActivity() != null && (view instanceof qj5)) {
            ((ImageView) view.getTag(2131296587)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hy3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131751521, null)}, new cy3(this, i, (byte) 0));
                hy3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    @Override
    public final java.lang.Object f(defpackage.fr4 r8, defpackage.uy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy3.f(fr4, uy2):java.lang.Object");
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 6:
                Context context = (Context) ((yd3) this.b).b;
                hz2 hz2Var = (hz2) ((yd3) this.c).b;
                context.getClass();
                hz2Var.getClass();
                return co4.a(kl2.d, new f98(new iz2((byte) 1), (byte) 13), bfh.a(hz2Var), new bo4(context, (byte) 0));
            default:
                return new km7((Context) ((t9) this.b).a, (bl2) ((w33) this.c).mo6get());
        }
    }

    @Override
    public final jw5 h(dy3 dy3Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) dy3Var.b;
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
        return new as6(dy3Var, (ArrayList) this.b, arrayList);
    }

    public final void k(int[] iArr, int i) {
        int i2;
        d05 d05Var = (d05) this.b;
        if (i > 0) {
            int length = iArr.length - i;
            if (length > 0) {
                int length2 = iArr.length;
                short s = d05Var.e;
                short s2 = d05Var.e;
                if (length2 < s) {
                    for (int i3 = 0; i3 < length; i3++) {
                        int i4 = iArr[i3];
                        if (i4 < 0 || i4 >= s2) {
                            yl7.i(iArr[i3], "Invalid data value: ");
                            return;
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i >= arrayList.size()) {
                        e05 e05Var = (e05) h50.g(1, arrayList);
                        int i5 = (d05Var.g ? 1 : 0) % (s2 - 1);
                        for (int size = arrayList.size(); size <= i; size++) {
                            int i6 = (size - 1) + i5;
                            int[] iArr2 = d05Var.a;
                            if (i6 >= 0 && i6 < iArr2.length) {
                                i2 = iArr2[i6];
                            } else {
                                int i7 = s2 - 1;
                                int i8 = i6 % i7;
                                if (i8 < 0) {
                                    i8 += i7;
                                }
                                i2 = iArr2[i8];
                            }
                            e05Var = e05Var.f(new e05(d05Var, new int[]{1, i2}));
                            arrayList.add(e05Var);
                        }
                    }
                    e05 e05Var2 = (e05) arrayList.get(i);
                    int[] iArr3 = new int[length];
                    System.arraycopy(iArr, 0, iArr3, 0, length);
                    if (length != 0) {
                        if (length > 1 && iArr3[0] == 0) {
                            int i9 = 1;
                            while (i9 < length && iArr3[i9] == 0) {
                                i9++;
                            }
                            if (i9 == length) {
                                iArr3 = new int[]{0};
                            } else {
                                int i10 = length - i9;
                                int[] iArr4 = new int[i10];
                                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                                iArr3 = iArr4;
                            }
                        }
                        if (i >= 0) {
                            int d = d05Var.d(1);
                            int length3 = iArr3.length;
                            int[] iArr5 = new int[length3 + i];
                            for (int i11 = 0; i11 < length3; i11++) {
                                iArr5[i11] = d05Var.f(iArr3[i11], d);
                            }
                            e05 e05Var3 = new e05(d05Var, iArr5);
                            if (d05Var.equals(e05Var2.a)) {
                                if (!e05Var2.d()) {
                                    e05 e05Var4 = d05Var.c;
                                    int c = d05Var.c(e05Var2.b(e05Var2.c()));
                                    while (e05Var3.c() >= e05Var2.c() && !e05Var3.d()) {
                                        int c2 = e05Var3.c() - e05Var2.c();
                                        int e = d05Var.e(e05Var3.b(e05Var3.c()), c);
                                        e05 g = e05Var2.g(c2, e);
                                        e05Var4 = e05Var4.a(d05Var.a(c2, e));
                                        e05Var3 = e05Var3.a(g);
                                    }
                                    int[] iArr6 = new e05[]{e05Var4, e05Var3}[1].b;
                                    int length4 = i - iArr6.length;
                                    for (int i12 = 0; i12 < length4; i12++) {
                                        iArr[length + i12] = 0;
                                    }
                                    System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
                                    return;
                                }
                                ji6.l("Divide by 0");
                                return;
                            }
                            ji6.l("GenericGFPolys do not have same GenericGF field");
                            return;
                        }
                        q78.d();
                        return;
                    }
                    q78.d();
                    return;
                }
                ji6.l("Block length exceeds field size");
                return;
            }
            ji6.l("No data bytes provided");
            return;
        }
        ji6.l("No error correction bytes");
    }

    public final byte[] m(l84 l84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(l84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(l84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(l84Var.c);
            dataOutputStream.writeLong(l84Var.d);
            dataOutputStream.write(l84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            wte.l(e);
            return null;
        }
    }

    @Override
    public final void r0(y79 y79Var) {
        nm.F2(y79Var);
        ((Runnable) this.c).run();
    }

    public final boolean s(CharSequence charSequence, int i, int i2, l14 l14Var) {
        byte b;
        if (l14Var.c == 0) {
            ud3 ud3Var = (ud3) this.c;
            mm7 b2 = l14Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            ud3Var.getClass();
            ThreadLocal threadLocal = ud3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ud3Var.a;
            String sb2 = sb.toString();
            int i3 = a48.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            l14Var.c = b;
        }
        if (l14Var.c != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = bicVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = n5cVar;
        ege[] egeVarArr = mVar.c0;
        ege egeVar = egeVarArr[0];
        if (egeVar != null) {
            egeVar.setVisibility(0);
            ege egeVar2 = egeVarArr[0];
            String str4 = mVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            } else {
                str3 = mVar.B0;
            }
            egeVar2.b(2131232288, str3, ki6.M0(2131746979, null), true);
            ege egeVar3 = egeVarArr[1];
            if (egeVar3 != null) {
                egeVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final boolean x(z47 z47Var, String str) {
        int i = z47Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, z47Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, z47Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void y(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        we8 we8Var = (we8) this.c;
        qkb qkbVar = we8Var.e;
        qkb.E1 = f;
        pkb pkbVar = qkbVar.D0;
        if (pkbVar != null) {
            pkbVar.setSpeed(f);
        }
        bf8 bf8Var = we8Var.x;
        int i = bf8.I3;
        bf8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void z(boolean z, float f) {
        hh8 hh8Var = (hh8) this.b;
        ul8 ul8Var = (ul8) this.c;
        ccf ccfVar = ul8Var.d;
        if (ccfVar != null) {
            long U = ccfVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            ul8Var.e = j;
            ul8Var.d.p0(j, !z);
            if (!z) {
                nm.r(hh8Var);
                nm.i3(hh8Var, 120L);
            }
        }
    }

    @Override
    public final void z0() {
        rk8 rk8Var = (rk8) this.c;
        rk8Var.j0.a.W();
        rk8Var.P0.setViewHidden(false);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void F(float f) {
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void N(h7e h7eVar) {
    }

    @Override
    public final void O(float f) {
    }

    @Override
    public final void T(long j) {
    }

    @Override
    public final void X(boolean z) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c0(float f) {
    }

    @Override
    public final void d(int i) {
    }

    @Override
    public final void f0(float f) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void k0(float f) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void s0(long j) {
    }

    @Override
    public final void w(p3d p3dVar) {
    }

    @Override
    public final void K(float f, int i) {
    }

    @Override
    public final void Y(float f, int i) {
    }

    @Override
    public final void d0(float f, int i) {
    }

    @Override
    public final void m0(int i, long j) {
    }

    @Override
    public final void r(long j, boolean z) {
    }

    public dy3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dy3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dy3(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                return;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
        }
    }

    public dy3(d05 d05Var) {
        this.a = (byte) 28;
        this.b = d05Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new e05(d05Var, new int[]{1}));
    }

    public dy3(byte[] bArr) {
        this.a = (byte) 16;
        this.b = bArr;
    }

    public dy3(ul8 ul8Var) {
        this.a = (byte) 25;
        this.c = ul8Var;
        this.b = new hh8(this, (byte) 15);
    }

    public dy3(fha fhaVar, dm5 dm5Var, ud3 ud3Var) {
        this.a = (byte) 2;
        this.b = fhaVar;
        this.c = ud3Var;
    }

    public dy3(byte b, boolean z) {
        this.a = b;
    }

    public dy3(hy3 hy3Var) {
        this.a = (byte) 0;
        this.c = hy3Var;
        this.b = new Rect();
    }
}
