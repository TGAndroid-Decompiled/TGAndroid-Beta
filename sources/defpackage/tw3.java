package defpackage;

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
public final class tw3 {
    public final ww6 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final ax3 f;
    public final bj5 g;
    public final vr5 h;
    public long i;

    public tw3(sw3 sw3Var) {
        boolean z;
        boolean z2;
        boolean z3 = sw3Var.b;
        bj5 bj5Var = sw3Var.g;
        if (z3 && sw3Var.c) {
            z = false;
        } else {
            z = true;
        }
        a7i.p("Audio and video cannot both be removed", z);
        if (d(sw3Var.a)) {
            if (sw3Var.d != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            a7i.f(z2);
            a7i.f(!sw3Var.b);
            a7i.f(sw3Var.f.a.isEmpty());
            a7i.f(bj5Var == bj5.d);
        }
        bj5Var.getClass();
        this.a = sw3Var.a;
        this.b = sw3Var.b;
        this.c = sw3Var.c;
        this.d = sw3Var.d;
        this.e = sw3Var.e;
        this.f = sw3Var.f;
        this.g = bj5Var;
        this.h = sw3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(ww6 ww6Var) {
        return Objects.equals(ww6Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(ww6 ww6Var) {
        String str;
        String valueOf;
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        sw6 sw6Var = ww6Var.b;
        nw6 nw6Var = ww6Var.e;
        if (sw6Var == null || (lastIndexOf = (uri = sw6Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() - 1) {
            str = "UNSET";
        } else {
            str = uri.substring(lastIndexOf + 1);
        }
        jSONObject.put("extension", str);
        if (nw6Var.equals(mw6.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = nw6Var.c;
        if (j == Long.MIN_VALUE) {
            valueOf = "END_OF_SOURCE";
        } else {
            valueOf = String.valueOf(j);
        }
        jSONObject.put("clippingStartMs", nw6Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final sw3 a() {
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
        ax3 ax3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            mp4 listIterator = ax3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((l40) listIterator.next()).j(j2);
            }
        }
        if (!this.c) {
            mp4 listIterator2 = ax3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((zw3) listIterator2.next()).g(j);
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
        a7i.q(z);
        long j2 = this.i;
        if (j2 == -9223372036854775807L) {
            nw6 nw6Var = this.a.e;
            boolean equals = nw6Var.equals(mw6.i);
            long j3 = nw6Var.b;
            long j4 = nw6Var.d;
            if (!equals) {
                a7i.f(!nw6Var.f);
                if (j4 == Long.MIN_VALUE) {
                    j -= j3;
                } else {
                    if (j4 <= j) {
                        z2 = true;
                    }
                    a7i.f(z2);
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
            log.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
