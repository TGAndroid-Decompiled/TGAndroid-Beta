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
public final class qd implements dz2, atc, vb1, hl0, lza {
    public final byte a;
    public int b;
    public Object c;

    public qd(int i, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.c = new long[i];
                return;
            case 10:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    vi6.i("The max pool size must be > 0");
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
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String D0() {
        return null;
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final cf6 F(x07 x07Var) {
        cf6 F = ((hl0) this.c).F(x07Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new jv4(this, (byte) 3));
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final g16 I(ViewGroup viewGroup) {
        g16 I = g16.I(viewGroup, null, new View(((q82) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = wi6.M0(2131745861, null);
        final int i = this.b;
        I.b(2131232345, M0, new Runnable(this) {
            public final qd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                qd qdVar = this.b;
                switch (b) {
                    case 0:
                        ((q82) qdVar.c).s0(i2);
                        return;
                    default:
                        ((q82) qdVar.c).w0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232122, wi6.M0(2131751554, null), new Runnable(this) {
            public final qd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                qd qdVar = this.b;
                switch (b) {
                    case 0:
                        ((q82) qdVar.c).s0(i2);
                        return;
                    default:
                        ((q82) qdVar.c).w0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final cf6 O(byte[] bArr) {
        return e4.o(((hl0) this.c).O(bArr), new jv4(this, (byte) 3));
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean U() {
        return true;
    }

    public final Object V() {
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

    public final void W(int i, int i2, int i3) {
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

    public final void X(long j) {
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

    public final void Y(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    public final int Z(int i, int i2) {
        int k0 = k0();
        if (k0 >= 0 && k0 <= i && ((k0 * i2) << 2) <= ((led) this.c).d - this.b) {
            return k0;
        }
        throw led.a();
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final ee a0() {
        int i;
        Message message;
        bd bdVar = (bd) this.c;
        ContextThemeWrapper contextThemeWrapper = bdVar.a;
        ee eeVar = new ee(contextThemeWrapper, this.b);
        View view = bdVar.e;
        ed edVar = eeVar.f;
        if (view != null) {
            edVar.r = view;
        } else {
            CharSequence charSequence = bdVar.d;
            if (charSequence != null) {
                edVar.d = charSequence;
                TextView textView = edVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = bdVar.c;
            if (drawable != null) {
                edVar.n = drawable;
                ImageView imageView = edVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    edVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = bdVar.f;
        if (charSequence2 != null) {
            uk0 uk0Var = bdVar.g;
            edVar.getClass();
            if (uk0Var != null) {
                message = edVar.z.obtainMessage(-2, uk0Var);
            } else {
                message = null;
            }
            edVar.j = charSequence2;
            edVar.k = message;
        }
        if (bdVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) bdVar.b.inflate(edVar.v, (ViewGroup) null);
            if (bdVar.l) {
                i = edVar.w;
            } else {
                i = edVar.x;
            }
            ListAdapter listAdapter = bdVar.i;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            edVar.s = listAdapter;
            edVar.t = bdVar.m;
            if (bdVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new ad(bdVar, edVar));
            }
            if (bdVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            edVar.e = alertController$RecycleListView;
        }
        View view2 = bdVar.k;
        if (view2 != null) {
            edVar.f = view2;
            edVar.g = false;
        }
        eeVar.setCancelable(true);
        eeVar.setCanceledOnTouchOutside(true);
        eeVar.setOnCancelListener(null);
        eeVar.setOnDismissListener(null);
        q97 q97Var = bdVar.h;
        if (q97Var != null) {
            eeVar.setOnKeyListener(q97Var);
        }
        return eeVar;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final defpackage.mjc b0(int r8, defpackage.u89 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.b0(int, u89):mjc");
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final void c0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final float d0() {
        float intBitsToFloat = Float.intBitsToFloat(k0());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final void e0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = d0();
        }
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final byte f0(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final int g0(Bitmap bitmap) {
        pqc pqcVar = (pqc) this.c;
        if (pqcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            pqcVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean h() {
        return true;
    }

    public final long h0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        vi6.g(this.b, nu9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public final boolean i0(int i) {
        if ((f0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j() {
        return false;
    }

    public final List j0(u89 u89Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        m88 m88Var = new m88(u89Var.b);
        while (m88Var.a() > 0) {
            int A = m88Var.A();
            int A2 = m88Var.b + m88Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = m88Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = m88Var.y(3, StandardCharsets.UTF_8);
                    int A4 = m88Var.A();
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
                    byte A5 = (byte) m88Var.A();
                    m88Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = bn2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    hs4 hs4Var = new hs4();
                    hs4Var.s = yn7.n(str);
                    hs4Var.d = y;
                    hs4Var.S = i;
                    hs4Var.v = list;
                    arrayList.add(new is4(hs4Var));
                }
                list2 = arrayList;
            }
            m88Var.N(A2);
        }
        return list2;
    }

    @Override
    public final boolean k(int i) {
        return false;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        led ledVar = (led) this.c;
        if (i2 <= ledVar.d) {
            int i3 = ledVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw led.a();
    }

    public final boolean l0(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    public final void m0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            c0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void n0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            c0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override
    public final boolean o() {
        return false;
    }

    public final int o0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (i0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        bm.g3(new au(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(sd3 sd3Var) {
        m88 m88Var = (m88) this.c;
        int i = 0;
        sd3Var.d(m88Var.a, 0, 1, false);
        int i2 = m88Var.a[0] & 255;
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
        sd3Var.d(m88Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (m88Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                cub.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] r0(int i, int i2) {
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

    public final String toString() {
        switch (this.a) {
            case 17:
                hv5 hv5Var = (hv5) this.c;
                int i = hv5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(spc.f0(hv5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + spc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void x(String str) {
        String c = s11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.g3(new ft6((byte) 16));
        } else {
            pk7.u1(this.b).c2().a(c, null, new i35((e) this.c, (byte) 1));
        }
    }

    @Override
    public final fc7 y() {
        return null;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void A(TLRPC.Document document) {
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void F0(wp7 wp7Var) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void K(iia iiaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    public qd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public qd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public qd(kv2 kv2Var, int i) {
        this.a = (byte) 20;
        saf.h(kv2Var);
        this.c = kv2Var;
        this.b = i;
    }

    public qd(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new m88(8);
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

    public qd(int[] iArr, int i) {
        this.a = (byte) 17;
        this.b = i;
        hv5 hv5Var = hv5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            hv5Var = new hv5(copyOf, copyOf.length);
        }
        this.c = hv5Var;
    }

    public qd(byte b, boolean z) {
        this.a = b;
    }

    public qd(led ledVar) {
        this.a = (byte) 19;
        this.c = ledVar;
        this.b = 20;
    }

    @Override
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    public qd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                return;
            default:
                int e = ee.e(context, 0);
                this.c = new bd(new ContextThemeWrapper(context, ee.e(context, e)));
                this.b = e;
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
