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
public final class oq7 implements Comparator {
    public final byte a;

    public oq7(byte b) {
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
                int i3 = (xgc.h(((Integer) obj).intValue()).Z > xgc.h(((Integer) obj2).intValue()).Z ? 1 : (xgc.h(((Integer) obj).intValue()).Z == xgc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int h1 = a68.h1((String) obj);
                int h12 = a68.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = a68.h1((String) obj);
                int h14 = a68.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((s87) obj).e1() - ((s87) obj2).e1();
            case 7:
                float f = ((xn8) obj).a;
                float f2 = ((xn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((ir8) obj).a * 100.0f) - (((ir8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof nx8) {
                    i = ((nx8) obj).g;
                } else if (obj instanceof lg7) {
                    i = ((lg7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof nx8) {
                    i2 = ((nx8) obj2).g;
                } else if (obj2 instanceof lg7) {
                    i2 = ((lg7) obj2).d;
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
                return (int) (((r09) obj2).i - ((r09) obj).i);
            case 12:
                return Long.compare(((kka) obj).b, ((kka) obj2).b);
            case 13:
                return ((j69) obj).c - ((j69) obj2).c;
            case 14:
                return (int) (fa9.j((TLObject) obj) - fa9.j((TLObject) obj2));
            case 15:
                return Float.compare(((hc9) obj).a, ((hc9) obj2).a);
            case 16:
                return ((jp9) obj).d - ((jp9) obj2).d;
            case 17:
                return ((vy9) obj2).c() - ((vy9) obj).c();
            case 18:
                return ((vy9) obj).k - ((vy9) obj2).k;
            case 19:
                return ((vy9) obj2).c() - ((vy9) obj).c();
            case 20:
                int i5 = ((z0a) obj).b;
                int i6 = ((z0a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return ol.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((f3a) obj).b.out_seq_no;
                int i8 = ((f3a) obj2).b.out_seq_no;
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
                return ((e90) ((z03) obj)).a.compareTo(((e90) ((z03) obj2)).a);
            case 26:
                int i9 = (xgc.h(((Integer) obj).intValue()).Z > xgc.h(((Integer) obj2).intValue()).Z ? 1 : (xgc.h(((Integer) obj).intValue()).Z == xgc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((nja) obj).c;
                int i11 = ((nja) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                kka kkaVar = (kka) obj;
                kka kkaVar2 = (kka) obj2;
                kka kkaVar3 = lka.w1;
                long j2 = 0;
                if (kkaVar3 == kkaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!kkaVar.d) {
                    j += 100000;
                }
                if (kkaVar3 == kkaVar2) {
                    j2 = -200000;
                }
                if (!kkaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(kkaVar.b + j, kkaVar2.b + j2);
            default:
                return ((sna) obj2).c - ((sna) obj).c;
        }
    }

    public oq7(Object obj, byte b) {
        this.a = b;
    }
}
