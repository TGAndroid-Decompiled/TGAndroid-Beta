package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class eh7 implements Comparator {
    public final byte a;

    public eh7(byte b) {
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
                int i7 = ((mf7) obj).f;
                int i8 = ((mf7) obj2).f;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 1:
                int i9 = ((mf7) obj).f;
                int i10 = ((mf7) obj2).f;
                if (i9 > i10) {
                    return 1;
                }
                if (i9 >= i10) {
                    return 0;
                }
                return -1;
            case 2:
                int i11 = ((en3) obj).b;
                int i12 = ((en3) obj2).b;
                if (i11 < i12) {
                    return 1;
                }
                if (i11 <= i12) {
                    return 0;
                }
                return -1;
            case 3:
                fac facVar = (fac) obj;
                fac facVar2 = (fac) obj2;
                if (!z77.t3(facVar.id) && !z77.t3(facVar2.id)) {
                    int i13 = facVar.id;
                    if (i13 > 0 && (i4 = facVar2.id) > 0) {
                        if (i13 <= i4) {
                            if (i13 >= i4) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else if (i13 < 0 && (i3 = facVar2.id) < 0) {
                        if (i13 >= i3) {
                            if (i13 <= i3) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else {
                        int i14 = facVar.date;
                        int i15 = facVar2.date;
                        if (i14 <= i15) {
                            if (i14 >= i15) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    }
                }
                int i16 = facVar.date;
                int i17 = facVar2.date;
                if (i16 <= i17) {
                    if (i16 >= i17) {
                        if (!z77.t3(facVar.id) || z77.t3(facVar2.id)) {
                            if ((z77.t3(facVar.id) || !z77.t3(facVar2.id)) && (i = facVar.id) <= (i2 = facVar2.id)) {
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
                ((d8f) obj).getClass();
                ((d8f) obj2).getClass();
                return 0;
            case 5:
                return Integer.compare(((z77) obj).j1(), ((z77) obj2).j1());
            case 6:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 7:
                int i18 = (zhf.h(((Integer) obj).intValue()).c0 > zhf.h(((Integer) obj2).intValue()).c0 ? 1 : (zhf.h(((Integer) obj).intValue()).c0 == zhf.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i18 > 0) {
                    return 1;
                }
                if (i18 >= 0) {
                    return 0;
                }
                return -1;
            case 8:
                return ((qnb) obj).start_minute - ((qnb) obj2).start_minute;
            case 9:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 10:
                int p1 = x68.p1((String) obj);
                int p12 = x68.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 11:
                int p13 = x68.p1((String) obj);
                int p14 = x68.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 12:
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((z77) obj).j1() - ((z77) obj2).j1();
            case 13:
                float f = ((ao8) obj).a;
                float f2 = ((ao8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 14:
                return (int) ((((jr8) obj).a * 100.0f) - (((jr8) obj2).a * 100.0f));
            case 15:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 16:
                if (obj instanceof fx8) {
                    i5 = ((fx8) obj).g;
                } else if (obj instanceof tf7) {
                    i5 = ((tf7) obj).d;
                } else {
                    i5 = 0;
                }
                if (obj2 instanceof fx8) {
                    i6 = ((fx8) obj2).g;
                } else if (obj2 instanceof tf7) {
                    i6 = ((tf7) obj2).d;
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
                fy8 fy8Var = (fy8) obj;
                fy8 fy8Var2 = (fy8) obj2;
                boolean z = fy8Var.N;
                if (z != fy8Var2.N) {
                    if (z) {
                        return 1;
                    }
                    return -1;
                }
                return Integer.compare(fy8Var.b, fy8Var2.b);
            case 18:
                return Double.compare(gy8.j(((fy8) obj).e), gy8.j(((fy8) obj2).e));
            case 19:
                return Float.compare(((gz8) obj).t, ((gz8) obj2).t);
            case 20:
                int i19 = ProfileStoriesView.w0;
                return (int) (((l09) obj2).i - ((l09) obj).i);
            case 21:
                return Long.compare(((nia) obj).b, ((nia) obj2).b);
            case 22:
                return ((b69) obj).c - ((b69) obj2).c;
            case 23:
                return (int) (q99.j((TLObject) obj) - q99.j((TLObject) obj2));
            case 24:
                return Float.compare(((nb9) obj).a, ((nb9) obj2).a);
            case 25:
                fwc fwcVar = (fwc) obj;
                fwc fwcVar2 = (fwc) obj2;
                boolean z2 = fwcVar.is_new;
                if (z2 != fwcVar2.is_new) {
                    if (!z2) {
                        return 1;
                    }
                    return -1;
                }
                return Long.compare(fwcVar2.id, fwcVar.id);
            case 26:
                return ((yn9) obj).d - ((yn9) obj2).d;
            case 27:
                return Long.compare(((nr9) obj).b, ((nr9) obj2).b);
            case 28:
                return Long.compare(((wad) obj).pts, ((wad) obj2).pts);
            default:
                return ((ox9) obj2).c() - ((ox9) obj).c();
        }
    }

    public eh7(Object obj, byte b) {
        this.a = b;
    }
}
