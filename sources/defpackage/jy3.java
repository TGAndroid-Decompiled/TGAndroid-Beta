package defpackage;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
public final class jy3 {
    public final nz6 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final qy3 f;
    public final dm5 g;
    public final dv5 h;
    public long i;

    public jy3(iy3 iy3Var) {
        boolean z;
        boolean z2;
        boolean z3 = iy3Var.b;
        dm5 dm5Var = iy3Var.g;
        if (z3 && iy3Var.c) {
            z = false;
        } else {
            z = true;
        }
        evh.p("Audio and video cannot both be removed", z);
        if (d(iy3Var.a)) {
            if (iy3Var.d != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            evh.f(z2);
            evh.f(!iy3Var.b);
            evh.f(iy3Var.f.a.isEmpty());
            evh.f(dm5Var == dm5.d);
        }
        dm5Var.getClass();
        this.a = iy3Var.a;
        this.b = iy3Var.b;
        this.c = iy3Var.c;
        this.d = iy3Var.d;
        this.e = iy3Var.e;
        this.f = iy3Var.f;
        this.g = dm5Var;
        this.h = iy3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(nz6 nz6Var) {
        return Objects.equals(nz6Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(nz6 nz6Var) {
        String str;
        String valueOf;
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        iz6 iz6Var = nz6Var.b;
        dz6 dz6Var = nz6Var.e;
        if (iz6Var == null || (lastIndexOf = (uri = iz6Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() - 1) {
            str = "UNSET";
        } else {
            str = uri.substring(lastIndexOf + 1);
        }
        jSONObject.put("extension", str);
        if (dz6Var.equals(cz6.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = dz6Var.c;
        if (j == Long.MIN_VALUE) {
            valueOf = "END_OF_SOURCE";
        } else {
            valueOf = String.valueOf(j);
        }
        jSONObject.put("clippingStartMs", dz6Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final iy3 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.h = this.h;
        return obj;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        qy3 qy3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            xr4 listIterator = qy3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((q40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            xr4 listIterator2 = qy3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((py3) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        boolean z;
        long j = this.d;
        boolean z2 = false;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        long j2 = this.i;
        if (j2 == -9223372036854775807L) {
            dz6 dz6Var = this.a.e;
            boolean equals = dz6Var.equals(cz6.i);
            long j3 = dz6Var.b;
            long j4 = dz6Var.d;
            if (!equals) {
                evh.f(!dz6Var.f);
                if (j4 == Long.MIN_VALUE) {
                    j -= j3;
                } else {
                    if (j4 <= j) {
                        z2 = true;
                    }
                    evh.f(z2);
                    j = j4 - j3;
                }
            }
            this.i = j;
            long b = b(j);
            this.i = b;
            return b;
        }
        return j2;
    }

    public final JSONObject f() {
        Object obj;
        long j = this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mediaItem", e(this.a));
            jSONObject.put("effects", this.f.a());
            jSONObject.put("removeAudio", this.b);
            jSONObject.put("removeVideo", this.c);
            jSONObject.put("durationUs", j);
            if (j != -9223372036854775807L) {
                obj = Long.valueOf(c());
            } else {
                obj = "N/A";
            }
            jSONObject.put("presentationDuration", obj);
            return jSONObject;
        } catch (JSONException e) {
            cdg.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
