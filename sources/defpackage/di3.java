package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class di3 extends bc9 {
    public final byte a;

    public di3(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        hc2 hc2Var;
        u77 currentMessagesGroup;
        float[] fArr;
        hc2 hc2Var2;
        u77 currentMessagesGroup2;
        float[] fArr2;
        hc2 hc2Var3;
        u77 currentMessagesGroup3;
        float[] fArr3;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V == 1) {
                    rect.left = pm.M(31.0f) + (-pm.M(85.0f));
                    return;
                } else if (V == 2) {
                    rect.left = pm.M(31.0f) + (-pm.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 1:
                rect.right = pm.M(2.0f);
                return;
            case 2:
                rect.right = pm.M(2.0f);
                return;
            case 3:
                super.d(rect, view, recyclerView, oc9Var);
                int U = RecyclerView.U(view);
                rect.left = pm.M(8.0f);
                if (U == oc9Var.b() - 1) {
                    rect.right = pm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = pm.M(10.0f);
                    return;
                }
                return;
            case 4:
                int M4 = pm.M(4.0f);
                rect.top = 0;
                rect.bottom = M4;
                rect.right = M4;
                rect.left = M4;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 5:
                int M5 = pm.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 6:
                RecyclerView.U(view);
                if (!rd5.t5) {
                    rect.set(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    return;
                } else {
                    rect.set(0, pm.M(4.0f), 0, pm.M(4.0f));
                    return;
                }
            case 7:
                rect.top = pm.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof hc2) && (currentMessagesGroup = (hc2Var = (hc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    r77 currentPosition = hc2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = pm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = hc2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(pm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        r77 r77Var = (r77) arrayList.get(i);
                                        byte b = r77Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((r77Var.a != currentPosition.a || r77Var.b != currentPosition.b || b != b2 || r77Var.d != currentPosition.d) && b == b2)) {
                                            round = dd8.e(4.0f, (int) Math.ceil(max * r77Var.f), round);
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
            case 9:
                rect.bottom = 0;
                if ((view instanceof hc2) && (currentMessagesGroup2 = (hc2Var2 = (hc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    r77 currentPosition2 = hc2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = pm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = hc2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(pm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        r77 r77Var2 = (r77) arrayList2.get(i);
                                        byte b3 = r77Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((r77Var2.a != currentPosition2.a || r77Var2.b != currentPosition2.b || b3 != b4 || r77Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = dd8.e(4.0f, (int) Math.ceil(max2 * r77Var2.f), round2);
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
            case 10:
                rect.bottom = 0;
                if ((view instanceof hc2) && (currentMessagesGroup3 = (hc2Var3 = (hc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    r77 currentPosition3 = hc2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = pm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = hc2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(pm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        r77 r77Var3 = (r77) arrayList3.get(i);
                                        byte b5 = r77Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((r77Var3.a != currentPosition3.a || r77Var3.b != currentPosition3.b || b5 != b6 || r77Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = dd8.e(4.0f, (int) Math.ceil(max3 * r77Var3.f), round3);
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
            case 11:
                if (view.getLayoutParams() instanceof ua5) {
                    ua5 ua5Var = (ua5) view.getLayoutParams();
                    if (ua5Var.f == 1) {
                        int M6 = pm.M(2.3400002f);
                        int i5 = ua5Var.e;
                        rect.left = (i5 * M6) / 3;
                        rect.right = M6 - (((i5 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                bb9 bb9Var = (bb9) recyclerView.W(view);
                if (bb9Var != null) {
                    int b7 = bb9Var.b() % 4;
                    if (b7 == 0) {
                        M = 0;
                    } else {
                        M = pm.M(4.0f);
                    }
                    rect.left = M;
                    if (b7 != 3) {
                        i = pm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pm.M(4.0f);
                rect.right = pm.M(4.0f);
                return;
            case 13:
                bb9 bb9Var2 = (bb9) recyclerView.W(view);
                if (bb9Var2 != null) {
                    int b8 = bb9Var2.b() % 4;
                    if (b8 == 0) {
                        M2 = 0;
                    } else {
                        M2 = pm.M(4.0f);
                    }
                    rect.left = M2;
                    if (b8 != 3) {
                        i = pm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pm.M(4.0f);
                rect.right = pm.M(4.0f);
                return;
            case 14:
                bb9 bb9Var3 = (bb9) recyclerView.W(view);
                if (bb9Var3 != null) {
                    if (bb9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b9 = bb9Var3.b() % 4;
                    if (b9 == 0) {
                        M3 = 0;
                    } else {
                        M3 = pm.M(4.0f);
                    }
                    rect.left = M3;
                    if (b9 != 3) {
                        i = pm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = pm.M(4.0f);
                rect.right = pm.M(4.0f);
                return;
            case 15:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 16:
                int U2 = RecyclerView.U(view);
                rect.left = pm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == oc9Var.b() - 1) {
                    rect.right = pm.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, oc9Var);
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
                    if (RecyclerView.U(childAt) >= 0 && !(childAt instanceof qa5) && !(view instanceof qa5)) {
                        int bottom = childAt.getBottom();
                        if (rf6.a0) {
                            M = 0.0f;
                        } else {
                            M = pm.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (rf6.a0) {
                            i = pm.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, ave.h0);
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
