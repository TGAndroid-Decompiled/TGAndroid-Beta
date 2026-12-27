package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
public final class dg0 implements Parcelable {
    public static final Parcelable.Creator<dg0> CREATOR = new a61((byte) 4);
    public final boolean H;
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int h;
    public final int n;
    public final CharSequence r;
    public final int s;
    public final CharSequence w;
    public final ArrayList x;
    public final ArrayList y;

    public dg0(cg0 cg0Var) {
        String str;
        int size = cg0Var.a.size();
        this.a = new int[size * 6];
        if (cg0Var.g) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                rz4 rz4Var = (rz4) cg0Var.a.get(i2);
                int i3 = i + 1;
                this.a[i] = rz4Var.a;
                ArrayList arrayList = this.b;
                yx4 yx4Var = rz4Var.b;
                if (yx4Var != null) {
                    str = yx4Var.e;
                } else {
                    str = null;
                }
                arrayList.add(str);
                int[] iArr = this.a;
                iArr[i3] = rz4Var.c ? 1 : 0;
                iArr[i + 2] = rz4Var.d;
                iArr[i + 3] = rz4Var.e;
                int i4 = i + 5;
                iArr[i + 4] = rz4Var.f;
                i += 6;
                iArr[i4] = rz4Var.g;
                this.c[i2] = rz4Var.h.ordinal();
                this.d[i2] = rz4Var.i.ordinal();
            }
            this.e = cg0Var.f;
            this.f = cg0Var.h;
            this.h = cg0Var.s;
            this.n = cg0Var.i;
            this.r = cg0Var.j;
            this.s = cg0Var.k;
            this.w = cg0Var.l;
            this.x = cg0Var.m;
            this.y = cg0Var.n;
            this.H = cg0Var.o;
            return;
        }
        dld.b("Not on back stack");
        throw null;
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.h);
        parcel.writeInt(this.n);
        TextUtils.writeToParcel(this.r, parcel, 0);
        parcel.writeInt(this.s);
        TextUtils.writeToParcel(this.w, parcel, 0);
        parcel.writeStringList(this.x);
        parcel.writeStringList(this.y);
        parcel.writeInt(this.H ? 1 : 0);
    }

    public dg0(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.h = parcel.readInt();
        this.n = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.r = (CharSequence) creator.createFromParcel(parcel);
        this.s = parcel.readInt();
        this.w = (CharSequence) creator.createFromParcel(parcel);
        this.x = parcel.createStringArrayList();
        this.y = parcel.createStringArrayList();
        this.H = parcel.readInt() != 0;
    }
}
