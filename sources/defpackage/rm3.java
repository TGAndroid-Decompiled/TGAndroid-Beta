package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class rm3 extends zo9 {
    public final byte a;

    public rm3(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        wf2 wf2Var;
        qh7 currentMessagesGroup;
        float[] fArr;
        wf2 wf2Var2;
        qh7 currentMessagesGroup2;
        float[] fArr2;
        wf2 wf2Var3;
        qh7 currentMessagesGroup3;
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
                    rect.left = an.M(31.0f) + (-an.M(85.0f));
                    return;
                } else if (V == 2) {
                    rect.left = an.M(31.0f) + (-an.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 1:
                rect.right = an.M(2.0f);
                return;
            case 2:
                rect.right = an.M(2.0f);
                return;
            case 3:
                super.d(rect, view, recyclerView, mp9Var);
                int U = RecyclerView.U(view);
                rect.left = an.M(8.0f);
                if (U == mp9Var.b() - 1) {
                    rect.right = an.M(10.0f);
                }
                if (U == 0) {
                    rect.left = an.M(10.0f);
                    return;
                }
                return;
            case 4:
                int M4 = an.M(4.0f);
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
                int M5 = an.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 6:
                rect.top = an.M(6.0f);
                return;
            case 7:
                rect.bottom = 0;
                if ((view instanceof wf2) && (currentMessagesGroup = (wf2Var = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    nh7 currentPosition = wf2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = an.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = wf2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        nh7 nh7Var = (nh7) arrayList.get(i);
                                        byte b = nh7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((nh7Var.a != currentPosition.a || nh7Var.b != currentPosition.b || b != b2 || nh7Var.d != currentPosition.d) && b == b2)) {
                                            round = de9.f(4.0f, (int) Math.ceil(max * nh7Var.f), round);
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
            case 8:
                rect.bottom = 0;
                if ((view instanceof wf2) && (currentMessagesGroup2 = (wf2Var2 = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    nh7 currentPosition2 = wf2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = an.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = wf2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(an.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        nh7 nh7Var2 = (nh7) arrayList2.get(i);
                                        byte b3 = nh7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((nh7Var2.a != currentPosition2.a || nh7Var2.b != currentPosition2.b || b3 != b4 || nh7Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = de9.f(4.0f, (int) Math.ceil(max2 * nh7Var2.f), round2);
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
                if ((view instanceof wf2) && (currentMessagesGroup3 = (wf2Var3 = (wf2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    nh7 currentPosition3 = wf2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = an.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = wf2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(an.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        nh7 nh7Var3 = (nh7) arrayList3.get(i);
                                        byte b5 = nh7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((nh7Var3.a != currentPosition3.a || nh7Var3.b != currentPosition3.b || b5 != b6 || nh7Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = de9.f(4.0f, (int) Math.ceil(max3 * nh7Var3.f), round3);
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
                if (view.getLayoutParams() instanceof qh5) {
                    qh5 qh5Var = (qh5) view.getLayoutParams();
                    if (qh5Var.f == 1) {
                        int M6 = an.M(2.3400002f);
                        int i5 = qh5Var.e;
                        rect.left = (i5 * M6) / 3;
                        rect.right = M6 - (((i5 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                yn9 yn9Var = (yn9) recyclerView.W(view);
                if (yn9Var != null) {
                    int b7 = yn9Var.b() % 4;
                    if (b7 == 0) {
                        M = 0;
                    } else {
                        M = an.M(4.0f);
                    }
                    rect.left = M;
                    if (b7 != 3) {
                        i = an.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = an.M(4.0f);
                rect.right = an.M(4.0f);
                return;
            case 12:
                yn9 yn9Var2 = (yn9) recyclerView.W(view);
                if (yn9Var2 != null) {
                    int b8 = yn9Var2.b() % 4;
                    if (b8 == 0) {
                        M2 = 0;
                    } else {
                        M2 = an.M(4.0f);
                    }
                    rect.left = M2;
                    if (b8 != 3) {
                        i = an.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = an.M(4.0f);
                rect.right = an.M(4.0f);
                return;
            case 13:
                yn9 yn9Var3 = (yn9) recyclerView.W(view);
                if (yn9Var3 != null) {
                    if (yn9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b9 = yn9Var3.b() % 4;
                    if (b9 == 0) {
                        M3 = 0;
                    } else {
                        M3 = an.M(4.0f);
                    }
                    rect.left = M3;
                    if (b9 != 3) {
                        i = an.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = an.M(4.0f);
                rect.right = an.M(4.0f);
                return;
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 15:
                int U2 = RecyclerView.U(view);
                rect.left = an.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == mp9Var.b() - 1) {
                    rect.right = an.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, mp9Var);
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
                    if (RecyclerView.U(childAt) >= 0 && !(childAt instanceof mh5) && !(view instanceof mh5)) {
                        int bottom = childAt.getBottom();
                        if (qo6.a0) {
                            M = 0.0f;
                        } else {
                            M = an.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (qo6.a0) {
                            i = an.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, ord.h0);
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
