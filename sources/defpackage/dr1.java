package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class dr1 extends db9 {
    public final byte a;

    public dr1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        fc2 fc2Var;
        v67 currentMessagesGroup;
        float[] fArr;
        fc2 fc2Var2;
        v67 currentMessagesGroup2;
        float[] fArr2;
        fc2 fc2Var3;
        v67 currentMessagesGroup3;
        float[] fArr3;
        fc2 fc2Var4;
        v67 currentMessagesGroup4;
        float[] fArr4;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof fc2) && (currentMessagesGroup = (fc2Var = (fc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    s67 currentPosition = fc2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = hl.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = fc2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(hl.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        s67 s67Var = (s67) arrayList.get(i);
                                        byte b = s67Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((s67Var.a != currentPosition.a || s67Var.b != currentPosition.b || b != b2 || s67Var.d != currentPosition.d) && b == b2)) {
                                            round = jl9.f(4.0f, (int) Math.ceil(max * s67Var.f), round);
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
                    rect.left = hl.M(31.0f) + (-hl.M(85.0f));
                    return;
                } else if (T == 2) {
                    rect.left = hl.M(31.0f) + (-hl.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 2:
                rect.right = hl.M(2.0f);
                return;
            case 3:
                rect.right = hl.M(2.0f);
                return;
            case 4:
                super.d(rect, view, recyclerView, rb9Var);
                int S = RecyclerView.S(view);
                rect.left = hl.M(8.0f);
                if (S == rb9Var.b() - 1) {
                    rect.right = hl.M(10.0f);
                }
                if (S == 0) {
                    rect.left = hl.M(10.0f);
                    return;
                }
                return;
            case 5:
                int M4 = hl.M(4.0f);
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
                int M5 = hl.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 7:
                rect.top = hl.M(6.0f);
                return;
            case 8:
                rect.bottom = 0;
                if ((view instanceof fc2) && (currentMessagesGroup2 = (fc2Var2 = (fc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    s67 currentPosition2 = fc2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = hl.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = fc2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(hl.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        s67 s67Var2 = (s67) arrayList2.get(i);
                                        byte b3 = s67Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((s67Var2.a != currentPosition2.a || s67Var2.b != currentPosition2.b || b3 != b4 || s67Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = jl9.f(4.0f, (int) Math.ceil(max2 * s67Var2.f), round2);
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
                if ((view instanceof fc2) && (currentMessagesGroup3 = (fc2Var3 = (fc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    s67 currentPosition3 = fc2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = hl.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = fc2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(hl.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        s67 s67Var3 = (s67) arrayList3.get(i);
                                        byte b5 = s67Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((s67Var3.a != currentPosition3.a || s67Var3.b != currentPosition3.b || b5 != b6 || s67Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = jl9.f(4.0f, (int) Math.ceil(max3 * s67Var3.f), round3);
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
                if ((view instanceof fc2) && (currentMessagesGroup4 = (fc2Var4 = (fc2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    s67 currentPosition4 = fc2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = hl.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = fc2Var4.getExtraInsetHeight();
                        int i5 = 0;
                        while (true) {
                            if (i5 < currentPosition4.m.length) {
                                extraInsetHeight4 += (int) Math.ceil(fArr4[i5] * max4);
                                i5++;
                            } else {
                                int round4 = (Math.round(hl.p * 7.0f) * (currentPosition4.d - currentPosition4.c)) + extraInsetHeight4;
                                int size4 = arrayList4.size();
                                while (true) {
                                    if (i < size4) {
                                        s67 s67Var4 = (s67) arrayList4.get(i);
                                        byte b7 = s67Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((s67Var4.a != currentPosition4.a || s67Var4.b != currentPosition4.b || b7 != b8 || s67Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = jl9.f(4.0f, (int) Math.ceil(max4 * s67Var4.f), round4);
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
                ba9 ba9Var = (ba9) recyclerView.U(view);
                if (ba9Var != null) {
                    int b9 = ba9Var.b() % 4;
                    if (b9 == 0) {
                        M = 0;
                    } else {
                        M = hl.M(4.0f);
                    }
                    rect.left = M;
                    if (b9 != 3) {
                        i = hl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hl.M(4.0f);
                rect.right = hl.M(4.0f);
                return;
            case 12:
                ba9 ba9Var2 = (ba9) recyclerView.U(view);
                if (ba9Var2 != null) {
                    int b10 = ba9Var2.b() % 4;
                    if (b10 == 0) {
                        M2 = 0;
                    } else {
                        M2 = hl.M(4.0f);
                    }
                    rect.left = M2;
                    if (b10 != 3) {
                        i = hl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hl.M(4.0f);
                rect.right = hl.M(4.0f);
                return;
            case 13:
                ba9 ba9Var3 = (ba9) recyclerView.U(view);
                if (ba9Var3 != null) {
                    if (ba9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = ba9Var3.b() % 4;
                    if (b11 == 0) {
                        M3 = 0;
                    } else {
                        M3 = hl.M(4.0f);
                    }
                    rect.left = M3;
                    if (b11 != 3) {
                        i = hl.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = hl.M(4.0f);
                rect.right = hl.M(4.0f);
                return;
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 15:
                int S2 = RecyclerView.S(view);
                rect.left = hl.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (S2 == rb9Var.b() - 1) {
                    rect.right = hl.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, rb9Var);
                rect.top = 1;
                return;
        }
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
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
                    if (RecyclerView.S(childAt) >= 0 && !(childAt instanceof p75) && !(view instanceof p75)) {
                        int bottom = childAt.getBottom();
                        if (xd6.a0) {
                            M = 0.0f;
                        } else {
                            M = hl.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (xd6.a0) {
                            i = hl.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, xrb.j0);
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
