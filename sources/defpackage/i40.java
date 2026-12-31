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
public final class i40 implements vri {
    public long a;
    public Object b;
    public Object c;

    public i40(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.a = -1L;
                return;
            default:
                this.a = 0L;
                this.b = zye.a;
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

    public static i40 f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new i40(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
            } catch (JSONException e) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e);
                return null;
            }
        }
        return new i40(0L, str, (Object) null);
    }

    public static boolean g(uad uadVar, uad uadVar2) {
        hrc hrcVar;
        if (uadVar != null && uadVar2 != null) {
            hrc hrcVar2 = uadVar.rect;
            if (hrcVar2 == null || (hrcVar = uadVar2.rect) == null || hrcVar2.x != hrcVar.x || hrcVar2.y != hrcVar.y || hrcVar2.w != hrcVar.w || hrcVar2.h != hrcVar.h) {
                return false;
            }
            return true;
        } else if (uadVar != uadVar2) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean h(xad xadVar, xad xadVar2) {
        if ((xadVar instanceof cbd) && (xadVar2 instanceof cbd)) {
            cbd cbdVar = (cbd) xadVar;
            cbd cbdVar2 = (cbd) xadVar2;
            if (g(cbdVar.primary, cbdVar2.primary) && g(cbdVar.secondary, cbdVar2.secondary)) {
                return true;
            }
            return false;
        } else if ((xadVar instanceof yad) && (xadVar2 instanceof yad)) {
            yad yadVar = (yad) xadVar;
            yad yadVar2 = (yad) xadVar2;
            if (yadVar.swapped == yadVar2.swapped && yadVar.pip == yadVar2.pip) {
                return true;
            }
            return false;
        } else if ((xadVar instanceof bbd) && (xadVar2 instanceof bbd)) {
            vad vadVar = ((bbd) xadVar).shape;
            vad vadVar2 = ((bbd) xadVar2).shape;
            if (vadVar != null && vadVar == vadVar2) {
                return true;
            }
            return false;
        } else if ((xadVar instanceof zad) && (xadVar2 instanceof zad)) {
            zad zadVar = (zad) xadVar;
            zad zadVar2 = (zad) xadVar2;
            if (zadVar.left == zadVar2.left && zadVar.bottom == zadVar2.bottom) {
                return true;
            }
            return false;
        } else if ((xadVar instanceof abd) && (xadVar2 instanceof abd)) {
            abd abdVar = (abd) xadVar;
            abd abdVar2 = (abd) xadVar2;
            if (abdVar.x == abdVar2.x && abdVar.y == abdVar2.y) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final j40 a() {
        Object obj;
        boolean z;
        if (!((zye) this.b).p() && (obj = this.c) != null) {
            if (((zye) this.b).b(obj) != -1) {
                z = true;
            } else {
                z = false;
            }
            a7i.f(z);
        }
        return new j40(this);
    }

    public final synchronized tad b(int i, int i2) {
        char c;
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new eh7((byte) 27));
        xad[] xadVarArr = new xad[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            hrc hrcVar = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            nr9 nr9Var = (nr9) arrayList.get(i3);
            xad xadVar = nr9Var.d;
            if (xadVar instanceof cbd) {
                c = 0;
            } else if (xadVar instanceof yad) {
                c = 1;
            } else if (xadVar instanceof bbd) {
                c = 2;
            } else {
                c = 3;
            }
            xad xadVar2 = xadVarArr[c];
            xad xadVar3 = xadVar2;
            if (xadVar2 == null) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            xadVar3 = null;
                        } else {
                            xadVar3 = new TLObject();
                        }
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.shape = vad.videoMessageShapeCircle;
                        xadVar3 = tLObject;
                    }
                } else {
                    xadVar3 = new TLObject();
                }
            }
            if (xadVar3 == null || !h(xadVar3, nr9Var.d) || (nr9Var.c && xadVarArr[c] != null && !zArr[c])) {
                xadVarArr[c] = nr9Var.d;
                zArr[c] = nr9Var.c;
                arrayList2.add(nr9Var);
                if (c == 0) {
                    cbd cbdVar = (cbd) nr9Var.d;
                    uad uadVar = cbdVar.primary;
                    if (uadVar != null) {
                        hrcVar = uadVar.rect;
                    }
                    if (cbdVar.secondary == null && hrcVar != null && hrcVar.x == 0 && hrcVar.y == 0 && hrcVar.w == i * 10 && hrcVar.h == i2 * 10) {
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
                if (((nr9) arrayList2.get(i4)).d instanceof abd) {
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
        tad tadVar = new tad();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            nr9 nr9Var2 = (nr9) arrayList2.get(i5);
            ?? tLObject2 = new TLObject();
            tLObject2.pts = (nr9Var2.b * 90000) / 1000000;
            tLObject2.instant = nr9Var2.c;
            tLObject2.data = nr9Var2.d;
            tadVar.events.add(tLObject2);
        }
        return tadVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new eh7((byte) 27));
        nr9[] nr9VarArr = new nr9[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            nr9 nr9Var = (nr9) arrayList.get(i);
            long j3 = nr9Var.b;
            if (j3 <= j) {
                xad xadVar = nr9Var.d;
                if (xadVar instanceof cbd) {
                    c = 0;
                } else if (!(xadVar instanceof yad)) {
                    if (xadVar instanceof bbd) {
                        c = 2;
                    } else {
                        c = 3;
                    }
                }
                nr9VarArr[c] = nr9Var;
            } else if (j3 < j2) {
                nr9Var.b = j3 - j;
                arrayList2.add(nr9Var);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            nr9 nr9Var2 = nr9VarArr[i2];
            if (nr9Var2 != null) {
                ((ArrayList) this.c).add(new nr9(0L, true, nr9Var2.d));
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
                nr9 nr9Var = (nr9) ((ArrayList) this.b).get(i);
                if (nr9Var.a <= j) {
                    nr9Var.b = j3;
                    ((ArrayList) this.c).add(nr9Var);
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
    public final yy zza() {
        long j = this.a;
        o4f o4fVar = new o4f((byte) 4);
        o4fVar.d = dii.TYPE_THIN;
        qqf qqfVar = new qqf((byte) 26);
        qqfVar.d = ((e0i) this.b).e.a();
        qqfVar.b = (uii) this.c;
        qqfVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        o4fVar.f = new roi(qqfVar);
        return new yy(o4fVar, 0);
    }

    public i40(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public i40(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }
}
