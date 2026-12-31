package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class gbi {
    public static zsb a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new TLObject();
        }
        ctb ctbVar = new ctb();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ?? tLObject = new TLObject();
            tLObject.emoticon = (String) obj;
            ctbVar.reactions.add(tLObject);
        }
        return ctbVar;
    }
}
