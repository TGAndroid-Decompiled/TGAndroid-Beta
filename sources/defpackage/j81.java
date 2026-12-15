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
public final class j81 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public j81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i;
        switch (this.d) {
            case 0:
                l81 l81Var = (l81) this.f;
                if (hh9Var.b() != l81Var.K && (((i = hh9Var.f) != 2 || l81Var.H <= 0 || l81Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = hh9Var.f;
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
                return ((l81) eVar).g0.size();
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
                return ((h81) ((l81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ay7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        String str;
        avb avbVar;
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
                l81 l81Var = (l81) eVar;
                ArrayList arrayList = l81Var.g0;
                h81 h81Var = (h81) arrayList.get(i);
                int i3 = hh9Var.f;
                View view = hh9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            l81Var.z0();
                                            return;
                                        case 10:
                                            z71 z71Var = l81Var.Y;
                                            if (z71Var != null && !l81Var.L) {
                                                long j = l81Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = l81Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = l81Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                z71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            dj2 dj2Var = (dj2) view;
                                            int i5 = h81Var.f;
                                            if (i5 < 0) {
                                                z = l81Var.p0();
                                            } else {
                                                z = l81Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = h81Var.d;
                                            int[] iArr = l81Var.V;
                                            int i6 = h81Var.f;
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
                                            spannableString.setSpan(new hic(bm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = bm.j0(h81Var.g, false, false);
                                            if (h81Var.f >= 0 ? !h81Var.j : !l81Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            dj2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = h81Var.h;
                                            int i9 = gyb.e7;
                                            yi2 yi2Var = dj2Var.r;
                                            if (yi2Var != null) {
                                                yi2Var.b(i8, i8, i9);
                                            }
                                            if (h81Var.f < 0) {
                                                bool = Boolean.valueOf(l81Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            dj2Var.setCollapsed(bool);
                                            if (h81Var.f == -1) {
                                                dj2Var.d(new k1(this, (byte) 29), new t(this, dj2Var, (byte) 27));
                                            } else {
                                                dj2Var.d(null, null);
                                            }
                                            dj2Var.setPad(h81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                avb avbVar2 = (avb) view;
                                i71 i71Var = l81Var.getMessagesController().k4;
                                int i10 = h81Var.c;
                                int size = i71Var.d(((h81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = ki6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = i71.f(i71Var.c(i10));
                                if (((h81) arrayList.get(i)).c == 0) {
                                    avbVar = avbVar2;
                                    avbVar.r(ki6.M0(2131746397, null), f4, true, 2131232159, -11565578, -13276952, true);
                                } else {
                                    avbVar = avbVar2;
                                    if (((h81) arrayList.get(i)).c == 1) {
                                        avbVar.r(ki6.M0(2131749178, null), f4, true, 2131232158, -11154873, -14175180, true);
                                    } else if (((h81) arrayList.get(i)).c == 2) {
                                        avbVar.r(ki6.M0(2131752625, null), f4, true, 2131232157, -1007845, -1996271, true);
                                    } else if (((h81) arrayList.get(i)).c == 3) {
                                        avbVar.r(ki6.M0(2131752621, null), f4, false, 2131232164, -765355, -2148011, false);
                                    }
                                }
                                avbVar.setSubtitle(str);
                                return;
                            }
                            yl5 yl5Var = (yl5) view;
                            yl5Var.setText(((h81) arrayList.get(i)).d);
                            ((h81) arrayList.get(i)).getClass();
                            yl5Var.setTopMargin(15);
                            ((h81) arrayList.get(i)).getClass();
                            yl5Var.setBottomMargin(0);
                            return;
                        }
                        final gfb gfbVar = (gfb) view;
                        boolean z6 = l81Var.L;
                        long j4 = l81Var.e;
                        long j5 = l81Var.H;
                        long j6 = l81Var.J;
                        long j7 = l81Var.I;
                        wl4 wl4Var = gfbVar.J;
                        View view2 = gfbVar.x;
                        TextView textView = gfbVar.n;
                        TextView textView2 = gfbVar.h;
                        TextView textView3 = gfbVar.w;
                        ywb ywbVar = gfbVar.E;
                        gfbVar.e = z6;
                        TextView textView4 = gfbVar.r;
                        textView4.setText(ki6.a0("TotalDeviceFreeSize", null, 2131743531, bm.j0(j6, false, false)));
                        TextView textView5 = gfbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(ki6.a0("TotalDeviceSize", null, 2131743530, bm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            ywbVar.setVisibility(8);
                            gfbVar.F = 0.0f;
                            gfbVar.G = 0.0f;
                            if (wl4Var != null) {
                                wl4Var.c(textView3);
                            }
                        } else {
                            if (wl4Var != null) {
                                wl4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                ywbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                ywbVar.c(ki6.M0(2131752006, null), bm.j0(j5, false, false), false, true);
                                textView2.setText(ki6.a0("TelegramCacheSize", null, 2131743802, bm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(ki6.a0("LocalDatabaseSize", null, 2131748487, bm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                ywbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (gfbVar.F != f6) {
                                ValueAnimator valueAnimator = gfbVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(gfbVar.F, f6);
                                gfbVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        gfb gfbVar2 = gfbVar;
                                        gfbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                gfbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                gfbVar2.invalidate();
                                                return;
                                            default:
                                                gfbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                gfbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                gfbVar.H.start();
                            }
                            if (gfbVar.G != f7) {
                                ValueAnimator valueAnimator2 = gfbVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gfbVar.G, f7);
                                gfbVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        gfb gfbVar2 = gfbVar;
                                        gfbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                gfbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                gfbVar2.invalidate();
                                                return;
                                            default:
                                                gfbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                gfbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                gfbVar.I.start();
                            }
                        }
                        izb.X(ywbVar.getTextView(), gyb.A6, null);
                        gfbVar.requestLayout();
                        return;
                    }
                    ((qvb) view).setText(bm.V2(h81Var.e));
                    return;
                }
                ywb ywbVar2 = (ywb) view;
                if (i == l81Var.K) {
                    ywbVar2.c(ki6.M0(2131748145, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ay7 ay7Var = (ay7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((ay7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = hh9Var.f;
                    View view3 = hh9Var.a;
                    switch (i12) {
                        case 0:
                            ((yl5) view3).setText(ay7Var.e);
                            return;
                        case 1:
                            ((evb) view3).f(String.valueOf(ay7Var.e), ay7Var.i, z3);
                            return;
                        case 2:
                            ((elc) view3).f(ay7Var.g, null, z3);
                            return;
                        case 3:
                            ((gvb) view3).b(ay7Var.h, String.valueOf(ay7Var.e), z3);
                            return;
                        case 4:
                            qvb qvbVar = (qvb) view3;
                            if (ay7Var.e == null) {
                                qvbVar.setFixedSize(12);
                                qvbVar.setText(null);
                                return;
                            }
                            qvbVar.setFixedSize(0);
                            qvbVar.setText(ay7Var.e);
                            return;
                        case 5:
                            ((ywb) view3).c(ay7Var.e, ay7Var.f, false, z3);
                            return;
                        case 6:
                            fx7 fx7Var = (fx7) view3;
                            fx7Var.setDrawLine(true);
                            fx7Var.setChecked(ay7Var.i);
                            fx7Var.b(ay7Var.e, ay7Var.f, ay7Var.d, ay7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            avb avbVar3 = (avb) view3;
                            if (ay7Var.d == 0) {
                                avbVar3.g(-1, gyb.j7);
                                avbVar3.k(String.valueOf(ay7Var.e), z3);
                                return;
                            }
                            avbVar3.g(gyb.p6, gyb.o6);
                            avbVar3.o(ay7Var.d, String.valueOf(ay7Var.e), z3);
                            return;
                        case 8:
                            zx7 zx7Var = (zx7) view3;
                            zx7Var.g(gyb.p6, gyb.o6);
                            String str3 = ay7Var.e;
                            if (ay7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = zx7Var.b0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            ft8.u(animate.rotation(f3), f73.h, 340L);
                            zx7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ro4 ro4Var;
        int i2;
        i81 i81Var;
        cyb cybVar;
        FrameLayout fx7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                l81 l81Var = (l81) eVar;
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
                            tf1 tf1Var = new tf1(220, 255);
                            frameLayout.M = tf1Var;
                            frameLayout.setWillNotDraw(false);
                            tf1Var.k = false;
                            paint.setStrokeWidth(bm.M(6.0f));
                            paint2.setStrokeWidth(bm.M(6.0f));
                            paint3.setStrokeWidth(bm.M(6.0f));
                            paint4.setStrokeWidth(bm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            sz8 sz8Var = new sz8((byte) 12, context, frameLayout);
                            frameLayout.f = sz8Var;
                            frameLayout.addView(sz8Var, l3f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, l3f.c(-2.0f, -1));
                            m09 m09Var = new m09(context, (byte) 14);
                            linearLayout.addView(m09Var, l3f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = gyb.s6;
                            izb.X(textView, i4, null);
                            String M0 = ki6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                wl4 wl4Var = new wl4(textView);
                                frameLayout.J = wl4Var;
                                wl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            izb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            izb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            izb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            izb.X(textView5, i4, null);
                            frameLayout.y = gyb.v0(null, gyb.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), hp2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), hp2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            m09Var.addView(textView, l3f.c(-2.0f, -2));
                            m09Var.addView(textView3, l3f.c(-2.0f, -2));
                            m09Var.addView(textView2, l3f.c(-2.0f, -2));
                            m09Var.addView(textView5, l3f.c(-2.0f, -2));
                            m09Var.addView(textView4, l3f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, l3f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            izb.h(gyb.X6, null, view);
                            ywb ywbVar = new ywb(frameLayout.getContext());
                            frameLayout.E = ywbVar;
                            linearLayout.addView(ywbVar, l3f.o(-1, -2));
                            ro4Var = frameLayout;
                            break;
                        case 3:
                            ro4Var = new yl5(context);
                            break;
                        case 4:
                            swa swaVar = new swa(context, null);
                            swaVar.setCallback(new ao0((byte) 15));
                            int i5 = joa.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            swaVar.b(i2, null, ki6.G(3, "Days", new Object[0]), ki6.G(1, "Weeks", new Object[0]), ki6.G(1, "Months", new Object[0]), ki6.M0(2131748780, null));
                            ro4Var = swaVar;
                            break;
                        case 5:
                            ro4Var = new k81(l81Var.getParentActivity(), l81Var.getResourceProvider());
                            break;
                        case 6:
                            ro4 ro4Var2 = new ro4(l81Var.getParentActivity(), null);
                            ro4Var2.setIsSingleCell(true);
                            ro4Var2.setItemsCount(3);
                            ro4Var2.setIgnoreHeightCheck(true);
                            ro4Var2.setViewType(25);
                            ro4Var = ro4Var2;
                            break;
                        case 7:
                            ro4Var = new avb(context);
                            break;
                        case 8:
                            kua kuaVar = l81Var.c0;
                            kuaVar.getClass();
                            View sz8Var2 = new sz8((byte) 9, context, kuaVar);
                            sz8Var2.setTag(-33024);
                            sz8Var2.setLayoutParams(new tg9(-1, -1));
                            i81Var = sz8Var2;
                            ro4Var = i81Var;
                            break;
                        case 9:
                            i81 i81Var2 = new i81(this, context);
                            l81Var.X = i81Var2;
                            i81Var2.setTag(-33024);
                            i81Var = i81Var2;
                            ro4Var = i81Var;
                            break;
                        case 10:
                            z71 z71Var = new z71(l81Var, context);
                            l81Var.Y = z71Var;
                            z71Var.setTag(-33024);
                            ro4Var = z71Var;
                            break;
                        case 11:
                            i81Var = new dj2(this.e, 4, 21, false, l81Var.getResourceProvider());
                            ro4Var = i81Var;
                            break;
                        case 12:
                            ro4 ro4Var3 = new ro4(l81Var.getParentActivity(), null);
                            ro4Var3.setIsSingleCell(true);
                            ro4Var3.setItemsCount(1);
                            ro4Var3.setIgnoreHeightCheck(true);
                            ro4Var3.setViewType(26);
                            ro4Var = ro4Var3;
                            break;
                        case 13:
                            d81 d81Var = new d81(l81Var, context);
                            l81Var.Z = d81Var;
                            ro4Var = d81Var;
                            break;
                        case 14:
                            swa swaVar2 = new swa(context, null);
                            float f = ((int) ((l81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = ki6.M0(2131747848, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            swaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(joa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            swaVar2.b(indexOf2, null, strArr);
                            ro4Var = swaVar2;
                            break;
                        default:
                            ro4Var = new qvb(context);
                            break;
                    }
                } else {
                    ro4Var = new ywb(context);
                }
                return new hh9(ro4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        fx7Var = new yl5(context);
                        break;
                    case 1:
                        fx7Var = new evb(context);
                        break;
                    case 2:
                        fx7Var = new elc(context, 6, 0, false);
                        break;
                    case 3:
                        fx7Var = new gvb(context, null);
                        break;
                    case 4:
                        fx7Var = new qvb(context);
                        break;
                    case 5:
                        fx7Var = new ywb(context);
                        break;
                    case 6:
                        cybVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        fx7Var = new fx7(this.e, 21, 64, true, cybVar);
                        break;
                    case 7:
                    default:
                        fx7Var = new avb(context);
                        break;
                    case 8:
                        ?? avbVar = new avb(context);
                        ImageView imageView = new ImageView(context);
                        avbVar.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        izb.s(imageView, gyb.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232140);
                        if (ki6.a0) {
                            i3 = 3;
                        }
                        avbVar.addView(imageView, l3f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        fx7Var = avbVar;
                        break;
                }
                return new hh9(fx7Var);
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean v;
        ay7 ay7Var;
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
                    int b = hh9Var.b();
                    View view = hh9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        ay7Var = (ay7) arrayList3.get(b);
                    } else {
                        ay7Var = null;
                    }
                    if (ay7Var == null || ay7Var.c != 102) {
                        int i2 = hh9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((ywb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((gvb) view).a(null, v);
                                return;
                            }
                            ((evb) view).e(null, v);
                            return;
                        }
                        ((yl5) view).a(null, v);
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
