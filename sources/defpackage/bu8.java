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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public class bu8 extends wz0 implements kv7 {
    public boolean A2;
    public boolean B2;
    public FrameLayout C2;
    public final FrameLayout D2;
    public FrameLayout E2;
    public dd6[] F2;
    public dd6 G2;
    public final ArrayList O1;
    public int P1;
    public final TLRPC.User Q1;
    public final f25 R1;
    public final TL_stars.StarGift S1;
    public boolean T1;
    public final pt8 U1;
    public int V1;
    public int W1;
    public int X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public final on4 f2;
    public final rt8 g2;
    public yb h2;
    public dc4 i2;
    public jyb j2;
    public final e k2;
    public Integer l2;
    public float m2;
    public float n2;
    public float o2;
    public float p2;
    public float q2;
    public View r2;
    public View s2;
    public TLRPC.InputStickerSet t2;
    public TLRPC.TL_emojiStatusCollectible u2;
    public boolean v2;
    public final int[] w2;
    public float x2;
    public boolean y2;
    public ValueAnimator z2;

    public bu8(e eVar, int i, TLRPC.User user, f25 f25Var, TL_stars.StarGift starGift, rxb rxbVar) {
        super(eVar, false, false, rxbVar);
        ArrayList arrayList = new ArrayList();
        this.O1 = arrayList;
        this.w2 = new int[2];
        this.x2 = 0.0f;
        G();
        this.k2 = eVar;
        this.q1 = 0.26f;
        this.Q1 = user;
        this.P1 = i;
        this.R1 = f25Var;
        this.S1 = starGift;
        this.U1 = new pt8(getContext(), null);
        PremiumPreviewFragment.s0(i, arrayList);
        if (f25Var != null || wkc.h(i).p()) {
            this.C2.setVisibility(8);
        }
        rt8 rt8Var = new rt8(vxb.uk, vxb.vk, vxb.wk, vxb.xk, null);
        this.g2 = rt8Var;
        rt8Var.m = true;
        rt8Var.o = 1.0f;
        rt8Var.p = 0.0f;
        rt8Var.q = 0.0f;
        rt8Var.b = 0.0f;
        rt8Var.c = 0.0f;
        a1();
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.j1.setOnItemClickListener(new wt8(this, i, eVar, (byte) 0));
        my6.d0(i).q1();
        PremiumPreviewFragment.x0("profile");
        on4 on4Var = new on4(getContext());
        this.f2 = on4Var;
        this.c.addView(on4Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.D2 = frameLayout;
        this.b.addView(frameLayout, x2f.e(-1, 140, 87));
    }

    @Override
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.O1;
            if (i3 < arrayList.size()) {
                pt8 pt8Var = this.U1;
                pt8Var.a((ku8) arrayList.get(i3), false);
                pt8Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((ku8) arrayList.get(i3)).e = i4;
                i4 += pt8Var.getMeasuredHeight();
                i3++;
            } else {
                this.V1 = i4;
                this.c.getLocationOnScreen(this.w2);
                return;
            }
        }
    }

    @Override
    public final void K0(jwa jwaVar) {
        this.P1 = wkc.t0;
        ft8 ft8Var = new ft8(this.H0, getContext(), false);
        ft8Var.b(PremiumPreviewFragment.t0(this.P1, null), new zb7(this, (byte) 28), false);
        this.C2 = new FrameLayout(getContext());
        View view = new View(getContext());
        xyb.h(vxb.X6, this.H0, view);
        this.C2.addView(view, x2f.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        bm.W3(view, true, 1.0f, true, false);
        if (!wkc.h(this.P1).p() && !(this instanceof su8)) {
            this.C2.addView(ft8Var, x2f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            xyb.h(vxb.b5, this.H0, this.C2);
            jwaVar.addView(this.C2, x2f.e(-1, 68, 80));
        }
    }

    @Override
    public final void T(Canvas canvas) {
        View view;
        Drawable drawable;
        int i;
        View view2 = this.s2;
        if (view2 != null) {
            if (this.y2) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        if (this.r2 != null && this.y2) {
            View view3 = this.s2;
            if (view3 == null) {
                view = this.i2;
            } else {
                view = view3;
            }
            if (view == view3) {
                view3.setVisibility(0);
            }
            canvas.save();
            float[] fArr = {this.m2, this.n2};
            this.r2.getMatrix().mapPoints(fArr);
            View view4 = this.r2;
            if (view4 instanceof sva) {
                drawable = ((sva) view4).getRightDrawable();
            } else if (view4 instanceof yd2) {
                drawable = ((yd2) view4).Ia;
            } else {
                drawable = null;
            }
            if (drawable == null) {
                canvas.restore();
                return;
            }
            int[] iArr = this.w2;
            float f = (-iArr[0]) + this.o2 + fArr[0];
            float f2 = (-iArr[1]) + this.p2 + fArr[1];
            if (bm.R1()) {
                ViewGroup view5 = this.k2.getParentLayout().getView();
                f += view5.getX() + view5.getPaddingLeft();
                f2 += view5.getY() + view5.getPaddingTop();
            }
            float intrinsicWidth = this.q2 * drawable.getIntrinsicWidth();
            float measuredHeight = view.getMeasuredHeight() * 0.8f;
            float f3 = measuredHeight / intrinsicWidth;
            float f4 = intrinsicWidth / measuredHeight;
            float measuredWidth = view.getMeasuredWidth() / 2.0f;
            for (View view6 = view; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
                measuredWidth += view6.getX();
            }
            float measuredHeight2 = (view.getMeasuredHeight() / 2.0f) + ((View) view.getParent().getParent()).getY() + ((View) view.getParent()).getY() + view.getY() + 0.0f;
            float U1 = bm.U1(f, measuredWidth, f73.h.getInterpolation(this.x2));
            float U12 = bm.U1(f2, measuredHeight2, this.x2);
            float f5 = this.q2;
            float f6 = this.x2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, U1, U12);
            int i2 = (int) U1;
            int i3 = (int) U12;
            drawable.setBounds(ds1.A(2, i2, drawable), ds1.z(2, i3, drawable), ds1.x(2, i2, drawable), ds1.m(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.x2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float U13 = bm.U1(f4, 1.0f, this.x2);
            canvas.scale(U13, U13, U1, U12);
            ms9.m(view.getMeasuredHeight(), 2.0f, U12, U1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void U0(jyb jybVar) {
        jybVar.addView(this.s2, x2f.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
    }

    public int V0() {
        return 0;
    }

    public View X0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Y0(String str) {
        Integer num = this.l2;
        if (num == null) {
            return bm.P2(str, vxb.o6, this.H0, null, false);
        }
        return bm.N2(str, num.intValue(), null);
    }

    public void Z0(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        dd6[] dd6VarArr = this.F2;
        if (dd6VarArr != null && this.G2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.u2;
            TLRPC.User user = this.Q1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.F2[0].setText(bm.Q2(fi6.a0(null, null, 2131743775, ri3.t(user), str2), -1, 0, new ut8(this, (byte) 0), null));
                this.G2.setText(bm.V2(fi6.M0(2131743773, null)));
            } else if (this.t2 != null) {
                CharSequence Y0 = Y0(fi6.a0(null, null, 2131743772, by2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
                try {
                    Y0 = oy3.m(Y0, this.F2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Y0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Y0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Y0);
                }
                int indexOf = Y0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet n0 = my6.d0(this.P1).n0(this.t2, false);
                    if (n0 != null && !n0.documents.isEmpty()) {
                        document = n0.documents.get(0);
                        if (n0.set != null) {
                            int i = 0;
                            while (true) {
                                if (i >= n0.documents.size()) {
                                    break;
                                } else if (n0.documents.get(i).id == n0.set.thumb_document_id) {
                                    document = n0.documents.get(i);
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
                        spannableStringBuilder2.setSpan(new bn(document, this.F2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (n0 != null && n0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) n0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new oh6(bm.M(100.0f), this.F2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new j41(this, (byte) 10), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.F2[1].setOnLinkPressListener(new vt8(this, (byte) 0));
                    dd6[] dd6VarArr2 = this.F2;
                    if (document != null) {
                        if (dd6VarArr2 != null) {
                            dd6VarArr2[1].setText(spannableStringBuilder);
                            if (this.F2[1].getVisibility() != 0) {
                                dd6[] dd6VarArr3 = this.F2;
                                if (z) {
                                    dd6VarArr3[1].setAlpha(0.0f);
                                    this.F2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.F2[1].animate().alpha(1.0f);
                                    f73 f73Var = f73.f;
                                    zs8.u(alpha, f73Var, 200L);
                                    this.F2[0].animate().alpha(0.0f).setInterpolator(f73Var).setDuration(200L).withEndAction(new ut8(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new xt8(this, (byte) 0));
                                    ofFloat.setInterpolator(f73Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    dd6VarArr3[1].setAlpha(1.0f);
                                    this.F2[1].setVisibility(0);
                                    this.F2[0].setAlpha(0.0f);
                                    this.F2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        dd6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.G2.setText(bm.V2(fi6.M0(2131743773, null)));
            } else if (this.v2) {
                dd6VarArr[0].setText(bm.V2(fi6.a0(null, null, 2131743774, by2.m(0, user.first_name, user.last_name))));
                this.G2.setText(bm.V2(fi6.a0(null, null, 2131743773, by2.m(0, user.first_name, user.last_name))));
            } else {
                f25 f25Var = this.R1;
                if (f25Var != null) {
                    if (this.T1) {
                        dd6 dd6Var = dd6VarArr[0];
                        String str3 = "";
                        if (user == null) {
                            str = "";
                        } else {
                            str = user.first_name;
                        }
                        dd6Var.setText(Y0(fi6.a0(null, null, 2131743776, str, fi6.G(f25Var.d(), "GiftMonths", new Object[0]))));
                        dd6 dd6Var2 = this.G2;
                        if (user != null) {
                            str3 = user.first_name;
                        }
                        dd6Var2.setText(Y0(fi6.a0(null, null, 2131743777, str3)));
                    } else if (user != null && !TextUtils.isEmpty(user.first_name) && user.id != 777000) {
                        this.F2[0].setText(Y0(fi6.a0(null, null, 2131743779, user.first_name, fi6.G(f25Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(bm.V2(fi6.M0(2131743780, null)));
                    } else {
                        this.F2[0].setText(Y0(fi6.a0(null, null, 2131743778, fi6.G(f25Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(bm.V2(fi6.M0(2131743780, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.S1;
                    if (starGift != null) {
                        dd6VarArr[0].setText(fi6.M0(2131750016, null));
                        this.F2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        dd6 dd6Var3 = this.G2;
                        if (z2) {
                            dd6Var3.setText(bm.V2(fi6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            dd6Var3.setText(bm.V2(fi6.M0(2131750020, null)));
                        }
                        this.G2.setTextSize(1, 14.0f);
                    } else if (user == null) {
                        dd6VarArr[0].setText(fi6.M0(2131743787, null));
                        this.G2.setText(bm.V2(fi6.M0(2131743785, null)));
                    } else {
                        dd6VarArr[0].setText(Y0(fi6.a0(null, null, 2131743781, by2.m(0, user.first_name, user.last_name))));
                        this.G2.setText(bm.V2(fi6.M0(2131743782, null)));
                    }
                }
            }
            try {
                dd6 dd6Var4 = this.F2[0];
                dd6Var4.setText(oy3.m(dd6Var4.getText(), this.F2[0].getPaint().getFontMetricsInt(), false, null, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void a1() {
        int i = this.W1;
        int i2 = i + 1;
        this.W1 = i2;
        this.X1 = i;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
        if (!wkc.h(this.P1).p() && this.R1 == null) {
            int i3 = this.W1;
            this.W1 = i3 + 1;
            this.d2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == ov7.D0 && (inputStickerSet = this.t2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            Z0(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ov7.e().k(ov7.m1, 4);
        ValueAnimator valueAnimator = this.z2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        on4 on4Var = this.f2;
        if (on4Var.c) {
            on4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override
    public final boolean f0() {
        Drawable drawable;
        if (this.r2 == null) {
            return false;
        }
        this.z2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.x2 = 0.0f;
        this.y2 = true;
        this.j2.invalidate();
        View view = this.r2;
        if (view instanceof sva) {
            drawable = ((sva) view).getRightDrawable();
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            om omVar = yd2Var.Ia;
            yd2Var.r2();
            drawable = omVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.r2;
        if (view2 instanceof yd2) {
            ((yd2) view2).r2();
        } else {
            view2.invalidate();
        }
        dc4 dc4Var = this.i2;
        if (dc4Var != null) {
            dc4Var.m(100L);
        }
        this.z2.addUpdateListener(new xt8(this, (byte) 1));
        this.z2.addListener(new w88(this, drawable, (byte) 4));
        this.z2.setDuration(600L);
        this.z2.setInterpolator(f73.h);
        this.z2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(wkc.t0).b(this, ov7.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(wkc.t0).n(this, ov7.D0);
    }

    @Override
    public final void show() {
        super.show();
        ov7.e().k(ov7.l1, 4);
        if (this.A2) {
            bm.g3(new ut8(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        dc4 dc4Var = this.i2;
        if (dc4Var != null) {
            dc4Var.setDialogVisible(true);
        }
        this.h2.setPaused(true);
        dialog.setOnDismissListener(new vi8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void W0(View view) {
    }

    public void T0(int i, View view) {
    }

    public bu8(e eVar, int i, TLRPC.User user, rxb rxbVar) {
        this(eVar, i, user, null, null, rxbVar);
    }
}
