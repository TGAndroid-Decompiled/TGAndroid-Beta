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
public final class c50 implements jqh {
    public long a;
    public Object b;
    public Object c;

    public c50(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.a = -1L;
                return;
            default:
                this.a = 0L;
                this.b = awd.a;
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

    public static c50 f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new c50(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new c50(0L, str, (Object) null);
    }

    public static boolean g(egc egcVar, egc egcVar2) {
        l7c l7cVar;
        if (egcVar != null && egcVar2 != null) {
            l7c l7cVar2 = egcVar.rect;
            if (l7cVar2 == null || (l7cVar = egcVar2.rect) == null || l7cVar2.x != l7cVar.x || l7cVar2.y != l7cVar.y || l7cVar2.w != l7cVar.w || l7cVar2.h != l7cVar.h) {
                return false;
            }
            return true;
        } else if (egcVar != egcVar2) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean h(hgc hgcVar, hgc hgcVar2) {
        if ((hgcVar instanceof mgc) && (hgcVar2 instanceof mgc)) {
            mgc mgcVar = (mgc) hgcVar;
            mgc mgcVar2 = (mgc) hgcVar2;
            if (g(mgcVar.primary, mgcVar2.primary) && g(mgcVar.secondary, mgcVar2.secondary)) {
                return true;
            }
            return false;
        } else if ((hgcVar instanceof igc) && (hgcVar2 instanceof igc)) {
            igc igcVar = (igc) hgcVar;
            igc igcVar2 = (igc) hgcVar2;
            if (igcVar.swapped == igcVar2.swapped && igcVar.pip == igcVar2.pip) {
                return true;
            }
            return false;
        } else if ((hgcVar instanceof lgc) && (hgcVar2 instanceof lgc)) {
            fgc fgcVar = ((lgc) hgcVar).shape;
            fgc fgcVar2 = ((lgc) hgcVar2).shape;
            if (fgcVar != null && fgcVar == fgcVar2) {
                return true;
            }
            return false;
        } else if ((hgcVar instanceof jgc) && (hgcVar2 instanceof jgc)) {
            jgc jgcVar = (jgc) hgcVar;
            jgc jgcVar2 = (jgc) hgcVar2;
            if (jgcVar.left == jgcVar2.left && jgcVar.bottom == jgcVar2.bottom) {
                return true;
            }
            return false;
        } else if ((hgcVar instanceof kgc) && (hgcVar2 instanceof kgc)) {
            kgc kgcVar = (kgc) hgcVar;
            kgc kgcVar2 = (kgc) hgcVar2;
            if (kgcVar.x == kgcVar2.x && kgcVar.y == kgcVar2.y) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final d50 a() {
        Object obj;
        boolean z;
        if (!((awd) this.b).p() && (obj = this.c) != null) {
            if (((awd) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            i4h.f(z);
        }
        return new d50(this);
    }

    public final synchronized dgc b(int i, int i2) {
        char c;
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new sv7((byte) 23));
        hgc[] hgcVarArr = new hgc[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            l7c l7cVar = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            a5a a5aVar = (a5a) arrayList.get(i3);
            hgc hgcVar = a5aVar.d;
            if (hgcVar instanceof mgc) {
                c = 0;
            } else if (hgcVar instanceof igc) {
                c = 1;
            } else if (hgcVar instanceof lgc) {
                c = 2;
            } else {
                c = 3;
            }
            hgc hgcVar2 = hgcVarArr[c];
            hgc hgcVar3 = hgcVar2;
            if (hgcVar2 == null) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            hgcVar3 = null;
                        } else {
                            hgcVar3 = new TLObject();
                        }
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.shape = fgc.videoMessageShapeCircle;
                        hgcVar3 = tLObject;
                    }
                } else {
                    hgcVar3 = new TLObject();
                }
            }
            if (hgcVar3 == null || !h(hgcVar3, a5aVar.d) || (a5aVar.c && hgcVarArr[c] != null && !zArr[c])) {
                hgcVarArr[c] = a5aVar.d;
                zArr[c] = a5aVar.c;
                arrayList2.add(a5aVar);
                if (c == 0) {
                    mgc mgcVar = (mgc) a5aVar.d;
                    egc egcVar = mgcVar.primary;
                    if (egcVar != null) {
                        l7cVar = egcVar.rect;
                    }
                    if (mgcVar.secondary == null && l7cVar != null && l7cVar.x == 0 && l7cVar.y == 0 && l7cVar.w == i * 10 && l7cVar.h == i2 * 10) {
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
                if (((a5a) arrayList2.get(i4)).d instanceof kgc) {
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
        dgc dgcVar = new dgc();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            a5a a5aVar2 = (a5a) arrayList2.get(i5);
            ?? tLObject2 = new TLObject();
            tLObject2.pts = (a5aVar2.b * 90000) / 1000000;
            tLObject2.instant = a5aVar2.c;
            tLObject2.data = a5aVar2.d;
            dgcVar.events.add(tLObject2);
        }
        return dgcVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new sv7((byte) 23));
        a5a[] a5aVarArr = new a5a[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            a5a a5aVar = (a5a) arrayList.get(i);
            long j3 = a5aVar.b;
            if (j3 <= j) {
                hgc hgcVar = a5aVar.d;
                if (hgcVar instanceof mgc) {
                    c = 0;
                } else if (!(hgcVar instanceof igc)) {
                    if (hgcVar instanceof lgc) {
                        c = 2;
                    } else {
                        c = 3;
                    }
                }
                a5aVarArr[c] = a5aVar;
            } else if (j3 < j2) {
                a5aVar.b = j3 - j;
                arrayList2.add(a5aVar);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            a5a a5aVar2 = a5aVarArr[i2];
            if (a5aVar2 != null) {
                ((ArrayList) this.c).add(new a5a(0L, true, a5aVar2.d));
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
                a5a a5aVar = (a5a) ((ArrayList) this.b).get(i);
                if (a5aVar.a <= j) {
                    a5aVar.b = j3;
                    ((ArrayList) this.c).add(a5aVar);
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
    public final rz zza() {
        long j = this.a;
        r1e r1eVar = new r1e((byte) 4);
        r1eVar.d = pgh.TYPE_THIN;
        nof nofVar = new nof((byte) 17);
        nofVar.d = ((pyg) this.b).e.a();
        nofVar.b = (ghh) this.c;
        nofVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        r1eVar.f = new enh(nofVar);
        return new rz(r1eVar, 0);
    }

    public c50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public c50(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }
}
