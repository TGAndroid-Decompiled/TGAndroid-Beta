package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ne implements my2, wff, pef, bc1, ul0, rxa {
    public final byte a;
    public int b;
    public Object c;

    public ne(int i, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.c = new long[i];
                return;
            case 11:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    ej6.j("The max pool size must be > 0");
                    throw null;
                }
            case 16:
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

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final void D(String str) {
        String c = f21.c(str);
        if (TextUtils.isEmpty(c)) {
            nm.h3(new ln6((byte) 19));
        } else {
            mk7.w1(this.b).e2().a(c, null, new e45((e) this.c, (byte) 1));
        }
    }

    @Override
    public final we6 D0(byte[] bArr) {
        return e4.o(((ul0) this.c).D0(bArr), new ew4(this, (byte) 3));
    }

    public final byte E(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    public final int F(Bitmap bitmap) {
        hcf hcfVar = (hcf) this.c;
        if (hcfVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            hcfVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    public final long H(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        ej6.h(this.b, mob.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override
    public final void I0() {
        boolean z;
        int i = this.b;
        og3 og3Var = ((cr7) this.c).o;
        og3Var.getClass();
        synchronized (og3Var) {
            wyh.q(lbf.l(og3Var.f, i));
            boolean z2 = false;
            if (og3Var.o != -1) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            ((ng3) og3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 < og3Var.f.size()) {
                    if (!((ng3) og3Var.f.valueAt(i2)).b) {
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            og3Var.g = z2;
            if (((ng3) og3Var.f.get(og3Var.o)).a.isEmpty()) {
                if (i == og3Var.o) {
                    og3Var.d();
                }
                if (z2) {
                    og3Var.a.s();
                    return;
                }
            }
            if (i != og3Var.o && ((ng3) og3Var.f.get(i)).a.size() == 1) {
                og3Var.e.f(new kg3(og3Var, (byte) 1), true);
            }
        }
    }

    public final boolean J(int i) {
        if ((E(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    public final List K(a89 a89Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (N(32)) {
            return list2;
        }
        r88 r88Var = new r88((byte[]) a89Var.b);
        while (r88Var.a() > 0) {
            int A = r88Var.A();
            int A2 = r88Var.b + r88Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = r88Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = r88Var.y(3, StandardCharsets.UTF_8);
                    int A4 = r88Var.A();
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
                    byte A5 = (byte) r88Var.A();
                    r88Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = mm2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    dt4 dt4Var = new dt4();
                    dt4Var.s = xn7.n(str);
                    dt4Var.d = y;
                    dt4Var.S = i;
                    dt4Var.v = list;
                    arrayList.add(new et4(dt4Var));
                }
                list2 = arrayList;
            }
            r88Var.N(A2);
        }
        return list2;
    }

    public final int L() {
        int i = this.b;
        int i2 = i + 4;
        l1g l1gVar = (l1g) this.c;
        if (i2 <= l1gVar.d) {
            int i3 = l1gVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw l1g.a();
    }

    public final boolean N(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    public final void O(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            u(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void P(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            u(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int Q(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (J(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long R(td3 td3Var) {
        r88 r88Var = (r88) this.c;
        int i = 0;
        td3Var.i(r88Var.a, 0, 1, false);
        int i2 = r88Var.a[0] & 255;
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
        td3Var.i(r88Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (r88Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void S(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                rfe.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    @Override
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    public final byte[] V(int i, int i2) {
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
    public final we6 Z(c17 c17Var) {
        we6 Z = ((ul0) this.c).Z(c17Var);
        if (Z == null) {
            return null;
        }
        return e4.o(Z, new ew4(this, (byte) 3));
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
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
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) this.c;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    public final void j(int i, int i2, int i3) {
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
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    public final void l(long j) {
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
    public final h16 l1(ViewGroup viewGroup) {
        h16 I = h16.I(viewGroup, null, new View(((p82) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = fj6.M0(2131745800, null);
        final int i = this.b;
        I.b(2131232346, M0, new Runnable(this) {
            public final ne b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                ne neVar = this.b;
                switch (b) {
                    case 0:
                        ((p82) neVar.c).s0(i2);
                        return;
                    default:
                        ((p82) neVar.c).w0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232123, fj6.M0(2131751521, null), new Runnable(this) {
            public final ne b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                ne neVar = this.b;
                switch (b) {
                    case 0:
                        ((p82) neVar.c).s0(i2);
                        return;
                    default:
                        ((p82) neVar.c).w0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m0() {
        return true;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    public final void n(long[] jArr) {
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
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        nm.h3(new mu(this, this.b, i, (byte) 9));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final int p(int i, int i2) {
        int L = L();
        if (L >= 0 && L <= i && ((L * i2) << 2) <= ((l1g) this.c).d - this.b) {
            return L;
        }
        throw l1g.a();
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final String q0() {
        return null;
    }

    public final af r() {
        int i;
        Message message;
        yd ydVar = (yd) this.c;
        ContextThemeWrapper contextThemeWrapper = ydVar.a;
        af afVar = new af(contextThemeWrapper, this.b);
        View view = ydVar.e;
        be beVar = afVar.f;
        if (view != null) {
            beVar.r = view;
        } else {
            CharSequence charSequence = ydVar.d;
            if (charSequence != null) {
                beVar.d = charSequence;
                TextView textView = beVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = ydVar.c;
            if (drawable != null) {
                beVar.n = drawable;
                ImageView imageView = beVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    beVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = ydVar.f;
        if (charSequence2 != null) {
            jl0 jl0Var = ydVar.g;
            beVar.getClass();
            if (jl0Var != null) {
                message = beVar.z.obtainMessage(-2, jl0Var);
            } else {
                message = null;
            }
            beVar.j = charSequence2;
            beVar.k = message;
        }
        if (ydVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ydVar.b.inflate(beVar.v, (ViewGroup) null);
            if (ydVar.l) {
                i = beVar.w;
            } else {
                i = beVar.x;
            }
            ListAdapter listAdapter = ydVar.i;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            beVar.s = listAdapter;
            beVar.t = ydVar.m;
            if (ydVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new xd(ydVar, beVar));
            }
            if (ydVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            beVar.e = alertController$RecycleListView;
        }
        View view2 = ydVar.k;
        if (view2 != null) {
            beVar.f = view2;
            beVar.g = false;
        }
        afVar.setCancelable(true);
        afVar.setCanceledOnTouchOutside(true);
        afVar.setOnCancelListener(null);
        afVar.setOnDismissListener(null);
        q97 q97Var = ydVar.h;
        if (q97Var != null) {
            afVar.setOnKeyListener(q97Var);
        }
        return afVar;
    }

    @Override
    public final boolean s() {
        return false;
    }

    public final defpackage.h5f t(int r8, defpackage.a89 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne.t(int, a89):h5f");
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                cv5 cv5Var = (cv5) this.c;
                int i = cv5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = cv5Var.b(i2);
                    String str = lbf.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = lbf.a;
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

    public final float w() {
        float intBitsToFloat = Float.intBitsToFloat(L());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    public final void z(ii4 ii4Var, final String str, final long j, final long j2, final boolean z) {
        ((zt5) this.c).u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = ii4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        ii4Var.S = elapsedRealtime;
        final int i = this.b;
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                ex7.f(i).k(ex7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void U1() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void N0(yp7 yp7Var) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void f0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void k(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void q1(hha hhaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void f(int i, int i2) {
    }

    @Override
    public final void h(long j, boolean z) {
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void onError(yff yffVar, Exception exc) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(oac oacVar, boolean z) {
    }

    public ne(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public ne(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ne(wu2 wu2Var, int i) {
        this.a = (byte) 21;
        ryh.h(wu2Var);
        this.c = wu2Var;
        this.b = i;
    }

    public ne(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.c = new r88(8);
                return;
            case 19:
                this.c = new Object();
                return;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                return;
        }
    }

    public ne(int[] iArr, int i) {
        this.a = (byte) 18;
        this.b = i;
        cv5 cv5Var = cv5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            cv5Var = new cv5(copyOf, copyOf.length);
        }
        this.c = cv5Var;
    }

    public ne(byte b, boolean z) {
        this.a = b;
    }

    public ne(l1g l1gVar) {
        this.a = (byte) 20;
        this.c = l1gVar;
        this.b = 20;
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    public ne(Context context) {
        this.a = (byte) 0;
        int e = af.e(context, 0);
        this.c = new yd(new ContextThemeWrapper(context, af.e(context, e)));
        this.b = e;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
