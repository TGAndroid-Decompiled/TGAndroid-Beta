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

    public static lpb a(int i, r1c r1cVar) {
        if (r1cVar != null) {
            ArrayList arrayList = gj7.w1(i).U1().b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                lpb lpbVar = (lpb) obj;
                if ((r1cVar instanceof t1c) && (lpbVar instanceof npb) && ((t1c) r1cVar).id == ((npb) lpbVar).id) {
                    return lpbVar;
                }
                if ((r1cVar instanceof v1c) && (lpbVar instanceof npb) && TextUtils.equals(((v1c) r1cVar).slug, ((npb) lpbVar).slug)) {
                    return lpbVar;
                }
                if ((r1cVar instanceof s1c) && (lpbVar instanceof opb) && TextUtils.equals(((s1c) r1cVar).tone, ((opb) lpbVar).tone)) {
                    return lpbVar;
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
        if (!fj3.B(j)) {
            sy6 e0 = sy6.e0(i);
            e0.l();
            q1c q1cVar = (q1c) e0.u1.f(j);
            if (q1cVar != null) {
                ?? obj = new Object();
                if (TextUtils.isEmpty(q1cVar.to_lang)) {
                    str2 = null;
                } else {
                    str2 = q1cVar.to_lang;
                }
                obj.c = str2;
                r1c d = d(q1cVar.tone);
                obj.d = d;
                obj.b = q1cVar.emojify;
                if (obj.c == null) {
                    i2 = 1;
                }
                obj.f = i2;
                lpb a2 = a(i, d);
                if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                    str3 = a2.title;
                } else {
                    str3 = null;
                }
                String str4 = obj.c;
                if (str4 != null) {
                    String B0 = yye.B0(yye.G0(str4, null, null));
                    if (str3 != null) {
                        B0 = ss6.o(str3, " ", B0);
                    }
                    obj.e = B0;
                } else {
                    if (str3 == null) {
                        str3 = ki6.M0(2131754960, null);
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
                        obj2.d = r1c.a(serializedData, serializedData.readInt32(false), false);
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
        if (!ndVar2.a && !fj3.B(j)) {
            return null;
        }
        return ndVar2;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static r1c d(r1c r1cVar) {
        if (((r1cVar instanceof s1c) && TextUtils.isEmpty(((s1c) r1cVar).tone)) || (r1cVar instanceof u1c)) {
            return null;
        }
        return r1cVar;
    }

    public static void e(int i, long j, nd ndVar) {
        boolean z;
        nd ndVar2;
        boolean z2;
        q1c q1cVar;
        q1c q1cVar2;
        String str;
        if (j != 0) {
            boolean z3 = true;
            if (ndVar != null && (ndVar.a || fj3.B(j))) {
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
                    r1c d = d(ndVar2.d);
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
            if (!fj3.B(j)) {
                sy6 e0 = sy6.e0(i);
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
                    q1cVar = tLObject;
                } else {
                    q1cVar = null;
                }
                if (!fj3.B(j)) {
                    p5c n1 = e0.getMessagesController().n1(j);
                    e0.l();
                    q1c q1cVar3 = (q1c) e0.u1.f(j);
                    if (sy6.B0(q1cVar)) {
                        q1cVar2 = null;
                    } else {
                        q1cVar2 = q1cVar;
                    }
                    if (!sy6.k(q1cVar3, q1cVar2)) {
                        e0.H1(j, q1cVar2);
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = n1;
                        tLMethod.style = q1cVar2;
                        e0.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ep3(e0, j, q1cVar2, q1cVar3));
                    }
                }
            }
        }
    }
}
