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
public final class g81 extends oa {
    public final byte d;
    public final Context e;
    public final e f;

    public g81(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i;
        switch (this.d) {
            case 0:
                i81 i81Var = (i81) this.f;
                if (ig9Var.b() != i81Var.K && (((i = ig9Var.f) != 2 || i81Var.H <= 0 || i81Var.L) && i != 5 && i != 7 && i != 11)) {
                    return false;
                }
                return true;
            default:
                int i2 = ig9Var.f;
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
                    return ((kx7) arrayList.get(i)).a;
                }
                return 5;
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        String str;
        gtb gtbVar;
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
                int i3 = ig9Var.f;
                View view = ig9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 7) {
                                    switch (i3) {
                                        case 9:
                                            i81Var.y0();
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
                                                z = i81Var.o0();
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
                                            spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                                            spannableStringBuilder.append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) spannableString);
                                            String j0 = bm.j0(e81Var.g, false, false);
                                            if (e81Var.f >= 0 ? !e81Var.j : !i81Var.M) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ri2Var.e(spannableStringBuilder, j0, z5, z2, false);
                                            int i8 = e81Var.h;
                                            int i9 = nwb.k7;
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
                                gtb gtbVar2 = (gtb) view;
                                f71 f71Var = i81Var.getMessagesController().k4;
                                int i10 = e81Var.c;
                                int size = f71Var.d(((e81) arrayList.get(i)).c).size();
                                if (size > 0) {
                                    str = kh6.G(size, "ExceptionShort", Integer.valueOf(size));
                                } else {
                                    str = null;
                                }
                                String f4 = f71.f(f71Var.c(i10));
                                if (((e81) arrayList.get(i)).c == 0) {
                                    gtbVar = gtbVar2;
                                    gtbVar.r(kh6.M0(2131746421, null), f4, true, 2131232159, -11565578, -13276952, true);
                                } else {
                                    gtbVar = gtbVar2;
                                    if (((e81) arrayList.get(i)).c == 1) {
                                        gtbVar.r(kh6.M0(2131749195, null), f4, true, 2131232158, -11154873, -14175180, true);
                                    } else if (((e81) arrayList.get(i)).c == 2) {
                                        gtbVar.r(kh6.M0(2131752624, null), f4, true, 2131232157, -1007845, -1996271, true);
                                    } else if (((e81) arrayList.get(i)).c == 3) {
                                        gtbVar.r(kh6.M0(2131752620, null), f4, false, 2131232164, -765355, -2148011, false);
                                    }
                                }
                                gtbVar.setSubtitle(str);
                                return;
                            }
                            zk5 zk5Var = (zk5) view;
                            zk5Var.setText(((e81) arrayList.get(i)).d);
                            ((e81) arrayList.get(i)).getClass();
                            zk5Var.setTopMargin(15);
                            ((e81) arrayList.get(i)).getClass();
                            zk5Var.setBottomMargin(0);
                            return;
                        }
                        final sdb sdbVar = (sdb) view;
                        boolean z6 = i81Var.L;
                        long j4 = i81Var.e;
                        long j5 = i81Var.H;
                        long j6 = i81Var.J;
                        long j7 = i81Var.I;
                        hl4 hl4Var = sdbVar.J;
                        View view2 = sdbVar.x;
                        TextView textView = sdbVar.n;
                        TextView textView2 = sdbVar.h;
                        TextView textView3 = sdbVar.w;
                        evb evbVar = sdbVar.E;
                        sdbVar.e = z6;
                        TextView textView4 = sdbVar.r;
                        textView4.setText(kh6.a0("TotalDeviceFreeSize", null, 2131743561, bm.j0(j6, false, false)));
                        TextView textView5 = sdbVar.s;
                        long j8 = j7 - j6;
                        textView5.setText(kh6.a0("TotalDeviceSize", null, 2131743560, bm.j0(j8, false, false)));
                        if (z6) {
                            textView3.setVisibility(0);
                            textView2.setVisibility(8);
                            textView4.setVisibility(8);
                            textView5.setVisibility(8);
                            textView.setVisibility(8);
                            view2.setVisibility(8);
                            evbVar.setVisibility(8);
                            sdbVar.F = 0.0f;
                            sdbVar.G = 0.0f;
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
                                evbVar.setVisibility(0);
                                textView2.setVisibility(0);
                                textView.setVisibility(8);
                                evbVar.c(kh6.M0(2131752005, null), bm.j0(j5, false, false), false, true);
                                textView2.setText(kh6.a0("TelegramCacheSize", null, 2131743832, bm.j0(j5 + j4, false, false)));
                            } else {
                                i2 = 0;
                                textView2.setVisibility(8);
                                textView.setVisibility(0);
                                textView.setText(kh6.a0("LocalDatabaseSize", null, 2131748504, bm.j0(j4, false, false)));
                                view2.setVisibility(8);
                                evbVar.setVisibility(8);
                            }
                            textView4.setVisibility(i2);
                            textView5.setVisibility(i2);
                            float f5 = (float) j7;
                            float f6 = ((float) (j5 + j4)) / f5;
                            float f7 = ((float) j8) / f5;
                            if (sdbVar.F != f6) {
                                ValueAnimator valueAnimator = sdbVar.H;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(sdbVar.F, f6);
                                sdbVar.H = ofFloat;
                                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = r2;
                                        sdb sdbVar2 = sdbVar;
                                        sdbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                sdbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                sdbVar2.invalidate();
                                                return;
                                            default:
                                                sdbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                                sdbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                sdbVar.H.start();
                            }
                            if (sdbVar.G != f7) {
                                ValueAnimator valueAnimator2 = sdbVar.I;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.cancel();
                                }
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sdbVar.G, f7);
                                sdbVar.I = ofFloat2;
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                        byte b2 = r2;
                                        sdb sdbVar2 = sdbVar;
                                        sdbVar2.getClass();
                                        switch (b2) {
                                            case 0:
                                                sdbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                sdbVar2.invalidate();
                                                return;
                                            default:
                                                sdbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                                sdbVar2.invalidate();
                                                return;
                                        }
                                    }
                                });
                                sdbVar.I.start();
                            }
                        }
                        lxb.X(evbVar.getTextView(), nwb.G6, null);
                        sdbVar.requestLayout();
                        return;
                    }
                    ((wtb) view).setText(bm.V2(e81Var.e));
                    return;
                }
                evb evbVar2 = (evb) view;
                if (i == i81Var.K) {
                    evbVar2.c(kh6.M0(2131748169, null), null, false, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    kx7 kx7Var = (kx7) arrayList2.get(i);
                    int i11 = i + 1;
                    if (i11 < arrayList2.size() && ((kx7) arrayList2.get(i11)).a != 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i12 = ig9Var.f;
                    View view3 = ig9Var.a;
                    switch (i12) {
                        case 0:
                            ((zk5) view3).setText(kx7Var.e);
                            return;
                        case 1:
                            ((ktb) view3).f(String.valueOf(kx7Var.e), kx7Var.i, z3);
                            return;
                        case 2:
                            ((kjc) view3).f(kx7Var.g, null, z3);
                            return;
                        case 3:
                            ((mtb) view3).b(kx7Var.h, String.valueOf(kx7Var.e), z3);
                            return;
                        case 4:
                            wtb wtbVar = (wtb) view3;
                            if (kx7Var.e == null) {
                                wtbVar.setFixedSize(12);
                                wtbVar.setText(null);
                                return;
                            }
                            wtbVar.setFixedSize(0);
                            wtbVar.setText(kx7Var.e);
                            return;
                        case 5:
                            ((evb) view3).c(kx7Var.e, kx7Var.f, false, z3);
                            return;
                        case 6:
                            ow7 ow7Var = (ow7) view3;
                            ow7Var.setDrawLine(true);
                            ow7Var.setChecked(kx7Var.i);
                            ow7Var.b(kx7Var.e, kx7Var.f, kx7Var.d, kx7Var.i, 0, false, z3, true);
                            return;
                        case 7:
                            gtb gtbVar3 = (gtb) view3;
                            if (kx7Var.d == 0) {
                                gtbVar3.g(-1, nwb.p7);
                                gtbVar3.k(String.valueOf(kx7Var.e), z3);
                                return;
                            }
                            gtbVar3.g(nwb.v6, nwb.u6);
                            gtbVar3.o(kx7Var.d, String.valueOf(kx7Var.e), z3);
                            return;
                        case 8:
                            jx7 jx7Var = (jx7) view3;
                            jx7Var.g(nwb.v6, nwb.u6);
                            String str3 = kx7Var.e;
                            if (kx7Var.d != 1) {
                                z4 = false;
                            }
                            ViewPropertyAnimator animate = jx7Var.a0.animate();
                            if (z4) {
                                f3 = 0.0f;
                            } else {
                                f3 = 180.0f;
                            }
                            js8.t(animate.rotation(f3), t63.h, 340L);
                            jx7Var.k(str3, z3);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bo4 bo4Var;
        int i2;
        f81 f81Var;
        iwb iwbVar;
        FrameLayout ow7Var;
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
                            qf1 qf1Var = new qf1(220, 255);
                            frameLayout.M = qf1Var;
                            frameLayout.setWillNotDraw(false);
                            qf1Var.k = false;
                            paint.setStrokeWidth(bm.M(6.0f));
                            paint2.setStrokeWidth(bm.M(6.0f));
                            paint3.setStrokeWidth(bm.M(6.0f));
                            paint4.setStrokeWidth(bm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            uy8 uy8Var = new uy8((byte) 12, context, frameLayout);
                            frameLayout.f = uy8Var;
                            frameLayout.addView(uy8Var, k1f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            frameLayout.addView(linearLayout, k1f.c(-2.0f, -1));
                            mz8 mz8Var = new mz8(context, (byte) 14);
                            linearLayout.addView(mz8Var, k1f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            frameLayout.w = textView;
                            int i4 = nwb.y6;
                            lxb.X(textView, i4, null);
                            String M0 = kh6.M0(2131752617, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                hl4 hl4Var = new hl4(textView);
                                frameLayout.J = hl4Var;
                                hl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            frameLayout.h = textView2;
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView2, i4, null);
                            TextView textView3 = new TextView(context);
                            frameLayout.n = textView3;
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView3, i4, null);
                            TextView textView4 = new TextView(context);
                            frameLayout.r = textView4;
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView4, i4, null);
                            TextView textView5 = new TextView(context);
                            frameLayout.s = textView5;
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            lxb.X(textView5, i4, null);
                            frameLayout.y = nwb.x0(null, nwb.Kj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(bm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), vo2.o(frameLayout.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(bm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), vo2.o(frameLayout.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(bm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(nwb.K(bm.M(10.0f), frameLayout.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(bm.M(6.0f));
                            mz8Var.addView(textView, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView3, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView2, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView5, k1f.c(-2.0f, -2));
                            mz8Var.addView(textView4, k1f.c(-2.0f, -2));
                            View view = new View(frameLayout.getContext());
                            frameLayout.x = view;
                            linearLayout.addView(view, k1f.t(-1, -2, 0, 21, 0, 0, 0));
                            view.getLayoutParams().height = 1;
                            lxb.h(nwb.d7, null, view);
                            evb evbVar = new evb(frameLayout.getContext());
                            frameLayout.E = evbVar;
                            linearLayout.addView(evbVar, k1f.o(-1, -2));
                            bo4Var = frameLayout;
                            break;
                        case 3:
                            bo4Var = new zk5(context);
                            break;
                        case 4:
                            kva kvaVar = new kva(context, null);
                            kvaVar.setCallback(new zn0((byte) 15));
                            int i5 = bna.F;
                            if (i5 == 3) {
                                i2 = 0;
                            } else {
                                i2 = i5 + 1;
                            }
                            kvaVar.b(i2, null, kh6.G(3, "Days", new Object[0]), kh6.G(1, "Weeks", new Object[0]), kh6.G(1, "Months", new Object[0]), kh6.M0(2131748797, null));
                            bo4Var = kvaVar;
                            break;
                        case 5:
                            bo4Var = new h81(i81Var.getParentActivity(), i81Var.getResourceProvider());
                            break;
                        case 6:
                            bo4 bo4Var2 = new bo4(i81Var.getParentActivity(), null);
                            bo4Var2.setIsSingleCell(true);
                            bo4Var2.setItemsCount(3);
                            bo4Var2.setIgnoreHeightCheck(true);
                            bo4Var2.setViewType(25);
                            bo4Var = bo4Var2;
                            break;
                        case 7:
                            bo4Var = new gtb(context);
                            break;
                        case 8:
                            cta ctaVar = i81Var.c0;
                            ctaVar.getClass();
                            View uy8Var2 = new uy8((byte) 9, context, ctaVar);
                            uy8Var2.setTag(-33024);
                            uy8Var2.setLayoutParams(new uf9(-1, -1));
                            f81Var = uy8Var2;
                            bo4Var = f81Var;
                            break;
                        case 9:
                            f81 f81Var2 = new f81(this, context);
                            i81Var.X = f81Var2;
                            f81Var2.setTag(-33024);
                            f81Var = f81Var2;
                            bo4Var = f81Var;
                            break;
                        case 10:
                            w71 w71Var = new w71(i81Var, context);
                            i81Var.Y = w71Var;
                            w71Var.setTag(-33024);
                            bo4Var = w71Var;
                            break;
                        case 11:
                            f81Var = new ri2(this.e, 4, 21, false, i81Var.getResourceProvider());
                            bo4Var = f81Var;
                            break;
                        case 12:
                            bo4 bo4Var3 = new bo4(i81Var.getParentActivity(), null);
                            bo4Var3.setIsSingleCell(true);
                            bo4Var3.setItemsCount(1);
                            bo4Var3.setIgnoreHeightCheck(true);
                            bo4Var3.setViewType(26);
                            bo4Var = bo4Var3;
                            break;
                        case 13:
                            a81 a81Var = new a81(i81Var, context);
                            i81Var.Z = a81Var;
                            bo4Var = a81Var;
                            break;
                        case 14:
                            kva kvaVar2 = new kva(context, null);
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
                                    strArr[i6] = kh6.M0(2131747872, null);
                                } else {
                                    strArr[i6] = String.format("%d GB", arrayList.get(i6));
                                }
                            }
                            kvaVar2.setCallback(new lh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(bna.q().getInt("cache_limit", Integer.MAX_VALUE)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            kvaVar2.b(indexOf2, null, strArr);
                            bo4Var = kvaVar2;
                            break;
                        default:
                            bo4Var = new wtb(context);
                            break;
                    }
                } else {
                    bo4Var = new evb(context);
                }
                return new ig9(bo4Var);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        ow7Var = new zk5(context);
                        break;
                    case 1:
                        ow7Var = new ktb(context);
                        break;
                    case 2:
                        ow7Var = new kjc(context, 6, 0, false);
                        break;
                    case 3:
                        ow7Var = new mtb(context, null);
                        break;
                    case 4:
                        ow7Var = new wtb(context);
                        break;
                    case 5:
                        ow7Var = new evb(context);
                        break;
                    case 6:
                        iwbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        ow7Var = new ow7(this.e, 21, 64, true, iwbVar);
                        break;
                    case 7:
                    default:
                        ow7Var = new gtb(context);
                        break;
                    case 8:
                        ?? gtbVar = new gtb(context);
                        ImageView imageView = new ImageView(context);
                        gtbVar.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        lxb.s(imageView, nwb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131232140);
                        if (kh6.a0) {
                            i3 = 3;
                        }
                        gtbVar.addView(imageView, k1f.d(24, 24.0f, i3 | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        ow7Var = gtbVar;
                        break;
                }
                return new ig9(ow7Var);
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean v;
        kx7 kx7Var;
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
                    int b = ig9Var.b();
                    View view = ig9Var.a;
                    if (b >= 0 && b < arrayList3.size()) {
                        kx7Var = (kx7) arrayList3.get(b);
                    } else {
                        kx7Var = null;
                    }
                    if (kx7Var == null || kx7Var.c != 102) {
                        int i2 = ig9Var.f;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        ((evb) view).a(null, v);
                                        return;
                                    }
                                    return;
                                }
                                ((mtb) view).a(null, v);
                                return;
                            }
                            ((ktb) view).e(null, v);
                            return;
                        }
                        ((zk5) view).a(null, v);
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
