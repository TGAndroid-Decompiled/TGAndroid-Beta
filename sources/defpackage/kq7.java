package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class kq7 extends c4 {
    public static final Parcelable.Creator<kq7> CREATOR;
    public static final vce Z;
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
    public final r0e W;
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
        vae vaeVar = hbe.n;
        Object[] objArr = {"com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK", "com.google.android.gms.cast.framework.action.STOP_CASTING"};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                m6d.h(ck9.k(i, "at index "));
                return;
            }
        }
        Z = hbe.z(2, objArr);
        a0 = new int[]{0, 1};
        CREATOR = new jcd((byte) 5);
    }

    public kq7(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        r0e s6dVar;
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
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            if (queryLocalInterface instanceof r0e) {
                s6dVar = (r0e) queryLocalInterface;
            } else {
                s6dVar = new s6d(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", (byte) 3);
            }
        }
        this.W = s6dVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = a1f.r(parcel, 20293);
        a1f.n(parcel, 2, this.a);
        int[] iArr = this.b;
        a1f.g(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        a1f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        a1f.l(parcel, 5, this.d);
        a1f.q(parcel, 6, 4);
        parcel.writeInt(this.e);
        a1f.q(parcel, 7, 4);
        parcel.writeInt(this.f);
        a1f.q(parcel, 8, 4);
        parcel.writeInt(this.h);
        a1f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        a1f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        a1f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        a1f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        a1f.q(parcel, 13, 4);
        parcel.writeInt(this.x);
        a1f.q(parcel, 14, 4);
        parcel.writeInt(this.y);
        a1f.q(parcel, 15, 4);
        parcel.writeInt(this.E);
        a1f.q(parcel, 16, 4);
        parcel.writeInt(this.F);
        a1f.q(parcel, 17, 4);
        parcel.writeInt(this.G);
        a1f.q(parcel, 18, 4);
        parcel.writeInt(this.H);
        a1f.q(parcel, 19, 4);
        parcel.writeInt(this.I);
        a1f.q(parcel, 20, 4);
        parcel.writeInt(this.J);
        a1f.q(parcel, 21, 4);
        parcel.writeInt(this.K);
        a1f.q(parcel, 22, 4);
        parcel.writeInt(this.L);
        a1f.q(parcel, 23, 4);
        parcel.writeInt(this.M);
        a1f.q(parcel, 24, 4);
        parcel.writeInt(this.N);
        a1f.q(parcel, 25, 4);
        parcel.writeInt(this.O);
        a1f.q(parcel, 26, 4);
        parcel.writeInt(this.P);
        a1f.q(parcel, 27, 4);
        parcel.writeInt(this.Q);
        a1f.q(parcel, 28, 4);
        parcel.writeInt(this.R);
        a1f.q(parcel, 29, 4);
        parcel.writeInt(this.S);
        a1f.q(parcel, 30, 4);
        parcel.writeInt(this.T);
        a1f.q(parcel, 31, 4);
        parcel.writeInt(this.U);
        a1f.q(parcel, 32, 4);
        parcel.writeInt(this.V);
        r0e r0eVar = this.W;
        if (r0eVar == null) {
            iBinder = null;
        } else {
            iBinder = r0eVar.b;
        }
        a1f.f(parcel, 33, iBinder);
        a1f.q(parcel, 34, 4);
        parcel.writeInt(this.X ? 1 : 0);
        a1f.q(parcel, 35, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        a1f.s(parcel, r);
    }
}
