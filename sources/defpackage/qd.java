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
public final class qd implements gz2, rpc, yb1, il0, kxa {
    public final byte a;
    public int b;
    public Object c;

    public qd(int i, byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.c = new long[i];
                return;
            case 11:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    gi6.j("The max pool size must be > 0");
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

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final s06 G(ViewGroup viewGroup) {
        s06 I = s06.I(viewGroup, null, new View(((v82) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = hi6.M0(2131745911, null);
        final int i = this.b;
        I.b(2131232341, M0, new Runnable(this) {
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
                        ((v82) qdVar.c).s0(i2);
                        return;
                    default:
                        ((v82) qdVar.c).w0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232118, hi6.M0(2131751557, null), new Runnable(this) {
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
                        ((v82) qdVar.c).s0(i2);
                        return;
                    default:
                        ((v82) qdVar.c).w0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final ne6 H(sz6 sz6Var) {
        ne6 H = ((il0) this.c).H(sz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new bv4(this, (byte) 3));
    }

    @Override
    public final void I(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new kn6((byte) 17));
        } else {
            lj7.s1(this.b).a2().a(c, null, new x25((e) this.c, (byte) 1));
        }
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final ne6 N(byte[] bArr) {
        return e4.o(((il0) this.c).N(bArr), new bv4(this, (byte) 3));
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean T() {
        return true;
    }

    public final Object U() {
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

    public final void V(int i, int i2, int i3) {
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

    public final void W(long j) {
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

    public final void X(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    public final int Y(int i, int i2) {
        int k0 = k0();
        if (k0 >= 0 && k0 <= i && ((k0 * i2) << 2) <= ((bbd) this.c).d - this.b) {
            return k0;
        }
        throw bbd.a();
    }

    public final ee Z() {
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
            vk0 vk0Var = bdVar.g;
            edVar.getClass();
            if (vk0Var != null) {
                message = edVar.z.obtainMessage(-2, vk0Var);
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
        l87 l87Var = bdVar.h;
        if (l87Var != null) {
            eeVar.setOnKeyListener(l87Var);
        }
        return eeVar;
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final defpackage.ugc a0(int r8, defpackage.x69 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd.a0(int, x69):ugc");
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final void b0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final float c0() {
        float intBitsToFloat = Float.intBitsToFloat(k0());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final void d0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = c0();
        }
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final byte e0(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final int f0(Bitmap bitmap) {
        knc kncVar = (knc) this.c;
        if (kncVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            kncVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final long g0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        gi6.h(this.b, ps9.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final boolean i0(int i) {
        if ((e0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j() {
        return false;
    }

    public final List j0(x69 x69Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        s68 s68Var = new s68(x69Var.b);
        while (s68Var.a() > 0) {
            int A = s68Var.A();
            int A2 = s68Var.b + s68Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = s68Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = s68Var.y(3, StandardCharsets.UTF_8);
                    int A4 = s68Var.A();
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
                    byte A5 = (byte) s68Var.A();
                    s68Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = dn2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    gs4 gs4Var = new gs4();
                    gs4Var.s = tm7.n(str);
                    gs4Var.d = y;
                    gs4Var.S = i;
                    gs4Var.v = list;
                    arrayList.add(new hs4(gs4Var));
                }
                list2 = arrayList;
            }
            s68Var.N(A2);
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
        bbd bbdVar = (bbd) this.c;
        if (i2 <= bbdVar.d) {
            int i3 = bbdVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw bbd.a();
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
            b0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void n0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            b0(i + bArr.length + 1024);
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
        bm.f3(new au(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(yd3 yd3Var) {
        s68 s68Var = (s68) this.c;
        int i = 0;
        yd3Var.f(s68Var.a, 0, 1, false);
        int i2 = s68Var.a[0] & 255;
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
        yd3Var.f(s68Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (s68Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                prb.b("Already in the pool!");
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
            case 19:
                uu5 uu5Var = (uu5) this.c;
                int i = uu5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(nmc.f0(uu5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + nmc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final ab7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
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
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void J(jga jgaVar) {
    }

    @Override
    public final void P1(ro7 ro7Var) {
    }

    @Override
    public final void R(String str) {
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
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void onError(tpc tpcVar, Exception exc) {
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

    public qd(mv2 mv2Var, int i) {
        this.a = (byte) 22;
        j7f.h(mv2Var);
        this.c = mv2Var;
        this.b = i;
    }

    public qd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new tr3[2];
                return;
            case 15:
                this.c = new s68(8);
                return;
            case 20:
                this.c = new Object();
                return;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                return;
        }
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    public qd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        uu5 uu5Var = uu5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            uu5Var = new uu5(copyOf, copyOf.length);
        }
        this.c = uu5Var;
    }

    public qd(byte b, boolean z) {
        this.a = b;
    }

    public qd(bbd bbdVar) {
        this.a = (byte) 21;
        this.c = bbdVar;
        this.b = 20;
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
