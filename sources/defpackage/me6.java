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
public class me6 extends FrameLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public w2a M;
    public final f6c N;
    public final rz3 O;
    public DecimalFormat P;
    public boolean a;
    public final LinearLayout b;
    public zjd[] c;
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

    public me6(Context context, f6c f6cVar) {
        super(context);
        this.n = new SimpleDateFormat("E, ");
        this.r = new SimpleDateFormat("MMM dd");
        this.s = new SimpleDateFormat("d MMM yyyy");
        this.w = new SimpleDateFormat("d MMM");
        this.x = new SimpleDateFormat(" HH:mm");
        this.K = true;
        this.O = new rz3(this, (byte) 22);
        this.N = f6cVar;
        setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231276);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.h = radialProgressView;
        radialProgressView.setSize(cm.M(12.0f));
        radialProgressView.setStrokeWidth(cm.M(0.5f));
        radialProgressView.setVisibility(8);
        addView(linearLayout, zdf.d(-2, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        addView(textView, zdf.d(-2, -2.0f, 8388611, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(textView2, zdf.d(-2, -2.0f, 8388613, 4.0f, 0.0f, 4.0f, 0.0f));
        addView(imageView, zdf.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        addView(radialProgressView, zdf.d(18, 18.0f, 8388661, 0.0f, 2.0f, 0.0f, 0.0f));
        b();
    }

    public static String a(String str) {
        if (str.length() > 0) {
            return Character.toUpperCase(str.charAt(0)) + str.substring(1);
        }
        return str;
    }

    public void b() {
        int i = j6c.d5;
        TextView textView = this.d;
        f6c f6cVar = this.N;
        m7c.X(textView, i, f6cVar);
        m7c.X(this.e, i, f6cVar);
        int i2 = j6c.Pj;
        m7c.s(this.f, i2, f6cVar, PorterDuff.Mode.SRC_ATOP);
        this.h.setProgressColor(j6c.u0(i2, f6cVar));
        this.L = getContext().getResources().getDrawable(2131232792).mutate();
        int M = cm.M(4.0f);
        this.M = j6c.g0(M, M, M, M, j6c.u0(j6c.b5, f6cVar), j6c.u0(j6c.c6, f6cVar), -16777216);
        pq2 pq2Var = new pq2(this.L, this.M, cm.M(3.0f), cm.M(3.0f));
        pq2Var.x = true;
        setBackground(pq2Var);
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
            if (((lg6) arrayList.get(i11)).n) {
                j2 += ((lg6) arrayList.get(i11)).a.a[i];
            }
        }
        int i12 = 0;
        while (i12 < length) {
            zjd zjdVar = this.c[i12];
            int i13 = i12 % 2;
            if (i2 != z4 && i2 != i9) {
                i4 = i12;
            } else {
                i4 = i12 / 2;
            }
            lg6 lg6Var = (lg6) arrayList.get(i4);
            boolean z7 = lg6Var.n;
            vm1 vm1Var = lg6Var.a;
            if (!z7) {
                ((LinearLayout) zjdVar.e).setVisibility(8);
                z3 = z4;
                i6 = i12;
                i7 = i9;
            } else {
                LinearLayout linearLayout = (LinearLayout) zjdVar.e;
                TextView textView2 = (TextView) zjdVar.c;
                TextView textView3 = (TextView) zjdVar.d;
                bn bnVar = (bn) zjdVar.b;
                if (linearLayout.getMeasuredHeight() == 0) {
                    linearLayout.requestLayout();
                }
                linearLayout.setVisibility(i10);
                int i14 = i12;
                long j3 = vm1Var.a[i];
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
                        charSequence = rl1.L("TON " + this.P.format(j3 / 1.0E9d), bnVar.getPaint(), 0.82f, 0.0f, false);
                    } else {
                        charSequence = "≈" + yj0.h().e(((float) j3) / f, "USD");
                    }
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        charSequence = fhb.j1(false, "XTR ".concat(on6.E(j3, ' ')), 0.7f, null);
                    } else {
                        charSequence = "≈" + yj0.h().e(((float) j3) / f, "USD");
                    }
                } else {
                    float f2 = (float) j3;
                    if (j3 < 10000) {
                        charSequence = String.format("%d", Long.valueOf(j3));
                    } else {
                        int i15 = 0;
                        while (f2 >= 1000.0f && i15 < cm.h0.length - 1) {
                            f2 /= 1000.0f;
                            i15++;
                        }
                        charSequence = String.format("%.2f", Float.valueOf(f2)) + cm.h0[i15];
                    }
                }
                bnVar.setText(charSequence);
                int i16 = 2131752209;
                if (i2 == 1) {
                    if (i13 == 0) {
                        i16 = 2131752210;
                    }
                    textView2.setText(on6.a0(null, null, i16, vm1Var.d));
                } else if (i2 == 2) {
                    if (i13 == 0) {
                        i16 = 2131752208;
                    }
                    textView2.setText(fhb.j1(false, on6.a0(null, null, i16, vm1Var.d), 0.7f, null));
                } else {
                    textView2.setText(vm1Var.d);
                }
                int i17 = vm1Var.g;
                f6c f6cVar = this.N;
                if (i17 >= 0 && j6c.d1(i17)) {
                    m7c.X(bnVar, vm1Var.g, f6cVar);
                } else {
                    l7c l7cVar = m7c.a;
                    bnVar.setTag(2131296711, null);
                    if (j6c.A0().o()) {
                        i5 = vm1Var.i;
                    } else {
                        i5 = vm1Var.h;
                    }
                    bnVar.setTextColor(i5);
                }
                int i18 = j6c.d5;
                m7c.X(textView2, i18, f6cVar);
                if (this.I && textView3 != null) {
                    textView3.setVisibility(0);
                    m7c.X(textView3, i18, f6cVar);
                    i6 = i14;
                    float f3 = ((float) ((lg6) arrayList.get(i6)).a.a[i]) / ((float) j2);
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
        rz3 rz3Var = this.O;
        if (z) {
            cm.g3(rz3Var, 300L);
            return;
        }
        cm.r(rz3Var);
        RadialProgressView radialProgressView = this.h;
        if (z2) {
            radialProgressView.setVisibility(8);
            return;
        }
        this.f.animate().setDuration(80L).alpha(1.0f).start();
        if (radialProgressView.getVisibility() == 0) {
            radialProgressView.animate().setDuration(80L).alpha(0.0f).setListener(new g15(this, (byte) 18)).start();
        }
    }

    public void setSize(int i) {
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        this.c = new zjd[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c[i2] = new zjd(this);
            linearLayout.addView((LinearLayout) this.c[i2].e);
        }
    }

    public void setUseWeek(boolean z) {
        this.y = z;
    }
}
