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
public final class fo2 implements jqa, kv2, pmc, ukb, x41, oea, j3d, wf2, b60, c73, tn6 {
    public final byte a;
    public static final fo2 b = new fo2((byte) 1);
    public static final fo2 c = new fo2((byte) 2);
    public static final fo2 d = new fo2((byte) 3);
    public static final hra e = new hra(null, null, null, null, null);
    public static final fo2 f = new fo2((byte) 5);
    public static final fo2 h = new fo2((byte) 6);
    public static final fo2 n = new fo2((byte) 7);
    public static final fo2 r = new fo2((byte) 8);
    public static final fo2 s = new fo2((byte) 9);
    public static final fo2 w = new fo2((byte) 10);
    public static final fo2 x = new fo2((byte) 11);
    public static final fo2 y = new fo2((byte) 12);
    public static final fo2 H = new fo2((byte) 13);

    public fo2(byte b2) {
        this.a = b2;
    }

    public static byte[] u(x06 x06Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(x06Var.size());
        Iterator<E> it = x06Var.iterator();
        while (it.hasNext()) {
            m93 m93Var = (m93) it.next();
            Bundle a = m93Var.a();
            Bitmap bitmap = m93Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                tjf.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(m93.x, byteArrayOutputStream.toByteArray());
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

    public static void x(zee zeeVar, cl6 cl6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        ng4[] ng4VarArr;
        IInterface pqdVar;
        IInterface pqdVar2;
        synchronized (zeeVar.G) {
            nde ndeVar = (nde) zeeVar.G.remove(cl6Var);
            if (ndeVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ng4 ng4Var = null;
            ndeVar.b.k().b = null;
            if (z) {
                cef cefVar = zeeVar.B;
                if (cefVar == null) {
                    ng4VarArr = null;
                } else {
                    ng4VarArr = cefVar.b;
                }
                if (ng4VarArr != null) {
                    int length = ng4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ng4 ng4Var2 = ng4VarArr[i];
                        if ("location_updates_with_callback".equals(ng4Var2.a)) {
                            ng4Var = ng4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ng4Var != null && ng4Var.b() >= 1) {
                        duf dufVar = (duf) zeeVar.k();
                        kbe kbeVar = new kbe(Boolean.TRUE, taskCompletionSource);
                        Parcel R = dufVar.R();
                        int i2 = z7e.a;
                        R.writeInt(1);
                        int r2 = nlf.r(R, 20293);
                        nlf.q(R, 1, 4);
                        R.writeInt(2);
                        nlf.f(R, 3, ndeVar);
                        nlf.s(R, r2);
                        z7e.c(R, kbeVar);
                        dufVar.V(R, 89);
                    }
                }
                duf dufVar2 = (duf) zeeVar.k();
                wbe wbeVar = new wbe(taskCompletionSource);
                int i3 = nde.c;
                IInterface queryLocalInterface = ndeVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof e2g) {
                    pqdVar = (e2g) queryLocalInterface;
                } else {
                    pqdVar = new pqd(ndeVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = wbeVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof ljf) {
                    pqdVar2 = (ljf) queryLocalInterface2;
                } else {
                    pqdVar2 = new pqd(wbeVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = dufVar2.R();
                int i4 = z7e.a;
                R2.writeInt(1);
                int r3 = nlf.r(R2, 20293);
                nlf.q(R2, 1, 4);
                R2.writeInt(2);
                nlf.f(R2, 5, pqdVar.asBinder());
                nlf.f(R2, 6, pqdVar2.asBinder());
                nlf.s(R2, r3);
                dufVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final void a() {
        synchronized (t4e.a) {
            Object obj = t4e.b;
            synchronized (obj) {
                if (t4e.c) {
                    return;
                }
                long b2 = t4e.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    t4e.d = b2;
                    t4e.c = true;
                }
            }
        }
    }

    @Override
    public final boolean a0() {
        return false;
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
    public final Object c() {
        return e;
    }

    @Override
    public final Exception d(Status status) {
        return aee.a(status);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(Object obj, lsc lscVar) {
        byte[] bytes = o96.d.b(hra.Companion.serializer(), (hra) obj).getBytes(on1.a);
        bytes.getClass();
        lscVar.a.write(bytes);
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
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
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final void g(y41 y41Var, i41 i41Var, pu0 pu0Var, m82 m82Var) {
        y41Var.setInOutOffset(y41Var.getMeasuredHeight());
        m82Var.accept(Float.valueOf(y41Var.getTranslationY()));
        h8b h8bVar = new h8b((Object) y41Var, y41.IN_OUT_OFFSET_Y, 0.0f);
        h8bVar.m.a(0.8f);
        h8bVar.m.b(400.0f);
        h8bVar.a(new w41(y41Var, pu0Var, (byte) 0));
        h8bVar.b(new v41(m82Var, y41Var, (byte) 1));
        h8bVar.h();
        i41Var.run();
    }

    @Override
    public final g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return new yn6();
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            o96 o96Var = o96.d;
            String str = new String(eie.b(fileInputStream), on1.a);
            h5g h5gVar = o96Var.b;
            return (hra) o96Var.a(hra.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void p(y41 y41Var, i41 i41Var, j41 j41Var, gy gyVar) {
        h8b h8bVar = new h8b(y41Var, y41.IN_OUT_OFFSET_Y, y41Var.getHeight());
        h8bVar.m.a(0.8f);
        h8bVar.m.b(400.0f);
        h8bVar.a(new cz0(j41Var, (byte) 2));
        h8bVar.b(new v41(gyVar, y41Var, (byte) 0));
        h8bVar.h();
        i41Var.run();
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 5:
                return new yv7(pq2Var.H(xv7.class));
            default:
                return new xv7(pq2Var.c(see.class));
        }
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void Q0() {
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
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K(am3 am3Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r(float f2) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
