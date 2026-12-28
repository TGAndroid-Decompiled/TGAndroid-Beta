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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.Switch;
public final class a1 extends d01 implements uv7 {
    public final v61 A2;
    public final v61 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public a6f K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public pa9 O2;
    public o4f P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public ylc S1;
    public hx1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public ylc V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final xvd[] X2;
    public ylc Y1;
    public final yvd[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public ylc b2;
    public CharSequence c2;
    public d8f d2;
    public d8f e2;
    public long f2;
    public boolean g2;
    public a8f h2;
    public mx1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public lpb o2;
    public boolean p2;
    public final rd q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final px3 w2;
    public ym5 x2;
    public final LinearLayout y2;
    public final v61 z2;

    public a1(Context context, wie wieVar) {
        super(context, null, true, true, 2, wieVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        this.X2 = new xvd[3];
        this.Y2 = new yvd[3];
        rd U1 = gj7.w1(this.a).U1();
        this.q2 = U1;
        U1.b();
        U1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        int i = aje.A6;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.SRC_ATOP);
        wu9 d0 = aje.d0(aje.q1(0.1f, aje.u0(i, this.K0)), 1, -1);
        yje K = cke.K(0.1f, i);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, K, wieVar);
        this.n1.addView(imageView, nqh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        cxh.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(this.a, 0, wieVar, context, false);
        this.s2 = z0Var;
        z0Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        int M = nm.M(28.0f);
        int i2 = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i2, wieVar));
        yje M2 = cke.M(i2);
        z0Var.setBackground(Z);
        cke.j(z0Var, Z, M2, null, wieVar);
        z0Var.setRoundRadius(28);
        z0Var.a(2131232507, ki6.M0(2131754959, null), new g(this, (byte) 3));
        z0Var.a(2131231890, ki6.M0(2131754960, null), new g(this, (byte) 3));
        z0Var.a(2131231877, ki6.M0(2131754961, null), new g(this, (byte) 3));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, nqh.d(-1, -1.0f, 119, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        px3 px3Var = new px3(context, ki6.M0(2131754011, null), true, false, gj7.w1(this.a).r4.i0.f(), wieVar);
        this.w2 = px3Var;
        ox3 ox3Var = px3Var.d;
        ox3Var.setImeOptions(6);
        ox3Var.setMaxLines(5);
        ShapeDrawable Z2 = aje.Z(nm.M(20.0f), aje.u0(i2, wieVar));
        yje M3 = cke.M(i2);
        px3Var.setBackground(Z2);
        cke.j(px3Var, Z2, M3, null, wieVar);
        ox3Var.addTextChangedListener(new u(this, (byte) 0));
        frameLayout2.addView(px3Var, nqh.c(-2.0f, -1));
        frameLayout2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        ox3Var.setPadding(nm.M(11.0f), nm.M(15.0f), nm.M(53.0f), nm.M(15.0f));
        z0 z0Var2 = new z0(this.a, 0, wieVar, context, true);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, wieVar, context, (byte) 0);
        r1();
        z0Var2.c(-1, true);
        String D0 = yye.D0();
        this.m2 = D0;
        if (D0 == null) {
            this.m2 = i0f.j();
        }
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = aje.U6;
        p0(aje.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, aje.u0(i3, this.K0)), aje.u0(i3, this.K0), aje.u0(i3, this.K0)}));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        this.A2 = v61Var;
        v61Var.setScaleLoading(true);
        linearLayout.addView(v61Var, nqh.p(-1, 48, 1.0f, 119));
        v61 h = emb.h(24, wieVar, context, true);
        this.B2 = h;
        h.setOnClickListener(new b(this, (byte) 10));
        h.setOnLongClickListener(new r(this, wieVar, context, (byte) 0));
        linearLayout.addView(h, nqh.t(48, 48, 5, 10, 0, 0, 0));
        v61 h2 = emb.h(24, wieVar, context, true);
        this.z2 = h2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        h2.setText(spannableStringBuilder);
        h2.setOnClickListener(new s(this, wieVar, (byte) 0));
        FrameLayout.LayoutParams e = nqh.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(h2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = nqh.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        p1(false);
        kf9 kf9Var = this.m1;
        int i10 = this.v0;
        kf9Var.setPadding(i10, 0, i10, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 0));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(h63.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, (byte) 0));
        this.P2.O(false);
        nm.h3(new a(this, (byte) 0));
        yv7.f(this.a).b(this, yv7.f4);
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
                        hhc hhcVar = pageblocklist.items.get(i);
                        if (hhcVar instanceof khc) {
                            Z0(((khc) hhcVar).text, sb);
                        } else if (hhcVar instanceof ihc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((ihc) hhcVar).blocks;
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
                        mhc mhcVar = pageblockorderedlist.items.get(i3);
                        if (mhcVar instanceof ohc) {
                            Z0(((ohc) mhcVar).text, sb);
                        } else if (mhcVar instanceof nhc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((nhc) mhcVar).blocks;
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
            ghc ghcVar = pageBlock.caption;
            if (ghcVar != null) {
                Z0(ghcVar.text, sb);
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
                        spannableStringBuilder.append((CharSequence) ju9.r(richText, null, true));
                        return;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    for (int i = 0; i < pageblocklist.items.size(); i++) {
                        if (i > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        hhc hhcVar = pageblocklist.items.get(i);
                        if (hhcVar instanceof khc) {
                            spannableStringBuilder.append((CharSequence) ju9.r(((khc) hhcVar).text, null, true));
                        } else if (hhcVar instanceof ihc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((ihc) hhcVar).blocks;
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
                        mhc mhcVar = pageblockorderedlist.items.get(i3);
                        if (mhcVar instanceof ohc) {
                            spannableStringBuilder.append((CharSequence) ju9.r(((ohc) mhcVar).text, null, true));
                        } else if (mhcVar instanceof nhc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((nhc) mhcVar).blocks;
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
            ghc ghcVar = pageBlock.caption;
            if (ghcVar != null) {
                spannableStringBuilder.append((CharSequence) ju9.r(ghcVar.text, null, true));
                return;
            }
            return;
        }
        spannableStringBuilder.append((CharSequence) ju9.r(pageBlock.text, pageBlock, true));
    }

    public static void n1(u41 u41Var, int i) {
        int i2;
        String a0;
        if (u41Var.X() == null) {
            return;
        }
        ss ssVar = gj7.w1(i).r4;
        boolean p = b6f.h(i).p();
        if (!p) {
            i2 = 2131624228;
        } else {
            i2 = 2131624012;
        }
        String M0 = ki6.M0(2131754973, null);
        if (!p) {
            a0 = ki6.a0(null, null, 2131754974, Integer.valueOf(ssVar.j0.f()), Integer.valueOf(ssVar.k0.f()));
        } else {
            a0 = ki6.a0(null, null, 2131754975, Integer.valueOf(ssVar.k0.f()));
        }
        u41Var.I(i2, M0, nm.S2(a0, -1, 0, new h(u41Var, (byte) 0), null)).j();
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new d(this, (byte) 0), this.K0);
        this.P2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.N2 == null) {
            this.N2 = ki6.M0(2131755003, null);
            pa9 pa9Var = new pa9(2131624011, nm.M(24.0f), nm.M(24.0f));
            this.O2 = pa9Var;
            pa9Var.F(true);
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

    public final void U0(g16 g16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = aje.y8;
        int i2 = aje.z8;
        a8 a8Var = new a8(1, this.K0, getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(aje.u0(i, this.K0), aje.u0(i2, this.K0));
        a8Var.setSelectorColor(aje.q1(0.12f, aje.u0(i, this.K0)));
        a8Var.setOnClickListener(new o(g16Var, z, runnable, (byte) 0));
        linearLayout.addView(a8Var, nqh.o(-1, -2));
    }

    public final xvd V0(int i) {
        String str;
        r1c r1cVar;
        ?? tLMethod = new TLMethod();
        if (i == 0) {
            tLMethod.translate_to_lang = i0f.F(this.m2);
            lpb lpbVar = this.o2;
            if (lpbVar != null) {
                r1cVar = ozh.b(lpbVar);
            } else {
                ?? tLObject = new TLObject();
                tLObject.tone = null;
                r1cVar = tLObject;
            }
            tLMethod.tone = r1cVar;
            tLMethod.emojify = this.p2;
            return tLMethod;
        } else if (i == 1) {
            lpb selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                ?? tLObject2 = new TLObject();
                if (TextUtils.isEmpty(this.E2)) {
                    str = "";
                } else {
                    str = this.E2;
                }
                tLObject2.custom_prompt = str;
                tLMethod.tone = tLObject2;
            } else if (selectedTone instanceof npb) {
                ?? tLObject3 = new TLObject();
                npb npbVar = (npb) selectedTone;
                tLObject3.id = npbVar.id;
                tLObject3.access_hash = npbVar.access_hash;
                tLMethod.tone = tLObject3;
            } else if (selectedTone instanceof opb) {
                ?? tLObject4 = new TLObject();
                tLObject4.tone = ((opb) selectedTone).tone;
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
        hua titleTextView = this.n1.getTitleTextView();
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
        xvd V0 = V0(selectedTab);
        boolean z = V0.proofread;
        if (!z && V0.translate_to_lang == null && V0.tone == null) {
            return null;
        }
        r1c r1cVar = V0.tone;
        if (r1cVar instanceof u1c) {
            return null;
        }
        ?? obj = new Object();
        obj.f = selectedTab;
        obj.a = z;
        obj.b = V0.emojify;
        obj.c = V0.translate_to_lang;
        obj.d = r1cVar;
        if (selectedTab == 0) {
            String B0 = yye.B0(yye.G0(this.m2, null, null));
            if (this.n2 != null) {
                B0 = ss6.q(this.n2, " ", B0, new StringBuilder());
            }
            obj.e = B0;
        } else if (selectedTab == 1) {
            lpb selectedTone = this.t2.getSelectedTone();
            if (!(selectedTone instanceof t0) && selectedTone != null && !TextUtils.isEmpty(selectedTone.title)) {
                M0 = selectedTone.title;
            } else {
                M0 = ki6.M0(2131754960, null);
            }
            obj.e = M0;
        } else {
            obj.e = ki6.M0(2131754961, null);
        }
        if (obj.b) {
            obj.e = h50.k(new StringBuilder(), obj.e, " + Emoji");
        }
        return obj;
    }

    public final ylc b1() {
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
                ylc ylcVar = this.Y1;
                if (ylcVar == null) {
                    return this.S1;
                }
                return ylcVar;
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
            ylc b1 = b1();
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
        if (i == yv7.f4) {
            r1();
        }
    }

    @Override
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.f4);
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
                kf9 kf9Var = this.m1;
                if (i < kf9Var.getChildCount()) {
                    view = kf9Var.getChildAt(i);
                    d3f G = this.P2.G(RecyclerView.U(view) - 1);
                    if (G != null && G.c == this.t2) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            ym5 ym5Var = this.x2;
            if (view != null) {
                ym5Var.setVisibility(0);
                view.getLocationInWindow(this.L2);
                ((View) this.x2.getParent()).getLocationInWindow(this.M2);
                float scaleY = (view.getScaleY() * view.getHeight()) + (iArr[1] - iArr2[1]);
                if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                    this.x2.setTranslationY(scaleY);
                }
            } else if (!z) {
                ym5Var.setVisibility(4);
            } else {
                ym5Var.setVisibility(4);
                this.x2.f(true);
            }
        }
    }

    public final d3f g1(int i, ylc ylcVar, boolean z) {
        if (ylcVar == null) {
            ylcVar = this.S1;
        }
        int i2 = wr9.b;
        d3f M = d3f.M(wr9.class);
        M.H = ylcVar;
        M.d = i;
        M.e = z;
        return M;
    }

    public final void h1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        r1c r1cVar;
        o1();
        boolean e1 = e1();
        a01 a01Var = this.n1;
        z0 z0Var = this.s2;
        if (e1) {
            String str = "";
            int selectedTab = z0Var.getSelectedTab();
            ?? tLMethod = new TLMethod();
            ylc ylcVar = this.S1;
            e7c e7cVar = new e7c();
            if (ylcVar != null) {
                e7cVar.rtl = ylcVar.rtl;
                e7cVar.blocks = new ArrayList<>(ylcVar.blocks.size());
                for (int i = 0; i < ylcVar.blocks.size(); i++) {
                    e7cVar.blocks.add(vfa.x0(ylcVar.blocks.get(i)));
                }
                ArrayList<TLRPC.Photo> arrayList = ylcVar.photos;
                if (arrayList != null && !arrayList.isEmpty()) {
                    e7cVar.flags |= 4;
                    ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.Photo photo = arrayList2.get(i2);
                        i2++;
                        TLRPC.Photo photo2 = photo;
                        f6c f6cVar = new f6c((byte) 0);
                        f6cVar.id = photo2.id;
                        f6cVar.access_hash = photo2.access_hash;
                        byte[] bArr = photo2.file_reference;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        f6cVar.file_reference = bArr;
                        e7cVar.photos.add(f6cVar);
                    }
                }
                ArrayList<TLRPC.Document> arrayList3 = ylcVar.documents;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    e7cVar.flags |= 8;
                    ArrayList<TLRPC.Document> arrayList4 = ylcVar.documents;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList4.get(i3);
                        i3++;
                        TLRPC.Document document2 = document;
                        i3c i3cVar = new i3c((byte) 0);
                        i3cVar.id = document2.id;
                        i3cVar.access_hash = document2.access_hash;
                        byte[] bArr2 = document2.file_reference;
                        if (bArr2 == null) {
                            bArr2 = new byte[0];
                        }
                        i3cVar.file_reference = bArr2;
                        e7cVar.documents.add(i3cVar);
                    }
                }
            }
            tLMethod.text = e7cVar;
            if (selectedTab == 0) {
                tLMethod.translate_to_lang = i0f.F(this.m2);
                lpb lpbVar = this.o2;
                if (lpbVar != null) {
                    r1cVar = ozh.b(lpbVar);
                } else {
                    ?? tLObject = new TLObject();
                    tLObject.tone = null;
                    r1cVar = tLObject;
                }
                tLMethod.tone = r1cVar;
                tLMethod.emojify = this.p2;
            } else if (selectedTab == 1) {
                lpb selectedTone = this.t2.getSelectedTone();
                if (selectedTone instanceof t0) {
                    ?? tLObject2 = new TLObject();
                    if (!TextUtils.isEmpty(this.E2)) {
                        str = this.E2;
                    }
                    tLObject2.custom_prompt = str;
                    tLMethod.tone = tLObject2;
                } else if (selectedTone instanceof npb) {
                    ?? tLObject3 = new TLObject();
                    npb npbVar = (npb) selectedTone;
                    tLObject3.id = npbVar.id;
                    tLObject3.access_hash = npbVar.access_hash;
                    tLMethod.tone = tLObject3;
                } else if (selectedTone instanceof opb) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.tone = ((opb) selectedTone).tone;
                    tLMethod.tone = tLObject4;
                }
                tLMethod.emojify = this.p2;
            } else if (selectedTab == 2) {
                tLMethod.proofread = true;
            }
            yvd yvdVar = this.Y2[selectedTab];
            if (yvdVar == null || yvdVar.proofread != tLMethod.proofread || yvdVar.emojify != tLMethod.emojify || !ozh.a(yvdVar.tone, tLMethod.tone) || !TextUtils.equals(yvdVar.translate_to_lang, tLMethod.translate_to_lang)) {
                if (tLMethod.emojify || tLMethod.proofread || tLMethod.tone != null || tLMethod.translate_to_lang != null) {
                    this.W2 = true;
                    this.F2 = false;
                    p1(true);
                    hua titleTextView = a01Var.getTitleTextView();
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
        tL_textWithEntities.entities = sy6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 != null) {
            str2 = charSequence5.toString();
        }
        tL_textWithEntities.text = str2;
        int selectedTab2 = z0Var.getSelectedTab();
        xvd V0 = V0(selectedTab2);
        V0.text = tL_textWithEntities;
        xvd xvdVar = this.X2[selectedTab2];
        if (xvdVar == null || xvdVar.proofread != V0.proofread || xvdVar.emojify != V0.emojify || !ozh.a(xvdVar.tone, V0.tone) || !TextUtils.equals(xvdVar.translate_to_lang, V0.translate_to_lang)) {
            if (!V0.emojify && !V0.proofread && V0.tone == null && V0.translate_to_lang == null) {
                return;
            }
            this.W2 = true;
            this.F2 = false;
            p1(true);
            hua titleTextView2 = a01Var.getTitleTextView();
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
            int b = trh.b(new StaticLayout(charSequence, textPaint, (M - i4) - i4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < b; i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                int M2 = nm.M((int) (Math.random() * 50.0d));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) ki6.M0(2131748418, null));
                th6 th6Var = new th6(null, M2, 0, null);
                th6Var.f = nm.M(6.0f);
                th6Var.h = 0.5f;
                th6Var.n = true;
                spannableStringBuilder.setSpan(th6Var, length, spannableStringBuilder.length(), 33);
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
            ylc b1 = b1();
            if (b1 != null) {
                this.i2.a(b1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
            }
        } else if (this.h2 != null && c1() != null) {
            this.h2.a(c1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        }
    }

    public final void j1(long j, boolean z, a8f a8fVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = a8fVar;
        if (this.R2 != null) {
            return;
        }
        ?? xfeVar = new xfe(21, this.K0, getContext(), false);
        this.R2 = xfeVar;
        Switch checkBox = xfeVar.getCheckBox();
        int i = aje.G6;
        int i2 = aje.xi;
        int i3 = aje.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(aje.d0(aje.u0(aje.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void k1(ylc ylcVar) {
        this.S1 = ylcVar;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ylcVar.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            Y0(ylcVar.blocks.get(i), sb);
        }
        eqh.b(sb.toString(), new c(this, (byte) 0), new ob3((byte) 1), false);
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
            Class[] clsArr = {the.class, cm2.class, zxa.class, k3f.class, j3f.class, g3f.class, h3f.class, gt4.class, f3f.class, e3f.class, nn.class};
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
        eqh.b(charSequence.toString(), new c(this, (byte) 1), new ob3((byte) 2), false);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                p0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void m1(lpb lpbVar) {
        String str;
        this.o2 = lpbVar;
        if (lpbVar != null && !TextUtils.isEmpty(lpbVar.title)) {
            str = lpbVar.title;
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
        if (b != null && X0 != null && (b.f != X0.f || b.a != X0.a || b.b != X0.b || !TextUtils.equals(b.c, X0.c) || !ozh.a(od.d(b.d), od.d(X0.d)) || !TextUtils.equals(b.e, X0.e))) {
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
                h0Var2.R.setInterpolator(h63.h);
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
        v61 v61Var = this.A2;
        if (z2) {
            v61Var.setText(ki6.M0(2131747396, null));
            v61Var.setOnClickListener(new b(this, (byte) 0));
        } else {
            z0 z0Var = this.s2;
            if (z0Var != null) {
                i = z0Var.getSelectedTab();
            } else {
                i = 0;
            }
            if (i == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                v61Var.setText(ki6.M0(2131754012, null));
                v61Var.setOnClickListener(new b(this, (byte) 1));
            } else if (this.e2 == null && this.d2 == null) {
                v61Var.setText(ki6.M0(2131747396, null));
                v61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                v61Var.setText(ki6.M0(2131754999, null));
                v61Var.setOnClickListener(new b(this, (byte) 2));
            }
        }
        boolean z3 = this.W2;
        a6f a6fVar = this.K2;
        if (a6fVar != null) {
            nm.r(a6fVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            if (z3) {
                max = 150;
            } else {
                max = Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            }
            a6f a6fVar2 = new a6f(this, z3, (byte) 1);
            this.K2 = a6fVar2;
            if (max <= 0) {
                a6fVar2.run();
            } else {
                nm.i3(a6fVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        v61 v61Var2 = this.z2;
        float f3 = 0.0f;
        LinearLayout linearLayout = this.y2;
        if (z) {
            v61Var2.setVisibility(0);
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = v61Var2.animate();
            if (this.G2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            h63 h63Var = h63.h;
            alpha.setInterpolator(h63Var).setDuration(320L).withEndAction(new a(this, (byte) 1)).start();
            ViewPropertyAnimator animate2 = linearLayout.animate();
            if (!this.G2) {
                f3 = 1.0f;
            }
            animate2.alpha(f3).setInterpolator(h63Var).setDuration(320L).withEndAction(new a(this, (byte) 2)).start();
            return;
        }
        if (z4) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        v61Var2.setVisibility(i2);
        if (this.G2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        v61Var2.setAlpha(f);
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
        px3 px3Var = this.w2;
        boolean equals = TextUtils.equals(str, px3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = px3Var.d.animate();
        this.D2 = z;
        if (!equals) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        vs8.t(animate, f, 320L);
        this.P2.O(true);
    }

    public final void r1() {
        z0 z0Var = this.t2;
        lpb selectedTone = z0Var.getSelectedTone();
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
            z0Var.b((lpb) obj, new g(this, (byte) 0));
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
        v61 v61Var = this.B2;
        v61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131745196, null));
        if (this.g2) {
            i2 = 2131231158;
        } else {
            i2 = 2131232725;
        }
        so2 so2Var = new so2(i2, 0);
        so2Var.s = nm.M(1.0f);
        spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
        v61Var.setText(spannableStringBuilder);
        if (!this.T2 && d1()) {
            this.T2 = true;
            nd b = od.b(this.a, this.f2);
            if (b != null) {
                int i3 = b.f;
                z0 z0Var2 = this.s2;
                if (i3 == 1) {
                    lpb a = od.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i3 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    lpb a2 = od.a(this.a, b.d);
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
