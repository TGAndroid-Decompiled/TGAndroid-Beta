package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;
public final class f4d implements Runnable {
    public final byte a;
    public final z b;

    public f4d(z zVar, byte b) {
        this.a = b;
        this.b = zVar;
    }

    private final void a() {
        i4d i4dVar;
        JSONObject jSONObject;
        y3d y3dVar;
        y3d y3dVar2;
        d4d d4dVar;
        z zVar;
        boolean z;
        String str;
        o3d g;
        int i;
        double d;
        int i2;
        int i3;
        z zVar2 = this.b;
        synchronized (zVar2.s) {
            i4dVar = zVar2.O;
            zVar2.O = null;
            jSONObject = zVar2.P;
            zVar2.P = null;
            zVar2.Q = false;
        }
        if (zVar2.A) {
            if (i4dVar != null) {
                i4dVar.a.b();
                return;
            }
            return;
        }
        if (i4dVar != null && (i3 = zVar2.M) != 0 && Math.abs(i4dVar.d - i3) > 1) {
            i4dVar.a.b();
            zVar2.K = false;
            i4dVar = null;
        }
        if (i4dVar != null) {
            zVar2.N = i4dVar;
            zVar2.K = false;
            y3d y3dVar3 = zVar2.R;
            if (y3dVar3 != null) {
                y3dVar3.h(zVar2);
            }
        }
        if (jSONObject != null && (y3dVar = zVar2.R) != null) {
            String str2 = y3dVar.a;
            if (y3dVar.d != null) {
                o3d g2 = r3d.g(y3dVar);
                if (f21.a && g2 != null) {
                    int optInt = jSONObject.optInt("throttled");
                    double optDouble = jSONObject.optDouble("jsMs", 0.0d);
                    double optDouble2 = jSONObject.optDouble("validatorMs", 0.0d);
                    z = true;
                    str = str2;
                    double optDouble3 = jSONObject.optDouble("queryMs", 0.0d);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i4 = g2.F;
                    int i5 = y3dVar.p;
                    if (i4 == i5 && optInt >= (i2 = g2.G)) {
                        d = optDouble3;
                        i = i2;
                        y3dVar2 = y3dVar;
                    } else {
                        g2.F = i5;
                        i = 0;
                        g2.G = 0;
                        y3dVar2 = y3dVar;
                        d = optDouble3;
                        g2.J = 0.0d;
                        g2.I = 0.0d;
                        g2.H = 0.0d;
                        g2.K = elapsedRealtime;
                    }
                    if (optInt > i) {
                        if (elapsedRealtime - g2.K >= 5000) {
                            StringBuilder p = um8.p("widget ", str, " held by the CPU quota: ");
                            p.append(optInt - g2.G);
                            p.append(" tasks deferred in ");
                            p.append(elapsedRealtime - g2.K);
                            p.append(" ms (JavaScript ");
                            p.append(Math.round(optDouble - g2.H));
                            p.append(" ms, validator ");
                            p.append(Math.round(optDouble2 - g2.I));
                            p.append(" ms, layout queries ");
                            p.append(Math.round(d - g2.J));
                            p.append(" ms; ");
                            p.append(optInt);
                            p.append(" deferred in all); last: ");
                            p.append(jSONObject.optString("throttle"));
                            fd4.b(p.toString());
                            g2.G = optInt;
                        }
                    }
                    g2.H = optDouble;
                    g2.I = optDouble2;
                    g2.J = d;
                    g2.K = elapsedRealtime;
                } else {
                    y3dVar2 = y3dVar;
                    z = true;
                    str = str2;
                }
                String optString = jSONObject.optString("dead");
                if (!TextUtils.isEmpty(optString) && (g = r3d.g(y3dVar2)) != null) {
                    int i6 = g.E;
                    int i7 = y3dVar2.p;
                    if (i6 != i7) {
                        g.E = i7;
                        g.D++;
                        g.L = z;
                        StringBuilder p2 = um8.p("widget ", str, " stopped (");
                        p2.append(g.D);
                        p2.append("): ");
                        p2.append(optString);
                        fd4.b(p2.toString());
                        r3d.s(g);
                        r3d.b();
                    }
                }
            } else {
                y3dVar2 = y3dVar;
            }
            if (jSONObject.optBoolean("loaded") && y3dVar2.f != null && (zVar = y3dVar2.e) != null) {
                y3dVar2.h(zVar);
            } else if (y3dVar2.f() && (d4dVar = y3dVar2.g) != null) {
                c4d c4dVar = d4dVar.a;
                c4dVar.i();
                c4dVar.f();
            }
        }
    }

