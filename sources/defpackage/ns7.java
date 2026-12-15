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
public final class ns7 implements Comparator {
    public final byte a;

    public ns7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return Integer.compare(((ab7) obj).f1(), ((ab7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                int i3 = (dlc.h(((Integer) obj).intValue()).Z > dlc.h(((Integer) obj2).intValue()).Z ? 1 : (dlc.h(((Integer) obj).intValue()).Z == dlc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int i1 = r98.i1((String) obj);
                int i12 = r98.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                if (i1 <= i12) {
                    return 0;
                }
                return 1;
            case 6:
                int i13 = r98.i1((String) obj);
                int i14 = r98.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                if (i13 <= i14) {
                    return 0;
                }
                return 1;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((ab7) obj).f1() - ((ab7) obj2).f1();
            case 8:
                float f = ((mr8) obj).a;
                float f2 = ((mr8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 9:
                return (int) ((((yu8) obj).a * 100.0f) - (((yu8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                if (obj instanceof i19) {
                    i = ((i19) obj).g;
                } else if (obj instanceof xi7) {
                    i = ((xi7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof i19) {
                    i2 = ((i19) obj2).g;
                } else if (obj2 instanceof xi7) {
                    i2 = ((xi7) obj2).d;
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
                return Float.compare(((k39) obj).s, ((k39) obj2).s);
            case 13:
                int i4 = ProfileStoriesView.t0;
                return (int) (((n49) obj2).i - ((n49) obj).i);
            case 14:
                return Long.compare(((foa) obj).b, ((foa) obj2).b);
            case 15:
                return ((ca9) obj).c - ((ca9) obj2).c;
            case 16:
                return (int) (yd9.j((TLObject) obj) - yd9.j((TLObject) obj2));
            case 17:
                return Float.compare(((zf9) obj).a, ((zf9) obj2).a);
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
                return ((vs9) obj).d - ((vs9) obj2).d;
            case 20:
                return ((j2a) obj2).c() - ((j2a) obj).c();
            case 21:
                return ((j2a) obj).k - ((j2a) obj2).k;
            case 22:
                return ((j2a) obj2).c() - ((j2a) obj).c();
            case 23:
                int i5 = ((n4a) obj).b;
                int i6 = ((n4a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 24:
                return bm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i7 = ((r6a) obj).b.out_seq_no;
                int i8 = ((r6a) obj2).b.out_seq_no;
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
                return ((q90) ((t13) obj)).a.compareTo(((q90) ((t13) obj2)).a);
            default:
                int i9 = (dlc.h(((Integer) obj).intValue()).Z > dlc.h(((Integer) obj2).intValue()).Z ? 1 : (dlc.h(((Integer) obj).intValue()).Z == dlc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
        }
    }

    public ns7(Object obj, byte b) {
        this.a = b;
    }
}
