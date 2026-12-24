package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.ui.Components.RadialProgressView;
public class u96 extends FrameLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public Drawable I;
    public tx9 J;
    public final k0c K;
    public final gx3 L;
    public DecimalFormat M;
    public boolean a;
    public final LinearLayout b;
    public xcd[] c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final RadialProgressView h;
    public final SimpleDateFormat n;
    public final SimpleDateFormat r;
    public final SimpleDateFormat s;
    public final SimpleDateFormat w;
    public final SimpleDateFormat x;
    public boolean y;

    public u96(Context context, k0c k0cVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.H = true;
        this.L = new gx3(this, (byte) 22);
        this.K = k0cVar;
        setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231276);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(bm.M(12.0f));
        radialProgressView.setStrokeWidth(bm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, n6f.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, n6f.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, n6f.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, n6f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, n6f.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() > 0) {
            return Character.toUpperCase(str.charAt(0)) + str.substring(1);
        }
        return str;
    }

    public void b() {
        int i = p0c.d5;
        TextView textView = this.d;
        k0c k0cVar = this.K;
        r1c.X(textView, i, k0cVar);
        r1c.X(this.e, i, k0cVar);
        int i2 = p0c.Pj;
        r1c.s(this.f, i2, k0cVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(p0c.u0(i2, k0cVar));
        this.I = getContext().getResources().getDrawable(2131232792).mutate();
        int M = bm.M(4.0f);
        this.J = p0c.h0(M, M, M, M, p0c.u0(p0c.b5, k0cVar), p0c.u0(p0c.c6, k0cVar), -16777216);
        jp2 jp2Var = new jp2(this.I, this.J, bm.M(3.0f), bm.M(3.0f));
        jp2Var.x = true;
        setBackground(jp2Var);
    }

    public final void c(int i, long j, ArrayList arrayList, boolean z, int i2, float f) {
        String concat;
        boolean z2;
        int i3;
        int i4;
        CharSequence charSequence;
        int i5;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int length = this.c.length;
        int i9 = 2;
        boolean z4 = true;
        int i10 = 0;
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(150L)).addTransition(new Fade(1).setDuration(150L));
            transitionSet.setOrdering(0);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        boolean z5 = this.a;
        TextView textView = this.d;
        if (z5) {
            textView.setText(String.format(Locale.ENGLISH, "%02d:00", Long.valueOf(j)));
        } else {
            if (this.y) {
                textView.setText(this.w.format(new Date(j)) + " — " + this.s.format(new Date(604800000 + j)));
            } else {
                Date date = new Date(j);
                boolean z6 = this.E;
                SimpleDateFormat simpleDateFormat = this.r;
                if (z6) {
                    concat = a(simpleDateFormat.format(date));
                } else {
                    concat = a(this.n.format(date)).concat(a(simpleDateFormat.format(date)));
                }
                textView.setText(concat);
            }
            if (this.E) {
                this.e.setText(this.x.format(Long.valueOf(j)));
            }
        }
        long j2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((tb6) arrayList.get(i11)).n) {
                j2 += ((tb6) arrayList.get(i11)).a.a[i];
            }
        }
        int i12 = 0;
        while (i12 < length) {
            xcd xcdVar = this.c[i12];
            int i13 = i12 % 2;
            if (i2 != z4 && i2 != i9) {
                i4 = i12;
            } else {
                i4 = i12 / 2;
            }
            tb6 tb6Var = (tb6) arrayList.get(i4);
            boolean z7 = tb6Var.n;
            wl1 wl1Var = tb6Var.a;
            if (!z7) {
                ((LinearLayout) xcdVar.d).setVisibility(8);
                z3 = z4;
                i6 = i12;
                i7 = i9;
            } else {
                LinearLayout linearLayout = (LinearLayout) xcdVar.d;
                TextView textView2 = (TextView) xcdVar.b;
                TextView textView3 = (TextView) xcdVar.c;
                an anVar = (an) xcdVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i10);
                int i14 = i12;
                long j3 = wl1Var.a[i];
                if (i2 == z4) {
                    if (i13 == 0) {
                        if (this.M == null) {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            this.M = decimalFormat;
                            decimalFormat.setMinimumFractionDigits(2);
                            i8 = 6;
                            this.M.setMaximumFractionDigits(6);
                            this.M.setGroupingUsed(false);
                        } else {
                            i8 = 6;
                        }
                        DecimalFormat decimalFormat2 = this.M;
                        if (j3 > 1000000000) {
                            i8 = 2;
                        }
                        decimalFormat2.setMaximumFractionDigits(i8);
                        charSequence = sk1.L("TON " + this.M.format(j3 / 1.0E9d), anVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + mj0.h().e(((float) j3) / f, "USD");
                    }
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        charSequence = fbb.c1(false, "XTR ".concat(wi6.E(j3, ' ')), 0.7f, null);
                    } else {
                        charSequence = "≈" + mj0.h().e(((float) j3) / f, "USD");
                    }
                } else {
                    float f2 = (float) j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i15 = 0;
                        while (f2 >= 1000.0f && i15 < bm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i15++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + bm.h0[i15];
                    }
                }
                anVar.setText(charSequence);
                int i16 = 2131752206;
                if (i2 == 1) {
                    if (i13 == 0) {
                        i16 = 2131752207;
                    }
                    textView2.setText(wi6.a0(null, null, i16, wl1Var.d));
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        i16 = 2131752205;
                    }
                    textView2.setText(fbb.c1(false, wi6.a0(null, null, i16, wl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(wl1Var.d);
                }
                int i17 = wl1Var.g;
                k0c k0cVar = this.K;
                if (i17 >= 0 && p0c.d1(i17)) {
                    r1c.X(anVar, wl1Var.g, k0cVar);
                } else {
                    q1c q1cVar = r1c.a;
                    anVar.setTag(2131296711, null);
                    if (p0c.B0().o()) {
                        i5 = wl1Var.i;
                    } else {
                        i5 = wl1Var.h;
                    }
                    anVar.setTextColor(i5);
                }
                int i18 = p0c.d5;
                r1c.X(textView2, i18, k0cVar);
                if (this.F && textView3 != null) {
                    textView3.setVisibility(0);
                    r1c.X(textView3, i18, k0cVar);
                    i6 = i14;
                    float f3 = ((float) ((tb6) arrayList.get(i6)).a.a[i]) / ((float) j2);
                    if (f3 < 0.1f && f3 != 0.0f) {
                        i7 = 2;
                        z3 = true;
                        textView3.setText(String.format(Locale.ENGLISH, "%.1f%s", Float.valueOf(f3 * 100.0f), "%"));
                    } else {
                        i7 = 2;
                        z3 = true;
                        Locale locale = Locale.ENGLISH;
                        textView3.setText(Math.round(f3 * 100.0f) + "%");
                    }
                } else {
                    i6 = i14;
                    i7 = 2;
                    z3 = true;
                }
            }
            int i19 = i6 + 1;
            i9 = i7;
            z4 = z3;
            i10 = 0;
            i12 = i19;
        }
        boolean z8 = z4;
        boolean z9 = this.G;
        ImageView imageView = this.f;
        if (z9) {
            int i20 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i20 > 0) {
                z2 = z8;
            } else {
                z2 = false;
            }
            this.H = z2;
            if (i20 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            return;
        }
        this.H = false;
        imageView.setVisibility(8);
    }

    public final void d(boolean z, boolean z2) {
        gx3 gx3Var = this.L;
        if (z) {
            bm.h3(gx3Var, 300L);
            return;
        }
        bm.r(gx3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new xx4(this, (byte) 18)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new xcd[i];
        for (int i2 = 0; i2 < i; i2++) {
            xcd[] xcdVarArr = this.c;
            ?? obj = new Object();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            obj.d = linearLayout2;
            linearLayout2.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
            if (this.F) {
                TextView textView = new TextView(getContext());
                obj.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = bm.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(bm.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            obj.b = textView2;
            linearLayout2.addView(textView2, n6f.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            an anVar = new an(getContext());
            obj.a = anVar;
            linearLayout2.addView(anVar, n6f.o(-1, -2));
            textView2.setGravity(8388611);
            anVar.setGravity(8388613);
            anVar.setTypeface(bm.o());
            anVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            xcdVarArr[i2] = obj;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
