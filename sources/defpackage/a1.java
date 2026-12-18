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
public final class a1 extends k01 implements r18 {
    public final f71 A2;
    public final f71 B2;
    public final FrameLayout C2;
    public boolean D2;
    public String E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public long J2;
    public ytc K2;
    public final int[] L2;
    public final int[] M2;
    public String N2;
    public bi9 O2;
    public ksc P2;
    public boolean Q2;
    public CharSequence R1;
    public h0 R2;
    public TL_iv.RichMessage S1;
    public iy1 S2;
    public boolean T1;
    public boolean T2;
    public CharSequence U1;
    public i0 U2;
    public TL_iv.RichMessage V1;
    public int V2;
    public boolean W1;
    public boolean W2;
    public CharSequence X1;
    public final TLRPC.TL_messages_composeMessageWithAI[] X2;
    public TL_iv.RichMessage Y1;
    public final TLRPC.TL_messages_composeRichMessageWithAI[] Y2;
    public boolean Z1;
    public int Z2;
    public CharSequence a2;
    public TL_iv.RichMessage b2;
    public CharSequence c2;
    public yvc d2;
    public yvc e2;
    public long f2;
    public boolean g2;
    public vvc h2;
    public ny1 i2;
    public final boolean[] j2;
    public final boolean[] k2;
    public String l2;
    public String m2;
    public String n2;
    public TL_aicompose.AiComposeTone o2;
    public boolean p2;
    public final uc q2;
    public final FrameLayout r2;
    public final z0 s2;
    public final z0 t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public final nz3 w2;
    public pr5 x2;
    public final LinearLayout y2;
    public final f71 z2;

