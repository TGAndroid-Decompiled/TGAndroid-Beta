package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.Switch;
public final class a1 extends d01 implements ax7 {
    public final w61 A2;
    public final w61 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public s9f K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public ic9 O2;
    public f8f P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public qoc S1;
    public hx1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public qoc V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final syd[] X2;
    public qoc Y1;
    public final tyd[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public qoc b2;
    public CharSequence c2;
    public ubf d2;
    public ubf e2;
    public long f2;
    public boolean g2;
    public rbf h2;
    public mx1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public srb o2;
    public boolean p2;
    public final rd q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final qx3 w2;
    public an5 x2;
    public final LinearLayout y2;
    public final w61 z2;

    public a1(Context context, ule uleVar) {
        super(context, null, true, true, 2, uleVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        this.X2 = new syd[3];
        this.Y2 = new tyd[3];
        rd U1 = mk7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = yle.A6;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i, this.K0)), 1, -1);
        wme K = ane.K(0.1f, i);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, K, uleVar);
        this.n1.addView(imageView, euh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u0i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, uleVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        int M = nm.M(28.0f);
        int i2 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        z0Var.setBackground(Z);
        ane.j(z0Var, Z, M2, null, uleVar);
        z0Var.setRoundRadius(28);
        z0Var.a(2131232507, fj6.M0(2131754959, null), new g(this, (byte) 3));
        z0Var.a(2131231890, fj6.M0(2131754960, null), new g(this, (byte) 3));
        z0Var.a(2131231877, fj6.M0(2131754961, null), new g(this, (byte) 3));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, euh.d(-1, -1.0f, 119, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        qx3 qx3Var = new qx3(context, fj6.M0(2131754011, null), true, false, mk7.w1(this.a).r4.j0.f(), uleVar);
        this.w2 = qx3Var;
        px3 px3Var = qx3Var.d;
        px3Var.setImeOptions(6);
        px3Var.setMaxLines(5);
        ShapeDrawable Z2 = yle.Z(nm.M(20.0f), yle.u0(i2, uleVar));
        wme M3 = ane.M(i2);
        qx3Var.setBackground(Z2);
        ane.j(qx3Var, Z2, M3, null, uleVar);
        px3Var.addTextChangedListener(new u(this, (byte) 0));
        frameLayout2.addView(qx3Var, euh.c(-2.0f, -1));
        frameLayout2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        px3Var.setPadding(nm.M(11.0f), nm.M(15.0f), nm.M(53.0f), nm.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, uleVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, uleVar, context, (byte) 0);
        r1();
        z0Var2.c(-1, true);
        String E0 = h2f.E0();
        this.m2 = E0;
        if (E0 == null) {
            this.m2 = x3f.l();
        }
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = yle.U6;
        p0(yle.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i3, this.K0)), yle.u0(i3, this.K0), yle.u0(i3, this.K0)}));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        this.A2 = w61Var;
        w61Var.setScaleLoading(true);
        linearLayout.addView(w61Var, euh.p(-1, 48, 1.0f, 119));
        w61 h = mob.h(24, uleVar, context, true);
        this.B2 = h;
        h.setOnClickListener(new b(this, (byte) 10));
        h.setOnLongClickListener(new r(this, uleVar, context, (byte) 0));
        linearLayout.addView(h, euh.t(48, 48, 5, 10, 0, 0, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        this.z2 = h2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        h2.setText(spannableStringBuilder);
        h2.setOnClickListener(new s(this, uleVar, (byte) 0));
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(h2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = euh.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        p1(false);
        ch9 ch9Var = this.m1;
        int i10 = this.v0;
        ch9Var.setPadding(i10, 0, i10, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 0));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(i63.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, (byte) 0));
        this.P2.O(false);
        nm.h3(new a(this, (byte) 0));
        ex7.f(this.a).b(this, ex7.f4);
    }

    public static void Y0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
            if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockCollage)) {
                if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                    if (richText != null) {
                        Z0(richText, sb);
                        return;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    for (int i = 0; i < pageblocklist.items.size(); i++) {
                        if (i > 0) {
                            sb.append("\n");
                        }
                        zjc zjcVar = pageblocklist.items.get(i);
                        if (zjcVar instanceof ckc) {
                            Z0(((ckc) zjcVar).text, sb);
                        } else if (zjcVar instanceof akc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((akc) zjcVar).blocks;
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (i2 > 0) {
                                    sb.append("\n");
                                }
                                Y0(arrayList.get(i2), sb);
                            }
                        }
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                    TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                    for (int i3 = 0; i3 < pageblockorderedlist.items.size(); i3++) {
                        if (i3 > 0) {
                            sb.append("\n");
                        }
                        ekc ekcVar = pageblockorderedlist.items.get(i3);
                        if (ekcVar instanceof gkc) {
                            Z0(((gkc) ekcVar).text, sb);
                        } else if (ekcVar instanceof fkc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((fkc) ekcVar).blocks;
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (i4 > 0) {
                                    sb.append("\n");
                                }
                                Y0(arrayList2.get(i4), sb);
                            }
                        }
                    }
                    return;
                } else {
                    return;
                }
            }
            yjc yjcVar = pageBlock.caption;
            if (yjcVar != null) {
                Z0(yjcVar.text, sb);
                return;
            }
            return;
        }
        Z0(pageBlock.text, sb);
    }

    public static void Z0(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
        } else if (richText instanceof TL_iv.textConcat) {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                Z0(textconcat.texts.get(i), sb);
            }
        } else if (richText != null) {
            Z0(richText.text, sb);
        }
    }

    public static void a1(TL_iv.PageBlock pageBlock, SpannableStringBuilder spannableStringBuilder) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
            if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockCollage)) {
                if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                    if (richText != null) {
                        spannableStringBuilder.append((CharSequence) dw9.r(richText, null, true));
                        return;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    for (int i = 0; i < pageblocklist.items.size(); i++) {
                        if (i > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        zjc zjcVar = pageblocklist.items.get(i);
                        if (zjcVar instanceof ckc) {
                            spannableStringBuilder.append((CharSequence) dw9.r(((ckc) zjcVar).text, null, true));
                        } else if (zjcVar instanceof akc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((akc) zjcVar).blocks;
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (i2 > 0) {
                                    spannableStringBuilder.append("\n");
                                }
                                a1(arrayList.get(i2), spannableStringBuilder);
                            }
                        }
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                    TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                    for (int i3 = 0; i3 < pageblockorderedlist.items.size(); i3++) {
                        if (i3 > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        ekc ekcVar = pageblockorderedlist.items.get(i3);
                        if (ekcVar instanceof gkc) {
                            spannableStringBuilder.append((CharSequence) dw9.r(((gkc) ekcVar).text, null, true));
                        } else if (ekcVar instanceof fkc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((fkc) ekcVar).blocks;
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (i4 > 0) {
                                    spannableStringBuilder.append("\n");
                                }
                                a1(arrayList2.get(i4), spannableStringBuilder);
                            }
                        }
                    }
                    return;
                } else {
                    return;
                }
            }
            yjc yjcVar = pageBlock.caption;
            if (yjcVar != null) {
                spannableStringBuilder.append((CharSequence) dw9.r(yjcVar.text, null, true));
                return;
            }
            return;
        }
        spannableStringBuilder.append((CharSequence) dw9.r(pageBlock.text, pageBlock, true));
    }

    public static void n1(v41 v41Var, int i) {
        int i2;
        String a0;
        if (v41Var.X() == null) {
            return;
        }
        ss ssVar = mk7.w1(i).r4;
        boolean p = t9f.h(i).p();
        if (!p) {
            i2 = 2131624228;
        } else {
            i2 = 2131624012;
        }
        String M0 = fj6.M0(2131754973, null);
        if (!p) {
            a0 = fj6.a0(null, null, 2131754974, Integer.valueOf(ssVar.k0.f()), Integer.valueOf(ssVar.l0.f()));
        } else {
            a0 = fj6.a0(null, null, 2131754975, Integer.valueOf(ssVar.l0.f()));
        }
        v41Var.I(i2, M0, nm.S2(a0, -1, 0, new h(v41Var, (byte) 0), null)).j();
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.N2 == null) {
            this.N2 = fj6.M0(2131755003, null);
            ic9 ic9Var = new ic9(2131624011, nm.M(24.0f), nm.M(24.0f));
            this.O2 = ic9Var;
            ic9Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override
    public final void H0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(nm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(nm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(h16 h16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = yle.y8;
        int i2 = yle.z8;
        a8 a8Var = new a8(1, this.K0, getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(yle.u0(i, this.K0), yle.u0(i2, this.K0));
        a8Var.setSelectorColor(yle.q1(0.12f, yle.u0(i, this.K0)));
        a8Var.setOnClickListener(new o(h16Var, z, runnable, (byte) 0));
        linearLayout.addView(a8Var, euh.o(-1, -2));
    }

    public final syd V0(int i) {
        String str;
        i4c i4cVar;
        ?? tLMethod = new TLMethod();
        if (i == 0) {
            tLMethod.translate_to_lang = x3f.J(this.m2);
            srb srbVar = this.o2;
            if (srbVar != null) {
                i4cVar = e3i.b(srbVar);
            } else {
                ?? tLObject = new TLObject();
                tLObject.tone = null;
                i4cVar = tLObject;
            }
            tLMethod.tone = i4cVar;
            tLMethod.emojify = this.p2;
            return tLMethod;
        } else if (i == 1) {
            srb selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                ?? tLObject2 = new TLObject();
                if (TextUtils.isEmpty(this.E2)) {
                    str = "";
                } else {
                    str = this.E2;
                }
                tLObject2.custom_prompt = str;
                tLMethod.tone = tLObject2;
            } else if (selectedTone instanceof urb) {
                ?? tLObject3 = new TLObject();
                urb urbVar = (urb) selectedTone;
                tLObject3.id = urbVar.id;
                tLObject3.access_hash = urbVar.access_hash;
                tLMethod.tone = tLObject3;
            } else if (selectedTone instanceof vrb) {
                ?? tLObject4 = new TLObject();
                tLObject4.tone = ((vrb) selectedTone).tone;
                tLMethod.tone = tLObject4;
            }
            tLMethod.emojify = this.p2;
            return tLMethod;
        } else {
            if (i == 2) {
                tLMethod.proofread = true;
            }
            return tLMethod;
        }
    }

    public final void W0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        bwa titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final nd X0() {
        String M0;
        z0 z0Var = this.s2;
        if (z0Var == null) {
            return null;
        }
        int selectedTab = z0Var.getSelectedTab();
        syd V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        i4c i4cVar = V0.tone;
        if (i4cVar instanceof l4c) {
            return null;
        }
        ?? obj = new Object();
        obj.f = selectedTab;
        obj.a = z;
        obj.b = V0.emojify;
        obj.c = V0.translate_to_lang;
        obj.d = i4cVar;
        if (selectedTab == 0) {
            String B0 = h2f.B0(h2f.H0(this.m2, null, null));
            if (this.n2 != null) {
                B0 = zt6.q(this.n2, " ", B0, new StringBuilder());
            }
            obj.e = B0;
        } else if (selectedTab == 1) {
            srb selectedTone = this.t2.getSelectedTone();
            if (!(selectedTone instanceof t0) && selectedTone != null && !TextUtils.isEmpty(selectedTone.title)) {
                M0 = selectedTone.title;
            } else {
                M0 = fj6.M0(2131754960, null);
            }
            obj.e = M0;
        } else {
            obj.e = fj6.M0(2131754961, null);
        }
        if (obj.b) {
            obj.e = h50.k(new StringBuilder(), obj.e, " + Emoji");
        }
        return obj;
    }

    public final qoc b1() {
        if (!this.W2) {
            int selectedTab = this.s2.getSelectedTab();
            if (selectedTab == 0) {
                if (!this.T1) {
                    return this.V1;
                }
                return null;
            } else if (selectedTab == 2) {
                if (!this.Z1) {
                    return this.b2;
                }
                return null;
            } else if (this.W1) {
                return null;
            } else {
                qoc qocVar = this.Y1;
                if (qocVar == null) {
                    return this.S1;
                }
                return qocVar;
            }
        }
        return null;
    }

    @Override
    public final void c0() {
        super.c0();
        ValueAnimator valueAnimator = this.Q0;
        LinearLayout linearLayout = this.y2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final CharSequence c1() {
        if (e1()) {
            qoc b1 = b1();
            if (b1 != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i = 0; i < b1.blocks.size(); i++) {
                    if (i > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    a1(b1.blocks.get(i), spannableStringBuilder);
                }
                return spannableStringBuilder;
            }
            return null;
        } else if (!this.W2) {
            int selectedTab = this.s2.getSelectedTab();
            if (selectedTab == 0) {
                if (!this.T1) {
                    return this.U1;
                }
                return null;
            } else if (selectedTab == 2) {
                if (!this.Z1) {
                    return this.c2;
                }
                return null;
            } else if (this.W1) {
                return null;
            } else {
                CharSequence charSequence = this.X1;
                if (charSequence == null) {
                    return this.R1;
                }
                return charSequence;
            }
        } else {
            return null;
        }
    }

    public final boolean d1() {
        if (this.R2 != null && this.h2 != null && !this.g2 && !e1() && this.f2 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.f4) {
            r1();
        }
    }

    @Override
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.f4);
        rd rdVar = this.q2;
        if (rdVar != null) {
            rdVar.d = false;
        }
        super.dismiss();
    }

    public final boolean e1() {
        if (this.S1 != null) {
            return true;
        }
        return false;
    }

    public final void f1(boolean z) {
        View view;
        int[] iArr;
        int[] iArr2;
        if (this.x2 != null) {
            int i = 0;
            while (true) {
                ch9 ch9Var = this.m1;
                if (i < ch9Var.getChildCount()) {
                    view = ch9Var.getChildAt(i);
                    v6f G = this.P2.G(RecyclerView.U(view) - 1);
                    if (G != null && G.c == this.t2) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            an5 an5Var = this.x2;
            if (view != null) {
                an5Var.setVisibility(0);
                view.getLocationInWindow(this.L2);
                ((View) this.x2.getParent()).getLocationInWindow(this.M2);
                float scaleY = (view.getScaleY() * view.getHeight()) + (iArr[1] - iArr2[1]);
                if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                    this.x2.setTranslationY(scaleY);
                }
            } else if (!z) {
                an5Var.setVisibility(4);
            } else {
                an5Var.setVisibility(4);
                this.x2.f(true);
            }
        }
    }

    public final v6f g1(int i, qoc qocVar, boolean z) {
        if (qocVar == null) {
            qocVar = this.S1;
        }
        int i2 = ot9.b;
        v6f M = v6f.M(ot9.class);
        M.H = qocVar;
        M.d = i;
        M.e = z;
        return M;
    }

    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        i4c i4cVar;
        o1();
        boolean e1 = e1();
        a01 a01Var = this.n1;
        z0 z0Var = this.s2;
        if (e1) {
            String str = "";
            int selectedTab = z0Var.getSelectedTab();
            ?? tLMethod = new TLMethod();
            qoc qocVar = this.S1;
            v9c v9cVar = new v9c();
            if (qocVar != null) {
                v9cVar.rtl = qocVar.rtl;
                v9cVar.blocks = new ArrayList<>(qocVar.blocks.size());
                for (int i = 0; i < qocVar.blocks.size(); i++) {
                    v9cVar.blocks.add(oha.x0(qocVar.blocks.get(i)));
                }
                ArrayList<TLRPC.Photo> arrayList = qocVar.photos;
                if (arrayList != null && !arrayList.isEmpty()) {
                    v9cVar.flags |= 4;
                    ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.Photo photo = arrayList2.get(i2);
                        i2++;
                        TLRPC.Photo photo2 = photo;
                        w8c w8cVar = new w8c((byte) 0);
                        w8cVar.id = photo2.id;
                        w8cVar.access_hash = photo2.access_hash;
                        byte[] bArr = photo2.file_reference;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        w8cVar.file_reference = bArr;
                        v9cVar.photos.add(w8cVar);
                    }
                }
                ArrayList<TLRPC.Document> arrayList3 = qocVar.documents;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    v9cVar.flags |= 8;
                    ArrayList<TLRPC.Document> arrayList4 = qocVar.documents;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList4.get(i3);
                        i3++;
                        TLRPC.Document document2 = document;
                        z5c z5cVar = new z5c((byte) 0);
                        z5cVar.id = document2.id;
                        z5cVar.access_hash = document2.access_hash;
                        byte[] bArr2 = document2.file_reference;
                        if (bArr2 == null) {
                            bArr2 = new byte[0];
                        }
                        z5cVar.file_reference = bArr2;
                        v9cVar.documents.add(z5cVar);
                    }
                }
            }
            tLMethod.text = v9cVar;
            if (selectedTab == 0) {
                tLMethod.translate_to_lang = x3f.J(this.m2);
                srb srbVar = this.o2;
                if (srbVar != null) {
                    i4cVar = e3i.b(srbVar);
                } else {
                    ?? tLObject = new TLObject();
                    tLObject.tone = null;
                    i4cVar = tLObject;
                }
                tLMethod.tone = i4cVar;
                tLMethod.emojify = this.p2;
            } else if (selectedTab == 1) {
                srb selectedTone = this.t2.getSelectedTone();
                if (selectedTone instanceof t0) {
                    ?? tLObject2 = new TLObject();
                    if (!TextUtils.isEmpty(this.E2)) {
                        str = this.E2;
                    }
                    tLObject2.custom_prompt = str;
                    tLMethod.tone = tLObject2;
                } else if (selectedTone instanceof urb) {
                    ?? tLObject3 = new TLObject();
                    urb urbVar = (urb) selectedTone;
                    tLObject3.id = urbVar.id;
                    tLObject3.access_hash = urbVar.access_hash;
                    tLMethod.tone = tLObject3;
                } else if (selectedTone instanceof vrb) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.tone = ((vrb) selectedTone).tone;
                    tLMethod.tone = tLObject4;
                }
                tLMethod.emojify = this.p2;
            } else if (selectedTab == 2) {
                tLMethod.proofread = true;
            }
            tyd tydVar = this.Y2[selectedTab];
            if (tydVar == null || tydVar.proofread != tLMethod.proofread || tydVar.emojify != tLMethod.emojify || !e3i.a(tydVar.tone, tLMethod.tone) || !TextUtils.equals(tydVar.translate_to_lang, tLMethod.translate_to_lang)) {
                if (tLMethod.emojify || tLMethod.proofread || tLMethod.tone != null || tLMethod.translate_to_lang != null) {
                    this.W2 = true;
                    this.F2 = false;
                    p1(true);
                    bwa titleTextView = a01Var.getTitleTextView();
                    titleTextView.i(this.O2);
                    this.O2.start();
                    if (selectedTab == 0) {
                        this.T1 = true;
                    } else if (selectedTab == 1) {
                        this.W1 = true;
                    } else if (selectedTab == 2) {
                        this.Z1 = true;
                    }
                    this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new e(this, titleTextView, selectedTab, (Object) tLMethod, (byte) 1));
                    this.P2.O(true);
                    return;
                }
                return;
            }
            return;
        }
        String str2 = "";
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.R1};
        tL_textWithEntities.entities = zz6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 != null) {
            str2 = charSequence5.toString();
        }
        tL_textWithEntities.text = str2;
        int selectedTab2 = z0Var.getSelectedTab();
        syd V0 = V0(selectedTab2);
        V0.text = tL_textWithEntities;
        syd sydVar = this.X2[selectedTab2];
        if (sydVar == null || sydVar.proofread != V0.proofread || sydVar.emojify != V0.emojify || !e3i.a(sydVar.tone, V0.tone) || !TextUtils.equals(sydVar.translate_to_lang, V0.translate_to_lang)) {
            if (!V0.emojify && !V0.proofread && V0.tone == null && V0.translate_to_lang == null) {
                return;
            }
            this.W2 = true;
            this.F2 = false;
            p1(true);
            bwa titleTextView2 = a01Var.getTitleTextView();
            titleTextView2.i(this.O2);
            this.O2.start();
            int selectedTab3 = z0Var.getSelectedTab();
            CharSequence charSequence6 = this.R1;
            if (selectedTab3 == 0 && (charSequence4 = this.U1) != null) {
                charSequence6 = charSequence4;
            }
            if (selectedTab3 == 1 && (charSequence3 = this.X1) != null) {
                charSequence6 = charSequence3;
            }
            if (selectedTab3 == 2 && (charSequence2 = this.a2) != null) {
                charSequence = charSequence2;
            } else {
                charSequence = charSequence6;
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(16.0f));
            int M = nm.q.x - nm.M(64.0f);
            int i4 = this.v0;
            int b = mvh.b(new StaticLayout(charSequence, textPaint, (M - i4) - i4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < b; i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                int M2 = nm.M((int) (Math.random() * 50.0d));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) fj6.M0(2131748415, null));
                xh6 xh6Var = new xh6(null, M2, 0, null);
                xh6Var.f = nm.M(6.0f);
                xh6Var.h = 0.5f;
                xh6Var.n = true;
                spannableStringBuilder.setSpan(xh6Var, length, spannableStringBuilder.length(), 33);
            }
            if (selectedTab2 == 0) {
                this.T1 = true;
                this.U1 = spannableStringBuilder;
            } else if (selectedTab2 == 1) {
                this.W1 = true;
                this.X1 = spannableStringBuilder;
            } else if (selectedTab2 == 2) {
                this.Z1 = true;
                this.a2 = spannableStringBuilder;
            }
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(V0, new lc((byte) 0), new e(this, titleTextView2, selectedTab2, V0, (byte) 0));
            this.P2.O(true);
        }
    }

    public final void i1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            qoc b1 = b1();
            if (b1 != null) {
                this.i2.a(b1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
            }
        } else if (this.h2 != null && c1() != null) {
            this.h2.a(c1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        }
    }

    public final void j1(long j, boolean z, rbf rbfVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = rbfVar;
        if (this.R2 != null) {
            return;
        }
        ?? tieVar = new tie(21, this.K0, getContext(), false);
        this.R2 = tieVar;
        Switch checkBox = tieVar.getCheckBox();
        int i = yle.G6;
        int i2 = yle.xi;
        int i3 = yle.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(yle.d0(yle.u0(yle.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(qoc qocVar) {
        this.S1 = qocVar;
        Pattern pattern = e66.a;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < qocVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(qocVar.blocks.get(i), sb);
        }
        e66.b(sb.toString(), new c(this, (byte) 0), new pb3((byte) 1), false);
        r1();
    }

    public final void l1(CharSequence charSequence) {
        String str;
        Object[] spans;
        if (!(charSequence instanceof Spanned)) {
            str = charSequence.toString();
        } else {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {pke.class, dm2.class, uza.class, c7f.class, b7f.class, y6f.class, z6f.class, ht4.class, x6f.class, w6f.class, nn.class};
            int i = 0;
            for (int i2 = 11; i < i2; i2 = 11) {
                for (Object obj : spanned.getSpans(0, spanned.length(), clsArr[i])) {
                    spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
                }
                i++;
            }
            str = spannableStringBuilder;
        }
        this.R1 = str;
        Pattern pattern = e66.a;
        e66.b(charSequence.toString(), new c(this, (byte) 1), new pb3((byte) 2), false);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                p0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void m1(srb srbVar) {
        String str;
        this.o2 = srbVar;
        if (srbVar != null && !TextUtils.isEmpty(srbVar.title)) {
            str = srbVar.title;
        } else {
            str = null;
        }
        this.n2 = str;
        W0();
        h1();
        this.P2.O(true);
    }

    public final void o1() {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        float f;
        if (!d1()) {
            return;
        }
        nd b = od.b(this.a, this.f2);
        nd X0 = X0();
        if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !e3i.a(od.d(b.d), od.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
            od.e(this.a, this.f2, X0);
            hx1 hx1Var = this.S2;
            if (hx1Var != null) {
                hx1Var.run();
            }
            b = X0;
        }
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X0 = b;
        }
        h0 h0Var = this.R2;
        if (!h0Var.O) {
            h0Var.O = true;
            h0Var.g("Always use in this chat", "", false, false, false);
        }
        if (X0 != null) {
            if (this.U2 == null) {
                this.U2 = new i0();
            }
            spannableStringBuilder = new SpannableStringBuilder("→");
            spannableStringBuilder.setSpan(this.U2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) X0.e);
        } else {
            spannableStringBuilder = null;
        }
        h0 h0Var2 = this.R2;
        if (h0Var2.isLaidOut() && this.R2.isAttachedToWindow()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (spannableStringBuilder != null) {
            h0Var2.getValueTextView().setText(spannableStringBuilder);
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (h0Var2.Q != f || (h0Var2.R == null && h0Var2.P != f)) {
            h0Var2.Q = f;
            ValueAnimator valueAnimator = h0Var2.R;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                h0Var2.R.cancel();
                h0Var2.R = null;
            }
            if (!z2) {
                h0Var2.P = f;
                h0Var2.requestLayout();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(h0Var2.P, f);
                h0Var2.R = ofFloat;
                ofFloat.addUpdateListener(new f0(h0Var2, (byte) 0));
                h0Var2.R.addListener(new g0(h0Var2, (byte) 0));
                h0Var2.R.setDuration(240L);
                h0Var2.R.setInterpolator(i63.h);
                h0Var2.R.start();
            }
        }
        this.R2.setChecked(z);
    }

    public final void p1(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        long max;
        boolean z2 = this.F2;
        int i3 = 0;
        w61 w61Var = this.A2;
        if (z2) {
            w61Var.setText(fj6.M0(2131747363, null));
            w61Var.setOnClickListener(new b(this, (byte) 0));
        } else {
            z0 z0Var = this.s2;
            if (z0Var != null) {
                i = z0Var.getSelectedTab();
            } else {
                i = 0;
            }
            if (i == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                w61Var.setText(fj6.M0(2131754012, null));
                w61Var.setOnClickListener(new b(this, (byte) 1));
            } else if (this.e2 == null && this.d2 == null) {
                w61Var.setText(fj6.M0(2131747363, null));
                w61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                w61Var.setText(fj6.M0(2131754999, null));
                w61Var.setOnClickListener(new b(this, (byte) 2));
            }
        }
        boolean z3 = this.W2;
        s9f s9fVar = this.K2;
        if (s9fVar != null) {
            nm.r(s9fVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            if (z3) {
                max = 150;
            } else {
                max = Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            }
            s9f s9fVar2 = new s9f(this, z3, (byte) 1);
            this.K2 = s9fVar2;
            if (max <= 0) {
                s9fVar2.run();
            } else {
                nm.i3(s9fVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        w61 w61Var2 = this.z2;
        float f3 = 0.0f;
        LinearLayout linearLayout = this.y2;
        if (z) {
            w61Var2.setVisibility(0);
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = w61Var2.animate();
            if (this.G2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            i63 i63Var = i63.h;
            alpha.setInterpolator(i63Var).setDuration(320L).withEndAction(new a(this, (byte) 1)).start();
            ViewPropertyAnimator animate2 = linearLayout.animate();
            if (!this.G2) {
                f3 = 1.0f;
            }
            animate2.alpha(f3).setInterpolator(i63Var).setDuration(320L).withEndAction(new a(this, (byte) 2)).start();
            return;
        }
        if (z4) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        w61Var2.setVisibility(i2);
        if (this.G2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        w61Var2.setAlpha(f);
        if (this.G2) {
            i3 = 8;
        }
        linearLayout.setVisibility(i3);
        if (!this.G2) {
            f3 = 1.0f;
        }
        linearLayout.setAlpha(f3);
    }

    public final void q1() {
        float f;
        String str = this.E2;
        qx3 qx3Var = this.w2;
        boolean equals = TextUtils.equals(str, qx3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = qx3Var.d.animate();
        this.D2 = z;
        if (!equals) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        nu8.t(animate, f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        srb selectedTone = z0Var.getSelectedTone();
        z0Var.c.removeAllViews();
        if (e1()) {
            z0Var.b(new TLObject(), new g(this, (byte) 0));
        }
        z0Var.b(null, new g(this, (byte) 0));
        ArrayList arrayList = this.q2.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z0Var.b((srb) obj, new g(this, (byte) 0));
        }
        if (selectedTone != z0Var.getSelectedTone()) {
            z0Var.d(null, true);
        }
    }

    @Override
    public final void show() {
        int i;
        int i2;
        String str;
        z0 z0Var;
        super.show();
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        if (!this.g2 && (this.i2 != null || this.h2 != null)) {
            i = 0;
        } else {
            i = 8;
        }
        w61 w61Var = this.B2;
        w61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131745163, null));
        if (this.g2) {
            i2 = 2131231158;
        } else {
            i2 = 2131232725;
        }
        to2 to2Var = new to2(i2, 0);
        to2Var.s = nm.M(1.0f);
        spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
        w61Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            nd b = od.b(this.a, this.f2);
            if (b != null) {
                int i3 = b.f;
                z0 z0Var2 = this.s2;
                if (i3 == 1) {
                    srb a = od.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i3 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    srb a2 = od.a(this.a, b.d);
                    this.o2 = a2;
                    if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                        str2 = this.o2.title;
                    }
                    this.n2 = str2;
                    z0Var2.c(0, false);
                } else if (i3 == 2) {
                    z0Var2.c(2, false);
                }
            }
        }
        this.P2.O(false);
        h1();
        p1(true);
    }
}
