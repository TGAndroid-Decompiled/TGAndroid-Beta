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
public final class r81 extends ma {
    public final byte d;
    public final Context e;
    public final e f;

    public r81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i;
        switch (this.d) {
            case 0:
                t81 t81Var = (t81) this.f;
                if (ci9Var.b() != t81Var.N && (((i = ci9Var.f) != 2 || t81Var.K <= 0 || t81Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = ci9Var.f;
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
                return ((t81) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((o81) ((t81) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((lz7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        String str;
        pie pieVar;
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
                t81 t81Var = (t81) eVar;
                ArrayList arrayList = t81Var.j0;
                o81 o81Var = (o81) arrayList.get(i);
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            t81Var.G0();
                                            return;
                                        case 10:
                                            g81 g81Var = t81Var.b0;
                                            if (g81Var != null && !t81Var.O) {
                                                long j = t81Var.K;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = t81Var.L;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = t81Var.M;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                g81Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            oi2 oi2Var = (oi2) view;
                                            int i5 = o81Var.f;
                                            if (i5 < 0) {
                                                z = t81Var.w0();
                                            } else {
                                                z = t81Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = o81Var.d;
                                            int[] iArr = t81Var.Y;
                                            int i6 = o81Var.f;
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
                                            spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = nm.j0(o81Var.g, false, false);
                                            if (o81Var.f >= 0 ? !o81Var.j : !t81Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            oi2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = o81Var.h;
                                            int i9 = yle.e7;
                                            ki2 ki2Var = oi2Var.r;
                                            if (ki2Var != null) {
                                                ki2Var.b(i8, i8, i9);
                                            }
                                            if (o81Var.f < 0) {
                                                bool = Boolean.valueOf(t81Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            oi2Var.setCollapsed(bool);
                                            if (o81Var.f == -1) {
                                                oi2Var.d(new p81(this, (byte) 0), new s(this, oi2Var, (byte) 27));
                                            } else {
                                                oi2Var.d(null, null);
                                            }
                                            oi2Var.setPad(o81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                pie pieVar2 = (pie) view;
                                q71 q71Var = t81Var.getMessagesController().n4;
                                int i10 = o81Var.c;
                                int size = q71Var.d(((o81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = fj6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = q71.f(q71Var.c(i10));
                                if (((o81) arrayList.get(i)).c == 0) {
                                    pieVar = pieVar2;
                                    pieVar.r(fj6.M0(2131746286, null), f4, true, 2131232164, -11565578, -13276952, true);
                                } else {
                                    pieVar = pieVar2;
                                    if (((o81) arrayList.get(i)).c == 1) {
                                        pieVar.r(fj6.M0(2131749099, null), f4, true, 2131232163, -11154873, -14175180, true);
                                    } else if (((o81) arrayList.get(i)).c == 2) {
                                        pieVar.r(fj6.M0(2131752593, null), f4, true, 2131232162, -1007845, -1996271, true);
                                    } else if (((o81) arrayList.get(i)).c == 3) {
                                        pieVar.r(fj6.M0(2131752589, null), f4, false, 2131232169, -765355, -2148011, false);
                                    }
                                }
                                pieVar.setSubtitle(str);
                                return;
                            }
                            bm5 bm5Var = (bm5) view;
                            bm5Var.setText(((o81) arrayList.get(i)).d);
                            ((o81) arrayList.get(i)).getClass();
                            bm5Var.setTopMargin(15);
                            ((o81) arrayList.get(i)).getClass();
                            bm5Var.setBottomMargin(0);
                            return;
                        }
                        final yeb yebVar = (yeb) view;
                        boolean z6 = t81Var.O;
                        long j4 = t81Var.e;
                        long j5 = t81Var.K;
                        long j6 = t81Var.M;
                        long j7 = t81Var.L;
                        tm4 tm4Var = yebVar.M;
                        View view2 = yebVar.x;
                        TextView textView = yebVar.n;
                        TextView textView2 = yebVar.h;
                        TextView textView3 = yebVar.w;
                        nke nkeVar = yebVar.H;
                        yebVar.e = z6;
                        TextView textView4 = yebVar.r;
                        textView4.setText(fj6.a0("TotalDeviceFreeSize", null, 2131743388, nm.j0(j6, false, false)));
                        TextView textView5 = yebVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(fj6.a0("TotalDeviceSize", null, 2131743387, nm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            nkeVar.setVisibility(8);
                            yebVar.I = 0.0f;
                            yebVar.J = 0.0f;
                            if (tm4Var != null) {
                                tm4Var.c(textView3);
                            }
                        } else {
                            if (tm4Var != null) {
                                tm4Var.J(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                nkeVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                nkeVar.c(fj6.M0(2131751970, null), nm.j0(j5, false, false), false, true);
                                textView2.setText(fj6.a0("TelegramCacheSize", null, 2131743661, nm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(fj6.a0("LocalDatabaseSize", null, 2131748405, nm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                nkeVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (yebVar.I != f6) {
                                ValueAnimator valueAnimator = yebVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(yebVar.I, f6);
                                yebVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        yeb yebVar2 = yebVar;
                                        yebVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                yebVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                yebVar2.invalidate();
                                                return;
                                            default:
                                                yebVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                yebVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                yebVar.K.start();
                            }
                            if (yebVar.J != f7) {
                                ValueAnimator valueAnimator2 = yebVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yebVar.J, f7);
                                yebVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        yeb yebVar2 = yebVar;
                                        yebVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                yebVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                yebVar2.invalidate();
                                                return;
                                            default:
                                                yebVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                yebVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                yebVar.L.start();
                            }
                        }
                        ane.X(nkeVar.getTextView(), yle.A6, null);
                        yebVar.requestLayout();
                        return;
                    }
                    ((fje) view).setText(nm.X2(o81Var.e));
                    return;
                }
                nke nkeVar2 = (nke) view;
                if (i == t81Var.N) {
                    nkeVar2.c(fj6.M0(2131748035, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    lz7 lz7Var = (lz7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((lz7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = ci9Var.f;
                    View view3 = ci9Var.a;
                    switch (i12) {
                        case 0:
                            ((bm5) view3).setText(lz7Var.e);
                            return;
                        case 1:
                            ((tie) view3).f(String.valueOf(lz7Var.e), lz7Var.i, z3);
                            return;
                        case 2:
                            ((q9f) view3).f(lz7Var.g, null, z3);
                            return;
                        case 3:
                            ((vie) view3).b(lz7Var.h, String.valueOf(lz7Var.e), z3);
                            return;
                        case 4:
                            fje fjeVar = (fje) view3;
                            if (lz7Var.e == null) {
                                fjeVar.setFixedSize(12);
                                fjeVar.setText(null);
                                return;
                            }
                            fjeVar.setFixedSize(0);
                            fjeVar.setText(lz7Var.e);
                            return;
                        case 5:
                            ((nke) view3).c(lz7Var.e, lz7Var.f, false, z3);
                            return;
                        case 6:
                            qy7 qy7Var = (qy7) view3;
                            qy7Var.setDrawLine(true);
                            qy7Var.setChecked(lz7Var.i);
                            qy7Var.b(lz7Var.e, lz7Var.f, lz7Var.d, lz7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            pie pieVar3 = (pie) view3;
                            if (lz7Var.d == 0) {
                                pieVar3.g(-1, yle.j7);
                                pieVar3.k(String.valueOf(lz7Var.e), z3);
                                return;
                            }
                            pieVar3.g(yle.p6, yle.o6);
                            pieVar3.o(lz7Var.d, String.valueOf(lz7Var.e), z3);
                            return;
                        case 8:
                            kz7 kz7Var = (kz7) view3;
                            kz7Var.g(yle.p6, yle.o6);
                            String str3 = lz7Var.e;
                            if (lz7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = kz7Var.e0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            nu8.u(animate.rotation(f3), i63.h, 340L);
                            kz7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        lp4 lp4Var;
        int i2;
        q81 q81Var;
        ule uleVar;
        FrameLayout qy7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                t81 t81Var = (t81) eVar;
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
                            vf1 vf1Var = new vf1(220, 255);
                            frameLayout.P = vf1Var;
                            frameLayout.setWillNotDraw(false);
                            vf1Var.k = false;
                            paint.setStrokeWidth(nm.M(6.0f));
                            paint2.setStrokeWidth(nm.M(6.0f));
                            paint3.setStrokeWidth(nm.M(6.0f));
                            paint4.setStrokeWidth(nm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            vv8 vv8Var = new vv8((byte) 13, context, frameLayout);
                            frameLayout.f = vv8Var;
                            frameLayout.addView(vv8Var, euh.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, euh.c(-2.0f, -1));
                            sn8 sn8Var = new sn8(context, (byte) 19);
                            linearLayout.addView(sn8Var, euh.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = yle.s6;
                            ane.X(textView, i4, null);
                            String M0 = fj6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                tm4 tm4Var = new tm4(textView);
                                frameLayout.M = tm4Var;
                                tm4Var.S(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            ane.X(textView5, i4, null);
                            frameLayout.y = yle.v0(null, yle.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            sn8Var.addView(textView, euh.c(-2.0f, -2));
                            sn8Var.addView(textView3, euh.c(-2.0f, -2));
                            sn8Var.addView(textView2, euh.c(-2.0f, -2));
                            sn8Var.addView(textView5, euh.c(-2.0f, -2));
                            sn8Var.addView(textView4, euh.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, euh.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            ane.h(yle.X6, null, view);
                            nke nkeVar = new nke(frameLayout.getContext());
                            frameLayout.H = nkeVar;
                            linearLayout.addView(nkeVar, euh.o(-1, -2));
                            lp4Var = frameLayout;
                            break;
                        case 3:
                            lp4Var = new bm5(context);
                            break;
                        case 4:
                            xwa xwaVar = new xwa(context, null);
                            xwaVar.setCallback(new pn0((byte) 17));
                            int i5 = apa.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            xwaVar.b(i2, null, fj6.G(3, "Days", new Object[0]), fj6.G(1, "Weeks", new Object[0]), fj6.G(1, "Months", new Object[0]), fj6.M0(2131748701, null));
                            lp4Var = xwaVar;
                            break;
                        case 5:
                            lp4Var = new s81(t81Var.getParentActivity(), t81Var.getResourceProvider());
                            break;
                        case 6:
                            lp4 lp4Var2 = new lp4(t81Var.getParentActivity(), null);
                            lp4Var2.setIsSingleCell(true);
                            lp4Var2.setItemsCount(3);
                            lp4Var2.setIgnoreHeightCheck(true);
                            lp4Var2.setViewType(25);
                            lp4Var = lp4Var2;
                            break;
                        case 7:
                            lp4Var = new pie(context);
                            break;
                        case 8:
                            fua fuaVar = t81Var.f0;
                            fuaVar.getClass();
                            View vv8Var2 = new vv8((byte) 10, context, fuaVar);
                            vv8Var2.setTag(-33024);
                            vv8Var2.setLayoutParams(new oh9(-1, -1));
                            q81Var = vv8Var2;
                            lp4Var = q81Var;
                            break;
                        case 9:
                            q81 q81Var2 = new q81(this, context);
                            t81Var.a0 = q81Var2;
                            q81Var2.setTag(-33024);
                            q81Var = q81Var2;
                            lp4Var = q81Var;
                            break;
                        case 10:
                            g81 g81Var = new g81(t81Var, context);
                            t81Var.b0 = g81Var;
                            g81Var.setTag(-33024);
                            lp4Var = g81Var;
                            break;
                        case 11:
                            lp4Var = new oi2(4, 21, t81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            lp4 lp4Var3 = new lp4(t81Var.getParentActivity(), null);
                            lp4Var3.setIsSingleCell(true);
                            lp4Var3.setItemsCount(1);
                            lp4Var3.setIgnoreHeightCheck(true);
                            lp4Var3.setViewType(26);
                            lp4Var = lp4Var3;
                            break;
                        case 13:
                            k81 k81Var = new k81(t81Var, context);
                            t81Var.c0 = k81Var;
                            lp4Var = k81Var;
                            break;
                        case 14:
                            xwa xwaVar2 = new xwa(context, null);
                            float f = ((int) ((t81Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = fj6.M0(2131747738, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            xwaVar2.setCallback(new ag0(arrayList, (byte) 26));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(apa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            xwaVar2.b(indexOf2, null, strArr);
                            lp4Var = xwaVar2;
                            break;
                        default:
                            lp4Var = new fje(context);
                            break;
                    }
                } else {
                    lp4Var = new nke(context);
                }
                return new ci9(lp4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        qy7Var = new bm5(context);
                        break;
                    case 1:
                        qy7Var = new tie(context);
                        break;
                    case 2:
                        qy7Var = new q9f(context, 6, 0, false);
                        break;
                    case 3:
                        qy7Var = new vie(context, null);
                        break;
                    case 4:
                        qy7Var = new fje(context);
                        break;
                    case 5:
                        qy7Var = new nke(context);
                        break;
                    case 6:
                        uleVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        qy7Var = new qy7(21, 64, uleVar, this.e, true);
                        break;
                    case 7:
                    default:
                        qy7Var = new pie(context);
                        break;
                    case 8:
                        ?? pieVar = new pie(context);
                        ImageView imageView = new ImageView(context);
                        pieVar.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        ane.s(imageView, yle.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232145);
                        if (fj6.a0) {
                            i3 = 3;
                        }
                        pieVar.addView(imageView, euh.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        qy7Var = pieVar;
                        break;
                }
                return new ci9(qy7Var);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean v;
        lz7 lz7Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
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
                    int b = ci9Var.b();
                    View view = ci9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        lz7Var = (lz7) arrayList3.get(b);
                    } else {
                        lz7Var = null;
                    }
                    if (lz7Var == null || lz7Var.c != 102) {
                        int i2 = ci9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((nke) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((vie) view).a(null, v);
                                return;
                            }
                            ((tie) view).e(null, v);
                            return;
                        }
                        ((bm5) view).a(null, v);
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
