package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class or7 implements Comparator {
    public final byte a;

    public or7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return Integer.compare(((ca7) obj).f1(), ((ca7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                int i3 = (djc.h(((Integer) obj).intValue()).Z > djc.h(((Integer) obj2).intValue()).Z ? 1 : (djc.h(((Integer) obj).intValue()).Z == djc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int i1 = m88.i1((String) obj);
                int i12 = m88.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                if (i1 <= i12) {
                    return 0;
                }
                return 1;
            case 6:
                int i13 = m88.i1((String) obj);
                int i14 = m88.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                if (i13 <= i14) {
                    return 0;
                }
                return 1;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((ca7) obj).f1() - ((ca7) obj2).f1();
            case 8:
                float f = ((jq8) obj).a;
                float f2 = ((jq8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 9:
                return (int) ((((vt8) obj).a * 100.0f) - (((vt8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                if (obj instanceof d09) {
                    i = ((d09) obj).g;
                } else if (obj instanceof xh7) {
                    i = ((xh7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof d09) {
                    i2 = ((d09) obj2).g;
                } else if (obj2 instanceof xh7) {
                    i2 = ((xh7) obj2).d;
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
            case 12:
                return Float.compare(((e29) obj).s, ((e29) obj2).s);
            case 13:
                int i4 = ProfileStoriesView.t0;
                return (int) (((i39) obj2).i - ((i39) obj).i);
            case 14:
                return Long.compare(((tma) obj).b, ((tma) obj2).b);
            case 15:
                return ((y89) obj).c - ((y89) obj2).c;
            case 16:
                return (int) (tc9.j((TLObject) obj) - tc9.j((TLObject) obj2));
            case 17:
                return Float.compare(((ue9) obj).a, ((ue9) obj2).a);
            case 18:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                if (z != starGift2.is_new) {
                    if (z) {
                        return -1;
                    }
                    return 1;
                }
                return Long.compare(starGift2.id, starGift.id);
            case 19:
                return ((nr9) obj).d - ((nr9) obj2).d;
            case 20:
                return ((a1a) obj2).c() - ((a1a) obj).c();
            case 21:
                return ((a1a) obj).k - ((a1a) obj2).k;
            case 22:
                return ((a1a) obj2).c() - ((a1a) obj).c();
            case 23:
                int i5 = ((e3a) obj).b;
                int i6 = ((e3a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 24:
                return am.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i7 = ((k5a) obj).b.out_seq_no;
                int i8 = ((k5a) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 26:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 27:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair4.first).floatValue() <= ((Float) pair3.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 28:
                return ((p90) ((h13) obj)).a.compareTo(((p90) ((h13) obj2)).a);
            default:
                int i9 = (djc.h(((Integer) obj).intValue()).Z > djc.h(((Integer) obj2).intValue()).Z ? 1 : (djc.h(((Integer) obj).intValue()).Z == djc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
        }
    }

    public or7(Object obj, byte b) {
        this.a = b;
    }
}
