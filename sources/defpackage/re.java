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
public final class re implements f13, ple, ike, id1, qm0, y6b {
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
                    po6.j("The max pool size must be > 0");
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
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override
    public final vh7 D() {
        return null;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final xk6 M(t67 t67Var) {
        xk6 M = ((qm0) this.c).M(t67Var);
        if (M == null) {
            return null;
        }
        return e4.o(M, new d05(this, (byte) 3));
    }

    @Override
    public final y66 N(ViewGroup viewGroup) {
        y66 I = y66.I(viewGroup, null, new View(((oa2) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = qo6.M0(2131745833, null);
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
                        ((oa2) reVar.c).s0(i2);
                        return;
                    default:
                        ((oa2) reVar.c).w0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232123, qo6.M0(2131751521, null), new Runnable(this) {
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
                        ((oa2) reVar.c).s0(i2);
                        return;
                    default:
                        ((oa2) reVar.c).w0(i2, null);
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
    public final xk6 S(byte[] bArr) {
        return e4.o(((qm0) this.c).S(bArr), new d05(this, (byte) 3));
    }

    @Override
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final String Y() {
        return null;
    }

    @Override
    public final boolean Z() {
        return true;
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
    public final void c(ake akeVar) {
        bx7 bx7Var = (bx7) this.c;
        bx7Var.e.execute(new vq7(bx7Var, akeVar, (byte) 15));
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
        int r0 = r0();
        if (r0 >= 0 && r0 <= i && ((r0 * i2) << 2) <= ((g7f) this.c).d - this.b) {
            return r0;
        }
        throw g7f.a();
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    public final ef f0() {
        int i;
        Message message;
        ce ceVar = (ce) this.c;
        ContextThemeWrapper contextThemeWrapper = ceVar.a;
        ef efVar = new ef(contextThemeWrapper, this.b);
        View view = ceVar.e;
        fe feVar = efVar.f;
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
            dm0 dm0Var = ceVar.g;
            feVar.getClass();
            if (dm0Var != null) {
                message = feVar.z.obtainMessage(-2, dm0Var);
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
        efVar.setCancelable(true);
        efVar.setCanceledOnTouchOutside(true);
        efVar.setOnCancelListener(null);
        efVar.setOnDismissListener(null);
        if7 if7Var = ceVar.h;
        if (if7Var != null) {
            efVar.setOnKeyListener(if7Var);
        }
        return efVar;
    }

    @Override
    public final boolean g() {
        return false;
    }

    public final defpackage.wae g0(int r8, defpackage.hf9 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re.g0(int, hf9):wae");
    }

    @Override
    public final TLRPC.PollAnswer h() {
        return null;
    }

    public final void h0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    public final float j0() {
        float intBitsToFloat = Float.intBitsToFloat(r0());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = j0();
        }
    }

    public final byte l0(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final int m0(Bitmap bitmap) {
        die dieVar = (die) this.c;
        if (dieVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            dieVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean n(int i) {
        return false;
    }

    public final long n0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        po6.h(this.b, ayb.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    public final boolean o0(int i) {
        if ((l0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        an.h3(new av(this, this.b, i, (byte) 9));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final List p0(hf9 hf9Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (s0(32)) {
            return list2;
        }
        te8 te8Var = new te8((byte[]) hf9Var.b);
        while (te8Var.a() > 0) {
            int A = te8Var.A();
            int A2 = te8Var.b + te8Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = te8Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = te8Var.y(3, StandardCharsets.UTF_8);
                    int A4 = te8Var.A();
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
                    byte A5 = (byte) te8Var.A();
                    te8Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = ap2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    bx4 bx4Var = new bx4();
                    bx4Var.s = vt7.n(str);
                    bx4Var.d = y;
                    bx4Var.S = i;
                    bx4Var.v = list;
                    arrayList.add(new cx4(bx4Var));
                }
                list2 = arrayList;
            }
            te8Var.N(A2);
        }
        return list2;
    }

    @Override
    public final void q0() {
        boolean z;
        int i = this.b;
        ij3 ij3Var = ((bx7) this.c).o;
        ij3Var.getClass();
        synchronized (ij3Var) {
            i4h.q(ghe.l(ij3Var.f, i));
            boolean z2 = false;
            if (ij3Var.o != -1) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            ((hj3) ij3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 < ij3Var.f.size()) {
                    if (!((hj3) ij3Var.f.valueAt(i2)).b) {
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            ij3Var.g = z2;
            if (((hj3) ij3Var.f.get(ij3Var.o)).a.isEmpty()) {
                if (i == ij3Var.o) {
                    ij3Var.d();
                }
                if (z2) {
                    ij3Var.a.B();
                    return;
                }
            }
            if (i != ij3Var.o && ((hj3) ij3Var.f.get(i)).a.size() == 1) {
                ij3Var.e.f(new ej3(ij3Var, (byte) 1), true);
            }
        }
    }

    public final int r0() {
        int i = this.b;
        int i2 = i + 4;
        g7f g7fVar = (g7f) this.c;
        if (i2 <= g7fVar.d) {
            int i3 = g7fVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw g7f.a();
    }

    @Override
    public final boolean s() {
        return false;
    }

    public final boolean s0(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(String str) {
        String c = g31.c(str);
        if (TextUtils.isEmpty(c)) {
            an.h3(new w07((byte) 15));
        } else {
            kq7.w1(this.b).e2().a(c, null, new f85((e) this.c, (byte) 1));
        }
    }

    public final void t0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            h0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final String toString() {
        switch (this.a) {
            case 17:
                q06 q06Var = (q06) this.c;
                int i = q06Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = q06Var.b(i2);
                    String str = ghe.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ghe.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            h0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int v0(int[] iArr, int i) {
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

    public final long w0(pg3 pg3Var) {
        te8 te8Var = (te8) this.c;
        int i = 0;
        pg3Var.e(te8Var.a, 0, 1, false);
        int i2 = te8Var.a[0] & 255;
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
        pg3Var.e(te8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (te8Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void x0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                dld.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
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
    public final boolean z() {
        return true;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void C0(xv7 xv7Var) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void O(ppa ppaVar) {
    }

    @Override
    public final void W(String str) {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void u(TLRPC.Document document) {
    }

    @Override
    public final void x(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void i(int i, int i2) {
    }

    @Override
    public final void j(long j, boolean z) {
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override
    public final void y(TLRPC.StickerSet stickerSet, String str) {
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

    public re(nx2 nx2Var, int i) {
        this.a = (byte) 20;
        g4h.h(nx2Var);
        this.c = nx2Var;
        this.b = i;
    }

    public re(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new te8(8);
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
        q06 q06Var = q06.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            q06Var = new q06(copyOf, copyOf.length);
        }
        this.c = q06Var;
    }

    public re(byte b, boolean z) {
        this.a = b;
    }

    public re(g7f g7fVar) {
        this.a = (byte) 19;
        this.c = g7fVar;
        this.b = 20;
    }

    @Override
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    public re(Context context) {
        this.a = (byte) 0;
        int e = ef.e(context, 0);
        this.c = new ce(new ContextThemeWrapper(context, ef.e(context, e)));
        this.b = e;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
