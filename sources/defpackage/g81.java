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
public final class g81 extends na {
    public final byte d;
    public final Context e;
    public final e f;

    public g81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i;
        switch (this.d) {
            case 0:
                i81 i81Var = (i81) this.f;
                if (zf9Var.b() != i81Var.K && (((i = zf9Var.f) != 2 || i81Var.H <= 0 || i81Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = zf9Var.f;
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
                return ((i81) eVar).g0.size();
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
                return ((e81) ((i81) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((xw7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String str;
        btb btbVar;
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
                i81 i81Var = (i81) eVar;
                ArrayList arrayList = i81Var.g0;
                e81 e81Var = (e81) arrayList.get(i);
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            i81Var.z0();
                                            return;
                                        case 10:
                                            w71 w71Var = i81Var.Y;
                                            if (w71Var != null && !i81Var.L) {
                                                long j = i81Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = i81Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = i81Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                w71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ri2 ri2Var = (ri2) view;
                                            int i5 = e81Var.f;
                                            if (i5 < 0) {
                                                z = i81Var.p0();
                                            } else {
                                                z = i81Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = e81Var.d;
                                            int[] iArr = i81Var.V;
                                            int i6 = e81Var.f;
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
                                            spannableString.setSpan(new dgc(am.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = am.j0(e81Var.g, false, false);
                                            if (e81Var.f >= 0 ? !e81Var.j : !i81Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ri2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = e81Var.h;
                                            int i9 = jwb.k7;
                                            mi2 mi2Var = ri2Var.r;
                                            if (mi2Var != null) {
                                                mi2Var.b(i8, i8, i9);
                                            }
                                            if (e81Var.f < 0) {
                                                bool = Boolean.valueOf(i81Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ri2Var.setCollapsed(bool);
                                            if (e81Var.f == -1) {
                                                ri2Var.d(new k1(this, (byte) 29), new t(this, ri2Var, (byte) 27));
                                            } else {
                                                ri2Var.d(null, null);
                                            }
                                            ri2Var.setPad(e81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                btb btbVar2 = (btb) view;
                                f71 f71Var = i81Var.getMessagesController().k4;
                                int i10 = e81Var.c;
                                int size = f71Var.d(((e81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = jh6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = f71.f(f71Var.c(i10));
                                if (((e81) arrayList.get(i)).c == 0) {
                                    btbVar = btbVar2;
                                    btbVar.r(jh6.M0(2131746413, null), f4, true, 2131232159, -11565578, -13276952, true);
                                } else {
                                    btbVar = btbVar2;
                                    if (((e81) arrayList.get(i)).c == 1) {
                                        btbVar.r(jh6.M0(2131749187, null), f4, true, 2131232158, -11154873, -14175180, true);
                                    } else if (((e81) arrayList.get(i)).c == 2) {
                                        btbVar.r(jh6.M0(2131752625, null), f4, true, 2131232157, -1007845, -1996271, true);
                                    } else if (((e81) arrayList.get(i)).c == 3) {
                                        btbVar.r(jh6.M0(2131752621, null), f4, false, 2131232164, -765355, -2148011, false);
                                    }
                                }
                                btbVar.setSubtitle(str);
                                return;
                            }
                            yk5 yk5Var = (yk5) view;
                            yk5Var.setText(((e81) arrayList.get(i)).d);
                            ((e81) arrayList.get(i)).getClass();
                            yk5Var.setTopMargin(15);
                            ((e81) arrayList.get(i)).getClass();
                            yk5Var.setBottomMargin(0);
                            return;
                        }
                        final ndb ndbVar = (ndb) view;
                        boolean z6 = i81Var.L;
                        long j4 = i81Var.e;
                        long j5 = i81Var.H;
                        long j6 = i81Var.J;
                        long j7 = i81Var.I;
                        hl4 hl4Var = ndbVar.J;
                        View view2 = ndbVar.x;
                        TextView textView = ndbVar.n;
                        TextView textView2 = ndbVar.h;
                        TextView textView3 = ndbVar.w;
                        avb avbVar = ndbVar.E;
                        ndbVar.e = z6;
                        TextView textView4 = ndbVar.r;
                        textView4.setText(jh6.a0("TotalDeviceFreeSize", null, 2131743547, am.j0(j6, false, false)));
                        TextView textView5 = ndbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(jh6.a0("TotalDeviceSize", null, 2131743546, am.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            avbVar.setVisibility(8);
                            ndbVar.F = 0.0f;
                            ndbVar.G = 0.0f;
                            if (hl4Var != null) {
                                hl4Var.c(textView3);
                            }
                        } else {
                            if (hl4Var != null) {
                                hl4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                avbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                avbVar.c(jh6.M0(2131752006, null), am.j0(j5, false, false), false, true);
                                textView2.setText(jh6.a0("TelegramCacheSize", null, 2131743818, am.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(jh6.a0("LocalDatabaseSize", null, 2131748496, am.j0(j4, false, false)));
                                view2.setVisibility(8);
                                avbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (ndbVar.F != f6) {
                                ValueAnimator valueAnimator = ndbVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ndbVar.F, f6);
                                ndbVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        ndb ndbVar2 = ndbVar;
                                        ndbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ndbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ndbVar2.invalidate();
                                                return;
                                            default:
                                                ndbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ndbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ndbVar.H.start();
                            }
                            if (ndbVar.G != f7) {
                                ValueAnimator valueAnimator2 = ndbVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ndbVar.G, f7);
                                ndbVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        ndb ndbVar2 = ndbVar;
                                        ndbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ndbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ndbVar2.invalidate();
                                                return;
                                            default:
                                                ndbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ndbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ndbVar.I.start();
                            }
                        }
                        hxb.X(avbVar.getTextView(), jwb.G6, null);
                        ndbVar.requestLayout();
                        return;
                    }
                    ((rtb) view).setText(am.V2(e81Var.e));
                    return;
                }
                avb avbVar2 = (avb) view;
                if (i == i81Var.K) {
                    avbVar2.c(jh6.M0(2131748161, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    xw7 xw7Var = (xw7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((xw7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = zf9Var.f;
                    View view3 = zf9Var.a;
                    switch (i12) {
                        case 0:
                            ((yk5) view3).setText(xw7Var.e);
                            return;
                        case 1:
                            ((ftb) view3).f(String.valueOf(xw7Var.e), xw7Var.i, z3);
                            return;
                        case 2:
                            ((ajc) view3).f(xw7Var.g, null, z3);
                            return;
                        case 3:
                            ((htb) view3).b(xw7Var.h, String.valueOf(xw7Var.e), z3);
                            return;
                        case 4:
                            rtb rtbVar = (rtb) view3;
                            if (xw7Var.e == null) {
                                rtbVar.setFixedSize(12);
                                rtbVar.setText(null);
                                return;
                            }
                            rtbVar.setFixedSize(0);
                            rtbVar.setText(xw7Var.e);
                            return;
                        case 5:
                            ((avb) view3).c(xw7Var.e, xw7Var.f, false, z3);
                            return;
                        case 6:
                            cw7 cw7Var = (cw7) view3;
                            cw7Var.setDrawLine(true);
                            cw7Var.setChecked(xw7Var.i);
                            cw7Var.b(xw7Var.e, xw7Var.f, xw7Var.d, xw7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            btb btbVar3 = (btb) view3;
                            if (xw7Var.d == 0) {
                                btbVar3.g(-1, jwb.p7);
                                btbVar3.k(String.valueOf(xw7Var.e), z3);
                                return;
                            }
                            btbVar3.g(jwb.v6, jwb.u6);
                            btbVar3.o(xw7Var.d, String.valueOf(xw7Var.e), z3);
                            return;
                        case 8:
                            ww7 ww7Var = (ww7) view3;
                            ww7Var.g(jwb.v6, jwb.u6);
                            String str3 = xw7Var.e;
                            if (xw7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = ww7Var.b0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            zr8.t(animate.rotation(f3), r63.h, 340L);
                            ww7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ao4 ao4Var;
        int i2;
        f81 f81Var;
        ewb ewbVar;
        FrameLayout cw7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                i81 i81Var = (i81) eVar;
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
                            pf1 pf1Var = new pf1(220, 255);
                            frameLayout.M = pf1Var;
                            frameLayout.setWillNotDraw(false);
                            pf1Var.k = false;
                            paint.setStrokeWidth(am.M(6.0f));
                            paint2.setStrokeWidth(am.M(6.0f));
                            paint3.setStrokeWidth(am.M(6.0f));
                            paint4.setStrokeWidth(am.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ly8 ly8Var = new ly8((byte) 12, context, frameLayout);
                            frameLayout.f = ly8Var;
                            frameLayout.addView(ly8Var, b1f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, b1f.c(-2.0f, -1));
                            dz8 dz8Var = new dz8(context, (byte) 14);
                            linearLayout.addView(dz8Var, b1f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = jwb.y6;
                            hxb.X(textView, i4, null);
                            String M0 = jh6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                hl4 hl4Var = new hl4(textView);
                                frameLayout.J = hl4Var;
                                hl4Var.L(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(am.M(6.0f));
                            hxb.X(textView5, i4, null);
                            frameLayout.y = jwb.x0(null, jwb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(am.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), vo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(am.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), vo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(am.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(jwb.K(am.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(am.M(6.0f));
                            dz8Var.addView(textView, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView3, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView2, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView5, b1f.c(-2.0f, -2));
                            dz8Var.addView(textView4, b1f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, b1f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            hxb.h(jwb.d7, null, view);
                            avb avbVar = new avb(frameLayout.getContext());
                            frameLayout.E = avbVar;
                            linearLayout.addView(avbVar, b1f.o(-1, -2));
                            ao4Var = frameLayout;
                            break;
                        case 3:
                            ao4Var = new yk5(context);
                            break;
                        case 4:
                            eva evaVar = new eva(context, null);
                            evaVar.setCallback(new ao0((byte) 15));
                            int i5 = uma.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            evaVar.b(i2, null, jh6.G(3, "Days", new Object[0]), jh6.G(1, "Weeks", new Object[0]), jh6.G(1, "Months", new Object[0]), jh6.M0(2131748789, null));
                            ao4Var = evaVar;
                            break;
                        case 5:
                            ao4Var = new h81(i81Var.getParentActivity(), i81Var.getResourceProvider());
                            break;
                        case 6:
                            ao4 ao4Var2 = new ao4(i81Var.getParentActivity(), null);
                            ao4Var2.setIsSingleCell(true);
                            ao4Var2.setItemsCount(3);
                            ao4Var2.setIgnoreHeightCheck(true);
                            ao4Var2.setViewType(25);
                            ao4Var = ao4Var2;
                            break;
                        case 7:
                            ao4Var = new btb(context);
                            break;
                        case 8:
                            vsa vsaVar = i81Var.c0;
                            vsaVar.getClass();
                            View ly8Var2 = new ly8((byte) 9, context, vsaVar);
                            ly8Var2.setTag(-33024);
                            ly8Var2.setLayoutParams(new lf9(-1, -1));
                            f81Var = ly8Var2;
                            ao4Var = f81Var;
                            break;
                        case 9:
                            f81 f81Var2 = new f81(this, context);
                            i81Var.X = f81Var2;
                            f81Var2.setTag(-33024);
                            f81Var = f81Var2;
                            ao4Var = f81Var;
                            break;
                        case 10:
                            w71 w71Var = new w71(i81Var, context);
                            i81Var.Y = w71Var;
                            w71Var.setTag(-33024);
                            ao4Var = w71Var;
                            break;
                        case 11:
                            f81Var = new ri2(this.e, 4, 21, false, i81Var.getResourceProvider());
                            ao4Var = f81Var;
                            break;
                        case 12:
                            ao4 ao4Var3 = new ao4(i81Var.getParentActivity(), null);
                            ao4Var3.setIsSingleCell(true);
                            ao4Var3.setItemsCount(1);
                            ao4Var3.setIgnoreHeightCheck(true);
                            ao4Var3.setViewType(26);
                            ao4Var = ao4Var3;
                            break;
                        case 13:
                            a81 a81Var = new a81(i81Var, context);
                            i81Var.Z = a81Var;
                            ao4Var = a81Var;
                            break;
                        case 14:
                            eva evaVar2 = new eva(context, null);
                            float f = ((int) ((i81Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = jh6.M0(2131747864, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            evaVar2.setCallback(new mh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(uma.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            evaVar2.b(indexOf2, null, strArr);
                            ao4Var = evaVar2;
                            break;
                        default:
                            ao4Var = new rtb(context);
                            break;
                    }
                } else {
                    ao4Var = new avb(context);
                }
                return new zf9(ao4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        cw7Var = new yk5(context);
                        break;
                    case 1:
                        cw7Var = new ftb(context);
                        break;
                    case 2:
                        cw7Var = new ajc(context, 6, 0, false);
                        break;
                    case 3:
                        cw7Var = new htb(context, null);
                        break;
                    case 4:
                        cw7Var = new rtb(context);
                        break;
                    case 5:
                        cw7Var = new avb(context);
                        break;
                    case 6:
                        ewbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        cw7Var = new cw7(this.e, 21, 64, true, ewbVar);
                        break;
                    case 7:
                    default:
                        cw7Var = new btb(context);
                        break;
                    case 8:
                        ?? btbVar = new btb(context);
                        ImageView imageView = new ImageView(context);
                        btbVar.b0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        hxb.s(imageView, jwb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232140);
                        if (jh6.a0) {
                            i3 = 3;
                        }
                        btbVar.addView(imageView, b1f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        cw7Var = btbVar;
                        break;
                }
                return new zf9(cw7Var);
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean v;
        xw7 xw7Var;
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
                    int b = zf9Var.b();
                    View view = zf9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        xw7Var = (xw7) arrayList3.get(b);
                    } else {
                        xw7Var = null;
                    }
                    if (xw7Var == null || xw7Var.c != 102) {
                        int i2 = zf9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((avb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((htb) view).a(null, v);
                                return;
                            }
                            ((ftb) view).e(null, v);
                            return;
                        }
                        ((yk5) view).a(null, v);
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
