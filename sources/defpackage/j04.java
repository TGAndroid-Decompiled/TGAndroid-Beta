package defpackage;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
public final class j04 {
    public final g57 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final q04 f;
    public final uq5 g;
    public final uz5 h;
    public long i;

    public j04(i04 i04Var) {
        boolean z;
        boolean z2;
        boolean z3 = i04Var.b;
        uq5 uq5Var = i04Var.g;
        if (z3 && i04Var.c) {
            z = false;
        } else {
            z = true;
        }
        nif.p("Audio and video cannot both be removed", z);
        if (d(i04Var.a)) {
            if (i04Var.d != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            nif.f(z2);
            nif.f(!i04Var.b);
            nif.f(i04Var.f.a.isEmpty());
            nif.f(uq5Var == uq5.c);
        }
        uq5Var.getClass();
        this.a = i04Var.a;
        this.b = i04Var.b;
        this.c = i04Var.c;
        this.d = i04Var.d;
        this.e = i04Var.e;
        this.f = i04Var.f;
        this.g = uq5Var;
        this.h = i04Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(g57 g57Var) {
        return Objects.equals(g57Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(g57 g57Var) {
        String str;
        String valueOf;
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        b57 b57Var = g57Var.b;
        w47 w47Var = g57Var.e;
        if (b57Var == null || (lastIndexOf = (uri = b57Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() - 1) {
            str = "UNSET";
        } else {
            str = uri.substring(lastIndexOf + 1);
        }
        jSONObject.put("extension", str);
        if (w47Var.equals(v47.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = w47Var.c;
        if (j == Long.MIN_VALUE) {
            valueOf = "END_OF_SOURCE";
        } else {
            valueOf = String.valueOf(j);
        }
        jSONObject.put("clippingStartMs", w47Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final i04 a() {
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
        q04 q04Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            xu4 listIterator = q04Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((g40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            xu4 listIterator2 = q04Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((p04) listIterator2.next()).g(j);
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
        nif.q(z);
        long j2 = this.i;
        if (j2 == -9223372036854775807L) {
            w47 w47Var = this.a.e;
            boolean equals = w47Var.equals(v47.i);
            long j3 = w47Var.b;
            long j4 = w47Var.d;
            if (!equals) {
                nif.f(!w47Var.f);
                if (j4 == Long.MIN_VALUE) {
                    j -= j3;
                } else {
                    if (j4 <= j) {
                        z2 = true;
                    }
                    nif.f(z2);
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
            v0e.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
