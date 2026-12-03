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
                ml mlVar = (ml) obj;
                ml mlVar2 = (ml) obj2;
                int i5 = mlVar.b;
                int i6 = mlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = mlVar.c) < (i2 = mlVar2.c)) {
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
                int i7 = (((q70) obj2).e > ((q70) obj).e ? 1 : (((q70) obj2).e == ((q70) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((ce0) obj2).b - ((ce0) obj).b;
            case 6:
                return ((ce0) obj2).b - ((ce0) obj).b;
            case 7:
                return Integer.compare(((er4) obj2).k, ((er4) obj).k);
            case 8:
                vh0 vh0Var = (vh0) obj;
                vh0 vh0Var2 = (vh0) obj2;
                int compare = Integer.compare(vh0Var.c, vh0Var2.c);
                if (compare == 0) {
                    return vh0Var.b.compareTo(vh0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((t01) obj2).b, ((t01) obj).b);
            case 11:
                return Long.compare(((x61) obj).c, ((x61) obj2).c);
            case 12:
                int i8 = (((s71) obj2).c > ((s71) obj).c ? 1 : (((s71) obj2).c == ((s71) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((u71) obj2).g, ((u71) obj).g);
            case 14:
                int i9 = (((b81) obj2).c > ((b81) obj).c ? 1 : (((b81) obj2).c == ((b81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ka1) obj2).b, ((ka1) obj).b);
            case 16:
                return Integer.compare(((ka1) obj).c, ((ka1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((ye1) obj2).b, ((ye1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((u87) obj).f1() - ((u87) obj2).f1();
            case 21:
                return ((u87) obj2).f1() - ((u87) obj).f1();
            case 22:
                return ((u87) obj2).f1() - ((u87) obj).f1();
            case 23:
                return ((pd9) obj2).a.getTop() - ((pd9) obj).a.getTop();
            case 24:
                ld2 ld2Var = (ld2) obj;
                ld2 ld2Var2 = (ld2) obj2;
                float f = ld2Var.e;
                float f2 = ld2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = ld2Var.d) > (i4 = ld2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return pl.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = sh2.k0(tLObject);
                int k02 = sh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (u87.C1(((TLRPC.ChannelParticipant) tLObject).peer) - u87.C1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int k03 = sh2.k0((TLObject) obj);
                int k04 = sh2.k0((TLObject) obj2);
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
