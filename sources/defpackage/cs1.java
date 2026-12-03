package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cs1 extends zc9 {
    public final byte a;

    public cs1(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        md2 md2Var;
        p87 currentMessagesGroup;
        float[] fArr;
        md2 md2Var2;
        p87 currentMessagesGroup2;
        float[] fArr2;
        md2 md2Var3;
        p87 currentMessagesGroup3;
        float[] fArr3;
        md2 md2Var4;
        p87 currentMessagesGroup4;
        float[] fArr4;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                rect.bottom = 0;
                if ((view instanceof md2) && (currentMessagesGroup = (md2Var = (md2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    m87 currentPosition = md2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = pl.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = md2Var.getExtraInsetHeight();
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
                                        m87 m87Var = (m87) arrayList.get(i);
                                        byte b = m87Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((m87Var.a != currentPosition.a || m87Var.b != currentPosition.b || b != b2 || m87Var.d != currentPosition.d) && b == b2)) {
                                            round = ep9.f(4.0f, (int) Math.ceil(max * m87Var.f), round);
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
                super.d(rect, view, recyclerView, md9Var);
                int S = RecyclerView.S(view);
                rect.left = pl.M(8.0f);
                if (S == md9Var.b() - 1) {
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
                if ((view instanceof md2) && (currentMessagesGroup2 = (md2Var2 = (md2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    m87 currentPosition2 = md2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = pl.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = md2Var2.getExtraInsetHeight();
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
                                        m87 m87Var2 = (m87) arrayList2.get(i);
                                        byte b3 = m87Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((m87Var2.a != currentPosition2.a || m87Var2.b != currentPosition2.b || b3 != b4 || m87Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = ep9.f(4.0f, (int) Math.ceil(max2 * m87Var2.f), round2);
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
                if ((view instanceof md2) && (currentMessagesGroup3 = (md2Var3 = (md2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    m87 currentPosition3 = md2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = pl.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = md2Var3.getExtraInsetHeight();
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
                                        m87 m87Var3 = (m87) arrayList3.get(i);
                                        byte b5 = m87Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((m87Var3.a != currentPosition3.a || m87Var3.b != currentPosition3.b || b5 != b6 || m87Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = ep9.f(4.0f, (int) Math.ceil(max3 * m87Var3.f), round3);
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
                if ((view instanceof md2) && (currentMessagesGroup4 = (md2Var4 = (md2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList4 = currentMessagesGroup4.e;
                    m87 currentPosition4 = md2Var4.getCurrentPosition();
                    if (currentPosition4 != null && currentPosition4.m != null) {
                        Point point4 = pl.q;
                        float max4 = Math.max(point4.x, point4.y) * 0.5f;
                        int extraInsetHeight4 = md2Var4.getExtraInsetHeight();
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
                                        m87 m87Var4 = (m87) arrayList4.get(i);
                                        byte b7 = m87Var4.c;
                                        byte b8 = currentPosition4.c;
                                        if (b7 == b8 && ((m87Var4.a != currentPosition4.a || m87Var4.b != currentPosition4.b || b7 != b8 || m87Var4.d != currentPosition4.d) && b7 == b8)) {
                                            round4 = ep9.f(4.0f, (int) Math.ceil(max4 * m87Var4.f), round4);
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
                wb9 wb9Var = (wb9) recyclerView.U(view);
                if (wb9Var != null) {
                    int b9 = wb9Var.b() % 4;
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
                wb9 wb9Var2 = (wb9) recyclerView.U(view);
                if (wb9Var2 != null) {
                    int b10 = wb9Var2.b() % 4;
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
                wb9 wb9Var3 = (wb9) recyclerView.U(view);
                if (wb9Var3 != null) {
                    if (wb9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b11 = wb9Var3.b() % 4;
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
                if (S2 == md9Var.b() - 1) {
                    rect.right = pl.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, md9Var);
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
                    if (RecyclerView.S(childAt) >= 0 && !(childAt instanceof i95) && !(view instanceof i95)) {
                        int bottom = childAt.getBottom();
                        if (qf6.a0) {
                            M = 0.0f;
                        } else {
                            M = pl.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (qf6.a0) {
                            i = pl.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, wtb.j0);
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
