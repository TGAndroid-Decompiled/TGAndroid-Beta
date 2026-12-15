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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.Switch;
public final class b1 extends wz0 implements ov7 {
    public boolean A2;
    public String B2;
    public boolean C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public long G2;
    public elc H2;
    public final int[] I2;
    public final int[] J2;
    public String K2;
    public eb9 L2;
    public tjc M2;
    public boolean N2;
    public CharSequence O1;
    public i0 O2;
    public TL_iv.RichMessage P1;
    public nx1 P2;
    public boolean Q1;
    public boolean Q2;
    public CharSequence R1;
    public j0 R2;
    public TL_iv.RichMessage S1;
    public int S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public final TLRPC.TL_messages_composeMessageWithAI[] U2;
    public TL_iv.RichMessage V1;
    public final TLRPC.TL_messages_composeRichMessageWithAI[] V2;
    public boolean W1;
    public int W2;
    public CharSequence X1;
    public TL_iv.RichMessage Y1;
    public CharSequence Z1;
    public zmc a2;
    public zmc b2;
    public long c2;
    public boolean d2;
    public wmc e2;
    public sx1 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public String i2;
    public String j2;
    public String k2;
    public TL_aicompose.AiComposeTone l2;
    public boolean m2;
    public final uc n2;
    public final FrameLayout o2;
    public final a1 p2;
    public final a1 q2;
    public final ImageView r2;
    public final FrameLayout s2;
    public final ax3 t2;
    public vm5 u2;
    public final LinearLayout v2;
    public final o61 w2;
    public final o61 x2;
    public final o61 y2;
    public final FrameLayout z2;

