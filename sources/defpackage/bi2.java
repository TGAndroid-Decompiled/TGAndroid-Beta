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
public final class bi2 implements p73, qd2, iu9, l94, m94, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public bi2(byte b) {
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

    @Override
    public final f79 A(long j) {
        ui2 ui2Var = (ui2) this.c;
        int i = (int) j;
        return new f79(ui2Var.c[i], ui2Var.b[i], null);
    }

    @Override
    public final void B() {
        ((m94) this.c).B();
    }

    public final void C(int i) {
        if (i >= 64) {
            t();
            ((bi2) this.c).C(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final long K(long j, long j2) {
        return mhc.f(((ui2) this.c).e, j + this.b, true);
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final long Z() {
        return 0L;
    }

    public final void a(int i) {
        if (i >= 64) {
            bi2 bi2Var = (bi2) this.c;
            if (bi2Var != null) {
                bi2Var.a(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((ic3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final long b0(long j) {
        return ((ui2) this.c).a;
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((ic3) this.c).c(bArr, 0, i2, z);
    }

    @Override
    public final c7c c0(int i, int i2) {
        return ((m94) this.c).c0(i, i2);
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((ic3) this.c).d(bArr, i, i2, z);
    }

    @Override
    public final long e() {
        return ((ic3) this.c).e() - this.b;
    }

    @Override
    public final long f(long j) {
        return ((ui2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void f0(u3a u3aVar) {
        ((m94) this.c).f0(new e5b(this, u3aVar, u3aVar));
    }

    @Override
    public final void g(int i) {
        ((ic3) this.c).a(i, false);
    }

    @Override
    public final long g0(long j, long j2) {
        return ((ui2) this.c).a;
    }

    @Override
    public final long getLength() {
        return ((ic3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((ic3) this.c).d - this.b;
    }

    @Override
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.n5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void i() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            p31.A(profileActivity, z, null).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    @Override
    public final long j(long j, long j2) {
        return ((ui2) this.c).d[(int) j];
    }

    @Override
    public final void k() {
        ((ic3) this.c).f = 0;
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((xs9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void n(int i) {
        ((ic3) this.c).l(i, false);
    }

    @Override
    public final void o() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = rw6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new sz8(k, profileActivity.A0));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 9:
                if (exc instanceof zn) {
                    i = ((zn) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (gkd gkdVar : ((pe9) ((is9) this.c).d).c.d) {
                    gkdVar.b(j, i, null);
                }
                return;
            case 10:
                ((i8f) this.c).b.set(this.b);
                return;
            case 11:
                ((i8f) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((qob) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final void p(MediaFormat mediaFormat) {
        ((xs9) this.c).n(mediaFormat, true);
    }

    public final int q(int i) {
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + bi2Var.q(i - 64);
        }
    }

    @Override
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = fg7.s1(ProfileActivity.V0(profileActivity)).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(pt7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + pt7.p(j, profileActivity.g1, false), z2).apply();
        if (p31.a(profileActivity)) {
            p31.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((ic3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ic3) this.c).c(bArr, i, i2, false);
    }

    @Override
    public final void s(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                i();
            }
            if (p31.a(profileActivity)) {
                p31.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.Z6;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (p31.a(profileActivity)) {
            p31.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    public final void t() {
        if (((bi2) this.c) == null) {
            this.c = new bi2((byte) 0);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((bi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((bi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u(tn7 tn7Var) {
        this.b++;
        Thread thread = new Thread(tn7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(tn7Var);
        thread.start();
    }

    @Override
    public final long v(long j, long j2) {
        return -9223372036854775807L;
    }

    public final boolean w(int i) {
        if (i >= 64) {
            t();
            return ((bi2) this.c).w(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void x(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            t();
            ((bi2) this.c).x(i - 64, z);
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
            C(i);
        } else {
            a(i);
        }
        if (!z2 && ((bi2) this.c) == null) {
            return;
        }
        t();
        ((bi2) this.c).x(0, z2);
    }

    public final boolean y(int i) {
        boolean z;
        if (i >= 64) {
            t();
            return ((bi2) this.c).y(i - 64);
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
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var != null) {
            if (bi2Var.w(0)) {
                C(63);
            }
            ((bi2) this.c).y(0);
        }
        return z;
    }

    public final void z() {
        this.b = 0L;
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var != null) {
            bi2Var.z();
        }
    }

    @Override
    public final void dismiss() {
    }

    public bi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public bi2(ic3 ic3Var, long j) {
        this.a = (byte) 7;
        this.c = ic3Var;
        y1f.f(ic3Var.d >= j);
        this.b = j;
    }

    public bi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
