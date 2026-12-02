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
public final class pq7 implements Comparator {
    public final byte a;

    public pq7(byte b) {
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
                int i3 = (ygc.h(((Integer) obj).intValue()).Z > ygc.h(((Integer) obj2).intValue()).Z ? 1 : (ygc.h(((Integer) obj).intValue()).Z == ygc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int h1 = b68.h1((String) obj);
                int h12 = b68.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = b68.h1((String) obj);
                int h14 = b68.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((t87) obj).e1() - ((t87) obj2).e1();
            case 7:
                float f = ((yn8) obj).a;
                float f2 = ((yn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((jr8) obj).a * 100.0f) - (((jr8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof ox8) {
                    i = ((ox8) obj).g;
                } else if (obj instanceof mg7) {
                    i = ((mg7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof ox8) {
                    i2 = ((ox8) obj2).g;
                } else if (obj2 instanceof mg7) {
                    i2 = ((mg7) obj2).d;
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
                return (int) (((s09) obj2).i - ((s09) obj).i);
            case 12:
                return Long.compare(((lka) obj).b, ((lka) obj2).b);
            case 13:
                return ((k69) obj).c - ((k69) obj2).c;
            case 14:
                return (int) (ga9.j((TLObject) obj) - ga9.j((TLObject) obj2));
            case 15:
                return Float.compare(((ic9) obj).a, ((ic9) obj2).a);
            case 16:
                return ((kp9) obj).d - ((kp9) obj2).d;
            case 17:
                return ((wy9) obj2).c() - ((wy9) obj).c();
            case 18:
                return ((wy9) obj).k - ((wy9) obj2).k;
            case 19:
                return ((wy9) obj2).c() - ((wy9) obj).c();
            case 20:
                int i5 = ((a1a) obj).b;
                int i6 = ((a1a) obj2).b;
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
                int i7 = ((g3a) obj).b.out_seq_no;
                int i8 = ((g3a) obj2).b.out_seq_no;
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
                int i9 = (ygc.h(((Integer) obj).intValue()).Z > ygc.h(((Integer) obj2).intValue()).Z ? 1 : (ygc.h(((Integer) obj).intValue()).Z == ygc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((oja) obj).c;
                int i11 = ((oja) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                lka lkaVar = (lka) obj;
                lka lkaVar2 = (lka) obj2;
                lka lkaVar3 = mka.w1;
                long j2 = 0;
                if (lkaVar3 == lkaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!lkaVar.d) {
                    j += 100000;
                }
                if (lkaVar3 == lkaVar2) {
                    j2 = -200000;
                }
                if (!lkaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(lkaVar.b + j, lkaVar2.b + j2);
            default:
                return ((tna) obj2).c - ((tna) obj).c;
        }
    }

    public pq7(Object obj, byte b) {
        this.a = b;
    }
}
