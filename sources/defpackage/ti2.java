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
public final class ti2 implements j83, x65, ge2, zx9, taf, xb4, yb4, ct6, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public ti2(byte b) {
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

    public final int A(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + ti2Var.A(i - 64);
        }
    }

    @Override
    public final long B() {
        return this.b;
    }

    @Override
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final cb9 D(long j) {
        mj2 mj2Var = (mj2) this.c;
        int i = (int) j;
        return new cb9(mj2Var.c[i], mj2Var.b[i], null);
    }

    public final void E() {
        if (((ti2) this.c) == null) {
            this.c = new ti2((byte) 0);
        }
    }

    public final void F(dr7 dr7Var) {
        this.b++;
        Thread thread = new Thread(dr7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(dr7Var);
        thread.start();
    }

    @Override
    public final boolean F0() {
        return true;
    }

    public final boolean G(int i) {
        if (i >= 64) {
            E();
            return ((ti2) this.c).G(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void H(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            E();
            ((ti2) this.c).H(i - 64, z);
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
            a(i);
        }
        if (!z2 && ((ti2) this.c) == null) {
            return;
        }
        E();
        ((ti2) this.c).H(0, z2);
    }

    public final boolean I(int i) {
        boolean z;
        if (i >= 64) {
            E();
            return ((ti2) this.c).I(i - 64);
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
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            if (ti2Var.G(0)) {
                K(63);
            }
            ((ti2) this.c).I(0);
        }
        return z;
    }

    @Override
    public final void I0() {
        ((jua) this.c).e.execute(new i7a(this, (byte) 27));
    }

    public final void J() {
        this.b = 0L;
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            ti2Var.J();
        }
    }

    public final void K(int i) {
        if (i >= 64) {
            E();
            ((ti2) this.c).K(i - 64);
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
            String str = t7f.a;
            if (sparseLongArray.size() != 0) {
                long j3 = Long.MAX_VALUE;
                for (int i3 = 0; i3 < sparseLongArray.size(); i3++) {
                    j3 = Math.min(j3, sparseLongArray.valueAt(i3));
                }
                this.b = j3;
                return;
            }
            ua5.n();
        }
    }

    @Override
    public final long L0() {
        return 0L;
    }

    @Override
    public final long M0(long j) {
        return ((mj2) this.c).a;
    }

    @Override
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override
    public final axe X0(int i, int i2) {
        return ((yb4) this.c).X0(i, i2);
    }

    @Override
    public final void Z0(f7a f7aVar) {
        ((yb4) this.c).Z0(new k8b(this, f7aVar, f7aVar));
    }

    public final void a(int i) {
        if (i >= 64) {
            ti2 ti2Var = (ti2) this.c;
            if (ti2Var != null) {
                ti2Var.a(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final long b(long j) {
        return ((mj2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void d(laf lafVar) {
        ((jua) this.c).e.execute(new mda(this, lafVar, (byte) 21));
    }

    @Override
    public final void e(int i, int i2, byte[] bArr) {
        ((sd3) this.c).i(bArr, i, i2, false);
    }

    @Override
    public final void f(int i, int i2) {
        ((jua) this.c).e.execute(new mu(this, i, i2, (byte) 14));
    }

    @Override
    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).g(bArr, 0, i2, z);
    }

    @Override
    public final long getLength() {
        return ((sd3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((sd3) this.c).d - this.b;
    }

    @Override
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((jua) this.c).k = true;
        }
        this.b = j;
        ((jua) this.c).e.execute(new zq2(this, j, z, (byte) 3));
    }

    @Override
    public final long h1(long j, long j2) {
        return ((mj2) this.c).a;
    }

    @Override
    public final boolean i(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).i(bArr, i, i2, z);
    }

    @Override
    public final zn8 j() {
        return zn8.d;
    }

    @Override
    public final void k(float f) {
        ((jua) this.c).e.execute(new su(this, f, (byte) 7));
    }

    @Override
    public final long l() {
        return ((sd3) this.c).l() - this.b;
    }

    @Override
    public final void m(int i) {
        ((sd3) this.c).a(i, false);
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
    public final void n0() {
        ((yb4) this.c).n0();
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
                if (exc instanceof np) {
                    i = ((np) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (dcg dcgVar : ((ai9) ((y7g) this.c).d).c.d) {
                    dcgVar.b(j, i, null);
                }
                return;
            case 13:
                ((b0i) this.c).b.set(this.b);
                return;
            case 14:
                ((b0i) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((uyh) this.c).b).set(this.b);
                return;
        }
    }

    @Override
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            u41.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override
    public final long p0(long j, long j2) {
        return t7f.f(((mj2) this.c).e, j + this.b, true);
    }

    @Override
    public final long q(long j, long j2) {
        return ((mj2) this.c).d[(int) j];
    }

    @Override
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = ss6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new r39(k, profileActivity.D0));
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((sd3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((sd3) this.c).g(bArr, i, i2, false);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t() {
        ((sd3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((ti2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((ti2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((iw9) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void v(int i) {
        ((sd3) this.c).h(i, false);
    }

    @Override
    public final void w() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = gj7.w1(ProfileActivity.h1(profileActivity)).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(xx7.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + xx7.p(j, profileActivity.j1, false), z2).apply();
        if (u41.a(profileActivity)) {
            u41.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override
    public final long x(long j, long j2) {
        return 0L;
    }

    @Override
    public final void y(MediaFormat mediaFormat) {
        ((iw9) this.c).o(mediaFormat, true);
    }

    @Override
    public final void z(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                p();
            }
            if (u41.a(profileActivity)) {
                u41.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (u41.a(profileActivity)) {
            u41.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void c(zn8 zn8Var) {
    }

    public ti2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public ti2(sd3 sd3Var, long j) {
        this.a = (byte) 9;
        this.c = sd3Var;
        evh.f(sd3Var.d >= j);
        this.b = j;
    }

    public ti2(jua juaVar) {
        this.a = (byte) 8;
        this.c = juaVar;
    }

    public ti2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
