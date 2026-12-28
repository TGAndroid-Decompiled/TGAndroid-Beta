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
public final class n40 implements qgi {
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
                this.b = cne.a;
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

    public static boolean g(i1d i1dVar, i1d i1dVar2) {
        mlc mlcVar;
        if (i1dVar != null && i1dVar2 != null) {
            mlc mlcVar2 = i1dVar.rect;
            if (mlcVar2 == null || (mlcVar = i1dVar2.rect) == null || mlcVar2.x != mlcVar.x || mlcVar2.y != mlcVar.y || mlcVar2.w != mlcVar.w || mlcVar2.h != mlcVar.h) {
                return false;
            }
            return true;
        } else if (i1dVar != i1dVar2) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean h(l1d l1dVar, l1d l1dVar2) {
        if ((l1dVar instanceof q1d) && (l1dVar2 instanceof q1d)) {
            q1d q1dVar = (q1d) l1dVar;
            q1d q1dVar2 = (q1d) l1dVar2;
            if (g(q1dVar.primary, q1dVar2.primary) && g(q1dVar.secondary, q1dVar2.secondary)) {
                return true;
            }
            return false;
        } else if ((l1dVar instanceof m1d) && (l1dVar2 instanceof m1d)) {
            m1d m1dVar = (m1d) l1dVar;
            m1d m1dVar2 = (m1d) l1dVar2;
            if (m1dVar.swapped == m1dVar2.swapped && m1dVar.pip == m1dVar2.pip) {
                return true;
            }
            return false;
        } else if ((l1dVar instanceof p1d) && (l1dVar2 instanceof p1d)) {
            j1d j1dVar = ((p1d) l1dVar).shape;
            j1d j1dVar2 = ((p1d) l1dVar2).shape;
            if (j1dVar != null && j1dVar == j1dVar2) {
                return true;
            }
            return false;
        } else if ((l1dVar instanceof n1d) && (l1dVar2 instanceof n1d)) {
            n1d n1dVar = (n1d) l1dVar;
            n1d n1dVar2 = (n1d) l1dVar2;
            if (n1dVar.left == n1dVar2.left && n1dVar.bottom == n1dVar2.bottom) {
                return true;
            }
            return false;
        } else if ((l1dVar instanceof o1d) && (l1dVar2 instanceof o1d)) {
            o1d o1dVar = (o1d) l1dVar;
            o1d o1dVar2 = (o1d) l1dVar2;
            if (o1dVar.x == o1dVar2.x && o1dVar.y == o1dVar2.y) {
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
        if (!((cne) this.b).p() && (obj = this.c) != null) {
            if (((cne) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            evh.f(z);
        }
        return new o40(this);
    }

    public final synchronized h1d b(int i, int i2) {
        char c;
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new yk7((byte) 24));
        l1d[] l1dVarArr = new l1d[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            mlc mlcVar = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            sv9 sv9Var = (sv9) arrayList.get(i3);
            l1d l1dVar = sv9Var.d;
            if (l1dVar instanceof q1d) {
                c = 0;
            } else if (l1dVar instanceof m1d) {
                c = 1;
            } else if (l1dVar instanceof p1d) {
                c = 2;
            } else {
                c = 3;
            }
            l1d l1dVar2 = l1dVarArr[c];
            l1d l1dVar3 = l1dVar2;
            if (l1dVar2 == null) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            l1dVar3 = null;
                        } else {
                            l1dVar3 = new TLObject();
                        }
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.shape = j1d.videoMessageShapeCircle;
                        l1dVar3 = tLObject;
                    }
                } else {
                    l1dVar3 = new TLObject();
                }
            }
            if (l1dVar3 == null || !h(l1dVar3, sv9Var.d) || (sv9Var.c && l1dVarArr[c] != null && !zArr[c])) {
                l1dVarArr[c] = sv9Var.d;
                zArr[c] = sv9Var.c;
                arrayList2.add(sv9Var);
                if (c == 0) {
                    q1d q1dVar = (q1d) sv9Var.d;
                    i1d i1dVar = q1dVar.primary;
                    if (i1dVar != null) {
                        mlcVar = i1dVar.rect;
                    }
                    if (q1dVar.secondary == null && mlcVar != null && mlcVar.x == 0 && mlcVar.y == 0 && mlcVar.w == i * 10 && mlcVar.h == i2 * 10) {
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
                if (((sv9) arrayList2.get(i4)).d instanceof o1d) {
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
        h1d h1dVar = new h1d();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            sv9 sv9Var2 = (sv9) arrayList2.get(i5);
            ?? tLObject2 = new TLObject();
            tLObject2.pts = (sv9Var2.b * 90000) / 1000000;
            tLObject2.instant = sv9Var2.c;
            tLObject2.data = sv9Var2.d;
            h1dVar.events.add(tLObject2);
        }
        return h1dVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new yk7((byte) 24));
        sv9[] sv9VarArr = new sv9[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            sv9 sv9Var = (sv9) arrayList.get(i);
            long j3 = sv9Var.b;
            if (j3 <= j) {
                l1d l1dVar = sv9Var.d;
                if (l1dVar instanceof q1d) {
                    c = 0;
                } else if (!(l1dVar instanceof m1d)) {
                    if (l1dVar instanceof p1d) {
                        c = 2;
                    } else {
                        c = 3;
                    }
                }
                sv9VarArr[c] = sv9Var;
            } else if (j3 < j2) {
                sv9Var.b = j3 - j;
                arrayList2.add(sv9Var);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            sv9 sv9Var2 = sv9VarArr[i2];
            if (sv9Var2 != null) {
                ((ArrayList) this.c).add(new sv9(0L, true, sv9Var2.d));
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
                sv9 sv9Var = (sv9) ((ArrayList) this.b).get(i);
                if (sv9Var.a <= j) {
                    sv9Var.b = j3;
                    ((ArrayList) this.c).add(sv9Var);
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
        rse rseVar = new rse((byte) 4);
        rseVar.d = x6i.TYPE_THIN;
        y7g y7gVar = new y7g((byte) 22);
        y7gVar.d = ((woh) this.b).e.a();
        y7gVar.b = (o7i) this.c;
        y7gVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        rseVar.f = new mdi(y7gVar);
        return new cz(rseVar, 0);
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
