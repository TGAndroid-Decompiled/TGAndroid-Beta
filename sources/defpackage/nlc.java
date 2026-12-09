package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
public final class nlc extends c4 {
    public static final Parcelable.Creator<nlc> CREATOR = new ind((byte) 22);
    public final ArrayList a;

    public nlc(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final JSONArray b() {
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.a;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    olc olcVar = (olc) arrayList.get(i);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) olcVar.c);
                    jSONArray2.put((int) olcVar.b);
                    jSONArray2.put((int) olcVar.c);
                    jSONArray.put(i, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            ffc.g("Error encoding UvmEntries to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nlc) {
            ArrayList arrayList = ((nlc) obj).a;
            ArrayList arrayList2 = this.a;
            if (arrayList2 == null) {
                if (arrayList == null) {
                    return true;
                }
                return false;
            } else if (arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        HashSet hashSet;
        ArrayList arrayList = this.a;
        if (arrayList == null) {
            hashSet = null;
        } else {
            hashSet = new HashSet(arrayList);
        }
        return Arrays.hashCode(new Object[]{hashSet});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.p(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
