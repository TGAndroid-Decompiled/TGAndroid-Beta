package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class oi2 implements i83, de2, xu9, fa4, ga4, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public oi2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                return;
            case 3:
            default:
                this.b = 0L;
                return;
            case 4:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                return;
        }
    }

    public final boolean A(int i) {
        boolean z;
        if (i >= 64) {
            u();
            return ((oi2) this.c).A(i - 64);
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
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            if (oi2Var.y(0)) {
                D(63);
            }
            ((oi2) this.c).A(0);
        }
        return z;
    }

    @Override
    public final void B() {
        ((ga4) this.c).B();
    }

    public final void C() {
        this.b = 0L;
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            oi2Var.C();
        }
    }

    public final void D(int i) {
        if (i >= 64) {
            u();
            ((oi2) this.c).D(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final long Q() {
        return 0L;
    }

    @Override
    public final long W(long j) {
        return ((hj2) this.c).a;
    }

    @Override
    public final long Y(long j, long j2) {
        return ((hj2) this.c).a;
    }

    public final void a(int i) {
        if (i >= 64) {
            oi2 oi2Var = (oi2) this.c;
            if (oi2Var != null) {
                oi2Var.a(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((bd3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((bd3) this.c).c(bArr, 0, i2, z);
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((bd3) this.c).d(bArr, i, i2, z);
    }

    @Override
    public final long e() {
        return ((bd3) this.c).e() - this.b;
    }

    @Override
    public final u7c e0(int i, int i2) {
        return ((ga4) this.c).e0(i, i2);
    }

    @Override
    public final long f(long j) {
        return ((hj2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void g(int i) {
        ((bd3) this.c).a(i, false);
    }

    @Override
    public final long getLength() {
        return ((bd3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((bd3) this.c).d - this.b;
    }

    @Override
    public final void h() {
        ((bd3) this.c).f = 0;
    }

    @Override
    public final void i() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.n5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void j() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            b41.A(profileActivity, z, null).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    @Override
    public final long k(long j, long j2) {
        return ((hj2) this.c).d[(int) j];
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((mt9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void m0(j4a j4aVar) {
        ((ga4) this.c).m0(new w5b(this, j4aVar, j4aVar));
    }

    @Override
    public final void n(int i) {
        ((bd3) this.c).l(i, false);
    }

    @Override
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 9:
                if (exc instanceof no) {
                    i = ((no) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (fld fldVar : ((ef9) ((xs9) this.c).d).c.d) {
                    fldVar.b(j, i, null);
                }
                return;
            case 10:
                ((h9f) this.c).b.set(this.b);
                return;
            case 11:
                ((h9f) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((pib) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = my6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new i09(k, profileActivity.A0));
        }
    }

    @Override
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = yg7.s1(ProfileActivity.V0(profileActivity)).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(eu7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + eu7.p(j, profileActivity.g1, false), z2).apply();
        if (b41.a(profileActivity)) {
            b41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override
    public final void r(MediaFormat mediaFormat) {
        ((mt9) this.c).n(mediaFormat, true);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((bd3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((bd3) this.c).c(bArr, i, i2, false);
    }

    @Override
    public final void s(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                j();
            }
            if (b41.a(profileActivity)) {
                b41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.Z6;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (b41.a(profileActivity)) {
            b41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    public final int t(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + oi2Var.t(i - 64);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((oi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((oi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u() {
        if (((oi2) this.c) == null) {
            this.c = new oi2((byte) 0);
        }
    }

    @Override
    public final w79 v(long j) {
        hj2 hj2Var = (hj2) this.c;
        int i = (int) j;
        return new w79(hj2Var.c[i], hj2Var.b[i], null);
    }

    @Override
    public final long w(long j, long j2) {
        return gic.f(((hj2) this.c).e, j + this.b, true);
    }

    public final void x(io7 io7Var) {
        this.b++;
        Thread thread = new Thread(io7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(io7Var);
        thread.start();
    }

    public final boolean y(int i) {
        if (i >= 64) {
            u();
            return ((oi2) this.c).y(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void z(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            u();
            ((oi2) this.c).z(i - 64, z);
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
            D(i);
        } else {
            a(i);
        }
        if (!z2 && ((oi2) this.c) == null) {
            return;
        }
        u();
        ((oi2) this.c).z(0, z2);
    }

    @Override
    public final void dismiss() {
    }

    public oi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public oi2(bd3 bd3Var, long j) {
        this.a = (byte) 7;
        this.c = bd3Var;
        v2f.f(bd3Var.d >= j);
        this.b = j;
    }

    public oi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
