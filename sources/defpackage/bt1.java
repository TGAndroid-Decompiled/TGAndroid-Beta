package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bt1 extends mn9 {
    public final byte a;

    public bt1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        bf2 bf2Var;
        pg7 currentMessagesGroup;
        float[] fArr;
        bf2 bf2Var2;
        pg7 currentMessagesGroup2;
        float[] fArr2;
        bf2 bf2Var3;
        pg7 currentMessagesGroup3;
        float[] fArr3;
        bf2 bf2Var4;
        pg7 currentMessagesGroup4;
        float[] fArr4;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof bf2) && (currentMessagesGroup = (bf2Var = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    mg7 currentPosition = bf2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = cm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = bf2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(cm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        mg7 mg7Var = (mg7) arrayList.get(i);
                                        byte b = mg7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((mg7Var.a != currentPosition.a || mg7Var.b != currentPosition.b || b != b2 || mg7Var.d != currentPosition.d) && b == b2)) {
                                            round = le9.g(4.0f, (int) Math.ceil(max * mg7Var.f), round);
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
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V == 1) {
                    rect.left = cm.M(31.0f) + (-cm.M(85.0f));
                    return;
                } else if (V == 2) {
                    rect.left = cm.M(31.0f) + (-cm.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 2:
                rect.right = cm.M(2.0f);
                return;
            case 3:
                rect.right = cm.M(2.0f);
                return;
            case 4:
                super.d(rect, view, recyclerView, zn9Var);
                int U = RecyclerView.U(view);
                rect.left = cm.M(8.0f);
                if (U == zn9Var.b() - 1) {
                    rect.right = cm.M(10.0f);
                }
                if (U == 0) {
                    rect.left = cm.M(10.0f);
                    return;
                }
                return;
            case 5:
                int M4 = cm.M(4.0f);
                rect.top = 0;
                rect.bottom = M4;
                rect.right = M4;
                rect.left = M4;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 6:
                int M5 = cm.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 7:
                rect.top = cm.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof bf2) && (currentMessagesGroup2 = (bf2Var2 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    mg7 currentPosition2 = bf2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = cm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = bf2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(cm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        mg7 mg7Var2 = (mg7) arrayList2.get(i);
                                        byte b3 = mg7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((mg7Var2.a != currentPosition2.a || mg7Var2.b != currentPosition2.b || b3 != b4 || mg7Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = le9.g(4.0f, (int) Math.ceil(max2 * mg7Var2.f), round2);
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
                if ((view instanceof bf2) && (currentMessagesGroup3 = (bf2Var3 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    mg7 currentPosition3 = bf2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = cm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = bf2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(cm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        mg7 mg7Var3 = (mg7) arrayList3.get(i);
                                        byte b5 = mg7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((mg7Var3.a != currentPosition3.a || mg7Var3.b != currentPosition3.b || b5 != b6 || mg7Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = le9.g(4.0f, (int) Math.ceil(max3 * mg7Var3.f), round3);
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
                if ((view instanceof bf2) && (currentMessagesGroup4 = (bf2Var4 = (bf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    mg7 currentPosition4 = bf2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = cm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = bf2Var4.getExtraInsetHeight();
                        int i5 = 0;
                        while (true) {
                            if (i5 < currentPosition4.m.length) {
                                extraInsetHeight4 += (int) Math.ceil(fArr4[i5] * max4);
                                i5++;
                            } else {
                                int round4 = (Math.round(cm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (i < size4) {
                                        mg7 mg7Var4 = (mg7) arrayList4.get(i);
                                        byte b7 = mg7Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((mg7Var4.a != currentPosition4.a || mg7Var4.b != currentPosition4.b || b7 != b8 || mg7Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = le9.g(4.0f, (int) Math.ceil(max4 * mg7Var4.f), round4);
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
                if (view.getLayoutParams() instanceof sg5) {
                    sg5 sg5Var = (sg5) view.getLayoutParams();
                    if (sg5Var.f == 1) {
                        int M6 = cm.M(2.3400002f);
                        int i6 = sg5Var.e;
                        rect.left = (i6 * M6) / 3;
                        rect.right = M6 - (((i6 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                lm9 lm9Var = (lm9) recyclerView.W(view);
                if (lm9Var != null) {
                    int b9 = lm9Var.b() % 4;
                    if (b9 == 0) {
                        M = 0;
                    } else {
                        M = cm.M(4.0f);
                    }
                    rect.left = M;
                    if (b9 != 3) {
                        i = cm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cm.M(4.0f);
                rect.right = cm.M(4.0f);
                return;
            case 13:
                lm9 lm9Var2 = (lm9) recyclerView.W(view);
                if (lm9Var2 != null) {
                    int b10 = lm9Var2.b() % 4;
                    if (b10 == 0) {
                        M2 = 0;
                    } else {
                        M2 = cm.M(4.0f);
                    }
                    rect.left = M2;
                    if (b10 != 3) {
                        i = cm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cm.M(4.0f);
                rect.right = cm.M(4.0f);
                return;
            case 14:
                lm9 lm9Var3 = (lm9) recyclerView.W(view);
                if (lm9Var3 != null) {
                    if (lm9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = lm9Var3.b() % 4;
                    if (b11 == 0) {
                        M3 = 0;
                    } else {
                        M3 = cm.M(4.0f);
                    }
                    rect.left = M3;
                    if (b11 != 3) {
                        i = cm.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cm.M(4.0f);
                rect.right = cm.M(4.0f);
                return;
            case 15:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 16:
                int U2 = RecyclerView.U(view);
                rect.left = cm.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == zn9Var.b() - 1) {
                    rect.right = cm.M(12.0f);
                    return;
                }
                return;
            case 17:
                if (RecyclerView.U(view) == 0) {
                    rect.top = cm.M(4.0f) + rect.top;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, zn9Var);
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
            case 18:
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
                    if (RecyclerView.U(childAt) >= 0 && !(childAt instanceof og5) && !(view instanceof og5)) {
                        int bottom = childAt.getBottom();
                        if (on6.a0) {
                            M = 0.0f;
                        } else {
                            M = cm.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (on6.a0) {
                            i = cm.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, j6c.h0);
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
