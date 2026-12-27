package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class k48 extends c4 {
    public static final Parcelable.Creator<k48> CREATOR;
    public static final ehg c0;
    public static final int[] d0;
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
    public final int W;
    public final int X;
    public final int Y;
    public final b5g Z;
    public final ArrayList a;
    public final boolean a0;
    public final int[] b;
    public final boolean b0;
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
        efg efgVar = qfg.n;
        Object[] objArr = {"com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK", "com.google.android.gms.cast.framework.action.STOP_CASTING"};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                yaf.i(ayb.i(i, "at index "));
                return;
            }
        }
        c0 = qfg.z(2, objArr);
        d0 = new int[]{0, 1};
        CREATOR = new zgf((byte) 5);
    }

    public k48(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        b5g ebfVar;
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
        this.H = i10;
        this.I = i11;
        this.J = i12;
        this.K = i13;
        this.L = i14;
        this.M = i15;
        this.N = i16;
        this.O = i17;
        this.P = i18;
        this.Q = i19;
        this.R = i20;
        this.S = i21;
        this.T = i22;
        this.U = i23;
        this.V = i24;
        this.W = i25;
        this.X = i26;
        this.Y = i27;
        this.a0 = z;
        this.b0 = z2;
        if (iBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            if (queryLocalInterface instanceof b5g) {
                ebfVar = (b5g) queryLocalInterface;
            } else {
                ebfVar = new ebf(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", (byte) 3);
            }
        }
        this.Z = ebfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = g6h.r(parcel, 20293);
        g6h.n(parcel, 2, this.a);
        int[] iArr = this.b;
        g6h.g(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        g6h.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        g6h.l(parcel, 5, this.d);
        g6h.q(parcel, 6, 4);
        parcel.writeInt(this.e);
        g6h.q(parcel, 7, 4);
        parcel.writeInt(this.f);
        g6h.q(parcel, 8, 4);
        parcel.writeInt(this.h);
        g6h.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        g6h.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        g6h.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        g6h.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        g6h.q(parcel, 13, 4);
        parcel.writeInt(this.x);
        g6h.q(parcel, 14, 4);
        parcel.writeInt(this.y);
        g6h.q(parcel, 15, 4);
        parcel.writeInt(this.H);
        g6h.q(parcel, 16, 4);
        parcel.writeInt(this.I);
        g6h.q(parcel, 17, 4);
        parcel.writeInt(this.J);
        g6h.q(parcel, 18, 4);
        parcel.writeInt(this.K);
        g6h.q(parcel, 19, 4);
        parcel.writeInt(this.L);
        g6h.q(parcel, 20, 4);
        parcel.writeInt(this.M);
        g6h.q(parcel, 21, 4);
        parcel.writeInt(this.N);
        g6h.q(parcel, 22, 4);
        parcel.writeInt(this.O);
        g6h.q(parcel, 23, 4);
        parcel.writeInt(this.P);
        g6h.q(parcel, 24, 4);
        parcel.writeInt(this.Q);
        g6h.q(parcel, 25, 4);
        parcel.writeInt(this.R);
        g6h.q(parcel, 26, 4);
        parcel.writeInt(this.S);
        g6h.q(parcel, 27, 4);
        parcel.writeInt(this.T);
        g6h.q(parcel, 28, 4);
        parcel.writeInt(this.U);
        g6h.q(parcel, 29, 4);
        parcel.writeInt(this.V);
        g6h.q(parcel, 30, 4);
        parcel.writeInt(this.W);
        g6h.q(parcel, 31, 4);
        parcel.writeInt(this.X);
        g6h.q(parcel, 32, 4);
        parcel.writeInt(this.Y);
        b5g b5gVar = this.Z;
        if (b5gVar == null) {
            iBinder = null;
        } else {
            iBinder = b5gVar.b;
        }
        g6h.f(parcel, 33, iBinder);
        g6h.q(parcel, 34, 4);
        parcel.writeInt(this.a0 ? 1 : 0);
        g6h.q(parcel, 35, 4);
        parcel.writeInt(this.b0 ? 1 : 0);
        g6h.s(parcel, r);
    }
}
