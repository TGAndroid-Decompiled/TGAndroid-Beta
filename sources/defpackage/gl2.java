package defpackage;

import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.SparseLongArray;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gl2 implements gb3, za5, og2, i7a, ike, nf4, of4, a07, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public gl2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                return;
            case 3:
                this.c = new Matrix();
                return;
            case 5:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                return;
            case 11:
                this.c = new SparseLongArray();
                return;
            default:
                this.b = 0L;
                return;
        }
    }

    public final void A() {
        if (((gl2) this.c) == null) {
            this.c = new gl2((byte) 0);
        }
    }

    @Override
    public final void B(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((q5a) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final long C0(long j, long j2) {
        return ghe.f(((zl2) this.c).e, j + this.b, true);
    }

    @Override
    public final void D(MediaFormat mediaFormat) {
        ((q5a) this.c).o(mediaFormat, true);
    }

    public final void E(hy7 hy7Var) {
        this.b++;
        Thread thread = new Thread(hy7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(hy7Var);
        thread.start();
    }

    @Override
    public final z5e E0(int i, int i2) {
        return ((of4) this.c).E0(i, i2);
    }

    public final boolean F(int i) {
        if (i >= 64) {
            A();
            return ((gl2) this.c).F(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void F0(aha ahaVar) {
        ((of4) this.c).F0(new ojb(this, ahaVar, ahaVar));
    }

    public final void G(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            A();
            ((gl2) this.c).G(i - 64, z);
            return;
        }
        long j = this.b;
        if ((Long.MIN_VALUE & j) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            K(i);
        } else {
            x(i);
        }
        if (!z2 && ((gl2) this.c) == null) {
            return;
        }
        A();
        ((gl2) this.c).G(0, z2);
    }

    public final boolean H(int i) {
        boolean z;
        if (i >= 64) {
            A();
            return ((gl2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        if ((j2 & j) != 0) {
            z = true;
        } else {
            z = false;
        }
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var != null) {
            if (gl2Var.F(0)) {
                K(63);
            }
            ((gl2) this.c).H(0);
        }
        return z;
    }

    @Override
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    public final void J() {
        this.b = 0L;
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var != null) {
            gl2Var.J();
        }
    }

    public final void K(int i) {
        if (i >= 64) {
            A();
            ((gl2) this.c).K(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        int i2 = (j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1));
        if (i2 == 0 || j > j2) {
            sparseLongArray.put(i, j);
            if (i2 != 0 && j2 != this.b) {
                return;
            }
            String str = ghe.a;
            if (sparseLongArray.size() != 0) {
                long j3 = Long.MAX_VALUE;
                for (int i3 = 0; i3 < sparseLongArray.size(); i3++) {
                    j3 = Math.min(j3, sparseLongArray.valueAt(i3));
                }
                this.b = j3;
                return;
            }
            ye5.p();
        }
    }

    @Override
    public final dk9 N(long j) {
        zl2 zl2Var = (zl2) this.c;
        int i = (int) j;
        return new dk9(zl2Var.c[i], zl2Var.b[i], null);
    }

    @Override
    public final long R1() {
        return 0L;
    }

    @Override
    public final void S() {
        ((of4) this.c).S();
    }

    @Override
    public final long Z1(long j) {
        return ((zl2) this.c).a;
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((pg3) this.c).e(bArr, i, i2, false);
    }

    @Override
    public final long b2(long j, long j2) {
        return ((zl2) this.c).a;
    }

    @Override
    public final void c(ake akeVar) {
        ((k5b) this.c).e.execute(new tja(this, akeVar, (byte) 24));
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((pg3) this.c).d(bArr, 0, i2, z);
    }

    @Override
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((pg3) this.c).e(bArr, i, i2, z);
    }

    @Override
    public final long f(long j) {
        return ((zl2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final long g() {
        return this.b;
    }

    @Override
    public final long getLength() {
        return ((pg3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((pg3) this.c).d - this.b;
    }

    @Override
    public final long h() {
        return ((pg3) this.c).h() - this.b;
    }

    @Override
    public final void i(int i, int i2) {
        ((k5b) this.c).e.execute(new av(this, i, i2, (byte) 14));
    }

    @Override
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((k5b) this.c).k = true;
        }
        this.b = j;
        ((k5b) this.c).e.execute(new ot2(this, j, z, (byte) 3));
    }

    @Override
    public final jw8 k() {
        return jw8.d;
    }

    @Override
    public final void l(float f) {
        ((k5b) this.c).e.execute(new gv(this, f, (byte) 7));
    }

    @Override
    public final void m(int i) {
        ((pg3) this.c).a(i, false);
    }

    @Override
    public final void n() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.w5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final long o() {
        return this.b;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 12:
                if (exc instanceof aq) {
                    i = ((aq) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (vlf vlfVar : ((fr9) ((nof) this.c).d).c.d) {
                    vlfVar.b(j, i, null);
                }
                return;
            case 13:
                ((t9h) this.c).b.set(this.b);
                return;
            case 14:
                ((t9h) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((l8b) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            x51.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final void q0() {
        ((k5b) this.c).e.execute(new yja(this, (byte) 24));
    }

    @Override
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle j2 = qz6.j(j, "dialog_id");
            j2.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new nc9(j2, profileActivity.D0));
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((pg3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((pg3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final void s() {
        ((pg3) this.c).f = 0;
    }

    @Override
    public final long t(long j, long j2) {
        return ((zl2) this.c).d[(int) j];
    }

    @Override
    public final boolean t1() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((gl2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((gl2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(int i) {
        ((pg3) this.c).j(i, false);
    }

    @Override
    public final void v() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = kq7.w1(ProfileActivity.h1(profileActivity)).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(c58.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + c58.p(j, profileActivity.j1, false), z2).apply();
        if (x51.a(profileActivity)) {
            x51.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override
    public final void w(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                p();
            }
            if (x51.a(profileActivity)) {
                x51.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (x51.a(profileActivity)) {
            x51.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final void x(int i) {
        if (i >= 64) {
            gl2 gl2Var = (gl2) this.c;
            if (gl2Var != null) {
                gl2Var.x(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final long y(long j, long j2) {
        return 0L;
    }

    public final int z(int i) {
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + gl2Var.z(i - 64);
        }
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void a(jw8 jw8Var) {
    }

    public gl2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public gl2(pg3 pg3Var, long j) {
        this.a = (byte) 9;
        this.c = pg3Var;
        i4h.f(pg3Var.d >= j);
        this.b = j;
    }

    public gl2(k5b k5bVar) {
        this.a = (byte) 8;
        this.c = k5bVar;
    }

    public gl2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
