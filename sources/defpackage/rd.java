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
public final class rd implements l03, zzc, syc, pc1, tl0, j5b {
    public final byte a;
    public int b;
    public Object c;

    public rd(int i, byte b) {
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
                    nn6.k("The max pool size must be > 0");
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
    public final ug7 B() {
        return null;
    }

    @Override
    public final void C(String str) {
        String c = l21.c(str);
        if (TextUtils.isEmpty(c)) {
            cm.f3(new us6((byte) 17));
        } else {
            ep7.s1(this.b).a2().a(c, null, new c75((e) this.c, (byte) 1));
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
    public final boolean K() {
        return false;
    }

    @Override
    public final uj6 L(o57 o57Var) {
        uj6 L = ((tl0) this.c).L(o57Var);
        if (L == null) {
            return null;
        }
        return e4.o(L, new ez4(this, (byte) 3));
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override
    public final y56 N(ViewGroup viewGroup) {
        y56 I = y56.I(viewGroup, null, new View(((y92) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = on6.M0(2131745875, null);
        final int i = this.b;
        I.b(2131232345, M0, new Runnable(this) {
            public final rd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                rd rdVar = this.b;
                switch (b) {
                    case 0:
                        ((y92) rdVar.c).r0(i2);
                        return;
                    default:
                        ((y92) rdVar.c).v0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232122, on6.M0(2131751557, null), new Runnable(this) {
            public final rd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                rd rdVar = this.b;
                switch (b) {
                    case 0:
                        ((y92) rdVar.c).r0(i2);
                        return;
                    default:
                        ((y92) rdVar.c).v0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final String O0() {
        return null;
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
    public final Boolean W(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean X() {
        return true;
    }

    public final Object Y() {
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
    public final long a() {
        return 0L;
    }

    public final void a0(int i, int i2, int i3) {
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
    public final boolean b() {
        return false;
    }

    @Override
    public final uj6 b0(byte[] bArr) {
        return e4.o(((tl0) this.c).b0(bArr), new ez4(this, (byte) 3));
    }

    @Override
    public final void c(kyc kycVar) {
        uv7 uv7Var = (uv7) this.c;
        uv7Var.e.execute(new dq7(uv7Var, kycVar, (byte) 13));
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
        if (q0 >= 0 && q0 <= i && ((q0 * i2) << 2) <= ((mld) this.c).d - this.b) {
            return q0;
        }
        throw mld.a();
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    public final fe f0() {
        int i;
        Message message;
        bd bdVar = (bd) this.c;
        ContextThemeWrapper contextThemeWrapper = bdVar.a;
        fe feVar = new fe(contextThemeWrapper, this.b);
        View view = bdVar.e;
        ed edVar = feVar.f;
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
            gl0 gl0Var = bdVar.g;
            edVar.getClass();
            if (gl0Var != null) {
                message = edVar.z.obtainMessage(-2, gl0Var);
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
        feVar.setCancelable(true);
        feVar.setCanceledOnTouchOutside(true);
        feVar.setOnCancelListener(null);
        feVar.setOnDismissListener(null);
        ee7 ee7Var = bdVar.h;
        if (ee7Var != null) {
            feVar.setOnKeyListener(ee7Var);
        }
        return feVar;
    }

    @Override
    public final void g0() {
        boolean z;
        int i = this.b;
        mi3 mi3Var = ((uv7) this.c).o;
        mi3Var.getClass();
        synchronized (mi3Var) {
            nif.q(ovc.l(mi3Var.f, i));
            boolean z2 = false;
            if (mi3Var.o != -1) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            ((li3) mi3Var.f.get(i)).b = true;
            int i2 = 0;
            while (true) {
                if (i2 < mi3Var.f.size()) {
                    if (!((li3) mi3Var.f.valueAt(i2)).b) {
                        break;
                    }
                    i2++;
                } else {
                    z2 = true;
                    break;
                }
            }
            mi3Var.g = z2;
            if (((li3) mi3Var.f.get(mi3Var.o)).a.isEmpty()) {
                if (i == mi3Var.o) {
                    mi3Var.d();
                }
                if (z2) {
                    mi3Var.a.t();
                    return;
                }
            }
            if (i != mi3Var.o && ((li3) mi3Var.f.get(i)).a.size() == 1) {
                mi3Var.e.f(new ii3(mi3Var, (byte) 1), true);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    public final defpackage.npc h0(int r8, defpackage.sd9 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.h0(int, sd9):npc");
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
        lwc lwcVar = (lwc) this.c;
        if (lwcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            lwcVar.f(bitmap);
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
        nn6.h(this.b, le9.m(i, "Invalid index ", ", size is "));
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
        cm.f3(new cu(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final List p0(sd9 sd9Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (r0(32)) {
            return list2;
        }
        jd8 jd8Var = new jd8((byte[]) sd9Var.b);
        while (jd8Var.a() > 0) {
            int A = jd8Var.A();
            int A2 = jd8Var.b + jd8Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = jd8Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = jd8Var.y(3, StandardCharsets.UTF_8);
                    int A4 = jd8Var.A();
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
                    byte A5 = (byte) jd8Var.A();
                    jd8Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = go2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    dw4 dw4Var = new dw4();
                    dw4Var.s = ns7.n(str);
                    dw4Var.d = y;
                    dw4Var.S = i;
                    dw4Var.v = list;
                    arrayList.add(new ew4(dw4Var));
                }
                list2 = arrayList;
            }
            jd8Var.N(A2);
        }
        return list2;
    }

    public final int q0() {
        int i = this.b;
        int i2 = i + 4;
        mld mldVar = (mld) this.c;
        if (i2 <= mldVar.d) {
            int i3 = mldVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw mld.a();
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
                rz5 rz5Var = (rz5) this.c;
                int i = rz5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int b = rz5Var.b(i2);
                    String str = ovc.a;
                    arrayList.add(new String(new byte[]{(byte) (b >> 24), (byte) (b >> 16), (byte) (b >> 8), (byte) b}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = ovc.a;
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

    public final long v0(tf3 tf3Var) {
        jd8 jd8Var = (jd8) this.c;
        int i = 0;
        tf3Var.l(jd8Var.a, 0, 1, false);
        int i2 = jd8Var.a[0] & 255;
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
        tf3Var.l(jd8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (jd8Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void w0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                wzb.b("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] x0(int i, int i2) {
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
    public final boolean y() {
        return true;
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
    public final void Z() {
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
    public final void J(TLRPC.Document document) {
    }

    @Override
    public final void O(goa goaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void k(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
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
    public final void x1(pu7 pu7Var) {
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
    public final void onError(b0d b0dVar, Exception exc) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    public rd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public rd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public rd(sw2 sw2Var, int i) {
        this.a = (byte) 20;
        mif.h(sw2Var);
        this.c = sw2Var;
        this.b = i;
    }

    public rd(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.c = new jd8(8);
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

    public rd(int[] iArr, int i) {
        this.a = (byte) 17;
        this.b = i;
        rz5 rz5Var = rz5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            rz5Var = new rz5(copyOf, copyOf.length);
        }
        this.c = rz5Var;
    }

    public rd(byte b, boolean z) {
        this.a = b;
    }

    public rd(mld mldVar) {
        this.a = (byte) 19;
        this.c = mldVar;
        this.b = 20;
    }

    @Override
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    public rd(Context context) {
        this.a = (byte) 0;
        int e = fe.e(context, 0);
        this.c = new bd(new ContextThemeWrapper(context, fe.e(context, e)));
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
