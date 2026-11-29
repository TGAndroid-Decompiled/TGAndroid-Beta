package defpackage;

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class ta implements Comparator {
    public final byte a;

    public ta(byte b) {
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
                return (int) (((eb) obj2).c - ((eb) obj).c);
            case 1:
                return (int) (((eb) obj2).c - ((eb) obj).c);
            case 2:
                em emVar = (em) obj;
                em emVar2 = (em) obj2;
                int i5 = emVar.b;
                int i6 = emVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = emVar.c) < (i2 = emVar2.c)) {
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
                int i7 = (((s70) obj2).e > ((s70) obj).e ? 1 : (((s70) obj2).e == ((s70) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((ee0) obj2).b - ((ee0) obj).b;
            case 6:
                return ((ee0) obj2).b - ((ee0) obj).b;
            case 7:
                return Integer.compare(((np4) obj2).k, ((np4) obj).k);
            case 8:
                xh0 xh0Var = (xh0) obj;
                xh0 xh0Var2 = (xh0) obj2;
                int compare = Integer.compare(xh0Var.c, xh0Var2.c);
                if (compare == 0) {
                    return xh0Var.b.compareTo(xh0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((u01) obj2).b, ((u01) obj).b);
            case 11:
                return Long.compare(((y61) obj).c, ((y61) obj2).c);
            case 12:
                int i8 = (((t71) obj2).c > ((t71) obj).c ? 1 : (((t71) obj2).c == ((t71) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((v71) obj2).g, ((v71) obj).g);
            case 14:
                int i9 = (((c81) obj2).c > ((c81) obj).c ? 1 : (((c81) obj2).c == ((c81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((la1) obj2).b, ((la1) obj).b);
            case 16:
                return Integer.compare(((la1) obj).c, ((la1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((xe1) obj2).b, ((xe1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((s67) obj).e1() - ((s67) obj2).e1();
            case 21:
                return ((s67) obj2).e1() - ((s67) obj).e1();
            case 22:
                return ((s67) obj2).e1() - ((s67) obj).e1();
            case 23:
                return ((xa9) obj2).a.getTop() - ((xa9) obj).a.getTop();
            case 24:
                ad2 ad2Var = (ad2) obj;
                ad2 ad2Var2 = (ad2) obj2;
                float f = ad2Var.e;
                float f2 = ad2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = ad2Var.d) > (i4 = ad2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return hm.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = hh2.k0(tLObject);
                int k02 = hh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (s67.B1(((TLRPC.ChannelParticipant) tLObject).peer) - s67.B1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int k03 = hh2.k0((TLObject) obj);
                int k04 = hh2.k0((TLObject) obj2);
                if (k03 > k04) {
                    return 1;
                }
                if (k03 >= k04) {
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
