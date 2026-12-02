package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
public final class ie0 implements Parcelable {
    public static final Parcelable.Creator<ie0> CREATOR = new e41((byte) 4);
    public final boolean E;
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

    public ie0(he0 he0Var) {
        String str;
        int size = he0Var.a.size();
        this.a = new int[size * 6];
        if (he0Var.g) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                st4 st4Var = (st4) he0Var.a.get(i2);
                int i3 = i + 1;
                this.a[i] = st4Var.a;
                ArrayList arrayList = this.b;
                zr4 zr4Var = st4Var.b;
                if (zr4Var != null) {
                    str = zr4Var.e;
                } else {
                    str = null;
                }
                arrayList.add(str);
                int[] iArr = this.a;
                iArr[i3] = st4Var.c ? 1 : 0;
                iArr[i + 2] = st4Var.d;
                iArr[i + 3] = st4Var.e;
                int i4 = i + 5;
                iArr[i + 4] = st4Var.f;
                i += 6;
                iArr[i4] = st4Var.g;
                this.c[i2] = st4Var.h.ordinal();
                this.d[i2] = st4Var.i.ordinal();
            }
            this.e = he0Var.f;
            this.f = he0Var.h;
            this.h = he0Var.s;
            this.n = he0Var.i;
            this.r = he0Var.j;
            this.s = he0Var.k;
            this.w = he0Var.l;
            this.x = he0Var.m;
            this.y = he0Var.n;
            this.E = he0Var.o;
            return;
        }
        knb.g("Not on back stack");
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
        parcel.writeInt(this.E ? 1 : 0);
    }

    public ie0(Parcel parcel) {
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
        this.E = parcel.readInt() != 0;
    }
}
