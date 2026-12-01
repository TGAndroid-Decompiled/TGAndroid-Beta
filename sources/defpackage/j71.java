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
public final class j71 extends ka {
    public final byte d;
    public final Context e;
    public final e f;

    public j71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i;
        switch (this.d) {
            case 0:
                l71 l71Var = (l71) this.f;
                if (yc9Var.b() != l71Var.K && (((i = yc9Var.f) != 2 || l71Var.H <= 0 || l71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = yc9Var.f;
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
                return ((l71) eVar).g0.size();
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
                return ((h71) ((l71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((xt7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        String str;
        vpb vpbVar;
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
                l71 l71Var = (l71) eVar;
                ArrayList arrayList = l71Var.g0;
                h71 h71Var = (h71) arrayList.get(i);
                int i3 = yc9Var.f;
                View view = yc9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            l71Var.x0();
                                            return;
                                        case 10:
                                            z61 z61Var = l71Var.Y;
                                            if (z61Var != null && !l71Var.L) {
                                                long j = l71Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = l71Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = l71Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                z61Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            vh2 vh2Var = (vh2) view;
                                            int i5 = h71Var.f;
                                            if (i5 < 0) {
                                                z = l71Var.n0();
                                            } else {
                                                z = l71Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = h71Var.d;
                                            int[] iArr = l71Var.V;
                                            int i6 = h71Var.f;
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
                                            spannableString.setSpan(new cdc(gl.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = gl.j0(h71Var.g, false, false);
                                            if (h71Var.f >= 0 ? !h71Var.j : !l71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            vh2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = h71Var.h;
                                            int i9 = ctb.k7;
                                            qh2 qh2Var = vh2Var.r;
                                            if (qh2Var != null) {
                                                qh2Var.b(i8, i8, i9);
                                            }
                                            if (h71Var.f < 0) {
                                                bool = Boolean.valueOf(l71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            vh2Var.setCollapsed(bool);
                                            if (h71Var.f == -1) {
                                                vh2Var.d(new k1(this, (byte) 28), new t(this, vh2Var, (byte) 27));
                                            } else {
                                                vh2Var.d(null, null);
                                            }
                                            vh2Var.setPad(h71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                vpb vpbVar2 = (vpb) view;
                                i61 i61Var = l71Var.getMessagesController().i4;
                                int i10 = h71Var.c;
                                int size = i61Var.d(((h71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = ve6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = i61.f(i61Var.c(i10));
                                if (((h71) arrayList.get(i)).c == 0) {
                                    vpbVar = vpbVar2;
                                    vpbVar.r(ve6.M0(2131746474, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    vpbVar = vpbVar2;
                                    if (((h71) arrayList.get(i)).c == 1) {
                                        vpbVar.r(ve6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((h71) arrayList.get(i)).c == 2) {
                                        vpbVar.r(ve6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((h71) arrayList.get(i)).c == 3) {
                                        vpbVar.r(ve6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                vpbVar.setSubtitle(str);
                                return;
                            }
                            mi5 mi5Var = (mi5) view;
                            mi5Var.setText(((h71) arrayList.get(i)).d);
                            ((h71) arrayList.get(i)).getClass();
                            mi5Var.setTopMargin(15);
                            ((h71) arrayList.get(i)).getClass();
                            mi5Var.setBottomMargin(0);
                            return;
                        }
                        final fab fabVar = (fab) view;
                        boolean z6 = l71Var.L;
                        long j4 = l71Var.e;
                        long j5 = l71Var.H;
                        long j6 = l71Var.J;
                        long j7 = l71Var.I;
                        wj4 wj4Var = fabVar.J;
                        View view2 = fabVar.x;
                        TextView textView = fabVar.n;
                        TextView textView2 = fabVar.h;
                        TextView textView3 = fabVar.w;
                        trb trbVar = fabVar.E;
                        fabVar.e = z6;
                        TextView textView4 = fabVar.r;
                        textView4.setText(ve6.a0("TotalDeviceFreeSize", null, 2131743620, gl.j0(j6, false, false)));
                        TextView textView5 = fabVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(ve6.a0("TotalDeviceSize", null, 2131743619, gl.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            trbVar.setVisibility(8);
                            fabVar.F = 0.0f;
                            fabVar.G = 0.0f;
                            if (wj4Var != null) {
                                wj4Var.e(textView3);
                            }
                        } else {
                            if (wj4Var != null) {
                                wj4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                trbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                trbVar.c(ve6.M0(2131752004, null), gl.j0(j5, false, false), false, true);
                                textView2.setText(ve6.a0("TelegramCacheSize", null, 2131743891, gl.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(ve6.a0("LocalDatabaseSize", null, 2131748515, gl.j0(j4, false, false)));
                                view2.setVisibility(8);
                                trbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (fabVar.F != f6) {
                                ValueAnimator valueAnimator = fabVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(fabVar.F, f6);
                                fabVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        fab fabVar2 = fabVar;
                                        fabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                fabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                fabVar2.invalidate();
                                                return;
                                            default:
                                                fabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                fabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                fabVar.H.start();
                            }
                            if (fabVar.G != f7) {
                                ValueAnimator valueAnimator2 = fabVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fabVar.G, f7);
                                fabVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        fab fabVar2 = fabVar;
                                        fabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                fabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                fabVar2.invalidate();
                                                return;
                                            default:
                                                fabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                fabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                fabVar.I.start();
                            }
                        }
                        aub.X(trbVar.getTextView(), ctb.G6, null);
                        fabVar.requestLayout();
                        return;
                    }
                    ((lqb) view).setText(gl.T2(h71Var.e));
                    return;
                }
                trb trbVar2 = (trb) view;
                if (i == l71Var.K) {
                    trbVar2.c(ve6.M0(2131748180, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    xt7 xt7Var = (xt7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((xt7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = yc9Var.f;
                    View view3 = yc9Var.a;
                    switch (i12) {
                        case 0:
                            ((mi5) view3).setText(xt7Var.e);
                            return;
                        case 1:
                            ((zpb) view3).f(String.valueOf(xt7Var.e), xt7Var.i, z3);
                            return;
                        case 2:
                            ((yfc) view3).f(xt7Var.g, null, z3);
                            return;
                        case 3:
                            ((bqb) view3).b(xt7Var.h, String.valueOf(xt7Var.e), z3);
                            return;
                        case 4:
                            lqb lqbVar = (lqb) view3;
                            if (xt7Var.e == null) {
                                lqbVar.setFixedSize(12);
                                lqbVar.setText(null);
                                return;
                            }
                            lqbVar.setFixedSize(0);
                            lqbVar.setText(xt7Var.e);
                            return;
                        case 5:
                            ((trb) view3).c(xt7Var.e, xt7Var.f, false, z3);
                            return;
                        case 6:
                            zs7 zs7Var = (zs7) view3;
                            zs7Var.setDrawLine(true);
                            zs7Var.setChecked(xt7Var.i);
                            zs7Var.b(xt7Var.e, xt7Var.f, xt7Var.d, xt7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            vpb vpbVar3 = (vpb) view3;
                            if (xt7Var.d == 0) {
                                vpbVar3.g(-1, ctb.p7);
                                vpbVar3.k(String.valueOf(xt7Var.e), z3);
                                return;
                            }
                            vpbVar3.g(ctb.v6, ctb.u6);
                            vpbVar3.o(xt7Var.d, String.valueOf(xt7Var.e), z3);
                            return;
                        case 8:
                            wt7 wt7Var = (wt7) view3;
                            wt7Var.g(ctb.v6, ctb.u6);
                            String str3 = xt7Var.e;
                            if (xt7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = wt7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            yo8.t(animate.rotation(f3), q53.h, 340L);
                            wt7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm4 sm4Var;
        int i2;
        i71 i71Var;
        ysb ysbVar;
        FrameLayout zs7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                l71 l71Var = (l71) eVar;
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
                            te1 te1Var = new te1(220, 255);
                            frameLayout.M = te1Var;
                            frameLayout.setWillNotDraw(false);
                            te1Var.k = false;
                            paint.setStrokeWidth(gl.M(6.0f));
                            paint2.setStrokeWidth(gl.M(6.0f));
                            paint3.setStrokeWidth(gl.M(6.0f));
                            paint4.setStrokeWidth(gl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            hv8 hv8Var = new hv8((byte) 12, context, frameLayout);
                            frameLayout.f = hv8Var;
                            frameLayout.addView(hv8Var, uxe.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, uxe.c(-2.0f, -1));
                            aw8 aw8Var = new aw8(context, (byte) 14);
                            linearLayout.addView(aw8Var, uxe.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = ctb.y6;
                            aub.X(textView, i4, null);
                            String M0 = ve6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                wj4 wj4Var = new wj4(textView);
                                frameLayout.J = wj4Var;
                                wj4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            aub.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            aub.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            aub.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            aub.X(textView5, i4, null);
                            frameLayout.y = ctb.w0(null, ctb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(ctb.K(gl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(ctb.K(gl.M(10.0f), yn2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(ctb.K(gl.M(10.0f), yn2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(ctb.K(gl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            aw8Var.addView(textView, uxe.c(-2.0f, -2));
                            aw8Var.addView(textView3, uxe.c(-2.0f, -2));
                            aw8Var.addView(textView2, uxe.c(-2.0f, -2));
                            aw8Var.addView(textView5, uxe.c(-2.0f, -2));
                            aw8Var.addView(textView4, uxe.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, uxe.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            aub.h(ctb.d7, null, view);
                            trb trbVar = new trb(frameLayout.getContext());
                            frameLayout.E = trbVar;
                            linearLayout.addView(trbVar, uxe.o(-1, -2));
                            sm4Var = frameLayout;
                            break;
                        case 3:
                            sm4Var = new mi5(context);
                            break;
                        case 4:
                            yra yraVar = new yra(context, null);
                            yraVar.setCallback(new cn0((byte) 15));
                            int i5 = vja.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            yraVar.b(i2, null, ve6.G(3, "Days", new Object[0]), ve6.G(1, "Weeks", new Object[0]), ve6.G(1, "Months", new Object[0]), ve6.M0(2131748805, null));
                            sm4Var = yraVar;
                            break;
                        case 5:
                            sm4Var = new k71(l71Var.getParentActivity(), l71Var.getResourceProvider());
                            break;
                        case 6:
                            sm4 sm4Var2 = new sm4(l71Var.getParentActivity(), null);
                            sm4Var2.setIsSingleCell(true);
                            sm4Var2.setItemsCount(3);
                            sm4Var2.setIgnoreHeightCheck(true);
                            sm4Var2.setViewType(25);
                            sm4Var = sm4Var2;
                            break;
                        case 7:
                            sm4Var = new vpb(context);
                            break;
                        case 8:
                            wpa wpaVar = l71Var.c0;
                            wpaVar.getClass();
                            View hv8Var2 = new hv8((byte) 8, context, wpaVar);
                            hv8Var2.setTag(-33024);
                            hv8Var2.setLayoutParams(new kc9(-1, -1));
                            i71Var = hv8Var2;
                            sm4Var = i71Var;
                            break;
                        case 9:
                            i71 i71Var2 = new i71(this, context);
                            l71Var.X = i71Var2;
                            i71Var2.setTag(-33024);
                            i71Var = i71Var2;
                            sm4Var = i71Var;
                            break;
                        case 10:
                            z61 z61Var = new z61(l71Var, context);
                            l71Var.Y = z61Var;
                            z61Var.setTag(-33024);
                            sm4Var = z61Var;
                            break;
                        case 11:
                            i71Var = new vh2(this.e, 4, 21, false, l71Var.getResourceProvider());
                            sm4Var = i71Var;
                            break;
                        case 12:
                            sm4 sm4Var3 = new sm4(l71Var.getParentActivity(), null);
                            sm4Var3.setIsSingleCell(true);
                            sm4Var3.setItemsCount(1);
                            sm4Var3.setIgnoreHeightCheck(true);
                            sm4Var3.setViewType(26);
                            sm4Var = sm4Var3;
                            break;
                        case 13:
                            d71 d71Var = new d71(l71Var, context);
                            l71Var.Z = d71Var;
                            sm4Var = d71Var;
                            break;
                        case 14:
                            yra yraVar2 = new yra(context, null);
                            float f = ((int) ((l71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = ve6.M0(2131747925, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            yraVar2.setCallback(new ng0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(vja.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            yraVar2.b(indexOf2, null, strArr);
                            sm4Var = yraVar2;
                            break;
                        default:
                            sm4Var = new lqb(context);
                            break;
                    }
                } else {
                    sm4Var = new trb(context);
                }
                return new yc9(sm4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        zs7Var = new mi5(context);
                        break;
                    case 1:
                        zs7Var = new zpb(context);
                        break;
                    case 2:
                        zs7Var = new yfc(context, 6, 0, false);
                        break;
                    case 3:
                        zs7Var = new bqb(context, null);
                        break;
                    case 4:
                        zs7Var = new lqb(context);
                        break;
                    case 5:
                        zs7Var = new trb(context);
                        break;
                    case 6:
                        ysbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        zs7Var = new zs7(this.e, 21, 64, true, ysbVar);
                        break;
                    case 7:
                    default:
                        zs7Var = new vpb(context);
                        break;
                    case 8:
                        ?? vpbVar = new vpb(context);
                        ImageView imageView = new ImageView(context);
                        vpbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        aub.s(imageView, ctb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (ve6.a0) {
                            i3 = 3;
                        }
                        vpbVar.addView(imageView, uxe.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        zs7Var = vpbVar;
                        break;
                }
                return new yc9(zs7Var);
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean v;
        xt7 xt7Var;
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
                    int b = yc9Var.b();
                    View view = yc9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        xt7Var = (xt7) arrayList3.get(b);
                    } else {
                        xt7Var = null;
                    }
                    if (xt7Var == null || xt7Var.c != 102) {
                        int i2 = yc9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((trb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((bqb) view).a(null, v);
                                return;
                            }
                            ((zpb) view).e(null, v);
                            return;
                        }
                        ((mi5) view).a(null, v);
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
