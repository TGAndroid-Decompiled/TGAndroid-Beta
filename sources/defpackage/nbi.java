package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class nbi {
    public static ArrayList a(ArrayList arrayList) {
        mfc mfcVar;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gfc gfcVar = (gfc) obj;
            if (gfcVar instanceof hfc) {
                mfcVar = ((hfc) gfcVar).media;
            } else {
                mfcVar = null;
            }
            if (mfcVar != null) {
                arrayList2.add(mfcVar);
            }
        }
        return arrayList2;
    }

    public static ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ?? tLObject = new TLObject();
            tLObject.media = (mfc) obj;
            arrayList2.add(tLObject);
        }
        return arrayList2;
    }
}
