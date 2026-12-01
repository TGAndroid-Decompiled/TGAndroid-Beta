package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class rta extends nec {
    public ota e;
    public qta f;
    public qta[] h = new qta[0];
    public String[] n = new String[0];
    public final nta r = new nta(this, (byte) 0);
    public boolean s;
    public LinearLayout w;

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
        LinearLayout linearLayout = this.w;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(21.0f), gl.M(16.0f), gl.M(21.0f), gl.M(13.0f));
            FrameLayout c0 = c0(2131232772, ue6.M0(2131744966, null), ue6.M0(2131744967, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = zsb.q6;
            int v0 = zsb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(ue6.M0(2131744960, null)).append((CharSequence) " >");
            zn2 zn2Var = new zn2(2131232067, 0);
            zn2Var.a(i);
            zn2Var.c(gl.M(16.0f));
            zn2Var.F = gl.M(10.0f);
            zn2Var.r = -gl.M(4.5f);
            zn2Var.s = gl.M(1.0f);
            append.setSpan(zn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(gl.M(6.75f), gl.M(3.0f), gl.M(5.0f), gl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(gl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(zsb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new pta(this, (byte) 1));
            ((LinearLayout) c0.getChildAt(1)).addView(textView, rxe.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(c0(2131232773, ue6.M0(2131744949, null), ue6.M0(2131744968, null)));
            linearLayout.addView(c0(2131232771, ue6.M0(2131744981, null), ue6.M0(2131744969, null)), rxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(c0, rxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(zsb.v0(zsb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(cdc.j(12, linearLayout));
        arrayList.add(cdc.C(null));
        cdc i2 = cdc.i(6, ue6.M0(2131744955, null));
        i2.L(fg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(cdc.C(ue6.M0(2131744954, null)));
        lecVar.V();
        pp1.o(2131744963, null, arrayList);
        qta qtaVar = this.f;
        if (qtaVar != null) {
            arrayList.add(cdc.j(1, qtaVar));
        }
        int i3 = 0;
        while (true) {
            qta[] qtaVarArr = this.h;
            if (i3 >= qtaVarArr.length) {
                break;
            }
            qta qtaVar2 = qtaVarArr[i3];
            if (qtaVar2 != null) {
                arrayList.add(cdc.j(i3 + 100, qtaVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        qta[] qtaVarArr2 = this.h;
        if (qtaVarArr2.length > 0 && qtaVarArr2[qtaVarArr2.length - 1] != null) {
            qta qtaVar3 = qtaVarArr2[qtaVarArr2.length - 1];
            if (qtaVar3.f != l) {
                qtaVar3.f = l;
                qtaVar3.requestLayout();
                qtaVar3.invalidate();
            }
        }
        if (this.s) {
            cdc e = cdc.e(4, ue6.M0(2131744980, null));
            e.s = true;
            arrayList.add(e);
        }
        lecVar.U();
        arrayList.add(cdc.C(null));
        boolean C = DictationAsr.C(this.currentAccount);
        lecVar.V();
        arrayList.add(cdc.u(ue6.M0(2131744927, null)));
        cdc x = cdc.x(10, ue6.M0(2131744925, null));
        x.L(C);
        arrayList.add(x);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ue6.M0(2131744929, null)).append((CharSequence) "  *");
        mp8 mp8Var = op8.d().f;
        if (mp8Var != null) {
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), mp8Var);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            append2.setSpan(new ImageSpan(ulVar, 2), append2.length() - 1, append2.length(), 33);
        }
        cdc x2 = cdc.x(11, append2);
        x2.L(!C);
        arrayList.add(x2);
        lecVar.U();
        arrayList.add(cdc.C(ue6.M0(2131744926, null)));
        boolean z = r11.a;
        cdc i4 = cdc.i(8, "Show Detected Languages");
        i4.L(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(cdc.C(null));
        f0();
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131744950, null);
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        boolean z;
        boolean z2;
        int i = cdcVar.d;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 10) {
                            if (i == 11) {
                                z2 = false;
                            } else {
                                return;
                            }
                        } else {
                            z2 = true;
                        }
                        if (!z2 && !yfc.h(this.currentAccount).p()) {
                            h31 J = p31.b0(this).J(2131624213, gl.T2(ue6.M0(2131744928, null)), ue6.M0(2131743207, null), 2750, false, new nta(this, (byte) 1));
                            l21 l21Var = J.e;
                            if (l21Var instanceof o21) {
                                ((o21) l21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.C(this.currentAccount)) {
                            if (yfc.h(this.currentAccount).p()) {
                                fg7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (yfc.h(i2).o()) {
                                    kr7.f(i2).k(kr7.E1, new Object[0]);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        fg7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
                    }
                } else {
                    fg7.e1().edit().putBoolean("asr_live_text", !fg7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (yfc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ui7 a0 = ui7.a0(i3);
                        a0.a.c(new dc7(a0, new ra((byte) 6, this, z), (byte) 15));
                    }
                }
                return;
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        return false;
    }

    public final FrameLayout c0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = zsb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(zsb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, rxe.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(zsb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        t96 t96Var = new t96(parentActivity, getResourceProvider());
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTextColor(zsb.v0(zsb.B6, getResourceProvider()));
        t96Var.setLineSpacing(gl.M(1.5f), 1.0f);
        t96Var.setText(str2);
        linearLayout.addView(t96Var, rxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, rxe.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        qta qtaVar = new qta(context, null, ue6.M0(2131744982, null), false, true);
        this.f = qtaVar;
        qtaVar.setOnClickListener(new pta(this, (byte) 0));
        d0(context);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        wo3.j();
        return this.fragmentView;
    }

    public final void d0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new qta[I.length];
        int i = 0;
        while (i < I.length) {
            sn3 N = DictationAsr.N(I[i]);
            if (i != 0 && DictationAsr.N(I[i - 1]) == N) {
                z = false;
            } else {
                z = true;
            }
            if (i < I.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = ho3.t(I[i]);
            qta[] qtaVarArr = this.h;
            String str2 = I[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            qta qtaVar = new qta(context2, str2, str, z, z2);
            qtaVarArr[i] = qtaVar;
            qtaVar.i0 = new yba(this, qtaVar, (byte) 13);
            qtaVar.setOnClickListener(new b29(this, qtaVar, (byte) 14));
            i++;
            context = context2;
        }
    }

    public final boolean e0() {
        if (gl.B(zsb.v0(zsb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void f0() {
        qta[] qtaVarArr;
        qta qtaVar = this.f;
        if (qtaVar != null) {
            qtaVar.e();
        }
        for (qta qtaVar2 : this.h) {
            if (qtaVar2 != null) {
                qtaVar2.e();
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final vsb getResourceProvider() {
        ota otaVar = this.e;
        if (otaVar == null) {
            final vsb resourceProvider = super.getResourceProvider();
            ?? r1 = new vsb() {
                @Override
                public final boolean b() {
                    return zsb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    zsb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return zsb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return zsb.T0(str);
                }

                @Override
                public final boolean f() {
                    return sja.D0;
                }

                @Override
                public final int g(int i) {
                    return i(i);
                }

                @Override
                public final Drawable getDrawable(String str) {
                    return null;
                }

                @Override
                public final boolean h() {
                    return false;
                }

                @Override
                public final int i(int i) {
                    rta rtaVar = rta.this;
                    boolean e0 = rtaVar.e0();
                    vsb vsbVar = resourceProvider;
                    if (e0 && i == zsb.N6) {
                        return zsb.v0(zsb.Fi, vsbVar);
                    }
                    if (rtaVar.e0() && i == zsb.L6) {
                        return yn2.f(0.28f, zsb.v0(zsb.Fi, vsbVar), -1);
                    }
                    return zsb.v0(i, vsbVar);
                }

                @Override
                public final int k(int i) {
                    return i(i);
                }

                @Override
                public final void j(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return otaVar;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.W(this.r);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
