package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bs1 extends ga9 {
    public final byte a;

    public bs1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        bd2 bd2Var;
        n67 currentMessagesGroup;
        float[] fArr;
        bd2 bd2Var2;
        n67 currentMessagesGroup2;
        float[] fArr2;
        bd2 bd2Var3;
        n67 currentMessagesGroup3;
        float[] fArr3;
        bd2 bd2Var4;
        n67 currentMessagesGroup4;
        float[] fArr4;
        int L;
        int L2;
        int L3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof bd2) && (currentMessagesGroup = (bd2Var = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    k67 currentPosition = bd2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = hm.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = bd2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(hm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        k67 k67Var = (k67) arrayList.get(i);
                                        byte b = k67Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((k67Var.a != currentPosition.a || k67Var.b != currentPosition.b || b != b2 || k67Var.d != currentPosition.d) && b == b2)) {
                                            round = mk9.f(4.0f, (int) Math.ceil(max * k67Var.f), round);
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
                    rect.left = hm.L(31.0f) + (-hm.L(85.0f));
                    return;
                } else if (T == 2) {
                    rect.left = hm.L(31.0f) + (-hm.L(85.0f));
                    return;
                } else {
                    return;
                }
            case 2:
                rect.right = hm.L(2.0f);
                return;
            case 3:
                rect.right = hm.L(2.0f);
                return;
            case 4:
                super.d(rect, view, recyclerView, ua9Var);
                int S = RecyclerView.S(view);
                rect.left = hm.L(8.0f);
                if (S == ua9Var.b() - 1) {
                    rect.right = hm.L(10.0f);
                }
                if (S == 0) {
                    rect.left = hm.L(10.0f);
                    return;
                }
                return;
            case 5:
                int L4 = hm.L(4.0f);
                rect.top = 0;
                rect.bottom = L4;
                rect.right = L4;
                rect.left = L4;
                if (RecyclerView.S(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 6:
                int L5 = hm.L(5.0f);
                rect.right = L5;
                rect.bottom = L5;
                return;
            case 7:
                rect.top = hm.L(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof bd2) && (currentMessagesGroup2 = (bd2Var2 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    k67 currentPosition2 = bd2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = hm.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = bd2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(hm.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        k67 k67Var2 = (k67) arrayList2.get(i);
                                        byte b3 = k67Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((k67Var2.a != currentPosition2.a || k67Var2.b != currentPosition2.b || b3 != b4 || k67Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = mk9.f(4.0f, (int) Math.ceil(max2 * k67Var2.f), round2);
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
                if ((view instanceof bd2) && (currentMessagesGroup3 = (bd2Var3 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    k67 currentPosition3 = bd2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = hm.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = bd2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(hm.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        k67 k67Var3 = (k67) arrayList3.get(i);
                                        byte b5 = k67Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((k67Var3.a != currentPosition3.a || k67Var3.b != currentPosition3.b || b5 != b6 || k67Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = mk9.f(4.0f, (int) Math.ceil(max3 * k67Var3.f), round3);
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
                if ((view instanceof bd2) && (currentMessagesGroup4 = (bd2Var4 = (bd2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    k67 currentPosition4 = bd2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = hm.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = bd2Var4.getExtraInsetHeight();
                        int i5 = 0;
                        while (true) {
                            if (i5 < currentPosition4.m.length) {
                                extraInsetHeight4 += (int) Math.ceil(fArr4[i5] * max4);
                                i5++;
                            } else {
                                int round4 = (Math.round(hm.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (i < size4) {
                                        k67 k67Var4 = (k67) arrayList4.get(i);
                                        byte b7 = k67Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((k67Var4.a != currentPosition4.a || k67Var4.b != currentPosition4.b || b7 != b8 || k67Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = mk9.f(4.0f, (int) Math.ceil(max4 * k67Var4.f), round4);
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
                e99 e99Var = (e99) recyclerView.U(view);
                if (e99Var != null) {
                    int b9 = e99Var.b() % 4;
                    if (b9 == 0) {
                        L = 0;
                    } else {
                        L = hm.L(4.0f);
                    }
                    rect.left = L;
                    if (b9 != 3) {
                        i = hm.L(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hm.L(4.0f);
                rect.right = hm.L(4.0f);
                return;
            case 12:
                e99 e99Var2 = (e99) recyclerView.U(view);
                if (e99Var2 != null) {
                    int b10 = e99Var2.b() % 4;
                    if (b10 == 0) {
                        L2 = 0;
                    } else {
                        L2 = hm.L(4.0f);
                    }
                    rect.left = L2;
                    if (b10 != 3) {
                        i = hm.L(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hm.L(4.0f);
                rect.right = hm.L(4.0f);
                return;
            case 13:
                e99 e99Var3 = (e99) recyclerView.U(view);
                if (e99Var3 != null) {
                    if (e99Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = e99Var3.b() % 4;
                    if (b11 == 0) {
                        L3 = 0;
                    } else {
                        L3 = hm.L(4.0f);
                    }
                    rect.left = L3;
                    if (b11 != 3) {
                        i = hm.L(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hm.L(4.0f);
                rect.right = hm.L(4.0f);
                return;
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 15:
                int S2 = RecyclerView.S(view);
                rect.left = hm.L(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == ua9Var.b() - 1) {
                    rect.right = hm.L(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, ua9Var);
                rect.top = 1;
                return;
        }
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        View view;
        Canvas canvas2;
        float L;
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
                    if (RecyclerView.S(childAt) >= 0 && !(childAt instanceof h75) && !(view instanceof h75)) {
                        int bottom = childAt.getBottom();
                        if (nd6.a0) {
                            L = 0.0f;
                        } else {
                            L = hm.L(72.0f);
                        }
                        float f = L;
                        float f2 = bottom;
                        if (nd6.a0) {
                            i = hm.L(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, brb.j0);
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