    public a1(Context context, f6c f6cVar) {
        super(context, null, true, true, 2, f6cVar);
        this.j2 = new boolean[1];
        this.k2 = new boolean[1];
        this.L2 = new int[2];
        this.M2 = new int[2];
        this.Q2 = true;
        this.V2 = -1;
        this.X2 = new TLRPC.TL_messages_composeMessageWithAI[3];
        this.Y2 = new TLRPC.TL_messages_composeRichMessageWithAI[3];
        uc Q1 = ep7.s1(this.a).Q1();
        this.q2 = Q1;
        Q1.b();
        Q1.d = true;
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        int i = j6c.A6;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.SRC_ATOP);
        w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.u0(i, this.K0)), 1, -1);
        i7c K = m7c.K(0.1f, i);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, K, f6cVar);
        this.n1.addView(imageView, zdf.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        nkf.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new b(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r2 = frameLayout;
        z0 z0Var = new z0(context, this.a, 0, false, f6cVar);
        this.s2 = z0Var;
        z0Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        int M = cm.M(28.0f);
        int i2 = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        z0Var.setBackground(Y);
        m7c.j(z0Var, Y, M2, null, f6cVar);
        z0Var.setRoundRadius(28);
        z0Var.a(2131232506, on6.M0(2131754959, null), new g(this, (byte) 3));
        z0Var.a(2131231889, on6.M0(2131754960, null), new g(this, (byte) 3));
        z0Var.a(2131231876, on6.M0(2131754961, null), new g(this, (byte) 3));
        z0Var.c(1, true);
        frameLayout.addView(z0Var, zdf.d(-1, -1.0f, 119, 12.0f, 0.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v2 = frameLayout2;
        nz3 nz3Var = new nz3(context, on6.M0(2131754043, null), true, false, ep7.s1(this.a).q4.f0.f(), f6cVar);
        this.w2 = nz3Var;
        mz3 mz3Var = nz3Var.d;
        mz3Var.setImeOptions(6);
        mz3Var.setMaxLines(5);
        ShapeDrawable Y2 = j6c.Y(cm.M(20.0f), j6c.u0(i2, f6cVar));
        i7c M3 = m7c.M(i2);
        nz3Var.setBackground(Y2);
        m7c.j(nz3Var, Y2, M3, null, f6cVar);
        mz3Var.addTextChangedListener(new u(this));
        frameLayout2.addView(nz3Var, zdf.c(-2.0f, -1));
        frameLayout2.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
        mz3Var.setPadding(cm.M(11.0f), cm.M(15.0f), cm.M(53.0f), cm.M(15.0f));
        z0 z0Var2 = new z0(context, this.a, 0, true, f6cVar);
        this.t2 = z0Var2;
        z0Var2.setDivider(true);
        z0Var2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        z0Var2.setRoundRadius(12);
        z0Var2.w = new q(this, f6cVar, context, (byte) 0);
        q1();
        z0Var2.c(-1, true);
        String C0 = rmc.C0();
        this.m2 = C0;
        if (C0 == null) {
            this.m2 = boc.j();
        }
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        this.t1 = 0.35f;
        int i3 = j6c.U6;
        n0(j6c.u0(i3, this.K0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(12.0f));
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, j6c.u0(i3, this.K0)), j6c.u0(i3, this.K0), j6c.u0(i3, this.K0)}));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        this.A2 = f71Var;
        f71Var.setScaleLoading(true);
        linearLayout.addView(f71Var, zdf.p(-1, 48, 1.0f, 119));
        f71 f = cyb.f(24, f6cVar, context, true);
        this.B2 = f;
        f.setOnClickListener(new b(this, (byte) 10));
        f.setOnLongClickListener(new r(this, f6cVar, context, (byte) 0));
        linearLayout.addView(f, zdf.t(48, 48, 5, 10, 0, 0, 0));
        f71 f2 = cyb.f(24, f6cVar, context, true);
        this.z2 = f2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131754988, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "x50");
        spannableStringBuilder.setSpan(new s0(), length, spannableStringBuilder.length(), 33);
        f2.setText(spannableStringBuilder);
        f2.setOnClickListener(new s(this, f6cVar, (byte) 0));
        FrameLayout.LayoutParams e = zdf.e(-1, -2, 80);
        int i4 = e.leftMargin;
        int i5 = this.v0;
        e.leftMargin = i4 + i5;
        e.rightMargin += i5;
        this.b.addView(linearLayout, e);
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 80, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(f2, d);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.C2 = frameLayout3;
        FrameLayout.LayoutParams d2 = zdf.d(-1, 200.0f, 80, 0.0f, 0.0f, 0.0f, 60.0f);
        int i8 = d2.leftMargin;
        int i9 = this.v0;
        d2.leftMargin = i8 + i9;
        d2.rightMargin += i9;
        this.b.addView(frameLayout3, d2);
        o1(false);
        bn9 bn9Var = this.m1;
        int i10 = this.v0;
        bn9Var.setPadding(i10, 0, i10, cm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.y1();
        this.m1.setOnItemClickListener(new t(this, (byte) 0));
        this.H1 = true;
        w wVar = new w(this);
        wVar.m = false;
        wVar.C = false;
        wVar.o(i83.h);
        wVar.n(300L);
        this.m1.setItemAnimator(wVar);
        this.m1.setOnScrollListener(new x(this, (byte) 0));
        this.P2.O(false);
        cm.f3(new a(this, (byte) 0));
        v18.f(this.a).b(this, v18.c4);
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
                        spannableStringBuilder.append((CharSequence) i2a.r(richText, null, true));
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
                            spannableStringBuilder.append((CharSequence) i2a.r(((TL_iv.TL_pageListItemText) pageListItem).text, null, true));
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
                            spannableStringBuilder.append((CharSequence) i2a.r(((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem).text, null, true));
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
                spannableStringBuilder.append((CharSequence) i2a.r(pageCaption.text, null, true));
                return;
            }
            return;
        }
        spannableStringBuilder.append((CharSequence) i2a.r(pageBlock.text, pageBlock, true));
    }

    public static void m1(d51 d51Var, int i) {
        int i2;
        String a0;
        if (d51Var.X() == null) {
            return;
        }
        hs hsVar = ep7.s1(i).q4;
        boolean p = ztc.h(i).p();
        if (!p) {
            i2 = 2131624227;
        } else {
            i2 = 2131624012;
        }
        String M0 = on6.M0(2131754973, null);
        if (!p) {
            a0 = on6.a0(null, null, 2131754974, Integer.valueOf(hsVar.g0.f()), Integer.valueOf(hsVar.h0.f()));
        } else {
            a0 = on6.a0(null, null, 2131754975, Integer.valueOf(hsVar.h0.f()));
        }
        d51Var.I(i2, M0, cm.Q2(a0, -1, 0, new h(d51Var, (byte) 0), null)).j();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new c(this, (byte) 0), this.K0);
        this.P2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        if (this.N2 == null) {
            this.N2 = on6.M0(2131755003, null);
            bi9 bi9Var = new bi9(2131624011, cm.M(24.0f), cm.M(24.0f));
            this.O2 = bi9Var;
            bi9Var.F(true);
            this.O2.G(1);
        }
        return this.N2;
    }

    @Override
    public final void G0(float f) {
        float f2 = 1.0f - f;
        ImageView imageView = this.u2;
        imageView.setAlpha(f2);
        imageView.setScaleX(cm.U1(0.6f, 1.0f, f2));
        imageView.setScaleY(cm.U1(0.6f, 1.0f, f2));
    }

    public final void T0(y56 y56Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = j6c.y8;
        int i2 = j6c.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(j6c.u0(i, this.K0), j6c.u0(i2, this.K0));
        c8Var.setSelectorColor(j6c.p1(0.12f, j6c.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(y56Var, z, runnable, (byte) 0));
        linearLayout.addView(c8Var, zdf.o(-1, -2));
    }

    public final TLRPC.TL_messages_composeMessageWithAI U0(int i) {
        String str;
        TL_aicompose.InputAiComposeTone fromDefault;
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
        if (i == 0) {
            tL_messages_composeMessageWithAI.translate_to_lang = boc.E(this.m2);
            TL_aicompose.AiComposeTone aiComposeTone = this.o2;
            if (aiComposeTone != null) {
                fromDefault = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
            } else {
                fromDefault = TL_aicompose.InputAiComposeTone.fromDefault(null);
            }
            tL_messages_composeMessageWithAI.tone = fromDefault;
            tL_messages_composeMessageWithAI.emojify = this.p2;
            return tL_messages_composeMessageWithAI;
        } else if (i == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
            if (selectedTone instanceof t0) {
                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                if (TextUtils.isEmpty(this.E2)) {
                    str = "";
                } else {
                    str = this.E2;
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
            tL_messages_composeMessageWithAI.emojify = this.p2;
            return tL_messages_composeMessageWithAI;
        } else {
            if (i == 2) {
                tL_messages_composeMessageWithAI.proofread = true;
            }
            return tL_messages_composeMessageWithAI;
        }
    }

    public final void V0() {
        if (this.V2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.V2, true);
            this.V2 = -1;
        }
        this.W2 = false;
        t3b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.i(null);
        }
    }

    public final pc W0() {
        String M0;
        z0 z0Var = this.s2;
        if (z0Var == null) {
            return null;
        }
        int selectedTab = z0Var.getSelectedTab();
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
            String A0 = rmc.A0(rmc.F0(this.m2, null, null, false));
            if (this.n2 != null) {
                A0 = ny6.o(this.n2, " ", A0, new StringBuilder());
            }
            obj.e = A0;
        } else if (selectedTab == 1) {
            TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
            if (!(selectedTone instanceof t0) && selectedTone != null && !TextUtils.isEmpty(selectedTone.title)) {
                M0 = selectedTone.title;
            } else {
                M0 = on6.M0(2131754960, null);
            }
            obj.e = M0;
        } else {
            obj.e = on6.M0(2131754961, null);
        }
        if (obj.b) {
            obj.e = y40.k(new StringBuilder(), obj.e, " + Emoji");
        }
        return obj;
    }

    @Override
    public final void a0() {
        super.a0();
        ValueAnimator valueAnimator = this.Q0;
        LinearLayout linearLayout = this.y2;
        if (valueAnimator != null) {
            linearLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            linearLayout.setTranslationY(0.0f);
        }
    }

    public final TL_iv.RichMessage a1() {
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
                TL_iv.RichMessage richMessage = this.Y1;
                if (richMessage == null) {
                    return this.S1;
                }
                return richMessage;
            }
        }
        return null;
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

    public final boolean c1() {
        if (this.R2 != null && this.h2 != null && !this.g2 && !d1() && this.f2 != 0) {
            return true;
        }
        return false;
    }

    public final boolean d1() {
        if (this.S1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.c4) {
            q1();
        }
    }

    @Override
    public final void dismiss() {
        v18.f(this.a).n(this, v18.c4);
        uc ucVar = this.q2;
        if (ucVar != null) {
            ucVar.d = false;
        }
        super.dismiss();
    }

    public final void e1(boolean z) {
        View view;
        int[] iArr;
        int[] iArr2;
        if (this.x2 != null) {
            int i = 0;
            while (true) {
                bn9 bn9Var = this.m1;
                if (i < bn9Var.getChildCount()) {
                    view = bn9Var.getChildAt(i);
                    zqc G = this.P2.G(RecyclerView.U(view) - 1);
                    if (G != null && G.c == this.t2) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            pr5 pr5Var = this.x2;
            if (view != null) {
                pr5Var.setVisibility(0);
                view.getLocationInWindow(this.L2);
                ((View) this.x2.getParent()).getLocationInWindow(this.M2);
                float scaleY = (view.getScaleY() * view.getHeight()) + (iArr[1] - iArr2[1]);
                if (Math.abs(this.x2.getTranslationY() - scaleY) > 0.5f) {
                    this.x2.setTranslationY(scaleY);
                }
            } else if (!z) {
                pr5Var.setVisibility(4);
            } else {
                pr5Var.setVisibility(4);
                this.x2.f(true);
            }
        }
    }

    public final zqc f1(int i, TL_iv.RichMessage richMessage, boolean z) {
        if (richMessage == null) {
            richMessage = this.S1;
        }
        int i2 = tz9.b;
        zqc M = zqc.M(tz9.class);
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
        g01 g01Var = this.n1;
        z0 z0Var = this.s2;
        if (d1) {
            String str2 = "";
            int selectedTab = z0Var.getSelectedTab();
            TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
            tL_messages_composeRichMessageWithAI.flags |= 16;
            TL_iv.RichMessage richMessage = this.S1;
            TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
            if (richMessage == null) {
                str = null;
            } else {
                tL_inputRichMessage.rtl = richMessage.rtl;
                tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
                for (int i = 0; i < richMessage.blocks.size(); i++) {
                    tL_inputRichMessage.blocks.add(noa.x0(richMessage.blocks.get(i)));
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
                tL_messages_composeRichMessageWithAI.translate_to_lang = boc.E(this.m2);
                TL_aicompose.AiComposeTone aiComposeTone = this.o2;
                if (aiComposeTone != null) {
                    fromDefault = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                } else {
                    fromDefault = TL_aicompose.InputAiComposeTone.fromDefault(str);
                }
                tL_messages_composeRichMessageWithAI.tone = fromDefault;
                tL_messages_composeRichMessageWithAI.emojify = this.p2;
            } else if (selectedTab == 1) {
                TL_aicompose.AiComposeTone selectedTone = this.t2.getSelectedTone();
                if (selectedTone instanceof t0) {
                    TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                    if (!TextUtils.isEmpty(this.E2)) {
                        str2 = this.E2;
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
                tL_messages_composeRichMessageWithAI.emojify = this.p2;
            } else if (selectedTab == 2) {
                tL_messages_composeRichMessageWithAI.proofread = true;
            }
            TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI2 = this.Y2[selectedTab];
            if (tL_messages_composeRichMessageWithAI2 == null || tL_messages_composeRichMessageWithAI2.proofread != tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI2.emojify != tL_messages_composeRichMessageWithAI.emojify || !TL_aicompose.InputAiComposeTone.equals(tL_messages_composeRichMessageWithAI2.tone, tL_messages_composeRichMessageWithAI.tone) || !TextUtils.equals(tL_messages_composeRichMessageWithAI2.translate_to_lang, tL_messages_composeRichMessageWithAI.translate_to_lang)) {
                if (tL_messages_composeRichMessageWithAI.emojify || tL_messages_composeRichMessageWithAI.proofread || tL_messages_composeRichMessageWithAI.tone != null || tL_messages_composeRichMessageWithAI.translate_to_lang != null) {
                    this.W2 = true;
                    this.F2 = false;
                    o1(true);
                    t3b titleTextView = g01Var.getTitleTextView();
                    titleTextView.i(this.O2);
                    this.O2.start();
                    if (selectedTab == 0) {
                        this.T1 = true;
                    } else if (selectedTab == 1) {
                        this.W1 = true;
                    } else if (selectedTab == 2) {
                        this.Z1 = true;
                    }
                    this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_composeRichMessageWithAI, new tc((byte) 0), new e(this, titleTextView, selectedTab, tL_messages_composeRichMessageWithAI, (byte) 1));
                    this.P2.O(true);
                    return;
                }
                return;
            }
            return;
        }
        String str3 = "";
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {this.R1};
        tL_textWithEntities.entities = l47.d0(this.a).Y(charSequenceArr, true, true);
        CharSequence charSequence5 = charSequenceArr[0];
        if (charSequence5 != null) {
            str3 = charSequence5.toString();
        }
        tL_textWithEntities.text = str3;
        int selectedTab2 = z0Var.getSelectedTab();
        TLRPC.TL_messages_composeMessageWithAI U0 = U0(selectedTab2);
        U0.text = tL_textWithEntities;
        TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = this.X2[selectedTab2];
        if (tL_messages_composeMessageWithAI == null || tL_messages_composeMessageWithAI.proofread != U0.proofread || tL_messages_composeMessageWithAI.emojify != U0.emojify || !TL_aicompose.InputAiComposeTone.equals(tL_messages_composeMessageWithAI.tone, U0.tone) || !TextUtils.equals(tL_messages_composeMessageWithAI.translate_to_lang, U0.translate_to_lang)) {
            if (!U0.emojify && !U0.proofread && U0.tone == null && U0.translate_to_lang == null) {
                return;
            }
            this.W2 = true;
            this.F2 = false;
            o1(true);
            t3b titleTextView2 = g01Var.getTitleTextView();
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
            textPaint.setTextSize(cm.M(16.0f));
            int M = cm.q.x - cm.M(64.0f);
            int i4 = this.v0;
            int b = dff.b(new StaticLayout(charSequence, textPaint, (M - i4) - i4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount(), 1, 10);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < b; i5++) {
                if (i5 > 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                int M2 = cm.M((int) (Math.random() * 50.0d));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) on6.M0(2131748461, null));
                xm6 xm6Var = new xm6(null, M2, 0, null);
                xm6Var.f = cm.M(6.0f);
                xm6Var.h = 0.5f;
                xm6Var.n = true;
                spannableStringBuilder.setSpan(xm6Var, length, spannableStringBuilder.length(), 33);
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
            this.V2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(U0, new tc((byte) 0), new e(this, titleTextView2, selectedTab2, U0, (byte) 0));
            this.P2.O(true);
        }
    }

    public final void h1(int i, int i2, boolean z) {
        if (this.i2 != null) {
            TL_iv.RichMessage a1 = a1();
            if (a1 != null) {
                this.i2.a(a1, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
            }
        } else if (this.h2 != null && b1() != null) {
            this.h2.a(b1(), Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        }
    }

    public final void i1(long j, boolean z, vvc vvcVar) {
        this.f2 = j;
        this.g2 = z;
        this.h2 = vvcVar;
        if (this.R2 != null) {
            return;
        }
        ?? f3cVar = new f3c(21, this.K0, getContext(), false);
        this.R2 = f3cVar;
        Switch checkBox = f3cVar.getCheckBox();
        int i = j6c.G6;
        int i2 = j6c.xi;
        int i3 = j6c.X5;
        checkBox.d(i, i2, i3, i3);
        this.R2.setBackground(j6c.c0(j6c.u0(j6c.d6, this.K0), 2, -1));
        this.R2.setOnClickListener(new b(this, (byte) 8));
    }

    public final void j1(TL_iv.RichMessage richMessage) {
        this.S1 = richMessage;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < richMessage.blocks.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            X0(richMessage.blocks.get(i), sb);
        }
        tdf.b(sb.toString(), new d(this, (byte) 0), new pd3((byte) 1), false);
        q1();
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (u0 != this.Z2) {
                this.Z2 = u0;
                n0(u0);
                this.y2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k1(CharSequence charSequence) {
        String str;
        Object[] spans;
        if (!(charSequence instanceof Spanned)) {
            str = charSequence.toString();
        } else {
            Spanned spanned = (Spanned) charSequence;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
            Class[] clsArr = {b5c.class, xn2.class, l7b.class, grc.class, frc.class, crc.class, drc.class, hw4.class, brc.class, arc.class, cn.class};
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
        tdf.b(charSequence.toString(), new d(this, (byte) 1), new pd3((byte) 2), false);
    }

    public final void l1(TL_aicompose.AiComposeTone aiComposeTone) {
        String str;
        this.o2 = aiComposeTone;
        if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
            str = aiComposeTone.title;
        } else {
            str = null;
        }
        this.n2 = str;
        V0();
        g1();
        this.P2.O(true);
    }

    public final void n1() {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        float f;
        if (!c1()) {
            return;
        }
        pc b = qc.b(this.a, this.f2);
        pc W0 = W0();
        if (b != null && W0 != null && (b.f != W0.f || b.a != W0.a || b.b != W0.b || !TextUtils.equals(b.c, W0.c) || !TL_aicompose.InputAiComposeTone.equals(qc.d(b.d), qc.d(W0.d)) || !TextUtils.equals(b.e, W0.e))) {
            qc.e(this.a, this.f2, W0);
            iy1 iy1Var = this.S2;
            if (iy1Var != null) {
                iy1Var.run();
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
        h0 h0Var = this.R2;
        if (!h0Var.O) {
            h0Var.O = true;
            h0Var.g("Always use in this chat", "", false, false, false);
        }
        if (W0 != null) {
            if (this.U2 == null) {
                this.U2 = new i0();
            }
            spannableStringBuilder = new SpannableStringBuilder("→");
            spannableStringBuilder.setSpan(this.U2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) W0.e);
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
                h0Var2.R.setInterpolator(i83.h);
                h0Var2.R.start();
            }
        }
        this.R2.setChecked(z);
    }

    public final void o1(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        long max;
        boolean z2 = this.F2;
        int i3 = 0;
        f71 f71Var = this.A2;
        if (z2) {
            f71Var.setText(on6.M0(2131747437, null));
            f71Var.setOnClickListener(new b(this, (byte) 0));
        } else {
            z0 z0Var = this.s2;
            if (z0Var != null) {
                i = z0Var.getSelectedTab();
            } else {
                i = 0;
            }
            if (i == 1 && (this.t2.getSelectedTone() instanceof t0) && !TextUtils.equals(this.w2.getText().toString(), this.E2)) {
                f71Var.setText(on6.M0(2131754044, null));
                f71Var.setOnClickListener(new b(this, (byte) 1));
            } else if (this.e2 == null && this.d2 == null) {
                f71Var.setText(on6.M0(2131747437, null));
                f71Var.setOnClickListener(new b(this, (byte) 3));
            } else {
                f71Var.setText(on6.M0(2131754999, null));
                f71Var.setOnClickListener(new b(this, (byte) 2));
            }
        }
        boolean z3 = this.W2;
        ytc ytcVar = this.K2;
        if (ytcVar != null) {
            cm.r(ytcVar);
            this.K2 = null;
        }
        if (z3 != this.I2) {
            if (z3) {
                max = 150;
            } else {
                max = Math.max(0L, 300 - (SystemClock.uptimeMillis() - this.J2));
            }
            ytc ytcVar2 = new ytc((byte) 1, this, z3);
            this.K2 = ytcVar2;
            if (max <= 0) {
                ytcVar2.run();
            } else {
                cm.g3(ytcVar2, max);
            }
        }
        if (z && this.H2 == this.G2) {
            return;
        }
        boolean z4 = this.G2;
        this.H2 = z4;
        f71 f71Var2 = this.z2;
        float f3 = 0.0f;
        LinearLayout linearLayout = this.y2;
        if (z) {
            f71Var2.setVisibility(0);
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = f71Var2.animate();
            if (this.G2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            i83 i83Var = i83.h;
            alpha.setInterpolator(i83Var).setDuration(320L).withEndAction(new a(this, (byte) 1)).start();
            ViewPropertyAnimator animate2 = linearLayout.animate();
            if (!this.G2) {
                f3 = 1.0f;
            }
            animate2.alpha(f3).setInterpolator(i83Var).setDuration(320L).withEndAction(new a(this, (byte) 2)).start();
            return;
        }
        if (z4) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        f71Var2.setVisibility(i2);
        if (this.G2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        f71Var2.setAlpha(f);
        if (this.G2) {
            i3 = 8;
        }
        linearLayout.setVisibility(i3);
        if (!this.G2) {
            f3 = 1.0f;
        }
        linearLayout.setAlpha(f3);
    }

    public final void p1() {
        float f;
        String str = this.E2;
        nz3 nz3Var = this.w2;
        boolean equals = TextUtils.equals(str, nz3Var.d.getText().toString());
        boolean z = !equals;
        if (this.D2 == z) {
            return;
        }
        ViewPropertyAnimator animate = nz3Var.d.animate();
        this.D2 = z;
        if (!equals) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        wz8.t(animate, f, 320L);
        this.P2.O(true);
    }

    public final void q1() {
        z0 z0Var = this.t2;
        TL_aicompose.AiComposeTone selectedTone = z0Var.getSelectedTone();
        z0Var.c.removeAllViews();
        if (d1()) {
            z0Var.b(new TL_aicompose.AiComposeTone(), new g(this, (byte) 0));
        }
        z0Var.b(null, new g(this, (byte) 0));
        ArrayList arrayList = this.q2.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z0Var.b((TL_aicompose.AiComposeTone) obj, new g(this, (byte) 0));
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
        g01 g01Var = this.n1;
        if (g01Var != null) {
            g01Var.setTitle(E0());
        }
        if (!this.g2 && (this.i2 != null || this.h2 != null)) {
            i = 0;
        } else {
            i = 8;
        }
        f71 f71Var = this.B2;
        f71Var.setVisibility(i);
        String str2 = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131745238, null));
        if (this.g2) {
            i2 = 2131231157;
        } else {
            i2 = 2131232724;
        }
        mq2 mq2Var = new mq2(i2, 0);
        mq2Var.s = cm.M(1.0f);
        spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
        f71Var.setText(spannableStringBuilder);
        if (!this.T2 && c1()) {
            this.T2 = true;
            pc b = qc.b(this.a, this.f2);
            if (b != null) {
                int i3 = b.f;
                z0 z0Var2 = this.s2;
                if (i3 == 1) {
                    TL_aicompose.AiComposeTone a = qc.a(this.a, b.d);
                    if (a != null && (z0Var = this.t2) != null) {
                        this.p2 = b.b;
                        z0Var2.c(1, false);
                        z0Var.d(a, false);
                    }
                } else if (i3 == 0 && (str = b.c) != null) {
                    this.p2 = b.b;
                    this.m2 = str;
                    TL_aicompose.AiComposeTone a2 = qc.a(this.a, b.d);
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
        g1();
        o1(true);
    }
}
