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
public final class ir7 implements Comparator {
    public final byte a;

    public ir7(byte b) {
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
                int i3 = (uic.h(((Integer) obj).intValue()).Z > uic.h(((Integer) obj2).intValue()).Z ? 1 : (uic.h(((Integer) obj).intValue()).Z == uic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int h1 = r78.h1((String) obj);
                int h12 = r78.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = r78.h1((String) obj);
                int h14 = r78.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((k97) obj).f1() - ((k97) obj2).f1();
            case 7:
                float f = ((op8) obj).a;
                float f2 = ((op8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((zs8) obj).a * 100.0f) - (((zs8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof fz8) {
                    i = ((fz8) obj).g;
                } else if (obj instanceof dh7) {
                    i = ((dh7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof fz8) {
                    i2 = ((fz8) obj2).g;
                } else if (obj2 instanceof dh7) {
                    i2 = ((dh7) obj2).d;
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
                return Float.compare(((g19) obj).s, ((g19) obj2).s);
            case 12:
                int i4 = ProfileStoriesView.t0;
                return (int) (((i29) obj2).i - ((i29) obj).i);
            case 13:
                return Long.compare(((ema) obj).b, ((ema) obj2).b);
            case 14:
                return ((c89) obj).c - ((c89) obj2).c;
            case 15:
                return (int) (xb9.j((TLObject) obj) - xb9.j((TLObject) obj2));
            case 16:
                return Float.compare(((yd9) obj).a, ((yd9) obj2).a);
            case 17:
                return ((zq9) obj).d - ((zq9) obj2).d;
            case 18:
                return ((o0a) obj2).c() - ((o0a) obj).c();
            case 19:
                return ((o0a) obj).k - ((o0a) obj2).k;
            case 20:
                return ((o0a) obj2).c() - ((o0a) obj).c();
            case 21:
                int i5 = ((s2a) obj).b;
                int i6 = ((s2a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 22:
                return ul.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 23:
                int i7 = ((y4a) obj).b.out_seq_no;
                int i8 = ((y4a) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 24:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 25:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair4.first).floatValue() <= ((Float) pair3.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 26:
                return ((k90) ((e13) obj)).a.compareTo(((k90) ((e13) obj2)).a);
            case 27:
                int i9 = (uic.h(((Integer) obj).intValue()).Z > uic.h(((Integer) obj2).intValue()).Z ? 1 : (uic.h(((Integer) obj).intValue()).Z == uic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 28:
                int i10 = ((fla) obj).c;
                int i11 = ((fla) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            default:
                ema emaVar = (ema) obj;
                ema emaVar2 = (ema) obj2;
                ema emaVar3 = fma.w1;
                long j2 = 0;
                if (emaVar3 == emaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!emaVar.d) {
                    j += 100000;
                }
                if (emaVar3 == emaVar2) {
                    j2 = -200000;
                }
                if (!emaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(emaVar.b + j, emaVar2.b + j2);
        }
    }

    public ir7(Object obj, byte b) {
        this.a = b;
    }
}
