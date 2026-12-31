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
public class e66 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public rq9 M;
    public final wue N;
    public final bt3 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public r7g[] c;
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

    public e66(Context context, wue wueVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new bt3(this, (byte) 25);
        this.N = wueVar;
        setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231277);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(pm.M(12.0f));
        radialProgressView.setStrokeWidth(pm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, g2i.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, g2i.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, g2i.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, g2i.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, g2i.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() > 0) {
            return Character.toUpperCase(str.charAt(0)) + str.substring(1);
        }
        return str;
    }

    public void b() {
        int i = ave.d5;
        TextView textView = this.d;
        wue wueVar = this.N;
        bwe.X(textView, i, wueVar);
        bwe.X(this.e, i, wueVar);
        int i2 = ave.Pj;
        bwe.s(this.f, i2, wueVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(ave.u0(i2, wueVar));
        this.L = getContext().getResources().getDrawable(2131232793).mutate();
        int M = pm.M(4.0f);
        this.M = ave.h0(M, M, M, M, ave.u0(ave.b5, wueVar), ave.u0(ave.c6, wueVar), -16777216);
        in2 in2Var = new in2(this.L, this.M, pm.M(3.0f), pm.M(3.0f));
        in2Var.x = true;
        setBackground(in2Var);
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
                boolean z6 = this.H;
                SimpleDateFormat simpleDateFormat = this.r;
                if (z6) {
                    concat = a(simpleDateFormat.format(date));
                } else {
                    concat = a(this.n.format(date)).concat(a(simpleDateFormat.format(date)));
                }
                textView.setText(concat);
            }
            if (this.H) {
                this.e.setText(this.x.format(Long.valueOf(j)));
            }
        }
        long j2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((c86) arrayList.get(i11)).n) {
                j2 += ((c86) arrayList.get(i11)).a.a[i];
            }
        }
        int i12 = 0;
        while (i12 < length) {
            r7g r7gVar = this.c[i12];
            int i13 = i12 % 2;
            if (i2 != z4 && i2 != i9) {
                i4 = i12;
            } else {
                i4 = i12 / 2;
            }
            c86 c86Var = (c86) arrayList.get(i4);
            boolean z7 = c86Var.n;
            kl1 kl1Var = c86Var.a;
            if (!z7) {
                ((LinearLayout) r7gVar.d).setVisibility(8);
                z3 = z4;
                i6 = i12;
                i7 = i9;
            } else {
                LinearLayout linearLayout = (LinearLayout) r7gVar.d;
                TextView textView2 = (TextView) r7gVar.b;
                TextView textView3 = (TextView) r7gVar.c;
                on onVar = (on) r7gVar.a;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i10);
                int i14 = i12;
                long j3 = kl1Var.a[i];
                if (i2 == z4) {
                    if (i13 == 0) {
                        if (this.P == null) {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            this.P = decimalFormat;
                            decimalFormat.setMinimumFractionDigits(2);
                            i8 = 6;
                            this.P.setMaximumFractionDigits(6);
                            this.P.setGroupingUsed(false);
                        } else {
                            i8 = 6;
                        }
                        DecimalFormat decimalFormat2 = this.P;
                        if (j3 > 1000000000) {
                            i8 = 2;
                        }
                        decimalFormat2.setMaximumFractionDigits(i8);
                        charSequence = gk1.L("TON " + this.P.format(j3 / 1.0E9d), onVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + wj0.h().e(((float) j3) / f, "USD");
                    }
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        charSequence = n2b.j1(false, "XTR ".concat(rf6.E(j3, ' ')), 0.7f, null);
                    } else {
                        charSequence = "≈" + wj0.h().e(((float) j3) / f, "USD");
                    }
                } else {
                    float f2 = (float) j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i15 = 0;
                        while (f2 >= 1000.0f && i15 < pm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i15++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + pm.h0[i15];
                    }
                }
                onVar.setText(charSequence);
                int i16 = 2131752174;
                if (i2 == 1) {
                    if (i13 == 0) {
                        i16 = 2131752175;
                    }
                    textView2.setText(rf6.a0(null, null, i16, kl1Var.d));
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        i16 = 2131752173;
                    }
                    textView2.setText(n2b.j1(false, rf6.a0(null, null, i16, kl1Var.d), 0.7f, null));
                } else {
                    textView2.setText(kl1Var.d);
                }
                int i17 = kl1Var.g;
                wue wueVar = this.N;
                if (i17 >= 0 && ave.e1(i17)) {
                    bwe.X(onVar, kl1Var.g, wueVar);
                } else {
                    awe aweVar = bwe.a;
                    onVar.setTag(2131296711, null);
                    if (ave.B0().o()) {
                        i5 = kl1Var.i;
                    } else {
                        i5 = kl1Var.h;
                    }
                    onVar.setTextColor(i5);
                }
                int i18 = ave.d5;
                bwe.X(textView2, i18, wueVar);
                if (this.I && textView3 != null) {
                    textView3.setVisibility(0);
                    bwe.X(textView3, i18, wueVar);
                    i6 = i14;
                    float f3 = ((float) ((c86) arrayList.get(i6)).a.a[i]) / ((float) j2);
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
        boolean z9 = this.J;
        ImageView imageView = this.f;
        if (z9) {
            int i20 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i20 > 0) {
                z2 = z8;
            } else {
                z2 = false;
            }
            this.K = z2;
            if (i20 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            return;
        }
        this.K = false;
        imageView.setVisibility(8);
    }

    public final void d(boolean z, boolean z2) {
        bt3 bt3Var = this.O;
        if (z) {
            pm.i3(bt3Var, 300L);
            return;
        }
        pm.r(bt3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new qg4(this, (byte) 21)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new r7g[i];
        for (int i2 = 0; i2 < i; i2++) {
            r7g[] r7gVarArr = this.c;
            ?? obj = new Object();
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            obj.d = linearLayout2;
            linearLayout2.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
            if (this.I) {
                TextView textView = new TextView(getContext());
                obj.c = textView;
                linearLayout2.addView(textView);
                textView.getLayoutParams().width = pm.M(36.0f);
                textView.setVisibility(8);
                textView.setTypeface(pm.o());
                textView.setTextSize(1, 13.0f);
            }
            TextView textView2 = new TextView(getContext());
            obj.b = textView2;
            linearLayout2.addView(textView2, g2i.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
            on onVar = new on(getContext());
            obj.a = onVar;
            linearLayout2.addView(onVar, g2i.o(-1, -2));
            textView2.setGravity(8388611);
            onVar.setGravity(8388613);
            onVar.setTypeface(pm.o());
            onVar.setTextSize(1, 13.0f);
            textView2.setTextSize(1, 13.0f);
            r7gVarArr[i2] = obj;
            linearLayout.addView((LinearLayout) this.c[i2].d);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
