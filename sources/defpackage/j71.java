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
    public final boolean D(vc9 vc9Var) {
        int i;
        switch (this.d) {
            case 0:
                l71 l71Var = (l71) this.f;
                if (vc9Var.b() != l71Var.K && (((i = vc9Var.f) != 2 || l71Var.H <= 0 || l71Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = vc9Var.f;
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
                    return ((ut7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        String str;
        spb spbVar;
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
                int i3 = vc9Var.f;
                View view = vc9Var.a;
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
                                            spannableString.setSpan(new zcc(gl.o()), 0, spannableString.length(), 33);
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
                                            int i9 = zsb.k7;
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
                                spb spbVar2 = (spb) view;
                                i61 i61Var = l71Var.getMessagesController().i4;
                                int i10 = h71Var.c;
                                int size = i61Var.d(((h71) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = ue6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = i61.f(i61Var.c(i10));
                                if (((h71) arrayList.get(i)).c == 0) {
                                    spbVar = spbVar2;
                                    spbVar.r(ue6.M0(2131746474, null), f4, true, 2131232157, -11565578, -13276952, true);
                                } else {
                                    spbVar = spbVar2;
                                    if (((h71) arrayList.get(i)).c == 1) {
                                        spbVar.r(ue6.M0(2131749203, null), f4, true, 2131232156, -11154873, -14175180, true);
                                    } else if (((h71) arrayList.get(i)).c == 2) {
                                        spbVar.r(ue6.M0(2131752623, null), f4, true, 2131232155, -1007845, -1996271, true);
                                    } else if (((h71) arrayList.get(i)).c == 3) {
                                        spbVar.r(ue6.M0(2131752619, null), f4, false, 2131232162, -765355, -2148011, false);
                                    }
                                }
                                spbVar.setSubtitle(str);
                                return;
                            }
                            li5 li5Var = (li5) view;
                            li5Var.setText(((h71) arrayList.get(i)).d);
                            ((h71) arrayList.get(i)).getClass();
                            li5Var.setTopMargin(15);
                            ((h71) arrayList.get(i)).getClass();
                            li5Var.setBottomMargin(0);
                            return;
                        }
                        final cab cabVar = (cab) view;
                        boolean z6 = l71Var.L;
                        long j4 = l71Var.e;
                        long j5 = l71Var.H;
                        long j6 = l71Var.J;
                        long j7 = l71Var.I;
                        wj4 wj4Var = cabVar.J;
                        View view2 = cabVar.x;
                        TextView textView = cabVar.n;
                        TextView textView2 = cabVar.h;
                        TextView textView3 = cabVar.w;
                        qrb qrbVar = cabVar.E;
                        cabVar.e = z6;
                        TextView textView4 = cabVar.r;
                        textView4.setText(ue6.a0("TotalDeviceFreeSize", null, 2131743620, gl.j0(j6, false, false)));
                        TextView textView5 = cabVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(ue6.a0("TotalDeviceSize", null, 2131743619, gl.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            qrbVar.setVisibility(8);
                            cabVar.F = 0.0f;
                            cabVar.G = 0.0f;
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
                                qrbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                qrbVar.c(ue6.M0(2131752004, null), gl.j0(j5, false, false), false, true);
                                textView2.setText(ue6.a0("TelegramCacheSize", null, 2131743891, gl.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(ue6.a0("LocalDatabaseSize", null, 2131748515, gl.j0(j4, false, false)));
                                view2.setVisibility(8);
                                qrbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (cabVar.F != f6) {
                                ValueAnimator valueAnimator = cabVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(cabVar.F, f6);
                                cabVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        cab cabVar2 = cabVar;
                                        cabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                cabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                cabVar2.invalidate();
                                                return;
                                            default:
                                                cabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                cabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                cabVar.H.start();
                            }
                            if (cabVar.G != f7) {
                                ValueAnimator valueAnimator2 = cabVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(cabVar.G, f7);
                                cabVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        cab cabVar2 = cabVar;
                                        cabVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                cabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                cabVar2.invalidate();
                                                return;
                                            default:
                                                cabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                cabVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                cabVar.I.start();
                            }
                        }
                        xtb.X(qrbVar.getTextView(), zsb.G6, null);
                        cabVar.requestLayout();
                        return;
                    }
                    ((iqb) view).setText(gl.T2(h71Var.e));
                    return;
                }
                qrb qrbVar2 = (qrb) view;
                if (i == l71Var.K) {
                    qrbVar2.c(ue6.M0(2131748180, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ut7 ut7Var = (ut7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((ut7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = vc9Var.f;
                    View view3 = vc9Var.a;
                    switch (i12) {
                        case 0:
                            ((li5) view3).setText(ut7Var.e);
                            return;
                        case 1:
                            ((wpb) view3).f(String.valueOf(ut7Var.e), ut7Var.i, z3);
                            return;
                        case 2:
                            ((vfc) view3).f(ut7Var.g, null, z3);
                            return;
                        case 3:
                            ((ypb) view3).b(ut7Var.h, String.valueOf(ut7Var.e), z3);
                            return;
                        case 4:
                            iqb iqbVar = (iqb) view3;
                            if (ut7Var.e == null) {
                                iqbVar.setFixedSize(12);
                                iqbVar.setText(null);
                                return;
                            }
                            iqbVar.setFixedSize(0);
                            iqbVar.setText(ut7Var.e);
                            return;
                        case 5:
                            ((qrb) view3).c(ut7Var.e, ut7Var.f, false, z3);
                            return;
                        case 6:
                            ws7 ws7Var = (ws7) view3;
                            ws7Var.setDrawLine(true);
                            ws7Var.setChecked(ut7Var.i);
                            ws7Var.b(ut7Var.e, ut7Var.f, ut7Var.d, ut7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            spb spbVar3 = (spb) view3;
                            if (ut7Var.d == 0) {
                                spbVar3.g(-1, zsb.p7);
                                spbVar3.k(String.valueOf(ut7Var.e), z3);
                                return;
                            }
                            spbVar3.g(zsb.v6, zsb.u6);
                            spbVar3.o(ut7Var.d, String.valueOf(ut7Var.e), z3);
                            return;
                        case 8:
                            tt7 tt7Var = (tt7) view3;
                            tt7Var.g(zsb.v6, zsb.u6);
                            String str3 = ut7Var.e;
                            if (ut7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = tt7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            vo8.t(animate.rotation(f3), q53.h, 340L);
                            tt7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        rm4 rm4Var;
        int i2;
        i71 i71Var;
        vsb vsbVar;
        FrameLayout ws7Var;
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
                            ev8 ev8Var = new ev8((byte) 12, context, frameLayout);
                            frameLayout.f = ev8Var;
                            frameLayout.addView(ev8Var, rxe.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, rxe.c(-2.0f, -1));
                            xv8 xv8Var = new xv8(context, (byte) 14);
                            linearLayout.addView(xv8Var, rxe.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = zsb.y6;
                            xtb.X(textView, i4, null);
                            String M0 = ue6.M0(2131752616, "CalculatingSize");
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
                            xtb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            xtb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            xtb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            xtb.X(textView5, i4, null);
                            frameLayout.y = zsb.w0(null, zsb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(zsb.K(gl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(zsb.K(gl.M(10.0f), yn2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(zsb.K(gl.M(10.0f), yn2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(zsb.K(gl.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            xv8Var.addView(textView, rxe.c(-2.0f, -2));
                            xv8Var.addView(textView3, rxe.c(-2.0f, -2));
                            xv8Var.addView(textView2, rxe.c(-2.0f, -2));
                            xv8Var.addView(textView5, rxe.c(-2.0f, -2));
                            xv8Var.addView(textView4, rxe.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, rxe.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            xtb.h(zsb.d7, null, view);
                            qrb qrbVar = new qrb(frameLayout.getContext());
                            frameLayout.E = qrbVar;
                            linearLayout.addView(qrbVar, rxe.o(-1, -2));
                            rm4Var = frameLayout;
                            break;
                        case 3:
                            rm4Var = new li5(context);
                            break;
                        case 4:
                            vra vraVar = new vra(context, null);
                            vraVar.setCallback(new cn0((byte) 15));
                            int i5 = sja.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            vraVar.b(i2, null, ue6.G(3, "Days", new Object[0]), ue6.G(1, "Weeks", new Object[0]), ue6.G(1, "Months", new Object[0]), ue6.M0(2131748805, null));
                            rm4Var = vraVar;
                            break;
                        case 5:
                            rm4Var = new k71(l71Var.getParentActivity(), l71Var.getResourceProvider());
                            break;
                        case 6:
                            rm4 rm4Var2 = new rm4(l71Var.getParentActivity(), null);
                            rm4Var2.setIsSingleCell(true);
                            rm4Var2.setItemsCount(3);
                            rm4Var2.setIgnoreHeightCheck(true);
                            rm4Var2.setViewType(25);
                            rm4Var = rm4Var2;
                            break;
                        case 7:
                            rm4Var = new spb(context);
                            break;
                        case 8:
                            tpa tpaVar = l71Var.c0;
                            tpaVar.getClass();
                            View ev8Var2 = new ev8((byte) 8, context, tpaVar);
                            ev8Var2.setTag(-33024);
                            ev8Var2.setLayoutParams(new hc9(-1, -1));
                            i71Var = ev8Var2;
                            rm4Var = i71Var;
                            break;
                        case 9:
                            i71 i71Var2 = new i71(this, context);
                            l71Var.X = i71Var2;
                            i71Var2.setTag(-33024);
                            i71Var = i71Var2;
                            rm4Var = i71Var;
                            break;
                        case 10:
                            z61 z61Var = new z61(l71Var, context);
                            l71Var.Y = z61Var;
                            z61Var.setTag(-33024);
                            rm4Var = z61Var;
                            break;
                        case 11:
                            i71Var = new vh2(this.e, 4, 21, false, l71Var.getResourceProvider());
                            rm4Var = i71Var;
                            break;
                        case 12:
                            rm4 rm4Var3 = new rm4(l71Var.getParentActivity(), null);
                            rm4Var3.setIsSingleCell(true);
                            rm4Var3.setItemsCount(1);
                            rm4Var3.setIgnoreHeightCheck(true);
                            rm4Var3.setViewType(26);
                            rm4Var = rm4Var3;
                            break;
                        case 13:
                            d71 d71Var = new d71(l71Var, context);
                            l71Var.Z = d71Var;
                            rm4Var = d71Var;
                            break;
                        case 14:
                            vra vraVar2 = new vra(context, null);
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
                                    strArr[i6] = ue6.M0(2131747925, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            vraVar2.setCallback(new ng0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(sja.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            vraVar2.b(indexOf2, null, strArr);
                            rm4Var = vraVar2;
                            break;
                        default:
                            rm4Var = new iqb(context);
                            break;
                    }
                } else {
                    rm4Var = new qrb(context);
                }
                return new vc9(rm4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        ws7Var = new li5(context);
                        break;
                    case 1:
                        ws7Var = new wpb(context);
                        break;
                    case 2:
                        ws7Var = new vfc(context, 6, 0, false);
                        break;
                    case 3:
                        ws7Var = new ypb(context, null);
                        break;
                    case 4:
                        ws7Var = new iqb(context);
                        break;
                    case 5:
                        ws7Var = new qrb(context);
                        break;
                    case 6:
                        vsbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        ws7Var = new ws7(this.e, 21, 64, true, vsbVar);
                        break;
                    case 7:
                    default:
                        ws7Var = new spb(context);
                        break;
                    case 8:
                        ?? spbVar = new spb(context);
                        ImageView imageView = new ImageView(context);
                        spbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        xtb.s(imageView, zsb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232138);
                        if (ue6.a0) {
                            i3 = 3;
                        }
                        spbVar.addView(imageView, rxe.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        ws7Var = spbVar;
                        break;
                }
                return new vc9(ws7Var);
        }
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean v;
        ut7 ut7Var;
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
                    int b = vc9Var.b();
                    View view = vc9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        ut7Var = (ut7) arrayList3.get(b);
                    } else {
                        ut7Var = null;
                    }
                    if (ut7Var == null || ut7Var.c != 102) {
                        int i2 = vc9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((qrb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((ypb) view).a(null, v);
                                return;
                            }
                            ((wpb) view).e(null, v);
                            return;
                        }
                        ((li5) view).a(null, v);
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
