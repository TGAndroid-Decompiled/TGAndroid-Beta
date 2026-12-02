package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.utils.twidget.z;
public final class q7d implements Runnable {
    public final byte a;
    public final z b;

    public q7d(z zVar, byte b) {
        this.a = b;
        this.b = zVar;
    }

    private final void a() {
        t7d t7dVar;
        JSONObject jSONObject;
        j7d j7dVar;
        j7d j7dVar2;
        o7d o7dVar;
        z zVar;
        boolean z;
        String str;
        y6d g;
        int i;
        double d;
        int i2;
        int i3;
        z zVar2 = this.b;
        synchronized (zVar2.s) {
            t7dVar = zVar2.O;
            zVar2.O = null;
            jSONObject = zVar2.P;
            zVar2.P = null;
            zVar2.Q = false;
        }
        if (zVar2.A) {
            if (t7dVar != null) {
                t7dVar.a.b();
                return;
            }
            return;
        }
        if (t7dVar != null && (i3 = zVar2.M) != 0 && Math.abs(t7dVar.d - i3) > 1) {
            t7dVar.a.b();
            zVar2.K = false;
            t7dVar = null;
        }
        if (t7dVar != null) {
            zVar2.N = t7dVar;
            zVar2.K = false;
            j7d j7dVar3 = zVar2.R;
            if (j7dVar3 != null) {
                j7dVar3.h(zVar2);
            }
        }
        if (jSONObject != null && (j7dVar = zVar2.R) != null) {
            String str2 = j7dVar.a;
            if (j7dVar.d != null) {
                y6d g2 = c7d.g(j7dVar);
                if (d21.a && g2 != null) {
                    int optInt = jSONObject.optInt("throttled");
                    double optDouble = jSONObject.optDouble("jsMs", 0.0d);
                    double optDouble2 = jSONObject.optDouble("validatorMs", 0.0d);
                    z = true;
                    str = str2;
                    double optDouble3 = jSONObject.optDouble("queryMs", 0.0d);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i4 = g2.F;
                    int i5 = j7dVar.p;
                    if (i4 == i5 && optInt >= (i2 = g2.G)) {
                        d = optDouble3;
                        i = i2;
                        j7dVar2 = j7dVar;
                    } else {
                        g2.F = i5;
                        i = 0;
                        g2.G = 0;
                        j7dVar2 = j7dVar;
                        d = optDouble3;
                        g2.J = 0.0d;
                        g2.I = 0.0d;
                        g2.H = 0.0d;
                        g2.K = elapsedRealtime;
                    }
                    if (optInt > i) {
                        if (elapsedRealtime - g2.K >= 5000) {
                            StringBuilder p = op8.p("widget ", str, " held by the CPU quota: ");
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
                            ve4.b(p.toString());
                            g2.G = optInt;
                        }
                    }
                    g2.H = optDouble;
                    g2.I = optDouble2;
                    g2.J = d;
                    g2.K = elapsedRealtime;
                } else {
                    j7dVar2 = j7dVar;
                    z = true;
                    str = str2;
                }
                String optString = jSONObject.optString("dead");
                if (!TextUtils.isEmpty(optString) && (g = c7d.g(j7dVar2)) != null) {
                    int i6 = g.E;
                    int i7 = j7dVar2.p;
                    if (i6 != i7) {
                        g.E = i7;
                        g.D++;
                        g.L = z;
                        StringBuilder p2 = op8.p("widget ", str, " stopped (");
                        p2.append(g.D);
                        p2.append("): ");
                        p2.append(optString);
                        ve4.b(p2.toString());
                        c7d.s(g);
                        c7d.b();
                    }
                }
            } else {
                j7dVar2 = j7dVar;
            }
            if (jSONObject.optBoolean("loaded") && j7dVar2.f != null && (zVar = j7dVar2.e) != null) {
                j7dVar2.h(zVar);
            } else if (j7dVar2.f() && (o7dVar = j7dVar2.g) != null) {
                n7d n7dVar = o7dVar.a;
                n7dVar.k();
                n7dVar.i();
            }
        }
    }

    @Override
    public final void run() {
        HashMap hashMap;
        y6d g;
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
                long max = (long) (1.0E9d / Math.max(30.0f, ol.r));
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
                        j7d j7dVar = zVar5.T;
                        String str2 = (String) entry.getKey();
                        JSONObject jSONObject = (JSONObject) entry.getValue();
                        if (j7dVar.d != null && (g = c7d.g(j7dVar)) != null) {
                            String a = g.a();
                            JSONObject jSONObject2 = (JSONObject) c7d.c.get(a);
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            try {
                                jSONObject2.put(str2, jSONObject);
                            } catch (Exception unused) {
                            }
                            c7d.c.put(a, jSONObject2);
                            for (y6d y6dVar : c7d.a.values()) {
                                if (y6dVar.v != null && a.equals(y6dVar.a())) {
                                    j7d j7dVar2 = y6dVar.v;
                                    try {
                                        str = pf6.D0().y.toLanguageTag();
                                    } catch (Exception unused2) {
                                        str = null;
                                    }
                                    String jSONObject3 = jSONObject2.toString();
                                    j7dVar2.s = str;
                                    j7dVar2.t = jSONObject3;
                                }
                            }
                            if ("local".equals(str2)) {
                                c7d.d.put(a, g);
                                hya hyaVar = c7d.e;
                                ol.r(hyaVar);
                                ol.e3(hyaVar, 1000L);
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }
}
