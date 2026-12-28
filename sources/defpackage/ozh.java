package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public abstract class ozh {
    public static boolean a(r1c r1cVar, r1c r1cVar2) {
        if (r1cVar == null) {
            if (r1cVar2 == null) {
                return true;
            }
        } else if (r1cVar2 != null) {
            if (r1cVar instanceof s1c) {
                if ((r1cVar2 instanceof s1c) && TextUtils.equals(((s1c) r1cVar).tone, ((s1c) r1cVar2).tone)) {
                    return true;
                }
                return false;
            } else if (r1cVar instanceof t1c) {
                if (r1cVar2 instanceof t1c) {
                    t1c t1cVar = (t1c) r1cVar;
                    t1c t1cVar2 = (t1c) r1cVar2;
                    if (t1cVar.id == t1cVar2.id && t1cVar.access_hash == t1cVar2.access_hash) {
                        return true;
                    }
                }
                return false;
            } else if (r1cVar instanceof v1c) {
                if ((r1cVar2 instanceof v1c) && TextUtils.equals(((v1c) r1cVar).slug, ((v1c) r1cVar2).slug)) {
                    return true;
                }
                return false;
            } else if ((r1cVar instanceof u1c) && (r1cVar2 instanceof u1c) && TextUtils.equals(((u1c) r1cVar).custom_prompt, ((u1c) r1cVar2).custom_prompt)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static r1c b(lpb lpbVar) {
        if (lpbVar instanceof npb) {
            ?? tLObject = new TLObject();
            npb npbVar = (npb) lpbVar;
            tLObject.id = npbVar.id;
            tLObject.access_hash = npbVar.access_hash;
            return tLObject;
        } else if (lpbVar instanceof opb) {
            ?? tLObject2 = new TLObject();
            tLObject2.tone = ((opb) lpbVar).tone;
            return tLObject2;
        } else {
            return null;
        }
    }
}
