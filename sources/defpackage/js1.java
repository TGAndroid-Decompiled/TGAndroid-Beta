package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class js1 extends pg9 {
    public final byte a;

    public js1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        yd2 yd2Var;
        wa7 currentMessagesGroup;
        float[] fArr;
        yd2 yd2Var2;
        wa7 currentMessagesGroup2;
        float[] fArr2;
        yd2 yd2Var3;
        wa7 currentMessagesGroup3;
        float[] fArr3;
        yd2 yd2Var4;
        wa7 currentMessagesGroup4;
        float[] fArr4;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup = (yd2Var = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    ta7 currentPosition = yd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = bm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = yd2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(bm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        ta7 ta7Var = (ta7) arrayList.get(i);
                                        byte b = ta7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((ta7Var.a != currentPosition.a || ta7Var.b != currentPosition.b || b != b2 || ta7Var.d != currentPosition.d) && b == b2)) {
                                            round = qs9.f(4.0f, (int) Math.ceil(max * ta7Var.f), round);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                int U = RecyclerView.U(view);
                rect.setEmpty();
                if (U == 1) {
                    rect.left = bm.M(31.0f) + (-bm.M(85.0f));
                    return;
                } else if (U == 2) {
                    rect.left = bm.M(31.0f) + (-bm.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 2:
                rect.right = bm.M(2.0f);
                return;
            case 3:
                rect.right = bm.M(2.0f);
                return;
            case 4:
                super.d(rect, view, recyclerView, ch9Var);
                int T = RecyclerView.T(view);
                rect.left = bm.M(8.0f);
                if (T == ch9Var.b() - 1) {
                    rect.right = bm.M(10.0f);
                }
                if (T == 0) {
                    rect.left = bm.M(10.0f);
                    return;
                }
                return;
            case 5:
                int M4 = bm.M(4.0f);
                rect.top = 0;
                rect.bottom = M4;
                rect.right = M4;
                rect.left = M4;
                if (RecyclerView.T(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 6:
                int M5 = bm.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 7:
                rect.top = bm.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup2 = (yd2Var2 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    ta7 currentPosition2 = yd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = bm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = yd2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(bm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        ta7 ta7Var2 = (ta7) arrayList2.get(i);
                                        byte b3 = ta7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((ta7Var2.a != currentPosition2.a || ta7Var2.b != currentPosition2.b || b3 != b4 || ta7Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = qs9.f(4.0f, (int) Math.ceil(max2 * ta7Var2.f), round2);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round2;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 9:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup3 = (yd2Var3 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    ta7 currentPosition3 = yd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = bm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = yd2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(bm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        ta7 ta7Var3 = (ta7) arrayList3.get(i);
                                        byte b5 = ta7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((ta7Var3.a != currentPosition3.a || ta7Var3.b != currentPosition3.b || b5 != b6 || ta7Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = qs9.f(4.0f, (int) Math.ceil(max3 * ta7Var3.f), round3);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round3;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 10:
                rect.bottom = 0;
                if ((view instanceof yd2) && (currentMessagesGroup4 = (yd2Var4 = (yd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    ta7 currentPosition4 = yd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = bm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = yd2Var4.getExtraInsetHeight();
                        int i5 = 0;
                        while (true) {
                            if (i5 < currentPosition4.m.length) {
                                extraInsetHeight4 += (int) Math.ceil(fArr4[i5] * max4);
                                i5++;
                            } else {
                                int round4 = (Math.round(bm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (i < size4) {
                                        ta7 ta7Var4 = (ta7) arrayList4.get(i);
                                        byte b7 = ta7Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((ta7Var4.a != currentPosition4.a || ta7Var4.b != currentPosition4.b || b7 != b8 || ta7Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = qs9.f(4.0f, (int) Math.ceil(max4 * ta7Var4.f), round4);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round4;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 11:
                if (view.getLayoutParams() instanceof ac5) {
                    ac5 ac5Var = (ac5) view.getLayoutParams();
                    if (ac5Var.f == 1) {
                        int M6 = bm.M(2.3400002f);
                        int i6 = ac5Var.e;
                        rect.left = (i6 * M6) / 3;
                        rect.right = M6 - (((i6 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                of9 of9Var = (of9) recyclerView.V(view);
                if (of9Var != null) {
                    int b9 = of9Var.b() % 4;
                    if (b9 == 0) {
                        M = 0;
                    } else {
                        M = bm.M(4.0f);
                    }
                    rect.left = M;
                    if (b9 != 3) {
                        i = bm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = bm.M(4.0f);
                rect.right = bm.M(4.0f);
                return;
            case 13:
                of9 of9Var2 = (of9) recyclerView.V(view);
                if (of9Var2 != null) {
                    int b10 = of9Var2.b() % 4;
                    if (b10 == 0) {
                        M2 = 0;
                    } else {
                        M2 = bm.M(4.0f);
                    }
                    rect.left = M2;
                    if (b10 != 3) {
                        i = bm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = bm.M(4.0f);
                rect.right = bm.M(4.0f);
                return;
            case 14:
                of9 of9Var3 = (of9) recyclerView.V(view);
                if (of9Var3 != null) {
                    if (of9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = of9Var3.b() % 4;
                    if (b11 == 0) {
                        M3 = 0;
                    } else {
                        M3 = bm.M(4.0f);
                    }
                    rect.left = M3;
                    if (b11 != 3) {
                        i = bm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = bm.M(4.0f);
                rect.right = bm.M(4.0f);
                return;
            case 15:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 16:
                int T2 = RecyclerView.T(view);
                rect.left = bm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (T2 == ch9Var.b() - 1) {
                    rect.right = bm.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, ch9Var);
                rect.top = 1;
                return;
        }
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        View view;
        Canvas canvas2;
        float M;
        int i;
        switch (this.a) {
            case 17:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i2 = childCount - 1;
                int i3 = 0;
                while (i3 < i2) {
                    View childAt = recyclerView.getChildAt(i3);
                    if (i3 < childCount - 2) {
                        view = recyclerView.getChildAt(i3 + 1);
                    } else {
                        view = null;
                    }
                    if (RecyclerView.T(childAt) >= 0 && !(childAt instanceof vb5) && !(view instanceof vb5)) {
                        int bottom = childAt.getBottom();
                        if (ii6.a0) {
                            M = 0.0f;
                        } else {
                            M = bm.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (ii6.a0) {
                            i = bm.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, eyb.h0);
                    } else {
                        canvas2 = canvas;
                    }
                    i3++;
                    canvas = canvas2;
                }
                return;
            default:
                return;
        }
    }
}
