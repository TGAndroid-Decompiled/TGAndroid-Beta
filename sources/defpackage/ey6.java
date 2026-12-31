package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
public final class ey6 implements Comparator {
    public static final ey6 b = new ey6((byte) 0);
    public static final ey6 c = new ey6((byte) 1);
    public static final ey6 d = new ey6((byte) 2);
    public static final ey6 e = new ey6((byte) 3);
    public static final ey6 f = new ey6((byte) 14);
    public static final ey6 h = new ey6((byte) 15);
    public final byte a;

    public ey6(x68 x68Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            return uv2.m(0, s8dVar.first_name, s8dVar.last_name);
        } else if (tLObject instanceof iqb) {
            return ((iqb) tLObject).title;
        } else {
            return "";
        }
    }

    public final int a(huc hucVar) {
        if (hucVar instanceof iuc) {
            return 0;
        }
        if (hucVar instanceof muc) {
            return 1;
        }
        if (hucVar instanceof nuc) {
            return 2;
        }
        if (hucVar instanceof ouc) {
            return 3;
        }
        if (hucVar instanceof puc) {
            return 4;
        }
        if (hucVar instanceof quc) {
            return 5;
        }
        if (hucVar instanceof kuc) {
            return 6;
        }
        if (hucVar instanceof luc) {
            return 7;
        }
        if (hucVar instanceof juc) {
            return x68.p1(((juc) hucVar).field);
        }
        return 100;
    }

    @Override
    public final int compare(java.lang.Object r6, java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey6.compare(java.lang.Object, java.lang.Object):int");
    }

    public ey6(byte b2) {
        this.a = b2;
    }
}
