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
public class n19 extends j11 implements r28 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public tj6[] I2;
    public tj6 J2;
    public final ArrayList R1;
    public int S1;
    public final TLRPC.User T1;
    public final s75 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final b19 X1;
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
    public final ns4 i2;
    public final d19 j2;
    public yb k2;
    public vg4 l2;
    public r7c m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public TLRPC.InputStickerSet w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    public n19(e eVar, int i, TLRPC.User user, s75 s75Var, TL_stars.StarGift starGift, z6c z6cVar) {
        super(eVar, false, false, z6cVar);
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        E();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = user;
        this.S1 = i;
        this.U1 = s75Var;
        this.V1 = starGift;
        this.X1 = new b19(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (s75Var != null || yuc.h(i).p()) {
            this.F2.setVisibility(8);
        }
        d19 d19Var = new d19(d7c.uk, d7c.vk, d7c.wk, d7c.xk, null);
        this.j2 = d19Var;
        d19Var.m = true;
        d19Var.o = 1.0f;
        d19Var.p = 0.0f;
        d19Var.q = 0.0f;
        d19Var.b = 0.0f;
        d19Var.c = 0.0f;
        b1();
        this.m1.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        this.m1.setOnItemClickListener(new i19(this, i, eVar, (byte) 0));
        i57.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        ns4 ns4Var = new ns4(getContext());
        this.i2 = ns4Var;
        this.c.addView(ns4Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, eff.e(-1, 140, 87));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        return new i01(this, (byte) 7);
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131743680, null);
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
                b19 b19Var = this.X1;
                b19Var.a((w19) arrayList.get(i3), false);
                b19Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((w19) arrayList.get(i3)).e = i4;
                i4 += b19Var.getMeasuredHeight();
                i3++;
            } else {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
        }
    }

    @Override
    public final void L0(j5b j5bVar) {
        this.S1 = yuc.w0;
        r09 r09Var = new r09(this.K0, getContext(), false);
        r09Var.b(PremiumPreviewFragment.A0(this.S1, null), new uy8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        f8c.h(d7c.X6, this.K0, view);
        this.F2.addView(view, eff.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        cn.X3(view, true, 1.0f, true, false);
        if (!yuc.h(this.S1).p() && !(this instanceof d29)) {
            this.F2.addView(r09Var, eff.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            f8c.h(d7c.b5, this.K0, this.F2);
            j5bVar.addView(this.F2, eff.e(-1, 68, 80));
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
            if (view4 instanceof q4b) {
                drawable = ((q4b) view4).getRightDrawable();
            } else if (view4 instanceof dg2) {
                drawable = ((dg2) view4).Pa;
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
            if (cn.S1()) {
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
            float V1 = cn.V1(f, measuredWidth, k93.h.getInterpolation(this.A2));
            float V12 = cn.V1(f2, measuredHeight2, this.A2);
            float f5 = this.t2;
            float f6 = this.A2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, V1, V12);
            int i2 = (int) V1;
            int i3 = (int) V12;
            drawable.setBounds(bs1.z(2, i2, drawable), bs1.y(2, i3, drawable), bs1.w(2, i2, drawable), bs1.j(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float V13 = cn.V1(f4, 1.0f, this.A2);
            canvas.scale(V13, V13, V1, V12);
            hd9.m(view.getMeasuredHeight(), 2.0f, V12, V1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void V0(r7c r7cVar) {
        r7cVar.addView(this.v2, eff.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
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
            return cn.Q2(str, d7c.o6, this.K0, null, false);
        }
        return cn.O2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        tj6[] tj6VarArr = this.I2;
        if (tj6VarArr != null && this.J2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
            TLRPC.User user = this.T1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.I2[0].setText(cn.R2(uo6.a0(null, null, 2131743668, im3.t(user), str2), -1, 0, new g19(this, (byte) 0), null));
                this.J2.setText(cn.W2(uo6.M0(2131743666, null)));
            } else if (this.w2 != null) {
                CharSequence Z0 = Z0(uo6.a0(null, null, 2131743665, h03.m(0, user.first_name, user.last_name), "<STICKERSET>"));
                try {
                    Z0 = s24.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Z0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Z0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Z0);
                }
                int indexOf = Z0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet o0 = i57.e0(this.S1).o0(this.w2, false);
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
                        spannableStringBuilder2.setSpan(new co(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (o0 != null && o0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) o0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new do6(cn.M(100.0f), this.I2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new y51(this, (byte) 10), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.I2[1].setOnLinkPressListener(new h19(this, (byte) 0));
                    tj6[] tj6VarArr2 = this.I2;
                    if (document != null) {
                        if (tj6VarArr2 != null) {
                            tj6VarArr2[1].setText(spannableStringBuilder);
                            if (this.I2[1].getVisibility() != 0) {
                                tj6[] tj6VarArr3 = this.I2;
                                if (z) {
                                    tj6VarArr3[1].setAlpha(0.0f);
                                    this.I2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                                    k93 k93Var = k93.f;
                                    k09.u(alpha, k93Var, 200L);
                                    this.I2[0].animate().alpha(0.0f).setInterpolator(k93Var).setDuration(200L).withEndAction(new g19(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new j19(this, (byte) 0));
                                    ofFloat.setInterpolator(k93Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    tj6VarArr3[1].setAlpha(1.0f);
                                    this.I2[1].setVisibility(0);
                                    this.I2[0].setAlpha(0.0f);
                                    this.I2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        tj6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.J2.setText(cn.W2(uo6.M0(2131743666, null)));
            } else if (this.y2) {
                tj6VarArr[0].setText(cn.W2(uo6.a0(null, null, 2131743667, h03.m(0, user.first_name, user.last_name))));
                this.J2.setText(cn.W2(uo6.a0(null, null, 2131743666, h03.m(0, user.first_name, user.last_name))));
            } else {
                s75 s75Var = this.U1;
                if (s75Var != null) {
                    if (this.W1) {
                        tj6 tj6Var = tj6VarArr[0];
                        String str3 = "";
                        if (user == null) {
                            str = "";
                        } else {
                            str = user.first_name;
                        }
                        tj6Var.setText(Z0(uo6.a0(null, null, 2131743669, str, uo6.G(s75Var.d(), "GiftMonths", new Object[0]))));
                        tj6 tj6Var2 = this.J2;
                        if (user != null) {
                            str3 = user.first_name;
                        }
                        tj6Var2.setText(Z0(uo6.a0(null, null, 2131743670, str3)));
                    } else if (user != null && !TextUtils.isEmpty(user.first_name) && user.id != 777000) {
                        this.I2[0].setText(Z0(uo6.a0(null, null, 2131743672, user.first_name, uo6.G(s75Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(cn.W2(uo6.M0(2131743673, null)));
                    } else {
                        this.I2[0].setText(Z0(uo6.a0(null, null, 2131743671, uo6.G(s75Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(cn.W2(uo6.M0(2131743673, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.V1;
                    if (starGift != null) {
                        tj6VarArr[0].setText(uo6.M0(2131749945, null));
                        this.I2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        tj6 tj6Var3 = this.J2;
                        if (z2) {
                            tj6Var3.setText(cn.W2(uo6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            tj6Var3.setText(cn.W2(uo6.M0(2131749949, null)));
                        }
                        this.J2.setTextSize(1, 14.0f);
                    } else if (user == null) {
                        tj6VarArr[0].setText(uo6.M0(2131743680, null));
                        this.J2.setText(cn.W2(uo6.M0(2131743678, null)));
                    } else {
                        tj6VarArr[0].setText(Z0(uo6.a0(null, null, 2131743674, h03.m(0, user.first_name, user.last_name))));
                        this.J2.setText(cn.W2(uo6.M0(2131743675, null)));
                    }
                }
            }
            try {
                tj6 tj6Var4 = this.I2[0];
                tj6Var4.setText(s24.m(tj6Var4.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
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
        if (!yuc.h(this.S1).p() && this.U1 == null) {
            int i3 = this.Z1;
            this.Z1 = i3 + 1;
            this.g2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == v28.D0 && (inputStickerSet = this.w2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.e().k(v28.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ns4 ns4Var = this.i2;
        if (ns4Var.c) {
            ns4Var.animate().alpha(0.0f).setDuration(150L).start();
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
        if (view instanceof q4b) {
            drawable = ((q4b) view).getRightDrawable();
        } else if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            pn pnVar = dg2Var.Pa;
            dg2Var.y2();
            drawable = pnVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof dg2) {
            ((dg2) view2).y2();
        } else {
            view2.invalidate();
        }
        vg4 vg4Var = this.l2;
        if (vg4Var != null) {
            vg4Var.m(100L);
        }
        this.C2.addUpdateListener(new j19(this, (byte) 1));
        this.C2.addListener(new fg8(this, drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(k93.h);
        this.C2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(yuc.w0).b(this, v28.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(yuc.w0).n(this, v28.D0);
    }

    @Override
    public final void show() {
        super.show();
        v28.e().k(v28.l1, 4);
        if (this.D2) {
            cn.h3(new g19(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        vg4 vg4Var = this.l2;
        if (vg4Var != null) {
            vg4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new fq8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public n19(e eVar, int i, TLRPC.User user, z6c z6cVar) {
        this(eVar, i, user, null, null, z6cVar);
    }
}
