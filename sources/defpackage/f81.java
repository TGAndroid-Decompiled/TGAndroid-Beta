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
public final class f81 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public f81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i;
        switch (this.d) {
            case 0:
                h81 h81Var = (h81) this.f;
                if (rc9Var.b() != h81Var.N && (((i = rc9Var.f) != 2 || h81Var.K <= 0 || h81Var.O) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            case 1:
                int i2 = rc9Var.f;
                if (i2 == 3 || i2 == 0 || i2 == 2 || i2 == 5 || i2 == 9 || i2 == 11) {
                    return false;
                }
                return true;
            default:
                int i3 = rc9Var.f;
                if (i3 == 0 || i3 == 4) {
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
                return ((h81) eVar).j0.size();
            case 1:
                return ((yh4) eVar).T.size();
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
                return ((c81) ((h81) eVar).j0.get(i)).a;
            case 1:
                th4 th4Var = (th4) ((yh4) eVar).T.get(i);
                if (th4Var == null) {
                    return 3;
                }
                return th4Var.a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList.size()) {
                    return ((dv7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        long j;
        String str;
        rre rreVar;
        float f;
        float f2;
        boolean z;
        String format;
        boolean z2;
        Boolean bool;
        boolean z3;
        String M0;
        String M02;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        boolean z4;
        float f5;
        byte b = this.d;
        int i5 = -1;
        e eVar = this.f;
        boolean z5 = true;
        boolean z6 = false;
        switch (b) {
            case 0:
                h81 h81Var = (h81) eVar;
                ArrayList arrayList = h81Var.j0;
                c81 c81Var = (c81) arrayList.get(i);
                int i6 = rc9Var.f;
                View view = rc9Var.a;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 7) {
                                    switch (i6) {
                                        case 9:
                                            h81Var.F0();
                                            return;
                                        case 10:
                                            u71 u71Var = h81Var.b0;
                                            if (u71Var != null && !h81Var.O) {
                                                long j2 = h81Var.K;
                                                if (j2 <= 0) {
                                                    z5 = false;
                                                }
                                                long j3 = h81Var.L;
                                                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                                if (i7 <= 0) {
                                                    f = 0.0f;
                                                } else {
                                                    f = ((float) j2) / ((float) j3);
                                                }
                                                long j4 = h81Var.M;
                                                if (j4 > 0 && i7 > 0) {
                                                    f2 = ((float) (j3 - j4)) / ((float) j3);
                                                } else {
                                                    f2 = 0.0f;
                                                }
                                                u71Var.b(f, f2, z5);
                                                return;
                                            }
                                            return;
                                        case 11:
                                            bh2 bh2Var = (bh2) view;
                                            int i8 = c81Var.f;
                                            if (i8 < 0) {
                                                z = h81Var.v0();
                                            } else {
                                                z = h81Var.d[i8];
                                            }
                                            boolean z7 = z;
                                            String str2 = c81Var.d;
                                            int[] iArr = h81Var.Y;
                                            int i9 = c81Var.f;
                                            if (i9 < 0) {
                                                i9 = 9;
                                            }
                                            int i10 = iArr[i9];
                                            if (i10 <= 0) {
                                                format = String.format("<%.1f%%", Float.valueOf(1.0f));
                                            } else {
                                                format = String.format("%d%%", Integer.valueOf(i10));
                                            }
                                            SpannableString spannableString = new SpannableString(format);
                                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                                            spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = pm.j0(c81Var.g, false, false);
                                            if (c81Var.f >= 0 ? !c81Var.j : !h81Var.P) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            bh2Var.e(spannableStringBuilder, j0, z7, z2, false);
                                            int i11 = c81Var.h;
                                            int i12 = ave.e7;
                                            xg2 xg2Var = bh2Var.r;
                                            if (xg2Var != null) {
                                                xg2Var.b(i11, i11, i12);
                                            }
                                            if (c81Var.f < 0) {
                                                bool = Boolean.valueOf(h81Var.P);
                                            } else {
                                                bool = null;
                                            }
                                            bh2Var.setCollapsed(bool);
                                            if (c81Var.f == -1) {
                                                bh2Var.d(new d81(this, (byte) 0), new s(this, bh2Var, (byte) 27));
                                            } else {
                                                bh2Var.d(null, null);
                                            }
                                            bh2Var.setPad(c81Var.i ? 1 : 0);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                rre rreVar2 = (rre) view;
                                e71 e71Var = h81Var.getMessagesController().n4;
                                int i13 = c81Var.c;
                                int size = e71Var.d(((c81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = rf6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f6 = e71.f(e71Var.c(i13));
                                if (((c81) arrayList.get(i)).c == 0) {
                                    rreVar = rreVar2;
                                    rreVar.r(rf6.M0(2131746286, null), f6, true, 2131232164, -11565578, -13276952, true);
                                } else if (((c81) arrayList.get(i)).c == 1) {
                                    rreVar = rreVar2;
                                    rreVar.r(rf6.M0(2131749099, null), f6, true, 2131232163, -11154873, -14175180, true);
                                } else if (((c81) arrayList.get(i)).c == 2) {
                                    rreVar = rreVar2;
                                    rreVar.r(rf6.M0(2131752593, null), f6, true, 2131232162, -1007845, -1996271, true);
                                } else if (((c81) arrayList.get(i)).c == 3) {
                                    rreVar = rreVar2;
                                    rreVar.r(rf6.M0(2131752589, null), f6, false, 2131232169, -765355, -2148011, false);
                                } else {
                                    rreVar = rreVar2;
                                }
                                rreVar.setSubtitle(str);
                                return;
                            }
                            xi5 xi5Var = (xi5) view;
                            xi5Var.setText(((c81) arrayList.get(i)).d);
                            ((c81) arrayList.get(i)).getClass();
                            xi5Var.setTopMargin(15);
                            ((c81) arrayList.get(i)).getClass();
                            xi5Var.setBottomMargin(0);
                            return;
                        }
                        final v7b v7bVar = (v7b) view;
                        boolean z8 = h81Var.O;
                        long j5 = h81Var.e;
                        long j6 = h81Var.K;
                        long j7 = h81Var.M;
                        long j8 = h81Var.L;
                        gk4 gk4Var = v7bVar.M;
                        View view2 = v7bVar.x;
                        TextView textView = v7bVar.n;
                        TextView textView2 = v7bVar.h;
                        TextView textView3 = v7bVar.w;
                        pte pteVar = v7bVar.H;
                        v7bVar.e = z8;
                        TextView textView4 = v7bVar.r;
                        textView4.setText(rf6.a0("TotalDeviceFreeSize", null, 2131743386, pm.j0(j7, false, false)));
                        TextView textView5 = v7bVar.s;
                        long j9 = j8 - j7;
                        textView5.setText(rf6.a0("TotalDeviceSize", null, 2131743385, pm.j0(j9, false, false)));
                        if (z8) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            pteVar.setVisibility(8);
                            v7bVar.I = 0.0f;
                            v7bVar.J = 0.0f;
                            if (gk4Var != null) {
                                gk4Var.c(textView3);
                            }
                        } else {
                            if (gk4Var != null) {
                                gk4Var.Q(textView3);
                            }
                            textView3.setVisibility(8);
                            if (j6 > 0) {
                                view2.setVisibility(0);
                                pteVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                pteVar.c(rf6.M0(2131751970, null), pm.j0(j6, false, false), false, true);
                                textView2.setText(rf6.a0("TelegramCacheSize", null, 2131743659, pm.j0(j6 + j5, false, false)));
                                j = j5;
                            } else {
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                j = j5;
                                textView.setText(rf6.a0("LocalDatabaseSize", null, 2131748405, pm.j0(j, false, false)));
                                view2.setVisibility(8);
                                pteVar.setVisibility(8);
                            }
                            textView4.setVisibility(0);
                            textView5.setVisibility(0);
                            float f7 = (float) j8;
                            float f8 = ((float) (j6 + j)) / f7;
                            float f9 = ((float) j9) / f7;
                            if (v7bVar.I != f8) {
                                ValueAnimator valueAnimator = v7bVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(v7bVar.I, f8);
                                v7bVar.K = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        v7b v7bVar2 = v7bVar;
                                        v7bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                v7bVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                v7bVar2.invalidate();
                                                return;
                                            default:
                                                v7bVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                v7bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                v7bVar.K.start();
                            }
                            if (v7bVar.J != f9) {
                                ValueAnimator valueAnimator2 = v7bVar.L;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(v7bVar.J, f9);
                                v7bVar.L = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        v7b v7bVar2 = v7bVar;
                                        v7bVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                v7bVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                v7bVar2.invalidate();
                                                return;
                                            default:
                                                v7bVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                v7bVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                v7bVar.L.start();
                            }
                        }
                        bwe.X(pteVar.getTextView(), ave.A6, null);
                        v7bVar.requestLayout();
                        return;
                    }
                    ((hse) view).setText(pm.X2(c81Var.e));
                    return;
                }
                pte pteVar2 = (pte) view;
                if (i == h81Var.N) {
                    pteVar2.c(rf6.M0(2131748035, null), null, false, false);
                    return;
                }
                return;
            case 1:
                yh4 yh4Var = (yh4) eVar;
                ArrayList arrayList2 = yh4Var.T;
                th4 th4Var = (th4) arrayList2.get(i);
                if (th4Var != null) {
                    int i14 = i + 1;
                    if (i14 < arrayList2.size() && (i4 = ((th4) arrayList2.get(i14)).a) != 3 && i4 != 6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i15 = rc9Var.f;
                    View view3 = rc9Var.a;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            if (i15 != 4) {
                                switch (i15) {
                                    case 6:
                                        ((hse) view3).setText(th4Var.d);
                                        return;
                                    case 7:
                                        ((oh4) view3).c(th4Var.m, z3);
                                        return;
                                    case 8:
                                        mh4 mh4Var = (mh4) view3;
                                        if (mh4Var.c != z3) {
                                            mh4Var.c = z3;
                                            mh4Var.setWillNotDraw(!z3);
                                            return;
                                        }
                                        return;
                                    case 9:
                                        rh4 rh4Var = (rh4) view3;
                                        yh4Var.M = rh4Var;
                                        rh4Var.e(pn.cloneSpans(yh4Var.x, -1, rh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                        rh4 rh4Var2 = yh4Var.M;
                                        if (yh4Var.getUserConfig().p()) {
                                            i5 = yh4Var.I;
                                        }
                                        rh4Var2.d(i5, false);
                                        yh4Var.M.setText(rf6.M0(2131750540, null));
                                        return;
                                    case 10:
                                        r98 r98Var = (r98) view3;
                                        r98Var.setCloseAsLock(!yh4Var.getUserConfig().p());
                                        if (yh4Var.getUserConfig().p()) {
                                            i5 = yh4Var.I;
                                        }
                                        r98Var.a(i5, false);
                                        r98Var.setOnColorClick(new mw1(this, r98Var, (byte) 23));
                                        return;
                                    case 11:
                                        sh4 sh4Var = (sh4) view3;
                                        yh4Var.N = sh4Var;
                                        sh4Var.setText(th4Var.d);
                                        ek ekVar = sh4Var.r;
                                        ekVar.setText(th4Var.e);
                                        ekVar.setOnClickListener(th4Var.c);
                                        return;
                                    default:
                                        return;
                                }
                            }
                            kh4 kh4Var = (kh4) view3;
                            boolean z9 = th4Var.l;
                            ImageView imageView = kh4Var.a;
                            TextView textView6 = kh4Var.b;
                            if (z9) {
                                i2 = ave.k7;
                            } else {
                                i2 = ave.i6;
                            }
                            bwe.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                            if (z9) {
                                i3 = ave.j7;
                            } else {
                                i3 = ave.k6;
                            }
                            bwe.X(textView6, i3, null);
                            int i16 = th4Var.k;
                            String str3 = th4Var.d;
                            ImageView imageView2 = kh4Var.a;
                            if (!rf6.a0) {
                                i5 = 1;
                            }
                            if (i16 == 0) {
                                imageView2.setVisibility(8);
                            } else {
                                imageView2.setVisibility(0);
                                imageView2.setImageResource(i16);
                            }
                            float f10 = 72.0f;
                            if (rf6.a0) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView6.getLayoutParams();
                                if (i16 == 0) {
                                    f10 = 24.0f;
                                }
                                marginLayoutParams.rightMargin = pm.M(f10);
                            } else {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView6.getLayoutParams();
                                if (i16 == 0) {
                                    f10 = 24.0f;
                                }
                                marginLayoutParams2.leftMargin = pm.M(f10);
                            }
                            textView6.setText(str3);
                            if (!z3 && i16 != 0) {
                                z6 = true;
                            }
                            Boolean bool2 = kh4Var.e;
                            if (bool2 == null || bool2.booleanValue() != z6) {
                                kh4Var.e = Boolean.valueOf(z6);
                                if (kh4Var.c == i16) {
                                    textView6.clearAnimation();
                                    ViewPropertyAnimator animate = textView6.animate();
                                    if (z6) {
                                        f4 = pm.M(i5 * (-7));
                                    } else {
                                        f4 = 0.0f;
                                    }
                                    animate.translationX(f4).setDuration(180L).setInterpolator(t43.h).start();
                                } else {
                                    if (z6) {
                                        f3 = pm.M(i5 * (-7));
                                    } else {
                                        f3 = 0.0f;
                                    }
                                    textView6.setTranslationX(f3);
                                }
                            }
                            kh4Var.d = z3;
                            kh4Var.setWillNotDraw(!z3);
                            kh4Var.c = i16;
                            return;
                        }
                        whf whfVar = (whf) view3;
                        String str4 = th4Var.i;
                        if (str4 != null) {
                            whfVar.e(str4, th4Var.d, null, z3);
                            return;
                        }
                        long j10 = th4Var.h;
                        if (j10 > 0) {
                            s8d b2 = yh4Var.getMessagesController().b2(Long.valueOf(j10));
                            if (b2 != null) {
                                if (b2.bot) {
                                    M02 = rf6.M0(2131753111, null);
                                } else if (b2.contact) {
                                    M02 = rf6.M0(2131750715, null);
                                } else {
                                    M02 = rf6.M0(2131750642, null);
                                }
                                whfVar.e(b2, null, M02, z3);
                                return;
                            }
                            return;
                        }
                        iqb O0 = yh4Var.getMessagesController().O0(Long.valueOf(-j10));
                        if (O0 != null) {
                            if (gd2.Y(O0)) {
                                M0 = rf6.M0(2131751913, null);
                            } else if (O0.participants_count != 0) {
                                boolean V = gd2.V(O0);
                                int i17 = O0.participants_count;
                                if (V) {
                                    M0 = rf6.H(',', "Subscribers", i17);
                                } else {
                                    M0 = rf6.H(',', "Members", i17);
                                }
                            } else if (!gd2.t0(O0)) {
                                if (gd2.T(O0) && !O0.megagroup) {
                                    M0 = rf6.M0(2131752258, null);
                                } else {
                                    M0 = rf6.M0(2131748247, null);
                                }
                            } else if (gd2.T(O0) && !O0.megagroup) {
                                M0 = rf6.M0(2131752247, null);
                            } else {
                                M0 = rf6.M0(2131748244, null);
                            }
                            whfVar.e(O0, null, M0, z3);
                            return;
                        }
                        return;
                    }
                    xi5 xi5Var2 = (xi5) view3;
                    boolean z10 = th4Var.f;
                    String str5 = th4Var.d;
                    if (z10) {
                        xi5Var2.setText(yh4.M0(0, str5, false));
                        return;
                    } else {
                        xi5Var2.setText(str5);
                        return;
                    }
                }
                return;
            default:
                ArrayList arrayList3 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList3.size()) {
                    dv7 dv7Var = (dv7) arrayList3.get(i);
                    int i18 = i + 1;
                    if (i18 < arrayList3.size() && ((dv7) arrayList3.get(i18)).a != 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i19 = rc9Var.f;
                    View view4 = rc9Var.a;
                    switch (i19) {
                        case 0:
                            ((xi5) view4).setText(dv7Var.e);
                            return;
                        case 1:
                            ((vre) view4).f(String.valueOf(dv7Var.e), dv7Var.i, z4);
                            return;
                        case 2:
                            ((whf) view4).f(dv7Var.g, null, z4);
                            return;
                        case 3:
                            ((xre) view4).b(dv7Var.h, String.valueOf(dv7Var.e), z4);
                            return;
                        case 4:
                            hse hseVar = (hse) view4;
                            if (dv7Var.e == null) {
                                hseVar.setFixedSize(12);
                                hseVar.setText(null);
                                return;
                            }
                            hseVar.setFixedSize(0);
                            hseVar.setText(dv7Var.e);
                            return;
                        case 5:
                            ((pte) view4).c(dv7Var.e, dv7Var.f, false, z4);
                            return;
                        case 6:
                            iu7 iu7Var = (iu7) view4;
                            iu7Var.setDrawLine(true);
                            iu7Var.setChecked(dv7Var.i);
                            iu7Var.b(dv7Var.e, dv7Var.f, dv7Var.d, dv7Var.i, 0, false, z4, true);
                            return;
                        case 7:
                            rre rreVar3 = (rre) view4;
                            if (dv7Var.d == 0) {
                                rreVar3.g(-1, ave.j7);
                                rreVar3.k(String.valueOf(dv7Var.e), z4);
                                return;
                            }
                            rreVar3.g(ave.p6, ave.o6);
                            rreVar3.o(dv7Var.d, String.valueOf(dv7Var.e), z4);
                            return;
                        case 8:
                            cv7 cv7Var = (cv7) view4;
                            cv7Var.g(ave.p6, ave.o6);
                            String str6 = dv7Var.e;
                            if (dv7Var.d != 1) {
                                z5 = false;
                            }
                            ViewPropertyAnimator animate2 = cv7Var.e0.animate();
                            if (z5) {
                                f5 = 0.0f;
                            } else {
                                f5 = 180.0f;
                            }
                            qp8.u(animate2.rotation(f5), t43.h, 340L);
                            cv7Var.k(str6, z4);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        zm4 zm4Var;
        int i2;
        e81 e81Var;
        whf whfVar;
        int i3;
        int i4;
        float f;
        float f2;
        wue wueVar;
        FrameLayout iu7Var;
        byte b = this.d;
        int i5 = 5;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                h81 h81Var = (h81) eVar;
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
                            frameLayout.P = gf1Var;
                            frameLayout.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(pm.M(6.0f));
                            paint2.setStrokeWidth(pm.M(6.0f));
                            paint3.setStrokeWidth(pm.M(6.0f));
                            paint4.setStrokeWidth(pm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            ti8 ti8Var = new ti8((byte) 15, context, frameLayout);
                            frameLayout.f = ti8Var;
                            frameLayout.addView(ti8Var, g2i.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, g2i.c(-2.0f, -1));
                            yi8 yi8Var = new yi8(context, (byte) 19);
                            linearLayout.addView(yi8Var, g2i.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i6 = ave.s6;
                            bwe.X(textView, i6, null);
                            String M0 = rf6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                gk4 gk4Var = new gk4(textView);
                                frameLayout.M = gk4Var;
                                gk4Var.a0(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView2, i6, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView3, i6, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView4, i6, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            bwe.X(textView5, i6, null);
                            frameLayout.y = ave.v0(null, ave.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            yi8Var.addView(textView, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView3, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView2, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView5, g2i.c(-2.0f, -2));
                            yi8Var.addView(textView4, g2i.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, g2i.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            bwe.h(ave.X6, null, view);
                            pte pteVar = new pte(frameLayout.getContext());
                            frameLayout.H = pteVar;
                            linearLayout.addView(pteVar, g2i.o(-1, -2));
                            zm4Var = frameLayout;
                            break;
                        case 3:
                            zm4Var = new xi5(context);
                            break;
                        case 4:
                            fqa fqaVar = new fqa(context, null);
                            fqaVar.setCallback(new jn0((byte) 17));
                            int i7 = oia.E;
                            if (i7 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i7 + 1;
                            }
                            fqaVar.b(i2, null, rf6.G(3, "Days", new Object[0]), rf6.G(1, "Weeks", new Object[0]), rf6.G(1, "Months", new Object[0]), rf6.M0(2131748701, null));
                            zm4Var = fqaVar;
                            break;
                        case 5:
                            zm4Var = new g81(h81Var.getParentActivity(), h81Var.getResourceProvider());
                            break;
                        case 6:
                            zm4 zm4Var2 = new zm4(h81Var.getParentActivity(), null);
                            zm4Var2.setIsSingleCell(true);
                            zm4Var2.setItemsCount(3);
                            zm4Var2.setIgnoreHeightCheck(true);
                            zm4Var2.setViewType(25);
                            zm4Var = zm4Var2;
                            break;
                        case 7:
                            zm4Var = new rre(context);
                            break;
                        case 8:
                            ona onaVar = h81Var.f0;
                            onaVar.getClass();
                            View ti8Var2 = new ti8((byte) 12, context, onaVar);
                            ti8Var2.setTag(-33024);
                            ti8Var2.setLayoutParams(new dc9(-1, -1));
                            e81Var = ti8Var2;
                            zm4Var = e81Var;
                            break;
                        case 9:
                            e81 e81Var2 = new e81(this, context);
                            h81Var.a0 = e81Var2;
                            e81Var2.setTag(-33024);
                            e81Var = e81Var2;
                            zm4Var = e81Var;
                            break;
                        case 10:
                            u71 u71Var = new u71(h81Var, context);
                            h81Var.b0 = u71Var;
                            u71Var.setTag(-33024);
                            zm4Var = u71Var;
                            break;
                        case 11:
                            zm4Var = new bh2(4, 21, h81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            zm4 zm4Var3 = new zm4(h81Var.getParentActivity(), null);
                            zm4Var3.setIsSingleCell(true);
                            zm4Var3.setItemsCount(1);
                            zm4Var3.setIgnoreHeightCheck(true);
                            zm4Var3.setViewType(26);
                            zm4Var = zm4Var3;
                            break;
                        case 13:
                            y71 y71Var = new y71(h81Var, context);
                            h81Var.c0 = y71Var;
                            zm4Var = y71Var;
                            break;
                        case 14:
                            fqa fqaVar2 = new fqa(context, null);
                            float f3 = ((int) ((h81Var.L / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f3 <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f3 > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f3 > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f3 > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.MAX_VALUE);
                            String[] strArr = new String[arrayList.size()];
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                if (((Integer) arrayList.get(i8)).intValue() == 1) {
                                    strArr[i8] = "300 MB";
                                } else if (((Integer) arrayList.get(i8)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i8] = rf6.M0(2131747738, null);
                                } else {
                                    strArr[i8] = String.format("%d GB", arrayList.get(i8));
                                }
                            }
                            fqaVar2.setCallback(new uf0(arrayList, (byte) 26));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(oia.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            fqaVar2.b(indexOf2, null, strArr);
                            zm4Var = fqaVar2;
                            break;
                        default:
                            zm4Var = new hse(context);
                            break;
                    }
                } else {
                    zm4Var = new pte(context);
                }
                return new rc9(zm4Var);
            case 1:
                yh4 yh4Var = (yh4) eVar;
                switch (i) {
                    case 0:
                        whfVar = new xi5(context, 22);
                        break;
                    case 1:
                        whf whfVar2 = new whf(context, 6, 0, false);
                        whfVar2.setSelfAsSavedMessages(true);
                        whfVar = whfVar2;
                        break;
                    case 2:
                        ?? nv3Var = new nv3(this.e, (cqa) yh4Var.fragmentView, rf6.M0(2131750655, null), false, 12, yh4.f0(yh4Var));
                        yh4Var.O = nv3Var;
                        nv3Var.r = false;
                        nv3Var.s = true;
                        lv3 lv3Var = nv3Var.b;
                        lv3Var.getEditText().setEmojiColor(Integer.valueOf(yh4Var.getThemedColor(ave.xi)));
                        lv3Var.setEmojiViewCacheType(25);
                        lv3Var.setText(yh4Var.x);
                        en.r(yh4.j0(yh4Var), yh4Var.y);
                        xv3 editText = lv3Var.getEditText();
                        editText.addTextChangedListener(new tj());
                        editText.addTextChangedListener(new u(this, (byte) 28));
                        editText.setPadding(pm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                        lv3Var.getEditText().setImeOptions(268435462);
                        whfVar = nv3Var;
                        break;
                    case 3:
                        whfVar = new iga(context, (dd8) null);
                        break;
                    case 4:
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.d = true;
                        frameLayout2.e = null;
                        ImageView imageView = new ImageView(context);
                        frameLayout2.a = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        if (rf6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        frameLayout2.addView(imageView, g2i.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                        TextView textView6 = new TextView(context);
                        frameLayout2.b = textView6;
                        textView6.setTextSize(1, 16.0f);
                        textView6.setLines(1);
                        textView6.setSingleLine();
                        int i9 = 24;
                        if (rf6.a0) {
                            i4 = 24;
                            i9 = 0;
                        } else {
                            i4 = 0;
                        }
                        textView6.setPadding(i4, 0, i9, 0);
                        if (!rf6.a0) {
                            i5 = 3;
                        }
                        textView6.setGravity(i5);
                        boolean z = rf6.a0;
                        if (z) {
                            f = 0.0f;
                        } else {
                            f = 72.0f;
                        }
                        if (z) {
                            f2 = 72.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        frameLayout2.addView(textView6, g2i.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                        whfVar = frameLayout2;
                        break;
                    case 5:
                        ke keVar = new ke(context, (byte) 23);
                        ?? imageView2 = new ImageView(context);
                        keVar.b = imageView2;
                        imageView2.f(2131624016, 100, 100, null);
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        imageView2.d();
                        keVar.addView((View) imageView2, g2i.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                        imageView2.setOnClickListener(new dg3(keVar, (byte) 15));
                        whfVar = keVar;
                        break;
                    case 6:
                    default:
                        whfVar = new hse(context);
                        break;
                    case 7:
                        whfVar = new oh4(this, this.e, yh4Var, yh4.n0(yh4Var), yh4Var.r.a);
                        break;
                    case 8:
                        whfVar = new mh4(context);
                        break;
                    case 9:
                        whfVar = new rh4(yh4Var, context);
                        break;
                    case 10:
                        whfVar = new r98(2, yh4.o0(yh4Var), yh4.p0(yh4Var), yh4Var.getParentActivity());
                        break;
                    case 11:
                        whfVar = new sh4(context, yh4.e0(yh4Var));
                        break;
                }
                return new rc9(whfVar);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        iu7Var = new xi5(context);
                        break;
                    case 1:
                        iu7Var = new vre(context);
                        break;
                    case 2:
                        iu7Var = new whf(context, 6, 0, false);
                        break;
                    case 3:
                        iu7Var = new xre(context, null);
                        break;
                    case 4:
                        iu7Var = new hse(context);
                        break;
                    case 5:
                        iu7Var = new pte(context);
                        break;
                    case 6:
                        wueVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        iu7Var = new iu7(21, 64, wueVar, this.e, true);
                        break;
                    case 7:
                    default:
                        iu7Var = new rre(context);
                        break;
                    case 8:
                        ?? rreVar = new rre(context);
                        ImageView imageView3 = new ImageView(context);
                        rreVar.e0 = imageView3;
                        imageView3.setScaleType(ImageView.ScaleType.CENTER);
                        bwe.s(imageView3, ave.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView3.setImageResource(2131232145);
                        if (rf6.a0) {
                            i5 = 3;
                        }
                        rreVar.addView(imageView3, g2i.d(24, 24.0f, i5 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        iu7Var = rreVar;
                        break;
                }
                return new rc9(iu7Var);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        boolean y;
        dv7 dv7Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 1:
                int i = rc9Var.f;
                if (i != 2 && i == 9) {
                    yh4 yh4Var = (yh4) eVar;
                    ((rh4) rc9Var.a).e(pn.cloneSpans(yh4Var.x, -1, yh4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    return;
                }
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i2 = notificationsCustomSettingsActivity.s;
                if (i2 == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i2 == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        if (bool != null && !bool.booleanValue() && ((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty())) {
                            y = false;
                        } else {
                            y = true;
                        }
                    } else {
                        y = notificationsCustomSettingsActivity.getNotificationsController().y(i2);
                    }
                    int b2 = rc9Var.b();
                    View view = rc9Var.a;
                    if (b2 >= 0 && b2 < arrayList3.size()) {
                        dv7Var = (dv7) arrayList3.get(b2);
                    } else {
                        dv7Var = null;
                    }
                    if (dv7Var == null || dv7Var.c != 102) {
                        int i3 = rc9Var.f;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 3) {
                                    if (i3 == 5) {
                                        ((pte) view).a(null, y);
                                        return;
                                    }
                                    return;
                                }
                                ((xre) view).a(null, y);
                                return;
                            }
                            ((vre) view).e(null, y);
                            return;
                        }
                        ((xi5) view).a(null, y);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(rc9 rc9Var) {
        switch (this.d) {
            case 1:
                if (rc9Var.f == 2) {
                    nv3 nv3Var = (nv3) rc9Var.a;
                    nv3Var.b.m(true);
                    nv3Var.b.l();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
