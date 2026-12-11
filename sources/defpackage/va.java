package defpackage;

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class va implements Comparator {
    public final byte a;

    public va(byte b) {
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
                return (int) (((gb) obj2).c - ((gb) obj).c);
            case 1:
                return (int) (((gb) obj2).c - ((gb) obj).c);
            case 2:
                xl xlVar = (xl) obj;
                xl xlVar2 = (xl) obj2;
                int i5 = xlVar.b;
                int i6 = xlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = xlVar.c) < (i2 = xlVar2.c)) {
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
                int i7 = (((a80) obj2).e > ((a80) obj).e ? 1 : (((a80) obj2).e == ((a80) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((me0) obj2).b - ((me0) obj).b;
            case 6:
                return ((me0) obj2).b - ((me0) obj).b;
            case 7:
                return Integer.compare(((sr4) obj2).k, ((sr4) obj).k);
            case 8:
                gi0 gi0Var = (gi0) obj;
                gi0 gi0Var2 = (gi0) obj2;
                int compare = Integer.compare(gi0Var.c, gi0Var2.c);
                if (compare == 0) {
                    return gi0Var.b.compareTo(gi0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((d11) obj2).b, ((d11) obj).b);
            case 11:
                return Long.compare(((h71) obj).c, ((h71) obj2).c);
            case 12:
                int i8 = (((c81) obj2).c > ((c81) obj).c ? 1 : (((c81) obj2).c == ((c81) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((e81) obj2).g, ((e81) obj).g);
            case 14:
                int i9 = (((l81) obj2).c > ((l81) obj).c ? 1 : (((l81) obj2).c == ((l81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ua1) obj2).b, ((ua1) obj).b);
            case 16:
                return Integer.compare(((ua1) obj).c, ((ua1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((hf1) obj2).b, ((hf1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((ca7) obj).f1() - ((ca7) obj2).f1();
            case 21:
                return ((ca7) obj2).f1() - ((ca7) obj).f1();
            case 22:
                return ((ca7) obj2).f1() - ((ca7) obj).f1();
            case 23:
                return ((zf9) obj2).a.getTop() - ((zf9) obj).a.getTop();
            case 24:
                sd2 sd2Var = (sd2) obj;
                sd2 sd2Var2 = (sd2) obj2;
                float f = sd2Var.e;
                float f2 = sd2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = sd2Var.d) > (i4 = sd2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return am.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int l0 = zh2.l0(tLObject);
                int l02 = zh2.l0(tLObject2);
                if (l0 > l02) {
                    return 1;
                }
                if (l0 < l02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (ca7.C1(((TLRPC.ChannelParticipant) tLObject).peer) - ca7.C1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int l03 = zh2.l0((TLObject) obj);
                int l04 = zh2.l0((TLObject) obj2);
                if (l03 > l04) {
                    return 1;
                }
                if (l03 >= l04) {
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
