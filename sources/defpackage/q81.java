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
public final class q81 extends ma {
    public final byte d;
    public final Context e;
    public final e f;

    public q81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i;
        switch (this.d) {
            case 0:
                s81 s81Var = (s81) this.f;
                if (kg9Var.b() != s81Var.N && (((i = kg9Var.f) != 2 || s81Var.K <= 0 || s81Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = kg9Var.f;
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
                return ((s81) eVar).j0.size();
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
                return ((n81) ((s81) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((fy7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        String str;
        tfe tfeVar;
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
                s81 s81Var = (s81) eVar;
                ArrayList arrayList = s81Var.j0;
                n81 n81Var = (n81) arrayList.get(i);
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            s81Var.G0();
                                            return;
                                        case 10:
                                            f81 f81Var = s81Var.b0;
                                            if (f81Var != null && !s81Var.O) {
                                                long j = s81Var.K;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = s81Var.L;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = s81Var.M;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                f81Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            ni2 ni2Var = (ni2) view;
                                            int i5 = n81Var.f;
                                            if (i5 < 0) {
                                                z = s81Var.w0();
                                            } else {
                                                z = s81Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = n81Var.d;
                                            int[] iArr = s81Var.Y;
                                            int i6 = n81Var.f;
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
                                            spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = nm.j0(n81Var.g, false, false);
                                            if (n81Var.f >= 0 ? !n81Var.j : !s81Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ni2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = n81Var.h;
                                            int i9 = aje.e7;
                                            ji2 ji2Var = ni2Var.r;
                                            if (ji2Var != null) {
                                                ji2Var.b(i8, i8, i9);
                                            }
                                            if (n81Var.f < 0) {
                                                bool = Boolean.valueOf(s81Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            ni2Var.setCollapsed(bool);
                                            if (n81Var.f == -1) {
                                                ni2Var.d(new o81(this, (byte) 0), new s(this, ni2Var, (byte) 27));
                                            } else {
                                                ni2Var.d(null, null);
                                            }
                                            ni2Var.setPad(n81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                tfe tfeVar2 = (tfe) view;
                                p71 p71Var = s81Var.getMessagesController().n4;
                                int i10 = n81Var.c;
                                int size = p71Var.d(((n81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = ki6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = p71.f(p71Var.c(i10));
                                if (((n81) arrayList.get(i)).c == 0) {
                                    tfeVar = tfeVar2;
                                    tfeVar.r(ki6.M0(2131746319, null), f4, true, 2131232164, -11565578, -13276952, true);
                                } else {
                                    tfeVar = tfeVar2;
                                    if (((n81) arrayList.get(i)).c == 1) {
                                        tfeVar.r(ki6.M0(2131749099, null), f4, true, 2131232163, -11154873, -14175180, true);
                                    } else if (((n81) arrayList.get(i)).c == 2) {
                                        tfeVar.r(ki6.M0(2131752593, null), f4, true, 2131232162, -1007845, -1996271, true);
                                    } else if (((n81) arrayList.get(i)).c == 3) {
                                        tfeVar.r(ki6.M0(2131752589, null), f4, false, 2131232169, -765355, -2148011, false);
                                    }
                                }
                                tfeVar.setSubtitle(str);
                                return;
                            }
                            zl5 zl5Var = (zl5) view;
                            zl5Var.setText(((n81) arrayList.get(i)).d);
                            ((n81) arrayList.get(i)).getClass();
                            zl5Var.setTopMargin(15);
                            ((n81) arrayList.get(i)).getClass();
                            zl5Var.setBottomMargin(0);
                            return;
                        }
                        final fdb fdbVar = (fdb) view;
                        boolean z6 = s81Var.O;
                        long j4 = s81Var.e;
                        long j5 = s81Var.K;
                        long j6 = s81Var.M;
                        long j7 = s81Var.L;
                        sm4 sm4Var = fdbVar.M;
                        View view2 = fdbVar.x;
                        TextView textView = fdbVar.n;
                        TextView textView2 = fdbVar.h;
                        TextView textView3 = fdbVar.w;
                        rhe rheVar = fdbVar.H;
                        fdbVar.e = z6;
                        TextView textView4 = fdbVar.r;
                        textView4.setText(ki6.a0("TotalDeviceFreeSize", null, 2131743422, nm.j0(j6, false, false)));
                        TextView textView5 = fdbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(ki6.a0("TotalDeviceSize", null, 2131743421, nm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            rheVar.setVisibility(8);
                            fdbVar.I = 0.0f;
                            fdbVar.J = 0.0f;
                            if (sm4Var != null) {
                                sm4Var.c(textView3);
                            }
                        } else {
                            if (sm4Var != null) {
                                sm4Var.J(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                rheVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                rheVar.c(ki6.M0(2131751970, null), nm.j0(j5, false, false), false, true);
                                textView2.setText(ki6.a0("TelegramCacheSize", null, 2131743695, nm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(ki6.a0("LocalDatabaseSize", null, 2131748408, nm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                rheVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (fdbVar.I != f6) {
                                ValueAnimator valueAnimator = fdbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(fdbVar.I, f6);
                                fdbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        fdb fdbVar2 = fdbVar;
                                        fdbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                fdbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                fdbVar2.invalidate();
                                                return;
                                            default:
                                                fdbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                fdbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                fdbVar.K.start();
                            }
                            if (fdbVar.J != f7) {
                                ValueAnimator valueAnimator2 = fdbVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fdbVar.J, f7);
                                fdbVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        fdb fdbVar2 = fdbVar;
                                        fdbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                fdbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                fdbVar2.invalidate();
                                                return;
                                            default:
                                                fdbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                fdbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                fdbVar.L.start();
                            }
                        }
                        cke.X(rheVar.getTextView(), aje.A6, null);
                        fdbVar.requestLayout();
                        return;
                    }
                    ((jge) view).setText(nm.X2(n81Var.e));
                    return;
                }
                rhe rheVar2 = (rhe) view;
                if (i == s81Var.N) {
                    rheVar2.c(ki6.M0(2131748068, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    fy7 fy7Var = (fy7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((fy7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = kg9Var.f;
                    View view3 = kg9Var.a;
                    switch (i12) {
                        case 0:
                            ((zl5) view3).setText(fy7Var.e);
                            return;
                        case 1:
                            ((xfe) view3).f(String.valueOf(fy7Var.e), fy7Var.i, z3);
                            return;
                        case 2:
                            ((y5f) view3).f(fy7Var.g, null, z3);
                            return;
                        case 3:
                            ((zfe) view3).b(fy7Var.h, String.valueOf(fy7Var.e), z3);
                            return;
                        case 4:
                            jge jgeVar = (jge) view3;
                            if (fy7Var.e == null) {
                                jgeVar.setFixedSize(12);
                                jgeVar.setText(null);
                                return;
                            }
                            jgeVar.setFixedSize(0);
                            jgeVar.setText(fy7Var.e);
                            return;
                        case 5:
                            ((rhe) view3).c(fy7Var.e, fy7Var.f, false, z3);
                            return;
                        case 6:
                            kx7 kx7Var = (kx7) view3;
                            kx7Var.setDrawLine(true);
                            kx7Var.setChecked(fy7Var.i);
                            kx7Var.b(fy7Var.e, fy7Var.f, fy7Var.d, fy7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            tfe tfeVar3 = (tfe) view3;
                            if (fy7Var.d == 0) {
                                tfeVar3.g(-1, aje.j7);
                                tfeVar3.k(String.valueOf(fy7Var.e), z3);
                                return;
                            }
                            tfeVar3.g(aje.p6, aje.o6);
                            tfeVar3.o(fy7Var.d, String.valueOf(fy7Var.e), z3);
                            return;
                        case 8:
                            ey7 ey7Var = (ey7) view3;
                            ey7Var.g(aje.p6, aje.o6);
                            String str3 = fy7Var.e;
                            if (fy7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = ey7Var.e0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            vs8.u(animate.rotation(f3), h63.h, 340L);
                            ey7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        kp4 kp4Var;
        int i2;
        p81 p81Var;
        wie wieVar;
        FrameLayout kx7Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                s81 s81Var = (s81) eVar;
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
                            uf1 uf1Var = new uf1(220, 255);
                            frameLayout.P = uf1Var;
                            frameLayout.setWillNotDraw(false);
                            uf1Var.k = false;
                            paint.setStrokeWidth(nm.M(6.0f));
                            paint2.setStrokeWidth(nm.M(6.0f));
                            paint3.setStrokeWidth(nm.M(6.0f));
                            paint4.setStrokeWidth(nm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            cu8 cu8Var = new cu8((byte) 13, context, frameLayout);
                            frameLayout.f = cu8Var;
                            frameLayout.addView(cu8Var, nqh.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, nqh.c(-2.0f, -1));
                            am8 am8Var = new am8(context, (byte) 19);
                            linearLayout.addView(am8Var, nqh.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = aje.s6;
                            cke.X(textView, i4, null);
                            String M0 = ki6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                sm4 sm4Var = new sm4(textView);
                                frameLayout.M = sm4Var;
                                sm4Var.S(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            cke.X(textView5, i4, null);
                            frameLayout.y = aje.v0(null, aje.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(nm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(nm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), ro2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(nm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(aje.I(nm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(nm.M(6.0f));
                            am8Var.addView(textView, nqh.c(-2.0f, -2));
                            am8Var.addView(textView3, nqh.c(-2.0f, -2));
                            am8Var.addView(textView2, nqh.c(-2.0f, -2));
                            am8Var.addView(textView5, nqh.c(-2.0f, -2));
                            am8Var.addView(textView4, nqh.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, nqh.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            cke.h(aje.X6, null, view);
                            rhe rheVar = new rhe(frameLayout.getContext());
                            frameLayout.H = rheVar;
                            linearLayout.addView(rheVar, nqh.o(-1, -2));
                            kp4Var = frameLayout;
                            break;
                        case 3:
                            kp4Var = new zl5(context);
                            break;
                        case 4:
                            cva cvaVar = new cva(context, null);
                            cvaVar.setCallback(new pn0((byte) 17));
                            int i5 = fna.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            cvaVar.b(i2, null, ki6.G(3, "Days", new Object[0]), ki6.G(1, "Weeks", new Object[0]), ki6.G(1, "Months", new Object[0]), ki6.M0(2131748701, null));
                            kp4Var = cvaVar;
                            break;
                        case 5:
                            kp4Var = new r81(s81Var.getParentActivity(), s81Var.getResourceProvider());
                            break;
                        case 6:
                            kp4 kp4Var2 = new kp4(s81Var.getParentActivity(), null);
                            kp4Var2.setIsSingleCell(true);
                            kp4Var2.setItemsCount(3);
                            kp4Var2.setIgnoreHeightCheck(true);
                            kp4Var2.setViewType(25);
                            kp4Var = kp4Var2;
                            break;
                        case 7:
                            kp4Var = new tfe(context);
                            break;
                        case 8:
                            msa msaVar = s81Var.f0;
                            msaVar.getClass();
                            View cu8Var2 = new cu8((byte) 10, context, msaVar);
                            cu8Var2.setTag(-33024);
                            cu8Var2.setLayoutParams(new wf9(-1, -1));
                            p81Var = cu8Var2;
                            kp4Var = p81Var;
                            break;
                        case 9:
                            p81 p81Var2 = new p81(this, context);
                            s81Var.a0 = p81Var2;
                            p81Var2.setTag(-33024);
                            p81Var = p81Var2;
                            kp4Var = p81Var;
                            break;
                        case 10:
                            f81 f81Var = new f81(s81Var, context);
                            s81Var.b0 = f81Var;
                            f81Var.setTag(-33024);
                            kp4Var = f81Var;
                            break;
                        case 11:
                            kp4Var = new ni2(4, 21, s81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            kp4 kp4Var3 = new kp4(s81Var.getParentActivity(), null);
                            kp4Var3.setIsSingleCell(true);
                            kp4Var3.setItemsCount(1);
                            kp4Var3.setIgnoreHeightCheck(true);
                            kp4Var3.setViewType(26);
                            kp4Var = kp4Var3;
                            break;
                        case 13:
                            j81 j81Var = new j81(s81Var, context);
                            s81Var.c0 = j81Var;
                            kp4Var = j81Var;
                            break;
                        case 14:
                            cva cvaVar2 = new cva(context, null);
                            float f = ((int) ((s81Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = ki6.M0(2131747771, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            cvaVar2.setCallback(new ag0(arrayList, (byte) 26));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(fna.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            cvaVar2.b(indexOf2, null, strArr);
                            kp4Var = cvaVar2;
                            break;
                        default:
                            kp4Var = new jge(context);
                            break;
                    }
                } else {
                    kp4Var = new rhe(context);
                }
                return new kg9(kp4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        kx7Var = new zl5(context);
                        break;
                    case 1:
                        kx7Var = new xfe(context);
                        break;
                    case 2:
                        kx7Var = new y5f(context, 6, 0, false);
                        break;
                    case 3:
                        kx7Var = new zfe(context, null);
                        break;
                    case 4:
                        kx7Var = new jge(context);
                        break;
                    case 5:
                        kx7Var = new rhe(context);
                        break;
                    case 6:
                        wieVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        kx7Var = new kx7(21, 64, wieVar, this.e, true);
                        break;
                    case 7:
                    default:
                        kx7Var = new tfe(context);
                        break;
                    case 8:
                        ?? tfeVar = new tfe(context);
                        ImageView imageView = new ImageView(context);
                        tfeVar.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        cke.s(imageView, aje.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232145);
                        if (ki6.a0) {
                            i3 = 3;
                        }
                        tfeVar.addView(imageView, nqh.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        kx7Var = tfeVar;
                        break;
                }
                return new kg9(kx7Var);
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean v;
        fy7 fy7Var;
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
                    int b = kg9Var.b();
                    View view = kg9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        fy7Var = (fy7) arrayList3.get(b);
                    } else {
                        fy7Var = null;
                    }
                    if (fy7Var == null || fy7Var.c != 102) {
                        int i2 = kg9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((rhe) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((zfe) view).a(null, v);
                                return;
                            }
                            ((xfe) view).e(null, v);
                            return;
                        }
                        ((zl5) view).a(null, v);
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