    public b1(Context context, ayb aybVar) {
        super(context, null, true, true, 2, aybVar);
        this.g2 = new boolean[1];
        this.h2 = new boolean[1];
        this.I2 = new int[2];
        this.J2 = new int[2];
        this.N2 = true;
        this.S2 = -1;
        this.U2 = new TLRPC.TL_messages_composeMessageWithAI[3];
        this.V2 = new TLRPC.TL_messages_composeRichMessageWithAI[3];
        uc Q1 = mj7.s1(this.a).Q1();
        this.n2 = Q1;
        Q1.b();
        Q1.d = true;
        ImageView imageView = new ImageView(context);
        this.r2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        int i = eyb.A6;
        gzb.s(imageView, i, aybVar, PorterDuff.Mode.SRC_ATOP);
        xv9 c0 = eyb.c0(eyb.p1(0.1f, eyb.u0(i, this.H0)), 1, -1);
        czb K = gzb.K(0.1f, i);
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, K, aybVar);
        this.k1.addView(imageView, j3f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        t9f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o2 = frameLayout;
        a1 a1Var = new a1(context, this.a, 0, false, aybVar);
        this.p2 = a1Var;
        a1Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(28.0f);
        int i2 = eyb.X5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i2, aybVar));
        czb M2 = gzb.M(i2);
        a1Var.setBackground(Y);
        gzb.j(a1Var, Y, M2, null, aybVar);
        a1Var.setRoundRadius(28);
        a1Var.a(2131232502, ii6.M0(2131754959, null), new h(this, (byte) 3));
        a1Var.a(2131231885, ii6.M0(2131754960, null), new h(this, (byte) 3));
        a1Var.a(2131231872, ii6.M0(2131754961, null), new h(this, (byte) 3));
        a1Var.c(1, true);
        frameLayout.addView(a1Var, j3f.d(-1, -1.0f, 119, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s2 = frameLayout2;
        ax3 ax3Var = new ax3(context, ii6.M0(2131754043, null), true, false, mj7.s1(this.a).n4.e0.f(), aybVar);
        this.t2 = ax3Var;
        zw3 zw3Var = ax3Var.d;
        zw3Var.setImeOptions(6);
        zw3Var.setMaxLines(5);
        ShapeDrawable Y2 = eyb.Y(bm.M(20.0f), eyb.u0(i2, aybVar));
        czb M3 = gzb.M(i2);
        ax3Var.setBackground(Y2);
        gzb.j(ax3Var, Y2, M3, null, aybVar);
        zw3Var.addTextChangedListener(new v(this));
        frameLayout2.addView(ax3Var, j3f.c(-2.0f, -1));
        frameLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        zw3Var.setPadding(bm.M(11.0f), bm.M(15.0f), bm.M(53.0f), bm.M(15.0f));
        a1 a1Var2 = new a1(context, this.a, 0, true, aybVar);
        this.q2 = a1Var2;
        a1Var2.setDivider(true);
        a1Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        a1Var2.setRoundRadius(12);
        a1Var2.w = new r(this, aybVar, context, (byte) 0);
        q1();
        a1Var2.c(-1, true);
        String C0 = zdc.C0();
        this.j2 = C0;
        if (C0 == null) {
            this.j2 = jfc.j();
        }
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.q1 = 0.35f;
        int i3 = eyb.U6;
        o0(eyb.u0(i3, this.H0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.v2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, eyb.u0(i3, this.H0)), eyb.u0(i3, this.H0), eyb.u0(i3, this.H0)}));
        o61 o61Var = new o61(aybVar, context, true);
        o61Var.setRoundRadius(24);
        this.x2 = o61Var;
        o61Var.setScaleLoading(true);
        linearLayout.addView(o61Var, j3f.p(-1, 48, 1.0f, 119));
        o61 i4 = l4c.i(24, aybVar, context, true);
        this.y2 = i4;
        i4.setOnClickListener(new b(this, (byte) 10));
        i4.setOnLongClickListener(new s(this, aybVar, context, (byte) 0));
        linearLayout.addView(i4, j3f.t(48, 48, 5, 10, 0, 0, 0));
        o61 i5 = l4c.i(24, aybVar, context, true);
        this.w2 = i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new t0(), length, spannableStringBuilder.length(), 33);
        i5.setText(spannableStringBuilder);
        i5.setOnClickListener(new t(this, aybVar, (byte) 0));
        FrameLayout.LayoutParams e = j3f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = j3f.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(i5, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.z2 = frameLayout3;
        FrameLayout.LayoutParams d2 = j3f.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i10 = d2.leftMargin;
        int i11 = this.s0;
        d2.leftMargin = i10 + i11;
        d2.rightMargin += i11;
        this.b.addView(frameLayout3, d2);
        o1(false);
        eg9 eg9Var = this.j1;
        int i12 = this.s0;
        eg9Var.setPadding(i12, 0, i12, bm.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 0));
        this.E1 = true;
        x xVar = new x(this);
        xVar.m = false;
        xVar.C = false;
        xVar.o(f73.h);
        xVar.n(300L);
        this.j1.setItemAnimator(xVar);
        this.j1.setOnScrollListener(new y(this, (byte) 0));
        this.M2.O(false);
        bm.f3(new a(this, (byte) 0));
        sv7.f(this.a).b(this, sv7.c4);
    }

    public static void X0(TL_iv.PageBlock pageBlock, StringBuilder sb) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
            if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockCollage)) {
                if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                    if (richText != null) {
                        Y0(richText, sb);
                        return;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    for (int i = 0; i < pageblocklist.items.size(); i++) {
                        if (i > 0) {
                            sb.append("\n");
                        }
                        TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                        if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                            Y0(((TL_iv.TL_pageListItemText) pageListItem).text, sb);
                        } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (i2 > 0) {
                                    sb.append("\n");
                                }
                                X0(arrayList.get(i2), sb);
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
                        TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i3);
                        if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                            Y0(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, sb);
                        } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (i4 > 0) {
                                    sb.append("\n");
                                }
                                X0(arrayList2.get(i4), sb);
                            }
                        }
                    }
                    return;
                } else {
                    return;
                }
            }
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                Y0(pageCaption.text, sb);
                return;
            }
            return;
        }
        Y0(pageBlock.text, sb);
    }

    public static void Y0(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
        } else if (richText instanceof TL_iv.textConcat) {
            TL_iv.textConcat textconcat = (TL_iv.textConcat) richText;
            for (int i = 0; i < textconcat.texts.size(); i++) {
                Y0(textconcat.texts.get(i), sb);
            }
        } else if (richText != null) {
            Y0(richText.text, sb);
        }
    }

    public static void Z0(TL_iv.PageBlock pageBlock, SpannableStringBuilder spannableStringBuilder) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
            if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockCollage)) {
                if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                    if (richText != null) {
                        spannableStringBuilder.append((CharSequence) iv9.r(richText, null, true));
                        return;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    for (int i = 0; i < pageblocklist.items.size(); i++) {
                        if (i > 0) {
                            spannableStringBuilder.append("\n");
                        }
                        TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                        if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                            spannableStringBuilder.append((CharSequence) iv9.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
                        } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((TL_iv.TL_pageListItemBlocks) pageListItem).blocks;
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (i2 > 0) {
                                    spannableStringBuilder.append("\n");
                                }
                                Z0(arrayList.get(i2), spannableStringBuilder);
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
                        TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i3);
                        if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                            spannableStringBuilder.append((CharSequence) iv9.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
                        } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem).blocks;
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (i4 > 0) {
                                    spannableStringBuilder.append("\n");
                                }
                                Z0(arrayList2.get(i4), spannableStringBuilder);
                            }
                        }
                    }
                    return;
                } else {
                    return;
                }
            }
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption != null) {
                spannableStringBuilder.append((CharSequence) iv9.r(pageCaption.text, null, true));
                return;
            }
            return;
        }
        spannableStringBuilder.append((CharSequence) iv9.r(pageBlock.text, pageBlock, true));
    }

    public static void m1(m41 m41Var, int i) {
        int i2;
        String a0;
        if (m41Var.X() == null) {
            return;
        }
        gs gsVar = mj7.s1(i).n4;
        boolean p = glc.h(i).p();
        if (!p) {
            i2 = 2131624214;
        } else {
            i2 = 2131624012;
        }
        String M0 = ii6.M0(2131754973, null);
        if (!p) {
            a0 = ii6.a0(null, null, 2131754974, Integer.valueOf(gsVar.f0.f()), Integer.valueOf(gsVar.g0.f()));
        } else {
            a0 = ii6.a0(null, null, 2131754975, Integer.valueOf(gsVar.g0.f()));
        }
        m41Var.I(i2, M0, bm.Q2(a0, -1, 0, new i(m41Var, (byte) 0), null)).j();
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, true, new c(this, (byte) 0), this.H0);
        this.M2 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        if (this.K2 == null) {
            this.K2 = ii6.M0(2131755003, null);
            eb9 eb9Var = new eb9(2131624011, bm.M(24.0f), bm.M(24.0f));
            this.L2 = eb9Var;
            eb9Var.F(true);
            this.L2.G(1);
        }
        return this.K2;
    }

    @Override
    public final void G0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.r2;
        imageView.setAlpha(f2);
        imageView.setScaleX(bm.U1(0.6f, 1.0f, f2));
        imageView.setScaleY(bm.U1(0.6f, 1.0f, f2));
    }

    public final void T0(t06 t06Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = eyb.y8;
        int i2 = eyb.z8;
        c8 c8Var = new c8(1, this.H0, getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(eyb.u0(i, this.H0), eyb.u0(i2, this.H0));
        c8Var.setSelectorColor(eyb.p1(0.12f, eyb.u0(i, this.H0)));
        c8Var.setOnClickListener(new q(t06Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, j3f.o(-1, -2));
    }

    public final TLRPC.TL_messages_composeMessageWithAI U0(int i) {
        String str;
        TL_aicompose.InputAiComposeTone fromDefault;
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
        if (i == 0) {
            tL_messages_composeMessageWithAI.translate_to_lang = jfc.E(this.j2);
            TL_aicompose.AiComposeTone aiComposeTone = this.l2;
            if (aiComposeTone != null) {
                fromDefault = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
            } else {
                fromDefault = TL_aicompose.InputAiComposeTone.fromDefault(null);
            }
            tL_messages_composeMessageWithAI.tone = fromDefault;
            tL_messages_composeMessageWithAI.emojify = this.m2;
            return tL_messages_composeMessageWithAI;
        } else if (i == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            if (selectedTone instanceof u0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                if (TextUtils.isEmpty(this.B2)) {
                    str = "";
                } else {
                    str = this.B2;
                }
                inputaicomposetonesingleuse.custom_prompt = str;
                tL_messages_composeMessageWithAI.tone = inputaicomposetonesingleuse;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
                TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
                inputaicomposetoneid.id = tL_aiComposeTone.id;
                inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                tL_messages_composeMessageWithAI.tone = inputaicomposetoneid;
            } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
                TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
                inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
                tL_messages_composeMessageWithAI.tone = inputaicomposetonedefault;
            }
            tL_messages_composeMessageWithAI.emojify = this.m2;
            return tL_messages_composeMessageWithAI;
        } else {
            if (i == 2) {
                tL_messages_composeMessageWithAI.proofread = true;
            }
            return tL_messages_composeMessageWithAI;
        }
    }

    public final void V0() {
        if (this.S2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.S2, true);
            this.S2 = -1;
        }
        this.T2 = false;
        wva titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final pc W0() {
        String M0;
        a1 a1Var = this.p2;
        if (a1Var == null) {
            return null;
        }
        int selectedTab = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeMessageWithAI U0 = U0(selectedTab);
        boolean z = U0.proofread;
        if (!z && U0.translate_to_lang == null && U0.tone == null) {
            return null;
        }
        TL_aicompose.InputAiComposeTone inputAiComposeTone = U0.tone;
        if (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse) {
            return null;
        }
        ?? obj = new Object();
        obj.f = selectedTab;
        obj.a = z;
        obj.b = U0.emojify;
        obj.c = U0.translate_to_lang;
        obj.d = inputAiComposeTone;
        if (selectedTab == 0) {
            String A0 = zdc.A0(zdc.F0(this.j2, null, null, false));
            if (this.k2 != null) {
                A0 = e37.o(this.k2, " ", A0, new StringBuilder());
            }
            obj.e = A0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
            if (!(selectedTone instanceof u0) && selectedTone != null && !TextUtils.isEmpty(selectedTone.title)) {
                M0 = selectedTone.title;
            } else {
                M0 = ii6.M0(2131754960, null);
            }
            obj.e = M0;
        } else {
            obj.e = ii6.M0(2131754961, null);
        }
        if (obj.b) {
            obj.e = o40.l(new StringBuilder(), obj.e, " + Emoji");
        }
        return obj;
    }

    public final TL_iv.RichMessage a1() {
        if (!this.T2) {
            int selectedTab = this.p2.getSelectedTab();
            if (selectedTab == 0) {
                if (!this.Q1) {
                    return this.S1;
                }
                return null;
            } else if (selectedTab == 2) {
                if (!this.W1) {
                    return this.Y1;
                }
                return null;
            } else if (this.T1) {
                return null;
            } else {
                TL_iv.RichMessage richMessage = this.V1;
                if (richMessage == null) {
                    return this.P1;
                }
                return richMessage;
            }
        }
        return null;
    }

    @Override
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.N0;
        LinearLayout linearLayout = this.v2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final CharSequence b1() {
        if (d1()) {
            TL_iv.RichMessage a1 = a1();
            if (a1 != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i = 0; i < a1.blocks.size(); i++) {
                    if (i > 0) {
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                    Z0(a1.blocks.get(i), spannableStringBuilder);
                }
                return spannableStringBuilder;
            }
            return null;
        } else if (!this.T2) {
            int selectedTab = this.p2.getSelectedTab();
            if (selectedTab == 0) {
                if (!this.Q1) {
                    return this.R1;
                }
                return null;
            } else if (selectedTab == 2) {
                if (!this.W1) {
                    return this.Z1;
                }
                return null;
            } else if (this.T1) {
                return null;
            } else {
                CharSequence charSequence = this.U1;
                if (charSequence == null) {
                    return this.O1;
                }
                return charSequence;
            }
        } else {
            return null;
        }
    }

    public final boolean c1() {
        if (this.O2 != null && this.e2 != null && !this.d2 && !d1() && this.c2 != 0) {
            return true;
        }
        return false;
    }

    public final boolean d1() {
        if (this.P1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.c4) {
            q1();
        }
    }

    @Override
    public final void dismiss() {
        sv7.f(this.a).n(this, sv7.c4);
        uc ucVar = this.n2;
        if (ucVar != null) {
            ucVar.d = false;
        }
        super.dismiss();
    }

    public final void e1(boolean z) {
        View view;
        int[] iArr;
        int[] iArr2;
        if (this.u2 != null) {
            int i = 0;
            while (true) {
                eg9 eg9Var = this.j1;
                if (i < eg9Var.getChildCount()) {
                    view = eg9Var.getChildAt(i);
                    iic G = this.M2.G(RecyclerView.T(view) - 1);
                    if (G != null && G.c == this.q2) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            vm5 vm5Var = this.u2;
            if (view != null) {
                vm5Var.setVisibility(0);
                view.getLocationInWindow(this.I2);
                ((View) this.u2.getParent()).getLocationInWindow(this.J2);
                float scaleY = (view.getScaleY() * view.getHeight()) + (iArr[1] - iArr2[1]);
                if (Math.abs(this.u2.getTranslationY() - scaleY) > 0.5f) {
                    this.u2.setTranslationY(scaleY);
                }
            } else if (!z) {
                vm5Var.setVisibility(4);
            } else {
                vm5Var.setVisibility(4);
                this.u2.f(true);
            }
        }
    }

    public final iic f1(int i, TL_iv.RichMessage richMessage, boolean z) {
        if (richMessage == null) {
            richMessage = this.P1;
        }
        int i2 = us9.b;
        iic M = iic.M(us9.class);
        M.H = richMessage;
        M.d = i;
        M.e = z;
        return M;
    }

    public final void g1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        String str;
        TL_aicompose.InputAiComposeTone fromDefault;
        n1();
        boolean d1 = d1();
        sz0 sz0Var = this.k1;
        a1 a1Var = this.p2;
        if (d1) {
            String str2 = "";
            int selectedTab = a1Var.getSelectedTab();
            TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
            tL_messages_composeRichMessageWithAI.flags |= 16;
            TL_iv.RichMessage richMessage = this.P1;
            TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
            if (richMessage == null) {
                str = null;
            } else {
                tL_inputRichMessage.rtl = richMessage.rtl;
                tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
                for (int i = 0; i < richMessage.blocks.size(); i++) {
                    tL_inputRichMessage.blocks.add(rga.x0(richMessage.blocks.get(i)));
                }
                ArrayList<TLRPC.Photo> arrayList = richMessage.photos;
                if (arrayList != null && !arrayList.isEmpty()) {
                    tL_inputRichMessage.flags |= 4;
                    ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.Photo photo = arrayList2.get(i2);
                        i2++;
                        TLRPC.Photo photo2 = photo;
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_inputPhoto.id = photo2.id;
                        tL_inputPhoto.access_hash = photo2.access_hash;
                        byte[] bArr = photo2.file_reference;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        tL_inputPhoto.file_reference = bArr;
                        tL_inputRichMessage.photos.add(tL_inputPhoto);
                    }
                }
                str = null;
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    tL_inputRichMessage.flags |= 8;
                    ArrayList<TLRPC.Document> arrayList4 = richMessage.documents;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList4.get(i3);
                        i3++;
                        TLRPC.Document document2 = document;
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_inputDocument.id = document2.id;
                        tL_inputDocument.access_hash = document2.access_hash;
                        byte[] bArr2 = document2.file_reference;
                        if (bArr2 == null) {
                            bArr2 = new byte[0];
                        }
                        tL_inputDocument.file_reference = bArr2;
                        tL_inputRichMessage.documents.add(tL_inputDocument);
                    }
                }
            }
            tL_messages_composeRichMessageWithAI.text = tL_inputRichMessage;
            if (selectedTab == 0) {
                tL_messages_composeRichMessageWithAI.translate_to_lang = jfc.E(this.j2);
                TL_aicompose.AiComposeTone aiComposeTone = this.l2;
                if (aiComposeTone != null) {
                    fromDefault = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                } else {
                    fromDefault = TL_aicompose.InputAiComposeTone.fromDefault(str);
                }
                tL_messages_composeRichMessageWithAI.tone = fromDefault;
                tL_messages_composeRichMessageWithAI.emojify = this.m2;
            } else if (selectedTab == 1) {
                TL_aicompose.AiComposeTone selectedTone = this.q2.getSelectedTone();
                if (selectedTone instanceof u0) {
                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                    if (!TextUtils.isEmpty(this.B2)) {
                        str2 = this.B2;
                    }
                    inputaicomposetonesingleuse.custom_prompt = str2;
                    tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                } else if (selectedTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.inputAiComposeToneID inputaicomposetoneid = new TL_aicompose.inputAiComposeToneID();
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) selectedTone;
                    inputaicomposetoneid.id = tL_aiComposeTone.id;
                    inputaicomposetoneid.access_hash = tL_aiComposeTone.access_hash;
                    tL_messages_composeRichMessageWithAI.tone = inputaicomposetoneid;
                } else if (selectedTone instanceof TL_aicompose.TL_aiComposeToneDefault) {
                    TL_aicompose.inputAiComposeToneDefault inputaicomposetonedefault = new TL_aicompose.inputAiComposeToneDefault();
                    inputaicomposetonedefault.tone = ((TL_aicompose.TL_aiComposeToneDefault) selectedTone).tone;
                    tL_messages_composeRichMessageWithAI.tone = inputaicomposetonedefault;
                }
                tL_messages_composeRichMessageWithAI.emojify = this.m2;
            } else if (selectedTab == 2) {
                tL_messages_composeRichMessageWithAI.proofread = true;
            }
            TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI2 = this.V2[selectedTab];
            if (tL_messages_composeRichMessageWithAI2 == null || tL_messages_composeRichMessageWithAI2.proofread != tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI2.emojify != tL_messages_composeRichMessageWithAI.emojify || !TL_aicompose.InputAiComposeTone.equals(tL_messages_composeRichMessageWithAI2.tone, tL_messages_composeRichMessageWithAI.tone) || !TextUtils.equals(tL_messages_composeRichMessageWithAI2.translate_to_lang, tL_messages_composeRichMessageWithAI.translate_to_lang)) {
                if (tL_messages_composeRichMessageWithAI.emojify || tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI.tone != null || tL_messages_composeRichMessageWithAI.translate_to_lang != null) {
                    this.T2 = true;
                    this.C2 = false;
                    o1(true);
                    wva titleTextView = sz0Var.getTitleTextView();
                    titleTextView.i(this.L2);
                    this.L2.start();
                    if (selectedTab == 0) {
                        this.Q1 = true;
                    } else if (selectedTab == 1) {
                        this.T1 = true;
                    } else if (selectedTab == 2) {
                        this.W1 = true;
                    }
                    this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_composeRichMessageWithAI, new tc((byte) 0), new f(this, titleTextView, selectedTab, tL_messages_composeRichMessageWithAI, (byte) 1));
                    this.M2.O(true);
                    return;
                }
                return;
            }
            return;
        }
        String str3 = "";
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.O1};
        tL_textWithEntities.entities = qy6.d0(this.a).Y(charSequenceArr, true, true);
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 != null) {
            str3 = charSequence5.toString();
        }
        tL_textWithEntities.text = str3;
        int selectedTab2 = a1Var.getSelectedTab();
        TLRPC.TL_messages_composeMessageWithAI U0 = U0(selectedTab2);
        U0.text = tL_textWithEntities;
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = this.U2[selectedTab2];
        if (tL_messages_composeMessageWithAI == null || tL_messages_composeMessageWithAI.proofread != U0.proofread || tL_messages_composeMessageWithAI.emojify != U0.emojify || !TL_aicompose.InputAiComposeTone.equals(tL_messages_composeMessageWithAI.tone, U0.tone) || !TextUtils.equals(tL_messages_composeMessageWithAI.translate_to_lang, U0.translate_to_lang)) {
            if (!U0.emojify && !U0.proofread && U0.tone == null && U0.translate_to_lang == null) {
                return;
            }
            this.T2 = true;
            this.C2 = false;
            o1(true);
            wva titleTextView2 = sz0Var.getTitleTextView();
            titleTextView2.i(this.L2);
            this.L2.start();
            int selectedTab3 = a1Var.getSelectedTab();
            CharSequence charSequence6 = this.O1;
            if (selectedTab3 == 0 && (charSequence4 = this.R1) != null) {
                charSequence6 = charSequence4;
            }
            if (selectedTab3 == 1 && (charSequence3 = this.U1) != null) {
                charSequence6 = charSequence3;
            }
            if (selectedTab3 == 2 && (charSequence2 = this.X1) != null) {
                charSequence = charSequence2;
            } else {
                charSequence = charSequence6;
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(16.0f));
            int M = bm.q.x - bm.M(64.0f);
            int i4 = this.s0;
            int b = o4f.b(new StaticLayout(charSequence, textPaint, (M - i4) - i4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < b; i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                int M2 = bm.M((int) (Math.random() * 50.0d));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) ii6.M0(2131748497, null));
                rh6 rh6Var = new rh6(null, M2, 0, null);
                rh6Var.f = bm.M(6.0f);
                rh6Var.h = 0.5f;
                rh6Var.n = true;
                spannableStringBuilder.setSpan(rh6Var, length, spannableStringBuilder.length(), 33);
            }
            if (selectedTab2 == 0) {
                this.Q1 = true;
                this.R1 = spannableStringBuilder;
            } else if (selectedTab2 == 1) {
                this.T1 = true;
                this.U1 = spannableStringBuilder;
            } else if (selectedTab2 == 2) {
                this.W1 = true;
                this.X1 = spannableStringBuilder;
            }
            this.S2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(U0, new tc((byte) 0), new f(this, titleTextView2, selectedTab2, U0, (byte) 0));
            this.M2.O(true);
        }
    }

    public final void h1(int i, int i2, boolean z) {
        if (this.f2 != null) {
            TL_iv.RichMessage a1 = a1();
            if (a1 != null) {
                this.f2.a(a1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
            }
        } else if (this.e2 != null && b1() != null) {
            this.e2.a(b1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        }
    }

    public final void i1(long j, boolean z, wmc wmcVar) {
        this.c2 = j;
        this.d2 = z;
        this.e2 = wmcVar;
        if (this.O2 != null) {
            return;
        }
        ?? cvbVar = new cvb(21, this.H0, getContext(), false);
        this.O2 = cvbVar;
        Switch checkBox = cvbVar.getCheckBox();
        int i = eyb.G6;
        int i2 = eyb.xi;
        int i3 = eyb.X5;
        checkBox.d(i, i2, i3, i3);
        this.O2.setBackground(eyb.c0(eyb.u0(eyb.d6, this.H0), 2, -1));
        this.O2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void j1(TL_iv.RichMessage richMessage) {
        this.P1 = richMessage;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < richMessage.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            X0(richMessage.blocks.get(i), sb);
        }
        c3f.b(sb.toString(), new d(this, (byte) 0), new e((byte) 0), false);
        q1();
    }

    public final void k1(CharSequence charSequence) {
        String str;
        Object[] spans;
        if (!(charSequence instanceof Spanned)) {
            str = charSequence.toString();
        } else {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {ywb.class, um2.class, pza.class, pic.class, oic.class, lic.class, mic.class, ls4.class, kic.class, jic.class, bn.class};
            for (int i = 0; i < 11; i++) {
                for (Object obj : spanned.getSpans(0, spanned.length(), clsArr[i])) {
                    spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
                }
            }
            str = spannableStringBuilder;
        }
        this.O1 = str;
        c3f.b(charSequence.toString(), new d(this, (byte) 1), new e((byte) 1), false);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = eyb.u0(eyb.U6, this.H0);
            if (u0 != this.W2) {
                this.W2 = u0;
                o0(u0);
                this.v2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void l1(TL_aicompose.AiComposeTone aiComposeTone) {
        String str;
        this.l2 = aiComposeTone;
        if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
            str = aiComposeTone.title;
        } else {
            str = null;
        }
        this.k2 = str;
        V0();
        g1();
        this.M2.O(true);
    }

    public final void n1() {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        float f;
        if (!c1()) {
            return;
        }
        pc b = qc.b(this.a, this.c2);
        pc W0 = W0();
        if (b != null && W0 != null && (b.f != W0.f || b.a != W0.a || b.b != W0.b || !TextUtils.equals(b.c, W0.c) || !TL_aicompose.InputAiComposeTone.equals(qc.d(b.d), qc.d(W0.d)) || !TextUtils.equals(b.e, W0.e))) {
            qc.e(this.a, this.c2, W0);
            nx1 nx1Var = this.P2;
            if (nx1Var != null) {
                nx1Var.run();
            }
            b = W0;
        }
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            W0 = b;
        }
        i0 i0Var = this.O2;
        if (!i0Var.L) {
            i0Var.L = true;
            i0Var.g("Always use in this chat", "", false, false, false);
        }
        if (W0 != null) {
            if (this.R2 == null) {
                this.R2 = new j0();
            }
            spannableStringBuilder = new SpannableStringBuilder("→");
            spannableStringBuilder.setSpan(this.R2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) W0.e);
        } else {
            spannableStringBuilder = null;
        }
        i0 i0Var2 = this.O2;
        if (i0Var2.isLaidOut() && this.O2.isAttachedToWindow()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (spannableStringBuilder != null) {
            i0Var2.getValueTextView().setText(spannableStringBuilder);
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (i0Var2.N != f || (i0Var2.O == null && i0Var2.M != f)) {
            i0Var2.N = f;
            ValueAnimator valueAnimator = i0Var2.O;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                i0Var2.O.cancel();
                i0Var2.O = null;
            }
            if (!z2) {
                i0Var2.M = f;
                i0Var2.requestLayout();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i0Var2.M, f);
                i0Var2.O = ofFloat;
                ofFloat.addUpdateListener(new g0(i0Var2, (byte) 0));
                i0Var2.O.addListener(new h0(i0Var2, (byte) 0));
                i0Var2.O.setDuration(240L);
                i0Var2.O.setInterpolator(f73.h);
                i0Var2.O.start();
            }
        }
        this.O2.setChecked(z);
    }

    public final void o1(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        long max;
        boolean z2 = this.C2;
        int i3 = 0;
        o61 o61Var = this.x2;
        if (z2) {
            o61Var.setText(ii6.M0(2131747473, null));
            o61Var.setOnClickListener(new b(this, (byte) 0));
        } else {
            a1 a1Var = this.p2;
            if (a1Var != null) {
                i = a1Var.getSelectedTab();
            } else {
                i = 0;
            }
            if (i == 1 && (this.q2.getSelectedTone() instanceof u0) && !TextUtils.equals(this.t2.getText().toString(), this.B2)) {
                o61Var.setText(ii6.M0(2131754044, null));
                o61Var.setOnClickListener(new b(this, (byte) 1));
            } else if (this.b2 == null && this.a2 == null) {
                o61Var.setText(ii6.M0(2131747473, null));
                o61Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                o61Var.setText(ii6.M0(2131754999, null));
                o61Var.setOnClickListener(new b(this, (byte) 2));
            }
        }
        boolean z3 = this.T2;
        elc elcVar = this.H2;
        if (elcVar != null) {
            bm.r(elcVar);
            this.H2 = null;
        }
        if (z3 != this.F2) {
            if (z3) {
                max = 150;
            } else {
                max = Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.G2));
            }
            elc elcVar2 = new elc((byte) 1, this, z3);
            this.H2 = elcVar2;
            if (max <= 0) {
                elcVar2.run();
            } else {
                bm.g3(elcVar2, max);
            }
        }
        if (z && this.E2 == this.D2) {
            return;
        }
        boolean z4 = this.D2;
        this.E2 = z4;
        o61 o61Var2 = this.w2;
        float f3 = 0.0f;
        LinearLayout linearLayout = this.v2;
        if (z) {
            o61Var2.setVisibility(0);
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = o61Var2.animate();
            if (this.D2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            f73 f73Var = f73.h;
            alpha.setInterpolator(f73Var).setDuration(320L).withEndAction(new a(this, (byte) 1)).start();
            ViewPropertyAnimator animate2 = linearLayout.animate();
            if (!this.D2) {
                f3 = 1.0f;
            }
            animate2.alpha(f3).setInterpolator(f73Var).setDuration(320L).withEndAction(new a(this, (byte) 2)).start();
            return;
        }
        if (z4) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        o61Var2.setVisibility(i2);
        if (this.D2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        o61Var2.setAlpha(f);
        if (this.D2) {
            i3 = 8;
        }
        linearLayout.setVisibility(i3);
        if (!this.D2) {
            f3 = 1.0f;
        }
        linearLayout.setAlpha(f3);
    }

    public final void p1() {
        float f;
        String str = this.B2;
        ax3 ax3Var = this.t2;
        boolean equals = TextUtils.equals(str, ax3Var.d.getText().toString());
        boolean z = !equals;
        if (this.A2 == z) {
            return;
        }
        ViewPropertyAnimator animate = ax3Var.d.animate();
        this.A2 = z;
        if (!equals) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        dt8.t(animate, f, 320L);
        this.M2.O(true);
    }

    public final void q1() {
        a1 a1Var = this.q2;
        TL_aicompose.AiComposeTone selectedTone = a1Var.getSelectedTone();
        a1Var.c.removeAllViews();
        if (d1()) {
            a1Var.b(new TL_aicompose.AiComposeTone(), new h(this, (byte) 0));
        }
        a1Var.b(null, new h(this, (byte) 0));
        ArrayList arrayList = this.n2.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a1Var.b((TL_aicompose.AiComposeTone) obj, new h(this, (byte) 0));
        }
        if (selectedTone != a1Var.getSelectedTone()) {
            a1Var.d(null, true);
        }
    }

    @Override
    public final void show() {
        int i;
        int i2;
        String str;
        a1 a1Var;
        super.show();
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        if (!this.d2 && (this.f2 != null || this.e2 != null)) {
            i = 0;
        } else {
            i = 8;
        }
        o61 o61Var = this.y2;
        o61Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131745274, null));
        if (this.d2) {
            i2 = 2131231157;
        } else {
            i2 = 2131232720;
        }
        ip2 ip2Var = new ip2(i2, 0);
        ip2Var.s = bm.M(1.0f);
        spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
        o61Var.setText(spannableStringBuilder);
        if (!this.Q2 && c1()) {
            this.Q2 = true;
            pc b = qc.b(this.a, this.c2);
            if (b != null) {
                int i3 = b.f;
                a1 a1Var2 = this.p2;
                if (i3 == 1) {
                    TL_aicompose.AiComposeTone a = qc.a(this.a, b.d);
                    if (a != null && (a1Var = this.q2) != null) {
                        this.m2 = b.b;
                        a1Var2.c(1, false);
                        a1Var.d(a, false);
                    }
                } else if (i3 == 0 && (str = b.c) != null) {
                    this.m2 = b.b;
                    this.j2 = str;
                    TL_aicompose.AiComposeTone a2 = qc.a(this.a, b.d);
                    this.l2 = a2;
                    if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                        str2 = this.l2.title;
                    }
                    this.k2 = str2;
                    a1Var2.c(0, false);
                } else if (i3 == 2) {
                    a1Var2.c(2, false);
                }
            }
        }
        this.M2.O(false);
        g1();
        o1(true);
    }
}
