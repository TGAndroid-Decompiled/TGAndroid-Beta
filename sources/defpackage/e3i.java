package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public abstract class e3i {
    public static boolean a(i4c i4cVar, i4c i4cVar2) {
        if (i4cVar == null) {
            if (i4cVar2 == null) {
                return true;
            }
        } else if (i4cVar2 != null) {
            if (i4cVar instanceof j4c) {
                if ((i4cVar2 instanceof j4c) && TextUtils.equals(((j4c) i4cVar).tone, ((j4c) i4cVar2).tone)) {
                    return true;
                }
                return false;
            } else if (i4cVar instanceof k4c) {
                if (i4cVar2 instanceof k4c) {
                    k4c k4cVar = (k4c) i4cVar;
                    k4c k4cVar2 = (k4c) i4cVar2;
                    if (k4cVar.id == k4cVar2.id && k4cVar.access_hash == k4cVar2.access_hash) {
                        return true;
                    }
                }
                return false;
            } else if (i4cVar instanceof m4c) {
                if ((i4cVar2 instanceof m4c) && TextUtils.equals(((m4c) i4cVar).slug, ((m4c) i4cVar2).slug)) {
                    return true;
                }
                return false;
            } else if ((i4cVar instanceof l4c) && (i4cVar2 instanceof l4c) && TextUtils.equals(((l4c) i4cVar).custom_prompt, ((l4c) i4cVar2).custom_prompt)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static i4c b(srb srbVar) {
        if (srbVar instanceof urb) {
            ?? tLObject = new TLObject();
            urb urbVar = (urb) srbVar;
            tLObject.id = urbVar.id;
            tLObject.access_hash = urbVar.access_hash;
            return tLObject;
        } else if (srbVar instanceof vrb) {
            ?? tLObject2 = new TLObject();
            tLObject2.tone = ((vrb) srbVar).tone;
            return tLObject2;
        } else {
            return null;
        }
    }
}
