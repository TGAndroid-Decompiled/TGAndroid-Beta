package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class v8 extends ViewGroup {
    public final byte a;
    public final e b;

    public v8(e eVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fr5 fr5Var;
        switch (this.a) {
            case 1:
                boolean drawChild = super.drawChild(canvas, view, j);
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (view == usersSelectActivity.d || view == usersSelectActivity.f) {
                    fr5Var = ((e) usersSelectActivity).parentLayout;
                    ((ActionBarLayout) fr5Var).n(canvas, 255, usersSelectActivity.a.getMeasuredHeight());
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        float f;
        float f2;
        a aVar2;
        a aVar3;
        int measuredWidth;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                x8 x8Var = (x8) eVar;
                aVar = ((e) x8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) x8Var).actionBar;
                    aVar3 = ((e) x8Var).actionBar;
                    aVar2.layout(0, 0, i3, aVar3.getMeasuredHeight());
                }
                int i5 = i3 - i;
                int i6 = i4 - i2;
                byte b2 = x8Var.w;
                if (b2 != 0) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 == 6) {
                                gb9 gb9Var = x8Var.a;
                                if (i3 > i4) {
                                    int measuredHeight = (i6 - gb9Var.getMeasuredHeight()) / 2;
                                    float f3 = i5;
                                    int measuredWidth2 = ((int) ((0.5f * f3) - x8Var.a.getMeasuredWidth())) / 2;
                                    gb9 gb9Var2 = x8Var.a;
                                    gb9Var2.layout(measuredWidth2, measuredHeight, gb9Var2.getMeasuredWidth() + measuredWidth2, x8Var.a.getMeasuredHeight() + measuredHeight);
                                    float f4 = 0.4f * f3;
                                    int i7 = (int) f4;
                                    float f5 = i6;
                                    int i8 = (int) (0.14f * f5);
                                    TextView textView = x8Var.e;
                                    textView.layout(i7, i8, textView.getMeasuredWidth() + i7, x8Var.e.getMeasuredHeight() + i8);
                                    int i9 = (int) (0.31f * f5);
                                    TextView textView2 = x8Var.f;
                                    textView2.layout(i7, i9, textView2.getMeasuredWidth() + i7, x8Var.f.getMeasuredHeight() + i9);
                                    int y = (int) ds1.y(f3 * 0.6f, x8Var.c.getMeasuredWidth(), 2.0f, f4);
                                    int i10 = (int) (f5 * 0.78f);
                                    w8 w8Var = x8Var.c;
                                    w8Var.layout(y, i10, w8Var.getMeasuredWidth() + y, x8Var.c.getMeasuredHeight() + i10);
                                    return;
                                }
                                int i11 = (int) (i6 * 0.3f);
                                int measuredWidth3 = (i5 - gb9Var.getMeasuredWidth()) / 2;
                                gb9 gb9Var3 = x8Var.a;
                                gb9Var3.layout(measuredWidth3, i11, gb9Var3.getMeasuredWidth() + measuredWidth3, x8Var.a.getMeasuredHeight() + i11);
                                int v = ps9.v(24.0f, x8Var.a.getMeasuredHeight(), i11);
                                TextView textView3 = x8Var.e;
                                textView3.layout(0, v, textView3.getMeasuredWidth(), x8Var.e.getMeasuredHeight() + v);
                                int textSize = (int) (x8Var.e.getTextSize() + bm.M(16.0f) + v);
                                TextView textView4 = x8Var.f;
                                textView4.layout(0, textSize, textView4.getMeasuredWidth(), x8Var.f.getMeasuredHeight() + textSize);
                                int measuredWidth4 = (i5 - x8Var.c.getMeasuredWidth()) / 2;
                                int measuredHeight2 = (i6 - x8Var.c.getMeasuredHeight()) - bm.M(48.0f);
                                w8 w8Var2 = x8Var.c;
                                w8Var2.layout(measuredWidth4, measuredHeight2, w8Var2.getMeasuredWidth() + measuredWidth4, x8Var.c.getMeasuredHeight() + measuredHeight2);
                                return;
                            }
                            return;
                        } else if (i3 > i4) {
                            int measuredHeight3 = (i6 - x8Var.a.getMeasuredHeight()) / 2;
                            gb9 gb9Var4 = x8Var.a;
                            gb9Var4.layout(0, measuredHeight3, gb9Var4.getMeasuredWidth(), x8Var.a.getMeasuredHeight() + measuredHeight3);
                            float f6 = i5;
                            float f7 = 0.4f * f6;
                            int i12 = (int) f7;
                            float f8 = i6;
                            int i13 = (int) (0.08f * f8);
                            TextView textView5 = x8Var.e;
                            textView5.layout(i12, i13, textView5.getMeasuredWidth() + i12, x8Var.e.getMeasuredHeight() + i13);
                            float f9 = f6 * 0.6f;
                            int y2 = (int) ds1.y(f9, x8Var.h.getMeasuredWidth(), 2.0f, f7);
                            int i14 = (int) (0.25f * f8);
                            LinearLayout linearLayout = x8Var.h;
                            linearLayout.layout(y2, i14, linearLayout.getMeasuredWidth() + y2, x8Var.h.getMeasuredHeight() + i14);
                            int y3 = (int) ds1.y(f9, x8Var.c.getMeasuredWidth(), 2.0f, f7);
                            int i15 = (int) (f8 * 0.78f);
                            w8 w8Var3 = x8Var.c;
                            w8Var3.layout(y3, i15, w8Var3.getMeasuredWidth() + y3, x8Var.c.getMeasuredHeight() + i15);
                            return;
                        } else {
                            int i16 = bm.q.y;
                            gb9 gb9Var5 = x8Var.a;
                            if (i16 < 1800) {
                                f = i6;
                                int i17 = (int) (0.06f * f);
                                gb9Var5.layout(0, i17, gb9Var5.getMeasuredWidth(), x8Var.a.getMeasuredHeight() + i17);
                                int i18 = (int) (0.463f * f);
                                TextView textView6 = x8Var.e;
                                textView6.layout(0, i18, textView6.getMeasuredWidth(), x8Var.e.getMeasuredHeight() + i18);
                                f2 = 0.543f;
                            } else {
                                f = i6;
                                int i19 = (int) (0.148f * f);
                                gb9Var5.layout(0, i19, gb9Var5.getMeasuredWidth(), x8Var.a.getMeasuredHeight() + i19);
                                int i20 = (int) (0.551f * f);
                                TextView textView7 = x8Var.e;
                                textView7.layout(0, i20, textView7.getMeasuredWidth(), x8Var.e.getMeasuredHeight() + i20);
                                f2 = 0.631f;
                            }
                            int i21 = (int) (f * f2);
                            int measuredWidth5 = (getMeasuredWidth() - x8Var.h.getMeasuredWidth()) / 2;
                            LinearLayout linearLayout2 = x8Var.h;
                            linearLayout2.layout(measuredWidth5, i21, linearLayout2.getMeasuredWidth() + measuredWidth5, x8Var.h.getMeasuredHeight() + i21);
                            int measuredWidth6 = (i5 - x8Var.c.getMeasuredWidth()) / 2;
                            int i22 = (int) (i6 * 0.853f);
                            w8 w8Var4 = x8Var.c;
                            w8Var4.layout(measuredWidth6, i22, w8Var4.getMeasuredWidth() + measuredWidth6, x8Var.c.getMeasuredHeight() + i22);
                            return;
                        }
                    }
                    gb9 gb9Var6 = x8Var.a;
                    if (i3 > i4) {
                        float f10 = i6;
                        int measuredHeight4 = ((int) ((0.95f * f10) - gb9Var6.getMeasuredHeight())) / 2;
                        int width = (int) ((getWidth() * 0.35f) - x8Var.a.getMeasuredWidth());
                        gb9 gb9Var7 = x8Var.a;
                        gb9Var7.layout(width, measuredHeight4, gb9Var7.getMeasuredWidth() + width, x8Var.a.getMeasuredHeight() + measuredHeight4);
                        float f11 = i5;
                        float f12 = 0.4f * f11;
                        int i23 = (int) f12;
                        int i24 = (int) (0.12f * f10);
                        TextView textView8 = x8Var.e;
                        textView8.layout(i23, i24, textView8.getMeasuredWidth() + i23, x8Var.e.getMeasuredHeight() + i24);
                        int i25 = (int) (0.24f * f10);
                        TextView textView9 = x8Var.f;
                        textView9.layout(i23, i25, textView9.getMeasuredWidth() + i23, x8Var.f.getMeasuredHeight() + i25);
                        float f13 = f11 * 0.6f;
                        int y4 = (int) ds1.y(f13, x8Var.c.getMeasuredWidth(), 2.0f, f12);
                        int i26 = (int) (f10 * 0.8f);
                        w8 w8Var5 = x8Var.c;
                        w8Var5.layout(y4, i26, w8Var5.getMeasuredWidth() + y4, x8Var.c.getMeasuredHeight() + i26);
                        int y5 = (int) ds1.y(f13, x8Var.d.getMeasuredWidth(), 2.0f, f12);
                        int C = ct8.C(16.0f, x8Var.d.getMeasuredHeight(), i26);
                        TextView textView10 = x8Var.d;
                        textView10.layout(y5, C, textView10.getMeasuredWidth() + y5, x8Var.d.getMeasuredHeight() + C);
                        return;
                    }
                    int i27 = (int) (i6 * 0.3f);
                    int measuredWidth7 = (i5 - gb9Var6.getMeasuredWidth()) / 2;
                    gb9 gb9Var8 = x8Var.a;
                    gb9Var8.layout(measuredWidth7, i27, gb9Var8.getMeasuredWidth() + measuredWidth7, x8Var.a.getMeasuredHeight() + i27);
                    int v2 = ps9.v(24.0f, x8Var.a.getMeasuredHeight(), i27);
                    TextView textView11 = x8Var.e;
                    textView11.layout(0, v2, textView11.getMeasuredWidth(), x8Var.e.getMeasuredHeight() + v2);
                    int textSize2 = (int) (x8Var.e.getTextSize() + bm.M(16.0f) + v2);
                    TextView textView12 = x8Var.f;
                    textView12.layout(0, textSize2, textView12.getMeasuredWidth(), x8Var.f.getMeasuredHeight() + textSize2);
                    int measuredWidth8 = (i5 - x8Var.c.getMeasuredWidth()) / 2;
                    int measuredHeight5 = (i6 - x8Var.c.getMeasuredHeight()) - bm.M(48.0f);
                    w8 w8Var6 = x8Var.c;
                    w8Var6.layout(measuredWidth8, measuredHeight5, w8Var6.getMeasuredWidth() + measuredWidth8, x8Var.c.getMeasuredHeight() + measuredHeight5);
                    int measuredWidth9 = (i5 - x8Var.d.getMeasuredWidth()) / 2;
                    int C2 = ct8.C(32.0f, x8Var.d.getMeasuredHeight(), measuredHeight5);
                    TextView textView13 = x8Var.d;
                    textView13.layout(measuredWidth9, C2, textView13.getMeasuredWidth() + measuredWidth9, x8Var.d.getMeasuredHeight() + C2);
                    return;
                }
                gb9 gb9Var9 = x8Var.a;
                if (i3 > i4) {
                    int measuredHeight6 = (i6 - gb9Var9.getMeasuredHeight()) / 2;
                    gb9 gb9Var10 = x8Var.a;
                    gb9Var10.layout(0, measuredHeight6, gb9Var10.getMeasuredWidth(), x8Var.a.getMeasuredHeight() + measuredHeight6);
                    float f14 = i5;
                    float f15 = 0.4f * f14;
                    int i28 = (int) f15;
                    float f16 = i6;
                    int i29 = (int) (0.22f * f16);
                    TextView textView14 = x8Var.e;
                    textView14.layout(i28, i29, textView14.getMeasuredWidth() + i28, x8Var.e.getMeasuredHeight() + i29);
                    int i30 = (int) (0.39f * f16);
                    TextView textView15 = x8Var.f;
                    textView15.layout(i28, i30, textView15.getMeasuredWidth() + i28, x8Var.f.getMeasuredHeight() + i30);
                    int y6 = (int) ds1.y(f14 * 0.6f, x8Var.c.getMeasuredWidth(), 2.0f, f15);
                    int i31 = (int) (f16 * 0.69f);
                    w8 w8Var7 = x8Var.c;
                    w8Var7.layout(y6, i31, w8Var7.getMeasuredWidth() + y6, x8Var.c.getMeasuredHeight() + i31);
                    return;
                }
                float f17 = i6;
                int i32 = (int) (0.188f * f17);
                gb9Var9.layout(0, i32, gb9Var9.getMeasuredWidth(), x8Var.a.getMeasuredHeight() + i32);
                int i33 = (int) (0.651f * f17);
                TextView textView16 = x8Var.e;
                textView16.layout(0, i33, textView16.getMeasuredWidth(), x8Var.e.getMeasuredHeight() + i33);
                int i34 = (int) (0.731f * f17);
                TextView textView17 = x8Var.f;
                textView17.layout(0, i34, textView17.getMeasuredWidth(), x8Var.f.getMeasuredHeight() + i34);
                int measuredWidth10 = (i5 - x8Var.c.getMeasuredWidth()) / 2;
                int i35 = (int) (f17 * 0.853f);
                w8 w8Var8 = x8Var.c;
                w8Var8.layout(measuredWidth10, i35, w8Var8.getMeasuredWidth() + measuredWidth10, x8Var.c.getMeasuredHeight() + i35);
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                jd jdVar = usersSelectActivity.a;
                jdVar.layout(0, 0, jdVar.getMeasuredWidth(), usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.d.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.d.getMeasuredWidth(), usersSelectActivity.d.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.f.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.f.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.e.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.e.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                vt4 vt4Var = usersSelectActivity.r;
                if (vt4Var != null) {
                    boolean z2 = hi6.a0;
                    FrameLayout.LayoutParams layoutParams = usersSelectActivity.s;
                    if (z2) {
                        measuredWidth = layoutParams.leftMargin;
                    } else {
                        measuredWidth = ((i3 - i) - layoutParams.rightMargin) - vt4Var.getMeasuredWidth();
                    }
                    int measuredHeight7 = ((i4 - i2) - usersSelectActivity.s.bottomMargin) - usersSelectActivity.r.getMeasuredHeight();
                    vt4 vt4Var2 = usersSelectActivity.r;
                    vt4Var2.layout(measuredWidth, measuredHeight7, vt4Var2.getMeasuredWidth() + measuredWidth, usersSelectActivity.r.getMeasuredHeight() + measuredHeight7);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int M;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                x8 x8Var = (x8) eVar;
                byte b2 = x8Var.w;
                aVar = ((e) x8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) x8Var).actionBar;
                    aVar2.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
                }
                if (b2 != 0) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 == 6) {
                                gb9 gb9Var = x8Var.a;
                                if (b2 == 6) {
                                    gb9Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), 1073741824));
                                } else {
                                    gb9Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
                                }
                                TextView textView = x8Var.e;
                                if (size > size2) {
                                    int i3 = (int) (size * 0.6f);
                                    textView.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    x8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                                } else {
                                    textView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    w8 w8Var = x8Var.c;
                                    if (b2 == 6) {
                                        w8Var.measure(ct8.f(48.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                                    } else {
                                        w8Var.measure(ct8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                                    }
                                }
                            }
                        } else {
                            gb9 gb9Var2 = x8Var.a;
                            if (size > size2) {
                                float f = size;
                                gb9Var2.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), 1073741824));
                                int i4 = (int) (f * 0.6f);
                                x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                x8Var.h.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                x8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                            } else {
                                gb9Var2.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), 1073741824));
                                x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                x8Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                x8Var.c.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                            }
                        }
                    } else {
                        x8Var.a.measure(View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), 1073741824));
                        if (size > size2) {
                            float f2 = size;
                            x8Var.d.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f2), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            int i5 = (int) (f2 * 0.6f);
                            x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            x8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                        } else {
                            x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            x8Var.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            x8Var.c.measure(ct8.f(48.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                        }
                    }
                } else {
                    gb9 gb9Var3 = x8Var.a;
                    if (size > size2) {
                        float f3 = size;
                        gb9Var3.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f3), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), 1073741824));
                        int i6 = (int) (f3 * 0.6f);
                        x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        x8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                    } else {
                        gb9Var3.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), 1073741824));
                        x8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        x8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        x8Var.c.measure(ct8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                if (!bm.R1() && size4 <= size3) {
                    M = bm.M(56.0f);
                } else {
                    M = bm.M(144.0f);
                }
                usersSelectActivity.a.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
                usersSelectActivity.d.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                usersSelectActivity.f.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                usersSelectActivity.e.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                vt4 vt4Var = usersSelectActivity.r;
                if (vt4Var != null) {
                    int i7 = usersSelectActivity.s.width;
                    vt4Var.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                    return;
                }
                return;
        }
    }
}
