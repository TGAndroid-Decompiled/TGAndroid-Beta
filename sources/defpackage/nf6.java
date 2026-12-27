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
public class nf6 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public e4a M;
    public final krd N;
    public final u04 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public ira[] c;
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

    public nf6(Context context, krd krdVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new u04(this, (byte) 22);
        this.N = krdVar;
        setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231277);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(an.M(12.0f));
        radialProgressView.setStrokeWidth(an.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, tzg.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, tzg.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, tzg.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, tzg.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, tzg.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() > 0) {
            return Character.toUpperCase(str.charAt(0)) + str.substring(1);
        }
        return str;
    }

    public void b() {
        int i = ord.d5;
        TextView textView = this.d;
        krd krdVar = this.N;
        qsd.X(textView, i, krdVar);
        qsd.X(this.e, i, krdVar);
        int i2 = ord.Pj;
        qsd.s(this.f, i2, krdVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(ord.u0(i2, krdVar));
        this.L = getContext().getResources().getDrawable(2131232793).mutate();
        int M = an.M(4.0f);
        this.M = ord.h0(M, M, M, M, ord.u0(ord.b5, krdVar), ord.u0(ord.c6, krdVar), -16777216);
        kr2 kr2Var = new kr2(this.L, this.M, an.M(3.0f), an.M(3.0f));
        kr2Var.x = true;
        setBackground(kr2Var);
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
            if (((nh6) arrayList.get(i11)).n) {
                j2 += ((nh6) arrayList.get(i11)).a.a[i];
            }
        }
        int i12 = 0;
        while (i12 < length) {
            ira iraVar = this.c[i12];
            int i13 = i12 % 2;
            if (i2 != z4 && i2 != i9) {
                i4 = i12;
            } else {
                i4 = i12 / 2;
            }
            nh6 nh6Var = (nh6) arrayList.get(i4);
            boolean z7 = nh6Var.n;
            nn1 nn1Var = nh6Var.a;
            if (!z7) {
                ((LinearLayout) iraVar.e).setVisibility(8);
                z3 = z4;
                i6 = i12;
                i7 = i9;
            } else {
                LinearLayout linearLayout = (LinearLayout) iraVar.e;
                TextView textView2 = (TextView) iraVar.c;
                TextView textView3 = (TextView) iraVar.d;
                zn znVar = (zn) iraVar.b;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i10);
                int i14 = i12;
                long j3 = nn1Var.a[i];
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
                        charSequence = jm1.L("TON " + this.P.format(j3 / 1.0E9d), znVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + vk0.h().e(((float) j3) / f, "USD");
                    }
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        charSequence = wib.j1(false, "XTR ".concat(qo6.E(j3, ' ')), 0.7f, null);
                    } else {
                        charSequence = "≈" + vk0.h().e(((float) j3) / f, "USD");
                    }
                } else {
                    float f2 = (float) j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i15 = 0;
                        while (f2 >= 1000.0f && i15 < an.h0.length - 1) {
                            f2 /= 1000.0f;
                            i15++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + an.h0[i15];
                    }
                }
                znVar.setText(charSequence);
                int i16 = 2131752174;
                if (i2 == 1) {
                    if (i13 == 0) {
                        i16 = 2131752175;
                    }
                    textView2.setText(qo6.a0(null, null, i16, nn1Var.d));
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        i16 = 2131752173;
                    }
                    textView2.setText(wib.j1(false, qo6.a0(null, null, i16, nn1Var.d), 0.7f, null));
                } else {
                    textView2.setText(nn1Var.d);
                }
                int i17 = nn1Var.g;
                krd krdVar = this.N;
                if (i17 >= 0 && ord.e1(i17)) {
                    qsd.X(znVar, nn1Var.g, krdVar);
                } else {
                    psd psdVar = qsd.a;
                    znVar.setTag(2131296711, null);
                    if (ord.B0().o()) {
                        i5 = nn1Var.i;
                    } else {
                        i5 = nn1Var.h;
                    }
                    znVar.setTextColor(i5);
                }
                int i18 = ord.d5;
                qsd.X(textView2, i18, krdVar);
                if (this.I && textView3 != null) {
                    textView3.setVisibility(0);
                    qsd.X(textView3, i18, krdVar);
                    i6 = i14;
                    float f3 = ((float) ((nh6) arrayList.get(i6)).a.a[i]) / ((float) j2);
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
        u04 u04Var = this.O;
        if (z) {
            an.i3(u04Var, 300L);
            return;
        }
        an.r(u04Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new jo4(this, (byte) 20)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new ira[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c[i2] = new ira(this);
            linearLayout.addView((LinearLayout) this.c[i2].e);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
