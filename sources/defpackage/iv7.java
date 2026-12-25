package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class iv7 implements Comparator {
    public final byte a;

    public iv7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                ((clc) obj).getClass();
                ((clc) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((qh7) obj).i1(), ((qh7) obj2).i1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                int i3 = (yuc.h(((Integer) obj).intValue()).c0 > yuc.h(((Integer) obj2).intValue()).c0 ? 1 : (yuc.h(((Integer) obj).intValue()).c0 == yuc.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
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
                int p1 = wg8.p1((String) obj);
                int p12 = wg8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 7:
                int p13 = wg8.p1((String) obj);
                int p14 = wg8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((qh7) obj).i1() - ((qh7) obj2).i1();
            case 9:
                float f = ((ty8) obj).a;
                float f2 = ((ty8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 10:
                return (int) ((((g29) obj).a * 100.0f) - (((g29) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                if (obj instanceof q89) {
                    i = ((q89) obj).g;
                } else if (obj instanceof pp7) {
                    i = ((pp7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof q89) {
                    i2 = ((q89) obj2).g;
                } else if (obj2 instanceof pp7) {
                    i2 = ((pp7) obj2).d;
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
                r99 r99Var = (r99) obj;
                r99 r99Var2 = (r99) obj2;
                boolean z = r99Var.N;
                if (z != r99Var2.N) {
                    if (!z) {
                        return -1;
                    }
                    return 1;
                }
                return Integer.compare(r99Var.b, r99Var2.b);
            case 14:
                return Double.compare(s99.j(((r99) obj).e), s99.j(((r99) obj2).e));
            case 15:
                return Float.compare(((ua9) obj).t, ((ua9) obj2).t);
            case 16:
                int i4 = ProfileStoriesView.w0;
                return (int) (((ac9) obj2).i - ((ac9) obj).i);
            case 17:
                return Long.compare(((wwa) obj).b, ((wwa) obj2).b);
            case 18:
                return ((uh9) obj).c - ((uh9) obj2).c;
            case 19:
                return (int) (ql9.j((TLObject) obj) - ql9.j((TLObject) obj2));
            case 20:
                return Float.compare(((qn9) obj).a, ((qn9) obj2).a);
            case 21:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                if (z2 != starGift2.is_new) {
                    if (z2) {
                        return -1;
                    }
                    return 1;
                }
                return Long.compare(starGift2.id, starGift.id);
            case 22:
                return ((l0a) obj).d - ((l0a) obj2).d;
            case 23:
                return Long.compare(((g4a) obj).b, ((g4a) obj2).b);
            case 24:
                return Long.compare(((TL_videomessage.TL_videoMessageTrackEvent) obj).pts, ((TL_videomessage.TL_videoMessageTrackEvent) obj2).pts);
            case 25:
                return ((paa) obj2).c() - ((paa) obj).c();
            case 26:
                return ((paa) obj).k - ((paa) obj2).k;
            case 27:
                return ((paa) obj2).c() - ((paa) obj).c();
            case 28:
                int i5 = ((uca) obj).b;
                int i6 = ((uca) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            default:
                return cn.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
        }
    }
}
