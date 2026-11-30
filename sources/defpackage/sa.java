package defpackage;

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class sa implements Comparator {
    public final byte a;

    public sa(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int lambda$initCamera$0;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                return (int) (((db) obj2).c - ((db) obj).c);
            case 1:
                return (int) (((db) obj2).c - ((db) obj).c);
            case 2:
                dl dlVar = (dl) obj;
                dl dlVar2 = (dl) obj2;
                int i5 = dlVar.b;
                int i6 = dlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = dlVar.c) < (i2 = dlVar2.c)) {
                        return 1;
                    }
                    if (i <= i2) {
                        return 0;
                    }
                }
                return -1;
            case 3:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 4:
                int i7 = (((s60) obj2).e > ((s60) obj).e ? 1 : (((s60) obj2).e == ((s60) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((ed0) obj2).b - ((ed0) obj).b;
            case 6:
                return ((ed0) obj2).b - ((ed0) obj).b;
            case 7:
                return Integer.compare(((ip4) obj2).k, ((ip4) obj).k);
            case 8:
                xg0 xg0Var = (xg0) obj;
                xg0 xg0Var2 = (xg0) obj2;
                int compare = Integer.compare(xg0Var.c, xg0Var2.c);
                if (compare == 0) {
                    return xg0Var.b.compareTo(xg0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((vz0) obj2).b, ((vz0) obj).b);
            case 11:
                return Long.compare(((z51) obj).c, ((z51) obj2).c);
            case 12:
                int i8 = (((u61) obj2).c > ((u61) obj).c ? 1 : (((u61) obj2).c == ((u61) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((w61) obj2).g, ((w61) obj).g);
            case 14:
                int i9 = (((d71) obj2).c > ((d71) obj).c ? 1 : (((d71) obj2).c == ((d71) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((l91) obj2).b, ((l91) obj).b);
            case 16:
                return Integer.compare(((l91) obj).c, ((l91) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((zd1) obj2).b, ((zd1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((y57) obj).e1() - ((y57) obj2).e1();
            case 21:
                return ((y57) obj2).e1() - ((y57) obj).e1();
            case 22:
                return ((y57) obj2).e1() - ((y57) obj).e1();
            case 23:
                return ((na9) obj2).a.getTop() - ((na9) obj).a.getTop();
            case 24:
                dc2 dc2Var = (dc2) obj;
                dc2 dc2Var2 = (dc2) obj2;
                float f = dc2Var.e;
                float f2 = dc2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = dc2Var.d) > (i4 = dc2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return gl.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int i0 = kg2.i0(tLObject);
                int i02 = kg2.i0(tLObject2);
                if (i0 > i02) {
                    return 1;
                }
                if (i0 < i02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (y57.B1(((TLRPC.ChannelParticipant) tLObject).peer) - y57.B1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int i03 = kg2.i0((TLObject) obj);
                int i04 = kg2.i0((TLObject) obj2);
                if (i03 > i04) {
                    return 1;
                }
                if (i03 >= i04) {
                    return 0;
                }
                return -1;
            case 28:
                int i10 = (((TLRPC.TL_contact) obj).user_id > ((TLRPC.TL_contact) obj2).user_id ? 1 : (((TLRPC.TL_contact) obj).user_id == ((TLRPC.TL_contact) obj2).user_id ? 0 : -1));
                if (i10 > 0) {
                    return 1;
                }
                if (i10 >= 0) {
                    return 0;
                }
                return -1;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
