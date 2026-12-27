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
public final class v91 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public v91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i;
        switch (this.d) {
            case 0:
                x91 x91Var = (x91) this.f;
                if (pp9Var.b() != x91Var.N && (((i = pp9Var.f) != 2 || x91Var.K <= 0 || x91Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = pp9Var.f;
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
                return ((x91) eVar).j0.size();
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
                return ((s91) ((x91) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((l58) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        String str;
        hod hodVar;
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
                x91 x91Var = (x91) eVar;
                ArrayList arrayList = x91Var.j0;
                s91 s91Var = (s91) arrayList.get(i);
                int i3 = pp9Var.f;
                View view = pp9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            x91Var.G0();
                                            return;
                                        case 10:
                                            k91 k91Var = x91Var.b0;
                                            if (k91Var != null && !x91Var.O) {
                                                long j = x91Var.K;
                                                if (j <= 0) {
                                                    z4 = false;
                                                }
                                                long j2 = x91Var.L;
                                                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j) / ((float) j2);
                                                }
                                                long j3 = x91Var.M;
                                                if (j3 > 0 && i4 > 0) {
                                                    f2 = ((float) (j2 - j3)) / ((float) j2);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                k91Var.b(f, f2, z4);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            al2 al2Var = (al2) view;
                                            int i5 = s91Var.f;
                                            if (i5 < 0) {
                                                z = x91Var.w0();
                                            } else {
                                                z = x91Var.d[i5];
                                            }
                                            boolean z5 = z;
                                            String str2 = s91Var.d;
                                            int[] iArr = x91Var.Y;
                                            int i6 = s91Var.f;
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
                                            spannableString.setSpan(new ice(an.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = an.j0(s91Var.g, false, false);
                                            if (s91Var.f >= 0 ? !s91Var.j : !x91Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            al2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = s91Var.h;
                                            int i9 = ord.e7;
                                            wk2 wk2Var = al2Var.r;
                                            if (wk2Var != null) {
                                                wk2Var.b(i8, i8, i9);
                                            }
                                            if (s91Var.f < 0) {
                                                bool = Boolean.valueOf(x91Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            al2Var.setCollapsed(bool);
                                            if (s91Var.f == -1) {
                                                al2Var.d(new t91(this, (byte) 0), new s(this, al2Var, (byte) 27));
                                            } else {
                                                al2Var.d(null, null);
                                            }
                                            al2Var.setPad(s91Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                hod hodVar2 = (hod) view;
                                t81 t81Var = x91Var.getMessagesController().n4;
                                int i10 = s91Var.c;
                                int size = t81Var.d(((s91) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = qo6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = t81.f(t81Var.c(i10));
                                if (((s91) arrayList.get(i)).c == 0) {
                                    hodVar = hodVar2;
                                    hodVar.r(qo6.M0(2131746319, null), f4, true, 2131232164, -11565578, -13276952, true);
                                } else {
                                    hodVar = hodVar2;
                                    if (((s91) arrayList.get(i)).c == 1) {
                                        hodVar.r(qo6.M0(2131749099, null), f4, true, 2131232163, -11154873, -14175180, true);
                                    } else if (((s91) arrayList.get(i)).c == 2) {
                                        hodVar.r(qo6.M0(2131752593, null), f4, true, 2131232162, -1007845, -1996271, true);
                                    } else if (((s91) arrayList.get(i)).c == 3) {
                                        hodVar.r(qo6.M0(2131752589, null), f4, false, 2131232169, -765355, -2148011, false);
                                    }
                                }
                                hodVar.setSubtitle(str);
                                return;
                            }
                            or5 or5Var = (or5) view;
                            or5Var.setText(((s91) arrayList.get(i)).d);
                            ((s91) arrayList.get(i)).getClass();
                            or5Var.setTopMargin(15);
                            ((s91) arrayList.get(i)).getClass();
                            or5Var.setBottomMargin(0);
                            return;
                        }
                        final oob oobVar = (oob) view;
                        boolean z6 = x91Var.O;
                        long j4 = x91Var.e;
                        long j5 = x91Var.K;
                        long j6 = x91Var.M;
                        long j7 = x91Var.L;
                        mq4 mq4Var = oobVar.M;
                        View view2 = oobVar.x;
                        TextView textView = oobVar.n;
                        TextView textView2 = oobVar.h;
                        TextView textView3 = oobVar.w;
                        fqd fqdVar = oobVar.H;
                        oobVar.e = z6;
                        TextView textView4 = oobVar.r;
                        textView4.setText(qo6.a0("TotalDeviceFreeSize", null, 2131743422, an.j0(j6, false, false)));
                        TextView textView5 = oobVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(qo6.a0("TotalDeviceSize", null, 2131743421, an.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            fqdVar.setVisibility(8);
                            oobVar.I = 0.0f;
                            oobVar.J = 0.0f;
                            if (mq4Var != null) {
                                mq4Var.c(textView3);
                            }
                        } else {
                            if (mq4Var != null) {
                                mq4Var.D(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j5 > 0) {
                                i2 = 0;
                                view2.setVisibility(0);
                                fqdVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                fqdVar.c(qo6.M0(2131751970, null), an.j0(j5, false, false), false, true);
                                textView2.setText(qo6.a0("TelegramCacheSize", null, 2131743695, an.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(qo6.a0("LocalDatabaseSize", null, 2131748408, an.j0(j4, false, false)));
                                view2.setVisibility(8);
                                fqdVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (oobVar.I != f6) {
                                ValueAnimator valueAnimator = oobVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(oobVar.I, f6);
                                oobVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        oob oobVar2 = oobVar;
                                        oobVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                oobVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                oobVar2.invalidate();
                                                return;
                                            default:
                                                oobVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                oobVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                oobVar.K.start();
                            }
                            if (oobVar.J != f7) {
                                ValueAnimator valueAnimator2 = oobVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(oobVar.J, f7);
                                oobVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        oob oobVar2 = oobVar;
                                        oobVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                oobVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                oobVar2.invalidate();
                                                return;
                                            default:
                                                oobVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                oobVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                oobVar.L.start();
                            }
                        }
                        qsd.X(fqdVar.getTextView(), ord.A6, null);
                        oobVar.requestLayout();
                        return;
                    }
                    ((xod) view).setText(an.X2(s91Var.e));
                    return;
                }
                fqd fqdVar2 = (fqd) view;
                if (i == x91Var.N) {
                    fqdVar2.c(qo6.M0(2131748068, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    l58 l58Var = (l58) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((l58) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = pp9Var.f;
                    View view3 = pp9Var.a;
                    switch (i12) {
                        case 0:
                            ((or5) view3).setText(l58Var.e);
                            return;
                        case 1:
                            ((lod) view3).f(String.valueOf(l58Var.e), l58Var.i, z3);
                            return;
                        case 2:
                            ((jfe) view3).f(l58Var.g, null, z3);
                            return;
                        case 3:
                            ((nod) view3).b(l58Var.h, String.valueOf(l58Var.e), z3);
                            return;
                        case 4:
                            xod xodVar = (xod) view3;
                            if (l58Var.e == null) {
                                xodVar.setFixedSize(12);
                                xodVar.setText(null);
                                return;
                            }
                            xodVar.setFixedSize(0);
                            xodVar.setText(l58Var.e);
                            return;
                        case 5:
                            ((fqd) view3).c(l58Var.e, l58Var.f, false, z3);
                            return;
                        case 6:
                            p48 p48Var = (p48) view3;
                            p48Var.setDrawLine(true);
                            p48Var.setChecked(l58Var.i);
                            p48Var.b(l58Var.e, l58Var.f, l58Var.d, l58Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            hod hodVar3 = (hod) view3;
                            if (l58Var.d == 0) {
                                hodVar3.g(-1, ord.j7);
                                hodVar3.k(String.valueOf(l58Var.e), z3);
                                return;
                            }
                            hodVar3.g(ord.p6, ord.o6);
                            hodVar3.o(l58Var.d, String.valueOf(l58Var.e), z3);
                            return;
                        case 8:
                            k58 k58Var = (k58) view3;
                            k58Var.g(ord.p6, ord.o6);
                            String str3 = l58Var.e;
                            if (l58Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = k58Var.e0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            g19.u(animate.rotation(f3), d93.h, 340L);
                            k58Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        it4 it4Var;
        int i2;
        u91 u91Var;
        krd krdVar;
        FrameLayout p48Var;
        byte b = this.d;
        int i3 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                x91 x91Var = (x91) eVar;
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
                            dh1 dh1Var = new dh1(220, 255);
                            frameLayout.P = dh1Var;
                            frameLayout.setWillNotDraw(false);
                            dh1Var.k = false;
                            paint.setStrokeWidth(an.M(6.0f));
                            paint2.setStrokeWidth(an.M(6.0f));
                            paint3.setStrokeWidth(an.M(6.0f));
                            paint4.setStrokeWidth(an.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            u79 u79Var = new u79((byte) 12, context, frameLayout);
                            frameLayout.f = u79Var;
                            frameLayout.addView(u79Var, tzg.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, tzg.c(-2.0f, -1));
                            k79 k79Var = new k79(context, (byte) 14);
                            linearLayout.addView(k79Var, tzg.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = ord.s6;
                            qsd.X(textView, i4, null);
                            String M0 = qo6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                mq4 mq4Var = new mq4(textView);
                                frameLayout.M = mq4Var;
                                mq4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView5, i4, null);
                            frameLayout.y = ord.v0(null, ord.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            k79Var.addView(textView, tzg.c(-2.0f, -2));
                            k79Var.addView(textView3, tzg.c(-2.0f, -2));
                            k79Var.addView(textView2, tzg.c(-2.0f, -2));
                            k79Var.addView(textView5, tzg.c(-2.0f, -2));
                            k79Var.addView(textView4, tzg.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, tzg.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            qsd.h(ord.X6, null, view);
                            fqd fqdVar = new fqd(frameLayout.getContext());
                            frameLayout.H = fqdVar;
                            linearLayout.addView(fqdVar, tzg.o(-1, -2));
                            it4Var = frameLayout;
                            break;
                        case 3:
                            it4Var = new or5(context);
                            break;
                        case 4:
                            e6b e6bVar = new e6b(context, null);
                            e6bVar.setCallback(new lo0((byte) 17));
                            int i5 = pxa.E;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            e6bVar.b(i2, null, qo6.G(3, "Days", new Object[0]), qo6.G(1, "Weeks", new Object[0]), qo6.G(1, "Months", new Object[0]), qo6.M0(2131748701, null));
                            it4Var = e6bVar;
                            break;
                        case 5:
                            it4Var = new w91(x91Var.getParentActivity(), x91Var.getResourceProvider());
                            break;
                        case 6:
                            it4 it4Var2 = new it4(x91Var.getParentActivity(), null);
                            it4Var2.setIsSingleCell(true);
                            it4Var2.setItemsCount(3);
                            it4Var2.setIgnoreHeightCheck(true);
                            it4Var2.setViewType(25);
                            it4Var = it4Var2;
                            break;
                        case 7:
                            it4Var = new hod(context);
                            break;
                        case 8:
                            k3b k3bVar = x91Var.f0;
                            k3bVar.getClass();
                            View u79Var2 = new u79((byte) 9, context, k3bVar);
                            u79Var2.setTag(-33024);
                            u79Var2.setLayoutParams(new bp9(-1, -1));
                            u91Var = u79Var2;
                            it4Var = u91Var;
                            break;
                        case 9:
                            u91 u91Var2 = new u91(this, context);
                            x91Var.a0 = u91Var2;
                            u91Var2.setTag(-33024);
                            u91Var = u91Var2;
                            it4Var = u91Var;
                            break;
                        case 10:
                            k91 k91Var = new k91(x91Var, context);
                            x91Var.b0 = k91Var;
                            k91Var.setTag(-33024);
                            it4Var = k91Var;
                            break;
                        case 11:
                            it4Var = new al2(4, 21, x91Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            it4 it4Var3 = new it4(x91Var.getParentActivity(), null);
                            it4Var3.setIsSingleCell(true);
                            it4Var3.setItemsCount(1);
                            it4Var3.setIgnoreHeightCheck(true);
                            it4Var3.setViewType(26);
                            it4Var = it4Var3;
                            break;
                        case 13:
                            o91 o91Var = new o91(x91Var, context);
                            x91Var.c0 = o91Var;
                            it4Var = o91Var;
                            break;
                        case 14:
                            e6b e6bVar2 = new e6b(context, null);
                            float f = ((int) ((x91Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i6] = qo6.M0(2131747771, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            e6bVar2.setCallback(new tg0(arrayList, (byte) 26));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(pxa.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            e6bVar2.b(indexOf2, null, strArr);
                            it4Var = e6bVar2;
                            break;
                        default:
                            it4Var = new xod(context);
                            break;
                    }
                } else {
                    it4Var = new fqd(context);
                }
                return new pp9(it4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        p48Var = new or5(context);
                        break;
                    case 1:
                        p48Var = new lod(context);
                        break;
                    case 2:
                        p48Var = new jfe(context, 6, 0, false);
                        break;
                    case 3:
                        p48Var = new nod(context, null);
                        break;
                    case 4:
                        p48Var = new xod(context);
                        break;
                    case 5:
                        p48Var = new fqd(context);
                        break;
                    case 6:
                        krdVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        p48Var = new p48(21, 64, krdVar, this.e, true);
                        break;
                    case 7:
                    default:
                        p48Var = new hod(context);
                        break;
                    case 8:
                        ?? hodVar = new hod(context);
                        ImageView imageView = new ImageView(context);
                        hodVar.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        qsd.s(imageView, ord.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232145);
                        if (qo6.a0) {
                            i3 = 3;
                        }
                        hodVar.addView(imageView, tzg.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        p48Var = hodVar;
                        break;
                }
                return new pp9(p48Var);
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean v;
        l58 l58Var;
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
                    int b = pp9Var.b();
                    View view = pp9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        l58Var = (l58) arrayList3.get(b);
                    } else {
                        l58Var = null;
                    }
                    if (l58Var == null || l58Var.c != 102) {
                        int i2 = pp9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((fqd) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((nod) view).a(null, v);
                                return;
                            }
                            ((lod) view).e(null, v);
                            return;
                        }
                        ((or5) view).a(null, v);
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
