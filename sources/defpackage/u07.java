package defpackage;

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
public final class u07 implements Comparator {
    public static final u07 b = new u07((byte) 0);
    public static final u07 c = new u07((byte) 1);
    public static final u07 d = new u07((byte) 2);
    public static final u07 e = new u07((byte) 3);
    public static final u07 f = new u07((byte) 14);
    public static final u07 h = new u07((byte) 15);
    public final byte a;

    public u07(u98 u98Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            return hx2.m(0, qzcVar.first_name, qzcVar.last_name);
        } else if (tLObject instanceof tub) {
            return ((tub) tLObject).title;
        } else {
            return "";
        }
    }

    public final int a(gnc gncVar) {
        if (gncVar instanceof hnc) {
            return 0;
        }
        if (gncVar instanceof lnc) {
            return 1;
        }
        if (gncVar instanceof mnc) {
            return 2;
        }
        if (gncVar instanceof nnc) {
            return 3;
        }
        if (gncVar instanceof onc) {
            return 4;
        }
        if (gncVar instanceof pnc) {
            return 5;
        }
        if (gncVar instanceof jnc) {
            return 6;
        }
        if (gncVar instanceof knc) {
            return 7;
        }
        if (gncVar instanceof inc) {
            return u98.p1(((inc) gncVar).field);
        }
        return 100;
    }

    @Override
    public final int compare(java.lang.Object r6, java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.compare(java.lang.Object, java.lang.Object):int");
    }

    public u07(byte b2) {
        this.a = b2;
    }
}
