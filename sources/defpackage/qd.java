package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public abstract class qd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static ikb a(int i, lzb lzbVar) {
        if (lzbVar != null) {
            ArrayList arrayList = gg7.w1(i).U1().b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ikb ikbVar = (ikb) obj;
                if ((lzbVar instanceof nzb) && (ikbVar instanceof kkb) && ((nzb) lzbVar).id == ((kkb) ikbVar).id) {
                    return ikbVar;
                }
                if ((lzbVar instanceof pzb) && (ikbVar instanceof kkb) && TextUtils.equals(((pzb) lzbVar).slug, ((kkb) ikbVar).slug)) {
                    return ikbVar;
                }
                if ((lzbVar instanceof mzb) && (ikbVar instanceof lkb) && TextUtils.equals(((mzb) lzbVar).tone, ((lkb) ikbVar).tone)) {
                    return ikbVar;
                }
            }
            return null;
        }
        return null;
    }

    public static pd b(int i, long j) {
        String str;
        pd pdVar;
        pd pdVar2;
        String str2;
        String str3;
        if (j == 0) {
            return null;
        }
        int i2 = 0;
        if (!nth.B(j)) {
            cw6 e0 = cw6.e0(i);
            e0.l();
            kzb kzbVar = (kzb) e0.u1.f(j);
            if (kzbVar != null) {
                ?? obj = new Object();
                if (TextUtils.isEmpty(kzbVar.to_lang)) {
                    str2 = null;
                } else {
                    str2 = kzbVar.to_lang;
                }
                obj.c = str2;
                lzb d = d(kzbVar.tone);
                obj.d = d;
                obj.b = kzbVar.emojify;
                if (obj.c == null) {
                    i2 = 1;
                }
                obj.f = i2;
                ikb a2 = a(i, d);
                if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                    str3 = a2.title;
                } else {
                    str3 = null;
                }
                String str4 = obj.c;
                if (str4 != null) {
                    String A0 = paf.A0(paf.H0(str4, null, null));
                    if (str3 != null) {
                        A0 = zo6.o(str3, " ", A0);
                    }
                    obj.e = A0;
                } else {
                    if (str3 == null) {
                        str3 = rf6.M0(2131754960, null);
                    }
                    obj.e = str3;
                }
                if (obj.b) {
                    obj.e = c50.k(new StringBuilder(), obj.e, " + Emoji");
                }
                return obj;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            pdVar2 = (pd) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    ?? obj2 = new Object();
                    serializedData.readInt32(false);
                    obj2.f = serializedData.readInt32(false);
                    obj2.a = serializedData.readBool(false);
                    obj2.b = serializedData.readBool(false);
                    if (serializedData.readBool(false)) {
                        str = serializedData.readString(false);
                    } else {
                        str = null;
                    }
                    obj2.c = str;
                    obj2.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        obj2.d = lzb.a(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                    pdVar = obj2;
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, pdVar);
                longSparseArray2.put(j2, Boolean.TRUE);
                pdVar2 = pdVar;
            }
            pdVar = null;
            longSparseArray.put(j2, pdVar);
            longSparseArray2.put(j2, Boolean.TRUE);
            pdVar2 = pdVar;
        }
        if (pdVar2 == null) {
            return null;
        }
        if (!pdVar2.a && !nth.B(j)) {
            return null;
        }
        return pdVar2;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static lzb d(lzb lzbVar) {
        if (((lzbVar instanceof mzb) && TextUtils.isEmpty(((mzb) lzbVar).tone)) || (lzbVar instanceof ozb)) {
            return null;
        }
        return lzbVar;
    }

    public static void e(int i, long j, pd pdVar) {
        boolean z;
        pd pdVar2;
        boolean z2;
        kzb kzbVar;
        kzb kzbVar2;
        String str;
        if (j != 0) {
            boolean z3 = true;
            if (pdVar != null && (pdVar.a || nth.B(j))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                pdVar2 = pdVar;
            } else {
                pdVar2 = null;
            }
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (pdVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, pdVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (pdVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(pdVar2.f);
                    serializedData.writeBool(pdVar2.a);
                    serializedData.writeBool(pdVar2.b);
                    if (pdVar2.c != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    serializedData.writeBool(z2);
                    String str2 = pdVar2.c;
                    if (str2 != null) {
                        serializedData.writeString(str2);
                    }
                    String str3 = pdVar2.e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    serializedData.writeString(str3);
                    lzb d = d(pdVar2.d);
                    if (d == null) {
                        z3 = false;
                    }
                    serializedData.writeBool(z3);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (!nth.B(j)) {
                cw6 e0 = cw6.e0(i);
                if (pdVar != null && !z) {
                    ?? tLObject = new TLObject();
                    tLObject.tone = d(pdVar.d);
                    if (TextUtils.isEmpty(pdVar.c)) {
                        str = null;
                    } else {
                        str = pdVar.c;
                    }
                    tLObject.to_lang = str;
                    tLObject.emojify = pdVar.b;
                    kzbVar = tLObject;
                } else {
                    kzbVar = null;
                }
                if (!nth.B(j)) {
                    h4c n1 = e0.getMessagesController().n1(j);
                    e0.l();
                    kzb kzbVar3 = (kzb) e0.u1.f(j);
                    if (cw6.B0(kzbVar)) {
                        kzbVar2 = null;
                    } else {
                        kzbVar2 = kzbVar;
                    }
                    if (!cw6.k(kzbVar3, kzbVar2)) {
                        e0.H1(j, kzbVar2);
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = n1;
                        tLMethod.style = kzbVar2;
                        e0.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new pn3(e0, j, kzbVar2, kzbVar3));
                    }
                }
            }
        }
    }
}
