package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class qff extends c4 {
    public static final Parcelable.Creator<qff> CREATOR = new wff((byte) 6);
    public final int a;
    public final Bundle b;

    public qff(int i, Bundle bundle) {
        this.a = i;
        this.b = bundle;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qff.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.a));
        Bundle bundle = this.b;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                arrayList.add(str);
                String string = bundle.getString(str);
                if (string != null) {
                    arrayList.add(string);
                }
            }
        }
        return Arrays.hashCode(arrayList.toArray(new Object[0]));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.b(parcel, 2, this.b);
        q9f.s(parcel, r);
    }
}
