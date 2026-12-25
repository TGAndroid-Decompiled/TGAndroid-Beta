package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class t79 extends f6f {
    public int a;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int f;
    public int g;
    public final ProfileActivity h;

    public t79(ProfileActivity profileActivity) {
        this.h = profileActivity;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override
    public final boolean b(int i, int i2) {
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatParticipant chatParticipant2;
        ProfileActivity profileActivity = this.h;
        if (i2 >= profileActivity.F4 && i2 < profileActivity.G4 && i >= this.f && i < this.g) {
            ArrayList arrayList = this.e;
            boolean isEmpty = arrayList.isEmpty();
            int i3 = this.f;
            ArrayList arrayList2 = this.d;
            int i4 = i - i3;
            if (!isEmpty) {
                chatParticipant = (TLRPC.ChatParticipant) arrayList2.get(((Integer) arrayList.get(i4)).intValue());
            } else {
                chatParticipant = (TLRPC.ChatParticipant) arrayList2.get(i4);
            }
            boolean isEmpty2 = profileActivity.G2.isEmpty();
            ArrayList arrayList3 = profileActivity.c5;
            if (!isEmpty2) {
                chatParticipant2 = (TLRPC.ChatParticipant) arrayList3.get(((Integer) profileActivity.d5.get(i2 - profileActivity.F4)).intValue());
            } else {
                chatParticipant2 = (TLRPC.ChatParticipant) arrayList3.get(i2 - profileActivity.F4);
            }
            if (chatParticipant.user_id == chatParticipant2.user_id) {
                return true;
            }
            return false;
        }
        int i5 = this.b.get(i, -1);
        if (i5 == this.c.get(i2, -1) && i5 >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.h.R2;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        int i;
        int i2;
        int i3;
        sparseIntArray.clear();
        ProfileActivity profileActivity = this.h;
        f(1, profileActivity.S2, sparseIntArray);
        f(2, profileActivity.T2, sparseIntArray);
        f(3, profileActivity.W2, sparseIntArray);
        f(4, profileActivity.X2, sparseIntArray);
        f(5, profileActivity.Z2, sparseIntArray);
        f(6, profileActivity.a3, sparseIntArray);
        f(7, profileActivity.e3, sparseIntArray);
        f(8, profileActivity.b3, sparseIntArray);
        f(9, profileActivity.g3, sparseIntArray);
        f(10, profileActivity.f3, sparseIntArray);
        f(11, profileActivity.c3, sparseIntArray);
        f(12, profileActivity.d3, sparseIntArray);
        f(13, profileActivity.h3, sparseIntArray);
        f(14, profileActivity.i3, sparseIntArray);
        f(15, profileActivity.j3, sparseIntArray);
        f(16, profileActivity.k3, sparseIntArray);
        f(17, profileActivity.i4, sparseIntArray);
        f(18, profileActivity.j4, sparseIntArray);
        f(19, profileActivity.l4, sparseIntArray);
        f(20, profileActivity.n4, sparseIntArray);
        f(21, profileActivity.m4, sparseIntArray);
        f(22, profileActivity.l3, sparseIntArray);
        f(23, profileActivity.m3, sparseIntArray);
        f(24, profileActivity.p3, sparseIntArray);
        f(25, profileActivity.n3, sparseIntArray);
        f(26, profileActivity.o3, sparseIntArray);
        f(27, profileActivity.q3, sparseIntArray);
        f(28, profileActivity.r3, sparseIntArray);
        f(29, profileActivity.s3, sparseIntArray);
        f(30, profileActivity.t3, sparseIntArray);
        f(31, profileActivity.u3, sparseIntArray);
        f(32, profileActivity.v3, sparseIntArray);
        f(33, profileActivity.w3, sparseIntArray);
        f(34, profileActivity.x3, sparseIntArray);
        f(35, profileActivity.y3, sparseIntArray);
        f(36, profileActivity.z3, sparseIntArray);
        f(37, profileActivity.A3, sparseIntArray);
        f(38, profileActivity.B3, sparseIntArray);
        f(39, profileActivity.C3, sparseIntArray);
        f(40, profileActivity.D3, sparseIntArray);
        f(41, profileActivity.E3, sparseIntArray);
        f(42, profileActivity.F3, sparseIntArray);
        f(43, profileActivity.G3, sparseIntArray);
        f(44, profileActivity.H3, sparseIntArray);
        f(45, profileActivity.I3, sparseIntArray);
        f(46, profileActivity.J3, sparseIntArray);
        f(47, profileActivity.K3, sparseIntArray);
        f(48, profileActivity.L3, sparseIntArray);
        f(49, profileActivity.M3, sparseIntArray);
        f(50, profileActivity.N3, sparseIntArray);
        f(51, profileActivity.O3, sparseIntArray);
        f(52, profileActivity.P3, sparseIntArray);
        f(53, profileActivity.Q3, sparseIntArray);
        f(54, profileActivity.c4, sparseIntArray);
        f(55, profileActivity.R3, sparseIntArray);
        f(56, profileActivity.V3, sparseIntArray);
        f(57, profileActivity.W3, sparseIntArray);
        f(58, profileActivity.X3, sparseIntArray);
        f(59, profileActivity.u4, sparseIntArray);
        f(60, profileActivity.Y3, sparseIntArray);
        f(61, profileActivity.Z3, sparseIntArray);
        f(62, profileActivity.a4, sparseIntArray);
        f(63, profileActivity.b4, sparseIntArray);
        f(64, profileActivity.d4, sparseIntArray);
        f(65, profileActivity.B4, sparseIntArray);
        f(66, profileActivity.C4, sparseIntArray);
        f(67, profileActivity.D4, sparseIntArray);
        f(68, profileActivity.E4, sparseIntArray);
        f(69, profileActivity.H4, sparseIntArray);
        f(70, profileActivity.I4, sparseIntArray);
        f(71, profileActivity.J4, sparseIntArray);
        f(72, profileActivity.K4, sparseIntArray);
        f(73, profileActivity.L4, sparseIntArray);
        f(74, profileActivity.R4, sparseIntArray);
        f(75, profileActivity.S4, sparseIntArray);
        f(76, profileActivity.P4, sparseIntArray);
        f(77, profileActivity.V4, sparseIntArray);
        f(78, profileActivity.W4, sparseIntArray);
        f(79, profileActivity.e4, sparseIntArray);
        f(80, profileActivity.f4, sparseIntArray);
        f(81, profileActivity.g4, sparseIntArray);
        f(82, profileActivity.h4, sparseIntArray);
        f(83, profileActivity.X4, sparseIntArray);
        f(84, profileActivity.Y4, sparseIntArray);
        f(85, profileActivity.U3, sparseIntArray);
        f(86, profileActivity.S3, sparseIntArray);
        f(87, profileActivity.T3, sparseIntArray);
        f(88, profileActivity.Y2, sparseIntArray);
        f(89, profileActivity.U2, sparseIntArray);
        f(90, profileActivity.M4, sparseIntArray);
        f(91, profileActivity.N4, sparseIntArray);
        f(92, profileActivity.O4, sparseIntArray);
        f(93, profileActivity.Q4, sparseIntArray);
        f(94, profileActivity.o4, sparseIntArray);
        f(95, profileActivity.y4, sparseIntArray);
        i = profileActivity.botPermissionLocation;
        f(96, i, sparseIntArray);
        i2 = profileActivity.botPermissionEmojiStatus;
        f(97, i2, sparseIntArray);
        i3 = profileActivity.botPermissionBiometry;
        f(98, i3, sparseIntArray);
        f(99, profileActivity.A4, sparseIntArray);
        f(100, profileActivity.V2, sparseIntArray);
        f(101, profileActivity.v4, sparseIntArray);
        f(102, profileActivity.w4, sparseIntArray);
        f(103, profileActivity.x4, sparseIntArray);
        f(104, profileActivity.p4, sparseIntArray);
        f(105, profileActivity.s4, sparseIntArray);
        int i4 = 106;
        f(106, profileActivity.t4, sparseIntArray);
        for (int i5 = profileActivity.q4; i5 >= 0 && i5 < profileActivity.r4; i5++) {
            i4++;
            f(i4, i5, sparseIntArray);
        }
    }
}
