package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class kt extends zo9 {
    public final byte a;
    public final Object b;

    public kt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        float[] fArr;
        int i;
        int U;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        int i5 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ot otVar = (ot) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = an.M(18.0f);
                }
                if (b2 == otVar.getAdapter().b() - 1) {
                    rect.right = an.M(18.0f);
                    return;
                }
                int b3 = otVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((otVar.getWidth() - an.M(36.0f)) - (an.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = an.M(24.0f);
                    return;
                }
            case 1:
                yt0 yt0Var = (yt0) obj;
                if (view instanceof v1b) {
                    yt0Var.a((v1b) view);
                    int i6 = yt0Var.f.b;
                    rect.set(0, 0, i6, i6);
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            case 2:
                rx1 rx1Var = (rx1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if ((view instanceof zn1) && pxa.B0) {
                    int M = an.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    return;
                } else if (view instanceof wf2) {
                    wf2 wf2Var = (wf2) view;
                    if (pxa.B0 && rx1Var.H0 != null) {
                        rx1Var.id(wf2Var, RecyclerView.U(view) - rx1Var.H0.N);
                    }
                    rect.top = wf2Var.getCompactMessageSpacing();
                    qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ArrayList arrayList = currentMessagesGroup.e;
                        nh7 currentPosition = wf2Var.getCurrentPosition();
                        if (currentPosition != null && currentPosition.m != null) {
                            Point point = an.q;
                            float max = Math.max(point.x, point.y) * 0.5f;
                            int extraInsetHeight = wf2Var.getExtraInsetHeight();
                            int i7 = 0;
                            while (true) {
                                if (i7 < currentPosition.m.length) {
                                    extraInsetHeight += (int) Math.ceil(fArr[i7] * max);
                                    i7++;
                                } else {
                                    int round = (Math.round(an.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                    int size = arrayList.size();
                                    while (true) {
                                        if (i5 < size) {
                                            nh7 nh7Var = (nh7) arrayList.get(i5);
                                            byte b4 = nh7Var.c;
                                            byte b5 = currentPosition.c;
                                            if (b4 == b5 && ((nh7Var.a != currentPosition.a || nh7Var.b != currentPosition.b || b4 != b5 || nh7Var.d != currentPosition.d) && b4 == b5)) {
                                                round = de9.f(4.0f, (int) Math.ceil(max * nh7Var.f), round);
                                            } else {
                                                i5++;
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
                } else {
                    return;
                }
                break;
            case 3:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = an.M(4.0f);
                    return;
                }
                return;
            case 4:
                nt3 nt3Var = (nt3) obj;
                if (nt3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) nt3Var.J0;
                    return;
                }
                return;
            case 5:
                if (!((h34) obj).e.C1(RecyclerView.U(view))) {
                    i5 = an.M(4.0f);
                }
                rect.right = i5;
                rect.bottom = an.M(4.0f);
                return;
            case 6:
                boolean z5 = view instanceof h54;
                fy fyVar = ((i54) obj).p1;
                if (z5) {
                    rect.left = -fyVar.getPaddingLeft();
                    rect.right = -fyVar.getPaddingRight();
                    return;
                }
                fyVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = an.M(14.0f);
                    return;
                }
                return;
            case 7:
                j94 j94Var = (j94) obj;
                w74 w74Var = j94Var.T;
                if (view instanceof dnb) {
                    rect.left = an.M(5.0f);
                    rect.right = an.M(5.0f);
                    if (RecyclerView.U(view) + 1 > j94Var.V.I && !mfe.h(j94Var.g1).p() && !j94Var.Y0) {
                        rect.top = an.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof oo9) && !(view instanceof b84)) {
                    if (view instanceof vg0) {
                        rect.bottom = an.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -w74Var.getPaddingLeft();
                    rect.right = -w74Var.getPaddingRight();
                    if (view instanceof b84) {
                        rect.top = an.M(8.0f);
                        return;
                    }
                    return;
                }
            case 8:
                p42 p42Var = (p42) obj;
                int i8 = p42Var.b;
                if ((view.getLayoutParams() instanceof qh5) && ((qh5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = p42Var.b;
                }
                rect.set(0, 0, i8, i);
                return;
            case 9:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                ap9 layoutManager = recyclerView.getLayoutManager();
                df7 df7Var = ((cf7) obj).m3;
                if (layoutManager == df7Var.d && (U = RecyclerView.U(view)) != 0 && !df7Var.f.N()) {
                    if (df7Var.f.I() == null && df7Var.f.Y == null) {
                        rect.top = an.M(2.0f);
                    } else {
                        U--;
                        xe7 xe7Var = df7Var.d;
                        xe7Var.z1();
                        if (U > xe7Var.U) {
                            rect.top = an.M(2.0f);
                        }
                    }
                    if (!df7Var.d.C1(U)) {
                        i5 = an.M(2.0f);
                    }
                    rect.right = i5;
                    return;
                }
                return;
            case 10:
                if (RecyclerView.U(view) == ((fj7) obj).c.size() - 1) {
                    rect.bottom = an.M(4.0f);
                    return;
                }
                return;
            case 11:
                super.d(rect, view, recyclerView, mp9Var);
                gw7 gw7Var = (gw7) obj;
                if (RecyclerView.U(view) == gw7Var.W1.size()) {
                    rect.bottom = gw7Var.f2;
                    return;
                }
                return;
            case 12:
                int U2 = RecyclerView.U(view);
                rk8 rk8Var = (rk8) obj;
                int i9 = rk8Var.f0;
                if (U2 >= i9) {
                    int i10 = rk8Var.j0;
                    if (U2 < i9 + i10) {
                        int i11 = U2 - i9;
                        int i12 = i11 / 3;
                        if (i12 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i12 == (i10 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i13 = i11 % 3;
                        if (i13 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i13 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = an.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = an.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = an.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i5 = an.M(10.0f);
                        }
                        rect.right = i5;
                        return;
                    }
                    return;
                }
                return;
            case 13:
                super.d(rect, view, recyclerView, mp9Var);
                yka ykaVar = (yka) obj;
                if (RecyclerView.U(view) == ykaVar.X1.size()) {
                    rect.bottom = ykaVar.j2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, mp9Var);
                gge ggeVar = (gge) obj;
                if (RecyclerView.U(view) == ggeVar.Z1.size()) {
                    rect.bottom = ggeVar.j2;
                    return;
                }
                return;
        }
    }
}
