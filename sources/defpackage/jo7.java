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
public final class jo7 implements Comparator {
    public final byte a;

    public jo7(byte b) {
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
                int i3 = (aec.h(((Integer) obj).intValue()).Z > aec.h(((Integer) obj2).intValue()).Z ? 1 : (aec.h(((Integer) obj).intValue()).Z == aec.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int h1 = j38.h1((String) obj);
                int h12 = j38.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = j38.h1((String) obj);
                int h14 = j38.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((s67) obj).e1() - ((s67) obj2).e1();
            case 7:
                float f = ((dl8) obj).a;
                float f2 = ((dl8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((po8) obj).a * 100.0f) - (((po8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof tu8) {
                    i = ((tu8) obj).g;
                } else if (obj instanceof le7) {
                    i = ((le7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof tu8) {
                    i2 = ((tu8) obj2).g;
                } else if (obj2 instanceof le7) {
                    i2 = ((le7) obj2).d;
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
                return (int) (((xx8) obj2).i - ((xx8) obj).i);
            case 12:
                return Long.compare(((qha) obj).b, ((qha) obj2).b);
            case 13:
                return ((p39) obj).c - ((p39) obj2).c;
            case 14:
                return (int) (m79.j((TLObject) obj) - m79.j((TLObject) obj2));
            case 15:
                return Float.compare(((q99) obj).a, ((q99) obj2).a);
            case 16:
                return ((sm9) obj).d - ((sm9) obj2).d;
            case 17:
                return ((fw9) obj2).c() - ((fw9) obj).c();
            case 18:
                return ((fw9) obj).k - ((fw9) obj2).k;
            case 19:
                return ((fw9) obj2).c() - ((fw9) obj).c();
            case 20:
                int i5 = ((iy9) obj).b;
                int i6 = ((iy9) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return hm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((o0a) obj).b.out_seq_no;
                int i8 = ((o0a) obj2).b.out_seq_no;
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
                return ((h90) ((i03) obj)).a.compareTo(((h90) ((i03) obj2)).a);
            case 26:
                int i9 = (aec.h(((Integer) obj).intValue()).Z > aec.h(((Integer) obj2).intValue()).Z ? 1 : (aec.h(((Integer) obj).intValue()).Z == aec.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((sga) obj).c;
                int i11 = ((sga) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                qha qhaVar = (qha) obj;
                qha qhaVar2 = (qha) obj2;
                qha qhaVar3 = rha.x1;
                long j2 = 0;
                if (qhaVar3 == qhaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!qhaVar.d) {
                    j += 100000;
                }
                if (qhaVar3 == qhaVar2) {
                    j2 = -200000;
                }
                if (!qhaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(qhaVar.b + j, qhaVar2.b + j2);
            default:
                return ((zka) obj2).c - ((zka) obj).c;
        }
    }

    public jo7(Object obj, byte b) {
        this.a = b;
    }
}
