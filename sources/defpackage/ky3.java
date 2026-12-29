package defpackage;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
public final class ky3 {
    public final u07 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final ry3 f;
    public final fm5 g;
    public final fv5 h;
    public long i;

    public ky3(jy3 jy3Var) {
        boolean z;
        boolean z2;
        boolean z3 = jy3Var.b;
        fm5 fm5Var = jy3Var.g;
        if (z3 && jy3Var.c) {
            z = false;
        } else {
            z = true;
        }
        wyh.p("Audio and video cannot both be removed", z);
        if (d(jy3Var.a)) {
            if (jy3Var.d != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            wyh.f(z2);
            wyh.f(!jy3Var.b);
            wyh.f(jy3Var.f.a.isEmpty());
            wyh.f(fm5Var == fm5.d);
        }
        fm5Var.getClass();
        this.a = jy3Var.a;
        this.b = jy3Var.b;
        this.c = jy3Var.c;
        this.d = jy3Var.d;
        this.e = jy3Var.e;
        this.f = jy3Var.f;
        this.g = fm5Var;
        this.h = jy3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(u07 u07Var) {
        return Objects.equals(u07Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(u07 u07Var) {
        String str;
        String valueOf;
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        p07 p07Var = u07Var.b;
        k07 k07Var = u07Var.e;
        if (p07Var == null || (lastIndexOf = (uri = p07Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() - 1) {
            str = "UNSET";
        } else {
            str = uri.substring(lastIndexOf + 1);
        }
        jSONObject.put("extension", str);
        if (k07Var.equals(j07.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = k07Var.c;
        if (j == Long.MIN_VALUE) {
            valueOf = "END_OF_SOURCE";
        } else {
            valueOf = String.valueOf(j);
        }
        jSONObject.put("clippingStartMs", k07Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final jy3 a() {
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
        ry3 ry3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            yr4 listIterator = ry3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((q40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            yr4 listIterator2 = ry3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((qy3) listIterator2.next()).g(j);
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
        wyh.q(z);
        long j2 = this.i;
        if (j2 == -9223372036854775807L) {
            k07 k07Var = this.a.e;
            boolean equals = k07Var.equals(j07.i);
            long j3 = k07Var.b;
            long j4 = k07Var.d;
            if (!equals) {
                wyh.f(!k07Var.f);
                if (j4 == Long.MIN_VALUE) {
                    j -= j3;
                } else {
                    if (j4 <= j) {
                        z2 = true;
                    }
                    wyh.f(z2);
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
            tgg.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
