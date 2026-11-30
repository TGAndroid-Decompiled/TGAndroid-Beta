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
public final class ih2 implements v63, wc2, ft9, q84, r84, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public ih2(byte b) {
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
        ih2 ih2Var = (ih2) this.c;
        if (ih2Var != null) {
            ih2Var.A();
        }
    }

    public final void B(int i) {
        if (i >= 64) {
            u();
            ((ih2) this.c).B(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final void C() {
        ((r84) this.c).C();
    }

    @Override
    public final long G(long j, long j2) {
        return egc.f(((bi2) this.c).e, j + this.b, true);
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
        return ((bi2) this.c).a;
    }

    @Override
    public final long Z(long j, long j2) {
        return ((bi2) this.c).a;
    }

    @Override
    public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((tr9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((ob3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((ob3) this.c).c(bArr, 0, i2, z);
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((ob3) this.c).d(bArr, i, i2, z);
    }

    @Override
    public final long e() {
        return ((ob3) this.c).e() - this.b;
    }

    @Override
    public final v5c e0(int i, int i2) {
        return ((r84) this.c).e0(i, i2);
    }

    @Override
    public final long f(long j) {
        return ((bi2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final void g(int i) {
        ((ob3) this.c).a(i, false);
    }

    @Override
    public final long getLength() {
        return ((ob3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((ob3) this.c).d - this.b;
    }

    @Override
    public final void h() {
        ((ob3) this.c).f = 0;
    }

    @Override
    public final void i(int i) {
        ((ob3) this.c).m(i, false);
    }

    @Override
    public final void j(MediaFormat mediaFormat) {
        ((tr9) this.c).n(mediaFormat, true);
    }

    @Override
    public final long k(long j, long j2) {
        return ((bi2) this.c).d[(int) j];
    }

    @Override
    public final void l() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.n5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void m() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            e31.A(profileActivity, z, null).j();
        }
        profileActivity.O3();
        profileActivity.a4(true);
    }

    @Override
    public final void m0(r2a r2aVar) {
        ((r84) this.c).m0(new z3b(this, r2aVar, r2aVar));
    }

    @Override
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = uv6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new oy8(k, profileActivity.A0));
        }
    }

    public final void o(int i) {
        if (i >= 64) {
            ih2 ih2Var = (ih2) this.c;
            if (ih2Var != null) {
                ih2Var.o(i - 64);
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
                if (exc instanceof ao) {
                    i = ((ao) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (cjd cjdVar : ((kd9) ((er9) this.c).d).c.d) {
                    cjdVar.b(j, i, null);
                }
                return;
            case 9:
                ((f7f) this.c).b.set(this.b);
                return;
            case 10:
                ((f7f) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((ylc) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final long p(long j, long j2) {
        return 0L;
    }

    @Override
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = ef7.s1(ProfileActivity.U0(profileActivity)).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(ls7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + ls7.p(j, profileActivity.g1, false), z2).apply();
        if (e31.a(profileActivity)) {
            e31.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override
    public final void r(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                m();
            }
            if (e31.a(profileActivity)) {
                e31.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.Z6;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (e31.a(profileActivity)) {
            e31.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.O3();
        profileActivity.a4(true);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((ob3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ob3) this.c).c(bArr, i, i2, false);
    }

    @Override
    public final long s(long j, long j2) {
        return -9223372036854775807L;
    }

    public final int t(int i) {
        ih2 ih2Var = (ih2) this.c;
        if (ih2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + ih2Var.t(i - 64);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((ih2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((ih2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u() {
        if (((ih2) this.c) == null) {
            this.c = new ih2((byte) 0);
        }
    }

    public final void v(tm7 tm7Var) {
        this.b++;
        Thread thread = new Thread(tm7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(tm7Var);
        thread.start();
    }

    @Override
    public final b69 w(long j) {
        bi2 bi2Var = (bi2) this.c;
        int i = (int) j;
        return new b69(bi2Var.c[i], bi2Var.b[i], null);
    }

    public final boolean x(int i) {
        if (i >= 64) {
            u();
            return ((ih2) this.c).x(i - 64);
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
            ((ih2) this.c).y(i - 64, z);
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
            B(i);
        } else {
            o(i);
        }
        if (!z2 && ((ih2) this.c) == null) {
            return;
        }
        u();
        ((ih2) this.c).y(0, z2);
    }

    public final boolean z(int i) {
        boolean z;
        if (i >= 64) {
            u();
            return ((ih2) this.c).z(i - 64);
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
        ih2 ih2Var = (ih2) this.c;
        if (ih2Var != null) {
            if (ih2Var.x(0)) {
                B(63);
            }
            ((ih2) this.c).z(0);
        }
        return z;
    }

    @Override
    public final void dismiss() {
    }

    public ih2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public ih2(ob3 ob3Var, long j) {
        this.a = (byte) 6;
        this.c = ob3Var;
        u0f.f(ob3Var.d >= j);
        this.b = j;
    }

    public ih2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
