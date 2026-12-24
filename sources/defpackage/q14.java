package defpackage;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
public final class q14 {
    public final s67 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final x14 f;
    public final bs5 g;
    public final b16 h;
    public long i;

    public q14(p14 p14Var) {
        boolean z;
        boolean z2;
        boolean z3 = p14Var.b;
        bs5 bs5Var = p14Var.g;
        if (z3 && p14Var.c) {
            z = false;
        } else {
            z = true;
        }
        alf.p("Audio and video cannot both be removed", z);
        if (d(p14Var.a)) {
            if (p14Var.d != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            alf.f(z2);
            alf.f(!p14Var.b);
            alf.f(p14Var.f.a.isEmpty());
            alf.f(bs5Var == bs5.c);
        }
        bs5Var.getClass();
        this.a = p14Var.a;
        this.b = p14Var.b;
        this.c = p14Var.c;
        this.d = p14Var.d;
        this.e = p14Var.e;
        this.f = p14Var.f;
        this.g = bs5Var;
        this.h = p14Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(s67 s67Var) {
        return Objects.equals(s67Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(s67 s67Var) {
        String str;
        String valueOf;
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        n67 n67Var = s67Var.b;
        i67 i67Var = s67Var.e;
        if (n67Var == null || (lastIndexOf = (uri = n67Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() - 1) {
            str = "UNSET";
        } else {
            str = uri.substring(lastIndexOf + 1);
        }
        jSONObject.put("extension", str);
        if (i67Var.equals(h67.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = i67Var.c;
        if (j == Long.MIN_VALUE) {
            valueOf = "END_OF_SOURCE";
        } else {
            valueOf = String.valueOf(j);
        }
        jSONObject.put("clippingStartMs", i67Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final p14 a() {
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
        x14 x14Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            bw4 listIterator = x14Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((h50) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            bw4 listIterator2 = x14Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((w14) listIterator2.next()).g(j);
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
        alf.q(z);
        long j2 = this.i;
        if (j2 == -9223372036854775807L) {
            i67 i67Var = this.a.e;
            boolean equals = i67Var.equals(h67.i);
            long j3 = i67Var.b;
            long j4 = i67Var.d;
            if (!equals) {
                alf.f(!i67Var.f);
                if (j4 == Long.MIN_VALUE) {
                    j -= j3;
                } else {
                    if (j4 <= j) {
                        z2 = true;
                    }
                    alf.f(z2);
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
            j3e.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
