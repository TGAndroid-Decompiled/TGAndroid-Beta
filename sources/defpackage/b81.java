package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class b81 extends na {
    public final byte d;
    public final Context e;
    public final e f;

    public b81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i;
        switch (this.d) {
            case 0:
                d81 d81Var = (d81) this.f;
                if (ef9Var.b() != d81Var.K && (((i = ef9Var.f) != 2 || d81Var.H <= 0 || d81Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = ef9Var.f;
                if (i2 == 0 || i2 == 4) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((d81) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((z71) ((d81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((fw7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        String str;
        ksb ksbVar;
        float f;
        float f2;
        boolean z;
        String format;
        boolean z2;
        Boolean bool;
        boolean z3;
        float f3;
        byte b = this.d;
        e eVar = this.f;
        boolean z4 = true;
        switch (b) {
            case 0:
                d81 d81Var = (d81) eVar;
                ArrayList arrayList = d81Var.g0;
                z71 z71Var = (z71) arrayList.get(i);
                int i3 = ef9Var.f;
                View view = ef9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            d81Var.y0();
                                            return;
                                        case 10:
                                            r71 r71Var = d81Var.Y;
                                            if (r71Var != null && !d81Var.L) {
                                                long j = d81Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = d81Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = d81Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                r71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ni2 ni2Var = (ni2) view;
                                            int i5 = z71Var.f;
                                            if (i5 < 0) {
                                                z = d81Var.o0();
                                            } else {
                                                z = d81Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = z71Var.d;
                                            int[] iArr = d81Var.V;
                                            int i6 = z71Var.f;
                                            if (i6 < 0) {
                                                i6 = 9;
                                            }
                                            int i7 = iArr[i6];
                                            if (i7 <= 0) {
                                                format = String.format("<%.1f%%", Float.valueOf(1.0f));
                                            } else {
                                                format = String.format("%d%%", Integer.valueOf(i7));
                                            }
                                            SpannableString spannableString = new SpannableString(format);
                                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                                            spannableString.setSpan(new vfc(ul.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = ul.j0(z71Var.g, false, false);
                                            if (z71Var.f >= 0 ? !z71Var.j : !d81Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ni2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = z71Var.h;
                                            int i9 = svb.k7;
                                            ii2 ii2Var = ni2Var.r;
                                            if (ii2Var != null) {
                                                ii2Var.b(i8, i8, i9);
                                            }
                                            if (z71Var.f < 0) {
                                                bool = Boolean.valueOf(d81Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ni2Var.setCollapsed(bool);
                                            if (z71Var.f == -1) {
                                                ni2Var.d(new k1(this, (byte) 28), new t(this, ni2Var, (byte) 27));
                                            } else {
                                                ni2Var.d(null, null);
                                            }
                                            ni2Var.setPad(z71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                ksb ksbVar2 = (ksb) view;
                                a71 a71Var = d81Var.getMessagesController().k4;
                                int i10 = z71Var.c;
                                int size = a71Var.d(((z71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = fg6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = a71.f(a71Var.c(i10));
                                if (((z71) arrayList.get(i)).c == 0) {
                                    ksbVar = ksbVar2;
                                    ksbVar.r(fg6.M0(2131746430, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    ksbVar = ksbVar2;
                                    if (((z71) arrayList.get(i)).c == 1) {
                                        ksbVar.r(fg6.M0(2131749204, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((z71) arrayList.get(i)).c == 2) {
                                        ksbVar.r(fg6.M0(2131752624, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((z71) arrayList.get(i)).c == 3) {
                                        ksbVar.r(fg6.M0(2131752620, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                ksbVar.setSubtitle(str);
                                return;
                            }
                            vj5 vj5Var = (vj5) view;
                            vj5Var.setText(((z71) arrayList.get(i)).d);
                            ((z71) arrayList.get(i)).getClass();
                            vj5Var.setTopMargin(15);
                            ((z71) arrayList.get(i)).getClass();
                            vj5Var.setBottomMargin(0);
                            return;
                        }
                        final xcb xcbVar = (xcb) view;
                        boolean z6 = d81Var.L;
                        long j4 = d81Var.e;
                        long j5 = d81Var.H;
                        long j6 = d81Var.J;
                        long j7 = d81Var.I;
                        dl4 dl4Var = xcbVar.J;
                        View view2 = xcbVar.x;
                        TextView textView = xcbVar.n;
                        TextView textView2 = xcbVar.h;
                        TextView textView3 = xcbVar.w;
                        iub iubVar = xcbVar.E;
                        xcbVar.e = z6;
                        TextView textView4 = xcbVar.r;
                        textView4.setText(fg6.a0("TotalDeviceFreeSize", null, 2131743570, ul.j0(j6, false, false)));
                        TextView textView5 = xcbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(fg6.a0("TotalDeviceSize", null, 2131743569, ul.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            iubVar.setVisibility(8);
                            xcbVar.F = 0.0f;
                            xcbVar.G = 0.0f;
                            if (dl4Var != null) {
                                dl4Var.c(textView3);
                            }
                        } else {
                            if (dl4Var != null) {
                                dl4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                iubVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                iubVar.c(fg6.M0(2131752005, null), ul.j0(j5, false, false), false, true);
                                textView2.setText(fg6.a0("TelegramCacheSize", null, 2131743841, ul.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(fg6.a0("LocalDatabaseSize", null, 2131748513, ul.j0(j4, false, false)));
                                view2.setVisibility(8);
                                iubVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (xcbVar.F != f6) {
                                ValueAnimator valueAnimator = xcbVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(xcbVar.F, f6);
                                xcbVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        xcb xcbVar2 = xcbVar;
                                        xcbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                xcbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                xcbVar2.invalidate();
                                                return;
                                            default:
                                                xcbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                xcbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                xcbVar.H.start();
                            }
                            if (xcbVar.G != f7) {
                                ValueAnimator valueAnimator2 = xcbVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(xcbVar.G, f7);
                                xcbVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        xcb xcbVar2 = xcbVar;
                                        xcbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                xcbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                xcbVar2.invalidate();
                                                return;
                                            default:
                                                xcbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                xcbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                xcbVar.I.start();
                            }
                        }
                        qwb.X(iubVar.getTextView(), svb.G6, null);
                        xcbVar.requestLayout();
                        return;
                    }
                    ((atb) view).setText(ul.U2(z71Var.e));
                    return;
                }
                iub iubVar2 = (iub) view;
                if (i == d81Var.K) {
                    iubVar2.c(fg6.M0(2131748178, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    fw7 fw7Var = (fw7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((fw7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = ef9Var.f;
                    View view3 = ef9Var.a;
                    switch (i12) {
                        case 0:
                            ((vj5) view3).setText(fw7Var.e);
                            return;
                        case 1:
                            ((osb) view3).f(String.valueOf(fw7Var.e), fw7Var.i, z3);
                            return;
                        case 2:
                            ((ric) view3).f(fw7Var.g, null, z3);
                            return;
                        case 3:
                            ((qsb) view3).b(fw7Var.h, String.valueOf(fw7Var.e), z3);
                            return;
                        case 4:
                            atb atbVar = (atb) view3;
                            if (fw7Var.e == null) {
                                atbVar.setFixedSize(12);
                                atbVar.setText(null);
                                return;
                            }
                            atbVar.setFixedSize(0);
                            atbVar.setText(fw7Var.e);
                            return;
                        case 5:
                            ((iub) view3).c(fw7Var.e, fw7Var.f, false, z3);
                            return;
                        case 6:
                            jv7 jv7Var = (jv7) view3;
                            jv7Var.setDrawLine(true);
                            jv7Var.setChecked(fw7Var.i);
                            jv7Var.b(fw7Var.e, fw7Var.f, fw7Var.d, fw7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            ksb ksbVar3 = (ksb) view3;
                            if (fw7Var.d == 0) {
                                ksbVar3.g(-1, svb.p7);
                                ksbVar3.k(String.valueOf(fw7Var.e), z3);
                                return;
                            }
                            ksbVar3.g(svb.v6, svb.u6);
                            ksbVar3.o(fw7Var.d, String.valueOf(fw7Var.e), z3);
                            return;
                        case 8:
                            ew7 ew7Var = (ew7) view3;
                            ew7Var.g(svb.v6, svb.u6);
                            String str3 = fw7Var.e;
                            if (fw7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = ew7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            er8.t(animate.rotation(f3), n63.h, 340L);
                            ew7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        wn4 wn4Var;
        int i2;
        a81 a81Var;
        nvb nvbVar;
        FrameLayout jv7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                d81 d81Var = (d81) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ?? frameLayout = new FrameLayout(context);
                            Paint paint = new Paint(1);
                            frameLayout.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            frameLayout.b = paint3;
                            Paint paint4 = new Paint(1);
                            frameLayout.c = paint4;
                            frameLayout.d = new Paint();
                            mf1 mf1Var = new mf1(220, 255);
                            frameLayout.M = mf1Var;
                            frameLayout.setWillNotDraw(false);
                            mf1Var.k = false;
                            paint.setStrokeWidth(ul.M(6.0f));
                            paint2.setStrokeWidth(ul.M(6.0f));
                            paint3.setStrokeWidth(ul.M(6.0f));
                            paint4.setStrokeWidth(ul.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ox8 ox8Var = new ox8((byte) 12, context, frameLayout);
                            frameLayout.f = ox8Var;
                            frameLayout.addView(ox8Var, n0f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, n0f.c(-2.0f, -1));
                            gy8 gy8Var = new gy8(context, (byte) 14);
                            linearLayout.addView(gy8Var, n0f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = svb.y6;
                            qwb.X(textView, i4, null);
                            String M0 = fg6.M0(2131752617, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                dl4 dl4Var = new dl4(textView);
                                frameLayout.J = dl4Var;
                                dl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(ul.M(6.0f));
                            qwb.X(textView5, i4, null);
                            frameLayout.y = svb.x0(null, svb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(ul.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(ul.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(ul.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(ul.M(6.0f));
                            gy8Var.addView(textView, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView3, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView2, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView5, n0f.c(-2.0f, -2));
                            gy8Var.addView(textView4, n0f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, n0f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            qwb.h(svb.d7, null, view);
                            iub iubVar = new iub(frameLayout.getContext());
                            frameLayout.E = iubVar;
                            linearLayout.addView(iubVar, n0f.o(-1, -2));
                            wn4Var = frameLayout;
                            break;
                        case 3:
                            wn4Var = new vj5(context);
                            break;
                        case 4:
                            nua nuaVar = new nua(context, null);
                            nuaVar.setCallback(new un0((byte) 15));
                            int i5 = fma.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            nuaVar.b(i2, null, fg6.G(3, "Days", new Object[0]), fg6.G(1, "Weeks", new Object[0]), fg6.G(1, "Months", new Object[0]), fg6.M0(2131748806, null));
                            wn4Var = nuaVar;
                            break;
                        case 5:
                            wn4Var = new c81(d81Var.getParentActivity(), d81Var.getResourceProvider());
                            break;
                        case 6:
                            wn4 wn4Var2 = new wn4(d81Var.getParentActivity(), null);
                            wn4Var2.setIsSingleCell(true);
                            wn4Var2.setItemsCount(3);
                            wn4Var2.setIgnoreHeightCheck(true);
                            wn4Var2.setViewType(25);
                            wn4Var = wn4Var2;
                            break;
                        case 7:
                            wn4Var = new ksb(context);
                            break;
                        case 8:
                            gsa gsaVar = d81Var.c0;
                            gsaVar.getClass();
                            View ox8Var2 = new ox8((byte) 9, context, gsaVar);
                            ox8Var2.setTag(-33024);
                            ox8Var2.setLayoutParams(new qe9(-1, -1));
                            a81Var = ox8Var2;
                            wn4Var = a81Var;
                            break;
                        case 9:
                            a81 a81Var2 = new a81(this, context);
                            d81Var.X = a81Var2;
                            a81Var2.setTag(-33024);
                            a81Var = a81Var2;
                            wn4Var = a81Var;
                            break;
                        case 10:
                            r71 r71Var = new r71(d81Var, context);
                            d81Var.Y = r71Var;
                            r71Var.setTag(-33024);
                            wn4Var = r71Var;
                            break;
                        case 11:
                            a81Var = new ni2(this.e, 4, 21, false, d81Var.getResourceProvider());
                            wn4Var = a81Var;
                            break;
                        case 12:
                            wn4 wn4Var3 = new wn4(d81Var.getParentActivity(), null);
                            wn4Var3.setIsSingleCell(true);
                            wn4Var3.setItemsCount(1);
                            wn4Var3.setIgnoreHeightCheck(true);
                            wn4Var3.setViewType(26);
                            wn4Var = wn4Var3;
                            break;
                        case 13:
                            v71 v71Var = new v71(d81Var, context);
                            d81Var.Z = v71Var;
                            wn4Var = v71Var;
                            break;
                        case 14:
                            nua nuaVar2 = new nua(context, null);
                            float f = ((int) ((d81Var.I / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.MAX_VALUE);
                            String[] strArr = new String[arrayList.size()];
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                if (((Integer) arrayList.get(i6)).intValue() == 1) {
                                    strArr[i6] = "300 MB";
                                } else if (((Integer) arrayList.get(i6)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i6] = fg6.M0(2131747881, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            nuaVar2.setCallback(new wh0(arrayList, (byte) 23));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(fma.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            nuaVar2.b(indexOf2, null, strArr);
                            wn4Var = nuaVar2;
                            break;
                        default:
                            wn4Var = new atb(context);
                            break;
                    }
                } else {
                    wn4Var = new iub(context);
                }
                return new ef9(wn4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        jv7Var = new vj5(context);
                        break;
                    case 1:
                        jv7Var = new osb(context);
                        break;
                    case 2:
                        jv7Var = new ric(context, 6, 0, false);
                        break;
                    case 3:
                        jv7Var = new qsb(context, null);
                        break;
                    case 4:
                        jv7Var = new atb(context);
                        break;
                    case 5:
                        jv7Var = new iub(context);
                        break;
                    case 6:
                        nvbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        jv7Var = new jv7(this.e, 21, 64, true, nvbVar);
                        break;
                    case 7:
                    default:
                        jv7Var = new ksb(context);
                        break;
                    case 8:
                        ?? ksbVar = new ksb(context);
                        ImageView imageView = new ImageView(context);
                        ksbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        qwb.s(imageView, svb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (fg6.a0) {
                            i3 = 3;
                        }
                        ksbVar.addView(imageView, n0f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        jv7Var = ksbVar;
                        break;
                }
                return new ef9(jv7Var);
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean v;
        fw7 fw7Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        if (bool != null && !bool.booleanValue() && ((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty())) {
                            v = false;
                        } else {
                            v = true;
                        }
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = ef9Var.b();
                    View view = ef9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        fw7Var = (fw7) arrayList3.get(b);
                    } else {
                        fw7Var = null;
                    }
                    if (fw7Var == null || fw7Var.c != 102) {
                        int i2 = ef9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((iub) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((qsb) view).a(null, v);
                                return;
                            }
                            ((osb) view).e(null, v);
                            return;
                        }
                        ((vj5) view).a(null, v);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }
}
