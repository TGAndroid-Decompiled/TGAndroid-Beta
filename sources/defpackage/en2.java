package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class en2 implements spa, ju2, tlc, vjb, z31, zda, k2d, ve2, b50, a63, nm6 {
    public final byte a;
    public static final en2 b = new en2((byte) 1);
    public static final en2 c = new en2((byte) 2);
    public static final en2 d = new en2((byte) 3);
    public static final qqa e = new qqa(null, null, null, null, null);
    public static final en2 f = new en2((byte) 5);
    public static final en2 h = new en2((byte) 6);
    public static final en2 n = new en2((byte) 7);
    public static final en2 r = new en2((byte) 8);
    public static final en2 s = new en2((byte) 9);
    public static final en2 w = new en2((byte) 10);
    public static final en2 x = new en2((byte) 11);
    public static final en2 y = new en2((byte) 12);
    public static final en2 H = new en2((byte) 13);

    public en2(byte b2) {
        this.a = b2;
    }

    public static byte[] s(uz5 uz5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(uz5Var.size());
        Iterator<E> it = uz5Var.iterator();
        while (it.hasNext()) {
            k83 k83Var = (k83) it.next();
            Bundle a = k83Var.a();
            Bitmap bitmap = k83Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                nif.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(k83.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static void w(rde rdeVar, vj6 vj6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        lf4[] lf4VarArr;
        IInterface kpdVar;
        IInterface kpdVar2;
        synchronized (rdeVar.G) {
            fce fceVar = (fce) rdeVar.G.remove(vj6Var);
            if (fceVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            lf4 lf4Var = null;
            fceVar.b.k().b = null;
            if (z) {
                ycf ycfVar = rdeVar.B;
                if (ycfVar == null) {
                    lf4VarArr = null;
                } else {
                    lf4VarArr = ycfVar.b;
                }
                if (lf4VarArr != null) {
                    int length = lf4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        lf4 lf4Var2 = lf4VarArr[i];
                        if ("location_updates_with_callback".equals(lf4Var2.a)) {
                            lf4Var = lf4Var2;
                            break;
                        }
                        i++;
                    }
                    if (lf4Var != null && lf4Var.b() >= 1) {
                        zsf zsfVar = (zsf) rdeVar.k();
                        dae daeVar = new dae(Boolean.TRUE, taskCompletionSource);
                        Parcel R = zsfVar.R();
                        int i2 = t6e.a;
                        R.writeInt(1);
                        int r2 = hkf.r(R, 20293);
                        hkf.q(R, 1, 4);
                        R.writeInt(2);
                        hkf.f(R, 3, fceVar);
                        hkf.s(R, r2);
                        t6e.c(R, daeVar);
                        zsfVar.V(R, 89);
                    }
                }
                zsf zsfVar2 = (zsf) rdeVar.k();
                pae paeVar = new pae(taskCompletionSource);
                int i3 = fce.c;
                IInterface queryLocalInterface = fceVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof b1g) {
                    kpdVar = (b1g) queryLocalInterface;
                } else {
                    kpdVar = new kpd(fceVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = paeVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof hif) {
                    kpdVar2 = (hif) queryLocalInterface2;
                } else {
                    kpdVar2 = new kpd(paeVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = zsfVar2.R();
                int i4 = t6e.a;
                R2.writeInt(1);
                int r3 = hkf.r(R2, 20293);
                hkf.q(R2, 1, 4);
                R2.writeInt(2);
                hkf.f(R2, 5, kpdVar.asBinder());
                hkf.f(R2, 6, kpdVar2.asBinder());
                hkf.s(R2, r3);
                zsfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void C0(a41 a41Var, k31 k31Var, l31 l31Var, fx fxVar) {
        j7b j7bVar = new j7b(a41Var, a41.IN_OUT_OFFSET_Y, a41Var.getHeight());
        j7bVar.m.a(0.8f);
        j7bVar.m.b(400.0f);
        j7bVar.a(new ey0(l31Var, (byte) 2));
        j7bVar.b(new x31(fxVar, a41Var, (byte) 0));
        j7bVar.h();
        k31Var.run();
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        synchronized (i3e.a) {
            Object obj = i3e.b;
            synchronized (obj) {
                if (i3e.c) {
                    return;
                }
                long b2 = i3e.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    i3e.d = b2;
                    i3e.c = true;
                }
            }
        }
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final Object c() {
        return e;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final Exception d(Status status) {
        return nce.a(status);
    }

    @Override
    public final void e(Object obj, mrc mrcVar) {
        byte[] bytes = j86.d.b(qqa.Companion.serializer(), (qqa) obj).getBytes(sm1.a);
        bytes.getClass();
        mrcVar.a.write(bytes);
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final Object f(FileInputStream fileInputStream) {
        try {
            j86 j86Var = j86.d;
            String str = new String(wge.b(fileInputStream), sm1.a);
            e4g e4gVar = j86Var.b;
            return (qqa) j86Var.a(qqa.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final void j(a41 a41Var, k31 k31Var, rt0 rt0Var, r72 r72Var) {
        a41Var.setInOutOffset(a41Var.getMeasuredHeight());
        r72Var.accept(Float.valueOf(a41Var.getTranslationY()));
        j7b j7bVar = new j7b((Object) a41Var, a41.IN_OUT_OFFSET_Y, 0.0f);
        j7bVar.m.a(0.8f);
        j7bVar.m.b(400.0f);
        j7bVar.a(new y31(a41Var, rt0Var, (byte) 0));
        j7bVar.b(new x31(r72Var, a41Var, (byte) 1));
        j7bVar.h();
        k31Var.run();
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        return new sm6();
    }

    @Override
    public final h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 5:
                return new bv7(pp2Var.H(av7.class));
            default:
                return new av7(pp2Var.e(kde.class));
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void finish() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l(float f2) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void u(yk3 yk3Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final int o(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
