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
public final class bz extends no9 {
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

    public bz(o oVar, Activity activity, boolean z) {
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
            if (pageBlock instanceof ty) {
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
            if (pageBlock instanceof vy) {
                return 21;
            }
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                return 22;
            }
            if (pageBlock instanceof xy) {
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
            if (pageBlock instanceof yy) {
                return 28;
            }
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return 92;
            }
            if (pageBlock instanceof ry) {
                return I(((ry) pageBlock).b);
            }
            if (pageBlock instanceof TL_iv.pageBlockCover) {
                return I(((TL_iv.pageBlockCover) pageBlock).cover);
            }
            return 100;
        }
        return 1;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 23 && i != 24) {
            return false;
        }
        return true;
    }

    public final void E(bz bzVar, TL_iv.PageBlock pageBlock) {
        boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
            TLRPC.Photo f = az.f(this.I, pageblockphoto.photo_id);
            if (f != null) {
                pageblockphoto.thumb = hk4.y(f.sizes, 56, true, null, false);
                pageblockphoto.thumbObject = f;
                arrayList.add(pageBlock);
            }
        } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && az.g(bzVar.I, pageBlock)) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            TLRPC.Document b = az.b(this.I, pageblockvideo.video_id);
            if (b != null) {
                pageblockvideo.thumb = hk4.y(b.thumbs, 56, true, null, false);
                pageblockvideo.thumbObject = b;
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
                    E(bzVar, pageBlock2);
                    i++;
                }
                oVar.c0++;
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                int size2 = pageblockcollage.items.size();
                while (i < size2) {
                    TL_iv.PageBlock pageBlock3 = pageblockcollage.items.get(i);
                    pageBlock3.groupId = oVar.c0;
                    E(bzVar, pageBlock3);
                    i++;
                }
                oVar.c0++;
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                E(bzVar, ((TL_iv.pageBlockCover) pageBlock).cover);
            }
        }
    }

    public final void F(defpackage.bz r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz.F(bz, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, int):void");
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

    public final void H(int r28, defpackage.pp9 r29, org.telegram.tgnet.tl.TL_iv.PageBlock r30, int r31, int r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz.H(int, pp9, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean):void");
    }

    public final boolean J(ry ryVar) {
        TL_iv.PageBlock w = o.w(ryVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            return ((TL_iv.pageBlockDetails) w).open;
        }
        if (w instanceof ry) {
            ry ryVar2 = (ry) w;
            TL_iv.PageBlock w2 = o.w(ryVar2.b);
            if (!(w2 instanceof TL_iv.pageBlockDetails) || ((TL_iv.pageBlockDetails) w2).open) {
                return J(ryVar2);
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
            } else if (pageBlock instanceof ty) {
                ty tyVar = (ty) pageBlock;
                TL_iv.RichText richText2 = tyVar.e;
                if (richText2 != null) {
                    L(null, richText2);
                    G(tyVar.e, tyVar);
                    return;
                }
                TL_iv.PageBlock pageBlock10 = tyVar.d;
                if (pageBlock10 != null) {
                    K(pageBlock10);
                }
            } else if (pageBlock instanceof vy) {
                vy vyVar = (vy) pageBlock;
                TL_iv.RichText richText3 = vyVar.e;
                if (richText3 != null) {
                    L(null, richText3);
                    G(vyVar.e, vyVar);
                    return;
                }
                TL_iv.PageBlock pageBlock11 = vyVar.d;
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
                    l6c l6cVar = pageblocktable.rows.get(i2);
                    int size5 = l6cVar.cells.size();
                    for (int i3 = 0; i3 < size5; i3++) {
                        TL_iv.pageTableCell pagetablecell = l6cVar.cells.get(i3);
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
            if (!(w instanceof ry) || J((ry) w)) {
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
    public final void t(pp9 pp9Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(pp9Var.f, pp9Var, (TL_iv.PageBlock) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        View ywVar;
        View uxVar;
        Activity activity = this.c;
        if (i != 2147483646) {
            o oVar = this.Q;
            switch (i) {
                case 0:
                    ywVar = new yw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 1:
                    ywVar = new sw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 2:
                    textView = new mw(activity);
                    break;
                case 3:
                    ywVar = new j(oVar, activity, this);
                    textView = ywVar;
                    break;
                case 4:
                    ywVar = new ox(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 5:
                    uxVar = new ux(activity, oVar, this, 0);
                    textView = uxVar;
                    break;
                case 6:
                    ywVar = new ex(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 7:
                    ywVar = new aw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 8:
                    ywVar = new mx(oVar, activity, this);
                    textView = ywVar;
                    break;
                case 9:
                    uxVar = new zw(activity, oVar, this, 0);
                    textView = uxVar;
                    break;
                case 10:
                    ywVar = new zv(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 11:
                    ywVar = new sx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 12:
                    ywVar = new uw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 13:
                    ywVar = new rw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 14:
                    ywVar = new dx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 15:
                    ywVar = new nx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 16:
                    ywVar = new qw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 17:
                    ywVar = new jw(oVar, activity, this);
                    textView = ywVar;
                    break;
                case 18:
                    uxVar = new bw(activity, oVar, this, 0);
                    textView = uxVar;
                    break;
                case 19:
                    ywVar = new yv(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 20:
                    ywVar = new tw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 21:
                    ywVar = new xw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 22:
                    ywVar = new vw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 23:
                    ywVar = new fx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 24:
                    ywVar = new lw(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 25:
                    ywVar = new rx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 26:
                    ywVar = new gx(activity, oVar, this);
                    textView = ywVar;
                    break;
                case 27:
                    View view = new View(activity);
                    view.setImportantForAccessibility(2);
                    textView = view;
                    break;
                case 28:
                    textView = new hx(activity, oVar);
                    break;
                default:
                    switch (i) {
                        case 90:
                            textView = new ky(oVar, activity, false);
                            break;
                        case 91:
                            textView = new ky(oVar, activity, true);
                            break;
                        case 92:
                            textView = new ww(activity, oVar);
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
            View ga2Var = new ga2(activity, (byte) 2);
            ga2Var.setImportantForAccessibility(2);
            textView = ga2Var;
        }
        textView.setLayoutParams(new bp9(-1, -2));
        textView.setFocusable(true);
        return new pp9(textView);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i;
        int i2 = pp9Var.f;
        if (i2 != 90 && i2 != 91) {
            return;
        }
        ky kyVar = (ky) pp9Var.a;
        TL_iv.Page page = this.I.cached_page;
        if (page != null) {
            i = page.views;
        } else {
            i = 0;
        }
        TextView textView = kyVar.b;
        TextView textView2 = kyVar.a;
        if (i == 0) {
            kyVar.c = false;
            textView.setVisibility(8);
            textView2.setGravity(17);
        } else {
            kyVar.c = true;
            textView.setVisibility(0);
            textView2.setGravity(21);
            textView.setText(qo6.H(',', "Views", i));
        }
        int i3 = ord.G6;
        int v0 = ord.v0(null, i3, false);
        int i4 = ord.s6;
        textView2.setTextColor(ord.v0(null, i4, false));
        textView.setTextColor(ord.v0(null, i4, false));
        textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
        qsd.X(textView2, i4, null);
        qsd.X(textView, i4, null);
        qsd.i(textView2, qsd.g(i3, 34), null);
    }
}
