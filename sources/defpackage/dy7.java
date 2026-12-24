package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class dy7 extends c4 {
    public static final Parcelable.Creator<dy7> CREATOR;
    public static final moe Z;
    public static final int[] a0;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final hce W;
    public final boolean X;
    public final boolean Y;
    public final ArrayList a;
    public final int[] b;
    public final long c;
    public final String d;
    public final int e;
    public final int f;
    public final int h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    static {
        mme mmeVar = yme.n;
        Object[] objArr = {"com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK", "com.google.android.gms.cast.framework.action.STOP_CASTING"};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                hed.e(nu9.k(i, "at index "));
                return;
            }
        }
        Z = yme.z(2, objArr);
        a0 = new int[]{0, 1};
        CREATOR = new ynd((byte) 5);
    }

    public dy7(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        hce iidVar;
        this.a = new ArrayList(list);
        this.b = Arrays.copyOf(iArr, iArr.length);
        this.c = j;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = i5;
        this.s = i6;
        this.w = i7;
        this.x = i8;
        this.y = i9;
        this.E = i10;
        this.F = i11;
        this.G = i12;
        this.H = i13;
        this.I = i14;
        this.J = i15;
        this.K = i16;
        this.L = i17;
        this.M = i18;
        this.N = i19;
        this.O = i20;
        this.P = i21;
        this.Q = i22;
        this.R = i23;
        this.S = i24;
        this.T = i25;
        this.U = i26;
        this.V = i27;
        this.X = z;
        this.Y = z2;
        if (iBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            if (queryLocalInterface instanceof hce) {
                iidVar = (hce) queryLocalInterface;
            } else {
                iidVar = new iid(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", (byte) 3);
            }
        }
        this.W = iidVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = vcf.r(parcel, 20293);
        vcf.n(parcel, 2, this.a);
        int[] iArr = this.b;
        vcf.g(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        vcf.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        vcf.l(parcel, 5, this.d);
        vcf.q(parcel, 6, 4);
        parcel.writeInt(this.e);
        vcf.q(parcel, 7, 4);
        parcel.writeInt(this.f);
        vcf.q(parcel, 8, 4);
        parcel.writeInt(this.h);
        vcf.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        vcf.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        vcf.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        vcf.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        vcf.q(parcel, 13, 4);
        parcel.writeInt(this.x);
        vcf.q(parcel, 14, 4);
        parcel.writeInt(this.y);
        vcf.q(parcel, 15, 4);
        parcel.writeInt(this.E);
        vcf.q(parcel, 16, 4);
        parcel.writeInt(this.F);
        vcf.q(parcel, 17, 4);
        parcel.writeInt(this.G);
        vcf.q(parcel, 18, 4);
        parcel.writeInt(this.H);
        vcf.q(parcel, 19, 4);
        parcel.writeInt(this.I);
        vcf.q(parcel, 20, 4);
        parcel.writeInt(this.J);
        vcf.q(parcel, 21, 4);
        parcel.writeInt(this.K);
        vcf.q(parcel, 22, 4);
        parcel.writeInt(this.L);
        vcf.q(parcel, 23, 4);
        parcel.writeInt(this.M);
        vcf.q(parcel, 24, 4);
        parcel.writeInt(this.N);
        vcf.q(parcel, 25, 4);
        parcel.writeInt(this.O);
        vcf.q(parcel, 26, 4);
        parcel.writeInt(this.P);
        vcf.q(parcel, 27, 4);
        parcel.writeInt(this.Q);
        vcf.q(parcel, 28, 4);
        parcel.writeInt(this.R);
        vcf.q(parcel, 29, 4);
        parcel.writeInt(this.S);
        vcf.q(parcel, 30, 4);
        parcel.writeInt(this.T);
        vcf.q(parcel, 31, 4);
        parcel.writeInt(this.U);
        vcf.q(parcel, 32, 4);
        parcel.writeInt(this.V);
        hce hceVar = this.W;
        if (hceVar == null) {
            iBinder = null;
        } else {
            iBinder = hceVar.b;
        }
        vcf.f(parcel, 33, iBinder);
        vcf.q(parcel, 34, 4);
        parcel.writeInt(this.X ? 1 : 0);
        vcf.q(parcel, 35, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        vcf.s(parcel, r);
    }
}
