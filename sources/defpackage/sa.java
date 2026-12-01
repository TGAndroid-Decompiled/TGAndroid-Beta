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
                int i7 = (((c70) obj2).e > ((c70) obj).e ? 1 : (((c70) obj2).e == ((c70) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((od0) obj2).b - ((od0) obj).b;
            case 6:
                return ((od0) obj2).b - ((od0) obj).b;
            case 7:
                return Integer.compare(((jq4) obj2).k, ((jq4) obj).k);
            case 8:
                hh0 hh0Var = (hh0) obj;
                hh0 hh0Var2 = (hh0) obj2;
                int compare = Integer.compare(hh0Var.c, hh0Var2.c);
                if (compare == 0) {
                    return hh0Var.b.compareTo(hh0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((g01) obj2).b, ((g01) obj).b);
            case 11:
                return Long.compare(((k61) obj).c, ((k61) obj2).c);
            case 12:
                int i8 = (((f71) obj2).c > ((f71) obj).c ? 1 : (((f71) obj2).c == ((f71) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((h71) obj2).g, ((h71) obj).g);
            case 14:
                int i9 = (((o71) obj2).c > ((o71) obj).c ? 1 : (((o71) obj2).c == ((o71) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((x91) obj2).b, ((x91) obj).b);
            case 16:
                return Integer.compare(((x91) obj).c, ((x91) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((le1) obj2).b, ((le1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((z77) obj).e1() - ((z77) obj2).e1();
            case 21:
                return ((z77) obj2).e1() - ((z77) obj).e1();
            case 22:
                return ((z77) obj2).e1() - ((z77) obj).e1();
            case 23:
                return ((zc9) obj2).a.getTop() - ((zc9) obj).a.getTop();
            case 24:
                xc2 xc2Var = (xc2) obj;
                xc2 xc2Var2 = (xc2) obj2;
                float f = xc2Var.e;
                float f2 = xc2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = xc2Var.d) > (i4 = xc2Var2.d)) {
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
                int k0 = eh2.k0(tLObject);
                int k02 = eh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (z77.B1(((TLRPC.ChannelParticipant) tLObject).peer) - z77.B1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int k03 = eh2.k0((TLObject) obj);
                int k04 = eh2.k0((TLObject) obj2);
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
