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
public final class ey3 implements tg9, co5, d79, fr4, lk9, mw5, e79, fd8, kqe, s99 {
    public final byte a;
    public Object b;
    public Object c;

    public ey3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        v24 v24Var = new v24(editText);
        this.c = v24Var;
        editText.addTextChangedListener(v24Var);
        if (h14.b == null) {
            synchronized (h14.a) {
                if (h14.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        h14.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, h14.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    h14.b = factory;
                }
            }
        }
        editText.setEditableFactory(h14.b);
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        r6f[] r6fVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (r6fVarArr = (r6f[]) editable.getSpans(selectionStart, selectionEnd, r6f.class)) != null && r6fVarArr.length > 0) {
                for (r6f r6fVar : r6fVarArr) {
                    int spanStart = editable.getSpanStart(r6fVar);
                    int spanEnd = editable.getSpanEnd(r6fVar);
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

    public static ey3 o(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        ey3 ey3Var = new ey3((byte) 18, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return ey3Var;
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
                ey3Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(p2, 0, 8);
                serializedData4.writeBytes(p, 8, 16);
                serializedData4.writeBytes(p2, 24, 8);
                ey3Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return ey3Var;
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
            ey3Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            ey3Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return ey3Var;
        }
        ey3Var.c = null;
        ey3Var.b = null;
        return ey3Var;
    }

    public static boolean q(defpackage.i14 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey3.q(i14, android.text.Editable, int, int, boolean):boolean");
    }

    public final void A(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void B() {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            jshVar.V(jshVar.R(), 1);
            ((k85) this.c).c.remove(sj2Var);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override
    public final void C() {
        ((zj8) this.b).run();
    }

    @Override
    public final void D() {
        ub ubVar = ((jm8) this.c).B0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    public final void E(int i) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeInt(i);
            jshVar.V(R, 11);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override
    public final void G() {
        jm8 jm8Var = (jm8) this.c;
        if (jm8Var.O0) {
            jm8Var.O0 = false;
            return;
        }
        jm8Var.X0.b(1);
        jm8Var.s((o21) o21.a.get(0));
    }

    public final void I(double d) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeDouble(d);
            jshVar.V(R, 5);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void J(int i) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeInt(i);
            jshVar.V(R, 9);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override
    public final void M(String str) {
        ((ubf) this.b).a(str);
    }

    @Override
    public final void N0() {
        jm8 jm8Var = (jm8) this.c;
        if (jm8Var.w0 != null) {
            jm8Var.n0(null, true);
        }
        jm8Var.P0.setViewHidden(true);
    }

    @Override
    public final boolean T() {
        boolean z;
        jm8 jm8Var = (jm8) this.c;
        if (jm8Var.w0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jm8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final v88 a(yn5 yn5Var, un5 un5Var) {
        ((d5i) this.b).getClass();
        return new kf4(new bo5(yn5Var, un5Var), (List) this.c, (byte) 1);
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final v88 c() {
        return new kf4(((d5i) this.b).c(), (List) this.c, (byte) 1);
    }

    @Override
    public final boolean mo5e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        iy3 iy3Var = (iy3) this.c;
        if (iy3Var.getParentActivity() != null && (view instanceof sj5)) {
            ((ImageView) view.getTag(2131296587)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(iy3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131751521, null)}, new dy3(this, i, (byte) 0));
                iy3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    @Override
    public final java.lang.Object f(defpackage.gr4 r8, defpackage.wy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey3.f(gr4, wy2):java.lang.Object");
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 6:
                Context context = (Context) ((zd3) this.b).b;
                jz2 jz2Var = (jz2) ((zd3) this.c).b;
                context.getClass();
                jz2Var.getClass();
                return do4.a(ll2.d, new xa8(new kz2((byte) 1), (byte) 13), pih.a(jz2Var), new co4(context, (byte) 0));
            default:
                return new pn7((Context) ((t9) this.b).a, (cl2) ((x33) this.c).mo6get());
        }
    }

    @Override
    public final lw5 h(ey3 ey3Var) {
        int i;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) ey3Var.b;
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
        return new ht6(ey3Var, (ArrayList) this.b, arrayList);
    }

    public final void k(int[] iArr, int i) {
        int i2;
        e05 e05Var = (e05) this.b;
        if (i > 0) {
            int length = iArr.length - i;
            if (length > 0) {
                int length2 = iArr.length;
                short s = e05Var.e;
                short s2 = e05Var.e;
                if (length2 < s) {
                    for (int i3 = 0; i3 < length; i3++) {
                        int i4 = iArr[i3];
                        if (i4 < 0 || i4 >= s2) {
                            dn7.i(iArr[i3], "Invalid data value: ");
                            return;
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i >= arrayList.size()) {
                        f05 f05Var = (f05) h50.g(1, arrayList);
                        int i5 = (e05Var.g ? 1 : 0) % (s2 - 1);
                        for (int size = arrayList.size(); size <= i; size++) {
                            int i6 = (size - 1) + i5;
                            int[] iArr2 = e05Var.a;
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
                            f05Var = f05Var.f(new f05(e05Var, new int[]{1, i2}));
                            arrayList.add(f05Var);
                        }
                    }
                    f05 f05Var2 = (f05) arrayList.get(i);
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
                            int d = e05Var.d(1);
                            int length3 = iArr3.length;
                            int[] iArr5 = new int[length3 + i];
                            for (int i11 = 0; i11 < length3; i11++) {
                                iArr5[i11] = e05Var.f(iArr3[i11], d);
                            }
                            f05 f05Var3 = new f05(e05Var, iArr5);
                            if (e05Var.equals(f05Var2.a)) {
                                if (!f05Var2.d()) {
                                    f05 f05Var4 = e05Var.c;
                                    int c = e05Var.c(f05Var2.b(f05Var2.c()));
                                    while (f05Var3.c() >= f05Var2.c() && !f05Var3.d()) {
                                        int c2 = f05Var3.c() - f05Var2.c();
                                        int e = e05Var.e(f05Var3.b(f05Var3.c()), c);
                                        f05 g = f05Var2.g(c2, e);
                                        f05Var4 = f05Var4.a(e05Var.a(c2, e));
                                        f05Var3 = f05Var3.a(g);
                                    }
                                    int[] iArr6 = new f05[]{f05Var4, f05Var3}[1].b;
                                    int length4 = i - iArr6.length;
                                    for (int i12 = 0; i12 < length4; i12++) {
                                        iArr[length + i12] = 0;
                                    }
                                    System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
                                    return;
                                }
                                ej6.j("Divide by 0");
                                return;
                            }
                            ej6.j("GenericGFPolys do not have same GenericGF field");
                            return;
                        }
                        s98.d();
                        return;
                    }
                    s98.d();
                    return;
                }
                ej6.j("Block length exceeds field size");
                return;
            }
            ej6.j("No data bytes provided");
            return;
        }
        ej6.j("No error correction bytes");
    }

    public final byte[] m(m84 m84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(m84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(m84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(m84Var.c);
            dataOutputStream.writeLong(m84Var.d);
            dataOutputStream.write(m84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            cze.i(e);
            return null;
        }
    }

    @Override
    public final void q0() {
        jm8 jm8Var = (jm8) this.c;
        jm8Var.j0.a.Z();
        jm8Var.P0.setViewHidden(false);
    }

    public final boolean s(CharSequence charSequence, int i, int i2, m14 m14Var) {
        byte b;
        if (m14Var.c == 0) {
            vd3 vd3Var = (vd3) this.c;
            rn7 b2 = m14Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            vd3Var.getClass();
            ThreadLocal threadLocal = vd3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = vd3Var.a;
            String sb2 = sb.toString();
            int i3 = t58.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            m14Var.c = b;
        }
        if (m14Var.c != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void t0(t99 t99Var) {
        nm.F2(t99Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = tkcVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = e8cVar;
        aje[] ajeVarArr = mVar.c0;
        aje ajeVar = ajeVarArr[0];
        if (ajeVar != null) {
            ajeVar.setVisibility(0);
            aje ajeVar2 = ajeVarArr[0];
            String str4 = mVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            } else {
                str3 = mVar.B0;
            }
            ajeVar2.b(2131232288, str3, fj6.M0(2131746946, null), true);
            aje ajeVar3 = ajeVarArr[1];
            if (ajeVar3 != null) {
                ajeVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final boolean x(h67 h67Var, String str) {
        int i = h67Var.b;
        Context context = (Context) this.b;
        if (i < 0) {
            if (context.getPackageManager().checkPermission(str, h67Var.a) == 0) {
                return true;
            }
            return false;
        } else if (context.checkPermission(str, i, h67Var.c) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void y(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        og8 og8Var = (og8) this.c;
        lmb lmbVar = og8Var.e;
        lmb.E1 = f;
        kmb kmbVar = lmbVar.D0;
        if (kmbVar != null) {
            kmbVar.setSpeed(f);
        }
        tg8 tg8Var = og8Var.x;
        int i = tg8.I3;
        tg8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    @Override
    public final void z(boolean z, float f) {
        zh8 zh8Var = (zh8) this.b;
        mn8 mn8Var = (mn8) this.c;
        yff yffVar = mn8Var.d;
        if (yffVar != null) {
            long U = yffVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            mn8Var.e = j;
            mn8Var.d.p0(j, !z);
            if (!z) {
                nm.r(zh8Var);
                nm.i3(zh8Var, 120L);
            }
        }
    }

    @Override
    public final void g0() {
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
    public final void N(eae eaeVar) {
    }

    @Override
    public final void O(float f) {
    }

    @Override
    public final void S(long j) {
    }

    @Override
    public final void W(boolean z) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void d(int i) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void j0(float f) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void r0(long j) {
    }

    @Override
    public final void w(j6d j6dVar) {
    }

    @Override
    public final void K(float f, int i) {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void d0(float f, int i) {
    }

    @Override
    public final void l0(int i, long j) {
    }

    @Override
    public final void r(long j, boolean z) {
    }

    public ey3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ey3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ey3(byte b) {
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

    public ey3(e05 e05Var) {
        this.a = (byte) 28;
        this.b = e05Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new f05(e05Var, new int[]{1}));
    }

    public ey3(byte[] bArr) {
        this.a = (byte) 16;
        this.b = bArr;
    }

    public ey3(mn8 mn8Var) {
        this.a = (byte) 25;
        this.c = mn8Var;
        this.b = new zh8(this, (byte) 17);
    }

    public ey3(zia ziaVar, fm5 fm5Var, vd3 vd3Var) {
        this.a = (byte) 2;
        this.b = ziaVar;
        this.c = vd3Var;
    }

    public ey3(byte b, boolean z) {
        this.a = b;
    }

    public ey3(iy3 iy3Var) {
        this.a = (byte) 0;
        this.c = iy3Var;
        this.b = new Rect();
    }
}
