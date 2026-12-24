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
public final class ho2 implements jra, mv2, xnc, tlb, z41, ofa, u4d, xf2, b60, e73, wn6 {
    public final byte a;
    public static final ho2 b = new ho2((byte) 1);
    public static final ho2 c = new ho2((byte) 2);
    public static final ho2 d = new ho2((byte) 3);
    public static final hsa e = new hsa(null, null, null, null, null);
    public static final ho2 f = new ho2((byte) 5);
    public static final ho2 h = new ho2((byte) 6);
    public static final ho2 n = new ho2((byte) 7);
    public static final ho2 r = new ho2((byte) 8);
    public static final ho2 s = new ho2((byte) 9);
    public static final ho2 w = new ho2((byte) 10);
    public static final ho2 x = new ho2((byte) 11);
    public static final ho2 y = new ho2((byte) 12);
    public static final ho2 H = new ho2((byte) 13);

    public ho2(byte b2) {
        this.a = b2;
    }

    public static byte[] u(b16 b16Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(b16Var.size());
        Iterator<E> it = b16Var.iterator();
        while (it.hasNext()) {
            o93 o93Var = (o93) it.next();
            Bundle a = o93Var.a();
            Bitmap bitmap = o93Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                alf.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(o93.x, byteArrayOutputStream.toByteArray());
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

    public static void x(ige igeVar, el6 el6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        pg4[] pg4VarArr;
        IInterface yrdVar;
        IInterface yrdVar2;
        synchronized (igeVar.G) {
            wee weeVar = (wee) igeVar.G.remove(el6Var);
            if (weeVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            pg4 pg4Var = null;
            weeVar.b.k().b = null;
            if (z) {
                lff lffVar = igeVar.B;
                if (lffVar == null) {
                    pg4VarArr = null;
                } else {
                    pg4VarArr = lffVar.b;
                }
                if (pg4VarArr != null) {
                    int length = pg4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        pg4 pg4Var2 = pg4VarArr[i];
                        if ("location_updates_with_callback".equals(pg4Var2.a)) {
                            pg4Var = pg4Var2;
                            break;
                        }
                        i++;
                    }
                    if (pg4Var != null && pg4Var.b() >= 1) {
                        mvf mvfVar = (mvf) igeVar.k();
                        sce sceVar = new sce(Boolean.TRUE, taskCompletionSource);
                        Parcel R = mvfVar.R();
                        int i2 = i9e.a;
                        R.writeInt(1);
                        int r2 = umf.r(R, 20293);
                        umf.q(R, 1, 4);
                        R.writeInt(2);
                        umf.f(R, 3, weeVar);
                        umf.s(R, r2);
                        i9e.c(R, sceVar);
                        mvfVar.V(R, 89);
                    }
                }
                mvf mvfVar2 = (mvf) igeVar.k();
                ede edeVar = new ede(taskCompletionSource);
                int i3 = wee.c;
                IInterface queryLocalInterface = weeVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof n3g) {
                    yrdVar = (n3g) queryLocalInterface;
                } else {
                    yrdVar = new yrd(weeVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = edeVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof ukf) {
                    yrdVar2 = (ukf) queryLocalInterface2;
                } else {
                    yrdVar2 = new yrd(edeVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = mvfVar2.R();
                int i4 = i9e.a;
                R2.writeInt(1);
                int r3 = umf.r(R2, 20293);
                umf.q(R2, 1, 4);
                R2.writeInt(2);
                umf.f(R2, 5, yrdVar.asBinder());
                umf.f(R2, 6, yrdVar2.asBinder());
                umf.s(R2, r3);
                mvfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final void a() {
        synchronized (x5e.a) {
            Object obj = x5e.b;
            synchronized (obj) {
                if (x5e.c) {
                    return;
                }
                long b2 = x5e.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    x5e.d = b2;
                    x5e.c = true;
                }
            }
        }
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
    public final boolean b0() {
        return false;
    }

    @Override
    public final Object c() {
        return e;
    }

    @Override
    public final Exception d(Status status) {
        return efe.a(status);
    }

    @Override
    public final void e(Object obj, utc utcVar) {
        byte[] bytes = r96.d.b(hsa.Companion.serializer(), (hsa) obj).getBytes(qn1.a);
        bytes.getClass();
        utcVar.a.write(bytes);
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override
    public final void g(a51 a51Var, k41 k41Var, qu0 qu0Var, o82 o82Var) {
        a51Var.setInOutOffset(a51Var.getMeasuredHeight());
        o82Var.accept(Float.valueOf(a51Var.getTranslationY()));
        g9b g9bVar = new g9b((Object) a51Var, a51.IN_OUT_OFFSET_Y, 0.0f);
        g9bVar.m.a(0.8f);
        g9bVar.m.b(400.0f);
        g9bVar.a(new y41(a51Var, qu0Var, (byte) 0));
        g9bVar.b(new x41(o82Var, a51Var, (byte) 1));
        g9bVar.h();
        k41Var.run();
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return new bo6();
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            r96 r96Var = r96.d;
            String str = new String(mje.b(fileInputStream), qn1.a);
            q6g q6gVar = r96Var.b;
            return (hsa) r96Var.a(hsa.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void p(a51 a51Var, k41 k41Var, l41 l41Var, gy gyVar) {
        g9b g9bVar = new g9b(a51Var, a51.IN_OUT_OFFSET_Y, a51Var.getHeight());
        g9bVar.m.a(0.8f);
        g9bVar.m.b(400.0f);
        g9bVar.a(new dz0(l41Var, (byte) 2));
        g9bVar.b(new x41(gyVar, a51Var, (byte) 0));
        g9bVar.h();
        k41Var.run();
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 5:
                return new mw7(rq2Var.H(lw7.class));
            default:
                return new lw7(rq2Var.c(bge.class));
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void finish() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void K(cm3 cm3Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void r(float f2) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
