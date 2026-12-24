package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ht9 extends pmc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public d92 G3;
    public boolean H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public TL_iv.pageTableCell L3;
    public TL_iv.pageTableCell M3;
    public long N3;
    public float O3;
    public float P3;
    public boolean Q3;
    public wr9 R3;
    public int S3;
    public wq9 T3;
    public final f92 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public vl0 a4;
    public boolean b4;
    public final zs9 c4;
    public final hs9 d4;
    public final at9 e4;
    public final bt9 f4;
    public final ct9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public vl0 j4;
    public vl0 k4;
    public final dt9 l4;
    public final ns9 m4;
    public final int n3;
    public final os9 n4;
    public final k0c o3;
    public final ps9 o4;
    public final ft9 p3;
    public final qs9 p4;
    public fc7 q3;
    public qw9 q4;
    public boolean r3;
    public g16 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final is9 u4;
    public final vs9 v3;
    public final rs9 v4;
    public final bzb w3;
    public final oq9 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public yl9 y4;
    public int z3;
    public int z4;

    public ht9(Context context, int i, k0c k0cVar, ft9 ft9Var) {
        super(context, i, 0, false, new ys8(r1, (byte) 14), new gh9(r1, (byte) 6), null, k0cVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new f92(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new zs9(this);
        this.d4 = new hs9(this);
        this.e4 = new at9(this);
        this.f4 = new bt9(this);
        this.g4 = new ct9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new dt9(this);
        this.m4 = new ns9(this);
        this.n4 = new os9(this);
        this.o4 = new ps9(this);
        this.p4 = new qs9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new is9(this);
        this.v4 = new rs9(this);
        oq9 oq9Var = new oq9(this, (byte) 1);
        this.w4 = oq9Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        ht9[] ht9VarArr = {this};
        this.n3 = i;
        this.o3 = k0cVar;
        this.p3 = ft9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        M1(new ys8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        H1(true);
        vs9 vs9Var = new vs9(this, ft9Var);
        this.v3 = vs9Var;
        vs9Var.Q(this);
        vs9Var.z0 = this.f3;
        bzb m = vs9Var.m(context);
        this.w3 = m;
        bm.F2(m);
        vs9Var.D = new xs9(this, ft9Var);
        l(new lk1(this, ft9Var, (byte) 11));
        this.R3 = new wr9(oq9Var);
    }

    public static int A2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        if (i != 32768) {
            return 4;
        }
        return 16388;
    }

    public static boolean B3(vl0 vl0Var) {
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || I3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !dx9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if (!I3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !F3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean I3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean J3(vl0 vl0Var) {
        if (vl0Var != null && !vl0Var.i && !B3(vl0Var) && (vl0Var.b instanceof TL_iv.pageBlockParagraph) && vl0Var.c == 0 && vl0Var.d == 0 && !vl0Var.e && vl0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void N2(vl0 vl0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            a87 a87Var = vl0Var.g;
            if (a87Var != null && a87Var.b()) {
                TL_iv.PageBlock pageBlock2 = vl0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        vl0Var.b.caption.text = new TL_iv.textEmpty();
                        vl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(vl0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            a87 a87Var2 = vl0Var.g;
            if (a87Var2 != null && a87Var2.b()) {
                TL_iv.PageBlock pageBlock3 = vl0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        vl0Var.b.caption.text = new TL_iv.textEmpty();
                        vl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(vl0Var.b);
                }
            }
        } else {
            boolean F3 = F3(pageBlock);
            TL_iv.PageBlock pageBlock4 = vl0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock4);
                List V3 = V3(vl0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; k3 != null && i3 < k3.size() && i3 < V3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) k3.get(i3);
                    if (((a87) V3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            bq9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (vl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = vl0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = vl0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    bq9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                a87 a87Var3 = vl0Var.g;
                if (a87Var3 != null && a87Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = vl0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            vl0Var.b.caption.text = new TL_iv.textEmpty();
                            vl0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(vl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                a87 a87Var4 = vl0Var.g;
                if (a87Var4 != null && (document = a87Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (a87Var4 != null && a87Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = vl0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        bq9.d(pageBlock7);
                        arrayList.add(vl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = yt9.N;
                if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                    if (pageblockmap.caption == null) {
                        TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                        pageblockmap.caption = pageCaption;
                        pageCaption.text = new TL_iv.textEmpty();
                        pageblockmap.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(pageblockmap);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMath) {
                if (!TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock4).source)) {
                    arrayList.add(vl0Var.b);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                if (pageblocktable.rows != null) {
                    for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
                        TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i5);
                        if (pagetablerow.cells != null) {
                            for (int i6 = 0; i6 < pagetablerow.cells.size(); i6++) {
                                TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i6);
                                if (pagetablecell.text == null) {
                                    pvb.c(pagetablecell, "");
                                } else {
                                    pagetablecell.flags |= 128;
                                }
                                int i7 = pagetablecell.colspan;
                                int i8 = pagetablecell.flags;
                                if (i7 > 1) {
                                    i = i8 | 2;
                                } else {
                                    i = i8 & (-3);
                                }
                                pagetablecell.flags = i;
                                if (pagetablecell.rowspan > 1) {
                                    i2 = i | 4;
                                } else {
                                    i2 = i & (-5);
                                }
                                pagetablecell.flags = i2;
                            }
                        }
                    }
                }
                if (Z4(pageblocktable)) {
                    arrayList.add(pageblocktable);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock4;
                ArrayList<TL_keyboard.PageButton> arrayList3 = pageblockbuttonrow.buttons;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    arrayList.add(pageblockbuttonrow);
                }
            } else {
                arrayList.add(pageBlock4);
            }
        }
    }

    public static boolean O2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void P2(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
        }
    }

    public static void R2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            W1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            vl0 vl0Var = new vl0(pageBlock, i, i2);
                            vl0Var.e = z2;
                            vl0Var.f = z3;
                            arrayList.add(vl0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new vl0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        W1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    S2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            W1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock R3(vl0 vl0Var, a87 a87Var) {
        int i;
        boolean F3 = F3(vl0Var.b);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (F3) {
            ArrayList k3 = k3(pageBlock);
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(a87Var);
            } else {
                i = -1;
            }
            if (i >= 0 && k3 != null && i < k3.size()) {
                return (TL_iv.PageBlock) k3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void S2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            ArrayList<TL_iv.PageListOrderedItem> arrayList2 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
            int size = arrayList2.size();
            int i3 = 1;
            while (i2 < size) {
                TL_iv.PageListOrderedItem pageListOrderedItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListOrderedItem pageListOrderedItem2 = pageListOrderedItem;
                if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                    W1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    R2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                    i3 = i4;
                }
                i3++;
            }
            return;
        }
        ArrayList<TL_iv.PageListItem> arrayList3 = ((TL_iv.pageBlockList) pageBlock).items;
        int size2 = arrayList3.size();
        while (i2 < size2) {
            TL_iv.PageListItem pageListItem = arrayList3.get(i2);
            i2++;
            TL_iv.PageListItem pageListItem2 = pageListItem;
            if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                W1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                R2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void S3(defpackage.ht9[] r20, java.util.ArrayList r21, defpackage.jmc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.S3(ht9[], java.util.ArrayList, jmc):void");
    }

    public static List V3(vl0 vl0Var) {
        if (vl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (F3(vl0Var.b)) {
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        a87 a87Var = vl0Var.g;
        if (a87Var != null) {
            return Collections.singletonList(a87Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void W1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        vl0 vl0Var = new vl0(pageblockparagraph, i, i2);
        vl0Var.e = z;
        vl0Var.f = z2;
        arrayList.add(vl0Var);
    }

    public static wq9 W3(View view) {
        if (view instanceof dx9) {
            return ((dx9) view).getEditText();
        }
        if (view instanceof cq9) {
            return ((cq9) view).getCaptionEditText();
        }
        if (view instanceof jq9) {
            return ((jq9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock X3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return new TL_iv.pageBlockHeading1();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return new TL_iv.pageBlockHeading2();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return new TL_iv.pageBlockHeading3();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return new TL_iv.pageBlockHeading4();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return new TL_iv.pageBlockHeading5();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return new TL_iv.pageBlockHeading6();
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return new TL_iv.pageBlockBlockquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return new TL_iv.pageBlockPullquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
            pageblockpreformatted.language = ((TL_iv.pageBlockPreformatted) pageBlock).language;
            return pageblockpreformatted;
        } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
            return new TL_iv.pageBlockFooter();
        } else {
            return new TL_iv.pageBlockParagraph();
        }
    }

    public static qw9 Y2(wq9 wq9Var) {
        for (ViewParent parent = wq9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof qw9) {
                return (qw9) parent;
            }
        }
        return null;
    }

    public static a87 Y3(xv6 xv6Var, String str) {
        boolean z;
        int i;
        a87 a87Var = new a87();
        a87Var.b = xv6Var.b;
        a87Var.e = str;
        a87Var.j = xv6Var.F;
        a87Var.k = xv6Var.G;
        String str2 = xv6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = xv6Var.J;
        }
        a87Var.l = i;
        if (!z) {
            i2 = xv6Var.K;
        }
        a87Var.m = i2;
        a87Var.a = (byte) 1;
        a87Var.f = 0.0f;
        return a87Var;
    }

    public static boolean Z4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(fx9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!pvb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a3(ArrayList arrayList, ArrayList arrayList2, Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                        if (pageblockdetails.title == null) {
                            pageblockdetails.title = new TL_iv.textEmpty();
                        }
                        arrayList.add(new vl0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        a3(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        vl0 vl0Var = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        vl0Var.i = true;
                        arrayList.add(vl0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = fq9.a();
                        a3(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((vl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new vl0(pageBlock, 0, 0));
                    }
                } else {
                    S2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout a5(qw9 qw9Var, boolean z) {
        int i;
        tw9 m;
        pvb model = qw9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : qw9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (pvb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = qw9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return qw9Var;
    }

    public static ArrayList b3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        a3(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList k3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] m5(qw9 qw9Var) {
        int i;
        int i2;
        pvb pvbVar = qw9Var.G;
        if (pvbVar != null) {
            i = pvbVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            wq9 n = qw9Var.n(i);
            if (n != null) {
                i2 = n.length();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                return new int[]{i, i2};
            }
            i--;
        }
        return null;
    }

    public static boolean p3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !H3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean p4(wq9 wq9Var, float f, float f2) {
        int[] iArr;
        if (wq9Var != null && wq9Var.getVisibility() == 0) {
            wq9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= wq9Var.getWidth() && f4 <= wq9Var.getHeight()) {
                int offsetForPosition = wq9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                wq9Var.Q();
                wq9Var.setSelection(Math.max(0, Math.min(offsetForPosition, wq9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                ((dx9) childAt).setLocked(z);
            } else if (childAt instanceof qw9) {
                ((qw9) childAt).setLocked(z);
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).setLocked(z);
            } else if (childAt instanceof nq9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(int i, vl0 vl0Var, boolean z) {
        int i2;
        if (vl0Var == null) {
            return bm.M(2.0f);
        }
        if (z) {
            i2 = vl0Var.l;
        } else {
            i2 = vl0Var.m;
        }
        int size = vl0Var.k.size() - i2;
        return nu9.y(16.0f, Math.max(0, i - size), bm.M(2.0f));
    }

    public static int u4(vl0 vl0Var, vl0 vl0Var2) {
        ArrayList arrayList = vl0Var.k;
        int i = 0;
        if (vl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = vl0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public static boolean z3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public final boolean A3() {
        int i;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0 && i >= 0 && i < this.x4.size()) {
            return K4(i) instanceof cq9;
        }
        return false;
    }

    public final void A4(vl0 vl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean B2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            boolean z = vl0Var.i;
            ArrayList arrayList2 = vl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new e11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            vl0 vl0Var2 = (vl0) arrayList.get(i3);
            ArrayList arrayList3 = vl0Var2.k;
            if (arrayList3.size() == 1 && (vl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = vl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    vl0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void B4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (vl0Var.c > 0 && vl0Var.d > 0 && !I3(vl0Var.b)) {
                    int i2 = vl0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        vl0 vl0Var2 = (vl0) arrayList.get(i4);
                        int i5 = vl0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !I3(vl0Var2.b)) {
                            if (vl0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    vl0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList C2() {
        TLRPC.Document document;
        a87 a87Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                vl0 vl0Var = (vl0) arrayList2.get(i);
                if ((vl0Var.b instanceof TL_iv.pageBlockDocument) && (a87Var = vl0Var.g) != null && a87Var.b() && (document2 = vl0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) vl0Var.b).document_id = document2.id;
                }
                for (a87 a87Var2 : V3(vl0Var)) {
                    if (a87Var2.b() && (document = a87Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(a87Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean C3() {
        int i;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0 && B3(I4(i))) {
            return true;
        }
        return false;
    }

    public final void C4(String str) {
        vs9 vs9Var = this.v3;
        a2(vs9Var.p0, vs9Var.r0, vs9Var.s0, vs9Var.u0, str.split("\n", -1));
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                if (a87Var.b() && (document = a87Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(a87Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final a87 D4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document W2 = W2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (W2 != null) {
                a87 a87Var = new a87();
                a87Var.c = true;
                a87Var.a = (byte) 2;
                a87Var.h = W2;
                a87Var.i = W2;
                return a87Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document W22 = W2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (W22 != null) {
                a87 a87Var2 = new a87();
                a87Var2.d = true;
                a87Var2.a = (byte) 2;
                a87Var2.h = W22;
                return a87Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document W23 = W2(pageblockvideo.video_id);
                if (W23 != null) {
                    a87 a87Var3 = new a87();
                    a87Var3.b = true;
                    a87Var3.a = (byte) 2;
                    a87Var3.h = W23;
                    a87Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < W23.attributes.size(); i++) {
                        if (W23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) W23.attributes.get(i);
                            a87Var3.j = tL_documentAttributeVideo.w;
                            a87Var3.k = tL_documentAttributeVideo.h;
                            return a87Var3;
                        }
                    }
                    return a87Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i2 == 0) {
                    photo = null;
                } else {
                    int i3 = 0;
                    loop1: while (true) {
                        if (i3 < this.t3.size()) {
                            for (a87 a87Var4 : V3((vl0) this.t3.get(i3))) {
                                if (a87Var4 != null && (photo = a87Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            TL_iv.RichMessage richMessage = this.s3;
                            if (richMessage != null && (arrayList = richMessage.photos) != null) {
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    TLRPC.Photo photo2 = arrayList.get(i4);
                                    i4++;
                                    photo = photo2;
                                    if (photo != null && photo.id == j) {
                                        break;
                                    }
                                }
                            }
                            HashMap hashMap = fu9.a;
                            synchronized (fu9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) fu9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    a87 a87Var5 = new a87();
                    a87Var5.a = (byte) 2;
                    a87Var5.g = photo;
                    a87Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                    if (y != null) {
                        a87Var5.j = y.w;
                        a87Var5.k = y.h;
                    }
                    return a87Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList E2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                if (a87Var.b() && (photo = a87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(a87Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void E4(vl0 vl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 != null && vl0Var != null && (pageBlock = vl0Var.b) != null) {
            boolean F3 = F3(pageBlock);
            TL_iv.PageBlock pageBlock2 = vl0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock2);
                vl0Var.h = new ArrayList();
                if (k3 != null) {
                    for (int i = 0; i < k3.size(); i++) {
                        a87 D4 = D4((TL_iv.PageBlock) k3.get(i));
                        ArrayList arrayList = vl0Var.h;
                        if (D4 == null) {
                            D4 = new a87();
                        }
                        arrayList.add(D4);
                    }
                    return;
                }
                return;
            }
            a87 D42 = D4(pageBlock2);
            if (D42 != null) {
                vl0Var.g = D42;
            }
        }
    }

    public final ArrayList F2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                    if (a87Var.b() && (photo = a87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(a87Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList F4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vl0 vl0Var = (vl0) obj;
            boolean F3 = F3(vl0Var.b);
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (k3 != null) {
                    int size2 = k3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = k3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        a87 D4 = D4(pageBlock2);
                        if (D4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(D4);
                        }
                    }
                    k3.clear();
                    k3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    vl0Var.h = arrayList4;
                    arrayList2.add(vl0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(vl0Var);
            } else {
                a87 D42 = D4(pageBlock);
                if (D42 != null) {
                    vl0Var.g = D42;
                    arrayList2.add(vl0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void G2() {
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = mu9.g(arrayList);
        K2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        a3(arrayList, mu9.b(g), hashMap);
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.onContentChanged();
            ft9Var.Z();
        }
    }

    public final void G4(int i, int i2, int i3) {
        wq9 editText;
        if (i >= 0) {
            View m = this.f3.m(i);
            if (m instanceof dx9) {
                dx9 dx9Var = (dx9) m;
                if (i2 == 1 && dx9Var.l()) {
                    editText = dx9Var.getAuthorEditText();
                } else {
                    editText = dx9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof qw9) {
                qw9 qw9Var = (qw9) m;
                wq9 n = qw9Var.n(i2);
                if (n == null) {
                    n = qw9Var.n(0);
                }
                if (n != null) {
                    n.Q();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof cq9) {
                wq9 captionEditText = ((cq9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final vl0 H2() {
        int i;
        vl0 I4;
        vl0 U2 = U2();
        if (U2 != null) {
            return U2;
        }
        vs9 vs9Var = this.v3;
        if (vs9Var != null && (i = vs9Var.p0) >= 0 && (I4 = I4(i)) != null) {
            return I4;
        }
        return null;
    }

    public final void H4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof sp9) {
                sp9 sp9Var = (sp9) childAt;
                sp9Var.b.a(sp9Var.a, new gh9(sp9Var, (byte) 3));
            }
        }
        invalidate();
    }

    public final void I2() {
        ArrayList arrayList;
        vs9 vs9Var = this.v3;
        int i = vs9Var.p0;
        int i2 = vs9Var.r0;
        int i3 = vs9Var.s0;
        if (!a2(i, i2, i3, vs9Var.u0, new String[]{""})) {
            if (i > i3) {
                i3 = i;
                i = i3;
            }
            ArrayList arrayList2 = new ArrayList();
            int max = Math.max(0, i);
            while (true) {
                arrayList = this.t3;
                if (max > i3) {
                    break;
                }
                ArrayList arrayList3 = this.x4;
                if (max >= arrayList3.size()) {
                    break;
                }
                vl0 vl0Var = (vl0) arrayList3.get(max);
                if (vl0Var.t == 0 && arrayList.indexOf(vl0Var) >= 0) {
                    arrayList2.add(vl0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.u3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((vl0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                B2();
                a4();
                B4();
                vs9Var.e(false);
                this.g3.O(false);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                post(new ds9(this, (vl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final vl0 I4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                return (vl0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean J2() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            vs9Var.e(false);
            return true;
        } else if (this.q4 == null) {
            return false;
        } else {
            Q2();
            return true;
        }
    }

    public final void J4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new vl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void K2() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null) {
            vs9Var.e(true);
        }
        Q2();
        r3();
        IdentityHashMap identityHashMap = this.h4;
        for (ku9 ku9Var : identityHashMap.values()) {
            ku9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        for (gu9 gu9Var : identityHashMap2.values()) {
            gu9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean K3() {
        int i;
        vl0 I4;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0 && i >= 0 && i < this.x4.size() && vs9Var.q0 == 1 && vs9Var.t0 == 1 && (I4 = I4(i)) != null && dx9.n(I4.b)) {
            return true;
        }
        return false;
    }

    public final View K4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override
    public final boolean L1() {
        return this.b4;
    }

    public final int L2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (B3((vl0) arrayList.get(i3))) {
                i2++;
            } else if (((vl0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean L3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (!vl0Var.i && !B3(vl0Var)) {
                        if (!vl0Var.k.isEmpty() || dx9.n(vl0Var.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final int[] L4() {
        int i;
        ArrayList arrayList = this.t3;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            int indexOf = arrayList.indexOf(I4(vs9Var.p0));
            int indexOf2 = arrayList.indexOf(I4(vs9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        vl0 U2 = U2();
        if (U2 != null) {
            i = arrayList.indexOf(U2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final wq9 M2(int i) {
        if (!B3(I4(i))) {
            return null;
        }
        View K4 = K4(i);
        if (!(K4 instanceof jq9)) {
            return null;
        }
        return ((jq9) K4).getEditText();
    }

    public final boolean M3() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            int i = vs9Var.p0;
            int i2 = vs9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    vl0 I4 = I4(i);
                    if (I4 != null) {
                        if (G3(I4.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final boolean M4() {
        int i;
        int i2;
        int i3;
        int i4;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            if (P3()) {
                int i5 = vs9Var.p0;
                int i6 = vs9Var.q0;
                int i7 = vs9Var.t0;
                int i8 = vs9Var.r0;
                int i9 = vs9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    wq9 Y4 = Y4(i5, i10);
                    if (Y4 != null) {
                        int length = Y4.length();
                        if (i10 == i6) {
                            i3 = i8;
                        } else {
                            i3 = 0;
                        }
                        if (i10 == i7) {
                            i4 = i9;
                        } else {
                            i4 = length;
                        }
                        if (i6 == i7) {
                            i3 = Math.min(i8, i9);
                            i4 = Math.max(i8, i9);
                        }
                        if (Math.max(0, Math.min(i3, length)) < Math.max(0, Math.min(i4, length))) {
                            return true;
                        }
                    }
                }
            } else if (C3()) {
                wq9 M2 = M2(vs9Var.p0);
                if (M2 != null && Math.max(0, Math.min(Math.min(vs9Var.r0, vs9Var.u0), M2.length())) < Math.max(0, Math.min(Math.max(vs9Var.r0, vs9Var.u0), M2.length()))) {
                    return true;
                }
            } else if (A3()) {
                wq9 w2 = w2(vs9Var.p0);
                if (w2 != null) {
                    int i11 = vs9Var.r0;
                    int i12 = vs9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), w2.length())) < Math.max(0, Math.min(Math.max(i11, i12), w2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean K3 = K3();
                int i13 = vs9Var.p0;
                if (K3) {
                    wq9 s4 = s4(i13);
                    if (s4 != null) {
                        int i14 = vs9Var.r0;
                        int i15 = vs9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), s4.length())) < Math.max(0, Math.min(Math.max(i14, i15), s4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = vs9Var.s0;
                    int i17 = vs9Var.r0;
                    int i18 = vs9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.x4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            vl0 I4 = I4(i19);
                            if (I4 != null) {
                                if (I4.t == 0) {
                                    TL_iv.PageBlock pageBlock = I4.b;
                                    if (!E3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int l2 = l2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = l2;
                                }
                                if (Math.max(0, Math.min(i, l2)) < Math.max(0, Math.min(i2, l2))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void N1() {
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.B();
        }
    }

    public final boolean N3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.N3(int, int, int, int, int):boolean");
    }

    public final int[] N4() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null) {
            int i = vs9Var.p0;
            int i2 = vs9Var.s0;
            if (i >= 0 && i2 >= 0) {
                vl0 I4 = I4(i);
                vl0 I42 = I4(i2);
                if (I4 != null && I42 != null) {
                    ArrayList arrayList = this.t3;
                    int indexOf = arrayList.indexOf(I4);
                    int indexOf2 = arrayList.indexOf(I42);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        if (indexOf > indexOf2) {
                            indexOf = indexOf2;
                            indexOf2 = indexOf;
                        }
                        return new int[]{indexOf, indexOf2};
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void O1() {
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.W();
        }
        H4();
    }

    public final boolean O3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            wq9 Y4 = Y4(i2, i9);
            if (Y4 != null) {
                int length = Y4.length();
                if (i9 == i3) {
                    i7 = i4;
                } else {
                    i7 = 0;
                }
                if (i9 == i5) {
                    i8 = i6;
                } else {
                    i8 = length;
                }
                if (i3 == i5) {
                    i7 = Math.min(i4, i6);
                    i8 = Math.max(i4, i6);
                }
                int max = Math.max(0, Math.min(i7, length));
                int max2 = Math.max(0, Math.min(i8, length));
                if (max >= max2) {
                    continue;
                } else if ((Y4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void O4(wq9 wq9Var) {
        wq9Var.d2 = this.r3;
        wq9Var.E(new d92(this, (byte) 4));
    }

    @Override
    public final void P1(cj9 cj9Var) {
        ft9 ft9Var = this.p3;
        if (ft9Var != null && cj9Var != null) {
            View view = cj9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.b4 = ft9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean P3() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            int i = vs9Var.p0;
            int i2 = vs9Var.s0;
            vl0 I4 = I4(i);
            if (i == i2 && I4 != null && (I4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void P4(defpackage.qw9 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.P4(qw9):void");
    }

    @Override
    public final void Q1(cj9 cj9Var) {
        vl0 vl0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (vl0Var != null) {
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            A4(vl0Var);
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            ft9 ft9Var = this.p3;
            if (ft9Var != null) {
                ft9Var.onContentChanged();
            }
        } else if (cj9Var != null) {
            View view = cj9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void Q2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        g16 g16Var = this.r4;
        if (g16Var != null) {
            this.r4 = null;
            g16Var.v();
        }
        qw9 qw9Var = this.q4;
        if (qw9Var != null) {
            LinkedHashSet linkedHashSet = qw9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                qw9Var.w.invalidate();
                qw9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean Q3() {
        gs gsVar = pk7.u1(this.n3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += V3((vl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList d3 = d3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = d3.size() + obj.b;
        for (int i3 = 0; i3 < d3.size(); i3++) {
            xr9.b((TL_iv.PageBlock) d3.get(i3), 1, obj);
        }
        if (obj.a > gsVar.n0.f() || obj.b > gsVar.o0.f() || obj.c > gsVar.p0.f() || obj.d > gsVar.q0.f() || obj.e > gsVar.r0.f()) {
            return false;
        }
        return true;
    }

    public final dx9 Q4() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            int i = vs9Var.p0;
            int i2 = vs9Var.s0;
            vl0 I4 = I4(i);
            if (i == i2 && I4 != null && E3(I4.b)) {
                return y2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void R1(cj9 cj9Var) {
        int b;
        ykc G;
        vl0 vl0Var = null;
        if (cj9Var != null && (b = cj9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof vl0) {
                vl0Var = (vl0) obj;
            }
        }
        this.a4 = vl0Var;
        this.b4 = false;
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.w();
        }
    }

    public final Editable R4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (B3(I4(i))) {
                wq9 M2 = M2(i);
                if (M2 != null) {
                    return M2.getText();
                }
                return null;
            } else if (K3()) {
                wq9 s4 = s4(i);
                if (s4 != null) {
                    return s4.getText();
                }
                return null;
            } else {
                vl0 I4 = I4(i);
                if (I4 != null && E3(I4.b)) {
                    int l2 = l2(i);
                    if (j47.B(i2, i4, l2, 0) < j47.A(i2, i4, l2, 0)) {
                        dx9 y2 = y2(i);
                        if (y2 != null) {
                            return y2.getEditText().getText();
                        }
                        return dx9.z(I4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock S4(defpackage.vl0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.S4(vl0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final wq9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return (wq9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                return ((dx9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] T3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 < size) {
                int length = dx9.y(((vl0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, dx9.y(((vl0) this.V3.get(size2)).b).length()};
            }
        }
    }

    public final boolean T4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.T4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean U1(vl0 vl0Var, vl0 vl0Var2, int i) {
        float f;
        if (E3(vl0Var.b)) {
            TL_iv.PageBlock pageBlock = vl0Var2.b;
            ArrayList arrayList = vl0Var2.k;
            if (E3(pageBlock)) {
                View K1 = K1(vl0Var2);
                if (K1 instanceof dx9) {
                    wq9 editText = ((dx9) K1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = dx9.z(vl0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (G3(vl0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = sy3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        dx9.b(vl0Var.b, editText.getText());
                        vl0Var2.b = vl0Var.b;
                        vl0Var2.c = vl0Var.c;
                        vl0Var2.d = vl0Var.d;
                        vl0Var2.e = vl0Var.e;
                        vl0Var2.f = vl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(vl0Var.k);
                        this.t3.remove(i - 1);
                        B2();
                        B4();
                        k5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final vl0 U2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                if (dx9Var.getEditText().isFocused() || (dx9Var.l() && dx9Var.h.isFocused())) {
                    return dx9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int U3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i3);
                if (B3(vl0Var)) {
                    i2++;
                } else if (vl0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void U4(View view) {
        cj9 W;
        int b;
        if (view != null && this.h3 != null && this.k3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.g3.H(b) >= 0) {
            this.I3 = true;
            vs9 vs9Var = this.v3;
            if (vs9Var.w()) {
                vs9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.h3.s(W);
        }
    }

    public final void V1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.V1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final qw9 V2() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return Y2((wq9) findFocus);
        }
        return null;
    }

    public final void V4(vl0 vl0Var, a87 a87Var, xv6 xv6Var) {
        float f;
        ku9 ku9Var = (ku9) this.h4.remove(a87Var);
        if (ku9Var != null) {
            ku9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        gu9 gu9Var = (gu9) identityHashMap.remove(a87Var);
        if (gu9Var != null) {
            gu9Var.a();
        }
        a87Var.a = (byte) 1;
        a87Var.f = 0.0f;
        gu9 gu9Var2 = new gu9(this.n3, xv6Var, new on9(this, a87Var, vl0Var, false, (byte) 2));
        identityHashMap.put(a87Var, gu9Var2);
        if (!gu9Var2.f && !gu9Var2.h && !gu9Var2.n) {
            gu9Var2.f = true;
            int i = xv6Var.F;
            int i2 = xv6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(xv6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            fsc fscVar = null;
            r4 = null;
            ArrayList arrayList = null;
            fscVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = xv6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                fsc fscVar2 = new fsc();
                fscVar2.a = 0L;
                fscVar2.d = 0.0f;
                long j = 3000;
                fscVar2.b = Math.min(3000L, xv6Var.t);
                while (true) {
                    long j2 = fscVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            fscVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        fscVar2.b = 3000L;
                        break;
                    }
                }
                fscVar2.e = (float) j;
                fscVar2.f = 1;
                fscVar2.g = 0;
                fscVar2.o = xv6Var.I;
                fscVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                fscVar2.r = j;
                fscVar2.n = 30;
                fscVar2.v = j;
                fscVar2.A = xv6Var.o;
                String str = xv6Var.k;
                if (str != null) {
                    fscVar2.B = str;
                    ArrayList arrayList2 = xv6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = xv6Var.q;
                    }
                    fscVar2.G = arrayList;
                } else {
                    fscVar2.B = xv6Var.j;
                    fscVar2.G = xv6Var.p;
                }
                fscVar2.I = true;
                ov6 ov6Var = xv6Var.A;
                if (ov6Var != null) {
                    int i5 = ov6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * ov6Var.e);
                    i2 = (int) (i2 * ov6Var.f);
                }
                float f2 = i;
                float f3 = i2;
                float max = Math.max(f2 / 854.0f, f3 / 854.0f);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                int i7 = (int) (f2 / max);
                int i8 = (int) (f3 / max);
                if (i7 % 16 != 0) {
                    i7 = Math.max(1, Math.round(i7 / 16.0f)) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = Math.max(1, Math.round(i8 / 16.0f)) << 4;
                }
                fscVar2.k = i7;
                fscVar2.h = i7;
                fscVar2.l = i8;
                fscVar2.i = i8;
                fscVar2.m = -1;
                fscVar2.t = true;
                fscVar2.c = 0L;
                fscVar = fscVar2;
            }
            gu9Var2.d = fscVar;
            if (fscVar != null && fscVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(uf4.B(4), "rich_anim_" + hqa.p() + ".mp4").getAbsolutePath();
                gu9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                fc7 fc7Var = new fc7(gu9Var2.a, tL_message, null, false, false);
                gu9Var2.c = fc7Var;
                fc7Var.r0 = gu9Var2.d;
                xw7 f4 = xw7.f(gu9Var2.a);
                f4.a(gu9Var2, xw7.c2);
                f4.a(gu9Var2, xw7.d2);
                f4.a(gu9Var2, xw7.e2);
                MediaController.y().e0(gu9Var2.c, false, false, false);
                return;
            }
            gu9Var2.b();
        }
    }

    public final TLRPC.Document W2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.t3.size(); i3++) {
            for (a87 a87Var : V3((vl0) this.t3.get(i3))) {
                if (a87Var != null && (document = a87Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.s3;
        if (richMessage != null && (arrayList = richMessage.documents) != null) {
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.Document document3 = arrayList.get(i2);
                i2++;
                TLRPC.Document document4 = document3;
                if (document4 != null && document4.id == j) {
                    return document4;
                }
            }
        }
        HashMap hashMap = fu9.a;
        synchronized (fu9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) fu9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void W4(vl0 vl0Var, a87 a87Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        ku9 ku9Var = (ku9) identityHashMap.remove(a87Var);
        if (ku9Var != null) {
            ku9Var.b();
        }
        ku9 ku9Var2 = new ku9(this.n3, str, z, i, i2, i3, new us9(this, a87Var, vl0Var));
        identityHashMap.put(a87Var, ku9Var2);
        ku9Var2.d();
    }

    public final void X1(vl0 vl0Var, xv6 xv6Var) {
        TL_iv.PageBlock pageblockvideo;
        ht9 ht9Var;
        if (vl0Var != null && H3(vl0Var.b)) {
            String str = xv6Var.h;
            if (str == null) {
                str = xv6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                a87 Y3 = Y3(xv6Var, str2);
                boolean c = gu9.c(xv6Var);
                if (!xv6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (F3(vl0Var.b)) {
                    k3(vl0Var.b).add(pageblockvideo);
                    ArrayList arrayList = vl0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        vl0Var.h = arrayList;
                    }
                    arrayList.add(Y3);
                } else {
                    a87 a87Var = vl0Var.g;
                    if (a87Var != null && a87Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = vl0Var.b.caption;
                        bq9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(vl0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        vl0Var.h = arrayList3;
                        arrayList3.add(vl0Var.g);
                        vl0Var.h.add(Y3);
                        vl0Var.g = null;
                        vl0Var.b = pageblockcollage;
                    } else {
                        vl0Var.b = pageblockvideo;
                        vl0Var.g = Y3;
                    }
                }
                this.g3.O(false);
                w4(vl0Var);
                if (c) {
                    V4(vl0Var, Y3, xv6Var);
                    ht9Var = this;
                } else {
                    ht9Var = this;
                    ht9Var.W4(vl0Var, Y3, str2, xv6Var.b, xv6Var.F, xv6Var.G, xv6Var.E);
                }
                wr9 wr9Var2 = ht9Var.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                ht9Var.p3.onContentChanged();
            }
        }
    }

    public final int X2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!vl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    vl0 vl0Var2 = (vl0) arrayList.get(i5);
                    if (B3(vl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) vl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (vl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (!I3(pageBlock) || p3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
                        return i;
                    }
                } else {
                    continue;
                }
            }
            i += i2;
        }
        return -1;
    }

    public final Editable X4(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            return ((dx9) K1).getEditText().getText();
        }
        return dx9.z(vl0Var.b);
    }

    public final void Y1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            TL_iv.RichMessage richMessage2 = this.s3;
            if (richMessage2 == null) {
                this.s3 = richMessage;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                if (arrayList2 != null) {
                    richMessage2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null) {
                    this.s3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            a3(arrayList4, richMessage.blocks, this.u3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    E4((vl0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.t3;
                int size = arrayList5.size();
                vl0 U2 = U2();
                if (U2 != null && (indexOf = arrayList5.indexOf(U2)) >= 0) {
                    TL_iv.PageBlock pageBlock = U2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && dx9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                a4();
                B4();
                this.g3.O(false);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                ft9 ft9Var = this.p3;
                if (ft9Var != null) {
                    ft9Var.onContentChanged();
                }
            }
        }
    }

    public final wq9 Y4(int i, int i2) {
        View K4 = K4(i);
        if (!(K4 instanceof qw9)) {
            return null;
        }
        return ((qw9) K4).n(i2);
    }

    public final vl0 Z1(vl0 vl0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            vl0 vl0Var2 = (vl0) arrayList.get(i2);
            if (vl0Var2.t != 0) {
                return vl0Var2;
            }
            return null;
        }
        return null;
    }

    public final void Z2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                dx9Var.f.L();
                dx9Var.h.L();
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).getEditText().L();
            }
        }
    }

    public final vl0 Z3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (!vl0Var.i) {
                    if (vl0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = vl0Var.b;
                        if (I3(pageBlock) && !p3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return vl0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean a2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.a2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void a4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (!vl0Var.k.isEmpty() && dx9.n(vl0Var.b)) {
                    long a = fq9.a();
                    TL_iv.RichText h = dx9.h(vl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.u3.put(Long.valueOf(a), h);
                    }
                    vl0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = vl0Var.b.text;
                    vl0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void b2() {
        dx9 dx9Var;
        vl0 vl0Var;
        ax9 ax9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof dx9) && (vl0Var = (dx9Var = (dx9) childAt).y) != null && (ax9Var = dx9Var.E) != null) {
                dx9Var.d(vl0Var, ax9Var, dx9Var.F);
            }
        }
    }

    public final void b4(vl0 vl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        vl0Var2.k.addAll(vl0Var.k);
        arrayList.add(indexOf + 1, vl0Var2);
        B4();
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        post(new ds9(this, vl0Var2, (byte) 24));
    }

    public final void b5() {
        boolean z;
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 < arrayList.size() && i <= i2) {
                    wr9 wr9Var = this.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    if (L3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            vl0 vl0Var = (vl0) arrayList.get(i3);
                            boolean z2 = vl0Var.i;
                            ArrayList arrayList2 = vl0Var.k;
                            if (!z2 && !B3(vl0Var)) {
                                if (dx9.n(vl0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = vl0Var.b.text;
                                    vl0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    ho4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = fq9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            vl0 vl0Var2 = (vl0) arrayList.get(i4);
                            boolean z3 = vl0Var2.i;
                            ArrayList arrayList3 = vl0Var2.k;
                            if (!z3 && !B3(vl0Var2)) {
                                if (dx9.n(vl0Var2.b)) {
                                    long a2 = fq9.a();
                                    TL_iv.RichText h = dx9.h(vl0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.u3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = vl0Var2.b.text;
                                    vl0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    B2();
                    a4();
                    B4();
                    vs9 vs9Var = this.v3;
                    if (vs9Var != null && vs9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vl0 vl0Var3 = (vl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    vl0 vl0Var4 = (vl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.g3.O(false);
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    if (z) {
                        post(new za9(this, vl0Var3, vl0Var4, (byte) 7));
                    } else {
                        post(new ds9(this, vl0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean c2(int i, int i2) {
        vs9 vs9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] T3 = T3(max);
            int[] T32 = T3(max2);
            vl0 vl0Var = (vl0) this.V3.get(T3[0]);
            if (T3[0] != T32[0] && max != max2) {
                View K1 = K1(vl0Var);
                View K12 = K1(this.V3.get(T32[0]));
                if ((K1 instanceof dx9) && (K12 instanceof dx9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        vs9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        vs9Var.W(i3, dx9.y(((vl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    dx9 dx9Var = (dx9) K1;
                    int length = dx9Var.getEditText().length();
                    if (T3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!vs9Var.i0(dx9Var, 0, T3[1], length)) {
                        dx9Var.A();
                        return true;
                    }
                    vs9Var.a0(0, T32[1], (dx9) K12);
                    return true;
                }
            } else {
                View K13 = K1(vl0Var);
                if (K13 instanceof dx9) {
                    dx9 dx9Var2 = (dx9) K13;
                    dx9Var2.A();
                    wq9 editText = dx9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(T3[1], length2), Math.min(T32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList c3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        ht9 ht9Var;
        int i4;
        int i5;
        ht9 ht9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            vl0 vl0Var = (vl0) arrayList2.get(i6);
            boolean z3 = vl0Var.i;
            ArrayList arrayList3 = vl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    vl0 vl0Var2 = (vl0) arrayList2.get(i7);
                    if (vl0Var2.k.size() <= i3 || ((Long) vl0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> c3 = this.c3(i6, i7, i3 + 1, true);
                if (c3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (c3.size() == 1 && (c3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (c3.get(0).text != null) {
                            textempty = c3.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = c3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (B3(vl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int U3 = this.U3(i6);
                pageblockdetails.blocks = this.c3(i6 + 1, Math.min(U3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = U3 + 1;
            } else {
                int i8 = vl0Var.c;
                if (i8 <= 0) {
                    N2(vl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    ht9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (vl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        ht9Var = this;
                    } else {
                        z2 = false;
                        ht9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock n2 = ht9Var.n2(i6, i8, i4, i5, z2, iArr);
                    ht9Var2 = ht9Var;
                    if (n2 != null) {
                        arrayList.add(n2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = ht9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) o40.h(1, arrayList))) {
                ho4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean c4(defpackage.vl0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.c4(vl0, boolean):boolean");
    }

    public final void c5(defpackage.vl0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.c5(vl0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void d2() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList arrayList6 = this.t3;
            if (i8 < arrayList6.size()) {
                vl0 vl0Var = (vl0) arrayList6.get(i8);
                ArrayList arrayList7 = vl0Var.j;
                ArrayList arrayList8 = vl0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (vl0Var.i) {
                    if (!arrayList.isEmpty()) {
                        ho4.v(1, arrayList);
                    }
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                    i6 = i7;
                } else {
                    for (int i10 = i7; i10 < arrayList8.size(); i10++) {
                        ((Long) arrayList8.get(i10)).getClass();
                        arrayList7.add(new Object());
                    }
                    for (int i11 = i7; i11 < arrayList.size(); i11++) {
                        arrayList7.add((fq9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, vl0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (vl0Var.d > 0) {
                            i = 1;
                        } else {
                            i = i7;
                        }
                        while (arrayList2.size() > max) {
                            arrayList2.remove(arrayList2.size() - 1);
                            arrayList3.remove(arrayList3.size() - 1);
                            arrayList4.remove(arrayList4.size() - 1);
                            arrayList5.remove(arrayList5.size() - 1);
                        }
                        int i12 = 1;
                        while (i12 <= max) {
                            int i13 = i12 - 1;
                            if (i12 == max) {
                                i3 = i7;
                                i2 = i9;
                            } else {
                                i2 = i7;
                                i3 = i2;
                            }
                            if (i13 < arrayList2.size()) {
                                i4 = i9;
                            } else {
                                i4 = i3;
                            }
                            if (i4 != 0 && i2 != 0) {
                                i5 = i9;
                                if (((Boolean) arrayList3.get(i13)).booleanValue() != i) {
                                    i4 = i3;
                                }
                            } else {
                                i5 = i9;
                            }
                            if (i4 == 0) {
                                while (arrayList2.size() > i13) {
                                    arrayList2.remove(arrayList2.size() - 1);
                                    arrayList3.remove(arrayList3.size() - 1);
                                    arrayList4.remove(arrayList4.size() - 1);
                                    arrayList5.remove(arrayList5.size() - 1);
                                }
                                arrayList2.add(Long.valueOf(fq9.a()));
                                if (i2 != 0) {
                                    z = i;
                                } else {
                                    z = i3;
                                }
                                arrayList3.add(Boolean.valueOf(z));
                                arrayList4.add(Integer.valueOf(i3));
                                arrayList5.add(0L);
                            }
                            ((Long) arrayList2.get(i13)).getClass();
                            if (i2 != 0) {
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && I3(vl0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(vl0Var.a));
                                }
                                arrayList7.add(new Object());
                            } else {
                                ((Boolean) arrayList3.get(i13)).getClass();
                                arrayList7.add(new Object());
                            }
                            i12++;
                            i7 = i3;
                            i9 = i5;
                        }
                    }
                    i6 = i7;
                    if (B3(vl0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) vl0Var.b).open;
                        fq9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (dx9.n(vl0Var.b)) {
                        fq9.a();
                        arrayList7.add(new Object());
                    }
                }
                i8++;
                i7 = i6;
            } else {
                return;
            }
        }
    }

    public final ArrayList d3() {
        return c3(0, this.t3.size(), 0, false);
    }

    public final boolean d4(defpackage.vl0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.d4(vl0, boolean):boolean");
    }

    public final boolean d5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.d5():boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        vl0 vl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        vl0 vl0Var2;
        vl0 vl0Var3;
        float f;
        vl0 vl0Var4;
        boolean z;
        vl0 vl0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.x4;
                if (i4 >= childCount) {
                    break;
                }
                int U = RecyclerView.U(getChildAt(i4));
                if (U >= 0 && U < arrayList.size()) {
                    vl0Var5 = (vl0) arrayList.get(U);
                } else {
                    vl0Var5 = null;
                }
                if (vl0Var5 != null) {
                    ArrayList arrayList3 = vl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    yl9 yl9Var = new yl9(this);
                    this.y4 = yl9Var;
                    yl9Var.a(null, null, null, this.o3, 1);
                    mcf.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    vl0 vl0Var6 = null;
                    vl0 vl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                vl0Var = (vl0) arrayList.get(U2);
                            } else {
                                vl0Var = null;
                            }
                            if (vl0Var != null) {
                                ArrayList arrayList4 = vl0Var.k;
                                if (i6 < arrayList4.size()) {
                                    l = (Long) arrayList4.get(i6);
                                    i = childCount;
                                    view = childAt;
                                }
                            }
                            i = childCount;
                            view = childAt;
                            l = null;
                        } else {
                            i = childCount;
                            l = null;
                            vl0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int t4 = t4(i6, vl0Var6, true);
                            l2 = l;
                            int t42 = t4(i6, vl0Var7, false);
                            if (f4 - f2 <= bm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = bm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = bm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = j47.x(16.0f, getWidth(), M);
                                if (x - M2 > bm.M(8.0f)) {
                                    float floor = (float) Math.floor(hqa.V0 / 3.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(M2, t4 + f2, x, f4 - t42);
                                    vl0Var2 = vl0Var6;
                                    vl0Var3 = vl0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            vl0Var2 = vl0Var6;
                            vl0Var3 = vl0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            vl0Var2 = vl0Var6;
                            vl0Var3 = vl0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                vl0Var4 = vl0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                vl0Var4 = vl0Var2;
                                z = z2;
                            }
                            if (vl0Var != null && vl0Var == this.a4) {
                                z2 = z;
                                f3 = f;
                            } else {
                                float y = view.getY();
                                float height = view.getHeight() + y;
                                if (y < f2) {
                                    f2 = y;
                                }
                                if (height > f4) {
                                    f4 = height;
                                }
                                f3 = Math.min(f, view.getAlpha());
                                z2 = z;
                            }
                            vl0Var7 = vl0Var;
                        } else {
                            vl0Var7 = vl0Var3;
                            f3 = f;
                            vl0Var4 = vl0Var2;
                        }
                        i7++;
                        vl0Var6 = vl0Var4;
                        childCount = i;
                        i6 = i2;
                        i5 = i3;
                        arrayList = arrayList2;
                    }
                    i6++;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e2(fc7 fc7Var) {
        TLRPC.Document I0;
        String str;
        if (fc7Var != null && (I0 = fc7Var.I0()) != null) {
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            vl0 vl0Var = new vl0(pageblockaudio, 0, 0);
            a87 a87Var = new a87();
            vl0Var.g = a87Var;
            a87Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = fc7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                a87 a87Var2 = vl0Var.g;
                a87Var2.i = I0;
                a87Var2.e = str;
                a87Var2.a = (byte) 1;
                a87Var2.f = 0.0f;
            } else {
                a87Var.h = I0;
                a87Var.i = I0;
                a87Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            y3(vl0Var);
            if (z) {
                a87 a87Var3 = vl0Var.g;
                String str2 = a87Var3.e;
                IdentityHashMap identityHashMap = this.h4;
                ku9 ku9Var = (ku9) identityHashMap.remove(a87Var3);
                if (ku9Var != null) {
                    ku9Var.b();
                }
                ku9 ku9Var2 = new ku9(this.n3, str2, I0, new ts9(this, a87Var3, vl0Var));
                identityHashMap.put(a87Var3, ku9Var2);
                ku9Var2.d();
            }
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final boolean e3() {
        vl0 vl0Var;
        ArrayList arrayList = this.t3;
        if (arrayList.isEmpty()) {
            vl0Var = null;
        } else {
            vl0Var = (vl0) o40.h(1, arrayList);
        }
        if (vl0Var != null && !I3(vl0Var.b) && !vl0Var.i && !B3(vl0Var) && !O2(vl0Var.b)) {
            if (!(K1(vl0Var) instanceof dx9)) {
                return false;
            }
            i3(vl0Var);
            return true;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(vl0Var2);
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        post(new ds9(this, vl0Var2, (byte) 20));
        return true;
    }

    public final void e4() {
        if (this.Q3) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.h();
        }
        this.p3.r();
        x4();
    }

    public final boolean e5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.e5(android.view.View, float, float):boolean");
    }

    public final void f2(String str) {
        String str2;
        int i;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            TLRPC.TL_document tL_document = new TLRPC.TL_document();
            tL_document.id = 0L;
            tL_document.dc_id = 0;
            tL_document.size = file.length();
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            if (lastIndexOf >= 0 && (i = lastIndexOf + 1) < name.length()) {
                str2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(i).toLowerCase());
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "application/octet-stream";
            }
            tL_document.mime_type = str2;
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = name;
            tL_document.attributes.add(tL_documentAttributeFilename);
            g2(tL_document, str);
        }
    }

    public final void f3(vl0 vl0Var, boolean z) {
        int i;
        View K1 = K1(vl0Var);
        if (K1 instanceof iw9) {
            wq9 wq9Var = ((iw9) K1).r;
            wq9Var.P();
            if (z) {
                i = wq9Var.length();
            } else {
                i = 0;
            }
            wq9Var.setSelection(i);
            return;
        }
        g3(vl0Var, z);
    }

    public final void f4() {
        int length;
        int B;
        int A;
        int length2;
        int B2;
        int A2;
        int length3;
        int B3;
        int A3;
        int length4;
        int B4;
        int A5;
        wq9 Y4;
        int length5;
        int B5;
        int A6;
        boolean P3 = P3();
        vs9 vs9Var = this.v3;
        if (P3) {
            int i = vs9Var.p0;
            int i2 = vs9Var.q0;
            if (i2 == vs9Var.t0 && (Y4 = Y4(i, i2)) != null && (B5 = j47.B(vs9Var.r0, vs9Var.u0, (length5 = Y4.length()), 0)) < (A6 = j47.A(vs9Var.r0, vs9Var.u0, length5, 0))) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (fx9.h(Y4.getText(), B5, A6)) {
                    fx9.n(Y4.getText(), B5, A6);
                    Y4.f();
                    o4(i, i2);
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    x4();
                }
                Y4.V1 = B5;
                Y4.W1 = A6;
                Y4.D();
            }
        } else if (C3()) {
            int i3 = vs9Var.p0;
            wq9 M2 = M2(i3);
            if (M2 != null && (B4 = j47.B(vs9Var.r0, vs9Var.u0, (length4 = M2.length()), 0)) < (A5 = j47.A(vs9Var.r0, vs9Var.u0, length4, 0))) {
                wr9 wr9Var3 = this.R3;
                if (wr9Var3 != null) {
                    wr9Var3.d();
                }
                if (fx9.h(M2.getText(), B4, A5)) {
                    fx9.n(M2.getText(), B4, A5);
                    M2.f();
                    m4(i3);
                    wr9 wr9Var4 = this.R3;
                    if (wr9Var4 != null) {
                        wr9Var4.h();
                    }
                    x4();
                }
                M2.V1 = B4;
                M2.W1 = A5;
                M2.D();
            }
        } else if (A3()) {
            int i4 = vs9Var.p0;
            wq9 w2 = w2(i4);
            if (w2 != null && (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = w2.length()), 0)) < (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                wr9 wr9Var5 = this.R3;
                if (wr9Var5 != null) {
                    wr9Var5.d();
                }
                if (fx9.h(w2.getText(), B3, A3)) {
                    fx9.n(w2.getText(), B3, A3);
                    w2.f();
                    l4(i4);
                    wr9 wr9Var6 = this.R3;
                    if (wr9Var6 != null) {
                        wr9Var6.h();
                    }
                    x4();
                }
                w2.V1 = B3;
                w2.W1 = A3;
                w2.D();
            }
        } else if (K3()) {
            int i5 = vs9Var.p0;
            wq9 s4 = s4(i5);
            if (s4 != null && (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = s4.length()), 0)) < (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                wr9 wr9Var7 = this.R3;
                if (wr9Var7 != null) {
                    wr9Var7.d();
                }
                if (fx9.h(s4.getText(), B2, A2)) {
                    fx9.n(s4.getText(), B2, A2);
                    s4.f();
                    n4(i5);
                    wr9 wr9Var8 = this.R3;
                    if (wr9Var8 != null) {
                        wr9Var8.h();
                    }
                    x4();
                }
                s4.V1 = B2;
                s4.W1 = A2;
                s4.D();
            }
        } else {
            dx9 Q4 = Q4();
            if (Q4 == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = Q4.getEditText().length()), 0)) >= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                return;
            }
            wr9 wr9Var9 = this.R3;
            if (wr9Var9 != null) {
                wr9Var9.d();
            }
            if (fx9.h(Q4.getEditText().getText(), B, A)) {
                fx9.n(Q4.getEditText().getText(), B, A);
                Q4.getEditText().f();
                Q4.w();
                wr9 wr9Var10 = this.R3;
                if (wr9Var10 != null) {
                    wr9Var10.h();
                }
                x4();
            }
            wq9 editText = Q4.getEditText();
            editText.V1 = B;
            editText.W1 = A;
            Q4.getEditText().D();
        }
    }

    public final void f5(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.t3;
            if (arrayList.indexOf(vl0Var2) >= 0 && !B3(vl0Var2) && !vl0Var2.i) {
                TL_iv.PageBlock pageBlock2 = vl0Var2.b;
                if (pageBlock != pageBlock2 && E3(pageBlock2) && E3(pageBlock)) {
                    dx9 y2 = y2(arrayList.indexOf(vl0Var2));
                    if (y2 != null) {
                        z3 = y2.getEditText().getText();
                    } else {
                        z3 = dx9.z(vl0Var2.b);
                    }
                    dx9.b(pageBlock, z3);
                    TL_iv.RichText h = dx9.h(vl0Var2.b);
                    if (h != null && dx9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                c5(vl0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void g2(TLRPC.Document document, String str) {
        if (document != null) {
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            vl0 vl0Var = new vl0(pageblockdocument, 0, 0);
            a87 a87Var = new a87();
            vl0Var.g = a87Var;
            a87Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && xr1.u(str)) {
                    a87 a87Var2 = vl0Var.g;
                    a87Var2.h = document;
                    a87Var2.e = str;
                    a87Var2.a = (byte) 1;
                    a87Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                a87Var.h = document;
                a87Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            y3(vl0Var);
            if (z) {
                a87 a87Var3 = vl0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                ku9 ku9Var = (ku9) identityHashMap.remove(a87Var3);
                if (ku9Var != null) {
                    ku9Var.b();
                }
                ku9 ku9Var2 = new ku9(this.n3, str, document, new ss9(this, a87Var3, vl0Var, str));
                identityHashMap.put(a87Var3, ku9Var2);
                ku9Var2.d();
            }
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void g3(vl0 vl0Var, boolean z) {
        View K1 = K1(vl0Var);
        if (K1 instanceof qw9) {
            qw9 qw9Var = (qw9) K1;
            wq9 wq9Var = qw9Var.r;
            pvb pvbVar = qw9Var.G;
            if (pvbVar != null) {
                if (!z) {
                    wq9Var.P();
                    wq9Var.setSelection(0);
                    return;
                } else if (!pvbVar.g.isEmpty()) {
                    tw9 m = qw9Var.w.m((TL_iv.pageTableCell) o40.h(1, qw9Var.G.g));
                    if (m != null) {
                        wq9 wq9Var2 = m.a;
                        wq9Var2.P();
                        wq9Var2.setSelection(wq9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (K1 instanceof dx9)) {
            dx9 dx9Var = (dx9) K1;
            if (dx9Var.l()) {
                dx9Var.f();
                return;
            }
        }
        wq9 W3 = W3(K1);
        if (W3 == null) {
            h3(vl0Var);
            return;
        }
        W3.P();
        if (z) {
            W3.setSelection(W3.length());
        }
    }

    public final void g4(int i) {
        int i2;
        wr9 wr9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int B;
        int A;
        boolean z2;
        int i7;
        int length2;
        int B2;
        int A2;
        boolean z3;
        int i8;
        int length3;
        int B3;
        int A3;
        boolean z4;
        int i9;
        wr9 wr9Var2;
        int i10;
        int i11;
        int i12;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            boolean P3 = P3();
            ft9 ft9Var = this.p3;
            int i13 = 0;
            if (P3) {
                int i14 = vs9Var.p0;
                int i15 = vs9Var.q0;
                int i16 = vs9Var.t0;
                int i17 = vs9Var.r0;
                int i18 = vs9Var.u0;
                boolean O3 = O3(i, i14, i15, i17, i16, i18);
                if (!O3) {
                    i9 = A2(i);
                } else {
                    i9 = 0;
                }
                wr9 wr9Var3 = this.R3;
                if (wr9Var3 != null) {
                    wr9Var3.d();
                }
                this.Q3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    wq9 Y4 = Y4(i14, i19);
                    if (Y4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = Y4.length();
                        if (i19 == i15) {
                            i10 = i17;
                        } else {
                            i10 = 0;
                        }
                        if (i19 == i16) {
                            i11 = i18;
                        } else {
                            i11 = length4;
                        }
                        if (i15 == i16) {
                            i10 = Math.min(i17, i18);
                            i11 = Math.max(i17, i18);
                        }
                        int i20 = i10;
                        i12 = i15;
                        int max = Math.max(0, Math.min(i20, length4));
                        int max2 = Math.max(0, Math.min(i11, length4));
                        if (max < max2) {
                            if (!O3) {
                                if (i9 != 0) {
                                    Y4.b(i9, max, max2);
                                }
                                Y4.a(i, max, max2);
                            } else {
                                Y4.b(i, max, max2);
                            }
                            Y4.f();
                            Y4.requestLayout();
                            o4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.Q3 = false;
                if (z5 && (wr9Var2 = this.R3) != null) {
                    wr9Var2.h();
                }
                ft9Var.r();
                if (z5) {
                    x4();
                }
            } else if (C3()) {
                int i21 = vs9Var.p0;
                wq9 M2 = M2(i21);
                if (M2 != null && (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = M2.length()), 0)) < (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                    if ((M2.c(B3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wr9 wr9Var4 = this.R3;
                    if (wr9Var4 != null) {
                        wr9Var4.d();
                    }
                    this.Q3 = true;
                    if (z4) {
                        int A22 = A2(i);
                        if (A22 != 0) {
                            M2.b(A22, B3, A3);
                        }
                        M2.a(i, B3, A3);
                    } else {
                        M2.b(i, B3, A3);
                    }
                    this.Q3 = false;
                    m4(i21);
                    M2.f();
                    M2.requestLayout();
                    wr9 wr9Var5 = this.R3;
                    if (wr9Var5 != null) {
                        wr9Var5.h();
                    }
                    ft9Var.r();
                    x4();
                }
            } else if (A3()) {
                int i22 = vs9Var.p0;
                wq9 w2 = w2(i22);
                if (w2 != null && (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = w2.length()), 0)) < (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                    if ((w2.c(B2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = A2(i);
                    } else {
                        i8 = 0;
                    }
                    wr9 wr9Var6 = this.R3;
                    if (wr9Var6 != null) {
                        wr9Var6.d();
                    }
                    this.Q3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            w2.b(i8, B2, A2);
                        }
                        w2.a(i, B2, A2);
                    } else {
                        w2.b(i, B2, A2);
                    }
                    w2.f();
                    w2.requestLayout();
                    l4(i22);
                    this.Q3 = false;
                    wr9 wr9Var7 = this.R3;
                    if (wr9Var7 != null) {
                        wr9Var7.h();
                    }
                    ft9Var.r();
                    x4();
                }
            } else {
                boolean K3 = K3();
                int i23 = vs9Var.p0;
                if (K3) {
                    wq9 s4 = s4(i23);
                    if (s4 != null && (B = j47.B(vs9Var.r0, vs9Var.u0, (length = s4.length()), 0)) < (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                        if ((s4.c(B, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = A2(i);
                        } else {
                            i7 = 0;
                        }
                        wr9 wr9Var8 = this.R3;
                        if (wr9Var8 != null) {
                            wr9Var8.d();
                        }
                        this.Q3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                s4.b(i7, B, A);
                            }
                            s4.a(i, B, A);
                        } else {
                            s4.b(i, B, A);
                        }
                        s4.f();
                        s4.requestLayout();
                        n4(i23);
                        this.Q3 = false;
                        wr9 wr9Var9 = this.R3;
                        if (wr9Var9 != null) {
                            wr9Var9.h();
                        }
                        ft9Var.r();
                        x4();
                        return;
                    }
                    return;
                }
                int i24 = vs9Var.s0;
                int i25 = vs9Var.r0;
                int i26 = vs9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.x4.size()) {
                    int i27 = i;
                    boolean N3 = N3(i27, i23, i25, i24, i26);
                    boolean z6 = !N3;
                    if (!N3) {
                        i2 = A2(i27);
                    } else {
                        i2 = 0;
                    }
                    wr9 wr9Var10 = this.R3;
                    if (wr9Var10 != null) {
                        wr9Var10.d();
                    }
                    this.Q3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        vl0 I4 = I4(i28);
                        if (I4 != null) {
                            TL_iv.PageBlock pageBlock = I4.b;
                            if (E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int l2 = l2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = l2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, l2));
                                int max4 = Math.max(i13, Math.min(i5, l2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    dx9 y2 = y2(i28);
                                    if (y2 != null) {
                                        hq4 styleDelegate = y2.getStyleDelegate();
                                        if (!N3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        y2.getEditText().f();
                                        y2.getEditText().requestLayout();
                                        y2.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(dx9.z(I4.b));
                                        if (!N3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            fx9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        fx9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        dx9.b(I4.b, spannableStringBuilder);
                                    }
                                    z7 = true;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                }
                            }
                        }
                        i3 = i2;
                        z = z7;
                        z7 = z;
                        i28++;
                        i27 = i;
                        i2 = i3;
                        i13 = 0;
                    }
                    boolean z8 = z7;
                    this.Q3 = i13;
                    if (z8 && (wr9Var = this.R3) != null) {
                        wr9Var.h();
                    }
                    ft9Var.r();
                    if (z8) {
                        x4();
                    }
                }
            }
        }
    }

    public final void g5(vl0 vl0Var, TL_iv.PageBlock pageBlock) {
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        f5(vl0Var2, pageBlock, vl0Var2.c, vl0Var2.d, vl0Var2.e, vl0Var2.f);
    }

    public wq9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return (wq9) findFocus;
        }
        return null;
    }

    public wt9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public qyb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(Uri uri) {
        boolean contains;
        if (uri != null) {
            vl0 vl0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            String str2 = str;
            if (str2 != null) {
                contains = str2.startsWith("video");
            } else {
                contains = uri.toString().contains("video");
            }
            boolean z = contains;
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.b(new x85(this, uri, z, str2, i, vl0Var));
        }
    }

    public final void h3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            ((dx9) K1).A();
        } else if (K1 instanceof jq9) {
            ((jq9) K1).d.P();
        }
    }

    public final void h4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.h4(android.view.View):void");
    }

    public final void h5(vl0 vl0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        if (i == 0) {
            f5(vl0Var2, vl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, vl0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, vl0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = vl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && vl0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        f5(vl0Var2, pageBlock, max, i2, z, z2);
    }

    public final void i2(xv6 xv6Var) {
        TL_iv.PageBlock pageblockvideo;
        ht9 ht9Var;
        String str = xv6Var.h;
        if (str == null) {
            str = xv6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        boolean c = gu9.c(xv6Var);
        if (!xv6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        vl0 vl0Var = new vl0(pageblockvideo, 0, 0);
        vl0Var.g = Y3(xv6Var, str2);
        y3(vl0Var);
        a87 a87Var = vl0Var.g;
        if (c) {
            V4(vl0Var, a87Var, xv6Var);
            ht9Var = this;
        } else {
            ht9Var = this;
            ht9Var.W4(vl0Var, a87Var, str2, xv6Var.b, xv6Var.F, xv6Var.G, xv6Var.E);
        }
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ht9Var.p3.onContentChanged();
    }

    public final void i3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.A();
            wq9 editText = dx9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (K1 instanceof jq9) {
            jq9 jq9Var = (jq9) K1;
            jq9Var.d.P();
            wq9 editText2 = jq9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void i4() {
        int length;
        int B;
        int A;
        int length2;
        int B2;
        int A2;
        int length3;
        int B3;
        int A3;
        int length4;
        int B4;
        int A5;
        wq9 Y4;
        int length5;
        int B5;
        int A6;
        boolean P3 = P3();
        ft9 ft9Var = this.p3;
        vs9 vs9Var = this.v3;
        if (P3) {
            int i = vs9Var.p0;
            int i2 = vs9Var.q0;
            if (i2 == vs9Var.t0 && (Y4 = Y4(i, i2)) != null && (B5 = j47.B(vs9Var.r0, vs9Var.u0, (length5 = Y4.length()), 0)) < (A6 = j47.A(vs9Var.r0, vs9Var.u0, length5, 0))) {
                boolean h = fx9.h(Y4.getText(), B5, A6);
                wr9 wr9Var = this.R3;
                if (h) {
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    fx9.n(Y4.getText(), B5, A6);
                    Y4.f();
                    o4(i, i2);
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    ft9Var.r();
                    x4();
                    return;
                }
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (fx9.g(Y4.getText(), B5, A6)) {
                    fx9.m(Y4.getText(), B5, A6);
                    Y4.f();
                    o4(i, i2);
                    wr9 wr9Var3 = this.R3;
                    if (wr9Var3 != null) {
                        wr9Var3.h();
                    }
                    x4();
                }
                Y4.V1 = B5;
                Y4.W1 = A6;
                s3(false);
                O4(Y4);
            }
        } else if (C3()) {
            int i3 = vs9Var.p0;
            wq9 M2 = M2(i3);
            if (M2 != null && (B4 = j47.B(vs9Var.r0, vs9Var.u0, (length4 = M2.length()), 0)) < (A5 = j47.A(vs9Var.r0, vs9Var.u0, length4, 0))) {
                boolean h2 = fx9.h(M2.getText(), B4, A5);
                wr9 wr9Var4 = this.R3;
                if (h2) {
                    if (wr9Var4 != null) {
                        wr9Var4.d();
                    }
                    fx9.n(M2.getText(), B4, A5);
                    M2.f();
                    m4(i3);
                    wr9 wr9Var5 = this.R3;
                    if (wr9Var5 != null) {
                        wr9Var5.h();
                    }
                    ft9Var.r();
                    x4();
                    return;
                }
                if (wr9Var4 != null) {
                    wr9Var4.d();
                }
                if (fx9.g(M2.getText(), B4, A5)) {
                    fx9.m(M2.getText(), B4, A5);
                    M2.f();
                    m4(i3);
                    wr9 wr9Var6 = this.R3;
                    if (wr9Var6 != null) {
                        wr9Var6.h();
                    }
                    x4();
                }
                M2.V1 = B4;
                M2.W1 = A5;
                s3(false);
                O4(M2);
            }
        } else if (A3()) {
            int i4 = vs9Var.p0;
            wq9 w2 = w2(i4);
            if (w2 != null && (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = w2.length()), 0)) < (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                boolean h3 = fx9.h(w2.getText(), B3, A3);
                wr9 wr9Var7 = this.R3;
                if (h3) {
                    if (wr9Var7 != null) {
                        wr9Var7.d();
                    }
                    fx9.n(w2.getText(), B3, A3);
                    w2.f();
                    l4(i4);
                    wr9 wr9Var8 = this.R3;
                    if (wr9Var8 != null) {
                        wr9Var8.h();
                    }
                    ft9Var.r();
                    x4();
                    return;
                }
                if (wr9Var7 != null) {
                    wr9Var7.d();
                }
                if (fx9.g(w2.getText(), B3, A3)) {
                    fx9.m(w2.getText(), B3, A3);
                    w2.f();
                    l4(i4);
                    wr9 wr9Var9 = this.R3;
                    if (wr9Var9 != null) {
                        wr9Var9.h();
                    }
                    x4();
                }
                w2.V1 = B3;
                w2.W1 = A3;
                s3(false);
                O4(w2);
            }
        } else if (K3()) {
            int i5 = vs9Var.p0;
            wq9 s4 = s4(i5);
            if (s4 != null && (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = s4.length()), 0)) < (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                boolean h4 = fx9.h(s4.getText(), B2, A2);
                wr9 wr9Var10 = this.R3;
                if (h4) {
                    if (wr9Var10 != null) {
                        wr9Var10.d();
                    }
                    fx9.n(s4.getText(), B2, A2);
                    s4.f();
                    n4(i5);
                    wr9 wr9Var11 = this.R3;
                    if (wr9Var11 != null) {
                        wr9Var11.h();
                    }
                    ft9Var.r();
                    x4();
                    return;
                }
                if (wr9Var10 != null) {
                    wr9Var10.d();
                }
                if (fx9.g(s4.getText(), B2, A2)) {
                    fx9.m(s4.getText(), B2, A2);
                    s4.f();
                    n4(i5);
                    wr9 wr9Var12 = this.R3;
                    if (wr9Var12 != null) {
                        wr9Var12.h();
                    }
                    x4();
                }
                s4.V1 = B2;
                s4.W1 = A2;
                s3(false);
                O4(s4);
            }
        } else {
            dx9 Q4 = Q4();
            if (Q4 == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = Q4.getEditText().length()), 0)) >= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = fx9.h(Q4.getEditText().getText(), B, A);
            wr9 wr9Var13 = this.R3;
            if (h5) {
                if (wr9Var13 != null) {
                    wr9Var13.d();
                }
                fx9.n(Q4.getEditText().getText(), B, A);
                Q4.getEditText().f();
                Q4.w();
                wr9 wr9Var14 = this.R3;
                if (wr9Var14 != null) {
                    wr9Var14.h();
                }
                ft9Var.r();
                x4();
                return;
            }
            if (wr9Var13 != null) {
                wr9Var13.d();
            }
            if (fx9.g(Q4.getEditText().getText(), B, A)) {
                fx9.m(Q4.getEditText().getText(), B, A);
                Q4.getEditText().f();
                Q4.w();
                wr9 wr9Var15 = this.R3;
                if (wr9Var15 != null) {
                    wr9Var15.h();
                }
                x4();
            }
            wq9 editText = Q4.getEditText();
            editText.V1 = B;
            editText.W1 = A;
            s3(false);
            O4(Q4.getEditText());
        }
    }

    public final vl0 i5() {
        vs9 vs9Var;
        int i;
        vl0 U2 = U2();
        if (U2 == null && (vs9Var = this.v3) != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0) {
            return I4(i);
        }
        return U2;
    }

    public final void j2(qw9 qw9Var) {
        qw9 qw9Var2 = this.q4;
        if (qw9Var2 != null && qw9Var2 != qw9Var) {
            LinkedHashSet linkedHashSet = qw9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                qw9Var2.w.invalidate();
                qw9Var2.v();
            }
        }
        this.q4 = qw9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        qw9Var.setCellSelectionListener(this.u4);
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            vs9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void j3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.A();
            dx9Var.getEditText().setSelection(0);
        } else if (K1 instanceof jq9) {
            jq9 jq9Var = (jq9) K1;
            jq9Var.d.P();
            jq9Var.getEditText().setSelection(0);
        }
    }

    public final void j4() {
        wq9 editText;
        Runnable zr9Var;
        int length;
        final int B;
        final int A;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            if (P3()) {
                int i = vs9Var.p0;
                int i2 = vs9Var.q0;
                if (i2 == vs9Var.t0) {
                    editText = Y4(i, i2);
                    zr9Var = new gs9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (C3()) {
                int i3 = vs9Var.p0;
                editText = M2(i3);
                zr9Var = new yr9(this, i3, (byte) 0);
            } else if (A3()) {
                int i4 = vs9Var.p0;
                editText = w2(i4);
                zr9Var = new yr9(this, i4, (byte) 1);
            } else if (K3()) {
                int i5 = vs9Var.p0;
                editText = s4(i5);
                zr9Var = new yr9(this, i5, (byte) 2);
            } else {
                dx9 Q4 = Q4();
                if (Q4 != null) {
                    editText = Q4.getEditText();
                    zr9Var = new zr9(Q4, (byte) 0);
                } else {
                    return;
                }
            }
            final wq9 wq9Var = editText;
            final Runnable runnable = zr9Var;
            if (wq9Var != null && (B = j47.B(vs9Var.r0, vs9Var.u0, (length = wq9Var.length()), 0)) <= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                Editable text = wq9Var.getText();
                int i6 = lt6.h;
                String str = null;
                if (text != null) {
                    lt6[] lt6VarArr = (lt6[]) text.getSpans(B, A, lt6.class);
                    if (lt6VarArr.length > 0) {
                        str = lt6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = wq9Var.getText().subSequence(B, A).toString();
                }
                final float M = bm.M(hqa.T0 + 4);
                int i7 = p0c.A6;
                k0c k0cVar = this.o3;
                final int u0 = p0c.u0(i7, k0cVar);
                l92.p0(getContext(), str, new cqc() {
                    @Override
                    public final void a(Object obj) {
                        lt6 a;
                        String str2 = (String) obj;
                        ht9 ht9Var = ht9.this;
                        ht9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = lt6.a(str2, u0, M)) == null) {
                            return;
                        }
                        wr9 wr9Var = ht9Var.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                        }
                        vs9 vs9Var2 = ht9Var.v3;
                        if (vs9Var2 != null) {
                            vs9Var2.e(false);
                        }
                        wq9 wq9Var2 = wq9Var;
                        wq9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = wq9Var2.getText();
                        int max = Math.max(0, Math.min(B, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        wr9 wr9Var2 = ht9Var.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        ht9Var.p3.onContentChanged();
                        int min = Math.min(max + 1, wq9Var2.length());
                        wq9Var2.P();
                        ht9Var.post(new ks9(wq9Var2, min, (byte) 3));
                    }
                }, k0cVar);
            }
        }
    }

    public final void j5(float f, float f2) {
        TL_iv.pageTableCell o;
        qw9 qw9Var = this.q4;
        if (this.J3 && qw9Var != null && this.F3 == qw9Var && (o = qw9Var.o((int) ((f - qw9Var.getLeft()) - getLeft()), (int) ((f2 - qw9Var.getTop()) - getTop()))) != null && o != this.M3) {
            this.M3 = o;
            qw9Var.y(this.L3, o);
        }
    }

    public final ys9 k2() {
        int i;
        int i2;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && !K3()) {
            vl0 I4 = I4(vs9Var.p0);
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(I4);
            int indexOf2 = arrayList.indexOf(I4(vs9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    vl0 vl0Var = (vl0) arrayList.get(i3);
                    if (vl0Var.i || B3(vl0Var)) {
                        return null;
                    }
                }
                return new ys9(this, i, i2, vs9Var.r0, vs9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void k4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.k4():void");
    }

    public final void k5() {
        dx9 dx9Var;
        vl0 vl0Var;
        ax9 ax9Var;
        li9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof dx9) && (vl0Var = (dx9Var = (dx9) childAt).y) != null && (ax9Var = dx9Var.E) != null) {
                dx9Var.d(vl0Var, ax9Var, dx9Var.F);
            }
        }
        post(new es9(this, itemAnimator, (byte) 0));
    }

    public final int l2(int i) {
        wq9 M2 = M2(i);
        if (M2 != null) {
            return M2.length();
        }
        dx9 y2 = y2(i);
        if (y2 != null) {
            return y2.getEditText().length();
        }
        vl0 I4 = I4(i);
        if (I4 == null) {
            return 0;
        }
        return dx9.y(I4.b).length();
    }

    public final boolean l3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.l3(android.view.KeyEvent):boolean");
    }

    public final void l4(int i) {
        View K4 = K4(i);
        if (K4 instanceof cq9) {
            ((cq9) K4).b();
        }
    }

    public final void l5(vl0 vl0Var, String str) {
        vl0 vl0Var2;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    wr9 wr9Var = this.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    dx9 y2 = y2(this.t3.indexOf(vl0Var));
                    if (y2 != null && (vl0Var2 = y2.y) != null) {
                        y2.J(vl0Var2.b, true);
                        y2.I = null;
                        y2.B();
                    }
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage m2() {
        if (o3()) {
            ArrayList<TL_iv.PageBlock> d3 = d3();
            if (d3.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = d3;
            richMessage.photos = F2();
            richMessage.documents = C2();
            return richMessage;
        }
        return null;
    }

    public final boolean m3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.m3(android.view.MotionEvent):boolean");
    }

    public final void m4(int i) {
        vl0 I4 = I4(i);
        wq9 M2 = M2(i);
        if (B3(I4) && M2 != null) {
            ((TL_iv.pageBlockDetails) I4.b).title = fx9.f(M2.getText());
        }
    }

    public final TL_iv.PageBlock n2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        vl0 vl0Var;
        TL_iv.RichText richText2;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            pageblockorderedlist = new TL_iv.pageBlockOrderedList();
            pageblocklist = null;
        } else {
            pageblocklist = new TL_iv.pageBlockList();
            pageblockorderedlist = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            ht9 ht9Var = this;
            ArrayList arrayList2 = ht9Var.t3;
            vl0 vl0Var2 = (vl0) arrayList2.get(i9);
            if (vl0Var2.k.size() > i8 || (i5 = vl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (vl0Var2.d > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean I3 = I3(vl0Var2.b);
            if (!I3) {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                if (pageBlock == null) {
                    richText = null;
                } else {
                    richText = pageBlock.text;
                }
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            } else {
                richText = null;
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (I3) {
                N2(vl0Var2, arrayList3);
            }
            while (i11 < i7) {
                vl0 vl0Var3 = (vl0) arrayList2.get(i11);
                if (vl0Var3.k.size() > i8) {
                    break;
                }
                vl0Var = vl0Var2;
                int i12 = vl0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (I3(vl0Var3.b)) {
                            N2(vl0Var3, arrayList3);
                            i11++;
                            vl0Var2 = vl0Var;
                        }
                    } else {
                        if (vl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        ht9 ht9Var2 = ht9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock n2 = ht9Var2.n2(i6, i12, i7, i8, z2, iArr2);
                        if (n2 != null) {
                            arrayList.add(n2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        ht9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        vl0Var2 = vl0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            vl0Var = vl0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!I3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = xr1.q(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = vl0Var.e;
                    tL_pageListOrderedItemText.checked = vl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = vl0Var.e;
                    tL_pageListItemText.checked = vl0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!I3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = xr1.q(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = vl0Var.e;
                        tL_pageListOrderedItemBlocks.checked = vl0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = vl0Var.e;
                        tL_pageListItemBlocks.checked = vl0Var.f;
                        pageblocklist.items.add(tL_pageListItemBlocks);
                    }
                } else {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                }
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!pageblockorderedlist.items.isEmpty()) {
                return pageblockorderedlist;
            }
        } else if (!pageblocklist.items.isEmpty()) {
            return pageblocklist;
        }
        return null;
    }

    public final boolean n3(defpackage.qw9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.n3(qw9, int, int):boolean");
    }

    public final void n4(int i) {
        View K4 = K4(i);
        if (K4 instanceof dx9) {
            ((dx9) K4).v();
        }
    }

    public final void n5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.n5(java.lang.CharSequence):void");
    }

    public final boolean o2() {
        wq9 editText;
        int length;
        int B;
        int A;
        Editable text;
        vt9[] vt9VarArr;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && vs9Var.p0 == vs9Var.s0) {
            if (P3()) {
                int i = vs9Var.p0;
                int i2 = vs9Var.q0;
                if (i2 == vs9Var.t0) {
                    editText = Y4(i, i2);
                    if (editText != null && (B = j47.B(vs9Var.r0, vs9Var.u0, (length = editText.length()), 0)) < (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && B < A) {
                            for (vt9 vt9Var : (vt9[]) text.getSpans(B, A, vt9.class)) {
                                if (text.getSpanStart(vt9Var) >= A || text.getSpanEnd(vt9Var) <= B) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(vs9Var.p0);
                } else if (A3()) {
                    editText = w2(vs9Var.p0);
                } else if (K3()) {
                    editText = s4(vs9Var.p0);
                } else {
                    dx9 Q4 = Q4();
                    if (Q4 != null) {
                        editText = Q4.getEditText();
                    }
                }
                if (editText != null) {
                    text = editText.getText();
                    return text == null ? true : true;
                }
            }
        }
        return false;
    }

    public final boolean o3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.o3():boolean");
    }

    public final void o4(int i, int i2) {
        tw9 m;
        View K4 = K4(i);
        if (K4 instanceof qw9) {
            qw9 qw9Var = (qw9) K4;
            if (i2 == 0) {
                qw9Var.w();
                return;
            }
            TL_iv.pageTableCell g = qw9Var.g(i2);
            if (g != null && (m = qw9Var.getGrid().m(g)) != null) {
                pvb.d(g, m.a.getText());
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        View I;
        int i5 = i4 - i2;
        int i6 = this.S3;
        if (i6 > 0 && i5 < i6) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            if (findFocus == null) {
                I = null;
            } else {
                I = I(findFocus);
            }
            if (I != null) {
                int M = (bm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new yr9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2() {
        int[] N4 = N4();
        if (N4 == null) {
            return q2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (q2((vl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean q2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (vl0Var != null && (indexOf = (arrayList = this.t3).indexOf(vl0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            vl0 vl0Var2 = (vl0) arrayList.get(indexOf);
            if (vl0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !r2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((vl0) arrayList.get(indexOf - 1)).c < vl0Var2.c) {
                return false;
            }
            if (t3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (a87 a87Var : V3((vl0) arrayList.get(i))) {
                if (a87Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void q4(wq9 wq9Var) {
        if (wq9Var == null) {
            return;
        }
        wq9Var.d2 = this.r3;
        wq9Var.setInlineButtonContext(this.n3);
        wq9Var.setInlineButtonClickListener(new is9(this));
    }

    public final boolean r2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size() && I3(((vl0) arrayList.get(i)).b) && ((vl0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                dx9Var.f.m();
                dx9Var.h.m();
            } else if (childAt instanceof qw9) {
                qw9 qw9Var = (qw9) childAt;
                sw9 sw9Var = qw9Var.w;
                qw9Var.r.m();
                for (int i2 = 0; i2 < sw9Var.getChildCount(); i2++) {
                    View childAt2 = sw9Var.getChildAt(i2);
                    if (childAt2 instanceof tw9) {
                        ((tw9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).getEditText().m();
            }
        }
    }

    public final int r4(int i) {
        Layout layout;
        View K4 = K4(i);
        if (!(K4 instanceof dx9) || (layout = ((dx9) K4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean s2() {
        int[] N4 = N4();
        if (N4 == null) {
            return t2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (t2((vl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void s3(boolean z) {
        vs9 vs9Var = this.v3;
        if (vs9Var != null) {
            if (z) {
                vs9Var.e(false);
            } else {
                bm.r(vs9Var.m0);
                vs9Var.t();
            }
        }
        if (z) {
            Z2();
        } else {
            r3();
        }
    }

    public final wq9 s4(int i) {
        View K4 = K4(i);
        if (K4 instanceof dx9) {
            return ((dx9) K4).getAuthorEditText();
        }
        return null;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(fc7 fc7Var) {
        this.q3 = fc7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        a3(arrayList, mu9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((vl0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final boolean t2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (vl0Var == null || (indexOf = (arrayList = this.t3).indexOf(vl0Var)) < 0 || vl0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((vl0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean t3(int i) {
        if (((vl0) this.t3.get(i)).c + 1 <= pk7.u1(this.n3).n4.p0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean u2() {
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            if (wr9Var.e || !wr9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u3(int i, boolean z, boolean z2) {
        boolean z3;
        vl0 vl0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                vl0 vl0Var2 = (vl0) arrayList.get(i);
                if (z) {
                    if (vl0Var2.c > 0) {
                        x2(i);
                        return true;
                    }
                } else if (vl0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = vl0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || r2(i)) && t3(i)) {
                        if (i > 0) {
                            vl0Var = (vl0) arrayList.get(i - 1);
                        } else {
                            vl0Var = null;
                        }
                        if (z3) {
                            vl0Var2.c = 1;
                            if (vl0Var != null && vl0Var.d > 0) {
                                i3 = 1;
                            }
                            vl0Var2.d = i3;
                            return true;
                        }
                        vl0Var2.c = vl0Var.c;
                        if (vl0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        vl0Var2.d = i2;
                        vl0Var2.e = false;
                        vl0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((vl0) arrayList.get(i - 1)).c >= vl0Var2.c)) && t3(i)) {
                    vl0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void v2(vl0 vl0Var, a87 a87Var) {
        ft9 ft9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (a87Var == null) {
            for (a87 a87Var2 : V3(vl0Var)) {
                ku9 ku9Var = (ku9) identityHashMap2.remove(a87Var2);
                if (ku9Var != null) {
                    ku9Var.b();
                }
                gu9 gu9Var = (gu9) identityHashMap.remove(a87Var2);
                if (gu9Var != null) {
                    gu9Var.a();
                }
            }
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(vl0Var);
            if (indexOf >= 0) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                arrayList.remove(indexOf);
                this.g3.O(true);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
            }
            ft9Var.onContentChanged();
            return;
        }
        ku9 ku9Var2 = (ku9) identityHashMap2.remove(a87Var);
        if (ku9Var2 != null) {
            ku9Var2.b();
        }
        gu9 gu9Var2 = (gu9) identityHashMap.remove(a87Var);
        if (gu9Var2 != null) {
            gu9Var2.a();
        }
        wr9 wr9Var3 = this.R3;
        if (wr9Var3 != null) {
            wr9Var3.d();
        }
        z4(vl0Var, a87Var);
        wr9 wr9Var4 = this.R3;
        if (wr9Var4 != null) {
            wr9Var4.h();
        }
        ft9Var.onContentChanged();
    }

    public final void v3(boolean z) {
        vl0 H2;
        int[] N4 = N4();
        if (N4 != null) {
            int i = N4[0];
            int i2 = N4[1];
            if (i == i2) {
                H2 = (vl0) this.t3.get(i);
            } else {
                v4(i, i2, z);
                return;
            }
        } else {
            H2 = H2();
        }
        if (H2 != null) {
            d4(H2, z);
        }
    }

    public final boolean v4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (u3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (vl0Var.c >= 1 && (i == 0 || ((vl0) arrayList.get(i - 1)).c < vl0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (u3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    B4();
                    if (findFocus() instanceof wq9) {
                        b2();
                    } else {
                        this.g3.O(false);
                    }
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final wq9 w2(int i) {
        View K4 = K4(i);
        if (K4 instanceof cq9) {
            return ((cq9) K4).getCaptionEditText();
        }
        return null;
    }

    public final void w3(vl0 vl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = vl0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.u3.containsKey(l))) {
                vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                vl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    vl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = hw9.b;
                ykc M = ykc.M(hw9.class);
                M.H = vl0Var2;
                M.I = this.n4;
                arrayList2.add(M);
                this.x4.add(vl0Var2);
            }
        }
    }

    public final void w4(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof eu9) {
            eu9 eu9Var = (eu9) K1;
            ArrayList arrayList = eu9Var.E;
            if (eu9Var.a != null) {
                eu9Var.p();
                if (eu9Var.a0 >= arrayList.size()) {
                    eu9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                eu9Var.q(false);
                eu9Var.requestLayout();
                eu9Var.invalidate();
            }
        }
    }

    public final void x2(int i) {
        vl0 vl0Var;
        int i2;
        ArrayList arrayList = this.t3;
        vl0 vl0Var2 = (vl0) arrayList.get(i);
        int i3 = vl0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            vl0Var2.c = i4;
            if (i4 == 0) {
                vl0Var2.d = 0;
                vl0Var2.e = false;
                vl0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (vl0Var = (vl0) arrayList.get(i)).c) > i3) {
                    vl0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void x3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.x3():void");
    }

    public final void x4() {
        post(new d92(this, (byte) 3));
    }

    public final dx9 y2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (!(m instanceof dx9)) {
            return null;
        }
        return (dx9) m;
    }

    public final void y3(defpackage.vl0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht9.y3(vl0):void");
    }

    public final void y4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            vl0 vl0Var = (vl0) arrayList.get(max);
            if (vl0Var.c > 0) {
                View K1 = K1(vl0Var);
                if (K1 instanceof dx9) {
                    ((dx9) K1).F();
                }
            }
        }
    }

    public final void z2() {
        K2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new wr9(this.w4);
        J4();
        this.R3.j();
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.Z();
        }
    }

    public final void z4(vl0 vl0Var, a87 a87Var) {
        int i;
        if (vl0Var == null) {
            return;
        }
        if (F3(vl0Var.b)) {
            ArrayList k3 = k3(vl0Var.b);
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(a87Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                vl0Var.h.remove(i);
                if (k3 != null && i < k3.size()) {
                    k3.remove(i);
                }
            }
            if (vl0Var.h.isEmpty()) {
                A4(vl0Var);
                return;
            }
            int size = vl0Var.h.size();
            jmc jmcVar = this.g3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = vl0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) k3.get(0);
                vl0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                vl0Var.g = (a87) vl0Var.h.get(0);
                vl0Var.h = null;
                jmcVar.O(true);
                w4(vl0Var);
                return;
            }
            jmcVar.O(true);
            w4(vl0Var);
            return;
        }
        A4(vl0Var);
    }
}
