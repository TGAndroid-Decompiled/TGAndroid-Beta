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
public final class vta extends sec {
    public sta e;
    public uta f;
    public uta[] h = new uta[0];
    public String[] n = new String[0];
    public final rta r = new rta(this, (byte) 0);
    public boolean s;
    public LinearLayout w;

    @Override
    public final void Z(ArrayList arrayList, qec qecVar) {
        LinearLayout linearLayout = this.w;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(21.0f), gl.M(16.0f), gl.M(21.0f), gl.M(13.0f));
            FrameLayout d0 = d0(2131232773, ue6.M0(2131744961, null), ue6.M0(2131744962, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = etb.q6;
            int v0 = etb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(ue6.M0(2131744955, null)).append((CharSequence) " >");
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
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(etb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new tta(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, vxe.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232774, ue6.M0(2131744944, null), ue6.M0(2131744963, null)));
            linearLayout.addView(d0(2131232772, ue6.M0(2131744976, null), ue6.M0(2131744964, null)), vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(etb.v0(etb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(hdc.j(12, linearLayout));
        arrayList.add(hdc.D(null));
        hdc i2 = hdc.i(6, ue6.M0(2131744950, null));
        i2.M(fg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(hdc.D(ue6.M0(2131744949, null)));
        qecVar.V();
        pp1.o(2131744958, null, arrayList);
        uta utaVar = this.f;
        if (utaVar != null) {
            arrayList.add(hdc.j(1, utaVar));
        }
        int i3 = 0;
        while (true) {
            uta[] utaVarArr = this.h;
            if (i3 >= utaVarArr.length) {
                break;
            }
            uta utaVar2 = utaVarArr[i3];
            if (utaVar2 != null) {
                arrayList.add(hdc.j(i3 + 100, utaVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        uta[] utaVarArr2 = this.h;
        if (utaVarArr2.length > 0 && utaVarArr2[utaVarArr2.length - 1] != null) {
            uta utaVar3 = utaVarArr2[utaVarArr2.length - 1];
            if (utaVar3.f != l) {
                utaVar3.f = l;
                utaVar3.requestLayout();
                utaVar3.invalidate();
            }
        }
        if (this.s) {
            hdc e = hdc.e(4, ue6.M0(2131744975, null));
            e.s = true;
            arrayList.add(e);
        }
        qecVar.U();
        arrayList.add(hdc.D(null));
        boolean C = DictationAsr.C(this.currentAccount);
        qecVar.V();
        arrayList.add(hdc.v(ue6.M0(2131744922, null)));
        hdc y = hdc.y(10, ue6.M0(2131744920, null));
        y.M(C);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ue6.M0(2131744924, null)).append((CharSequence) "  *");
        qp8 qp8Var = sp8.d().f;
        if (qp8Var != null) {
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), qp8Var);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            append2.setSpan(new ImageSpan(ulVar, 2), append2.length() - 1, append2.length(), 33);
        }
        hdc y2 = hdc.y(11, append2);
        y2.M(!C);
        arrayList.add(y2);
        qecVar.U();
        arrayList.add(hdc.D(ue6.M0(2131744921, null)));
        boolean z = r11.a;
        hdc i4 = hdc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(hdc.D(null));
        g0();
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131744945, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        boolean z;
        boolean z2;
        int i = hdcVar.d;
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
                        if (!z2 && !dgc.h(this.currentAccount).p()) {
                            h31 J = p31.b0(this).J(2131624213, gl.T2(ue6.M0(2131744923, null)), ue6.M0(2131743202, null), 2750, false, new rta(this, (byte) 1));
                            l21 l21Var = J.e;
                            if (l21Var instanceof o21) {
                                ((o21) l21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.C(this.currentAccount)) {
                            if (dgc.h(this.currentAccount).p()) {
                                fg7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (dgc.h(i2).o()) {
                                    or7.f(i2).k(or7.E1, new Object[0]);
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
                    if (dgc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vi7 a0 = vi7.a0(i3);
                        a0.a.c(new dc7(a0, new ra((byte) 6, this, z), (byte) 16));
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
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        uta utaVar = new uta(context, null, ue6.M0(2131744977, null), false, true);
        this.f = utaVar;
        utaVar.setOnClickListener(new tta(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        wo3.j();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = etb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(etb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, vxe.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(etb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        t96 t96Var = new t96(parentActivity, getResourceProvider());
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTextColor(etb.v0(etb.B6, getResourceProvider()));
        t96Var.setLineSpacing(gl.M(1.5f), 1.0f);
        t96Var.setText(str2);
        linearLayout.addView(t96Var, vxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new uta[I.length];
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
            uta[] utaVarArr = this.h;
            String str2 = I[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            uta utaVar = new uta(context2, str2, str, z, z2);
            utaVarArr[i] = utaVar;
            utaVar.i0 = new vba(this, utaVar, (byte) 14);
            utaVar.setOnClickListener(new f29(this, utaVar, (byte) 14));
            i++;
            context = context2;
        }
    }

    public final boolean f0() {
        if (gl.B(etb.v0(etb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void g0() {
        uta[] utaVarArr;
        uta utaVar = this.f;
        if (utaVar != null) {
            utaVar.e();
        }
        for (uta utaVar2 : this.h) {
            if (utaVar2 != null) {
                utaVar2.e();
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final atb getResourceProvider() {
        sta staVar = this.e;
        if (staVar == null) {
            final atb resourceProvider = super.getResourceProvider();
            ?? r1 = new atb() {
                @Override
                public final boolean b() {
                    return etb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    etb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return etb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return etb.T0(str);
                }

                @Override
                public final boolean f() {
                    return wja.D0;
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
                    vta vtaVar = vta.this;
                    boolean f0 = vtaVar.f0();
                    atb atbVar = resourceProvider;
                    if (f0 && i == etb.N6) {
                        return etb.v0(etb.Fi, atbVar);
                    }
                    if (vtaVar.f0() && i == etb.L6) {
                        return yn2.f(0.28f, etb.v0(etb.Fi, atbVar), -1);
                    }
                    return etb.v0(i, atbVar);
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
        return staVar;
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
