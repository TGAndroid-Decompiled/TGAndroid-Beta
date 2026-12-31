package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p99 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static p99 b(blb blbVar) {
        ?? obj = new Object();
        String str = blbVar.reaction;
        obj.f = str;
        obj.h = str.hashCode();
        return obj;
    }

    public static p99 c(String str) {
        if (str == null) {
            str = "";
        }
        ?? obj = new Object();
        if (str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                obj.g = parseLong;
                obj.h = parseLong;
                return obj;
            } catch (Exception unused) {
                obj.f = str;
                obj.h = str.hashCode();
                return obj;
            }
        }
        obj.f = str;
        obj.h = str.hashCode();
        return obj;
    }

    public static p99 d(alb albVar) {
        ?? obj = new Object();
        boolean z = true;
        obj.b = true;
        long j = albVar.id;
        obj.c = j;
        if (albVar.effect_animation_id != 0) {
            z = false;
        }
        obj.e = z;
        obj.g = albVar.effect_sticker_id;
        obj.h = j;
        obj.d = albVar.premium_required;
        obj.f = albVar.emoticon;
        return obj;
    }

    public static p99 e(qqc qqcVar) {
        ?? obj = new Object();
        if (qqcVar instanceof xqc) {
            obj.a = true;
            return obj;
        } else if (qqcVar instanceof vqc) {
            String str = ((vqc) qqcVar).emoticon;
            obj.f = str;
            obj.h = str.hashCode();
            return obj;
        } else {
            if (qqcVar instanceof uqc) {
                long j = ((uqc) qqcVar).document_id;
                obj.g = j;
                obj.h = j;
            }
            return obj;
        }
    }

    public final p99 a() {
        String W;
        long j = this.g;
        if (j != 0 && (W = z77.W(en.e(zhf.w0, j), null, null)) != null) {
            return c(W);
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p99.class == obj.getClass()) {
            p99 p99Var = (p99) obj;
            if (this.g == p99Var.g && Objects.equals(this.f, p99Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(qqc qqcVar) {
        if (qqcVar instanceof vqc) {
            return TextUtils.equals(((vqc) qqcVar).emoticon, this.f);
        }
        if (!(qqcVar instanceof uqc) || ((uqc) qqcVar).document_id != this.g) {
            return false;
        }
        return true;
    }

    public final qqc g() {
        if (this.a) {
            return new TLObject();
        }
        if (this.f != null) {
            ?? tLObject = new TLObject();
            tLObject.emoticon = this.f;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.document_id = this.g;
        return tLObject2;
    }

    public final int hashCode() {
        return Objects.hash(this.f, Long.valueOf(this.g));
    }

    public final String toString() {
        TLRPC.Document e;
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        long j = this.g;
        if (j != 0 && (e = en.e(zhf.w0, j)) != null) {
            return z77.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return c50.k(sb, this.f, "}");
    }
}
