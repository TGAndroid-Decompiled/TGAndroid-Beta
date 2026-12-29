package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class uj3 extends mh9 {
    public final byte a;

    public uj3(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        pd2 pd2Var;
        xb7 currentMessagesGroup;
        float[] fArr;
        pd2 pd2Var2;
        xb7 currentMessagesGroup2;
        float[] fArr2;
        pd2 pd2Var3;
        xb7 currentMessagesGroup3;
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
                    rect.left = nm.M(31.0f) + (-nm.M(85.0f));
                    return;
                } else if (V == 2) {
                    rect.left = nm.M(31.0f) + (-nm.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 1:
                rect.right = nm.M(2.0f);
                return;
            case 2:
                rect.right = nm.M(2.0f);
                return;
            case 3:
                super.d(rect, view, recyclerView, zh9Var);
                int U = RecyclerView.U(view);
                rect.left = nm.M(8.0f);
                if (U == zh9Var.b() - 1) {
                    rect.right = nm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = nm.M(10.0f);
                    return;
                }
                return;
            case 4:
                int M4 = nm.M(4.0f);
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
                int M5 = nm.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 6:
                RecyclerView.U(view);
                if (!og5.t5) {
                    rect.set(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    return;
                } else {
                    rect.set(0, nm.M(4.0f), 0, nm.M(4.0f));
                    return;
                }
            case 7:
                rect.top = nm.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof pd2) && (currentMessagesGroup = (pd2Var = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    ub7 currentPosition = pd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = nm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = pd2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(nm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        ub7 ub7Var = (ub7) arrayList.get(i);
                                        byte b = ub7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((ub7Var.a != currentPosition.a || ub7Var.b != currentPosition.b || b != b2 || ub7Var.d != currentPosition.d) && b == b2)) {
                                            round = y69.f(4.0f, (int) Math.ceil(max * ub7Var.f), round);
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
                if ((view instanceof pd2) && (currentMessagesGroup2 = (pd2Var2 = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    ub7 currentPosition2 = pd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = nm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = pd2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(nm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        ub7 ub7Var2 = (ub7) arrayList2.get(i);
                                        byte b3 = ub7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((ub7Var2.a != currentPosition2.a || ub7Var2.b != currentPosition2.b || b3 != b4 || ub7Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = y69.f(4.0f, (int) Math.ceil(max2 * ub7Var2.f), round2);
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
                if ((view instanceof pd2) && (currentMessagesGroup3 = (pd2Var3 = (pd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    ub7 currentPosition3 = pd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = nm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = pd2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(nm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        ub7 ub7Var3 = (ub7) arrayList3.get(i);
                                        byte b5 = ub7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((ub7Var3.a != currentPosition3.a || ub7Var3.b != currentPosition3.b || b5 != b6 || ub7Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = y69.f(4.0f, (int) Math.ceil(max3 * ub7Var3.f), round3);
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
                if (view.getLayoutParams() instanceof od5) {
                    od5 od5Var = (od5) view.getLayoutParams();
                    if (od5Var.f == 1) {
                        int M6 = nm.M(2.3400002f);
                        int i5 = od5Var.e;
                        rect.left = (i5 * M6) / 3;
                        rect.right = M6 - (((i5 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                mg9 mg9Var = (mg9) recyclerView.W(view);
                if (mg9Var != null) {
                    int b7 = mg9Var.b() % 4;
                    if (b7 == 0) {
                        M = 0;
                    } else {
                        M = nm.M(4.0f);
                    }
                    rect.left = M;
                    if (b7 != 3) {
                        i = nm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = nm.M(4.0f);
                rect.right = nm.M(4.0f);
                return;
            case 13:
                mg9 mg9Var2 = (mg9) recyclerView.W(view);
                if (mg9Var2 != null) {
                    int b8 = mg9Var2.b() % 4;
                    if (b8 == 0) {
                        M2 = 0;
                    } else {
                        M2 = nm.M(4.0f);
                    }
                    rect.left = M2;
                    if (b8 != 3) {
                        i = nm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = nm.M(4.0f);
                rect.right = nm.M(4.0f);
                return;
            case 14:
                mg9 mg9Var3 = (mg9) recyclerView.W(view);
                if (mg9Var3 != null) {
                    if (mg9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b9 = mg9Var3.b() % 4;
                    if (b9 == 0) {
                        M3 = 0;
                    } else {
                        M3 = nm.M(4.0f);
                    }
                    rect.left = M3;
                    if (b9 != 3) {
                        i = nm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = nm.M(4.0f);
                rect.right = nm.M(4.0f);
                return;
            case 15:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 16:
                int U2 = RecyclerView.U(view);
                rect.left = nm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == zh9Var.b() - 1) {
                    rect.right = nm.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, zh9Var);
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
                    if (RecyclerView.U(childAt) >= 0 && !(childAt instanceof kd5) && !(view instanceof kd5)) {
                        int bottom = childAt.getBottom();
                        if (fj6.a0) {
                            M = 0.0f;
                        } else {
                            M = nm.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (fj6.a0) {
                            i = nm.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, yle.h0);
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
