package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class cr7 implements Comparator {
    public final byte a;

    public cr7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        long j;
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                int i3 = (nic.h(((Integer) obj).intValue()).Z > nic.h(((Integer) obj2).intValue()).Z ? 1 : (nic.h(((Integer) obj).intValue()).Z == nic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = k78.h1((String) obj);
                int h12 = k78.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = k78.h1((String) obj);
                int h14 = k78.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((e97) obj).f1() - ((e97) obj2).f1();
            case 7:
                float f = ((gp8) obj).a;
                float f2 = ((gp8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((ss8) obj).a * 100.0f) - (((ss8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof wy8) {
                    i = ((wy8) obj).g;
                } else if (obj instanceof xg7) {
                    i = ((xg7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof wy8) {
                    i2 = ((wy8) obj2).g;
                } else if (obj2 instanceof xg7) {
                    i2 = ((xg7) obj2).d;
                } else {
                    i2 = 0;
                }
                if (i < i2) {
                    return -1;
                }
                if (i <= i2) {
                    return 0;
                }
                return 1;
            case 11:
                int i4 = ProfileStoriesView.t0;
                return (int) (((z19) obj2).i - ((z19) obj).i);
            case 12:
                return Long.compare(((sla) obj).b, ((sla) obj2).b);
            case 13:
                return ((t79) obj).c - ((t79) obj2).c;
            case 14:
                return (int) (ob9.j((TLObject) obj) - ob9.j((TLObject) obj2));
            case 15:
                return Float.compare(((pd9) obj).a, ((pd9) obj2).a);
            case 16:
                return ((oq9) obj).d - ((oq9) obj2).d;
            case 17:
                return ((d0a) obj2).c() - ((d0a) obj).c();
            case 18:
                return ((d0a) obj).k - ((d0a) obj2).k;
            case 19:
                return ((d0a) obj2).c() - ((d0a) obj).c();
            case 20:
                int i5 = ((h2a) obj).b;
                int i6 = ((h2a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return pl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((o4a) obj).b.out_seq_no;
                int i8 = ((o4a) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 23:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 24:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair4.first).floatValue() <= ((Float) pair3.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 25:
                return ((f90) ((z03) obj)).a.compareTo(((f90) ((z03) obj2)).a);
            case 26:
                int i9 = (nic.h(((Integer) obj).intValue()).Z > nic.h(((Integer) obj2).intValue()).Z ? 1 : (nic.h(((Integer) obj).intValue()).Z == nic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((uka) obj).c;
                int i11 = ((uka) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                sla slaVar = (sla) obj;
                sla slaVar2 = (sla) obj2;
                sla slaVar3 = tla.w1;
                long j2 = 0;
                if (slaVar3 == slaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!slaVar.d) {
                    j += 100000;
                }
                if (slaVar3 == slaVar2) {
                    j2 = -200000;
                }
                if (!slaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(slaVar.b + j, slaVar2.b + j2);
            default:
                return ((bpa) obj2).c - ((bpa) obj).c;
        }
    }

    public cr7(Object obj, byte b) {
        this.a = b;
    }
}
