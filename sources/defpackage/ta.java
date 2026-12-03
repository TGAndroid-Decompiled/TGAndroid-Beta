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
                ll llVar = (ll) obj;
                ll llVar2 = (ll) obj2;
                int i5 = llVar.b;
                int i6 = llVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = llVar.c) < (i2 = llVar2.c)) {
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
                int i7 = (((p70) obj2).e > ((p70) obj).e ? 1 : (((p70) obj2).e == ((p70) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((be0) obj2).b - ((be0) obj).b;
            case 6:
                return ((be0) obj2).b - ((be0) obj).b;
            case 7:
                return Integer.compare(((cr4) obj2).k, ((cr4) obj).k);
            case 8:
                uh0 uh0Var = (uh0) obj;
                uh0 uh0Var2 = (uh0) obj2;
                int compare = Integer.compare(uh0Var.c, uh0Var2.c);
                if (compare == 0) {
                    return uh0Var.b.compareTo(uh0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((s01) obj2).b, ((s01) obj).b);
            case 11:
                return Long.compare(((w61) obj).c, ((w61) obj2).c);
            case 12:
                int i8 = (((r71) obj2).c > ((r71) obj).c ? 1 : (((r71) obj2).c == ((r71) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((t71) obj2).g, ((t71) obj).g);
            case 14:
                int i9 = (((a81) obj2).c > ((a81) obj).c ? 1 : (((a81) obj2).c == ((a81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ja1) obj2).b, ((ja1) obj).b);
            case 16:
                return Integer.compare(((ja1) obj).c, ((ja1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((xe1) obj2).b, ((xe1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((s87) obj).e1() - ((s87) obj2).e1();
            case 21:
                return ((s87) obj2).e1() - ((s87) obj).e1();
            case 22:
                return ((s87) obj2).e1() - ((s87) obj).e1();
            case 23:
                return ((od9) obj2).a.getTop() - ((od9) obj).a.getTop();
            case 24:
                kd2 kd2Var = (kd2) obj;
                kd2 kd2Var2 = (kd2) obj2;
                float f = kd2Var.e;
                float f2 = kd2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = kd2Var.d) > (i4 = kd2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return ol.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = rh2.k0(tLObject);
                int k02 = rh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (s87.B1(((TLRPC.ChannelParticipant) tLObject).peer) - s87.B1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int k03 = rh2.k0((TLObject) obj);
                int k04 = rh2.k0((TLObject) obj2);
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
