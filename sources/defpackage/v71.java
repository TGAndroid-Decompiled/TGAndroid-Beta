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
public final class v71 extends la {
    public final byte d;
    public final Context e;
    public final e f;

    public v71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i;
        switch (this.d) {
            case 0:
                x71 x71Var = (x71) this.f;
                if (od9Var.b() != x71Var.K && (((i = od9Var.f) != 2 || x71Var.H <= 0 || x71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = od9Var.f;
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
                return ((x71) eVar).g0.size();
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
                return ((t71) ((x71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList.size()) {
                    return ((nu7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        String str;
        pqb pqbVar;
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
                x71 x71Var = (x71) eVar;
                ArrayList arrayList = x71Var.g0;
                t71 t71Var = (t71) arrayList.get(i);
                int i3 = od9Var.f;
                View view = od9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            x71Var.y0();
                                            return;
                                        case 10:
                                            l71 l71Var = x71Var.Y;
                                            if (l71Var != null && !x71Var.L) {
                                                long j = x71Var.H;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = x71Var.I;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = x71Var.J;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                l71Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ii2 ii2Var = (ii2) view;
                                            int i5 = t71Var.f;
                                            if (i5 < 0) {
                                                z = x71Var.o0();
                                            } else {
                                                z = x71Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = t71Var.d;
                                            int[] iArr = x71Var.V;
                                            int i6 = t71Var.f;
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
                                            spannableString.setSpan(new ydc(ol.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = ol.j0(t71Var.g, false, false);
                                            if (t71Var.f >= 0 ? !t71Var.j : !x71Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ii2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = t71Var.h;
                                            int i9 = wtb.k7;
                                            di2 di2Var = ii2Var.r;
                                            if (di2Var != null) {
                                                di2Var.b(i8, i8, i9);
                                            }
                                            if (t71Var.f < 0) {
                                                bool = Boolean.valueOf(x71Var.M);
                                            } else {
                                                bool = null;
                                            }
                                            ii2Var.setCollapsed(bool);
                                            if (t71Var.f == -1) {
                                                ii2Var.d(new k1(this, (byte) 28), new t(this, ii2Var, (byte) 27));
                                            } else {
                                                ii2Var.d(null, null);
                                            }
                                            ii2Var.setPad(t71Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                pqb pqbVar2 = (pqb) view;
                                u61 u61Var = x71Var.getMessagesController().i4;
                                int i10 = t71Var.c;
                                int size = u61Var.d(((t71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = of6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = u61.f(u61Var.c(i10));
                                if (((t71) arrayList.get(i)).c == 0) {
                                    pqbVar = pqbVar2;
                                    pqbVar.r(of6.M0(2131746469, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    pqbVar = pqbVar2;
                                    if (((t71) arrayList.get(i)).c == 1) {
                                        pqbVar.r(of6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((t71) arrayList.get(i)).c == 2) {
                                        pqbVar.r(of6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((t71) arrayList.get(i)).c == 3) {
                                        pqbVar.r(of6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                pqbVar.setSubtitle(str);
                                return;
                            }
                            fj5 fj5Var = (fj5) view;
                            fj5Var.setText(((t71) arrayList.get(i)).d);
                            ((t71) arrayList.get(i)).getClass();
                            fj5Var.setTopMargin(15);
                            ((t71) arrayList.get(i)).getClass();
                            fj5Var.setBottomMargin(0);
                            return;
                        }
                        final yab yabVar = (yab) view;
                        boolean z6 = x71Var.L;
                        long j4 = x71Var.e;
                        long j5 = x71Var.H;
                        long j6 = x71Var.J;
                        long j7 = x71Var.I;
                        pk4 pk4Var = yabVar.J;
                        View view2 = yabVar.x;
                        TextView textView = yabVar.n;
                        TextView textView2 = yabVar.h;
                        TextView textView3 = yabVar.w;
                        nsb nsbVar = yabVar.E;
                        yabVar.e = z6;
                        TextView textView4 = yabVar.r;
                        textView4.setText(of6.a0("TotalDeviceFreeSize", null, 2131743614, ol.j0(j6, false, false)));
                        TextView textView5 = yabVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(of6.a0("TotalDeviceSize", null, 2131743613, ol.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            nsbVar.setVisibility(8);
                            yabVar.F = 0.0f;
                            yabVar.G = 0.0f;
                            if (pk4Var != null) {
                                pk4Var.e(textView3);
                            }
                        } else {
                            if (pk4Var != null) {
                                pk4Var.F(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                nsbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                nsbVar.c(of6.M0(2131752004, null), ol.j0(j5, false, false), false, true);
                                textView2.setText(of6.a0("TelegramCacheSize", null, 2131743885, ol.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(of6.a0("LocalDatabaseSize", null, 2131748512, ol.j0(j4, false, false)));
                                view2.setVisibility(8);
                                nsbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (yabVar.F != f6) {
                                ValueAnimator valueAnimator = yabVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(yabVar.F, f6);
                                yabVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        yab yabVar2 = yabVar;
                                        yabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                yabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                yabVar2.invalidate();
                                                return;
                                            default:
                                                yabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                yabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                yabVar.H.start();
                            }
                            if (yabVar.G != f7) {
                                ValueAnimator valueAnimator2 = yabVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yabVar.G, f7);
                                yabVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        yab yabVar2 = yabVar;
                                        yabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                yabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                yabVar2.invalidate();
                                                return;
                                            default:
                                                yabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                yabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                yabVar.I.start();
                            }
                        }
                        uub.X(nsbVar.getTextView(), wtb.G6, null);
                        yabVar.requestLayout();
                        return;
                    }
                    ((frb) view).setText(ol.T2(t71Var.e));
                    return;
                }
                nsb nsbVar2 = (nsb) view;
                if (i == x71Var.K) {
                    nsbVar2.c(of6.M0(2131748177, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    nu7 nu7Var = (nu7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((nu7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = od9Var.f;
                    View view3 = od9Var.a;
                    switch (i12) {
                        case 0:
                            ((fj5) view3).setText(nu7Var.e);
                            return;
                        case 1:
                            ((tqb) view3).f(String.valueOf(nu7Var.e), nu7Var.i, z3);
                            return;
                        case 2:
                            ((ugc) view3).f(nu7Var.g, null, z3);
                            return;
                        case 3:
                            ((vqb) view3).b(nu7Var.h, String.valueOf(nu7Var.e), z3);
                            return;
                        case 4:
                            frb frbVar = (frb) view3;
                            if (nu7Var.e == null) {
                                frbVar.setFixedSize(12);
                                frbVar.setText(null);
                                return;
                            }
                            frbVar.setFixedSize(0);
                            frbVar.setText(nu7Var.e);
                            return;
                        case 5:
                            ((nsb) view3).c(nu7Var.e, nu7Var.f, false, z3);
                            return;
                        case 6:
                            pt7 pt7Var = (pt7) view3;
                            pt7Var.setDrawLine(true);
                            pt7Var.setChecked(nu7Var.i);
                            pt7Var.b(nu7Var.e, nu7Var.f, nu7Var.d, nu7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            pqb pqbVar3 = (pqb) view3;
                            if (nu7Var.d == 0) {
                                pqbVar3.g(-1, wtb.p7);
                                pqbVar3.k(String.valueOf(nu7Var.e), z3);
                                return;
                            }
                            pqbVar3.g(wtb.v6, wtb.u6);
                            pqbVar3.o(nu7Var.d, String.valueOf(nu7Var.e), z3);
                            return;
                        case 8:
                            mu7 mu7Var = (mu7) view3;
                            mu7Var.g(wtb.v6, wtb.u6);
                            String str3 = nu7Var.e;
                            if (nu7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = mu7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            np8.t(animate.rotation(f3), j63.h, 340L);
                            mu7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn4 kn4Var;
        int i2;
        u71 u71Var;
        rtb rtbVar;
        FrameLayout pt7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                x71 x71Var = (x71) eVar;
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
                            gf1 gf1Var = new gf1(220, 255);
                            frameLayout.M = gf1Var;
                            frameLayout.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(ol.M(6.0f));
                            paint2.setStrokeWidth(ol.M(6.0f));
                            paint3.setStrokeWidth(ol.M(6.0f));
                            paint4.setStrokeWidth(ol.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            xv8 xv8Var = new xv8((byte) 11, context, frameLayout);
                            frameLayout.f = xv8Var;
                            frameLayout.addView(xv8Var, sye.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
                            rw8 rw8Var = new rw8(context, (byte) 14);
                            linearLayout.addView(rw8Var, sye.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = wtb.y6;
                            uub.X(textView, i4, null);
                            String M0 = of6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                pk4 pk4Var = new pk4(textView);
                                frameLayout.J = pk4Var;
                                pk4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView5, i4, null);
                            frameLayout.y = wtb.w0(null, wtb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(ol.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), lo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(ol.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), lo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(ol.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(ol.M(6.0f));
                            rw8Var.addView(textView, sye.c(-2.0f, -2));
                            rw8Var.addView(textView3, sye.c(-2.0f, -2));
                            rw8Var.addView(textView2, sye.c(-2.0f, -2));
                            rw8Var.addView(textView5, sye.c(-2.0f, -2));
                            rw8Var.addView(textView4, sye.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, sye.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            uub.h(wtb.d7, null, view);
                            nsb nsbVar = new nsb(frameLayout.getContext());
                            frameLayout.E = nsbVar;
                            linearLayout.addView(nsbVar, sye.o(-1, -2));
                            kn4Var = frameLayout;
                            break;
                        case 3:
                            kn4Var = new fj5(context);
                            break;
                        case 4:
                            rsa rsaVar = new rsa(context, null);
                            rsaVar.setCallback(new on0((byte) 15));
                            int i5 = lka.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            rsaVar.b(i2, null, of6.G(3, "Days", new Object[0]), of6.G(1, "Weeks", new Object[0]), of6.G(1, "Months", new Object[0]), of6.M0(2131748805, null));
                            kn4Var = rsaVar;
                            break;
                        case 5:
                            kn4Var = new w71(x71Var.getParentActivity(), x71Var.getResourceProvider());
                            break;
                        case 6:
                            kn4 kn4Var2 = new kn4(x71Var.getParentActivity(), null);
                            kn4Var2.setIsSingleCell(true);
                            kn4Var2.setItemsCount(3);
                            kn4Var2.setIgnoreHeightCheck(true);
                            kn4Var2.setViewType(25);
                            kn4Var = kn4Var2;
                            break;
                        case 7:
                            kn4Var = new pqb(context);
                            break;
                        case 8:
                            mqa mqaVar = x71Var.c0;
                            mqaVar.getClass();
                            View xv8Var2 = new xv8((byte) 8, context, mqaVar);
                            xv8Var2.setTag(-33024);
                            xv8Var2.setLayoutParams(new ad9(-1, -1));
                            u71Var = xv8Var2;
                            kn4Var = u71Var;
                            break;
                        case 9:
                            u71 u71Var2 = new u71(this, context);
                            x71Var.X = u71Var2;
                            u71Var2.setTag(-33024);
                            u71Var = u71Var2;
                            kn4Var = u71Var;
                            break;
                        case 10:
                            l71 l71Var = new l71(x71Var, context);
                            x71Var.Y = l71Var;
                            l71Var.setTag(-33024);
                            kn4Var = l71Var;
                            break;
                        case 11:
                            u71Var = new ii2(this.e, 4, 21, false, x71Var.getResourceProvider());
                            kn4Var = u71Var;
                            break;
                        case 12:
                            kn4 kn4Var3 = new kn4(x71Var.getParentActivity(), null);
                            kn4Var3.setIsSingleCell(true);
                            kn4Var3.setItemsCount(1);
                            kn4Var3.setIgnoreHeightCheck(true);
                            kn4Var3.setViewType(26);
                            kn4Var = kn4Var3;
                            break;
                        case 13:
                            p71 p71Var = new p71(x71Var, context);
                            x71Var.Z = p71Var;
                            kn4Var = p71Var;
                            break;
                        case 14:
                            rsa rsaVar2 = new rsa(context, null);
                            float f = ((int) ((x71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = of6.M0(2131747920, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            rsaVar2.setCallback(new ah0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(lka.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            rsaVar2.b(indexOf2, null, strArr);
                            kn4Var = rsaVar2;
                            break;
                        default:
                            kn4Var = new frb(context);
                            break;
                    }
                } else {
                    kn4Var = new nsb(context);
                }
                return new od9(kn4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        pt7Var = new fj5(context);
                        break;
                    case 1:
                        pt7Var = new tqb(context);
                        break;
                    case 2:
                        pt7Var = new ugc(context, 6, 0, false);
                        break;
                    case 3:
                        pt7Var = new vqb(context, null);
                        break;
                    case 4:
                        pt7Var = new frb(context);
                        break;
                    case 5:
                        pt7Var = new nsb(context);
                        break;
                    case 6:
                        rtbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        pt7Var = new pt7(this.e, 21, 64, true, rtbVar);
                        break;
                    case 7:
                    default:
                        pt7Var = new pqb(context);
                        break;
                    case 8:
                        ?? pqbVar = new pqb(context);
                        ImageView imageView = new ImageView(context);
                        pqbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        uub.s(imageView, wtb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (of6.a0) {
                            i3 = 3;
                        }
                        pqbVar.addView(imageView, sye.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        pt7Var = pqbVar;
                        break;
                }
                return new od9(pt7Var);
        }
    }

    @Override
    public final void y(od9 od9Var) {
        boolean v;
        nu7 nu7Var;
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
                    int b = od9Var.b();
                    View view = od9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        nu7Var = (nu7) arrayList3.get(b);
                    } else {
                        nu7Var = null;
                    }
                    if (nu7Var == null || nu7Var.c != 102) {
                        int i2 = od9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((nsb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((vqb) view).a(null, v);
                                return;
                            }
                            ((tqb) view).e(null, v);
                            return;
                        }
                        ((fj5) view).a(null, v);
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
