package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
public final class h04 extends FrameLayout {
    public final aa6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final xp8 e;
    public final t7 f;
    public final boolean h;
    public final wv0 n;
    public dpd r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final l04 y;

    public h04(l04 l04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = l04Var;
        this.n = new wv0(this, (byte) 4);
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        if (!z) {
            Pattern pattern = l04.O1;
            float f4 = 8.0f;
            if (!zhf.h(l04Var.a).p()) {
                f3 = 16.0f;
                f2 = 28.0f;
                xp8 xp8Var = new xp8(pm.M(4.0f), l04Var.K0, context, false);
                this.e = xp8Var;
                xp8Var.b(rf6.M0(2131743289, null), new View.OnClickListener(this) {
                    public final h04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h04 h04Var = this.b;
                        switch (b) {
                            case 0:
                                l04 l04Var2 = h04Var.y;
                                l04Var2.J1 = SystemClock.elapsedRealtime();
                                l04Var2.C0();
                                return;
                            case 1:
                                l04.z0(h04Var.n, h04Var.r, true, null, null);
                                h04Var.a(true, true);
                                return;
                            case 2:
                                wv0 wv0Var = h04Var.n;
                                dpd dpdVar = h04Var.r;
                                xx3 xx3Var = new xx3(h04Var, (byte) 6);
                                Pattern pattern2 = l04.O1;
                                if (wv0Var != null && dpdVar != null && wv0Var.getFragmentView() != null) {
                                    cw6.e0(wv0Var.getCurrentAccount()).k2(wv0Var.getFragmentView().getContext(), dpdVar, null, 0, wv0Var, null, true, true, xx3Var, true);
                                }
                                h04Var.a(false, true);
                                return;
                            default:
                                h04Var.f.V(null, null);
                                return;
                        }
                    }
                }, false);
                xp8Var.setIcon(2131624327);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xp8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = pm.M(1.0f);
                marginLayoutParams.topMargin = pm.M(1.0f);
                int M = pm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) xp8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
                xp8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                addView(xp8Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                xp8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(28.0f), 1073741824));
                f4 = (pm.M(16.0f) + xp8Var.getMeasuredWidth()) / pm.p;
            } else {
                f2 = 28.0f;
                f3 = 16.0f;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(pm.o());
            bwe.X(textView, ave.Bi, l04Var.K0);
            int i = ave.xi;
            rq9 e = sue.e(ave.u0(i, l04Var.K0), 14.0f);
            xve M2 = bwe.M(i);
            xve e2 = bwe.e(i);
            wue wueVar = l04Var.K0;
            textView.setBackground(e);
            bwe.j(textView, e, M2, e2, wueVar);
            textView.setText(rf6.M0(2131754479, null));
            textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final h04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    h04 h04Var = this.b;
                    switch (b) {
                        case 0:
                            l04 l04Var2 = h04Var.y;
                            l04Var2.J1 = SystemClock.elapsedRealtime();
                            l04Var2.C0();
                            return;
                        case 1:
                            l04.z0(h04Var.n, h04Var.r, true, null, null);
                            h04Var.a(true, true);
                            return;
                        case 2:
                            wv0 wv0Var = h04Var.n;
                            dpd dpdVar = h04Var.r;
                            xx3 xx3Var = new xx3(h04Var, (byte) 6);
                            Pattern pattern2 = l04.O1;
                            if (wv0Var != null && dpdVar != null && wv0Var.getFragmentView() != null) {
                                cw6.e0(wv0Var.getCurrentAccount()).k2(wv0Var.getFragmentView().getContext(), dpdVar, null, 0, wv0Var, null, true, true, xx3Var, true);
                            }
                            h04Var.a(false, true);
                            return;
                        default:
                            h04Var.f.V(null, null);
                            return;
                    }
                }
            });
            addView(textView, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(f2), 1073741824));
            float max = Math.max(f5, (pm.M(f3) + textView.getMeasuredWidth()) / pm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(pm.o());
            bwe.X(textView2, i, l04Var.K0);
            rq9 W = ave.W(ave.u0(i, l04Var.K0) & 268435455, 4, 4);
            xve g = bwe.g(i, 15);
            wue wueVar2 = l04Var.K0;
            textView2.setBackground(W);
            bwe.j(textView2, W, null, g, wueVar2);
            textView2.setText(rf6.M0(2131744273, null));
            textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final h04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    h04 h04Var = this.b;
                    switch (b) {
                        case 0:
                            l04 l04Var2 = h04Var.y;
                            l04Var2.J1 = SystemClock.elapsedRealtime();
                            l04Var2.C0();
                            return;
                        case 1:
                            l04.z0(h04Var.n, h04Var.r, true, null, null);
                            h04Var.a(true, true);
                            return;
                        case 2:
                            wv0 wv0Var = h04Var.n;
                            dpd dpdVar = h04Var.r;
                            xx3 xx3Var = new xx3(h04Var, (byte) 6);
                            Pattern pattern2 = l04.O1;
                            if (wv0Var != null && dpdVar != null && wv0Var.getFragmentView() != null) {
                                cw6.e0(wv0Var.getCurrentAccount()).k2(wv0Var.getFragmentView().getContext(), dpdVar, null, 0, wv0Var, null, true, true, xx3Var, true);
                            }
                            h04Var.a(false, true);
                            return;
                        default:
                            h04Var.f.V(null, null);
                            return;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(f2), 1073741824));
            f = Math.max(max, (pm.M(f3) + textView2.getMeasuredWidth()) / pm.p);
        } else {
            f = 32.0f;
        }
        float f6 = f;
        Pattern pattern2 = l04.O1;
        aa6 aa6Var = new aa6(context, l04Var.K0);
        this.a = aa6Var;
        aa6Var.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        aa6Var.setTypeface(pm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        aa6Var.setEllipsize(truncateAt);
        aa6Var.setSingleLine(true);
        aa6Var.setLines(1);
        bwe.G(aa6Var, ave.D6, l04Var.K0);
        bwe.X(aa6Var, ave.d5, l04Var.K0);
        if (z) {
            aa6Var.setTextSize(1, 20.0f);
            addView(aa6Var, g2i.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
            t7 t7Var = new t7(context, null, 0, ave.u0(ave.sj, l04Var.K0), false, l04Var.K0);
            this.f = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231253);
            int i2 = ave.wj;
            rq9 d0 = ave.d0(ave.u0(i2, l04Var.K0), 1, -1);
            xve M3 = bwe.M(i2);
            wue wueVar3 = l04Var.K0;
            t7Var.setBackground(d0);
            bwe.j(t7Var, d0, null, M3, wueVar3);
            addView(t7Var, g2i.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (l04Var.v0 / pm.p), 0.0f));
            t7Var.e(1, 2131232378, rf6.M0(2131744264, null));
            t7Var.e(2, 2131232218, rf6.M0(2131751685, null));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final h04 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    h04 h04Var = this.b;
                    switch (b) {
                        case 0:
                            l04 l04Var2 = h04Var.y;
                            l04Var2.J1 = SystemClock.elapsedRealtime();
                            l04Var2.C0();
                            return;
                        case 1:
                            l04.z0(h04Var.n, h04Var.r, true, null, null);
                            h04Var.a(true, true);
                            return;
                        case 2:
                            wv0 wv0Var = h04Var.n;
                            dpd dpdVar = h04Var.r;
                            xx3 xx3Var = new xx3(h04Var, (byte) 6);
                            Pattern pattern22 = l04.O1;
                            if (wv0Var != null && dpdVar != null && wv0Var.getFragmentView() != null) {
                                cw6.e0(wv0Var.getCurrentAccount()).k2(wv0Var.getFragmentView().getContext(), dpdVar, null, 0, wv0Var, null, true, true, xx3Var, true);
                            }
                            h04Var.a(false, true);
                            return;
                        default:
                            h04Var.f.V(null, null);
                            return;
                    }
                }
            });
            t7Var.setDelegate(new et3(l04Var, (byte) 5));
            t7Var.setContentDescription(rf6.M0(2131754834, null));
            return;
        }
        aa6Var.setTextSize(1, 17.0f);
        addView(aa6Var, g2i.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 13.0f);
        bwe.X(textView3, ave.k5, l04Var.K0);
        textView3.setEllipsize(truncateAt);
        textView3.setSingleLine(true);
        textView3.setLines(1);
        addView(textView3, g2i.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
    }

    public final void a(boolean z, boolean z2) {
        TextView textView;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.s != z) {
            this.s = z;
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            TextView textView2 = this.c;
            if (textView2 != null && (textView = this.d) != null) {
                textView2.setClickable(!z);
                textView.setClickable(z);
                float f7 = 0.0f;
                if (z2) {
                    float f8 = this.w;
                    if (z) {
                        f7 = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f8, f7);
                    this.x = ofFloat;
                    ofFloat.addUpdateListener(new ls1(this, (byte) 25));
                    this.x.setInterpolator(t43.h);
                    this.x.setDuration(250L);
                    this.x.start();
                    return;
                }
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.w = f;
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                textView2.setScaleX(f2);
                if (z) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                textView2.setScaleY(f3);
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                textView2.setAlpha(f4);
                if (z) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                textView.setScaleX(f5);
                if (z) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                textView.setScaleY(f6);
                if (z) {
                    f7 = 1.0f;
                }
                textView.setAlpha(f7);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.h) {
            f = 42.0f;
        } else {
            f = 56.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }
}
