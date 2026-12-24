package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class oq9 implements aq9, ml2, jq4, v79, p9a, ku5, OnCompleteListener, nz4, l18, mwc, WebMessageListenerBoundaryInterface, pk9, gla, u9, OnSuccessListener, cod {
    public final byte a;
    public Object b;

    public oq9(int i, byte[] bArr) {
        this.a = (byte) 24;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int J(int i, String str) {
        int Q = Q(i);
        int x = x(str);
        return R(x) + x + Q;
    }

    public static void N(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (!byteBuffer.isReadOnly()) {
            char c = 57343;
            int i2 = 0;
            if (byteBuffer.hasArray()) {
                try {
                    byte[] array = byteBuffer.array();
                    int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    int remaining = byteBuffer.remaining();
                    int length = charSequence.length();
                    int i3 = remaining + arrayOffset;
                    while (i2 < length) {
                        int i4 = i2 + arrayOffset;
                        if (i4 >= i3 || (charAt = charSequence.charAt(i2)) >= 128) {
                            break;
                        }
                        array[i4] = (byte) charAt;
                        i2++;
                    }
                    if (i2 == length) {
                        i = arrayOffset + length;
                    } else {
                        i = arrayOffset + i2;
                        while (i2 < length) {
                            char charAt2 = charSequence.charAt(i2);
                            if (charAt2 < 128 && i < i3) {
                                array[i] = (byte) charAt2;
                                i++;
                            } else if (charAt2 < 2048 && i <= i3 - 2) {
                                int i5 = i + 1;
                                array[i] = (byte) ((charAt2 >>> 6) | 960);
                                i += 2;
                                array[i5] = (byte) ((charAt2 & '?') | 128);
                            } else if ((charAt2 < 55296 || c < charAt2) && i <= i3 - 3) {
                                array[i] = (byte) ((charAt2 >>> '\f') | 480);
                                int i6 = i + 2;
                                array[i + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                                i += 3;
                                array[i6] = (byte) ((charAt2 & '?') | 128);
                            } else if (i <= i3 - 4) {
                                int i7 = i2 + 1;
                                if (i7 != charSequence.length()) {
                                    char charAt3 = charSequence.charAt(i7);
                                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                                        array[i] = (byte) ((codePoint >>> 18) | 240);
                                        array[i + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i8 = i + 3;
                                        array[i + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i += 4;
                                        array[i8] = (byte) ((codePoint & 63) | 128);
                                        i2 = i7;
                                    } else {
                                        i2 = i7;
                                    }
                                }
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2 - 1);
                                throw new IllegalArgumentException(sb.toString());
                            } else {
                                StringBuilder sb2 = new StringBuilder(37);
                                sb2.append("Failed writing ");
                                sb2.append(charAt2);
                                sb2.append(" at index ");
                                sb2.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb2.toString());
                            }
                            i2++;
                            c = 57343;
                        }
                    }
                    byteBuffer.position(i - byteBuffer.arrayOffset());
                    return;
                } catch (ArrayIndexOutOfBoundsException e) {
                    BufferOverflowException bufferOverflowException = new BufferOverflowException();
                    bufferOverflowException.initCause(e);
                    throw bufferOverflowException;
                }
            }
            int length2 = charSequence.length();
            while (i2 < length2) {
                char charAt4 = charSequence.charAt(i2);
                char c2 = charAt4;
                if (charAt4 >= 128) {
                    if (charAt4 < 2048) {
                        byteBuffer.put((byte) ((charAt4 >>> 6) | 960));
                    } else if (charAt4 >= 55296 && 57343 >= charAt4) {
                        int i9 = i2 + 1;
                        if (i9 != charSequence.length()) {
                            char charAt5 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(charAt4, charAt5)) {
                                int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                byteBuffer.put((byte) ((codePoint2 >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint2 >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint2 >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint2 & 63) | 128));
                                i2 = i9;
                                i2++;
                            } else {
                                i2 = i9;
                            }
                        }
                        v3f.c(39, i2 - 1, "Unpaired surrogate at index ");
                        return;
                    } else {
                        byteBuffer.put((byte) ((charAt4 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt4 >>> 6) & 63) | 128));
                    }
                    c2 = (charAt4 & '?') | 128;
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        throw new ReadOnlyBufferException();
    }

    public static int P(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        if ((j & Long.MIN_VALUE) == 0) {
            return 9;
        }
        return 10;
    }

    public static int Q(int i) {
        return R(i << 3);
    }

    public static int R(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        if ((i & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    public static int x(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) >= 65536) {
                                i2++;
                            } else {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final void B(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        L(i, 2);
        try {
            int R = R(str.length());
            if (R == R(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= R) {
                    byteBuffer.position(position + R);
                    N(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    I((position2 - position) - R);
                    byteBuffer.position(position2);
                    return;
                }
                throw new gn2(position + R, byteBuffer.limit());
            }
            I(x(str));
            N(str, byteBuffer);
        } catch (BufferOverflowException e) {
            gn2 gn2Var = new gn2(byteBuffer.position(), byteBuffer.limit());
            gn2Var.initCause(e);
            throw gn2Var;
        }
    }

    @Override
    public final void C(zja zjaVar, String str) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void C0() {
        yu9 yu9Var = (yu9) this.b;
        yu9Var.m0(null);
        yu9Var.d0 = null;
    }

    @Override
    public final void D(zja zjaVar, String str) {
        u07 u07Var;
        we1 we1Var = (we1) zjaVar;
        ql6 ql6Var = dxd.i;
        dxd dxdVar = (dxd) this.b;
        ql6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(dxdVar.e));
        if (dxdVar.a.E && dxdVar.e == 2) {
            if (dxdVar.h == null) {
                ql6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                sk9 a = dxdVar.a();
                if (a == null) {
                    ql6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ql6Var.b("resume SessionState to current session", new Object[0]);
                    nla nlaVar = dxdVar.h;
                    if (nlaVar != null && (u07Var = nlaVar.a) != null) {
                        sk9.k.b("resume SessionState", new Object[0]);
                        saf.e("Must be called from the main thread.");
                        if (!a.w()) {
                            sk9.t();
                        } else {
                            sk9.x(new usd(a, u07Var, (byte) 1));
                        }
                    }
                }
            }
        }
        dxdVar.c();
    }

    public final void E(int i, byte[] bArr) {
        L(i, 2);
        I(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new gn2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void F(ArrayList arrayList) {
        gwc gwcVar = ((owc) this.b).M;
        if (gwcVar == null) {
            return;
        }
        gwcVar.a(arrayList);
    }

    public final void H(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new gn2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void I(int i) {
        while ((i & (-128)) != 0) {
            H((i & 127) | 128);
            i >>>= 7;
        }
        H(i);
    }

    public final void L(int i, int i2) {
        I((i << 3) | i2);
    }

    @Override
    public final void L1() {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null) {
            ht9 ht9Var = ct9Var.a;
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.g();
            }
            ht9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void M(float f, float f2) {
        aw9 aw9Var;
        rd2 rd2Var;
        yu9 yu9Var = (yu9) this.b;
        xu9 xu9Var = yu9Var.d0;
        if (xu9Var != null && (rd2Var = (aw9Var = yu9Var.a).F) != null) {
            rd2Var.R0(aw9Var.E, xu9Var.c);
        }
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        m6c m6cVar = (m6c) this.b;
        hx5 g = bhdVar.a.g(519);
        m6cVar.n = g;
        m6cVar.c.setPadding(g.a, g.b, g.c, g.d);
        m6cVar.b.requestLayout();
        return bhd.b;
    }

    public final void O(long j) {
        while (((-128) & j) != 0) {
            H((((int) j) & 127) | 128);
            j >>>= 7;
        }
        H((int) j);
    }

    @Override
    public final qyb O0() {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var == null) {
            return null;
        }
        return ct9Var.a.getTextSelectionHelper();
    }

    @Override
    public final void W0(CharSequence charSequence) {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null && charSequence != null && charSequence.length() > 0) {
            ct9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        owc owcVar = (owc) this.b;
        View[] viewArr = owcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                owcVar.G();
                owcVar.h.put(owcVar.f[1], viewArr[1]);
                owcVar.removeView(viewArr[1]);
                owcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            owcVar.A(owcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (owcVar.E) {
            owcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            owcVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            owcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            owcVar.F(view3, view3.getMeasuredWidth() * f);
        }
        owcVar.x(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 17:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                emd emdVar = (emd) ((mmd) obj).k();
                Parcel c = emdVar.c();
                ild.b(c, (wwb) this.b);
                try {
                    emdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 18:
                tmd tmdVar = new tmd((TaskCompletionSource) obj2);
                pnd pndVar = (pnd) ((vmd) obj).k();
                String str = ((umd) this.b).l;
                Parcel e = pndVar.e();
                int i = and.a;
                e.writeStrongBinder(tmdVar);
                e.writeString(str);
                pndVar.f(e, 2);
                return;
            case 19:
                o06 o06Var = (o06) this.b;
                zod zodVar = (zod) obj;
                zodVar.getClass();
                qod qodVar = new qod((TaskCompletionSource) obj2, (byte) 1);
                try {
                    yvf yvfVar = (yvf) zodVar.k();
                    Bundle B = zodVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = g0e.a;
                    obtain.writeInt(1);
                    o06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qodVar);
                    yvfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    oef.a(Status.h, Boolean.FALSE, qodVar.c);
                    return;
                }
            case 20:
                n0g n0gVar = (n0g) obj;
                cqd cqdVar = (cqd) n0gVar.k();
                yxd yxdVar = ((fyd) this.b).l;
                Parcel R = cqdVar.R();
                ozd.d(R, yxdVar);
                cqdVar.W(R, 18);
                cqd cqdVar2 = (cqd) n0gVar.k();
                cqdVar2.W(cqdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                fbf fbfVar = new fbf((TaskCompletionSource) obj2, (byte) 1);
                sqd sqdVar = (sqd) ((hof) obj).k();
                Parcel R2 = sqdVar.R();
                ozd.d(R2, fbfVar);
                R2.writeStringArray((String[]) this.b);
                sqdVar.W(R2, 6);
                return;
        }
    }

    @Override
    public final boolean b() {
        owc owcVar = (owc) this.b;
        if (!owcVar.y && !owcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        owc owcVar = (owc) this.b;
        owcVar.E = z;
        owcVar.d = i;
        owcVar.K(1);
        owcVar.z(i, z);
        View[] viewArr = owcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                owcVar.F(view2, i2);
            } else {
                owcVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void d(wq9 wq9Var) {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null) {
            ht9 ht9Var = ct9Var.a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override
    public final java.lang.Object e(defpackage.kq4 r5, defpackage.nz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq9.e(kq4, nz2):java.lang.Object");
    }

    @Override
    public final void f(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
        ql6 ql6Var = dxd.i;
        ql6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        dxd dxdVar = (dxd) this.b;
        byte b = dxdVar.e;
        if (b == 0) {
            ql6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (dxdVar.h == null) {
            ql6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            ql6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), dxdVar.h);
            Iterator it = new HashSet(dxdVar.b).iterator();
            while (it.hasNext()) {
                b6f b6fVar = (b6f) it.next();
                byte b2 = dxdVar.e;
                switch (b6fVar.a) {
                    case 0:
                        hbf.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        hbf hbfVar = (hbf) b6fVar.b;
                        hbfVar.c();
                        anf b3 = hbfVar.c.b(hbfVar.g);
                        omf m = pmf.m(b3.d());
                        m.c();
                        pmf.v((pmf) m.b, b2);
                        b3.e((pmf) m.a());
                        hbfVar.a.a((cnf) b3.a(), 231);
                        hbfVar.i = false;
                        hbfVar.g = null;
                        break;
                }
            }
        }
        if (dxdVar.e == 2) {
            return;
        }
        dxdVar.c();
    }

    @Override
    public final pyb f1() {
        return (qq9) this.b;
    }

    @Override
    public final void g() {
        ((owc) this.b).r();
    }

    @Override
    public final Object mo8get() {
        return new tka((dla) ((v79) this.b).mo8get());
    }

    @Override
    public final CharSequence getContentDescription() {
        wpc wpcVar;
        tya tyaVar = (tya) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(tyaVar.s)) {
                sb.append(tyaVar.s);
            }
            sya syaVar = tyaVar.r;
            if (syaVar != null && (wpcVar = syaVar.e) != null) {
                CharSequence charSequence = (CharSequence) wpcVar.i(0, Integer.valueOf(tyaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) tyaVar.r.e.i(-1, Integer.valueOf(tyaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) tyaVar.r.e.i(1, Integer.valueOf(tyaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            zf4.g(th, true);
            return tyaVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final void h(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final boolean h1(float f, float f2) {
        yu9 yu9Var = (yu9) this.b;
        xu9 j0 = yu9Var.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        yu9Var.d0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = d0e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            d0e.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void j(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final void k(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final boolean k1(View view, float f, float f2) {
        yu9 yu9Var = (yu9) this.b;
        if (yu9Var.d0 != null) {
            xu9 j0 = yu9Var.j0(f, f2);
            xu9 xu9Var = yu9Var.d0;
            if (j0 == xu9Var) {
                aw9 aw9Var = yu9Var.a;
                rd2 rd2Var = aw9Var.F;
                if (rd2Var != null) {
                    rd2Var.q0(aw9Var.E, xu9Var.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l(boolean z, float f) {
        int[] iArr;
        int round;
        tya tyaVar = (tya) this.b;
        sya syaVar = tyaVar.r;
        if (syaVar != null && tyaVar.n != null) {
            if (syaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), tyaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), tyaVar.r.c.length - 1, 0);
                int[] iArr2 = tyaVar.r.c;
                round = Math.round(bm.Y1(Math.round(((float) (length - Math.floor(length))) * tyaVar.r.d) / tyaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((tyaVar.r.a() - tyaVar.r.b()) * f) + syaVar.b());
            }
            int i = tyaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = tyaVar.f;
            if (i2 != round) {
                if (tyaVar.c(i2) != tyaVar.c(round)) {
                    bm.b4(tyaVar.e);
                }
                tyaVar.f = round;
                tyaVar.e(round, true);
                cqc cqcVar = tyaVar.n;
                if (cqcVar != null) {
                    cqcVar.a(Integer.valueOf(tyaVar.f));
                }
            }
        }
    }

    @Override
    public final vl0 l1() {
        return ((qq9) this.b).a;
    }

    @Override
    public final void m(zja zjaVar, boolean z) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final int m0() {
        sya syaVar = ((tya) this.b).r;
        if (syaVar == null) {
            return 0;
        }
        int[] iArr = syaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * syaVar.d;
        }
        return syaVar.a() - syaVar.b();
    }

    @Override
    public final boolean n1() {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null && ct9Var.a.d5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o2() {
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 10:
                gc1 gc1Var = (gc1) this.b;
                Exception exception = task.getException();
                if (exception == null) {
                    if (task.isCanceled()) {
                        gc1Var.m(null);
                        return;
                    } else {
                        gc1Var.resumeWith(task.getResult());
                        return;
                    }
                }
                gc1Var.resumeWith(new ap9(exception));
                return;
            default:
                we1.h((we1) ((wod) this.b).c, "launchApplication", task);
                return;
        }
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((k3c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k3c k3cVar = (k3c) this.b;
        Scroller scroller = k3cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            k3cVar.c.fling((int) k3cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) k3cVar.Y1, 0, Integer.MAX_VALUE);
            k3cVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq9.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k3c k3cVar = (k3c) this.b;
        Scroller scroller = k3cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        k3cVar.Z1 = Utilities.i(k3cVar.Z1 + f, k3cVar.Y1, 0.0f);
        k3cVar.Y0();
        k3cVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        lof lofVar;
        nkf b2;
        se1 se1Var = (se1) this.b;
        Bundle bundle = (Bundle) obj;
        if (jpe.j) {
            Context context = se1Var.a;
            ne4 ne4Var = se1Var.f;
            jpe jpeVar = new jpe(context, ne4Var, se1Var.c, se1Var.j, se1Var.g);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE")) {
                i = bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0);
            } else if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (z) {
                    i = 0;
                    z = true;
                } else {
                    return;
                }
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String o = ho4.o(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            jpeVar.h = b;
            iic.b(context);
            jpeVar.g = iic.a().c(z61.e).a("CAST_SENDER_SDK", new m64("proto"), rof.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                jpeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                kwb b3 = lwb.b();
                b3.a = new oq9(ne4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new vb4[]{pxd.c};
                b3.b = false;
                b3.d = (char) 8426;
                ne4Var.e(0, b3.a()).addOnSuccessListener(new kzf(jpeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                saf.h(sharedPreferences);
                ql6 ql6Var = lof.i;
                synchronized (lof.class) {
                    lofVar = lof.k;
                    if (lofVar == null) {
                        lofVar = new lof(sharedPreferences, jpeVar, packageName);
                        lof.k = lofVar;
                    }
                }
                String str = lofVar.c;
                SharedPreferences sharedPreferences2 = lofVar.b;
                HashSet hashSet = lofVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = lofVar.g;
                hashSet2.clear();
                lofVar.h = 0L;
                String str2 = lof.j;
                if (str2.equals(string) && str.equals(string2)) {
                    lofVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                nkf b4 = lof.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = lof.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    lofVar.c(hashSet3);
                    lofVar.e.post(lofVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    lofVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                lof.a(nkf.CAST_CONTEXT);
            }
        }
    }

    @Override
    public final void p(float f, float f2) {
        yu9 yu9Var = (yu9) this.b;
        xu9 j0 = yu9Var.j0(f, f2);
        xu9 xu9Var = yu9Var.d0;
        if (j0 != xu9Var) {
            xu9Var = null;
        }
        yu9Var.m0(xu9Var);
    }

    @Override
    public final void r(Bitmap bitmap) {
        ql6 ql6Var = mzf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int A = (int) ho4.A(f, 9.0f, 16.0f, 0.5f);
            float f2 = (A - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, A, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((mzf) this.b).e(0, bitmap2);
    }

    @Override
    public final void s() {
        qq9 qq9Var = (qq9) this.b;
        ct9 ct9Var = qq9Var.T;
        if (ct9Var != null) {
            ct9Var.a.b4(qq9Var.a);
        }
    }

    @Override
    public final void s2() {
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null) {
            ct9Var.a.e4();
        }
    }

    @Override
    public final boolean t(int i) {
        gwc gwcVar = ((owc) this.b).M;
        if (gwcVar == null) {
            return false;
        }
        return gwcVar.c(i);
    }

    @Override
    public final void u0() {
        yu9 yu9Var = (yu9) this.b;
        yu9Var.m0(yu9Var.d0);
    }

    @Override
    public final void v(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        cd9 x;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
            x.J(0, false, false);
            bm.g3(new m05(x, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final void w1(int i, int i2) {
        wr9 wr9Var;
        ct9 ct9Var = ((qq9) this.b).T;
        if (ct9Var != null && (wr9Var = ct9Var.a.R3) != null) {
            wr9Var.f(i, i2);
        }
    }

    @Override
    public final void y(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    public oq9(byte b) {
        this.a = b;
    }

    public oq9(ne4 ne4Var, String[] strArr) {
        this.a = (byte) 23;
        this.b = strArr;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void z() {
    }

    public oq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void O1(View view, float f, float f2) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
