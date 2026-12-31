package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public class sq8 extends sz0 implements ss7 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public aa6[] I2;
    public aa6 J2;
    public final ArrayList R1;
    public int S1;
    public final s8d T1;
    public final y05 U1;
    public final fwc V1;
    public boolean W1;
    public final hq8 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public final zl4 i2;
    public final jq8 j2;
    public yb k2;
    public ya4 l2;
    public nve m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public q6c w2;
    public twb x2;
    public boolean y2;
    public final int[] z2;

    public sq8(e eVar, int i, s8d s8dVar, y05 y05Var, fwc fwcVar, wue wueVar) {
        super(eVar, false, false, wueVar);
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = s8dVar;
        this.S1 = i;
        this.U1 = y05Var;
        this.V1 = fwcVar;
        this.X1 = new hq8(getContext(), null);
        PremiumPreviewFragment.y0(i, arrayList);
        if (y05Var != null || zhf.h(i).p()) {
            this.F2.setVisibility(8);
        }
        jq8 jq8Var = new jq8(ave.uk, ave.vk, ave.wk, ave.xk, null);
        this.j2 = jq8Var;
        jq8Var.m = true;
        jq8Var.o = 1.0f;
        jq8Var.p = 0.0f;
        jq8Var.q = 0.0f;
        jq8Var.b = 0.0f;
        jq8Var.c = 0.0f;
        b1();
        this.m1.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new oq8(this, i, eVar, (byte) 0));
        cw6.e0(i).r1();
        PremiumPreviewFragment.D0("profile");
        zl4 zl4Var = new zl4(getContext());
        this.i2 = zl4Var;
        this.c.addView(zl4Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, g2i.e(-1, 140, 87));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 16);
    }

    @Override
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.R1;
            if (i3 < arrayList.size()) {
                hq8 hq8Var = this.X1;
                hq8Var.a((ar8) arrayList.get(i3), false);
                hq8Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((ar8) arrayList.get(i3)).e = i4;
                i4 += hq8Var.getMeasuredHeight();
                i3++;
            } else {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
        }
    }

    @Override
    public final void L0(cqa cqaVar) {
        this.S1 = zhf.w0;
        xp8 xp8Var = new xp8(this.K0, getContext(), false);
        xp8Var.b(PremiumPreviewFragment.z0(this.S1, null), new bo8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        bwe.h(ave.X6, this.K0, view);
        this.F2.addView(view, g2i.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        pm.Y3(view, true, 1.0f, true, false);
        if (!zhf.h(this.S1).p() && !(this instanceof gr8)) {
            this.F2.addView(xp8Var, g2i.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            bwe.h(ave.b5, this.K0, this.F2);
            cqaVar.addView(this.F2, g2i.e(-1, 68, 80));
        }
    }

    @Override
    public final void T(Canvas canvas) {
        View view;
        Drawable drawable;
        int i;
        View view2 = this.v2;
        if (view2 != null) {
            if (this.B2) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        if (this.u2 != null && this.B2) {
            View view3 = this.v2;
            if (view3 == null) {
                view = this.l2;
            } else {
                view = view3;
            }
            if (view == view3) {
                view3.setVisibility(0);
            }
            canvas.save();
            float[] fArr = {this.p2, this.q2};
            this.u2.getMatrix().mapPoints(fArr);
            View view4 = this.u2;
            if (view4 instanceof kpa) {
                drawable = ((kpa) view4).getRightDrawable();
            } else if (view4 instanceof hc2) {
                drawable = ((hc2) view4).cb;
            } else {
                drawable = null;
            }
            if (drawable == null) {
                canvas.restore();
                return;
            }
            int[] iArr = this.z2;
            float f = (-iArr[0]) + this.r2 + fArr[0];
            float f2 = (-iArr[1]) + this.s2 + fArr[1];
            if (pm.S1()) {
                ViewGroup view5 = this.n2.getParentLayout().getView();
                f += view5.getX() + view5.getPaddingLeft();
                f2 += view5.getY() + view5.getPaddingTop();
            }
            float intrinsicWidth = this.t2 * drawable.getIntrinsicWidth();
            float measuredHeight = view.getMeasuredHeight() * 0.8f;
            float f3 = measuredHeight / intrinsicWidth;
            float f4 = intrinsicWidth / measuredHeight;
            float measuredWidth = view.getMeasuredWidth() / 2.0f;
            for (View view6 = view; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
                measuredWidth += view6.getX();
            }
            float measuredHeight2 = (view.getMeasuredHeight() / 2.0f) + ((View) view.getParent().getParent()).getY() + ((View) view.getParent()).getY() + view.getY() + 0.0f;
            float V1 = pm.V1(f, measuredWidth, t43.h.getInterpolation(this.A2));
            float V12 = pm.V1(f2, measuredHeight2, this.A2);
            float f5 = this.t2;
            float f6 = this.A2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, V1, V12);
            int i2 = (int) V1;
            int i3 = (int) V12;
            drawable.setBounds(vp1.z(2, i2, drawable), vp1.y(2, i3, drawable), vp1.w(2, i2, drawable), vp1.j(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float V13 = pm.V1(f4, 1.0f, this.A2);
            canvas.scale(V13, V13, V1, V12);
            loa.r(view.getMeasuredHeight(), 2.0f, V12, V1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void V0(nve nveVar) {
        nveVar.addView(this.v2, g2i.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        if (num == null) {
            return pm.R2(str, ave.o6, this.K0, null, false);
        }
        return pm.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        aa6[] aa6VarArr = this.I2;
        if (aa6VarArr != null && this.J2 != null) {
            twb twbVar = this.x2;
            s8d s8dVar = this.T1;
            if (twbVar != null) {
                String str2 = twbVar.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.I2[0].setText(pm.S2(rf6.a0(null, null, 2131743632, nth.t(s8dVar), str2), -1, 0, new mq8(this, (byte) 0), null));
                this.J2.setText(pm.X2(rf6.M0(2131743630, null)));
            } else if (this.w2 != null) {
                CharSequence Z0 = Z0(rf6.a0(null, null, 2131743629, uv2.m(0, s8dVar.first_name, s8dVar.last_name), "<STICKERSET>"));
                try {
                    Z0 = wx3.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Z0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Z0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Z0);
                }
                int indexOf = Z0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    dpd o0 = cw6.e0(this.S1).o0(this.w2, false);
                    if (o0 != null && !o0.documents.isEmpty()) {
                        document = o0.documents.get(0);
                        if (o0.set != null) {
                            int i = 0;
                            while (true) {
                                if (i >= o0.documents.size()) {
                                    break;
                                } else if (o0.documents.get(i).id == o0.set.thumb_document_id) {
                                    document = o0.documents.get(i);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        document = null;
                    }
                    if (document != null) {
                        spannableStringBuilder2 = new SpannableStringBuilder("x");
                        spannableStringBuilder2.setSpan(new pn(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (o0 != null && o0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) o0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new je6(pm.M(100.0f), this.I2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new g41(this, (byte) 12), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.I2[1].setOnLinkPressListener(new nq8(this, (byte) 0));
                    aa6[] aa6VarArr2 = this.I2;
                    if (document != null) {
                        if (aa6VarArr2 != null) {
                            aa6VarArr2[1].setText(spannableStringBuilder);
                            if (this.I2[1].getVisibility() != 0) {
                                aa6[] aa6VarArr3 = this.I2;
                                if (z) {
                                    aa6VarArr3[1].setAlpha(0.0f);
                                    this.I2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                                    t43 t43Var = t43.f;
                                    qp8.u(alpha, t43Var, 200L);
                                    this.I2[0].animate().alpha(0.0f).setInterpolator(t43Var).setDuration(200L).withEndAction(new mq8(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new pq8(this, (byte) 0));
                                    ofFloat.setInterpolator(t43Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    aa6VarArr3[1].setAlpha(1.0f);
                                    this.I2[1].setVisibility(0);
                                    this.I2[0].setAlpha(0.0f);
                                    this.I2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        aa6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.J2.setText(pm.X2(rf6.M0(2131743630, null)));
            } else if (this.y2) {
                aa6VarArr[0].setText(pm.X2(rf6.a0(null, null, 2131743631, uv2.m(0, s8dVar.first_name, s8dVar.last_name))));
                this.J2.setText(pm.X2(rf6.a0(null, null, 2131743630, uv2.m(0, s8dVar.first_name, s8dVar.last_name))));
            } else {
                y05 y05Var = this.U1;
                if (y05Var != null) {
                    if (this.W1) {
                        aa6 aa6Var = aa6VarArr[0];
                        String str3 = "";
                        if (s8dVar == null) {
                            str = "";
                        } else {
                            str = s8dVar.first_name;
                        }
                        aa6Var.setText(Z0(rf6.a0(null, null, 2131743633, str, rf6.G(y05Var.d(), "GiftMonths", new Object[0]))));
                        aa6 aa6Var2 = this.J2;
                        if (s8dVar != null) {
                            str3 = s8dVar.first_name;
                        }
                        aa6Var2.setText(Z0(rf6.a0(null, null, 2131743634, str3)));
                    } else if (s8dVar != null && !TextUtils.isEmpty(s8dVar.first_name) && s8dVar.id != 777000) {
                        this.I2[0].setText(Z0(rf6.a0(null, null, 2131743636, s8dVar.first_name, rf6.G(y05Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(pm.X2(rf6.M0(2131743637, null)));
                    } else {
                        this.I2[0].setText(Z0(rf6.a0(null, null, 2131743635, rf6.G(y05Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(pm.X2(rf6.M0(2131743637, null)));
                    }
                } else {
                    fwc fwcVar = this.V1;
                    if (fwcVar != null) {
                        aa6VarArr[0].setText(rf6.M0(2131749945, null));
                        this.I2[0].setTextSize(1, 20.0f);
                        boolean z2 = fwcVar.limited_per_user;
                        aa6 aa6Var3 = this.J2;
                        if (z2) {
                            aa6Var3.setText(pm.X2(rf6.H(',', "Gift2PremiumSubtitleMany", fwcVar.per_user_total)));
                        } else {
                            aa6Var3.setText(pm.X2(rf6.M0(2131749949, null)));
                        }
                        this.J2.setTextSize(1, 14.0f);
                    } else if (s8dVar == null) {
                        aa6VarArr[0].setText(rf6.M0(2131743644, null));
                        this.J2.setText(pm.X2(rf6.M0(2131743642, null)));
                    } else {
                        aa6VarArr[0].setText(Z0(rf6.a0(null, null, 2131743638, uv2.m(0, s8dVar.first_name, s8dVar.last_name))));
                        this.J2.setText(pm.X2(rf6.M0(2131743639, null)));
                    }
                }
            }
            try {
                aa6 aa6Var4 = this.I2[0];
                aa6Var4.setText(wx3.m(aa6Var4.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void b1() {
        int i = this.Z1;
        int i2 = i + 1;
        this.Z1 = i2;
        this.a2 = i;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
        if (!zhf.h(this.S1).p() && this.U1 == null) {
            int i3 = this.Z1;
            this.Z1 = i3 + 1;
            this.g2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q6c q6cVar;
        if (i == ws7.D0 && (q6cVar = this.w2) != null && q6cVar.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.e().k(ws7.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zl4 zl4Var = this.i2;
        if (zl4Var.c) {
            zl4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override
    public final boolean f0() {
        Drawable drawable;
        if (this.u2 == null) {
            return false;
        }
        this.C2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A2 = 0.0f;
        this.B2 = true;
        this.m2.invalidate();
        View view = this.u2;
        if (view instanceof kpa) {
            drawable = ((kpa) view).getRightDrawable();
        } else if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            cn cnVar = hc2Var.cb;
            hc2Var.B2();
            drawable = cnVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof hc2) {
            ((hc2) view2).B2();
        } else {
            view2.invalidate();
        }
        ya4 ya4Var = this.l2;
        if (ya4Var != null) {
            ya4Var.m(100L);
        }
        this.C2.addUpdateListener(new pq8(this, (byte) 1));
        this.C2.addListener(new j68(this, drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(t43.h);
        this.C2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(zhf.w0).b(this, ws7.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(zhf.w0).n(this, ws7.D0);
    }

    @Override
    public final void show() {
        super.show();
        ws7.e().k(ws7.l1, 4);
        if (this.D2) {
            pm.i3(new mq8(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        ya4 ya4Var = this.l2;
        if (ya4Var != null) {
            ya4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new of8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public sq8(e eVar, int i, s8d s8dVar, wue wueVar) {
        this(eVar, i, s8dVar, null, null, wueVar);
    }
}
