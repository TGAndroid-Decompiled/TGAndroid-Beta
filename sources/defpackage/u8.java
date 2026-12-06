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
public final class u8 extends ViewGroup {
    public final byte a;
    public final e b;

    public u8(e eVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fp5 fp5Var;
        switch (this.a) {
            case 2:
                boolean drawChild = super.drawChild(canvas, view, j);
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (view == usersSelectActivity.d || view == usersSelectActivity.f) {
                    fp5Var = ((e) usersSelectActivity).parentLayout;
                    ((ActionBarLayout) fp5Var).o(canvas, usersSelectActivity.a.getMeasuredHeight());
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
        a aVar4;
        a aVar5;
        int measuredWidth;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                w8 w8Var = (w8) eVar;
                aVar = ((e) w8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) w8Var).actionBar;
                    aVar3 = ((e) w8Var).actionBar;
                    aVar2.layout(0, 0, i3, aVar3.getMeasuredHeight());
                }
                int i5 = i3 - i;
                int i6 = i4 - i2;
                byte b2 = w8Var.w;
                if (b2 != 0) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 == 6) {
                                g99 g99Var = w8Var.a;
                                if (i3 > i4) {
                                    int measuredHeight = (i6 - g99Var.getMeasuredHeight()) / 2;
                                    float f3 = i5;
                                    int measuredWidth2 = ((int) ((0.5f * f3) - w8Var.a.getMeasuredWidth())) / 2;
                                    g99 g99Var2 = w8Var.a;
                                    g99Var2.layout(measuredWidth2, measuredHeight, g99Var2.getMeasuredWidth() + measuredWidth2, w8Var.a.getMeasuredHeight() + measuredHeight);
                                    float f4 = 0.4f * f3;
                                    int i7 = (int) f4;
                                    float f5 = i6;
                                    int i8 = (int) (0.14f * f5);
                                    TextView textView = w8Var.e;
                                    textView.layout(i7, i8, textView.getMeasuredWidth() + i7, w8Var.e.getMeasuredHeight() + i8);
                                    int i9 = (int) (0.31f * f5);
                                    TextView textView2 = w8Var.f;
                                    textView2.layout(i7, i9, textView2.getMeasuredWidth() + i7, w8Var.f.getMeasuredHeight() + i9);
                                    int y = (int) iq1.y(f3 * 0.6f, w8Var.c.getMeasuredWidth(), 2.0f, f4);
                                    int i10 = (int) (f5 * 0.78f);
                                    v8 v8Var = w8Var.c;
                                    v8Var.layout(y, i10, v8Var.getMeasuredWidth() + y, w8Var.c.getMeasuredHeight() + i10);
                                    return;
                                }
                                int i11 = (int) (i6 * 0.3f);
                                int measuredWidth3 = (i5 - g99Var.getMeasuredWidth()) / 2;
                                g99 g99Var3 = w8Var.a;
                                g99Var3.layout(measuredWidth3, i11, g99Var3.getMeasuredWidth() + measuredWidth3, w8Var.a.getMeasuredHeight() + i11);
                                int w = to9.w(24.0f, w8Var.a.getMeasuredHeight(), i11);
                                TextView textView3 = w8Var.e;
                                textView3.layout(0, w, textView3.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + w);
                                int textSize = (int) (w8Var.e.getTextSize() + ul.M(16.0f) + w);
                                TextView textView4 = w8Var.f;
                                textView4.layout(0, textSize, textView4.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + textSize);
                                int measuredWidth4 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                                int measuredHeight2 = (i6 - w8Var.c.getMeasuredHeight()) - ul.M(48.0f);
                                v8 v8Var2 = w8Var.c;
                                v8Var2.layout(measuredWidth4, measuredHeight2, v8Var2.getMeasuredWidth() + measuredWidth4, w8Var.c.getMeasuredHeight() + measuredHeight2);
                                return;
                            }
                            return;
                        } else if (i3 > i4) {
                            int measuredHeight3 = (i6 - w8Var.a.getMeasuredHeight()) / 2;
                            g99 g99Var4 = w8Var.a;
                            g99Var4.layout(0, measuredHeight3, g99Var4.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + measuredHeight3);
                            float f6 = i5;
                            float f7 = 0.4f * f6;
                            int i12 = (int) f7;
                            float f8 = i6;
                            int i13 = (int) (0.08f * f8);
                            TextView textView5 = w8Var.e;
                            textView5.layout(i12, i13, textView5.getMeasuredWidth() + i12, w8Var.e.getMeasuredHeight() + i13);
                            float f9 = f6 * 0.6f;
                            int y2 = (int) iq1.y(f9, w8Var.h.getMeasuredWidth(), 2.0f, f7);
                            int i14 = (int) (0.25f * f8);
                            LinearLayout linearLayout = w8Var.h;
                            linearLayout.layout(y2, i14, linearLayout.getMeasuredWidth() + y2, w8Var.h.getMeasuredHeight() + i14);
                            int y3 = (int) iq1.y(f9, w8Var.c.getMeasuredWidth(), 2.0f, f7);
                            int i15 = (int) (f8 * 0.78f);
                            v8 v8Var3 = w8Var.c;
                            v8Var3.layout(y3, i15, v8Var3.getMeasuredWidth() + y3, w8Var.c.getMeasuredHeight() + i15);
                            return;
                        } else {
                            int i16 = ul.q.y;
                            g99 g99Var5 = w8Var.a;
                            if (i16 < 1800) {
                                f = i6;
                                int i17 = (int) (0.06f * f);
                                g99Var5.layout(0, i17, g99Var5.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i17);
                                int i18 = (int) (0.463f * f);
                                TextView textView6 = w8Var.e;
                                textView6.layout(0, i18, textView6.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i18);
                                f2 = 0.543f;
                            } else {
                                f = i6;
                                int i19 = (int) (0.148f * f);
                                g99Var5.layout(0, i19, g99Var5.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i19);
                                int i20 = (int) (0.551f * f);
                                TextView textView7 = w8Var.e;
                                textView7.layout(0, i20, textView7.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i20);
                                f2 = 0.631f;
                            }
                            int i21 = (int) (f * f2);
                            int measuredWidth5 = (getMeasuredWidth() - w8Var.h.getMeasuredWidth()) / 2;
                            LinearLayout linearLayout2 = w8Var.h;
                            linearLayout2.layout(measuredWidth5, i21, linearLayout2.getMeasuredWidth() + measuredWidth5, w8Var.h.getMeasuredHeight() + i21);
                            int measuredWidth6 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                            int i22 = (int) (i6 * 0.853f);
                            v8 v8Var4 = w8Var.c;
                            v8Var4.layout(measuredWidth6, i22, v8Var4.getMeasuredWidth() + measuredWidth6, w8Var.c.getMeasuredHeight() + i22);
                            return;
                        }
                    }
                    g99 g99Var6 = w8Var.a;
                    if (i3 > i4) {
                        float f10 = i6;
                        int measuredHeight4 = ((int) ((0.95f * f10) - g99Var6.getMeasuredHeight())) / 2;
                        int width = (int) ((getWidth() * 0.35f) - w8Var.a.getMeasuredWidth());
                        g99 g99Var7 = w8Var.a;
                        g99Var7.layout(width, measuredHeight4, g99Var7.getMeasuredWidth() + width, w8Var.a.getMeasuredHeight() + measuredHeight4);
                        float f11 = i5;
                        float f12 = 0.4f * f11;
                        int i23 = (int) f12;
                        int i24 = (int) (0.12f * f10);
                        TextView textView8 = w8Var.e;
                        textView8.layout(i23, i24, textView8.getMeasuredWidth() + i23, w8Var.e.getMeasuredHeight() + i24);
                        int i25 = (int) (0.24f * f10);
                        TextView textView9 = w8Var.f;
                        textView9.layout(i23, i25, textView9.getMeasuredWidth() + i23, w8Var.f.getMeasuredHeight() + i25);
                        float f13 = f11 * 0.6f;
                        int y4 = (int) iq1.y(f13, w8Var.c.getMeasuredWidth(), 2.0f, f12);
                        int i26 = (int) (f10 * 0.8f);
                        v8 v8Var5 = w8Var.c;
                        v8Var5.layout(y4, i26, v8Var5.getMeasuredWidth() + y4, w8Var.c.getMeasuredHeight() + i26);
                        int y5 = (int) iq1.y(f13, w8Var.d.getMeasuredWidth(), 2.0f, f12);
                        int D = er8.D(16.0f, w8Var.d.getMeasuredHeight(), i26);
                        TextView textView10 = w8Var.d;
                        textView10.layout(y5, D, textView10.getMeasuredWidth() + y5, w8Var.d.getMeasuredHeight() + D);
                        return;
                    }
                    int i27 = (int) (i6 * 0.3f);
                    int measuredWidth7 = (i5 - g99Var6.getMeasuredWidth()) / 2;
                    g99 g99Var8 = w8Var.a;
                    g99Var8.layout(measuredWidth7, i27, g99Var8.getMeasuredWidth() + measuredWidth7, w8Var.a.getMeasuredHeight() + i27);
                    int w2 = to9.w(24.0f, w8Var.a.getMeasuredHeight(), i27);
                    TextView textView11 = w8Var.e;
                    textView11.layout(0, w2, textView11.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + w2);
                    int textSize2 = (int) (w8Var.e.getTextSize() + ul.M(16.0f) + w2);
                    TextView textView12 = w8Var.f;
                    textView12.layout(0, textSize2, textView12.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + textSize2);
                    int measuredWidth8 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                    int measuredHeight5 = (i6 - w8Var.c.getMeasuredHeight()) - ul.M(48.0f);
                    v8 v8Var6 = w8Var.c;
                    v8Var6.layout(measuredWidth8, measuredHeight5, v8Var6.getMeasuredWidth() + measuredWidth8, w8Var.c.getMeasuredHeight() + measuredHeight5);
                    int measuredWidth9 = (i5 - w8Var.d.getMeasuredWidth()) / 2;
                    int D2 = er8.D(32.0f, w8Var.d.getMeasuredHeight(), measuredHeight5);
                    TextView textView13 = w8Var.d;
                    textView13.layout(measuredWidth9, D2, textView13.getMeasuredWidth() + measuredWidth9, w8Var.d.getMeasuredHeight() + D2);
                    return;
                }
                g99 g99Var9 = w8Var.a;
                if (i3 > i4) {
                    int measuredHeight6 = (i6 - g99Var9.getMeasuredHeight()) / 2;
                    g99 g99Var10 = w8Var.a;
                    g99Var10.layout(0, measuredHeight6, g99Var10.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + measuredHeight6);
                    float f14 = i5;
                    float f15 = 0.4f * f14;
                    int i28 = (int) f15;
                    float f16 = i6;
                    int i29 = (int) (0.22f * f16);
                    TextView textView14 = w8Var.e;
                    textView14.layout(i28, i29, textView14.getMeasuredWidth() + i28, w8Var.e.getMeasuredHeight() + i29);
                    int i30 = (int) (0.39f * f16);
                    TextView textView15 = w8Var.f;
                    textView15.layout(i28, i30, textView15.getMeasuredWidth() + i28, w8Var.f.getMeasuredHeight() + i30);
                    int y6 = (int) iq1.y(f14 * 0.6f, w8Var.c.getMeasuredWidth(), 2.0f, f15);
                    int i31 = (int) (f16 * 0.69f);
                    v8 v8Var7 = w8Var.c;
                    v8Var7.layout(y6, i31, v8Var7.getMeasuredWidth() + y6, w8Var.c.getMeasuredHeight() + i31);
                    return;
                }
                float f17 = i6;
                int i32 = (int) (0.188f * f17);
                g99Var9.layout(0, i32, g99Var9.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i32);
                int i33 = (int) (0.651f * f17);
                TextView textView16 = w8Var.e;
                textView16.layout(0, i33, textView16.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i33);
                int i34 = (int) (0.731f * f17);
                TextView textView17 = w8Var.f;
                textView17.layout(0, i34, textView17.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + i34);
                int measuredWidth10 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                int i35 = (int) (f17 * 0.853f);
                v8 v8Var8 = w8Var.c;
                v8Var8.layout(measuredWidth10, i35, v8Var8.getMeasuredWidth() + measuredWidth10, w8Var.c.getMeasuredHeight() + i35);
                return;
            case 1:
                lfc lfcVar = (lfc) eVar;
                aVar4 = ((e) lfcVar).actionBar;
                aVar5 = ((e) lfcVar).actionBar;
                aVar4.layout(0, 0, i3, aVar5.getMeasuredHeight());
                int i36 = i3 - i;
                int i37 = i4 - i2;
                g99 g99Var11 = lfcVar.a;
                if (i3 > i4) {
                    int measuredHeight7 = (i37 - g99Var11.getMeasuredHeight()) / 2;
                    g99 g99Var12 = lfcVar.a;
                    g99Var12.layout(0, measuredHeight7, g99Var12.getMeasuredWidth(), lfcVar.a.getMeasuredHeight() + measuredHeight7);
                    float f18 = i36;
                    float f19 = 0.4f * f18;
                    int i38 = (int) f19;
                    float f20 = i37;
                    int i39 = (int) (0.22f * f20);
                    TextView textView18 = lfcVar.c;
                    textView18.layout(i38, i39, textView18.getMeasuredWidth() + i38, lfcVar.c.getMeasuredHeight() + i39);
                    int i40 = (int) (0.39f * f20);
                    hxa hxaVar = lfcVar.d;
                    hxaVar.layout(i38, i40, hxaVar.getMeasuredWidth() + i38, lfcVar.d.getMeasuredHeight() + i40);
                    int y7 = (int) iq1.y(f18 * 0.6f, lfcVar.b.getMeasuredWidth(), 2.0f, f19);
                    int i41 = (int) (f20 * 0.64f);
                    TextView textView19 = lfcVar.b;
                    textView19.layout(y7, i41, textView19.getMeasuredWidth() + y7, lfcVar.b.getMeasuredHeight() + i41);
                    return;
                }
                int i42 = (int) (i37 * 0.3f);
                int measuredWidth11 = (i36 - g99Var11.getMeasuredWidth()) / 2;
                g99 g99Var13 = lfcVar.a;
                g99Var13.layout(measuredWidth11, i42, g99Var13.getMeasuredWidth() + measuredWidth11, lfcVar.a.getMeasuredHeight() + i42);
                int w3 = to9.w(16.0f, lfcVar.a.getMeasuredHeight(), i42);
                TextView textView20 = lfcVar.c;
                textView20.layout(0, w3, textView20.getMeasuredWidth(), lfcVar.c.getMeasuredHeight() + w3);
                int w4 = to9.w(12.0f, lfcVar.c.getMeasuredHeight(), w3);
                hxa hxaVar2 = lfcVar.d;
                hxaVar2.layout(0, w4, hxaVar2.getMeasuredWidth(), lfcVar.d.getMeasuredHeight() + w4);
                int measuredWidth12 = (i36 - lfcVar.b.getMeasuredWidth()) / 2;
                int measuredHeight8 = (i37 - lfcVar.b.getMeasuredHeight()) - ul.M(48.0f);
                TextView textView21 = lfcVar.b;
                textView21.layout(measuredWidth12, measuredHeight8, textView21.getMeasuredWidth() + measuredWidth12, lfcVar.b.getMeasuredHeight() + measuredHeight8);
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                kd kdVar = usersSelectActivity.a;
                kdVar.layout(0, 0, kdVar.getMeasuredWidth(), usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.d.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.d.getMeasuredWidth(), usersSelectActivity.d.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.f.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.f.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.e.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.e.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                ct4 ct4Var = usersSelectActivity.r;
                if (ct4Var != null) {
                    boolean z2 = fg6.a0;
                    FrameLayout.LayoutParams layoutParams = usersSelectActivity.s;
                    if (z2) {
                        measuredWidth = layoutParams.leftMargin;
                    } else {
                        measuredWidth = ((i3 - i) - layoutParams.rightMargin) - ct4Var.getMeasuredWidth();
                    }
                    int measuredHeight9 = ((i4 - i2) - usersSelectActivity.s.bottomMargin) - usersSelectActivity.r.getMeasuredHeight();
                    ct4 ct4Var2 = usersSelectActivity.r;
                    ct4Var2.layout(measuredWidth, measuredHeight9, ct4Var2.getMeasuredWidth() + measuredWidth, usersSelectActivity.r.getMeasuredHeight() + measuredHeight9);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        int i3;
        int M;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                w8 w8Var = (w8) eVar;
                byte b2 = w8Var.w;
                aVar = ((e) w8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) w8Var).actionBar;
                    aVar2.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
                }
                if (b2 != 0) {
                    if (b2 != 3) {
                        if (b2 != 5) {
                            if (b2 == 6) {
                                g99 g99Var = w8Var.a;
                                if (b2 == 6) {
                                    g99Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), 1073741824));
                                } else {
                                    g99Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), 1073741824));
                                }
                                TextView textView = w8Var.e;
                                if (size > size2) {
                                    int i4 = (int) (size * 0.6f);
                                    textView.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                                } else {
                                    textView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                    v8 v8Var = w8Var.c;
                                    if (b2 == 6) {
                                        v8Var.measure(er8.f(48.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                                    } else {
                                        v8Var.measure(er8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                                    }
                                }
                            }
                        } else {
                            g99 g99Var2 = w8Var.a;
                            if (size > size2) {
                                float f = size;
                                g99Var2.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), 1073741824));
                                int i5 = (int) (f * 0.6f);
                                w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                w8Var.h.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                            } else {
                                g99Var2.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), 1073741824));
                                w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                w8Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 0));
                                w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                            }
                        }
                    } else {
                        w8Var.a.measure(View.MeasureSpec.makeMeasureSpec(ul.M(150.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(150.0f), 1073741824));
                        if (size > size2) {
                            float f2 = size;
                            w8Var.d.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f2), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            int i6 = (int) (f2 * 0.6f);
                            w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                        } else {
                            w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            w8Var.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                            w8Var.c.measure(er8.f(48.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                        }
                    }
                } else {
                    g99 g99Var3 = w8Var.a;
                    if (size > size2) {
                        float f3 = size;
                        g99Var3.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f3), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), 1073741824));
                        int i7 = (int) (f3 * 0.6f);
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                    } else {
                        g99Var3.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), 1073741824));
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(er8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                lfc lfcVar = (lfc) eVar;
                aVar3 = ((e) lfcVar).actionBar;
                aVar3.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), i2);
                if (size3 > size4) {
                    float f4 = size3;
                    lfcVar.a.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f4), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size4 * 0.68f), 1073741824));
                    int i8 = (int) (f4 * 0.6f);
                    lfcVar.c.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.d.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.e.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.b.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), 1073741824));
                } else {
                    if (lfcVar.P == 7) {
                        i3 = 160;
                    } else {
                        i3 = 140;
                    }
                    float f5 = i3;
                    lfcVar.a.measure(View.MeasureSpec.makeMeasureSpec(ul.M(f5), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(f5), 1073741824));
                    lfcVar.c.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.d.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.e.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    lfcVar.b.measure(er8.f(48.0f, size3, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
                }
                setMeasuredDimension(size3, size4);
                return;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                int size5 = View.MeasureSpec.getSize(i);
                int size6 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size5, size6);
                if (!ul.Q1() && size6 <= size5) {
                    M = ul.M(56.0f);
                } else {
                    M = ul.M(144.0f);
                }
                usersSelectActivity.a.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
                usersSelectActivity.d.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                usersSelectActivity.f.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                usersSelectActivity.e.measure(View.MeasureSpec.makeMeasureSpec(size5, 1073741824), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), 1073741824));
                ct4 ct4Var = usersSelectActivity.r;
                if (ct4Var != null) {
                    int i9 = usersSelectActivity.s.width;
                    ct4Var.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                    return;
                }
                return;
        }
    }
}
