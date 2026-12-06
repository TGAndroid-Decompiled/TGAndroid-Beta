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
public final class rd implements ry2, gnc, qb1, cl0, iva {
    public final byte a;
    public int b;
    public Object c;

    public rd(int i, byte b) {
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
                    eg6.i("The max pool size must be > 0");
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
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void C(String str) {
        String c = q11.c(str);
        if (TextUtils.isEmpty(c)) {
            ul.e3(new hl6((byte) 17));
        } else {
            qh7.s1(this.b).a2().a(c, null, new e15((e) this.c, (byte) 1));
        }
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final lc6 F(by6 by6Var) {
        lc6 F = ((cl0) this.c).F(by6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new iu4(this, (byte) 3));
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
        sy5 I = sy5.I(viewGroup, null, new View(((t82) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = fg6.M0(2131745944, null);
        final int i = this.b;
        I.b(2131232339, M0, new Runnable(this) {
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
                        ((t82) rdVar.c).r0(i2);
                        return;
                    default:
                        ((t82) rdVar.c).v0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232116, fg6.M0(2131751556, null), new Runnable(this) {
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
                        ((t82) rdVar.c).r0(i2);
                        return;
                    default:
                        ((t82) rdVar.c).v0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final lc6 O(byte[] bArr) {
        return e4.o(((cl0) this.c).O(bArr), new iu4(this, (byte) 3));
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
        int l0 = l0();
        if (l0 >= 0 && l0 <= i && ((l0 * i2) << 2) <= ((m8d) this.c).d - this.b) {
            return l0;
        }
        throw m8d.a();
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final xd a0() {
        int i;
        Message message;
        ad adVar = (ad) this.c;
        ContextThemeWrapper contextThemeWrapper = adVar.a;
        xd xdVar = new xd(contextThemeWrapper, this.b);
        View view = adVar.e;
        dd ddVar = xdVar.f;
        if (view != null) {
            ddVar.r = view;
        } else {
            CharSequence charSequence = adVar.d;
            if (charSequence != null) {
                ddVar.d = charSequence;
                TextView textView = ddVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = adVar.c;
            if (drawable != null) {
                ddVar.n = drawable;
                ImageView imageView = ddVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    ddVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = adVar.f;
        if (charSequence2 != null) {
            pk0 pk0Var = adVar.g;
            ddVar.getClass();
            if (pk0Var != null) {
                message = ddVar.z.obtainMessage(-2, pk0Var);
            } else {
                message = null;
            }
            ddVar.j = charSequence2;
            ddVar.k = message;
        }
        if (adVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) adVar.b.inflate(ddVar.v, (ViewGroup) null);
            if (adVar.l) {
                i = ddVar.w;
            } else {
                i = ddVar.x;
            }
            ListAdapter listAdapter = adVar.i;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            ddVar.s = listAdapter;
            ddVar.t = adVar.m;
            if (adVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new zc(adVar, ddVar));
            }
            if (adVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            ddVar.e = alertController$RecycleListView;
        }
        View view2 = adVar.k;
        if (view2 != null) {
            ddVar.f = view2;
            ddVar.g = false;
        }
        xdVar.setCancelable(true);
        xdVar.setCanceledOnTouchOutside(true);
        xdVar.setOnCancelListener(null);
        xdVar.setOnDismissListener(null);
        v67 v67Var = adVar.h;
        if (v67Var != null) {
            xdVar.setOnKeyListener(v67Var);
        }
        return xdVar;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final defpackage.fec b0(int r8, defpackage.u49 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.b0(int, u49):fec");
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final String c0() {
        return null;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    public final void d0(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    public final float e0() {
        float intBitsToFloat = Float.intBitsToFloat(l0());
        if (!Float.isNaN(intBitsToFloat) && !Float.isInfinite(intBitsToFloat)) {
            return intBitsToFloat;
        }
        return 0.0f;
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = e0();
        }
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    public final byte g0(int i) {
        if (i >= 0 && this.b > i) {
            return ((ByteBuffer) this.c).get(i);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
    }

    @Override
    public final boolean h() {
        return true;
    }

    public final int h0(Bitmap bitmap) {
        zkc zkcVar = (zkc) this.c;
        if (zkcVar.c(bitmap)) {
            this.b = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) | (-16777216);
            zkcVar.f(bitmap);
        }
        return this.b;
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final long i0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        eg6.g(this.b, to9.m(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override
    public final boolean j(int i) {
        return false;
    }

    public final boolean j0(int i) {
        if ((g0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    public final List k0(u49 u49Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (m0(32)) {
            return list2;
        }
        r48 r48Var = new r48(u49Var.b);
        while (r48Var.a() > 0) {
            int A = r48Var.A();
            int A2 = r48Var.b + r48Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = r48Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = r48Var.y(3, StandardCharsets.UTF_8);
                    int A4 = r48Var.A();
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
                    byte A5 = (byte) r48Var.A();
                    r48Var.O(1);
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
                    nr4 nr4Var = new nr4();
                    nr4Var.s = al7.n(str);
                    nr4Var.d = y;
                    nr4Var.S = i;
                    nr4Var.v = list;
                    arrayList.add(new or4(nr4Var));
                }
                list2 = arrayList;
            }
            r48Var.N(A2);
        }
        return list2;
    }

    public final int l0() {
        int i = this.b;
        int i2 = i + 4;
        m8d m8dVar = (m8d) this.c;
        if (i2 <= m8dVar.d) {
            int i3 = m8dVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw m8d.a();
    }

    public final boolean m0(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void n0(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            d0(i2 + 1024);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void o0(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            d0(i + bArr.length + 1024);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ul.e3(new tt(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final int p0(int[] iArr, int i) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (j0(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long q0(hd3 hd3Var) {
        r48 r48Var = (r48) this.c;
        int i = 0;
        hd3Var.d(r48Var.a, 0, 1, false);
        int i2 = r48Var.a[0] & 255;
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
        hd3Var.d(r48Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (r48Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void r0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                fpb.c("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] s0(int i, int i2) {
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
    public final boolean t() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                us5 us5Var = (us5) this.c;
                int i = us5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(dkc.f0(us5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + dkc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final k97 w() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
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
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void B(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void J(oea oeaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void w0(ym7 ym7Var) {
    }

    @Override
    public final void y(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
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

    public rd(wu2 wu2Var, int i) {
        this.a = (byte) 22;
        r4f.h(wu2Var);
        this.c = wu2Var;
        this.b = i;
    }

    public rd(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new br3[2];
                return;
            case 15:
                this.c = new r48(8);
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
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    public rd(int[] iArr, int i) {
        this.a = (byte) 19;
        this.b = i;
        us5 us5Var = us5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            us5Var = new us5(copyOf, copyOf.length);
        }
        this.c = us5Var;
    }

    public rd(byte b, boolean z) {
        this.a = b;
    }

    public rd(m8d m8dVar) {
        this.a = (byte) 21;
        this.c = m8dVar;
        this.b = 20;
    }

    public rd(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                return;
            default:
                int e = xd.e(context, 0);
                this.c = new ad(new ContextThemeWrapper(context, xd.e(context, e)));
                this.b = e;
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
