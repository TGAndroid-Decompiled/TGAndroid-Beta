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
public final class gi2 implements r73, td2, gs9, i94, j94, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public gi2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                return;
            default:
                this.b = 0L;
                return;
        }
    }

    public final void A() {
        this.b = 0L;
        gi2 gi2Var = (gi2) this.c;
        if (gi2Var != null) {
            gi2Var.A();
        }
    }

    @Override
    public final void B() {
        ((j94) this.c).B();
    }

    public final void C(int i) {
        if (i >= 64) {
            u();
            ((gi2) this.c).C(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final long G(long j, long j2) {
        return ifc.f(((zi2) this.c).e, j + this.b, true);
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final long T() {
        return 0L;
    }

    @Override
    public final long W(long j) {
        return ((zi2) this.c).a;
    }

    @Override
    public final long Z(long j, long j2) {
        return ((zi2) this.c).a;
    }

    @Override
    public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((vq9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((kc3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((kc3) this.c).c(bArr, 0, i2, z);
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((kc3) this.c).d(bArr, i, i2, z);
    }

    @Override
    public final long e() {
        return ((kc3) this.c).e() - this.b;
    }

    @Override
    public final y4c e0(int i, int i2) {
        return ((j94) this.c).e0(i, i2);
    }

    @Override
    public final long f(long j) {
        return ((zi2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void g(int i) {
        ((kc3) this.c).a(i, false);
    }

    @Override
    public final long getLength() {
        return ((kc3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((kc3) this.c).d - this.b;
    }

    @Override
    public final void h() {
        ((kc3) this.c).f = 0;
    }

    @Override
    public final void i(int i) {
        ((kc3) this.c).m(i, false);
    }

    @Override
    public final void j(MediaFormat mediaFormat) {
        ((vq9) this.c).n(mediaFormat, true);
    }

    @Override
    public final long k(long j, long j2) {
        return ((zi2) this.c).d[(int) j];
    }

    @Override
    public final void l() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.s5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void m() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().q2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            d41.A(profileActivity, z, null).j();
        }
        profileActivity.S3();
        profileActivity.e4(true);
    }

    @Override
    public final void m0(s1a s1aVar) {
        ((j94) this.c).m0(new z2b(this, s1aVar, s1aVar));
    }

    @Override
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = ow6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new px8(k, profileActivity.A0));
        }
    }

    public final void o(int i) {
        if (i >= 64) {
            gi2 gi2Var = (gi2) this.c;
            if (gi2Var != null) {
                gi2Var.o(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 8:
                if (exc instanceof bp) {
                    i = ((bp) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (whd whdVar : ((nc9) ((gq9) this.c).d).c.d) {
                    whdVar.b(j, i, null);
                }
                return;
            case 9:
                ((z5f) this.c).b.set(this.b);
                return;
            case 10:
                ((z5f) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((nmb) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final long p(long j, long j2) {
        return 0L;
    }

    public final int q(int i) {
        gi2 gi2Var = (gi2) this.c;
        if (gi2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + gi2Var.q(i - 64);
        }
    }

    @Override
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = ye7.t1(ProfileActivity.V0(profileActivity)).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(nr7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + nr7.p(j, profileActivity.g1, false), z2).apply();
        if (d41.a(profileActivity)) {
            d41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((kc3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((kc3) this.c).c(bArr, i, i2, false);
    }

    @Override
    public final long s(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void t(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().q2(this.b, profileActivity.g1, null)) {
                m();
            }
            if (d41.a(profileActivity)) {
                d41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.e7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (d41.a(profileActivity)) {
            d41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.S3();
        profileActivity.e4(true);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((gi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((gi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u() {
        if (((gi2) this.c) == null) {
            this.c = new gi2((byte) 0);
        }
    }

    public final void v(mm7 mm7Var) {
        this.b++;
        Thread thread = new Thread(mm7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(mm7Var);
        thread.start();
    }

    @Override
    public final c59 w(long j) {
        zi2 zi2Var = (zi2) this.c;
        int i = (int) j;
        return new c59(zi2Var.c[i], zi2Var.b[i], null);
    }

    public final boolean x(int i) {
        if (i >= 64) {
            u();
            return ((gi2) this.c).x(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void y(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            u();
            ((gi2) this.c).y(i - 64, z);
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
            o(i);
        }
        if (!z2 && ((gi2) this.c) == null) {
            return;
        }
        u();
        ((gi2) this.c).y(0, z2);
    }

    public final boolean z(int i) {
        boolean z;
        if (i >= 64) {
            u();
            return ((gi2) this.c).z(i - 64);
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
        gi2 gi2Var = (gi2) this.c;
        if (gi2Var != null) {
            if (gi2Var.x(0)) {
                C(63);
            }
            ((gi2) this.c).z(0);
        }
        return z;
    }

    @Override
    public final void dismiss() {
    }

    public gi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public gi2(kc3 kc3Var, long j) {
        this.a = (byte) 6;
        this.c = kc3Var;
        kze.f(kc3Var.d >= j);
        this.b = j;
    }

    public gi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
