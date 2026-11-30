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
public final class sn7 implements Comparator {
    public final byte a;

    public sn7(byte b) {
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
                int i3 = (pdc.h(((Integer) obj).intValue()).Z > pdc.h(((Integer) obj2).intValue()).Z ? 1 : (pdc.h(((Integer) obj).intValue()).Z == pdc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int g1 = z28.g1((String) obj);
                int g12 = z28.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                if (g1 <= g12) {
                    return 0;
                }
                return 1;
            case 5:
                int g13 = z28.g1((String) obj);
                int g14 = z28.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                if (g13 <= g14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.d9;
                return ((y57) obj).e1() - ((y57) obj2).e1();
            case 7:
                float f = ((tk8) obj).a;
                float f2 = ((tk8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((ho8) obj).a * 100.0f) - (((ho8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof ku8) {
                    i = ((ku8) obj).g;
                } else if (obj instanceof pd7) {
                    i = ((pd7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof ku8) {
                    i2 = ((ku8) obj2).g;
                } else if (obj2 instanceof pd7) {
                    i2 = ((pd7) obj2).d;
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
                return (int) (((ox8) obj2).i - ((ox8) obj).i);
            case 12:
                return Long.compare(((jha) obj).b, ((jha) obj2).b);
            case 13:
                return ((i39) obj).c - ((i39) obj2).c;
            case 14:
                return (int) (f79.j((TLObject) obj) - f79.j((TLObject) obj2));
            case 15:
                return Float.compare(((h99) obj).a, ((h99) obj2).a);
            case 16:
                return ((im9) obj).d - ((im9) obj2).d;
            case 17:
                return ((vv9) obj2).c() - ((vv9) obj).c();
            case 18:
                return ((vv9) obj).k - ((vv9) obj2).k;
            case 19:
                return ((vv9) obj2).c() - ((vv9) obj).c();
            case 20:
                int i5 = ((ay9) obj).b;
                int i6 = ((ay9) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return gl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((g0a) obj).b.out_seq_no;
                int i8 = ((g0a) obj2).b.out_seq_no;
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
                return ((h80) ((mz2) obj)).a.compareTo(((h80) ((mz2) obj2)).a);
            case 26:
                int i9 = (pdc.h(((Integer) obj).intValue()).Z > pdc.h(((Integer) obj2).intValue()).Z ? 1 : (pdc.h(((Integer) obj).intValue()).Z == pdc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((mga) obj).c;
                int i11 = ((mga) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                jha jhaVar = (jha) obj;
                jha jhaVar2 = (jha) obj2;
                jha jhaVar3 = kha.x1;
                long j2 = 0;
                if (jhaVar3 == jhaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!jhaVar.d) {
                    j += 100000;
                }
                if (jhaVar3 == jhaVar2) {
                    j2 = -200000;
                }
                if (!jhaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(jhaVar.b + j, jhaVar2.b + j2);
            default:
                return ((ska) obj2).c - ((ska) obj).c;
        }
    }

    public sn7(Object obj, byte b) {
        this.a = b;
    }
}
