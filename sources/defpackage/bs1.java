package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bs1 extends ee9 {
    public final byte a;

    public bs1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        ld2 ld2Var;
        z87 currentMessagesGroup;
        float[] fArr;
        ld2 ld2Var2;
        z87 currentMessagesGroup2;
        float[] fArr2;
        ld2 ld2Var3;
        z87 currentMessagesGroup3;
        float[] fArr3;
        ld2 ld2Var4;
        z87 currentMessagesGroup4;
        float[] fArr4;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup = (ld2Var = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    w87 currentPosition = ld2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = pl.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = ld2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(pl.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        w87 w87Var = (w87) arrayList.get(i);
                                        byte b = w87Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((w87Var.a != currentPosition.a || w87Var.b != currentPosition.b || b != b2 || w87Var.d != currentPosition.d) && b == b2)) {
                                            round = io9.f(4.0f, (int) Math.ceil(max * w87Var.f), round);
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
                int T = RecyclerView.T(view);
                rect.setEmpty();
                if (T == 1) {
                    rect.left = pl.M(31.0f) + (-pl.M(85.0f));
                    return;
                } else if (T == 2) {
                    rect.left = pl.M(31.0f) + (-pl.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 2:
                rect.right = pl.M(2.0f);
                return;
            case 3:
                rect.right = pl.M(2.0f);
                return;
            case 4:
                super.d(rect, view, recyclerView, re9Var);
                int S = RecyclerView.S(view);
                rect.left = pl.M(8.0f);
                if (S == re9Var.b() - 1) {
                    rect.right = pl.M(10.0f);
                }
                if (S == 0) {
                    rect.left = pl.M(10.0f);
                    return;
                }
                return;
            case 5:
                int M4 = pl.M(4.0f);
                rect.top = 0;
                rect.bottom = M4;
                rect.right = M4;
                rect.left = M4;
                if (RecyclerView.S(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 6:
                int M5 = pl.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 7:
                rect.top = pl.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof ld2) && (currentMessagesGroup2 = (ld2Var2 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    w87 currentPosition2 = ld2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = pl.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = ld2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(pl.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        w87 w87Var2 = (w87) arrayList2.get(i);
                                        byte b3 = w87Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((w87Var2.a != currentPosition2.a || w87Var2.b != currentPosition2.b || b3 != b4 || w87Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = io9.f(4.0f, (int) Math.ceil(max2 * w87Var2.f), round2);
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
                if ((view instanceof ld2) && (currentMessagesGroup3 = (ld2Var3 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    w87 currentPosition3 = ld2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = pl.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = ld2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(pl.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        w87 w87Var3 = (w87) arrayList3.get(i);
                                        byte b5 = w87Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((w87Var3.a != currentPosition3.a || w87Var3.b != currentPosition3.b || b5 != b6 || w87Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = io9.f(4.0f, (int) Math.ceil(max3 * w87Var3.f), round3);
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
                if ((view instanceof ld2) && (currentMessagesGroup4 = (ld2Var4 = (ld2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    w87 currentPosition4 = ld2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = pl.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = ld2Var4.getExtraInsetHeight();
                        int i5 = 0;
                        while (true) {
                            if (i5 < currentPosition4.m.length) {
                                extraInsetHeight4 += (int) Math.ceil(fArr4[i5] * max4);
                                i5++;
                            } else {
                                int round4 = (Math.round(pl.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (i < size4) {
                                        w87 w87Var4 = (w87) arrayList4.get(i);
                                        byte b7 = w87Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((w87Var4.a != currentPosition4.a || w87Var4.b != currentPosition4.b || b7 != b8 || w87Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = io9.f(4.0f, (int) Math.ceil(max4 * w87Var4.f), round4);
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
                dd9 dd9Var = (dd9) recyclerView.U(view);
                if (dd9Var != null) {
                    int b9 = dd9Var.b() % 4;
                    if (b9 == 0) {
                        M = 0;
                    } else {
                        M = pl.M(4.0f);
                    }
                    rect.left = M;
                    if (b9 != 3) {
                        i = pl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pl.M(4.0f);
                rect.right = pl.M(4.0f);
                return;
            case 12:
                dd9 dd9Var2 = (dd9) recyclerView.U(view);
                if (dd9Var2 != null) {
                    int b10 = dd9Var2.b() % 4;
                    if (b10 == 0) {
                        M2 = 0;
                    } else {
                        M2 = pl.M(4.0f);
                    }
                    rect.left = M2;
                    if (b10 != 3) {
                        i = pl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pl.M(4.0f);
                rect.right = pl.M(4.0f);
                return;
            case 13:
                dd9 dd9Var3 = (dd9) recyclerView.U(view);
                if (dd9Var3 != null) {
                    if (dd9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = dd9Var3.b() % 4;
                    if (b11 == 0) {
                        M3 = 0;
                    } else {
                        M3 = pl.M(4.0f);
                    }
                    rect.left = M3;
                    if (b11 != 3) {
                        i = pl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pl.M(4.0f);
                rect.right = pl.M(4.0f);
                return;
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 15:
                int S2 = RecyclerView.S(view);
                rect.left = pl.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == re9Var.b() - 1) {
                    rect.right = pl.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, re9Var);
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
            case 16:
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
                    if (RecyclerView.S(childAt) >= 0 && !(childAt instanceof q95) && !(view instanceof q95)) {
                        int bottom = childAt.getBottom();
                        if (ag6.a0) {
                            M = 0.0f;
                        } else {
                            M = pl.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (ag6.a0) {
                            i = pl.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, lvb.j0);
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