    @Override
    public final void run() {
        HashMap hashMap;
        o3d g;
        String str;
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                this.b.e();
                return;
            case 2:
                z zVar = this.b;
                zVar.r.set(true);
                zVar.e();
                return;
            case 3:
                z zVar2 = this.b;
                zVar2.a0 = false;
                long j = zVar2.v;
                if (!zVar2.A && j != 0 && zVar2.o.get()) {
                    if (zVar2.L && SystemClock.uptimeMillis() - zVar2.Z > 15000) {
                        zVar2.c.f(j);
                        return;
                    }
                    zVar2.a0 = true;
                    zVar2.a.postDelayed(zVar2.b0, 5000L);
                    return;
                }
                return;
            case 4:
                z zVar3 = this.b;
                long j2 = zVar3.v;
                long nanoTime = System.nanoTime();
                long max = (long) (1.0E9d / Math.max(30.0f, hm.r));
                if (!zVar3.A && j2 != 0 && zVar3.L && zVar3.p.get() && nanoTime - zVar3.c0 >= (max * 9) / 10 && zVar3.o.compareAndSet(false, true)) {
                    zVar3.p.set(false);
                    zVar3.c0 = nanoTime;
                    zVar3.Z = SystemClock.uptimeMillis();
                    if (!zVar3.a0) {
                        zVar3.a0 = true;
                        zVar3.a.postDelayed(zVar3.b0, 5000L);
                    }
                    zVar3.c.j(j2, ((float) (nanoTime - zVar3.m)) / 1000000.0f, true, false, false);
                    return;
                }
                zVar3.e();
                return;
            case 5:
                z zVar4 = this.b;
                zVar4.y.set(false);
                float f = zVar4.x;
                if (!zVar4.A) {
                    zVar4.a.removeCallbacks(zVar4.X);
                    int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                    if (i > 0) {
                        zVar4.a.postDelayed(zVar4.X, (long) Math.ceil(Math.min(f, 3600000.0f)));
                        return;
                    } else if (i == 0) {
                        zVar4.e();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                z zVar5 = this.b;
                synchronized (zVar5.w) {
                    hashMap = new HashMap(zVar5.w);
                    zVar5.w.clear();
                }
                if (zVar5.T != null) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        y3d y3dVar = zVar5.T;
                        String str2 = (String) entry.getKey();
                        JSONObject jSONObject = (JSONObject) entry.getValue();
                        if (y3dVar.d != null && (g = r3d.g(y3dVar)) != null) {
                            String a = g.a();
                            JSONObject jSONObject2 = (JSONObject) r3d.c.get(a);
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            try {
                                jSONObject2.put(str2, jSONObject);
                            } catch (Exception unused) {
                            }
                            r3d.c.put(a, jSONObject2);
                            for (o3d o3dVar : r3d.a.values()) {
                                if (o3dVar.v != null && a.equals(o3dVar.a())) {
                                    y3d y3dVar2 = o3dVar.v;
                                    try {
                                        str = nd6.D0().y.toLanguageTag();
                                    } catch (Exception unused2) {
                                        str = null;
                                    }
                                    String jSONObject3 = jSONObject2.toString();
                                    y3dVar2.s = str;
                                    y3dVar2.t = jSONObject3;
                                }
                            }
                            if ("local".equals(str2)) {
                                r3d.d.put(a, g);
                                jva jvaVar = r3d.e;
                                hm.r(jvaVar);
                                hm.d3(jvaVar, 1000L);
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }
}
