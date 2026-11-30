package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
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
public final class ed implements ax2, hjc, ma1, xj0, pra {
    public final byte a;
    public int b;
    public Object c;

    public ed(int i, byte b) {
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
                    wd6.i("The max pool size must be > 0");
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

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean C(String str, fa1 fa1Var) {
        return false;
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final da6 I(tv6 tv6Var) {
        da6 I = ((xj0) this.c).I(tv6Var);
        if (I == null) {
            return null;
        }
        return e4.o(I, new fs4(this, (byte) 3));
    }

    @Override
    public final jw5 J(ViewGroup viewGroup) {
        jw5 I = jw5.I(viewGroup, null, new View(((h72) this.c).getContext()));
        I.s = (short) 0;
        I.t = false;
        String M0 = xd6.M0(2131745990, null);
        final int i = this.b;
        I.b(2131232339, M0, new Runnable(this) {
            public final ed b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                ed edVar = this.b;
                switch (b) {
                    case 0:
                        ((h72) edVar.c).d0(i2);
                        return;
                    default:
                        ((h72) edVar.c).h0(i2, null);
                        return;
                }
            }
        }, false);
        I.b(2131232116, xd6.M0(2131751555, null), new Runnable(this) {
            public final ed b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                int i2 = i;
                ed edVar = this.b;
                switch (b) {
                    case 0:
                        ((h72) edVar.c).d0(i2);
                        return;
                    default:
                        ((h72) edVar.c).h0(i2, null);
                        return;
                }
            }
        }, true);
        return I;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final da6 R(byte[] bArr) {
        return e4.o(((xj0) this.c).R(bArr), new fs4(this, (byte) 3));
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
        if (k0 >= 0 && k0 <= i && ((k0 * i2) << 2) <= ((m4d) this.c).d - this.b) {
            return k0;
        }
        throw m4d.a();
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final jd a0() {
        int i;
        Message message;
        qc qcVar = (qc) this.c;
        ContextThemeWrapper contextThemeWrapper = qcVar.a;
        jd jdVar = new jd(contextThemeWrapper, this.b);
        View view = qcVar.e;
        tc tcVar = jdVar.f;
        if (view != null) {
            tcVar.r = view;
        } else {
            CharSequence charSequence = qcVar.d;
            if (charSequence != null) {
                tcVar.d = charSequence;
                TextView textView = tcVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = qcVar.c;
            if (drawable != null) {
                tcVar.n = drawable;
                ImageView imageView = tcVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    tcVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = qcVar.f;
        if (charSequence2 != null) {
            lj0 lj0Var = qcVar.g;
            tcVar.getClass();
            if (lj0Var != null) {
                message = tcVar.z.obtainMessage(-2, lj0Var);
            } else {
                message = null;
            }
            tcVar.j = charSequence2;
            tcVar.k = message;
        }
        if (qcVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) qcVar.b.inflate(tcVar.v, (ViewGroup) null);
            if (qcVar.l) {
                i = tcVar.w;
            } else {
                i = tcVar.x;
            }
            ListAdapter listAdapter = qcVar.i;
            if (listAdapter == null) {
                listAdapter = new ArrayAdapter(contextThemeWrapper, i, 16908308, (Object[]) null);
            }
            tcVar.s = listAdapter;
            tcVar.t = qcVar.m;
            if (qcVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new pc(qcVar, tcVar));
            }
            if (qcVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            tcVar.e = alertController$RecycleListView;
        }
        View view2 = qcVar.k;
        if (view2 != null) {
            tcVar.f = view2;
            tcVar.g = false;
        }
        jdVar.setCancelable(true);
        jdVar.setCanceledOnTouchOutside(true);
        jdVar.setOnCancelListener(null);
        jdVar.setOnDismissListener(null);
        m47 m47Var = qcVar.h;
        if (m47Var != null) {
            jdVar.setOnKeyListener(m47Var);
        }
        return jdVar;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final defpackage.jac b0(int r8, defpackage.i19 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.b0(int, i19):jac");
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

    @Override
    public final String e0() {
        return null;
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(int i, float[] fArr) {
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = d0();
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

    public final long h0(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        wd6.g(this.b, jl9.l(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final boolean i0(int i) {
        if ((g0(i / 8) & (1 << (i % 8))) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j(int i) {
        return false;
    }

    public final List j0(i19 i19Var) {
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        List list2 = (List) this.c;
        if (l0(32)) {
            return list2;
        }
        i18 i18Var = new i18(i19Var.b);
        while (i18Var.a() > 0) {
            int A = i18Var.A();
            int A2 = i18Var.b + i18Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = i18Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = i18Var.y(3, StandardCharsets.UTF_8);
                    int A4 = i18Var.A();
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
                    byte A5 = (byte) i18Var.A();
                    i18Var.O(1);
                    if (z) {
                        if ((A5 & 64) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte[] bArr = bl2.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    mp4 mp4Var = new mp4();
                    mp4Var.s = oi7.n(str);
                    mp4Var.d = y;
                    mp4Var.S = i;
                    mp4Var.v = list;
                    arrayList.add(new np4(mp4Var));
                }
                list2 = arrayList;
            }
            i18Var.N(A2);
        }
        return list2;
    }

    public final int k0() {
        int i = this.b;
        int i2 = i + 4;
        m4d m4dVar = (m4d) this.c;
        if (i2 <= m4dVar.d) {
            int i3 = m4dVar.a.getInt(i);
            this.b += 4;
            return i3;
        }
        throw m4d.a();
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

    @Override
    public final boolean n() {
        return false;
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
        hl.d3(new at(this, this.b, i, (byte) 10));
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final long p0(ob3 ob3Var) {
        i18 i18Var = (i18) this.c;
        int i = 0;
        ob3Var.d(i18Var.a, 0, 1, false);
        int i2 = i18Var.a[0] & 255;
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
        ob3Var.d(i18Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (i18Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public final void q0(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                llb.g("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final boolean r0(int i) {
        if (((dn2) this.c) != null && this.b == i) {
            return false;
        }
        this.b = i;
        this.c = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{i, i}, (float[]) null, Shader.TileMode.CLAMP);
        return true;
    }

    @Override
    public final void s(String str) {
        String c = n01.c(str);
        if (TextUtils.isEmpty(c)) {
            hl.d3(new zi6((byte) 17));
        } else {
            ef7.s1(this.b).a2().a(c, null, new yy4((e) this.c, (byte) 1));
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

    public final String toString() {
        switch (this.a) {
            case 20:
                oq5 oq5Var = (oq5) this.c;
                int i = oq5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(egc.f0(oq5Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + egc.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final a77 x() {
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
    public final void N() {
    }

    @Override
    public final void O() {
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
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void K(dba dbaVar) {
    }

    @Override
    public final void L0(qk7 qk7Var) {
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
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    public ed(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public ed(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ed(gt2 gt2Var, int i) {
        this.a = (byte) 22;
        r0f.h(gt2Var);
        this.c = gt2Var;
        this.b = i;
    }

    public ed(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.c = new hp3[2];
                return;
            case 16:
                this.c = new i18(8);
                return;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                return;
        }
    }

    public ed(int[] iArr, int i) {
        this.a = (byte) 20;
        this.b = i;
        oq5 oq5Var = oq5.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            oq5Var = new oq5(copyOf, copyOf.length);
        }
        this.c = oq5Var;
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    public ed(byte b, boolean z) {
        this.a = b;
    }

    public ed(m4d m4dVar) {
        this.a = (byte) 21;
        this.c = m4dVar;
        this.b = 20;
    }

    public ed(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                return;
            default:
                int e = jd.e(context, 0);
                this.c = new qc(new ContextThemeWrapper(context, jd.e(context, e)));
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
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
