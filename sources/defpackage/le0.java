package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
public final class le0 implements Parcelable {
    public static final Parcelable.Creator<le0> CREATOR = new g41((byte) 4);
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

    public le0(ke0 ke0Var) {
        String str;
        int size = ke0Var.a.size();
        this.a = new int[size * 6];
        if (ke0Var.g) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                cs4 cs4Var = (cs4) ke0Var.a.get(i2);
                int i3 = i + 1;
                this.a[i] = cs4Var.a;
                ArrayList arrayList = this.b;
                jq4 jq4Var = cs4Var.b;
                if (jq4Var != null) {
                    str = jq4Var.e;
                } else {
                    str = null;
                }
                arrayList.add(str);
                int[] iArr = this.a;
                iArr[i3] = cs4Var.c ? 1 : 0;
                iArr[i + 2] = cs4Var.d;
                iArr[i + 3] = cs4Var.e;
                int i4 = i + 5;
                iArr[i + 4] = cs4Var.f;
                i += 6;
                iArr[i4] = cs4Var.g;
                this.c[i2] = cs4Var.h.ordinal();
                this.d[i2] = cs4Var.i.ordinal();
            }
            this.e = ke0Var.f;
            this.f = ke0Var.h;
            this.h = ke0Var.s;
            this.n = ke0Var.i;
            this.r = ke0Var.j;
            this.s = ke0Var.k;
            this.w = ke0Var.l;
            this.x = ke0Var.m;
            this.y = ke0Var.n;
            this.E = ke0Var.o;
            return;
        }
        okb.g("Not on back stack");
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

    public le0(Parcel parcel) {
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
