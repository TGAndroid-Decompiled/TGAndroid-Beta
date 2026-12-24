package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Message;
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
public final class re implements n13, k2d, d1d, od1, tm0, f7b {
    public final byte a;
    public int b;
    public Object c;

    public re(int i, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new long[i];
                return;
            case 10:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    wo6.j("The max pool size must be > 0");
                    throw null;
                }
            case 15:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
        }
    }

    @Override
    public final fi7 B() {
        return null;
    }

    @Override
    public final void C(String str) {
        String c = m31.c(str);
        if (TextUtils.isEmpty(c)) {
            cn.g3(new hz6((byte) 16));
        } else {
            pq7.v1(this.b).d2().a(c, null, new k85((e) this.c, (byte) 1));
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final dl6 J(a77 a77Var) {
        dl6 J = ((tm0) this.c).J(a77Var);
        if (J == null) {
            return null;
        }
        return e4.o(J, new j05(this, (byte) 3));
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final g76 N(ViewGroup viewGroup) {
        g76 I = g76.I(viewGroup, null, new View(((va2) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = xo6.M0(2131745830, null);
        final int i = this.b;
        I.b(2131232346, M0, new Runnable(this) {
            public final re b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                re reVar = this.b;
                switch (b) {
                    case 0:
                        ((va2) reVar.c).r0(i2);
                        return;
                    default:
                        ((va2) reVar.c).w0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232123, xo6.M0(2131751521, null), new Runnable(this) {
            public final re b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                re reVar = this.b;
                switch (b) {
                    case 0:
                        ((va2) reVar.c).r0(i2);
                        return;
                    default:
                        ((va2) reVar.c).w0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean Y() {
        return true;
    }

    @Override
    public final dl6 Z(byte[] bArr) {
        return e4.o(((tm0) this.c).Z(bArr), new j05(this, (byte) 3));
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final Object a0() {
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
    public final boolean b() {
        return false;
    }

    public final void b0(int i, int i2, int i3) {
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
    public final void c(v0d v0dVar) {
        fx7 fx7Var = (fx7) this.c;
        fx7Var.e.execute(new ar7(fx7Var, v0dVar, (byte) 15));
    }

    public final void c0(long j) {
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
    public final boolean d() {
        return false;
    }

    public final void d0(long[] jArr) {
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
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    public final int e0(int i, int i2) {
        int q0 = q0();
        if (q0 >= 0 && q0 <= i && ((q0 * i2) << 2) <= ((aod) this.c).d - this.b) {
            return q0;
        }
        throw aod.a();
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void f0() {
        boolean z;
        int i = this.b;
        rj3 rj3Var = ((fx7) this.c).o;
        rj3Var.getClass();
        synchronized (rj3Var) {
            alf.q(ayc.l(rj3Var.f, i));
            boolean z2 = false;
            if (rj3Var.o != -1) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            ((qj3) rj3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 < rj3Var.f.size()) {
                    if (!((qj3) rj3Var.f.valueAt(i2)).b) {
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            rj3Var.g = z2;
            if (((qj3) rj3Var.f.get(rj3Var.o)).a.isEmpty()) {
                if (i == rj3Var.o) {
                    rj3Var.d();
                }
                if (z2) {
                    rj3Var.a.s();
                    return;
                }
            }
            if (i != rj3Var.o && ((qj3) rj3Var.f.get(i)).a.size() == 1) {
                rj3Var.e.f(new nj3(rj3Var, (byte) 1), true);
            }
        }
    }

    public final ff g0() {
        int i;
        Message message;
        ce ceVar = (ce) this.c;
        ContextThemeWrapper contextThemeWrapper = ceVar.a;
        ff ffVar = new ff(contextThemeWrapper, this.b);
        View view = ceVar.e;
        fe feVar = ffVar.f;
        if (view != null) {
            feVar.r = view;
        } else {
            CharSequence charSequence = ceVar.d;
            if (charSequence != null) {
                feVar.d = charSequence;
                TextView textView = feVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = ceVar.c;
            if (drawable != null) {
                feVar.n = drawable;
                ImageView imageView = feVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    feVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = ceVar.f;
        if (charSequence2 != null) {
            gm0 gm0Var = ceVar.g;
            feVar.getClass();
            if (gm0Var != null) {
                message = feVar.z.obtainMessage(-2, gm0Var);
            } else {
                message = null;
            }
            feVar.j = charSequence2;
            feVar.k = message;
        }
        if (ceVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ceVar.b.inflate(feVar.v, (ViewGroup) null);
            if (ceVar.l) {
                i = feVar.w;
            } else {
                i = feVar.x;
            }
            ListAdapter listAdapter = ceVar.i;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            feVar.s = listAdapter;
            feVar.t = ceVar.m;
            if (ceVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new be(ceVar, feVar));
            }
            if (ceVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            feVar.e = alertController$RecycleListView;
        }
        View view2 = ceVar.k;
        if (view2 != null) {
            feVar.f = view2;
            feVar.g = false;
        }
        ffVar.setCancelable(true);
        ffVar.setCanceledOnTouchOutside(true);
        ffVar.setOnCancelListener(null);
        ffVar.setOnDismissListener(null);
        rf7 rf7Var = ceVar.h;
        if (rf7Var != null) {
            ffVar.setOnKeyListener(rf7Var);
        }
        return ffVar;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public final defpackage.src h0(int r8, defpackage.kf9 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re.h0(int, kf9):src");
    }

    public final void i0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    public final float j0() {
        float intBitsToFloat = Float.intBitsToFloat(q0());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    public final void k0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = j0();
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final byte l0(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    public final int m0(Bitmap bitmap) {
        xyc xycVar = (xyc) this.c;
        if (xycVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            xycVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final long n0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        wo6.h(this.b, xyb.k(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override
    public final boolean o(int i) {
        return false;
    }

    public final boolean o0(int i) {
        if ((l0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        cn.g3(new cv(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final List p0(kf9 kf9Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (r0(32)) {
            return list2;
        }
        ye8 ye8Var = new ye8((byte[]) kf9Var.b);
        while (ye8Var.a() > 0) {
            int A = ye8Var.A();
            int A2 = ye8Var.b + ye8Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = ye8Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = ye8Var.y(3, StandardCharsets.UTF_8);
                    int A4 = ye8Var.A();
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
                    byte A5 = (byte) ye8Var.A();
                    ye8Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = ip2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    hx4 hx4Var = new hx4();
                    hx4Var.s = zt7.n(str);
                    hx4Var.d = y;
                    hx4Var.S = i;
                    hx4Var.v = list;
                    arrayList.add(new ix4(hx4Var));
                }
                list2 = arrayList;
            }
            ye8Var.N(A2);
        }
        return list2;
    }

    public final int q0() {
        int i = this.b;
        int i2 = i + 4;
        aod aodVar = (aod) this.c;
        if (i2 <= aodVar.d) {
            int i3 = aodVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw aod.a();
    }

    public final boolean r0(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    public final void s0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            i0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void t0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            i0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final String toString() {
        switch (this.a) {
            case 17:
                y06 y06Var = (y06) this.c;
                int i = y06Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = y06Var.b(i2);
                    String str = ayc.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ayc.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final int u0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (o0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long v0(xg3 xg3Var) {
        ye8 ye8Var = (ye8) this.c;
        int i = 0;
        xg3Var.h(ye8Var.a, 0, 1, false);
        int i2 = ye8Var.a[0] & 255;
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
        xg3Var.h(ye8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (ye8Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    @Override
    public final String w0() {
        return null;
    }

    public final void x0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                w5c.h("Already in the pool!");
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
    public final boolean y() {
        return true;
    }

    public final byte[] y0(int i, int i2) {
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
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void K0(bw7 bw7Var) {
    }

    @Override
    public final void O(xpa xpaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void k(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void w(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void g(int i, int i2) {
    }

    @Override
    public final void i(long j, boolean z) {
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    public re(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public re(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public re(vx2 vx2Var, int i) {
        this.a = (byte) 20;
        zkf.h(vx2Var);
        this.c = vx2Var;
        this.b = i;
    }

    public re(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new ye8(8);
                return;
            case 18:
                this.c = new Object();
                return;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                return;
        }
    }

    public re(int[] iArr, int i) {
        this.a = (byte) 17;
        this.b = i;
        y06 y06Var = y06.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            y06Var = new y06(copyOf, copyOf.length);
        }
        this.c = y06Var;
    }

    @Override
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    public re(byte b, boolean z) {
        this.a = b;
    }

    public re(aod aodVar) {
        this.a = (byte) 19;
        this.c = aodVar;
        this.b = 20;
    }

    public re(Context context) {
        this.a = (byte) 0;
        int e = ff.e(context, 0);
        this.c = new ce(new ContextThemeWrapper(context, ff.e(context, e)));
        this.b = e;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
