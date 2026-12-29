package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class imd {
    public static ArrayList a(ArrayList arrayList) {
        TLRPC.MessageMedia messageMedia;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            whc whcVar = (whc) obj;
            if (whcVar instanceof xhc) {
                messageMedia = ((xhc) whcVar).media;
            } else {
                messageMedia = null;
            }
            if (messageMedia != null) {
                arrayList2.add(messageMedia);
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
            tLObject.media = (TLRPC.MessageMedia) obj;
            arrayList2.add(tLObject);
        }
        return arrayList2;
    }
}
