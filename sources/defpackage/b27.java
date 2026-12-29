package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
public final class b27 implements Comparator {
    public static final b27 b = new b27((byte) 0);
    public static final b27 c = new b27((byte) 1);
    public static final b27 d = new b27((byte) 2);
    public static final b27 e = new b27((byte) 3);
    public static final b27 f = new b27((byte) 14);
    public static final b27 h = new b27((byte) 15);
    public final byte a;

    public b27(mb8 mb8Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            return jx2.m(0, k2dVar.first_name, k2dVar.last_name);
        } else if (tLObject instanceof bxb) {
            return ((bxb) tLObject).title;
        } else {
            return "";
        }
    }

    public final int a(ypc ypcVar) {
        if (ypcVar instanceof zpc) {
            return 0;
        }
        if (ypcVar instanceof dqc) {
            return 1;
        }
        if (ypcVar instanceof eqc) {
            return 2;
        }
        if (ypcVar instanceof fqc) {
            return 3;
        }
        if (ypcVar instanceof gqc) {
            return 4;
        }
        if (ypcVar instanceof hqc) {
            return 5;
        }
        if (ypcVar instanceof bqc) {
            return 6;
        }
        if (ypcVar instanceof cqc) {
            return 7;
        }
        if (ypcVar instanceof aqc) {
            return mb8.p1(((aqc) ypcVar).field);
        }
        return 100;
    }

    @Override
    public final int compare(java.lang.Object r6, java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b27.compare(java.lang.Object, java.lang.Object):int");
    }

    public b27(byte b2) {
        this.a = b2;
    }
}
