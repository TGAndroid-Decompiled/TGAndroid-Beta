package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public abstract class od {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static srb a(int i, i4c i4cVar) {
        if (i4cVar != null) {
            ArrayList arrayList = mk7.w1(i).U1().b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                srb srbVar = (srb) obj;
                if ((i4cVar instanceof k4c) && (srbVar instanceof urb) && ((k4c) i4cVar).id == ((urb) srbVar).id) {
                    return srbVar;
                }
                if ((i4cVar instanceof m4c) && (srbVar instanceof urb) && TextUtils.equals(((m4c) i4cVar).slug, ((urb) srbVar).slug)) {
                    return srbVar;
                }
                if ((i4cVar instanceof j4c) && (srbVar instanceof vrb) && TextUtils.equals(((j4c) i4cVar).tone, ((vrb) srbVar).tone)) {
                    return srbVar;
                }
            }
            return null;
        }
        return null;
    }

    public static nd b(int i, long j) {
        String str;
        nd ndVar;
        nd ndVar2;
        String str2;
        String str3;
        if (j == 0) {
            return null;
        }
        int i2 = 0;
        if (!gj3.B(j)) {
            zz6 e0 = zz6.e0(i);
            e0.l();
            h4c h4cVar = (h4c) e0.u1.f(j);
            if (h4cVar != null) {
                ?? obj = new Object();
                if (TextUtils.isEmpty(h4cVar.to_lang)) {
                    str2 = null;
                } else {
                    str2 = h4cVar.to_lang;
                }
                obj.c = str2;
                i4c d = d(h4cVar.tone);
                obj.d = d;
                obj.b = h4cVar.emojify;
                if (obj.c == null) {
                    i2 = 1;
                }
                obj.f = i2;
                srb a2 = a(i, d);
                if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                    str3 = a2.title;
                } else {
                    str3 = null;
                }
                String str4 = obj.c;
                if (str4 != null) {
                    String B0 = h2f.B0(h2f.H0(str4, null, null));
                    if (str3 != null) {
                        B0 = zt6.o(str3, " ", B0);
                    }
                    obj.e = B0;
                } else {
                    if (str3 == null) {
                        str3 = fj6.M0(2131754960, null);
                    }
                    obj.e = str3;
                }
                if (obj.b) {
                    obj.e = h50.k(new StringBuilder(), obj.e, " + Emoji");
                }
                return obj;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            ndVar2 = (nd) longSparseArray.get(j2);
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
                        obj2.d = i4c.a(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                    ndVar = obj2;
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, ndVar);
                longSparseArray2.put(j2, Boolean.TRUE);
                ndVar2 = ndVar;
            }
            ndVar = null;
            longSparseArray.put(j2, ndVar);
            longSparseArray2.put(j2, Boolean.TRUE);
            ndVar2 = ndVar;
        }
        if (ndVar2 == null) {
            return null;
        }
        if (!ndVar2.a && !gj3.B(j)) {
            return null;
        }
        return ndVar2;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static i4c d(i4c i4cVar) {
        if (((i4cVar instanceof j4c) && TextUtils.isEmpty(((j4c) i4cVar).tone)) || (i4cVar instanceof l4c)) {
            return null;
        }
        return i4cVar;
    }

    public static void e(int i, long j, nd ndVar) {
        boolean z;
        nd ndVar2;
        boolean z2;
        h4c h4cVar;
        h4c h4cVar2;
        String str;
        if (j != 0) {
            boolean z3 = true;
            if (ndVar != null && (ndVar.a || gj3.B(j))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ndVar2 = ndVar;
            } else {
                ndVar2 = null;
            }
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (ndVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, ndVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (ndVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(ndVar2.f);
                    serializedData.writeBool(ndVar2.a);
                    serializedData.writeBool(ndVar2.b);
                    if (ndVar2.c != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    serializedData.writeBool(z2);
                    String str2 = ndVar2.c;
                    if (str2 != null) {
                        serializedData.writeString(str2);
                    }
                    String str3 = ndVar2.e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    serializedData.writeString(str3);
                    i4c d = d(ndVar2.d);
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
            if (!gj3.B(j)) {
                zz6 e0 = zz6.e0(i);
                if (ndVar != null && !z) {
                    ?? tLObject = new TLObject();
                    tLObject.tone = d(ndVar.d);
                    if (TextUtils.isEmpty(ndVar.c)) {
                        str = null;
                    } else {
                        str = ndVar.c;
                    }
                    tLObject.to_lang = str;
                    tLObject.emojify = ndVar.b;
                    h4cVar = tLObject;
                } else {
                    h4cVar = null;
                }
                if (!gj3.B(j)) {
                    g8c n1 = e0.getMessagesController().n1(j);
                    e0.l();
                    h4c h4cVar3 = (h4c) e0.u1.f(j);
                    if (zz6.B0(h4cVar)) {
                        h4cVar2 = null;
                    } else {
                        h4cVar2 = h4cVar;
                    }
                    if (!zz6.k(h4cVar3, h4cVar2)) {
                        e0.H1(j, h4cVar2);
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = n1;
                        tLMethod.style = h4cVar2;
                        e0.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new fp3(e0, j, h4cVar2, h4cVar3));
                    }
                }
            }
        }
    }
}
