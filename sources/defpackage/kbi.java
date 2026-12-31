package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
public abstract class kbi {
    public static boolean a(lzb lzbVar, lzb lzbVar2) {
        if (lzbVar == null) {
            if (lzbVar2 == null) {
                return true;
            }
        } else if (lzbVar2 != null) {
            if (lzbVar instanceof mzb) {
                if ((lzbVar2 instanceof mzb) && TextUtils.equals(((mzb) lzbVar).tone, ((mzb) lzbVar2).tone)) {
                    return true;
                }
                return false;
            } else if (lzbVar instanceof nzb) {
                if (lzbVar2 instanceof nzb) {
                    nzb nzbVar = (nzb) lzbVar;
                    nzb nzbVar2 = (nzb) lzbVar2;
                    if (nzbVar.id == nzbVar2.id && nzbVar.access_hash == nzbVar2.access_hash) {
                        return true;
                    }
                }
                return false;
            } else if (lzbVar instanceof pzb) {
                if ((lzbVar2 instanceof pzb) && TextUtils.equals(((pzb) lzbVar).slug, ((pzb) lzbVar2).slug)) {
                    return true;
                }
                return false;
            } else if ((lzbVar instanceof ozb) && (lzbVar2 instanceof ozb) && TextUtils.equals(((ozb) lzbVar).custom_prompt, ((ozb) lzbVar2).custom_prompt)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static lzb b(ikb ikbVar) {
        if (ikbVar instanceof kkb) {
            ?? tLObject = new TLObject();
            kkb kkbVar = (kkb) ikbVar;
            tLObject.id = kkbVar.id;
            tLObject.access_hash = kkbVar.access_hash;
            return tLObject;
        } else if (ikbVar instanceof lkb) {
            ?? tLObject2 = new TLObject();
            tLObject2.tone = ((lkb) ikbVar).tone;
            return tLObject2;
        } else {
            return null;
        }
    }
}
