package defpackage;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class dz extends to9 {
    public TLRPC.WebPage I;
    public TL_iv.pageBlockChannel J;
    public boolean K;
    public int L;
    public final boolean M;
    public int[] N;
    public int O;
    public final o Q;
    public final Activity c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap n = new HashMap();
    public final HashMap r = new HashMap();
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final HashMap x = new HashMap();
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public final b1 P = new b1(this, (byte) 28);

    public dz(o oVar, Activity activity, boolean z) {
        this.Q = oVar;
        this.c = activity;
        this.M = z;
    }

    public static int I(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
            return 0;
        }
        if (!(pageBlock instanceof TL_iv.pageBlockHeader) && !o.H(pageBlock)) {
            if (pageBlock instanceof TL_iv.pageBlockDivider) {
                return 2;
            }
            if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                return 3;
            }
            if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                return 4;
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return 5;
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return 6;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return 7;
            }
            if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                return 8;
            }
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                return 9;
            }
            if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                return 10;
            }
            if (pageBlock instanceof TL_iv.pageBlockTitle) {
                return 11;
            }
            if (pageBlock instanceof vy) {
                return 12;
            }
            if (pageBlock instanceof TL_iv.pageBlockFooter) {
                return 13;
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return 14;
            }
            if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                return 15;
            }
            if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                return 16;
            }
            if (pageBlock instanceof TL_iv.pageBlockCollage) {
                return 17;
            }
            if (pageBlock instanceof TL_iv.pageBlockChannel) {
                return 18;
            }
            if (pageBlock instanceof TL_iv.pageBlockAudio) {
                return 19;
            }
            if (pageBlock instanceof TL_iv.pageBlockKicker) {
                return 20;
            }
            if (pageBlock instanceof xy) {
                return 21;
            }
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                return 22;
            }
            if (pageBlock instanceof zy) {
                return 23;
            }
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                return 24;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                return 25;
            }
            if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                return 26;
            }
            if (pageBlock instanceof az) {
                return 28;
            }
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return 92;
            }
            if (pageBlock instanceof ty) {
                return I(((ty) pageBlock).b);
            }
            if (pageBlock instanceof TL_iv.pageBlockCover) {
                return I(((TL_iv.pageBlockCover) pageBlock).cover);
            }
            return 100;
        }
        return 1;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 23 && i != 24) {
            return false;
        }
        return true;
    }

    public final void E(dz dzVar, TL_iv.PageBlock pageBlock) {
        boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
            TLRPC.Photo e = cz.e(this.I, pageblockphoto.photo_id);
            if (e != null) {
                pageblockphoto.thumb = ok4.y(e.sizes, 56, true, null, false);
                pageblockphoto.thumbObject = e;
                arrayList.add(pageBlock);
            }
        } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && cz.g(dzVar.I, pageBlock)) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            TLRPC.Document a = cz.a(this.I, pageblockvideo.video_id);
            if (a != null) {
                pageblockvideo.thumb = ok4.y(a.thumbs, 56, true, null, false);
                pageblockvideo.thumbObject = a;
                arrayList.add(pageBlock);
            }
        } else {
            boolean z2 = pageBlock instanceof TL_iv.pageBlockSlideshow;
            o oVar = this.Q;
            if (z2) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                int size = pageblockslideshow.items.size();
                while (i < size) {
                    TL_iv.PageBlock pageBlock2 = pageblockslideshow.items.get(i);
                    pageBlock2.groupId = oVar.c0;
                    E(dzVar, pageBlock2);
                    i++;
                }
                oVar.c0++;
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                int size2 = pageblockcollage.items.size();
                while (i < size2) {
                    TL_iv.PageBlock pageBlock3 = pageblockcollage.items.get(i);
                    pageBlock3.groupId = oVar.c0;
                    E(dzVar, pageBlock3);
                    i++;
                }
                oVar.c0++;
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                E(dzVar, ((TL_iv.pageBlockCover) pageBlock).cover);
            }
        }
    }

    public final void F(defpackage.dz r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz.F(dz, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, int):void");
    }

    public final void G(Object obj, TL_iv.PageBlock pageBlock) {
        if (!(obj instanceof TL_iv.textEmpty)) {
            HashMap hashMap = this.x;
            if (hashMap.containsKey(obj)) {
                return;
            }
            hashMap.put(obj, pageBlock);
            this.y.add(obj);
        }
    }

    public final void H(int r28, defpackage.vp9 r29, org.telegram.tgnet.tl.TL_iv.PageBlock r30, int r31, int r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz.H(int, vp9, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean):void");
    }

    public final boolean J(ty tyVar) {
        TL_iv.PageBlock w = o.w(tyVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            return ((TL_iv.pageBlockDetails) w).open;
        }
        if (w instanceof ty) {
            ty tyVar2 = (ty) w;
            TL_iv.PageBlock w2 = o.w(tyVar2.b);
            if (!(w2 instanceof TL_iv.pageBlockDetails) || ((TL_iv.pageBlockDetails) w2).open) {
                return J(tyVar2);
            }
            return false;
        }
        return false;
    }

    public final void K(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
            TL_iv.PageBlock pageBlock2 = (TL_iv.pageBlockEmbedPost) pageBlock;
            L(null, pageBlock2.caption.text);
            L(null, pageBlock2.caption.credit);
            G(pageBlock2.caption.text, pageBlock2);
            G(pageBlock2.caption.credit, pageBlock2);
        } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.pageBlockParagraph) pageBlock;
            L(null, pageBlock3.text);
            G(pageBlock3.text, pageBlock3);
        } else if (pageBlock instanceof TL_iv.pageBlockKicker) {
            TL_iv.PageBlock pageBlock4 = (TL_iv.pageBlockKicker) pageBlock;
            L(null, pageBlock4.text);
            G(pageBlock4.text, pageBlock4);
        } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
            TL_iv.PageBlock pageBlock5 = (TL_iv.pageBlockFooter) pageBlock;
            L(null, pageBlock5.text);
            G(pageBlock5.text, pageBlock5);
        } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
            TL_iv.PageBlock pageBlock6 = (TL_iv.pageBlockHeader) pageBlock;
            L(null, pageBlock6.text);
            G(pageBlock6.text, pageBlock6);
        } else if (o.H(pageBlock)) {
            TL_iv.RichText richText = pageBlock.text;
            L(null, richText);
            G(richText, pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            TL_iv.PageBlock pageBlock7 = (TL_iv.pageBlockPreformatted) pageBlock;
            L(null, pageBlock7.text);
            G(pageBlock7.text, pageBlock7);
        } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
            TL_iv.PageBlock pageBlock8 = (TL_iv.pageBlockSubheader) pageBlock;
            L(null, pageBlock8.text);
            G(pageBlock8.text, pageBlock8);
        } else {
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                L(null, pageblockslideshow.caption.text);
                L(null, pageblockslideshow.caption.credit);
                G(pageblockslideshow.caption.text, pageblockslideshow);
                G(pageblockslideshow.caption.credit, pageblockslideshow);
                int size = pageblockslideshow.items.size();
                while (i < size) {
                    K(pageblockslideshow.items.get(i));
                    i++;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.PageBlock pageBlock9 = (TL_iv.pageBlockPhoto) pageBlock;
                L(null, pageBlock9.caption.text);
                L(null, pageBlock9.caption.credit);
                G(pageBlock9.caption.text, pageBlock9);
                G(pageBlock9.caption.credit, pageBlock9);
            } else if (pageBlock instanceof vy) {
                vy vyVar = (vy) pageBlock;
                TL_iv.RichText richText2 = vyVar.e;
                if (richText2 != null) {
                    L(null, richText2);
                    G(vyVar.e, vyVar);
                    return;
                }
                TL_iv.PageBlock pageBlock10 = vyVar.d;
                if (pageBlock10 != null) {
                    K(pageBlock10);
                }
            } else if (pageBlock instanceof xy) {
                xy xyVar = (xy) pageBlock;
                TL_iv.RichText richText3 = xyVar.e;
                if (richText3 != null) {
                    L(null, richText3);
                    G(xyVar.e, xyVar);
                    return;
                }
                TL_iv.PageBlock pageBlock11 = xyVar.d;
                if (pageBlock11 != null) {
                    K(pageBlock11);
                }
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                L(null, pageblockcollage.caption.text);
                L(null, pageblockcollage.caption.credit);
                G(pageblockcollage.caption.text, pageblockcollage);
                G(pageblockcollage.caption.credit, pageblockcollage);
                int size2 = pageblockcollage.items.size();
                while (i < size2) {
                    K(pageblockcollage.items.get(i));
                    i++;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                TL_iv.PageBlock pageBlock12 = (TL_iv.pageBlockEmbed) pageBlock;
                L(null, pageBlock12.caption.text);
                L(null, pageBlock12.caption.credit);
                G(pageBlock12.caption.text, pageBlock12);
                G(pageBlock12.caption.credit, pageBlock12);
            } else if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
                TL_iv.PageBlock pageBlock13 = (TL_iv.pageBlockSubtitle) pageBlock;
                L(null, pageBlock13.text);
                G(pageBlock13.text, pageBlock13);
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                L(null, pageblockblockquote.text);
                L(null, pageblockblockquote.caption);
                G(pageblockblockquote.text, pageblockblockquote);
                G(pageblockblockquote.caption, pageblockblockquote);
            } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                L(null, pageblockdetails.title);
                G(pageblockdetails.title, pageblockdetails);
                int size3 = pageblockdetails.blocks.size();
                while (i < size3) {
                    K(pageblockdetails.blocks.get(i));
                    i++;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.PageBlock pageBlock14 = (TL_iv.pageBlockVideo) pageBlock;
                L(null, pageBlock14.caption.text);
                L(null, pageBlock14.caption.credit);
                G(pageBlock14.caption.text, pageBlock14);
                G(pageBlock14.caption.credit, pageBlock14);
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                L(null, pageblockpullquote.text);
                L(null, pageblockpullquote.caption);
                G(pageblockpullquote.text, pageblockpullquote);
                G(pageblockpullquote.caption, pageblockpullquote);
            } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                TL_iv.PageBlock pageBlock15 = (TL_iv.pageBlockAudio) pageBlock;
                L(null, pageBlock15.caption.text);
                L(null, pageBlock15.caption.credit);
                G(pageBlock15.caption.text, pageBlock15);
                G(pageBlock15.caption.credit, pageBlock15);
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                L(null, pageblocktable.title);
                G(pageblocktable.title, pageblocktable);
                int size4 = pageblocktable.rows.size();
                for (int i2 = 0; i2 < size4; i2++) {
                    TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i2);
                    int size5 = pagetablerow.cells.size();
                    for (int i3 = 0; i3 < size5; i3++) {
                        TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i3);
                        L(null, pagetablecell.text);
                        G(pagetablecell.text, pageblocktable);
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockTitle) {
                TL_iv.PageBlock pageBlock16 = (TL_iv.pageBlockTitle) pageBlock;
                L(null, pageBlock16.text);
                G(pageBlock16.text, pageBlock16);
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                K(((TL_iv.pageBlockCover) pageBlock).cover);
            } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                TL_iv.pageBlockAuthorDate pageblockauthordate = (TL_iv.pageBlockAuthorDate) pageBlock;
                L(null, pageblockauthordate.author);
                G(pageblockauthordate.author, pageblockauthordate);
            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.PageBlock pageBlock17 = (TL_iv.pageBlockMap) pageBlock;
                L(null, pageBlock17.caption.text);
                L(null, pageBlock17.caption.credit);
                G(pageBlock17.caption.text, pageBlock17);
                G(pageBlock17.caption.credit, pageBlock17);
            } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = (TL_iv.pageBlockRelatedArticles) pageBlock;
                L(null, pageblockrelatedarticles.title);
                G(pageblockrelatedarticles.title, pageblockrelatedarticles);
            }
        }
    }

    public final void L(TL_iv.RichText richText, TL_iv.RichText richText2) {
        if (richText2 != null) {
            richText2.parentRichText = richText;
            if (richText2 instanceof TL_iv.textFixed) {
                L(richText2, ((TL_iv.textFixed) richText2).text);
            } else if (richText2 instanceof TL_iv.textItalic) {
                L(richText2, ((TL_iv.textItalic) richText2).text);
            } else if (richText2 instanceof TL_iv.textBold) {
                L(richText2, ((TL_iv.textBold) richText2).text);
            } else if (richText2 instanceof TL_iv.textUnderline) {
                L(richText2, ((TL_iv.textUnderline) richText2).text);
            } else if (richText2 instanceof TL_iv.textStrike) {
                L(richText2, ((TL_iv.textStrike) richText2).text);
            } else if (richText2 instanceof TL_iv.textEmail) {
                L(richText2, ((TL_iv.textEmail) richText2).text);
            } else if (richText2 instanceof TL_iv.textPhone) {
                L(richText2, ((TL_iv.textPhone) richText2).text);
            } else if (richText2 instanceof TL_iv.textUrl) {
                L(richText2, ((TL_iv.textUrl) richText2).text);
            } else if (richText2 instanceof TL_iv.textConcat) {
                int size = richText2.texts.size();
                for (int i = 0; i < size; i++) {
                    L(richText2, richText2.texts.get(i));
                }
            } else if (richText2 instanceof TL_iv.textSubscript) {
                L(richText2, ((TL_iv.textSubscript) richText2).text);
            } else if (richText2 instanceof TL_iv.textSuperscript) {
                L(richText2, ((TL_iv.textSuperscript) richText2).text);
            } else if (richText2 instanceof TL_iv.textMarked) {
                L(richText2, ((TL_iv.textMarked) richText2).text);
            } else if (richText2 instanceof TL_iv.textSpoiler) {
                L(richText2, ((TL_iv.textSpoiler) richText2).text);
            } else if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                L(richText2, textanchor.text);
                String lowerCase = textanchor.name.toLowerCase();
                this.h.put(lowerCase, Integer.valueOf(this.e.size()));
                TL_iv.RichText richText3 = textanchor.text;
                boolean z = richText3 instanceof TL_iv.textPlain;
                HashMap hashMap = this.r;
                if (z) {
                    if (!TextUtils.isEmpty(((TL_iv.textPlain) richText3).text)) {
                        hashMap.put(lowerCase, textanchor);
                    }
                } else if (!(richText3 instanceof TL_iv.textEmpty)) {
                    hashMap.put(lowerCase, textanchor);
                }
                this.n.put(lowerCase, -1);
            }
        }
    }

    public final void M() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i);
            TL_iv.PageBlock w = o.w(pageBlock);
            if (!(w instanceof ty) || J((ty) w)) {
                arrayList.add(pageBlock);
            }
        }
        if (arrayList.size() < 100) {
            Utilities.e.a(this.P);
            Utilities.e.c(this.P, 100L);
        }
    }

    @Override
    public final int b() {
        int i;
        TLRPC.WebPage webPage = this.I;
        if (webPage != null && webPage.cached_page != null) {
            i = this.d.size();
            if (this.I.cached_page.local == null) {
                i++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            return i + 1;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        TL_iv.Page page;
        if (this.M) {
            if (i == 0) {
                return 2147483646;
            }
            i--;
        }
        ArrayList arrayList = this.d;
        if (i == arrayList.size()) {
            TLRPC.WebPage webPage = this.I;
            if (webPage != null && (page = webPage.cached_page) != null && page.web) {
                return 91;
            }
            return 90;
        }
        return I((TL_iv.PageBlock) arrayList.get(i));
    }

    @Override
    public final void f() {
        M();
        super.f();
    }

    @Override
    public final void g(int i) {
        M();
        super.g(i);
    }

    @Override
    public final void j(int i, int i2) {
        M();
        super.j(i, i2);
    }

    @Override
    public final void m(int i, int i2) {
        M();
        super.m(i, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        M();
        super.n(i, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        M();
        super.p(i, i2);
    }

    @Override
    public final void q(int i, int i2) {
        M();
        super.q(i, i2);
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(vp9Var.f, vp9Var, (TL_iv.PageBlock) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        View axVar;
        View wxVar;
        Activity activity = this.c;
        if (i != 2147483646) {
            o oVar = this.Q;
            switch (i) {
                case 0:
                    axVar = new ax(activity, oVar, this);
                    textView = axVar;
                    break;
                case 1:
                    axVar = new uw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 2:
                    textView = new ow(activity);
                    break;
                case 3:
                    axVar = new j(oVar, activity, this);
                    textView = axVar;
                    break;
                case 4:
                    axVar = new qx(activity, oVar, this);
                    textView = axVar;
                    break;
                case 5:
                    wxVar = new wx(activity, oVar, this, 0);
                    textView = wxVar;
                    break;
                case 6:
                    axVar = new gx(activity, oVar, this);
                    textView = axVar;
                    break;
                case 7:
                    axVar = new cw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 8:
                    axVar = new ox(oVar, activity, this);
                    textView = axVar;
                    break;
                case 9:
                    wxVar = new bx(activity, oVar, this, 0);
                    textView = wxVar;
                    break;
                case 10:
                    axVar = new bw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 11:
                    axVar = new ux(activity, oVar, this);
                    textView = axVar;
                    break;
                case 12:
                    axVar = new ww(activity, oVar, this);
                    textView = axVar;
                    break;
                case 13:
                    axVar = new tw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 14:
                    axVar = new fx(activity, oVar, this);
                    textView = axVar;
                    break;
                case 15:
                    axVar = new px(activity, oVar, this);
                    textView = axVar;
                    break;
                case 16:
                    axVar = new sw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 17:
                    axVar = new lw(oVar, activity, this);
                    textView = axVar;
                    break;
                case 18:
                    wxVar = new dw(activity, oVar, this, 0);
                    textView = wxVar;
                    break;
                case 19:
                    axVar = new aw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 20:
                    axVar = new vw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 21:
                    axVar = new zw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 22:
                    axVar = new xw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 23:
                    axVar = new hx(activity, oVar, this);
                    textView = axVar;
                    break;
                case 24:
                    axVar = new nw(activity, oVar, this);
                    textView = axVar;
                    break;
                case 25:
                    axVar = new tx(activity, oVar, this);
                    textView = axVar;
                    break;
                case 26:
                    axVar = new ix(activity, oVar, this);
                    textView = axVar;
                    break;
                case 27:
                    View view = new View(activity);
                    view.setImportantForAccessibility(2);
                    textView = view;
                    break;
                case 28:
                    textView = new jx(activity, oVar);
                    break;
                default:
                    switch (i) {
                        case 90:
                            textView = new my(oVar, activity, false);
                            break;
                        case 91:
                            textView = new my(oVar, activity, true);
                            break;
                        case 92:
                            textView = new yw(activity, oVar);
                            break;
                        default:
                            TextView textView2 = new TextView(activity);
                            textView2.setBackgroundColor(-65536);
                            textView2.setTextColor(-16777216);
                            textView2.setTextSize(1, 20.0f);
                            textView = textView2;
                            break;
                    }
            }
        } else {
            View na2Var = new na2(activity, (byte) 2);
            na2Var.setImportantForAccessibility(2);
            textView = na2Var;
        }
        textView.setLayoutParams(new hp9(-1, -2));
        textView.setFocusable(true);
        return new vp9(textView);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i;
        int i2 = vp9Var.f;
        if (i2 != 90 && i2 != 91) {
            return;
        }
        my myVar = (my) vp9Var.a;
        TL_iv.Page page = this.I.cached_page;
        if (page != null) {
            i = page.views;
        } else {
            i = 0;
        }
        TextView textView = myVar.b;
        TextView textView2 = myVar.a;
        if (i == 0) {
            myVar.c = false;
            textView.setVisibility(8);
            textView2.setGravity(17);
        } else {
            myVar.c = true;
            textView.setVisibility(0);
            textView2.setGravity(21);
            textView.setText(xo6.H(',', "Views", i));
        }
        int i3 = l8c.G6;
        int v0 = l8c.v0(null, i3, false);
        int i4 = l8c.s6;
        textView2.setTextColor(l8c.v0(null, i4, false));
        textView.setTextColor(l8c.v0(null, i4, false));
        textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
        n9c.X(textView2, i4, null);
        n9c.X(textView, i4, null);
        n9c.i(textView2, n9c.g(i3, 34), null);
    }
}
