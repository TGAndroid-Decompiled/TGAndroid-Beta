package defpackage;

import java.util.ArrayList;
public final class co8 {
    public int a;
    public ArrayList b;
    public String c;
    public final byte[] d;
    public boolean e;
    public int f = 10;

    public co8(rpd rpdVar, byte[] bArr) {
        this.a = rpdVar.count;
        this.b = rpdVar.votes;
        this.c = rpdVar.next_offset;
        this.d = bArr;
    }

    public final int a() {
        if (this.b.size() <= 15) {
            return 0;
        }
        if (this.e) {
            return 1;
        }
        return 2;
    }

    public final int b() {
        if (this.e) {
            return Math.min(this.f, this.b.size());
        }
        return this.b.size();
    }
}
