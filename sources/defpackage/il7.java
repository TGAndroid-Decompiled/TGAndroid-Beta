package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class il7 implements Comparator {
    public final byte a;

    public il7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 0:
                int i7 = ((sj7) obj).f;
                int i8 = ((sj7) obj2).f;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 1:
                int i9 = ((sj7) obj).f;
                int i10 = ((sj7) obj2).f;
                if (i9 > i10) {
                    return 1;
                }
                if (i9 >= i10) {
                    return 0;
                }
                return -1;
            case 2:
                int i11 = ((uo3) obj).b;
                int i12 = ((uo3) obj2).b;
                if (i11 < i12) {
                    return 1;
                }
                if (i11 <= i12) {
                    return 0;
                }
                return -1;
            case 3:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (!dc7.t3(message.id) && !dc7.t3(message2.id)) {
                    int i13 = message.id;
                    if (i13 > 0 && (i4 = message2.id) > 0) {
                        if (i13 <= i4) {
                            if (i13 >= i4) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else if (i13 < 0 && (i3 = message2.id) < 0) {
                        if (i13 >= i3) {
                            if (i13 <= i3) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else {
                        int i14 = message.date;
                        int i15 = message2.date;
                        if (i14 <= i15) {
                            if (i14 >= i15) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    }
                }
                int i16 = message.date;
                int i17 = message2.date;
                if (i16 <= i17) {
                    if (i16 >= i17) {
                        if (!dc7.t3(message.id) || dc7.t3(message2.id)) {
                            if ((dc7.t3(message.id) || !dc7.t3(message2.id)) && (i = message.id) <= (i2 = message2.id)) {
                                if (i >= i2) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 4:
                ((vze) obj).getClass();
                ((vze) obj2).getClass();
                return 0;
            case 5:
                return Integer.compare(((dc7) obj).j1(), ((dc7) obj2).j1());
            case 6:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 7:
                int i18 = (t9f.h(((Integer) obj).intValue()).c0 > t9f.h(((Integer) obj2).intValue()).c0 ? 1 : (t9f.h(((Integer) obj).intValue()).c0 == t9f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i18 > 0) {
                    return 1;
                }
                if (i18 >= 0) {
                    return 0;
                }
                return -1;
            case 8:
                return ((jub) obj).start_minute - ((jub) obj2).start_minute;
            case 9:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 10:
                int p1 = mb8.p1((String) obj);
                int p12 = mb8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 11:
                int p13 = mb8.p1((String) obj);
                int p14 = mb8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 12:
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((dc7) obj).j1() - ((dc7) obj2).j1();
            case 13:
                float f = ((ws8) obj).a;
                float f2 = ((ws8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 14:
                return (int) ((((iw8) obj).a * 100.0f) - (((iw8) obj2).a * 100.0f));
            case 15:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 16:
                if (obj instanceof i29) {
                    i5 = ((i29) obj).g;
                } else if (obj instanceof zj7) {
                    i5 = ((zj7) obj).d;
                } else {
                    i5 = 0;
                }
                if (obj2 instanceof i29) {
                    i6 = ((i29) obj2).g;
                } else if (obj2 instanceof zj7) {
                    i6 = ((zj7) obj2).d;
                } else {
                    i6 = 0;
                }
                if (i5 < i6) {
                    return -1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return 1;
            case 17:
                k39 k39Var = (k39) obj;
                k39 k39Var2 = (k39) obj2;
                boolean z = k39Var.N;
                if (z != k39Var2.N) {
                    if (z) {
                        return 1;
                    }
                    return -1;
                }
                return Integer.compare(k39Var.b, k39Var2.b);
            case 18:
                return Double.compare(l39.j(((k39) obj).e), l39.j(((k39) obj2).e));
            case 19:
                return Float.compare(((m49) obj).t, ((m49) obj2).t);
            case 20:
                int i19 = ProfileStoriesView.w0;
                return (int) (((r59) obj2).i - ((r59) obj).i);
            case 21:
                return Long.compare(((zoa) obj).b, ((zoa) obj2).b);
            case 22:
                return ((ib9) obj).c - ((ib9) obj2).c;
            case 23:
                return (int) (bf9.j((TLObject) obj) - bf9.j((TLObject) obj2));
            case 24:
                return Float.compare(((yg9) obj).a, ((yg9) obj2).a);
            case 25:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                if (z2 != starGift2.is_new) {
                    if (!z2) {
                        return 1;
                    }
                    return -1;
                }
                return Long.compare(starGift2.id, starGift.id);
            case 26:
                return ((qt9) obj).d - ((qt9) obj2).d;
            case 27:
                return Long.compare(((mx9) obj).b, ((mx9) obj2).b);
            case 28:
                return Long.compare(((e4d) obj).pts, ((e4d) obj2).pts);
            default:
                return ((m3a) obj2).c() - ((m3a) obj).c();
        }
    }
}
