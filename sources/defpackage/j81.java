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
    public final boolean D(bh9 bh9Var) {
        int i;
        switch (this.d) {
            case 0:
                l81 l81Var = (l81) this.f;
                if (bh9Var.b() != l81Var.K && (((i = bh9Var.f) != 2 || l81Var.H <= 0 || l81Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = bh9Var.f;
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
                    return ((ux7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2;
        String str;
        pub pubVar;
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
                int i3 = bh9Var.f;
                View view = bh9Var.a;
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
                                            spannableString.setSpan(new whc(bm.o()), 0, spannableString.length(), 33);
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
                                            int i9 = vxb.e7;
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
                                pub pubVar2 = (pub) view;
                                i71 i71Var = l81Var.getMessagesController().k4;
                                int i10 = h81Var.c;
                                int size = i71Var.d(((h81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = fi6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = i71.f(i71Var.c(i10));
                                if (((h81) arrayList.get(i)).c == 0) {
                                    pubVar = pubVar2;
                                    pubVar.r(fi6.M0(2131746397, null), f4, true, 2131232159, -11565578, -13276952, true);
                                } else {
                                    pubVar = pubVar2;
                                    if (((h81) arrayList.get(i)).c == 1) {
                                        pubVar.r(fi6.M0(2131749178, null), f4, true, 2131232158, -11154873, -14175180, true);
                                    } else if (((h81) arrayList.get(i)).c == 2) {
                                        pubVar.r(fi6.M0(2131752625, null), f4, true, 2131232157, -1007845, -1996271, true);
                                    } else if (((h81) arrayList.get(i)).c == 3) {
                                        pubVar.r(fi6.M0(2131752621, null), f4, false, 2131232164, -765355, -2148011, false);
                                    }
                                }
                                pubVar.setSubtitle(str);
                                return;
                            }
                            tl5 tl5Var = (tl5) view;
                            tl5Var.setText(((h81) arrayList.get(i)).d);
                            ((h81) arrayList.get(i)).getClass();
                            tl5Var.setTopMargin(15);
                            ((h81) arrayList.get(i)).getClass();
                            tl5Var.setBottomMargin(0);
                            return;
                        }
                        final zeb zebVar = (zeb) view;
                        boolean z6 = l81Var.L;
                        long j4 = l81Var.e;
                        long j5 = l81Var.H;
                        long j6 = l81Var.J;
                        long j7 = l81Var.I;
                        tl4 tl4Var = zebVar.J;
                        View view2 = zebVar.x;
                        TextView textView = zebVar.n;
                        TextView textView2 = zebVar.h;
                        TextView textView3 = zebVar.w;
                        nwb nwbVar = zebVar.E;
                        zebVar.e = z6;
                        TextView textView4 = zebVar.r;
                        textView4.setText(fi6.a0("TotalDeviceFreeSize", null, 2131743531, bm.j0(j6, false, false)));
                        TextView textView5 = zebVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(fi6.a0("TotalDeviceSize", null, 2131743530, bm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            nwbVar.setVisibility(8);
                            zebVar.F = 0.0f;
                            zebVar.G = 0.0f;
                            if (tl4Var != null) {
                                tl4Var.c(textView3);
                            }
                        } else {
                            if (tl4Var != null) {
                                tl4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                nwbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                nwbVar.c(fi6.M0(2131752006, null), bm.j0(j5, false, false), false, true);
                                textView2.setText(fi6.a0("TelegramCacheSize", null, 2131743802, bm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(fi6.a0("LocalDatabaseSize", null, 2131748487, bm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                nwbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (zebVar.F != f6) {
                                ValueAnimator valueAnimator = zebVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(zebVar.F, f6);
                                zebVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        zeb zebVar2 = zebVar;
                                        zebVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                zebVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                zebVar2.invalidate();
                                                return;
                                            default:
                                                zebVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                zebVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                zebVar.H.start();
                            }
                            if (zebVar.G != f7) {
                                ValueAnimator valueAnimator2 = zebVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zebVar.G, f7);
                                zebVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        zeb zebVar2 = zebVar;
                                        zebVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                zebVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                zebVar2.invalidate();
                                                return;
                                            default:
                                                zebVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                zebVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                zebVar.I.start();
                            }
                        }
                        xyb.X(nwbVar.getTextView(), vxb.A6, null);
                        zebVar.requestLayout();
                        return;
                    }
                    ((fvb) view).setText(bm.V2(h81Var.e));
                    return;
                }
                nwb nwbVar2 = (nwb) view;
                if (i == l81Var.K) {
                    nwbVar2.c(fi6.M0(2131748145, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ux7 ux7Var = (ux7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((ux7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = bh9Var.f;
                    View view3 = bh9Var.a;
                    switch (i12) {
                        case 0:
                            ((tl5) view3).setText(ux7Var.e);
                            return;
                        case 1:
                            ((tub) view3).f(String.valueOf(ux7Var.e), ux7Var.i, z3);
                            return;
                        case 2:
                            ((tkc) view3).f(ux7Var.g, null, z3);
                            return;
                        case 3:
                            ((vub) view3).b(ux7Var.h, String.valueOf(ux7Var.e), z3);
                            return;
                        case 4:
                            fvb fvbVar = (fvb) view3;
                            if (ux7Var.e == null) {
                                fvbVar.setFixedSize(12);
                                fvbVar.setText(null);
                                return;
                            }
                            fvbVar.setFixedSize(0);
                            fvbVar.setText(ux7Var.e);
                            return;
                        case 5:
                            ((nwb) view3).c(ux7Var.e, ux7Var.f, false, z3);
                            return;
                        case 6:
                            zw7 zw7Var = (zw7) view3;
                            zw7Var.setDrawLine(true);
                            zw7Var.setChecked(ux7Var.i);
                            zw7Var.b(ux7Var.e, ux7Var.f, ux7Var.d, ux7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            pub pubVar3 = (pub) view3;
                            if (ux7Var.d == 0) {
                                pubVar3.g(-1, vxb.j7);
                                pubVar3.k(String.valueOf(ux7Var.e), z3);
                                return;
                            }
                            pubVar3.g(vxb.p6, vxb.o6);
                            pubVar3.o(ux7Var.d, String.valueOf(ux7Var.e), z3);
                            return;
                        case 8:
                            tx7 tx7Var = (tx7) view3;
                            tx7Var.g(vxb.p6, vxb.o6);
                            String str3 = ux7Var.e;
                            if (ux7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = tx7Var.b0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            zs8.u(animate.rotation(f3), f73.h, 340L);
                            tx7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        oo4 oo4Var;
        int i2;
        i81 i81Var;
        rxb rxbVar;
        FrameLayout zw7Var;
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
                            lz8 lz8Var = new lz8((byte) 12, context, frameLayout);
                            frameLayout.f = lz8Var;
                            frameLayout.addView(lz8Var, x2f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, x2f.c(-2.0f, -1));
                            e09 e09Var = new e09(context, (byte) 14);
                            linearLayout.addView(e09Var, x2f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = vxb.s6;
                            xyb.X(textView, i4, null);
                            String M0 = fi6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                tl4 tl4Var = new tl4(textView);
                                frameLayout.J = tl4Var;
                                tl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            xyb.X(textView5, i4, null);
                            frameLayout.y = vxb.v0(null, vxb.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            e09Var.addView(textView, x2f.c(-2.0f, -2));
                            e09Var.addView(textView3, x2f.c(-2.0f, -2));
                            e09Var.addView(textView2, x2f.c(-2.0f, -2));
                            e09Var.addView(textView5, x2f.c(-2.0f, -2));
                            e09Var.addView(textView4, x2f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, x2f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            xyb.h(vxb.X6, null, view);
                            nwb nwbVar = new nwb(frameLayout.getContext());
                            frameLayout.E = nwbVar;
                            linearLayout.addView(nwbVar, x2f.o(-1, -2));
                            oo4Var = frameLayout;
                            break;
                        case 3:
                            oo4Var = new tl5(context);
                            break;
                        case 4:
                            mwa mwaVar = new mwa(context, null);
                            mwaVar.setCallback(new ao0((byte) 15));
                            int i5 = doa.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            mwaVar.b(i2, null, fi6.G(3, "Days", new Object[0]), fi6.G(1, "Weeks", new Object[0]), fi6.G(1, "Months", new Object[0]), fi6.M0(2131748780, null));
                            oo4Var = mwaVar;
                            break;
                        case 5:
                            oo4Var = new k81(l81Var.getParentActivity(), l81Var.getResourceProvider());
                            break;
                        case 6:
                            oo4 oo4Var2 = new oo4(l81Var.getParentActivity(), null);
                            oo4Var2.setIsSingleCell(true);
                            oo4Var2.setItemsCount(3);
                            oo4Var2.setIgnoreHeightCheck(true);
                            oo4Var2.setViewType(25);
                            oo4Var = oo4Var2;
                            break;
                        case 7:
                            oo4Var = new pub(context);
                            break;
                        case 8:
                            eua euaVar = l81Var.c0;
                            euaVar.getClass();
                            View lz8Var2 = new lz8((byte) 9, context, euaVar);
                            lz8Var2.setTag(-33024);
                            lz8Var2.setLayoutParams(new ng9(-1, -1));
                            i81Var = lz8Var2;
                            oo4Var = i81Var;
                            break;
                        case 9:
                            i81 i81Var2 = new i81(this, context);
                            l81Var.X = i81Var2;
                            i81Var2.setTag(-33024);
                            i81Var = i81Var2;
                            oo4Var = i81Var;
                            break;
                        case 10:
                            z71 z71Var = new z71(l81Var, context);
                            l81Var.Y = z71Var;
                            z71Var.setTag(-33024);
                            oo4Var = z71Var;
                            break;
                        case 11:
                            i81Var = new dj2(this.e, 4, 21, false, l81Var.getResourceProvider());
                            oo4Var = i81Var;
                            break;
                        case 12:
                            oo4 oo4Var3 = new oo4(l81Var.getParentActivity(), null);
                            oo4Var3.setIsSingleCell(true);
                            oo4Var3.setItemsCount(1);
                            oo4Var3.setIgnoreHeightCheck(true);
                            oo4Var3.setViewType(26);
                            oo4Var = oo4Var3;
                            break;
                        case 13:
                            d81 d81Var = new d81(l81Var, context);
                            l81Var.Z = d81Var;
                            oo4Var = d81Var;
                            break;
                        case 14:
                            mwa mwaVar2 = new mwa(context, null);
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
                                    strArr[i6] = fi6.M0(2131747848, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            mwaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(doa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            mwaVar2.b(indexOf2, null, strArr);
                            oo4Var = mwaVar2;
                            break;
                        default:
                            oo4Var = new fvb(context);
                            break;
                    }
                } else {
                    oo4Var = new nwb(context);
                }
                return new bh9(oo4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        zw7Var = new tl5(context);
                        break;
                    case 1:
                        zw7Var = new tub(context);
                        break;
                    case 2:
                        zw7Var = new tkc(context, 6, 0, false);
                        break;
                    case 3:
                        zw7Var = new vub(context, null);
                        break;
                    case 4:
                        zw7Var = new fvb(context);
                        break;
                    case 5:
                        zw7Var = new nwb(context);
                        break;
                    case 6:
                        rxbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        zw7Var = new zw7(this.e, 21, 64, true, rxbVar);
                        break;
                    case 7:
                    default:
                        zw7Var = new pub(context);
                        break;
                    case 8:
                        ?? pubVar = new pub(context);
                        ImageView imageView = new ImageView(context);
                        pubVar.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        xyb.s(imageView, vxb.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232140);
                        if (fi6.a0) {
                            i3 = 3;
                        }
                        pubVar.addView(imageView, x2f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        zw7Var = pubVar;
                        break;
                }
                return new bh9(zw7Var);
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean v;
        ux7 ux7Var;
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
                    int b = bh9Var.b();
                    View view = bh9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        ux7Var = (ux7) arrayList3.get(b);
                    } else {
                        ux7Var = null;
                    }
                    if (ux7Var == null || ux7Var.c != 102) {
                        int i2 = bh9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((nwb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((vub) view).a(null, v);
                                return;
                            }
                            ((tub) view).e(null, v);
                            return;
                        }
                        ((tl5) view).a(null, v);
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
