package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
public final class n40 implements kki {
    public long a;
    public Object b;
    public Object c;

    public n40(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.a = -1L;
                return;
            default:
                this.a = 0L;
                this.b = dqe.a;
                this.c = null;
                return;
        }
    }

    public static String c(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static n40 f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new n40(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new n40(0L, str, (Object) null);
    }

    public static boolean g(c4d c4dVar, c4d c4dVar2) {
        eoc eocVar;
        if (c4dVar != null && c4dVar2 != null) {
            eoc eocVar2 = c4dVar.rect;
            if (eocVar2 == null || (eocVar = c4dVar2.rect) == null || eocVar2.x != eocVar.x || eocVar2.y != eocVar.y || eocVar2.w != eocVar.w || eocVar2.h != eocVar.h) {
                return false;
            }
            return true;
        } else if (c4dVar != c4dVar2) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean h(f4d f4dVar, f4d f4dVar2) {
        if ((f4dVar instanceof k4d) && (f4dVar2 instanceof k4d)) {
            k4d k4dVar = (k4d) f4dVar;
            k4d k4dVar2 = (k4d) f4dVar2;
            if (g(k4dVar.primary, k4dVar2.primary) && g(k4dVar.secondary, k4dVar2.secondary)) {
                return true;
            }
            return false;
        } else if ((f4dVar instanceof g4d) && (f4dVar2 instanceof g4d)) {
            g4d g4dVar = (g4d) f4dVar;
            g4d g4dVar2 = (g4d) f4dVar2;
            if (g4dVar.swapped == g4dVar2.swapped && g4dVar.pip == g4dVar2.pip) {
                return true;
            }
            return false;
        } else if ((f4dVar instanceof j4d) && (f4dVar2 instanceof j4d)) {
            d4d d4dVar = ((j4d) f4dVar).shape;
            d4d d4dVar2 = ((j4d) f4dVar2).shape;
            if (d4dVar != null && d4dVar == d4dVar2) {
                return true;
            }
            return false;
        } else if ((f4dVar instanceof h4d) && (f4dVar2 instanceof h4d)) {
            h4d h4dVar = (h4d) f4dVar;
            h4d h4dVar2 = (h4d) f4dVar2;
            if (h4dVar.left == h4dVar2.left && h4dVar.bottom == h4dVar2.bottom) {
                return true;
            }
            return false;
        } else if ((f4dVar instanceof i4d) && (f4dVar2 instanceof i4d)) {
            i4d i4dVar = (i4d) f4dVar;
            i4d i4dVar2 = (i4d) f4dVar2;
            if (i4dVar.x == i4dVar2.x && i4dVar.y == i4dVar2.y) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final o40 a() {
        Object obj;
        boolean z;
        if (!((dqe) this.b).p() && (obj = this.c) != null) {
            if (((dqe) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            wyh.f(z);
        }
        return new o40(this);
    }

    public final synchronized b4d b(int i, int i2) {
        char c;
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new il7((byte) 27));
        f4d[] f4dVarArr = new f4d[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            eoc eocVar = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            mx9 mx9Var = (mx9) arrayList.get(i3);
            f4d f4dVar = mx9Var.d;
            if (f4dVar instanceof k4d) {
                c = 0;
            } else if (f4dVar instanceof g4d) {
                c = 1;
            } else if (f4dVar instanceof j4d) {
                c = 2;
            } else {
                c = 3;
            }
            f4d f4dVar2 = f4dVarArr[c];
            f4d f4dVar3 = f4dVar2;
            if (f4dVar2 == null) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            f4dVar3 = null;
                        } else {
                            f4dVar3 = new TLObject();
                        }
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.shape = d4d.videoMessageShapeCircle;
                        f4dVar3 = tLObject;
                    }
                } else {
                    f4dVar3 = new TLObject();
                }
            }
            if (f4dVar3 == null || !h(f4dVar3, mx9Var.d) || (mx9Var.c && f4dVarArr[c] != null && !zArr[c])) {
                f4dVarArr[c] = mx9Var.d;
                zArr[c] = mx9Var.c;
                arrayList2.add(mx9Var);
                if (c == 0) {
                    k4d k4dVar = (k4d) mx9Var.d;
                    c4d c4dVar = k4dVar.primary;
                    if (c4dVar != null) {
                        eocVar = c4dVar.rect;
                    }
                    if (k4dVar.secondary == null && eocVar != null && eocVar.x == 0 && eocVar.y == 0 && eocVar.w == i * 10 && eocVar.h == i2 * 10) {
                    }
                }
                z = false;
            }
            i3++;
        }
        if (z) {
            return null;
        }
        while (arrayList2.size() > 1024) {
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i4 < arrayList2.size() && arrayList2.size() > 1024) {
                if (((mx9) arrayList2.get(i4)).d instanceof i4d) {
                    if (z3) {
                        arrayList2.remove(i4);
                        i4--;
                        z2 = true;
                    }
                    z3 = !z3;
                }
                i4++;
            }
            if (!z2) {
                break;
            }
        }
        b4d b4dVar = new b4d();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            mx9 mx9Var2 = (mx9) arrayList2.get(i5);
            ?? tLObject2 = new TLObject();
            tLObject2.pts = (mx9Var2.b * 90000) / 1000000;
            tLObject2.instant = mx9Var2.c;
            tLObject2.data = mx9Var2.d;
            b4dVar.events.add(tLObject2);
        }
        return b4dVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new il7((byte) 27));
        mx9[] mx9VarArr = new mx9[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            mx9 mx9Var = (mx9) arrayList.get(i);
            long j3 = mx9Var.b;
            if (j3 <= j) {
                f4d f4dVar = mx9Var.d;
                if (f4dVar instanceof k4d) {
                    c = 0;
                } else if (!(f4dVar instanceof g4d)) {
                    if (f4dVar instanceof j4d) {
                        c = 2;
                    } else {
                        c = 3;
                    }
                }
                mx9VarArr[c] = mx9Var;
            } else if (j3 < j2) {
                mx9Var.b = j3 - j;
                arrayList2.add(mx9Var);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            mx9 mx9Var2 = mx9VarArr[i2];
            if (mx9Var2 != null) {
                ((ArrayList) this.c).add(new mx9(0L, true, mx9Var2.d));
            }
        }
        ((ArrayList) this.c).addAll(arrayList2);
    }

    public final synchronized void e(long j, long j2) {
        long j3;
        if (!((ArrayList) this.b).isEmpty()) {
            long j4 = this.a;
            if (j4 >= 0 && j2 > j4) {
                j3 = j2 - Math.min((j2 - j4) / 2, 8000L);
            } else {
                j3 = j2;
            }
            int i = 0;
            while (i < ((ArrayList) this.b).size()) {
                mx9 mx9Var = (mx9) ((ArrayList) this.b).get(i);
                if (mx9Var.a <= j) {
                    mx9Var.b = j3;
                    ((ArrayList) this.c).add(mx9Var);
                    ((ArrayList) this.b).remove(i);
                    i--;
                }
                i++;
            }
        }
        this.a = j2;
    }

    public final synchronized void i() {
        ((ArrayList) this.b).clear();
        this.a = -1L;
    }

    public final synchronized void j() {
        ((ArrayList) this.b).clear();
    }

    @Override
    public final cz zza() {
        long j = this.a;
        sve sveVar = new sve((byte) 4);
        sveVar.d = qai.TYPE_THIN;
        sbg sbgVar = new sbg((byte) 21);
        sbgVar.d = ((qsh) this.b).e.a();
        sbgVar.b = (hbi) this.c;
        sbgVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        sveVar.f = new ghi(sbgVar);
        return new cz(sveVar, 0);
    }

    public n40(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public n40(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }
}
