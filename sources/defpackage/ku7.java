package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class ku7 implements Comparator {
    public final byte a;

    public ku7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                ((ikc) obj).getClass();
                ((ikc) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((ug7) obj).f1(), ((ug7) obj2).f1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                int i3 = (ztc.h(((Integer) obj).intValue()).c0 > ztc.h(((Integer) obj2).intValue()).c0 ? 1 : (ztc.h(((Integer) obj).intValue()).c0 == ztc.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 4:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 5:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 6:
                int p1 = lg8.p1((String) obj);
                int p12 = lg8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 7:
                int p13 = lg8.p1((String) obj);
                int p14 = lg8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((ug7) obj).f1() - ((ug7) obj2).f1();
            case 9:
                float f = ((gy8) obj).a;
                float f2 = ((gy8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 10:
                return (int) ((((t19) obj).a * 100.0f) - (((t19) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                if (obj instanceof d89) {
                    i = ((d89) obj).g;
                } else if (obj instanceof ro7) {
                    i = ((ro7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof d89) {
                    i2 = ((d89) obj2).g;
                } else if (obj2 instanceof ro7) {
                    i2 = ((ro7) obj2).d;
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
            case 13:
                return Float.compare(((fa9) obj).s, ((fa9) obj2).s);
            case 14:
                int i4 = ProfileStoriesView.w0;
                return (int) (((ib9) obj2).i - ((ib9) obj).i);
            case 15:
                return Long.compare(((gwa) obj).b, ((gwa) obj2).b);
            case 16:
                return ((ah9) obj).c - ((ah9) obj2).c;
            case 17:
                return (int) (wk9.j((TLObject) obj) - wk9.j((TLObject) obj2));
            case 18:
                return Float.compare(((xm9) obj).a, ((xm9) obj2).a);
            case 19:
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
            case 20:
                return ((vz9) obj).d - ((vz9) obj2).d;
            case 21:
                return Long.compare(((s3a) obj).b, ((s3a) obj2).b);
            case 22:
                return Long.compare(((TL_videomessage.TL_videoMessageTrackEvent) obj).pts, ((TL_videomessage.TL_videoMessageTrackEvent) obj2).pts);
            case 23:
                return ((baa) obj2).c() - ((baa) obj).c();
            case 24:
                return ((baa) obj).k - ((baa) obj2).k;
            case 25:
                return ((baa) obj2).c() - ((baa) obj).c();
            case 26:
                int i5 = ((gca) obj).b;
                int i6 = ((gca) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 27:
                return cm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 28:
                int i7 = ((kea) obj).b.out_seq_no;
                int i8 = ((kea) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
        }
    }
}
