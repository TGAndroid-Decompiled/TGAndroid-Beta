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
public final class a91 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public a91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i;
        switch (this.d) {
            case 0:
                c91 c91Var = (c91) this.f;
                if (co9Var.b() != c91Var.N && (((i = co9Var.f) != 2 || c91Var.K <= 0 || c91Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = co9Var.f;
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
                return ((c91) eVar).j0.size();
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
                return ((y81) ((c91) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((b48) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        String str;
        b3c b3cVar;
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
                c91 c91Var = (c91) eVar;
                ArrayList arrayList = c91Var.j0;
                y81 y81Var = (y81) arrayList.get(i);
                int i3 = co9Var.f;
                View view = co9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            c91Var.G0();
                                            return;
                                        case 10:
                                            q81 q81Var = c91Var.b0;
                                            if (q81Var != null && !c91Var.O) {
                                                long j = c91Var.K;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = c91Var.L;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = c91Var.M;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                q81Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            gk2 gk2Var = (gk2) view;
                                            int i5 = y81Var.f;
                                            if (i5 < 0) {
                                                z = c91Var.v0();
                                            } else {
                                                z = c91Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = y81Var.d;
                                            int[] iArr = c91Var.Y;
                                            int i6 = y81Var.f;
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
                                            spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = cm.j0(y81Var.g, false, false);
                                            if (y81Var.f >= 0 ? !y81Var.j : !c91Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            gk2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = y81Var.h;
                                            int i9 = j6c.e7;
                                            ck2 ck2Var = gk2Var.r;
                                            if (ck2Var != null) {
                                                ck2Var.b(i8, i8, i9);
                                            }
                                            if (y81Var.f < 0) {
                                                bool = Boolean.valueOf(c91Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            gk2Var.setCollapsed(bool);
                                            if (y81Var.f == -1) {
                                                gk2Var.d(new j1(this, (byte) 29), new s(this, gk2Var, (byte) 27));
                                            } else {
                                                gk2Var.d(null, null);
                                            }
                                            gk2Var.setPad(y81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                b3c b3cVar2 = (b3c) view;
                                z71 z71Var = c91Var.getMessagesController().n4;
                                int i10 = y81Var.c;
                                int size = z71Var.d(((y81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = on6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = z71.f(z71Var.c(i10));
                                if (((y81) arrayList.get(i)).c == 0) {
                                    b3cVar = b3cVar2;
                                    b3cVar.r(on6.M0(2131746361, null), f4, true, 2131232163, -11565578, -13276952, true);
                                } else {
                                    b3cVar = b3cVar2;
                                    if (((y81) arrayList.get(i)).c == 1) {
                                        b3cVar.r(on6.M0(2131749142, null), f4, true, 2131232162, -11154873, -14175180, true);
                                    } else if (((y81) arrayList.get(i)).c == 2) {
                                        b3cVar.r(on6.M0(2131752625, null), f4, true, 2131232161, -1007845, -1996271, true);
                                    } else if (((y81) arrayList.get(i)).c == 3) {
                                        b3cVar.r(on6.M0(2131752621, null), f4, false, 2131232168, -765355, -2148011, false);
                                    }
                                }
                                b3cVar.setSubtitle(str);
                                return;
                            }
                            qq5 qq5Var = (qq5) view;
                            qq5Var.setText(((y81) arrayList.get(i)).d);
                            ((y81) arrayList.get(i)).getClass();
                            qq5Var.setTopMargin(15);
                            ((y81) arrayList.get(i)).getClass();
                            qq5Var.setBottomMargin(0);
                            return;
                        }
                        final ymb ymbVar = (ymb) view;
                        boolean z6 = c91Var.O;
                        long j4 = c91Var.e;
                        long j5 = c91Var.K;
                        long j6 = c91Var.M;
                        long j7 = c91Var.L;
                        pp4 pp4Var = ymbVar.M;
                        View view2 = ymbVar.x;
                        TextView textView = ymbVar.n;
                        TextView textView2 = ymbVar.h;
                        TextView textView3 = ymbVar.w;
                        z4c z4cVar = ymbVar.H;
                        ymbVar.e = z6;
                        TextView textView4 = ymbVar.r;
                        textView4.setText(on6.a0("TotalDeviceFreeSize", null, 2131743495, cm.j0(j6, false, false)));
                        TextView textView5 = ymbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(on6.a0("TotalDeviceSize", null, 2131743494, cm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            z4cVar.setVisibility(8);
                            ymbVar.I = 0.0f;
                            ymbVar.J = 0.0f;
                            if (pp4Var != null) {
                                pp4Var.c(textView3);
                            }
                        } else {
                            if (pp4Var != null) {
                                pp4Var.C(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                z4cVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                z4cVar.c(on6.M0(2131752006, null), cm.j0(j5, false, false), false, true);
                                textView2.setText(on6.a0("TelegramCacheSize", null, 2131743766, cm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(on6.a0("LocalDatabaseSize", null, 2131748451, cm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                z4cVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (ymbVar.I != f6) {
                                ValueAnimator valueAnimator = ymbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ymbVar.I, f6);
                                ymbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        ymb ymbVar2 = ymbVar;
                                        ymbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ymbVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ymbVar2.invalidate();
                                                return;
                                            default:
                                                ymbVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                ymbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ymbVar.K.start();
                            }
                            if (ymbVar.J != f7) {
                                ValueAnimator valueAnimator2 = ymbVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ymbVar.J, f7);
                                ymbVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        ymb ymbVar2 = ymbVar;
                                        ymbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                ymbVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ymbVar2.invalidate();
                                                return;
                                            default:
                                                ymbVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                ymbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                ymbVar.L.start();
                            }
                        }
                        m7c.X(z4cVar.getTextView(), j6c.A6, null);
                        ymbVar.requestLayout();
                        return;
                    }
                    ((r3c) view).setText(cm.V2(y81Var.e));
                    return;
                }
                z4c z4cVar2 = (z4c) view;
                if (i == c91Var.N) {
                    z4cVar2.c(on6.M0(2131748109, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    b48 b48Var = (b48) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((b48) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = co9Var.f;
                    View view3 = co9Var.a;
                    switch (i12) {
                        case 0:
                            ((qq5) view3).setText(b48Var.e);
                            return;
                        case 1:
                            ((f3c) view3).f(String.valueOf(b48Var.e), b48Var.i, z3);
                            return;
                        case 2:
                            ((wtc) view3).f(b48Var.g, null, z3);
                            return;
                        case 3:
                            ((h3c) view3).b(b48Var.h, String.valueOf(b48Var.e), z3);
                            return;
                        case 4:
                            r3c r3cVar = (r3c) view3;
                            if (b48Var.e == null) {
                                r3cVar.setFixedSize(12);
                                r3cVar.setText(null);
                                return;
                            }
                            r3cVar.setFixedSize(0);
                            r3cVar.setText(b48Var.e);
                            return;
                        case 5:
                            ((z4c) view3).c(b48Var.e, b48Var.f, false, z3);
                            return;
                        case 6:
                            g38 g38Var = (g38) view3;
                            g38Var.setDrawLine(true);
                            g38Var.setChecked(b48Var.i);
                            g38Var.b(b48Var.e, b48Var.f, b48Var.d, b48Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            b3c b3cVar3 = (b3c) view3;
                            if (b48Var.d == 0) {
                                b3cVar3.g(-1, j6c.j7);
                                b3cVar3.k(String.valueOf(b48Var.e), z3);
                                return;
                            }
                            b3cVar3.g(j6c.p6, j6c.o6);
                            b3cVar3.o(b48Var.d, String.valueOf(b48Var.e), z3);
                            return;
                        case 8:
                            a48 a48Var = (a48) view3;
                            a48Var.g(j6c.p6, j6c.o6);
                            String str3 = b48Var.e;
                            if (b48Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = a48Var.e0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            wz8.u(animate.rotation(f3), i83.h, 340L);
                            a48Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        js4 js4Var;
        int i2;
        z81 z81Var;
        f6c f6cVar;
        FrameLayout g38Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                c91 c91Var = (c91) eVar;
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
                            lg1 lg1Var = new lg1(220, 255);
                            frameLayout.P = lg1Var;
                            frameLayout.setWillNotDraw(false);
                            lg1Var.k = false;
                            paint.setStrokeWidth(cm.M(6.0f));
                            paint2.setStrokeWidth(cm.M(6.0f));
                            paint3.setStrokeWidth(cm.M(6.0f));
                            paint4.setStrokeWidth(cm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            l69 l69Var = new l69((byte) 12, context, frameLayout);
                            frameLayout.f = l69Var;
                            frameLayout.addView(l69Var, zdf.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, zdf.c(-2.0f, -1));
                            d79 d79Var = new d79(context, (byte) 13);
                            linearLayout.addView(d79Var, zdf.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = j6c.s6;
                            m7c.X(textView, i4, null);
                            String M0 = on6.M0(2131752618, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                pp4 pp4Var = new pp4(textView);
                                frameLayout.M = pp4Var;
                                pp4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(cm.M(6.0f));
                            m7c.X(textView5, i4, null);
                            frameLayout.y = j6c.v0(null, j6c.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(cm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(cm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(cm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(cm.M(6.0f));
                            d79Var.addView(textView, zdf.c(-2.0f, -2));
                            d79Var.addView(textView3, zdf.c(-2.0f, -2));
                            d79Var.addView(textView2, zdf.c(-2.0f, -2));
                            d79Var.addView(textView5, zdf.c(-2.0f, -2));
                            d79Var.addView(textView4, zdf.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, zdf.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            m7c.h(j6c.X6, null, view);
                            z4c z4cVar = new z4c(frameLayout.getContext());
                            frameLayout.H = z4cVar;
                            linearLayout.addView(z4cVar, zdf.o(-1, -2));
                            js4Var = frameLayout;
                            break;
                        case 3:
                            js4Var = new qq5(context);
                            break;
                        case 4:
                            o4b o4bVar = new o4b(context, null);
                            o4bVar.setCallback(new pn0((byte) 17));
                            int i5 = hwa.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            o4bVar.b(i2, null, on6.G(3, "Days", new Object[0]), on6.G(1, "Weeks", new Object[0]), on6.G(1, "Months", new Object[0]), on6.M0(2131748744, null));
                            js4Var = o4bVar;
                            break;
                        case 5:
                            js4Var = new b91(c91Var.getParentActivity(), c91Var.getResourceProvider());
                            break;
                        case 6:
                            js4 js4Var2 = new js4(c91Var.getParentActivity(), null);
                            js4Var2.setIsSingleCell(true);
                            js4Var2.setItemsCount(3);
                            js4Var2.setIgnoreHeightCheck(true);
                            js4Var2.setViewType(25);
                            js4Var = js4Var2;
                            break;
                        case 7:
                            js4Var = new b3c(context);
                            break;
                        case 8:
                            e2b e2bVar = c91Var.f0;
                            e2bVar.getClass();
                            View l69Var2 = new l69((byte) 9, context, e2bVar);
                            l69Var2.setTag(-33024);
                            l69Var2.setLayoutParams(new on9(-1, -1));
                            z81Var = l69Var2;
                            js4Var = z81Var;
                            break;
                        case 9:
                            z81 z81Var2 = new z81(this, context);
                            c91Var.a0 = z81Var2;
                            z81Var2.setTag(-33024);
                            z81Var = z81Var2;
                            js4Var = z81Var;
                            break;
                        case 10:
                            q81 q81Var = new q81(c91Var, context);
                            c91Var.b0 = q81Var;
                            q81Var.setTag(-33024);
                            js4Var = q81Var;
                            break;
                        case 11:
                            z81Var = new gk2(this.e, 4, 21, false, c91Var.getResourceProvider());
                            js4Var = z81Var;
                            break;
                        case 12:
                            js4 js4Var3 = new js4(c91Var.getParentActivity(), null);
                            js4Var3.setIsSingleCell(true);
                            js4Var3.setItemsCount(1);
                            js4Var3.setIgnoreHeightCheck(true);
                            js4Var3.setViewType(26);
                            js4Var = js4Var3;
                            break;
                        case 13:
                            u81 u81Var = new u81(c91Var, context);
                            c91Var.c0 = u81Var;
                            js4Var = u81Var;
                            break;
                        case 14:
                            o4b o4bVar2 = new o4b(context, null);
                            float f = ((int) ((c91Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = on6.M0(2131747812, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            o4bVar2.setCallback(new xh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(hwa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            o4bVar2.b(indexOf2, null, strArr);
                            js4Var = o4bVar2;
                            break;
                        default:
                            js4Var = new r3c(context);
                            break;
                    }
                } else {
                    js4Var = new z4c(context);
                }
                return new co9(js4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        g38Var = new qq5(context);
                        break;
                    case 1:
                        g38Var = new f3c(context);
                        break;
                    case 2:
                        g38Var = new wtc(context, 6, 0, false);
                        break;
                    case 3:
                        g38Var = new h3c(context, null);
                        break;
                    case 4:
                        g38Var = new r3c(context);
                        break;
                    case 5:
                        g38Var = new z4c(context);
                        break;
                    case 6:
                        f6cVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        g38Var = new g38(this.e, 21, 64, true, f6cVar);
                        break;
                    case 7:
                    default:
                        g38Var = new b3c(context);
                        break;
                    case 8:
                        ?? b3cVar = new b3c(context);
                        ImageView imageView = new ImageView(context);
                        b3cVar.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        m7c.s(imageView, j6c.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232144);
                        if (on6.a0) {
                            i3 = 3;
                        }
                        b3cVar.addView(imageView, zdf.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        g38Var = b3cVar;
                        break;
                }
                return new co9(g38Var);
        }
    }

    @Override
    public final void y(co9 co9Var) {
        boolean v;
        b48 b48Var;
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
                    int b = co9Var.b();
                    View view = co9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        b48Var = (b48) arrayList3.get(b);
                    } else {
                        b48Var = null;
                    }
                    if (b48Var == null || b48Var.c != 102) {
                        int i2 = co9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((z4c) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((h3c) view).a(null, v);
                                return;
                            }
                            ((f3c) view).e(null, v);
                            return;
                        }
                        ((qq5) view).a(null, v);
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
