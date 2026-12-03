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
public class qq8 extends mz0 implements as7 {
    public boolean A2;
    public boolean B2;
    public FrameLayout C2;
    public final FrameLayout D2;
    public FrameLayout E2;
    public oa6[] F2;
    public oa6 G2;
    public final ArrayList O1;
    public int P1;
    public final TLRPC.User Q1;
    public final zz4 R1;
    public final TL_stars.StarGift S1;
    public boolean T1;
    public final eq8 U1;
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
    public final mm4 f2;
    public final gq8 g2;
    public vb h2;
    public jb4 i2;
    public kub j2;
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

    public qq8(e eVar, int i, TLRPC.User user, zz4 zz4Var, TL_stars.StarGift starGift, stb stbVar) {
        super(eVar, false, false, stbVar);
        ArrayList arrayList = new ArrayList();
        this.O1 = arrayList;
        this.w2 = new int[2];
        this.x2 = 0.0f;
        F();
        this.k2 = eVar;
        this.q1 = 0.26f;
        this.Q1 = user;
        this.P1 = i;
        this.R1 = zz4Var;
        this.S1 = starGift;
        this.U1 = new eq8(getContext(), null);
        PremiumPreviewFragment.r0(i, arrayList);
        if (zz4Var != null || ygc.h(i).p()) {
            this.C2.setVisibility(8);
        }
        gq8 gq8Var = new gq8(wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, null);
        this.g2 = gq8Var;
        gq8Var.m = true;
        gq8Var.o = 1.0f;
        gq8Var.p = 0.0f;
        gq8Var.q = 0.0f;
        gq8Var.b = 0.0f;
        gq8Var.c = 0.0f;
        a1();
        this.j1.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        this.j1.setOnItemClickListener(new lq8(this, i, eVar, (byte) 0));
        iw6.d0(i).q1();
        PremiumPreviewFragment.w0("profile");
        mm4 mm4Var = new mm4(getContext());
        this.f2 = mm4Var;
        this.c.addView(mm4Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.D2 = frameLayout;
        this.b.addView(frameLayout, sye.e(-1, 140, 87));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        return new my0(this, (byte) 6);
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131743867, null);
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
                eq8 eq8Var = this.U1;
                eq8Var.a((zq8) arrayList.get(i3), false);
                eq8Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((zq8) arrayList.get(i3)).e = i4;
                i4 += eq8Var.getMeasuredHeight();
                i3++;
            } else {
                this.V1 = i4;
                this.c.getLocationOnScreen(this.w2);
                return;
            }
        }
    }

    @Override
    public final void K0(psa psaVar) {
        this.P1 = ygc.t0;
        up8 up8Var = new up8(this.H0, getContext(), false);
        up8Var.b(PremiumPreviewFragment.s0(this.P1, null), new ov7(this, (byte) 24), false);
        this.C2 = new FrameLayout(getContext());
        View view = new View(getContext());
        uub.h(wtb.d7, this.H0, view);
        this.C2.addView(view, sye.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        pl.V3(view, true, 1.0f, true, false);
        if (!ygc.h(this.P1).p() && !(this instanceof gr8)) {
            this.C2.addView(up8Var, sye.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            uub.h(wtb.h5, this.H0, this.C2);
            psaVar.addView(this.C2, sye.e(-1, 68, 80));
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
            if (view4 instanceof ura) {
                drawable = ((ura) view4).getRightDrawable();
            } else if (view4 instanceof md2) {
                drawable = ((md2) view4).Ga;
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
            if (pl.Q1()) {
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
            float T1 = pl.T1(f, measuredWidth, k63.h.getInterpolation(this.x2));
            float T12 = pl.T1(f2, measuredHeight2, this.x2);
            float f5 = this.q2;
            float f6 = this.x2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, T1, T12);
            int i2 = (int) T1;
            int i3 = (int) T12;
            drawable.setBounds(dq1.A(2, i2, drawable), dq1.y(2, i3, drawable), dq1.w(2, i2, drawable), dq1.j(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.x2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float T13 = pl.T1(f4, 1.0f, this.x2);
            canvas.scale(T13, T13, T1, T12);
            ep9.m(view.getMeasuredHeight(), 2.0f, T12, T1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void U0(kub kubVar) {
        kubVar.addView(this.s2, sye.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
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
            return pl.O2(str, wtb.u6, this.H0, null, false);
        }
        return pl.M2(str, num.intValue(), null);
    }

    public void Z0(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        oa6[] oa6VarArr = this.F2;
        if (oa6VarArr != null && this.G2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.u2;
            TLRPC.User user = this.Q1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.F2[0].setText(pl.P2(qf6.a0(null, null, 2131743855, vh3.t(user), str2), -1, 0, new jq8(this, (byte) 0), null));
                this.G2.setText(pl.U2(qf6.M0(2131743853, null)));
            } else if (this.t2 != null) {
                CharSequence Y0 = Y0(qf6.a0(null, null, 2131743852, jx2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
                try {
                    Y0 = tx3.m(Y0, this.F2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Y0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Y0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Y0);
                }
                int indexOf = Y0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet n0 = iw6.d0(this.P1).n0(this.t2, false);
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
                        spannableStringBuilder2.setSpan(new pm(document, this.F2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (n0 != null && n0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) n0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new ze6(pl.M(100.0f), this.F2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new z31(this, (byte) 9), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.F2[1].setOnLinkPressListener(new kq8(this, (byte) 0));
                    oa6[] oa6VarArr2 = this.F2;
                    if (document != null) {
                        if (oa6VarArr2 != null) {
                            oa6VarArr2[1].setText(spannableStringBuilder);
                            if (this.F2[1].getVisibility() != 0) {
                                oa6[] oa6VarArr3 = this.F2;
                                if (z) {
                                    oa6VarArr3[1].setAlpha(0.0f);
                                    this.F2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.F2[1].animate().alpha(1.0f);
                                    k63 k63Var = k63.f;
                                    op8.t(alpha, k63Var, 200L);
                                    this.F2[0].animate().alpha(0.0f).setInterpolator(k63Var).setDuration(200L).withEndAction(new jq8(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new mq8(this, (byte) 0));
                                    ofFloat.setInterpolator(k63Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    oa6VarArr3[1].setAlpha(1.0f);
                                    this.F2[1].setVisibility(0);
                                    this.F2[0].setAlpha(0.0f);
                                    this.F2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        oa6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.G2.setText(pl.U2(qf6.M0(2131743853, null)));
            } else if (this.v2) {
                oa6VarArr[0].setText(pl.U2(qf6.a0(null, null, 2131743854, jx2.m(0, user.first_name, user.last_name))));
                this.G2.setText(pl.U2(qf6.a0(null, null, 2131743853, jx2.m(0, user.first_name, user.last_name))));
            } else {
                zz4 zz4Var = this.R1;
                if (zz4Var != null) {
                    if (this.T1) {
                        oa6 oa6Var = oa6VarArr[0];
                        String str3 = "";
                        if (user == null) {
                            str = "";
                        } else {
                            str = user.first_name;
                        }
                        oa6Var.setText(Y0(qf6.a0(null, null, 2131743856, str, qf6.G(zz4Var.d(), "GiftMonths", new Object[0]))));
                        oa6 oa6Var2 = this.G2;
                        if (user != null) {
                            str3 = user.first_name;
                        }
                        oa6Var2.setText(Y0(qf6.a0(null, null, 2131743857, str3)));
                    } else if (user != null && !TextUtils.isEmpty(user.first_name) && user.id != 777000) {
                        this.F2[0].setText(Y0(qf6.a0(null, null, 2131743859, user.first_name, qf6.G(zz4Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(pl.U2(qf6.M0(2131743860, null)));
                    } else {
                        this.F2[0].setText(Y0(qf6.a0(null, null, 2131743858, qf6.G(zz4Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(pl.U2(qf6.M0(2131743860, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.S1;
                    if (starGift != null) {
                        oa6VarArr[0].setText(qf6.M0(2131750018, null));
                        this.F2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        oa6 oa6Var3 = this.G2;
                        if (z2) {
                            oa6Var3.setText(pl.U2(qf6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            oa6Var3.setText(pl.U2(qf6.M0(2131750022, null)));
                        }
                        this.G2.setTextSize(1, 14.0f);
                    } else if (user == null) {
                        oa6VarArr[0].setText(qf6.M0(2131743867, null));
                        this.G2.setText(pl.U2(qf6.M0(2131743865, null)));
                    } else {
                        oa6VarArr[0].setText(Y0(qf6.a0(null, null, 2131743861, jx2.m(0, user.first_name, user.last_name))));
                        this.G2.setText(pl.U2(qf6.M0(2131743862, null)));
                    }
                }
            }
            try {
                oa6 oa6Var4 = this.F2[0];
                oa6Var4.setText(tx3.m(oa6Var4.getText(), this.F2[0].getPaint().getFontMetricsInt(), false, null, 0));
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
        if (!ygc.h(this.P1).p() && this.R1 == null) {
            int i3 = this.W1;
            this.W1 = i3 + 1;
            this.d2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == es7.B0 && (inputStickerSet = this.t2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            Z0(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        es7.e().k(es7.k1, 4);
        ValueAnimator valueAnimator = this.z2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mm4 mm4Var = this.f2;
        if (mm4Var.c) {
            mm4Var.animate().alpha(0.0f).setDuration(150L).start();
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
        if (view instanceof ura) {
            drawable = ((ura) view).getRightDrawable();
        } else if (view instanceof md2) {
            md2 md2Var = (md2) view;
            cm cmVar = md2Var.Ga;
            md2Var.r2();
            drawable = cmVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.r2;
        if (view2 instanceof md2) {
            ((md2) view2).r2();
        } else {
            view2.invalidate();
        }
        jb4 jb4Var = this.i2;
        if (jb4Var != null) {
            jb4Var.m(100L);
        }
        this.z2.addUpdateListener(new mq8(this, (byte) 1));
        this.z2.addListener(new aj8(this, drawable, (byte) 2));
        this.z2.setDuration(600L);
        this.z2.setInterpolator(k63.h);
        this.z2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(ygc.t0).b(this, es7.B0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(ygc.t0).n(this, es7.B0);
    }

    @Override
    public final void show() {
        super.show();
        es7.e().k(es7.j1, 4);
        if (this.A2) {
            pl.f3(new jq8(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        jb4 jb4Var = this.i2;
        if (jb4Var != null) {
            jb4Var.setDialogVisible(true);
        }
        this.h2.setPaused(true);
        dialog.setOnDismissListener(new jf8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void W0(View view) {
    }

    public void T0(int i, View view) {
    }

    public qq8(e eVar, int i, TLRPC.User user, stb stbVar) {
        this(eVar, i, user, null, null, stbVar);
    }
}
