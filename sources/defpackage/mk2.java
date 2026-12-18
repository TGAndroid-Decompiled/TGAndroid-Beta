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
public final class mk2 implements ka3, w95, tf2, b6a, syc, qe4, re4, xy6, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public mk2(byte b) {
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
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override
    public final void B(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.j1, null)) {
                q();
            }
            if (d51.a(profileActivity)) {
                d51.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.v7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (d51.a(profileActivity)) {
            d51.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.h4();
        profileActivity.t4(true);
    }

    @Override
    public final long C(long j, long j2) {
        return 0L;
    }

    public final void D() {
        if (((mk2) this.c) == null) {
            this.c = new mk2((byte) 0);
        }
    }

    public final void E(ax7 ax7Var) {
        this.b++;
        Thread thread = new Thread(ax7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ax7Var);
        thread.start();
    }

    @Override
    public final void E0() {
        ((re4) this.c).E0();
    }

    public final boolean F(int i) {
        if (i >= 64) {
            D();
            return ((mk2) this.c).F(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void G(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            D();
            ((mk2) this.c).G(i - 64, z);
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
            J(i);
        } else {
            x(i);
        }
        if (!z2 && ((mk2) this.c) == null) {
            return;
        }
        D();
        ((mk2) this.c).G(0, z2);
    }

    @Override
    public final boolean G0() {
        return true;
    }

    public final boolean H(int i) {
        boolean z;
        if (i >= 64) {
            D();
            return ((mk2) this.c).H(i - 64);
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
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var != null) {
            if (mk2Var.F(0)) {
                J(63);
            }
            ((mk2) this.c).H(0);
        }
        return z;
    }

    public final void I() {
        this.b = 0L;
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var != null) {
            mk2Var.I();
        }
    }

    @Override
    public final rkc I1(int i, int i2) {
        return ((re4) this.c).I1(i, i2);
    }

    public final void J(int i) {
        if (i >= 64) {
            D();
            ((mk2) this.c).J(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    public final void K(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        int i2 = (j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1));
        if (i2 == 0 || j > j2) {
            sparseLongArray.put(i, j);
            if (i2 != 0 && j2 != this.b) {
                return;
            }
            String str = ovc.a;
            if (sparseLongArray.size() != 0) {
                long j3 = Long.MAX_VALUE;
                for (int i3 = 0; i3 < sparseLongArray.size(); i3++) {
                    j3 = Math.min(j3, sparseLongArray.valueAt(i3));
                }
                this.b = j3;
                return;
            }
            wd5.o();
        }
    }

    @Override
    public final long M(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final oi9 O(long j) {
        fl2 fl2Var = (fl2) this.c;
        int i = (int) j;
        return new oi9(fl2Var.c[i], fl2Var.b[i], null);
    }

    @Override
    public final long O0() {
        return 0L;
    }

    @Override
    public final void S1(sfa sfaVar) {
        ((re4) this.c).S1(new xhb(this, sfaVar, sfaVar));
    }

    @Override
    public final void a() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.q5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void c(kyc kycVar) {
        ((v3b) this.c).e.execute(new gka(this, kycVar, (byte) 18));
    }

    @Override
    public final long d(long j) {
        return ((fl2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void e(int i, int i2, byte[] bArr) {
        ((tf3) this.c).l(bArr, i, i2, false);
    }

    @Override
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((tf3) this.c).f(bArr, 0, i2, z);
    }

    @Override
    public final void g(int i, int i2) {
        ((v3b) this.c).e.execute(new cu(this, i, i2, (byte) 15));
    }

    @Override
    public final void g0() {
        ((v3b) this.c).e.execute(new cla(this, (byte) 21));
    }

    @Override
    public final long getLength() {
        return ((tf3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((tf3) this.c).d - this.b;
    }

    @Override
    public final long h() {
        return this.b;
    }

    @Override
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((v3b) this.c).k = true;
        }
        this.b = j;
        ((v3b) this.c).e.execute(new ts2(this, j, z, (byte) 3));
    }

    @Override
    public final bv8 j() {
        return bv8.d;
    }

    @Override
    public final void k(float f) {
        ((v3b) this.c).e.execute(new iu(this, f, (byte) 7));
    }

    @Override
    public final boolean l(byte[] bArr, int i, int i2, boolean z) {
        return ((tf3) this.c).l(bArr, i, i2, z);
    }

    @Override
    public final long m() {
        return ((tf3) this.c).m() - this.b;
    }

    @Override
    public final void n(int i) {
        ((tf3) this.c).a(i, false);
    }

    @Override
    public final long n0(long j, long j2) {
        return ovc.f(((fl2) this.c).e, j + this.b, true);
    }

    @Override
    public final long n1(long j) {
        return ((fl2) this.c).a;
    }

    @Override
    public final long o(long j, long j2) {
        return ((fl2) this.c).d[(int) j];
    }

    @Override
    public final long o1(long j, long j2) {
        return ((fl2) this.c).a;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 12:
                if (exc instanceof cp) {
                    i = ((cp) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (a0e a0eVar : ((tp9) ((r2e) this.c).d).c.d) {
                    a0eVar.b(j, i, null);
                }
                return;
            case 13:
                ((aof) this.c).b.set(this.b);
                return;
            case 14:
                ((aof) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((jzf) this.c).b).set(this.b);
                return;
        }
    }

    @Override
    public final long p() {
        return this.b;
    }

    @Override
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            d51.A(profileActivity, z, null).j();
        }
        profileActivity.h4();
        profileActivity.t4(true);
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((tf3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((tf3) this.c).f(bArr, i, i2, false);
    }

    @Override
    public final void s() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = ny6.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new za9(i, profileActivity.D0));
        }
    }

    @Override
    public final void t() {
        ((tf3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((mk2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((mk2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((k4a) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void v(int i) {
        ((tf3) this.c).h(i, false);
    }

    @Override
    public final void w() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = ep7.s1(ProfileActivity.h1(profileActivity)).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(t38.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t38.p(j, profileActivity.j1, false), z2).apply();
        if (d51.a(profileActivity)) {
            d51.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    public final void x(int i) {
        if (i >= 64) {
            mk2 mk2Var = (mk2) this.c;
            if (mk2Var != null) {
                mk2Var.x(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final void y(MediaFormat mediaFormat) {
        ((k4a) this.c).n(mediaFormat, true);
    }

    public final int z(int i) {
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + mk2Var.z(i - 64);
        }
    }

    @Override
    public final void Z() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void b(bv8 bv8Var) {
    }

    public mk2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public mk2(tf3 tf3Var, long j) {
        this.a = (byte) 9;
        this.c = tf3Var;
        nif.f(tf3Var.d >= j);
        this.b = j;
    }

    public mk2(v3b v3bVar) {
        this.a = (byte) 8;
        this.c = v3bVar;
    }

    public mk2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
