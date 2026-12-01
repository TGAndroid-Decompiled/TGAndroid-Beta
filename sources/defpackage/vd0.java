package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
public final class vd0 implements Parcelable {
    public static final Parcelable.Creator<vd0> CREATOR = new s31((byte) 4);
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

    public vd0(ud0 ud0Var) {
        String str;
        int size = ud0Var.a.size();
        this.a = new int[size * 6];
        if (ud0Var.g) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                ys4 ys4Var = (ys4) ud0Var.a.get(i2);
                int i3 = i + 1;
                this.a[i] = ys4Var.a;
                ArrayList arrayList = this.b;
                fr4 fr4Var = ys4Var.b;
                if (fr4Var != null) {
                    str = fr4Var.e;
                } else {
                    str = null;
                }
                arrayList.add(str);
                int[] iArr = this.a;
                iArr[i3] = ys4Var.c ? 1 : 0;
                iArr[i + 2] = ys4Var.d;
                iArr[i + 3] = ys4Var.e;
                int i4 = i + 5;
                iArr[i + 4] = ys4Var.f;
                i += 6;
                iArr[i4] = ys4Var.g;
                this.c[i2] = ys4Var.h.ordinal();
                this.d[i2] = ys4Var.i.ordinal();
            }
            this.e = ud0Var.f;
            this.f = ud0Var.h;
            this.h = ud0Var.s;
            this.n = ud0Var.i;
            this.r = ud0Var.j;
            this.s = ud0Var.k;
            this.w = ud0Var.l;
            this.x = ud0Var.m;
            this.y = ud0Var.n;
            this.E = ud0Var.o;
            return;
        }
        nmb.g("Not on back stack");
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

    public vd0(Parcel parcel) {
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
