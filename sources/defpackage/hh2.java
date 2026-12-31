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
public final class hh2 implements v63, e45, xc2, ut9, smf, x94, y94, mq6, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public hh2(byte b) {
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

    @Override
    public final void A() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().J(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            j41.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final int B(int i) {
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + hh2Var.B(i - 64);
        }
    }

    public final void C() {
        if (((hh2) this.c) == null) {
            this.c = new hh2((byte) 0);
        }
    }

    public final void D(do7 do7Var) {
        this.b++;
        Thread thread = new Thread(do7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(do7Var);
        thread.start();
    }

    @Override
    public final m8f D1(int i, int i2) {
        return ((y94) this.c).D1(i, i2);
    }

    public final boolean E(int i) {
        if (i >= 64) {
            C();
            return ((hh2) this.c).E(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean F() {
        return true;
    }

    public final void G(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            C();
            ((hh2) this.c).G(i - 64, z);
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
        if (!z2 && ((hh2) this.c) == null) {
            return;
        }
        C();
        ((hh2) this.c).G(0, z2);
    }

    public final boolean H(int i) {
        boolean z;
        if (i >= 64) {
            C();
            return ((hh2) this.c).H(i - 64);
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
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var != null) {
            if (hh2Var.E(0)) {
                K(63);
            }
            ((hh2) this.c).H(0);
        }
        return z;
    }

    @Override
    public final void I() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = dd8.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new d09(i, profileActivity.D0));
        }
    }

    public final void J() {
        this.b = 0L;
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var != null) {
            hh2Var.J();
        }
    }

    public final void K(int i) {
        if (i >= 64) {
            C();
            ((hh2) this.c).K(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    public final void M(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        int i2 = (j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1));
        if (i2 == 0 || j > j2) {
            sparseLongArray.put(i, j);
            if (i2 != 0 && j2 != this.b) {
                return;
            }
            String str = pjf.a;
            if (sparseLongArray.size() != 0) {
                long j3 = Long.MAX_VALUE;
                for (int i3 = 0; i3 < sparseLongArray.size(); i3++) {
                    j3 = Math.min(j3, sparseLongArray.valueAt(i3));
                }
                this.b = j3;
                return;
            }
            c85.o();
        }
    }

    @Override
    public final void O() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = gg7.w1(ProfileActivity.h1(profileActivity)).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(vu7.r(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + vu7.r(j, profileActivity.j1, false), z2).apply();
        if (j41.a(profileActivity)) {
            j41.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override
    public final void O0() {
        ((y94) this.c).O0();
    }

    @Override
    public final void Q(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                A();
            }
            if (j41.a(profileActivity)) {
                j41.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().K(this.b, i, profileActivity.j1);
        if (j41.a(profileActivity)) {
            j41.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override
    public final void S1(a3a a3aVar) {
        ((y94) this.c).S1(new f3b(this, a3aVar, a3aVar));
    }

    @Override
    public final long a(long j) {
        return ((bi2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void c(int i, int i2, byte[] bArr) {
        ((ec3) this.c).f(bArr, i, i2, false);
    }

    @Override
    public final void d(kmf kmfVar) {
        ((mpa) this.c).e.execute(new s2a(this, kmfVar, (byte) 26));
    }

    @Override
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((ec3) this.c).e(bArr, 0, i2, z);
    }

    @Override
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((ec3) this.c).f(bArr, i, i2, z);
    }

    @Override
    public final void g(int i, int i2) {
        ((mpa) this.c).e.execute(new nu(this, i, i2, (byte) 14));
    }

    @Override
    public final long g0() {
        return 0L;
    }

    @Override
    public final long getLength() {
        return ((ec3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((ec3) this.c).d - this.b;
    }

    @Override
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((mpa) this.c).k = true;
        }
        this.b = j;
        ((mpa) this.c).e.execute(new lp2(this, j, z, (byte) 3));
    }

    @Override
    public final long i() {
        return ((ec3) this.c).i() - this.b;
    }

    @Override
    public final xk8 j() {
        return xk8.d;
    }

    @Override
    public final void k(float f) {
        ((mpa) this.c).e.execute(new tu(this, f, (byte) 7));
    }

    @Override
    public final void l(int i) {
        ((ec3) this.c).a(i, false);
    }

    @Override
    public final long m(long j, long j2) {
        return ((bi2) this.c).d[(int) j];
    }

    @Override
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 12:
                if (exc instanceof pp) {
                    i = ((pp) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (mng mngVar : ((ie9) ((qqf) this.c).d).c.d) {
                    mngVar.b(j, i, null);
                }
                return;
            case 13:
                ((ibi) this.c).b.set(this.b);
                return;
            case 14:
                ((ibi) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((mqg) this.c).b).set(this.b);
                return;
        }
    }

    @Override
    public final void p() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.w5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final long q() {
        return this.b;
    }

    @Override
    public final long q0(long j) {
        return ((bi2) this.c).a;
    }

    @Override
    public final n79 r(long j) {
        bi2 bi2Var = (bi2) this.c;
        int i = (int) j;
        return new n79(bi2Var.c[i], bi2Var.b[i], null);
    }

    @Override
    public final long r0(long j, long j2) {
        return ((bi2) this.c).a;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((ec3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ec3) this.c).e(bArr, i, i2, false);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t() {
        ((ec3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((hh2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((hh2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((ds9) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void v(int i) {
        ((ec3) this.c).j(i, false);
    }

    @Override
    public final void v1() {
        ((mpa) this.c).e.execute(new d5a(this, (byte) 26));
    }

    @Override
    public final void w(MediaFormat mediaFormat) {
        ((ds9) this.c).o(mediaFormat, true);
    }

    public final void x(int i) {
        if (i >= 64) {
            hh2 hh2Var = (hh2) this.c;
            if (hh2Var != null) {
                hh2Var.x(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final long y(long j, long j2) {
        return pjf.f(((bi2) this.c).e, j + this.b, true);
    }

    @Override
    public final long z() {
        return this.b;
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void b(xk8 xk8Var) {
    }

    public hh2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public hh2(ec3 ec3Var, long j) {
        this.a = (byte) 9;
        this.c = ec3Var;
        a7i.f(ec3Var.d >= j);
        this.b = j;
    }

    public hh2(mpa mpaVar) {
        this.a = (byte) 8;
        this.c = mpaVar;
    }

    public hh2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
