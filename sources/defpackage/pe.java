package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pe implements ResultCallback, xw2, znf, smf, mb1, ol0, zqa {
    public final byte a;
    public int b;
    public Object c;

    public pe(int i, byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.c = new long[i];
                return;
            case 12:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    qf6.j("The max pool size must be > 0");
                    throw null;
                }
            case 17:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    public final void A(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = w();
        }
    }

    public final byte B(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    @Override
    public final void C(String str) {
        String c = j4h.c(str);
        if (TextUtils.isEmpty(c)) {
            pm.h3(new uj6((byte) 19));
        } else {
            gg7.w1(this.b).e2().A(c, null, new m15((e) this.c, (byte) 1));
        }
    }

    public final int D(Bitmap bitmap) {
        lkf lkfVar = (lkf) this.c;
        if (lkfVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            lkfVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean D0() {
        return false;
    }

    public final long G(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        qf6.h(this.b, loa.n(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public final boolean H(int i) {
        if ((B(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final ib6 J(ex6 ex6Var) {
        ib6 J = ((ol0) this.c).J(ex6Var);
        if (J == null) {
            return null;
        }
        return g4.p(J, new ot4(this, (byte) 4));
    }

    @Override
    public final ib6 K(byte[] bArr) {
        return g4.p(((ol0) this.c).K(bArr), new ot4(this, (byte) 4));
    }

    public final List M(r29 r29Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (O(32)) {
            return list2;
        }
        h48 h48Var = new h48((byte[]) r29Var.b);
        while (h48Var.a() > 0) {
            int A = h48Var.A();
            int A2 = h48Var.b + h48Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = h48Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = h48Var.y(3, StandardCharsets.UTF_8);
                    int A4 = h48Var.A();
                    if ((A4 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) h48Var.A();
                    h48Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = zk2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    pq4 pq4Var = new pq4();
                    pq4Var.s = rj7.n(str);
                    pq4Var.d = y;
                    pq4Var.S = i;
                    pq4Var.v = list;
                    arrayList.add(new qq4(pq4Var));
                }
                list2 = arrayList;
            }
            h48Var.N(A2);
        }
        return list2;
    }

    public final int N() {
        int i = this.b;
        int i2 = i + 4;
        d9g d9gVar = (d9g) this.c;
        if (i2 <= d9gVar.d) {
            int i3 = d9gVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw d9g.a();
    }

    public final boolean O(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final String O0() {
        return null;
    }

    public final void P(long j, View view, f9b f9bVar) {
        int i = zhf.w0;
        this.b = i;
        this.c = view;
        gg7 w1 = gg7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(this.b).n1(j);
        ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new ds2(this, j, view, f9bVar, w1, (byte) 3));
    }

    public final void R(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            u(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void S(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            u(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int U(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (H(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long V(ec3 ec3Var) {
        h48 h48Var = (h48) this.c;
        int i = 0;
        ec3Var.f(h48Var.a, 0, 1, false);
        int i2 = h48Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        ec3Var.f(h48Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (h48Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    @Override
    public final String V0(boolean z) {
        return null;
    }

    @Override
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    public final void W(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                une.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] X(int i, int i2) {
        int i3 = i2 - i;
        if (i3 >= 0 && i >= 0 && this.b >= i2) {
            byte[] bArr = new byte[i3];
            if (i3 != 0) {
                System.arraycopy(((ByteBuffer) this.c).array(), i, bArr, 0, i3);
            }
            return bArr;
        }
        throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.b)));
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    public final Object c() {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.b--;
        return obj;
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final void d(kmf kmfVar) {
        xm7 xm7Var = (xm7) this.c;
        xm7Var.e.execute(new zf7(xm7Var, kmfVar, (byte) 17));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return null;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        wx5 I = wx5.I(viewGroup, null, new View(((i72) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = rf6.M0(2131745800, null);
        final int i = this.b;
        I.b(2131232346, M0, new Runnable(this) {
            public final pe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                pe peVar = this.b;
                switch (b) {
                    case 0:
                        ((i72) peVar.c).r0(i2);
                        return;
                    default:
                        ((i72) peVar.c).v0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232123, rf6.M0(2131751521, null), new Runnable(this) {
            public final pe b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                pe peVar = this.b;
                switch (b) {
                    case 0:
                        ((i72) peVar.c).r0(i2);
                        return;
                    default:
                        ((i72) peVar.c).v0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean h0() {
        return true;
    }

    public final void i(int i, int i2, int i3) {
        if (i3 != 0 && i < i2) {
            int i4 = this.b;
            if (i4 >= 3) {
                int[] iArr = (int[]) this.c;
                if (iArr[i4 - 1] == i3 && iArr[i4 - 2] == i) {
                    iArr[i4 - 2] = i2;
                    return;
                }
            }
            int i5 = i4 + 3;
            int[] iArr2 = (int[]) this.c;
            if (i5 > iArr2.length) {
                iArr2 = Arrays.copyOf(iArr2, iArr2.length << 1);
                this.c = iArr2;
            }
            int i6 = this.b;
            int i7 = i6 + 1;
            this.b = i7;
            iArr2[i6] = i;
            int i8 = i6 + 2;
            this.b = i8;
            iArr2[i7] = i2;
            this.b = i6 + 3;
            iArr2[i8] = i3;
        }
    }

    @Override
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m(long j) {
        int i = this.b;
        long[] jArr = (long[]) this.c;
        if (i == jArr.length) {
            jArr = Arrays.copyOf(jArr, i << 1);
            this.c = jArr;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        jArr[i2] = j;
    }

    @Override
    public final toc n() {
        return null;
    }

    public final void o(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    @Override
    public final void onComplete(Object obj) {
        ws7.f(this.b).d(new p11(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(jxb jxbVar) {
        Toast.makeText(((ri1) this.c).getContext(), jxbVar.text, 0).show();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pm.h3(new nu(this, this.b, i, (byte) 9));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean p1() {
        return false;
    }

    public final int q(int i, int i2) {
        int N = N();
        if (N >= 0 && N <= i && ((N * i2) << 2) <= ((d9g) this.c).d - this.b) {
            return N;
        }
        throw d9g.a();
    }

    @Override
    public final boolean r() {
        return false;
    }

    public final cf s() {
        int i;
        Message message;
        ae aeVar = (ae) this.c;
        ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) aeVar.c;
        cf cfVar = new cf(contextThemeWrapper, this.b);
        View view = (View) aeVar.h;
        de deVar = cfVar.f;
        if (view != null) {
            deVar.r = view;
        } else {
            CharSequence charSequence = (CharSequence) aeVar.f;
            if (charSequence != null) {
                deVar.d = charSequence;
                TextView textView = deVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = aeVar.e;
            if (drawable != null) {
                deVar.n = drawable;
                ImageView imageView = deVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    deVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = (CharSequence) aeVar.g;
        if (charSequence2 != null) {
            dl0 dl0Var = (dl0) aeVar.j;
            deVar.getClass();
            if (dl0Var != null) {
                message = deVar.z.obtainMessage(-2, dl0Var);
            } else {
                message = null;
            }
            deVar.j = charSequence2;
            deVar.k = message;
        }
        if (((ListAdapter) aeVar.l) != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ((LayoutInflater) aeVar.d).inflate(deVar.v, (ViewGroup) null);
            if (aeVar.b) {
                i = deVar.w;
            } else {
                i = deVar.x;
            }
            ListAdapter listAdapter = (ListAdapter) aeVar.l;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            deVar.s = listAdapter;
            deVar.t = aeVar.a;
            if (((DialogInterface.OnClickListener) aeVar.m) != null) {
                alertController$RecycleListView.setOnItemClickListener(new zd(aeVar, deVar));
            }
            if (aeVar.b) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            deVar.e = alertController$RecycleListView;
        }
        View view2 = (View) aeVar.i;
        if (view2 != null) {
            deVar.f = view2;
            deVar.g = false;
        }
        cfVar.setCancelable(true);
        cfVar.setCanceledOnTouchOutside(true);
        cfVar.setOnCancelListener(null);
        cfVar.setOnDismissListener(null);
        q57 q57Var = (q57) aeVar.k;
        if (q57Var != null) {
            cfVar.setOnKeyListener(q57Var);
        }
        return cfVar;
    }

    public final defpackage.ndf t(int r8, defpackage.r29 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe.t(int, r29):ndf");
    }

    public final String toString() {
        switch (this.a) {
            case 20:
                sr5 sr5Var = (sr5) this.c;
                int i = sr5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = sr5Var.b(i2);
                    String str = pjf.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = pjf.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final void v1() {
        boolean z;
        int i = this.b;
        xe3 xe3Var = ((xm7) this.c).o;
        xe3Var.getClass();
        synchronized (xe3Var) {
            a7i.q(pjf.l(xe3Var.f, i));
            boolean z2 = false;
            if (xe3Var.o != -1) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            ((we3) xe3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 < xe3Var.f.size()) {
                    if (!((we3) xe3Var.f.valueAt(i2)).b) {
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            xe3Var.g = z2;
            if (((we3) xe3Var.f.get(xe3Var.o)).a.isEmpty()) {
                if (i == xe3Var.o) {
                    xe3Var.d();
                }
                if (z2) {
                    xe3Var.a.q();
                    return;
                }
            }
            if (i != xe3Var.o && ((we3) xe3Var.f.get(i)).a.size() == 1) {
                xe3Var.e.f(new te3(xe3Var, (byte) 1), true);
            }
        }
    }

    public final float w() {
        float intBitsToFloat = Float.intBitsToFloat(N());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    public final void x(eg4 eg4Var, final String str, final long j, final long j2, final boolean z) {
        ((sq5) this.c).u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = eg4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        eg4Var.S = elapsedRealtime;
        final int i = this.b;
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                ws7.f(i).k(ws7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }

    @Override
    public final z77 y0() {
        return null;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void onError(bof bofVar, Exception exc) {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void C0(TLRPC.Document document) {
    }

    @Override
    public final void D1(sl7 sl7Var) {
    }

    @Override
    public final void E(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void L(TLRPC.Document document) {
    }

    @Override
    public final void T0(TLRPC.Document document) {
    }

    @Override
    public final void W1(String str) {
    }

    @Override
    public final void b1(TLRPC.Document document) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void k(float f) {
    }

    @Override
    public final void k1(bba bbaVar) {
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override
    public final void onSeekFinished(cl clVar) {
    }

    @Override
    public final void onSeekStarted(cl clVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void J0(rzc rzcVar, String str) {
    }

    @Override
    public final void g(int i, int i2) {
    }

    @Override
    public final void h(long j, boolean z) {
    }

    @Override
    public final void o1(Object obj, Object obj2) {
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
    }

    public pe(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public pe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public pe(gt2 gt2Var, int i) {
        this.a = (byte) 23;
        z6i.h(gt2Var);
        this.c = gt2Var;
        this.b = i;
    }

    public pe(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.c = new h48(8);
                return;
            case 19:
                ConnectionsManager.generateClassGuid();
                return;
            case 21:
                this.c = new Object();
                return;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                return;
        }
    }

    public pe(int[] iArr, int i) {
        this.a = (byte) 20;
        this.b = i;
        sr5 sr5Var = sr5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            sr5Var = new sr5(copyOf, copyOf.length);
        }
        this.c = sr5Var;
    }

    public pe(byte b, boolean z) {
        this.a = b;
    }

    public pe(d9g d9gVar) {
        this.a = (byte) 22;
        this.c = d9gVar;
        this.b = 20;
    }

    @Override
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    public pe(Context context) {
        this.a = (byte) 0;
        int e = cf.e(context, 0);
        this.c = new ae(new ContextThemeWrapper(context, cf.e(context, e)));
        this.b = e;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
