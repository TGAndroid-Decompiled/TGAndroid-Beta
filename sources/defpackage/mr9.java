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
public final class mr9 extends akc {
    public static final ArrayList B4 = new ArrayList();
    public int A3;
    public int A4;
    public boolean B3;
    public float C3;
    public float D3;
    public float E3;
    public float F3;
    public View G3;
    public i92 H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public boolean L3;
    public TL_iv.pageTableCell M3;
    public TL_iv.pageTableCell N3;
    public long O3;
    public float P3;
    public float Q3;
    public boolean R3;
    public aq9 S3;
    public int T3;
    public bp9 U3;
    public final k92 V3;
    public ArrayList W3;
    public int X3;
    public int Y3;
    public int Z3;
    public boolean a4;
    public wl0 b4;
    public boolean c4;
    public final er9 d4;
    public final mq9 e4;
    public final fr9 f4;
    public final gr9 g4;
    public final hr9 h4;
    public final IdentityHashMap i4;
    public final IdentityHashMap j4;
    public wl0 k4;
    public wl0 l4;
    public final ir9 m4;
    public final sq9 n4;
    public final int o3;
    public final tq9 o4;
    public final cyb p3;
    public final uq9 p4;
    public final kr9 q3;
    public final vq9 q4;
    public db7 r3;
    public wu9 r4;
    public boolean s3;
    public v06 s4;
    public TL_iv.RichMessage t3;
    public int t4;
    public final ArrayList u3;
    public int u4;
    public final HashMap v3;
    public final nq9 v4;
    public final ar9 w3;
    public final wq9 w4;
    public final uwb x3;
    public final c09 x4;
    public int y3;
    public final ArrayList y4;
    public int z3;
    public ck9 z4;

    public mr9(Context context, int i, cyb cybVar, kr9 kr9Var) {
        super(context, i, 0, false, new ir8(r2, (byte) 14), new wn9(r2, (byte) 3), null, cybVar);
        this.s3 = true;
        this.u3 = new ArrayList();
        this.v3 = new HashMap();
        this.y3 = -1;
        this.z3 = -1;
        this.A3 = 0;
        this.V3 = new k92(this, (byte) 3);
        this.a4 = true;
        this.d4 = new er9(this);
        this.e4 = new mq9(this);
        this.f4 = new fr9(this);
        this.g4 = new gr9(this);
        this.h4 = new hr9(this);
        this.i4 = new IdentityHashMap();
        this.j4 = new IdentityHashMap();
        this.m4 = new ir9(this);
        this.n4 = new sq9(this);
        this.o4 = new tq9(this);
        this.p4 = new uq9(this);
        this.q4 = new vq9(this);
        this.t4 = -1;
        this.u4 = -1;
        this.v4 = new nq9(this);
        this.w4 = new wq9(this);
        c09 c09Var = new c09(this, (byte) 7);
        this.x4 = c09Var;
        this.y4 = new ArrayList();
        this.A4 = -1;
        mr9[] mr9VarArr = {this};
        this.o3 = i;
        this.p3 = cybVar;
        this.q3 = kr9Var;
        this.h3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new ir8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        G1(true);
        ar9 ar9Var = new ar9(this, kr9Var);
        this.w3 = ar9Var;
        ar9Var.Q(this);
        ar9Var.z0 = this.g3;
        uwb m = ar9Var.m(context);
        this.x3 = m;
        bm.E2(m);
        ar9Var.D = new cr9(this, kr9Var);
        k(new ok1(this, kr9Var, (byte) 11));
        this.S3 = new aq9(c09Var);
    }

    public static boolean A3(wl0 wl0Var) {
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !jv9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if (!H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !E3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean I3(wl0 wl0Var) {
        if (wl0Var != null && !wl0Var.i && !A3(wl0Var) && (wl0Var.b instanceof TL_iv.pageBlockParagraph) && wl0Var.c == 0 && wl0Var.d == 0 && !wl0Var.e && wl0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void M2(wl0 wl0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            x67 x67Var = wl0Var.g;
            if (x67Var != null && x67Var.b()) {
                TL_iv.PageBlock pageBlock2 = wl0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        wl0Var.b.caption.text = new TL_iv.textEmpty();
                        wl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(wl0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            x67 x67Var2 = wl0Var.g;
            if (x67Var2 != null && x67Var2.b()) {
                TL_iv.PageBlock pageBlock3 = wl0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        wl0Var.b.caption.text = new TL_iv.textEmpty();
                        wl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(wl0Var.b);
                }
            }
        } else {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock4 = wl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock4);
                List U3 = U3(wl0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; j3 != null && i3 < j3.size() && i3 < U3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i3);
                    if (((x67) U3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            go9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (wl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = wl0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = wl0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    go9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                x67 x67Var3 = wl0Var.g;
                if (x67Var3 != null && x67Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = wl0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            wl0Var.b.caption.text = new TL_iv.textEmpty();
                            wl0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(wl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                x67 x67Var4 = wl0Var.g;
                if (x67Var4 != null && (document = x67Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (x67Var4 != null && x67Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = wl0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        go9.d(pageBlock7);
                        arrayList.add(wl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = ds9.N;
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
                    arrayList.add(wl0Var.b);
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
                                    jtb.c(pagetablecell, "");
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
                if (Y4(pageblocktable)) {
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

    public static boolean N2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void O2(TL_iv.PageBlock pageBlock) {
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

    public static void Q2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            V1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            wl0 wl0Var = new wl0(pageBlock, i, i2);
                            wl0Var.e = z2;
                            wl0Var.f = z3;
                            arrayList.add(wl0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new wl0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        V1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    R2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            V1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock Q3(wl0 wl0Var, x67 x67Var) {
        int i;
        boolean E3 = E3(wl0Var.b);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock);
            ArrayList arrayList = wl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(x67Var);
            } else {
                i = -1;
            }
            if (i >= 0 && j3 != null && i < j3.size()) {
                return (TL_iv.PageBlock) j3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void R2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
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
                    V1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    Q2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
                V1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                Q2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void R3(defpackage.mr9[] r20, java.util.ArrayList r21, defpackage.vjc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.R3(mr9[], java.util.ArrayList, vjc):void");
    }

    public static List U3(wl0 wl0Var) {
        if (wl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(wl0Var.b)) {
            ArrayList arrayList = wl0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        x67 x67Var = wl0Var.g;
        if (x67Var != null) {
            return Collections.singletonList(x67Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        wl0 wl0Var = new wl0(pageblockparagraph, i, i2);
        wl0Var.e = z;
        wl0Var.f = z2;
        arrayList.add(wl0Var);
    }

    public static bp9 V3(View view) {
        if (view instanceof jv9) {
            return ((jv9) view).getEditText();
        }
        if (view instanceof ho9) {
            return ((ho9) view).getCaptionEditText();
        }
        if (view instanceof oo9) {
            return ((oo9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock W3(TL_iv.PageBlock pageBlock) {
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

    public static wu9 X2(bp9 bp9Var) {
        for (ViewParent parent = bp9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wu9) {
                return (wu9) parent;
            }
        }
        return null;
    }

    public static x67 X3(wu6 wu6Var, String str) {
        boolean z;
        int i;
        x67 x67Var = new x67();
        x67Var.b = wu6Var.b;
        x67Var.e = str;
        x67Var.j = wu6Var.F;
        x67Var.k = wu6Var.G;
        String str2 = wu6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = wu6Var.J;
        }
        x67Var.l = i;
        if (!z) {
            i2 = wu6Var.K;
        }
        x67Var.m = i2;
        x67Var.a = (byte) 1;
        x67Var.f = 0.0f;
        return x67Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(lv9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!jtb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void Z2(ArrayList arrayList, ArrayList arrayList2, Map map) {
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
                        arrayList.add(new wl0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        Z2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        wl0 wl0Var = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        wl0Var.i = true;
                        arrayList.add(wl0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = ko9.a();
                        Z2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((wl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new wl0(pageBlock, 0, 0));
                    }
                } else {
                    R2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout Z4(wu9 wu9Var, boolean z) {
        int i;
        zu9 m;
        jtb model = wu9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : wu9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (jtb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = wu9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return wu9Var;
    }

    public static ArrayList a3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        Z2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList j3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] l5(wu9 wu9Var) {
        int i;
        int i2;
        jtb jtbVar = wu9Var.G;
        if (jtbVar != null) {
            i = jtbVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            bp9 n = wu9Var.n(i);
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

    public static boolean o3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !G3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean o4(bp9 bp9Var, float f, float f2) {
        int[] iArr;
        if (bp9Var != null && bp9Var.getVisibility() == 0) {
            bp9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= bp9Var.getWidth() && f4 <= bp9Var.getHeight()) {
                int offsetForPosition = bp9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                bp9Var.Q();
                bp9Var.setSelection(Math.max(0, Math.min(offsetForPosition, bp9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, wl0 wl0Var, boolean z) {
        int i2;
        if (wl0Var == null) {
            return bm.M(2.0f);
        }
        if (z) {
            i2 = wl0Var.l;
        } else {
            i2 = wl0Var.m;
        }
        int size = wl0Var.k.size() - i2;
        return ss9.x(16.0f, Math.max(0, i - size), bm.M(2.0f));
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jv9) {
                ((jv9) childAt).setLocked(z);
            } else if (childAt instanceof wu9) {
                ((wu9) childAt).setLocked(z);
            } else if (childAt instanceof ho9) {
                ((ho9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof oo9) {
                ((oo9) childAt).setLocked(z);
            } else if (childAt instanceof so9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(wl0 wl0Var, wl0 wl0Var2) {
        ArrayList arrayList = wl0Var.k;
        int i = 0;
        if (wl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = wl0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public static boolean y3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int z2(int i) {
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

    public final boolean A2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            boolean z = wl0Var.i;
            ArrayList arrayList2 = wl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new h11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wl0 wl0Var2 = (wl0) arrayList.get(i3);
            ArrayList arrayList3 = wl0Var2.k;
            if (arrayList3.size() == 1 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = wl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.v3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    wl0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void A4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                wl0 wl0Var = (wl0) arrayList.get(i);
                if (wl0Var.c > 0 && wl0Var.d > 0 && !H3(wl0Var.b)) {
                    int i2 = wl0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        wl0 wl0Var2 = (wl0) arrayList.get(i4);
                        int i5 = wl0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !H3(wl0Var2.b)) {
                            if (wl0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    wl0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList B2() {
        TLRPC.Document document;
        x67 x67Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u3;
            if (i < arrayList2.size()) {
                wl0 wl0Var = (wl0) arrayList2.get(i);
                if ((wl0Var.b instanceof TL_iv.pageBlockDocument) && (x67Var = wl0Var.g) != null && x67Var.b() && (document2 = wl0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) wl0Var.b).document_id = document2.id;
                }
                for (x67 x67Var2 : U3(wl0Var)) {
                    if (x67Var2.b() && (document = x67Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(x67Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean B3() {
        int i;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w() && (i = ar9Var.p0) == ar9Var.s0 && A3(H4(i))) {
            return true;
        }
        return false;
    }

    public final void B4(String str) {
        ar9 ar9Var = this.w3;
        Z1(ar9Var.p0, ar9Var.r0, ar9Var.s0, ar9Var.u0, str.split("\n", -1));
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (x67 x67Var : U3((wl0) arrayList2.get(i))) {
                if (x67Var.b() && (document = x67Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(x67Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final x67 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                x67 x67Var = new x67();
                x67Var.c = true;
                x67Var.a = (byte) 2;
                x67Var.h = V2;
                x67Var.i = V2;
                return x67Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                x67 x67Var2 = new x67();
                x67Var2.d = true;
                x67Var2.a = (byte) 2;
                x67Var2.h = V22;
                return x67Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    x67 x67Var3 = new x67();
                    x67Var3.b = true;
                    x67Var3.a = (byte) 2;
                    x67Var3.h = V23;
                    x67Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            x67Var3.j = tL_documentAttributeVideo.w;
                            x67Var3.k = tL_documentAttributeVideo.h;
                            return x67Var3;
                        }
                    }
                    return x67Var3;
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
                        if (i3 < this.u3.size()) {
                            for (x67 x67Var4 : U3((wl0) this.u3.get(i3))) {
                                if (x67Var4 != null && (photo = x67Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            TL_iv.RichMessage richMessage = this.t3;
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
                            HashMap hashMap = ks9.a;
                            synchronized (ks9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) ks9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    x67 x67Var5 = new x67();
                    x67Var5.a = (byte) 2;
                    x67Var5.g = photo;
                    x67Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
                    if (x != null) {
                        x67Var5.j = x.w;
                        x67Var5.k = x.h;
                    }
                    return x67Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (x67 x67Var : U3((wl0) arrayList2.get(i))) {
                if (x67Var.b() && (photo = x67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(x67Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(wl0 wl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.t3 != null && wl0Var != null && (pageBlock = wl0Var.b) != null) {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock2 = wl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock2);
                wl0Var.h = new ArrayList();
                if (j3 != null) {
                    for (int i = 0; i < j3.size(); i++) {
                        x67 C4 = C4((TL_iv.PageBlock) j3.get(i));
                        ArrayList arrayList = wl0Var.h;
                        if (C4 == null) {
                            C4 = new x67();
                        }
                        arrayList.add(C4);
                    }
                    return;
                }
                return;
            }
            x67 C42 = C4(pageBlock2);
            if (C42 != null) {
                wl0Var.g = C42;
            }
        }
    }

    public final ArrayList E2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u3;
            if (i < arrayList2.size()) {
                for (x67 x67Var : U3((wl0) arrayList2.get(i))) {
                    if (x67Var.b() && (photo = x67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(x67Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList E4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wl0 wl0Var = (wl0) obj;
            boolean E3 = E3(wl0Var.b);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (j3 != null) {
                    int size2 = j3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = j3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        x67 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    wl0Var.h = arrayList4;
                    arrayList2.add(wl0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(wl0Var);
            } else {
                x67 C42 = C4(pageBlock);
                if (C42 != null) {
                    wl0Var.g = C42;
                    arrayList2.add(wl0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void F2() {
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            aq9Var.h();
        }
        ArrayList arrayList = this.u3;
        SpannableStringBuilder g = rs9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.v3;
        hashMap.clear();
        this.t3 = null;
        Z2(arrayList, rs9.b(g), hashMap);
        this.h3.O(false);
        aq9 aq9Var2 = this.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        kr9 kr9Var = this.q3;
        if (kr9Var != null) {
            kr9Var.onContentChanged();
            kr9Var.H();
        }
    }

    public final void F4(int i, int i2, int i3) {
        bp9 editText;
        if (i >= 0) {
            View m = this.g3.m(i);
            if (m instanceof jv9) {
                jv9 jv9Var = (jv9) m;
                if (i2 == 1 && jv9Var.l()) {
                    editText = jv9Var.getAuthorEditText();
                } else {
                    editText = jv9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof wu9) {
                wu9 wu9Var = (wu9) m;
                bp9 n = wu9Var.n(i2);
                if (n == null) {
                    n = wu9Var.n(0);
                }
                if (n != null) {
                    n.Q();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof ho9) {
                bp9 captionEditText = ((ho9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final wl0 G2() {
        int i;
        wl0 H4;
        wl0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        ar9 ar9Var = this.w3;
        if (ar9Var != null && (i = ar9Var.p0) >= 0 && (H4 = H4(i)) != null) {
            return H4;
        }
        return null;
    }

    public final void G4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof xn9) {
                xn9 xn9Var = (xn9) childAt;
                xn9Var.b.a(xn9Var.a, new wn9(xn9Var, (byte) 0));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        ar9 ar9Var = this.w3;
        int i = ar9Var.p0;
        int i2 = ar9Var.r0;
        int i3 = ar9Var.s0;
        if (!Z1(i, i2, i3, ar9Var.u0, new String[]{""})) {
            if (i > i3) {
                i3 = i;
                i = i3;
            }
            ArrayList arrayList2 = new ArrayList();
            int max = Math.max(0, i);
            while (true) {
                arrayList = this.u3;
                if (max > i3) {
                    break;
                }
                ArrayList arrayList3 = this.y4;
                if (max >= arrayList3.size()) {
                    break;
                }
                wl0 wl0Var = (wl0) arrayList3.get(max);
                if (wl0Var.t == 0 && arrayList.indexOf(wl0Var) >= 0) {
                    arrayList2.add(wl0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                aq9 aq9Var = this.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.v3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((wl0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                A2();
                Z3();
                A4();
                ar9Var.e(false);
                this.h3.O(false);
                aq9 aq9Var2 = this.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
                post(new iq9(this, (wl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final wl0 H4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.y4;
            if (i < arrayList.size()) {
                return (wl0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean I2() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            ar9Var.e(false);
            return true;
        } else if (this.r4 == null) {
            return false;
        } else {
            P2();
            return true;
        }
    }

    public final void I4() {
        ArrayList arrayList = this.u3;
        arrayList.clear();
        arrayList.add(new wl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.h3.O(false);
    }

    public final void J2() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null) {
            ar9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.i4;
        for (ps9 ps9Var : identityHashMap.values()) {
            ps9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.j4;
        for (ls9 ls9Var : identityHashMap2.values()) {
            ls9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        wl0 H4;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w() && (i = ar9Var.p0) == ar9Var.s0 && i >= 0 && i < this.y4.size() && ar9Var.q0 == 1 && ar9Var.t0 == 1 && (H4 = H4(i)) != null && jv9.n(H4.b)) {
            return true;
        }
        return false;
    }

    public final View J4(int i) {
        if (i < 0) {
            return null;
        }
        return this.g3.m(i);
    }

    @Override
    public final boolean K1() {
        return this.c4;
    }

    public final int K2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.u3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (A3((wl0) arrayList.get(i3))) {
                i2++;
            } else if (((wl0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean K3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    wl0 wl0Var = (wl0) arrayList.get(i);
                    if (!wl0Var.i && !A3(wl0Var)) {
                        if (!wl0Var.k.isEmpty() || jv9.n(wl0Var.b)) {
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

    public final int[] K4() {
        int i;
        ArrayList arrayList = this.u3;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            int indexOf = arrayList.indexOf(H4(ar9Var.p0));
            int indexOf2 = arrayList.indexOf(H4(ar9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        wl0 T2 = T2();
        if (T2 != null) {
            i = arrayList.indexOf(T2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final bp9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (!(J4 instanceof oo9)) {
            return null;
        }
        return ((oo9) J4).getEditText();
    }

    public final boolean L3() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            int i = ar9Var.p0;
            int i2 = ar9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    wl0 H4 = H4(i);
                    if (H4 != null) {
                        if (F3(H4.b)) {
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

    public final boolean L4() {
        int i;
        int i2;
        int i3;
        int i4;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            if (O3()) {
                int i5 = ar9Var.p0;
                int i6 = ar9Var.q0;
                int i7 = ar9Var.t0;
                int i8 = ar9Var.r0;
                int i9 = ar9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    bp9 X4 = X4(i5, i10);
                    if (X4 != null) {
                        int length = X4.length();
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
            } else if (B3()) {
                bp9 L2 = L2(ar9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(ar9Var.r0, ar9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(ar9Var.r0, ar9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                bp9 v2 = v2(ar9Var.p0);
                if (v2 != null) {
                    int i11 = ar9Var.r0;
                    int i12 = ar9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), v2.length())) < Math.max(0, Math.min(Math.max(i11, i12), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i13 = ar9Var.p0;
                if (J3) {
                    bp9 r4 = r4(i13);
                    if (r4 != null) {
                        int i14 = ar9Var.r0;
                        int i15 = ar9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), r4.length())) < Math.max(0, Math.min(Math.max(i14, i15), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = ar9Var.s0;
                    int i17 = ar9Var.r0;
                    int i18 = ar9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.y4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            wl0 H4 = H4(i19);
                            if (H4 != null) {
                                if (H4.t == 0) {
                                    TL_iv.PageBlock pageBlock = H4.b;
                                    if (!D3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int k2 = k2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = k2;
                                }
                                if (Math.max(0, Math.min(i, k2)) < Math.max(0, Math.min(i2, k2))) {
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
    public final void M1() {
        kr9 kr9Var = this.q3;
        if (kr9Var != null) {
            kr9Var.u();
        }
    }

    public final boolean M3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.M3(int, int, int, int, int):boolean");
    }

    public final int[] M4() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null) {
            int i = ar9Var.p0;
            int i2 = ar9Var.s0;
            if (i >= 0 && i2 >= 0) {
                wl0 H4 = H4(i);
                wl0 H42 = H4(i2);
                if (H4 != null && H42 != null) {
                    ArrayList arrayList = this.u3;
                    int indexOf = arrayList.indexOf(H4);
                    int indexOf2 = arrayList.indexOf(H42);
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
    public final void N1() {
        kr9 kr9Var = this.q3;
        if (kr9Var != null) {
            kr9Var.F();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            bp9 X4 = X4(i2, i9);
            if (X4 != null) {
                int length = X4.length();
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
                } else if ((X4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void N4(bp9 bp9Var) {
        bp9Var.d2 = this.s3;
        bp9Var.E(new i92(this, (byte) 4));
    }

    @Override
    public final void O1(hh9 hh9Var) {
        kr9 kr9Var = this.q3;
        if (kr9Var != null && hh9Var != null) {
            View view = hh9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.c4 = kr9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean O3() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            int i = ar9Var.p0;
            int i2 = ar9Var.s0;
            wl0 H4 = H4(i);
            if (i == i2 && H4 != null && (H4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O4(defpackage.wu9 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.O4(wu9):void");
    }

    @Override
    public final void P1(hh9 hh9Var) {
        wl0 wl0Var = this.b4;
        this.b4 = null;
        this.c4 = false;
        if (wl0Var != null) {
            aq9 aq9Var = this.S3;
            if (aq9Var != null) {
                aq9Var.d();
            }
            z4(wl0Var);
            aq9 aq9Var2 = this.S3;
            if (aq9Var2 != null) {
                aq9Var2.h();
            }
            kr9 kr9Var = this.q3;
            if (kr9Var != null) {
                kr9Var.onContentChanged();
            }
        } else if (hh9Var != null) {
            View view = hh9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void P2() {
        if (this.K3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.K3 = false;
        this.L3 = false;
        this.M3 = null;
        this.N3 = null;
        v06 v06Var = this.s4;
        if (v06Var != null) {
            this.s4 = null;
            v06Var.v();
        }
        wu9 wu9Var = this.r4;
        if (wu9Var != null) {
            LinkedHashSet linkedHashSet = wu9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                wu9Var.w.invalidate();
                wu9Var.v();
            }
            this.r4 = null;
        }
        this.u4 = -1;
        this.t4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        gs gsVar = oj7.s1(this.o3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((wl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = c3.size() + obj.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            bq9.b((TL_iv.PageBlock) c3.get(i3), 1, obj);
        }
        if (obj.a > gsVar.i0.f() || obj.b > gsVar.j0.f() || obj.c > gsVar.k0.f() || obj.d > gsVar.l0.f() || obj.e > gsVar.m0.f()) {
            return false;
        }
        return true;
    }

    public final jv9 P4() {
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            int i = ar9Var.p0;
            int i2 = ar9Var.s0;
            wl0 H4 = H4(i);
            if (i == i2 && H4 != null && D3(H4.b)) {
                return x2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Q1(hh9 hh9Var) {
        int b;
        kic G;
        wl0 wl0Var = null;
        if (hh9Var != null && (b = hh9Var.b()) >= 0 && (G = this.h3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof wl0) {
                wl0Var = (wl0) obj;
            }
        }
        this.b4 = wl0Var;
        this.c4 = false;
        kr9 kr9Var = this.q3;
        if (kr9Var != null) {
            kr9Var.o();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (A3(H4(i))) {
                bp9 L2 = L2(i);
                if (L2 != null) {
                    return L2.getText();
                }
                return null;
            } else if (J3()) {
                bp9 r4 = r4(i);
                if (r4 != null) {
                    return r4.getText();
                }
                return null;
            } else {
                wl0 H4 = H4(i);
                if (H4 != null && D3(H4.b)) {
                    int k2 = k2(i);
                    if (g37.B(i2, i4, k2, 0) < g37.A(i2, i4, k2, 0)) {
                        jv9 x2 = x2(i);
                        if (x2 != null) {
                            return x2.getEditText().getText();
                        }
                        return jv9.z(H4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock R4(defpackage.wl0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.R4(wl0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final bp9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof bp9) {
            return (bp9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jv9) {
                return ((jv9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] S3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.W3.size();
            ArrayList arrayList = this.W3;
            if (i2 < size) {
                int length = jv9.y(((wl0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, jv9.y(((wl0) this.W3.get(size2)).b).length()};
            }
        }
    }

    public final boolean S4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.S4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean T1(wl0 wl0Var, wl0 wl0Var2, int i) {
        float f;
        if (D3(wl0Var.b)) {
            TL_iv.PageBlock pageBlock = wl0Var2.b;
            ArrayList arrayList = wl0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(wl0Var2);
                if (J1 instanceof jv9) {
                    bp9 editText = ((jv9) J1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = jv9.z(wl0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (F3(wl0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = ry3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        jv9.b(wl0Var.b, editText.getText());
                        wl0Var2.b = wl0Var.b;
                        wl0Var2.c = wl0Var.c;
                        wl0Var2.d = wl0Var.d;
                        wl0Var2.e = wl0Var.e;
                        wl0Var2.f = wl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(wl0Var.k);
                        this.u3.remove(i - 1);
                        A2();
                        A4();
                        j5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final wl0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jv9) {
                jv9 jv9Var = (jv9) childAt;
                if (jv9Var.getEditText().isFocused() || (jv9Var.l() && jv9Var.h.isFocused())) {
                    return jv9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int T3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i3 < arrayList.size()) {
                wl0 wl0Var = (wl0) arrayList.get(i3);
                if (A3(wl0Var)) {
                    i2++;
                } else if (wl0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void T4(View view) {
        hh9 V;
        int b;
        if (view != null && this.i3 != null && this.l3 && (V = V(view)) != null && (b = V.b()) >= 0 && this.h3.H(b) >= 0) {
            this.J3 = true;
            ar9 ar9Var = this.w3;
            if (ar9Var.w()) {
                ar9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.i3.s(V);
        }
    }

    public final void U1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.U1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final wu9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof bp9) {
            return X2((bp9) findFocus);
        }
        return null;
    }

    public final void U4(wl0 wl0Var, x67 x67Var, wu6 wu6Var) {
        float f;
        ps9 ps9Var = (ps9) this.i4.remove(x67Var);
        if (ps9Var != null) {
            ps9Var.b();
        }
        IdentityHashMap identityHashMap = this.j4;
        ls9 ls9Var = (ls9) identityHashMap.remove(x67Var);
        if (ls9Var != null) {
            ls9Var.a();
        }
        x67Var.a = (byte) 1;
        x67Var.f = 0.0f;
        ls9 ls9Var2 = new ls9(this.o3, wu6Var, new en9(this, x67Var, wl0Var, (byte) 1));
        identityHashMap.put(x67Var, ls9Var2);
        if (!ls9Var2.f && !ls9Var2.h && !ls9Var2.n) {
            ls9Var2.f = true;
            int i = wu6Var.F;
            int i2 = wu6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(wu6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            bpc bpcVar = null;
            r8 = null;
            ArrayList arrayList = null;
            bpcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = wu6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                bpc bpcVar2 = new bpc();
                bpcVar2.a = 0L;
                bpcVar2.d = 0.0f;
                long j = 3000;
                bpcVar2.b = Math.min(3000L, wu6Var.t);
                while (true) {
                    long j2 = bpcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            bpcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        bpcVar2.b = 3000L;
                        break;
                    }
                }
                bpcVar2.e = (float) j;
                bpcVar2.f = 1;
                bpcVar2.g = 0;
                bpcVar2.o = wu6Var.I;
                bpcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                bpcVar2.r = j;
                bpcVar2.n = 30;
                bpcVar2.v = j;
                bpcVar2.A = wu6Var.o;
                String str = wu6Var.k;
                if (str != null) {
                    bpcVar2.B = str;
                    ArrayList arrayList2 = wu6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = wu6Var.q;
                    }
                    bpcVar2.G = arrayList;
                } else {
                    bpcVar2.B = wu6Var.j;
                    bpcVar2.G = wu6Var.p;
                }
                bpcVar2.I = true;
                nu6 nu6Var = wu6Var.A;
                if (nu6Var != null) {
                    int i5 = nu6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * nu6Var.e);
                    i2 = (int) (i2 * nu6Var.f);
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
                bpcVar2.k = i7;
                bpcVar2.h = i7;
                bpcVar2.l = i8;
                bpcVar2.i = i8;
                bpcVar2.m = -1;
                bpcVar2.t = true;
                bpcVar2.c = 0L;
                bpcVar = bpcVar2;
            }
            ls9Var2.d = bpcVar;
            if (bpcVar != null && bpcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(xf4.A(4), "rich_anim_" + joa.p() + ".mp4").getAbsolutePath();
                ls9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                db7 db7Var = new db7(ls9Var2.a, tL_message, null, false, false);
                ls9Var2.c = db7Var;
                db7Var.r0 = ls9Var2.d;
                uv7 f4 = uv7.f(ls9Var2.a);
                f4.a(ls9Var2, uv7.c2);
                f4.a(ls9Var2, uv7.d2);
                f4.a(ls9Var2, uv7.e2);
                MediaController.y().e0(ls9Var2.c, false, false, false);
                return;
            }
            ls9Var2.b();
        }
    }

    public final TLRPC.Document V2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.u3.size(); i3++) {
            for (x67 x67Var : U3((wl0) this.u3.get(i3))) {
                if (x67Var != null && (document = x67Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.t3;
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
        HashMap hashMap = ks9.a;
        synchronized (ks9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) ks9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void V4(wl0 wl0Var, x67 x67Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.i4;
        ps9 ps9Var = (ps9) identityHashMap.remove(x67Var);
        if (ps9Var != null) {
            ps9Var.b();
        }
        ps9 ps9Var2 = new ps9(this.o3, str, z, i, i2, i3, new zq9(this, x67Var, wl0Var));
        identityHashMap.put(x67Var, ps9Var2);
        ps9Var2.d();
    }

    public final void W1(wl0 wl0Var, wu6 wu6Var) {
        TL_iv.PageBlock pageblockvideo;
        mr9 mr9Var;
        if (wl0Var != null && G3(wl0Var.b)) {
            String str = wu6Var.h;
            if (str == null) {
                str = wu6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                aq9 aq9Var = this.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                x67 X3 = X3(wu6Var, str2);
                boolean c = ls9.c(wu6Var);
                if (!wu6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (E3(wl0Var.b)) {
                    j3(wl0Var.b).add(pageblockvideo);
                    ArrayList arrayList = wl0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        wl0Var.h = arrayList;
                    }
                    arrayList.add(X3);
                } else {
                    x67 x67Var = wl0Var.g;
                    if (x67Var != null && x67Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = wl0Var.b.caption;
                        go9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(wl0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        wl0Var.h = arrayList3;
                        arrayList3.add(wl0Var.g);
                        wl0Var.h.add(X3);
                        wl0Var.g = null;
                        wl0Var.b = pageblockcollage;
                    } else {
                        wl0Var.b = pageblockvideo;
                        wl0Var.g = X3;
                    }
                }
                this.h3.O(false);
                v4(wl0Var);
                if (c) {
                    U4(wl0Var, X3, wu6Var);
                    mr9Var = this;
                } else {
                    mr9Var = this;
                    mr9Var.V4(wl0Var, X3, str2, wu6Var.b, wu6Var.F, wu6Var.G, wu6Var.E);
                }
                aq9 aq9Var2 = mr9Var.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
                mr9Var.q3.onContentChanged();
            }
        }
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (!wl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    wl0 wl0Var2 = (wl0) arrayList.get(i5);
                    if (A3(wl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) wl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (wl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (!H3(pageBlock) || o3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable W4(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof jv9) {
            return ((jv9) J1).getEditText().getText();
        }
        return jv9.z(wl0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            aq9 aq9Var = this.S3;
            if (aq9Var != null) {
                aq9Var.d();
            }
            TL_iv.RichMessage richMessage2 = this.t3;
            if (richMessage2 == null) {
                this.t3 = richMessage;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                if (arrayList2 != null) {
                    richMessage2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null) {
                    this.t3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Z2(arrayList4, richMessage.blocks, this.v3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    D4((wl0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.u3;
                int size = arrayList5.size();
                wl0 T2 = T2();
                if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && jv9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                Z3();
                A4();
                this.h3.O(false);
                aq9 aq9Var2 = this.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
                kr9 kr9Var = this.q3;
                if (kr9Var != null) {
                    kr9Var.onContentChanged();
                }
            }
        }
    }

    public final bp9 X4(int i, int i2) {
        View J4 = J4(i);
        if (!(J4 instanceof wu9)) {
            return null;
        }
        return ((wu9) J4).n(i2);
    }

    public final wl0 Y1(wl0 wl0Var, int i) {
        int i2;
        ArrayList arrayList = this.y4;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            wl0 wl0Var2 = (wl0) arrayList.get(i2);
            if (wl0Var2.t != 0) {
                return wl0Var2;
            }
            return null;
        }
        return null;
    }

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jv9) {
                jv9 jv9Var = (jv9) childAt;
                jv9Var.f.L();
                jv9Var.h.L();
            } else if (childAt instanceof ho9) {
                ((ho9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof oo9) {
                ((oo9) childAt).getEditText().L();
            }
        }
    }

    public final wl0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.y4;
            if (i < arrayList.size()) {
                wl0 wl0Var = (wl0) arrayList.get(i);
                if (!wl0Var.i) {
                    if (wl0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = wl0Var.b;
                        if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return wl0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean Z1(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.Z1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                wl0 wl0Var = (wl0) arrayList.get(i);
                if (!wl0Var.k.isEmpty() && jv9.n(wl0Var.b)) {
                    long a = ko9.a();
                    TL_iv.RichText h = jv9.h(wl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.v3.put(Long.valueOf(a), h);
                    }
                    wl0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = wl0Var.b.text;
                    wl0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void a2() {
        jv9 jv9Var;
        wl0 wl0Var;
        gv9 gv9Var;
        this.h3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof jv9) && (wl0Var = (jv9Var = (jv9) childAt).y) != null && (gv9Var = jv9Var.E) != null) {
                jv9Var.d(wl0Var, gv9Var, jv9Var.F);
            }
        }
    }

    public final void a4(wl0 wl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0) {
            return;
        }
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        wl0Var2.k.addAll(wl0Var.k);
        arrayList.add(indexOf + 1, wl0Var2);
        A4();
        this.h3.O(false);
        aq9 aq9Var2 = this.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        post(new iq9(this, wl0Var2, (byte) 24));
    }

    public final void a5() {
        boolean z;
        int[] K4 = K4();
        if (K4 != null) {
            int i = K4[0];
            int i2 = K4[1];
            if (i >= 0) {
                ArrayList arrayList = this.u3;
                if (i2 < arrayList.size() && i <= i2) {
                    aq9 aq9Var = this.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    if (K3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            wl0 wl0Var = (wl0) arrayList.get(i3);
                            boolean z2 = wl0Var.i;
                            ArrayList arrayList2 = wl0Var.k;
                            if (!z2 && !A3(wl0Var)) {
                                if (jv9.n(wl0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = wl0Var.b.text;
                                    wl0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    jo4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = ko9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            wl0 wl0Var2 = (wl0) arrayList.get(i4);
                            boolean z3 = wl0Var2.i;
                            ArrayList arrayList3 = wl0Var2.k;
                            if (!z3 && !A3(wl0Var2)) {
                                if (jv9.n(wl0Var2.b)) {
                                    long a2 = ko9.a();
                                    TL_iv.RichText h = jv9.h(wl0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.v3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = wl0Var2.b.text;
                                    wl0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    A2();
                    Z3();
                    A4();
                    ar9 ar9Var = this.w3;
                    if (ar9Var != null && ar9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wl0 wl0Var3 = (wl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    wl0 wl0Var4 = (wl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.h3.O(false);
                    aq9 aq9Var2 = this.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    if (z) {
                        post(new hq9(this, wl0Var3, wl0Var4, (byte) 1));
                    } else {
                        post(new iq9(this, wl0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        ar9 ar9Var;
        ArrayList arrayList = this.W3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            wl0 wl0Var = (wl0) this.W3.get(S3[0]);
            if (S3[0] != S32[0] && max != max2) {
                View J1 = J1(wl0Var);
                View J12 = J1(this.W3.get(S32[0]));
                if ((J1 instanceof jv9) && (J12 instanceof jv9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.u3;
                        int size = arrayList2.size();
                        ar9Var = this.w3;
                        if (i3 >= size) {
                            break;
                        }
                        ar9Var.W(i3, jv9.y(((wl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    jv9 jv9Var = (jv9) J1;
                    int length = jv9Var.getEditText().length();
                    if (S3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!ar9Var.i0(jv9Var, 0, S3[1], length)) {
                        jv9Var.A();
                        return true;
                    }
                    ar9Var.a0(0, S32[1], (jv9) J12);
                    return true;
                }
            } else {
                View J13 = J1(wl0Var);
                if (J13 instanceof jv9) {
                    jv9 jv9Var2 = (jv9) J13;
                    jv9Var2.A();
                    bp9 editText = jv9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(S3[1], length2), Math.min(S32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList b3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        mr9 mr9Var;
        int i4;
        int i5;
        mr9 mr9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.u3;
            wl0 wl0Var = (wl0) arrayList2.get(i6);
            boolean z3 = wl0Var.i;
            ArrayList arrayList3 = wl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    wl0 wl0Var2 = (wl0) arrayList2.get(i7);
                    if (wl0Var2.k.size() <= i3 || ((Long) wl0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> b3 = this.b3(i6, i7, i3 + 1, true);
                if (b3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.v3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (b3.size() == 1 && (b3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (b3.get(0).text != null) {
                            textempty = b3.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = b3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (A3(wl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = wl0Var.c;
                if (i8 <= 0) {
                    M2(wl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    mr9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (wl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        mr9Var = this;
                    } else {
                        z2 = false;
                        mr9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = mr9Var.m2(i6, i8, i4, i5, z2, iArr);
                    mr9Var2 = mr9Var;
                    if (m2 != null) {
                        arrayList.add(m2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = mr9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) o40.h(1, arrayList))) {
                jo4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean b4(defpackage.wl0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.b4(wl0, boolean):boolean");
    }

    public final void b5(defpackage.wl0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.b5(wl0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void c2() {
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
            ArrayList arrayList6 = this.u3;
            if (i8 < arrayList6.size()) {
                wl0 wl0Var = (wl0) arrayList6.get(i8);
                ArrayList arrayList7 = wl0Var.j;
                ArrayList arrayList8 = wl0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (wl0Var.i) {
                    if (!arrayList.isEmpty()) {
                        jo4.v(1, arrayList);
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
                        arrayList7.add((ko9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, wl0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (wl0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(ko9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && H3(wl0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(wl0Var.a));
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
                    if (A3(wl0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) wl0Var.b).open;
                        ko9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (jv9.n(wl0Var.b)) {
                        ko9.a();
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

    public final ArrayList c3() {
        return b3(0, this.u3.size(), 0, false);
    }

    public final boolean c4(defpackage.wl0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.c4(wl0, boolean):boolean");
    }

    public final boolean c5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.c5():boolean");
    }

    public final void d2(db7 db7Var) {
        TLRPC.Document F0;
        String str;
        if (db7Var != null && (F0 = db7Var.F0()) != null) {
            aq9 aq9Var = this.S3;
            if (aq9Var != null) {
                aq9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            wl0 wl0Var = new wl0(pageblockaudio, 0, 0);
            x67 x67Var = new x67();
            wl0Var.g = x67Var;
            x67Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = db7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                x67 x67Var2 = wl0Var.g;
                x67Var2.i = F0;
                x67Var2.e = str;
                x67Var2.a = (byte) 1;
                x67Var2.f = 0.0f;
            } else {
                x67Var.h = F0;
                x67Var.i = F0;
                x67Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            x3(wl0Var);
            if (z) {
                x67 x67Var3 = wl0Var.g;
                String str2 = x67Var3.e;
                IdentityHashMap identityHashMap = this.i4;
                ps9 ps9Var = (ps9) identityHashMap.remove(x67Var3);
                if (ps9Var != null) {
                    ps9Var.b();
                }
                ps9 ps9Var2 = new ps9(this.o3, str2, F0, new yq9(this, x67Var3, wl0Var));
                identityHashMap.put(x67Var3, ps9Var2);
                ps9Var2.d();
            }
            aq9 aq9Var2 = this.S3;
            if (aq9Var2 != null) {
                aq9Var2.h();
            }
            this.q3.onContentChanged();
        }
    }

    public final boolean d3() {
        wl0 wl0Var;
        ArrayList arrayList = this.u3;
        if (arrayList.isEmpty()) {
            wl0Var = null;
        } else {
            wl0Var = (wl0) o40.h(1, arrayList);
        }
        if (wl0Var != null && !H3(wl0Var.b) && !wl0Var.i && !A3(wl0Var) && !N2(wl0Var.b)) {
            if (!(J1(wl0Var) instanceof jv9)) {
                return false;
            }
            h3(wl0Var);
            return true;
        }
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(wl0Var2);
        this.h3.O(false);
        aq9 aq9Var2 = this.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        post(new iq9(this, wl0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.R3) {
            return;
        }
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            aq9Var.h();
        }
        this.q3.n();
        w4();
    }

    public final boolean d5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.d5(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        wl0 wl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        wl0 wl0Var2;
        wl0 wl0Var3;
        float f;
        wl0 wl0Var4;
        boolean z;
        wl0 wl0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.y4;
                if (i4 >= childCount) {
                    break;
                }
                int T = RecyclerView.T(getChildAt(i4));
                if (T >= 0 && T < arrayList.size()) {
                    wl0Var5 = (wl0) arrayList.get(T);
                } else {
                    wl0Var5 = null;
                }
                if (wl0Var5 != null) {
                    ArrayList arrayList3 = wl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.z4 == null) {
                    ck9 ck9Var = new ck9(this);
                    this.z4 = ck9Var;
                    ck9Var.a(null, null, null, this.p3, 1);
                    g9f.a(this.z4, this.p3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    wl0 wl0Var6 = null;
                    wl0 wl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int T2 = RecyclerView.T(childAt);
                            if (T2 >= 0 && T2 < arrayList.size()) {
                                wl0Var = (wl0) arrayList.get(T2);
                            } else {
                                wl0Var = null;
                            }
                            if (wl0Var != null) {
                                ArrayList arrayList4 = wl0Var.k;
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
                            wl0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int s4 = s4(i6, wl0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, wl0Var7, false);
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
                                int x = g37.x(16.0f, getWidth(), M);
                                if (x - M2 > bm.M(8.0f)) {
                                    float floor = (float) Math.floor(joa.U0 / 3.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(M2, s4 + f2, x, f4 - s42);
                                    wl0Var2 = wl0Var6;
                                    wl0Var3 = wl0Var7;
                                    this.z4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.z4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            wl0Var2 = wl0Var6;
                            wl0Var3 = wl0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            wl0Var2 = wl0Var6;
                            wl0Var3 = wl0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                wl0Var4 = wl0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                wl0Var4 = wl0Var2;
                                z = z2;
                            }
                            if (wl0Var != null && wl0Var == this.b4) {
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
                            wl0Var7 = wl0Var;
                        } else {
                            wl0Var7 = wl0Var3;
                            f3 = f;
                            wl0Var4 = wl0Var2;
                        }
                        i7++;
                        wl0Var6 = wl0Var4;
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

    public final void e2(String str) {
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
            f2(tL_document, str);
        }
    }

    public final void e3(wl0 wl0Var, boolean z) {
        int i;
        View J1 = J1(wl0Var);
        if (J1 instanceof ou9) {
            bp9 bp9Var = ((ou9) J1).r;
            bp9Var.P();
            if (z) {
                i = bp9Var.length();
            } else {
                i = 0;
            }
            bp9Var.setSelection(i);
            return;
        }
        f3(wl0Var, z);
    }

    public final void e4() {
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
        int B5;
        int A4;
        bp9 X4;
        int length5;
        int B6;
        int A5;
        boolean O3 = O3();
        ar9 ar9Var = this.w3;
        if (O3) {
            int i = ar9Var.p0;
            int i2 = ar9Var.q0;
            if (i2 == ar9Var.t0 && (X4 = X4(i, i2)) != null && (B6 = g37.B(ar9Var.r0, ar9Var.u0, (length5 = X4.length()), 0)) < (A5 = g37.A(ar9Var.r0, ar9Var.u0, length5, 0))) {
                aq9 aq9Var = this.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                if (lv9.h(X4.getText(), B6, A5)) {
                    lv9.n(X4.getText(), B6, A5);
                    X4.f();
                    n4(i, i2);
                    aq9 aq9Var2 = this.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    w4();
                }
                X4.V1 = B6;
                X4.W1 = A5;
                X4.D();
            }
        } else if (B3()) {
            int i3 = ar9Var.p0;
            bp9 L2 = L2(i3);
            if (L2 != null && (B5 = g37.B(ar9Var.r0, ar9Var.u0, (length4 = L2.length()), 0)) < (A4 = g37.A(ar9Var.r0, ar9Var.u0, length4, 0))) {
                aq9 aq9Var3 = this.S3;
                if (aq9Var3 != null) {
                    aq9Var3.d();
                }
                if (lv9.h(L2.getText(), B5, A4)) {
                    lv9.n(L2.getText(), B5, A4);
                    L2.f();
                    l4(i3);
                    aq9 aq9Var4 = this.S3;
                    if (aq9Var4 != null) {
                        aq9Var4.h();
                    }
                    w4();
                }
                L2.V1 = B5;
                L2.W1 = A4;
                L2.D();
            }
        } else if (z3()) {
            int i4 = ar9Var.p0;
            bp9 v2 = v2(i4);
            if (v2 != null && (B3 = g37.B(ar9Var.r0, ar9Var.u0, (length3 = v2.length()), 0)) < (A3 = g37.A(ar9Var.r0, ar9Var.u0, length3, 0))) {
                aq9 aq9Var5 = this.S3;
                if (aq9Var5 != null) {
                    aq9Var5.d();
                }
                if (lv9.h(v2.getText(), B3, A3)) {
                    lv9.n(v2.getText(), B3, A3);
                    v2.f();
                    k4(i4);
                    aq9 aq9Var6 = this.S3;
                    if (aq9Var6 != null) {
                        aq9Var6.h();
                    }
                    w4();
                }
                v2.V1 = B3;
                v2.W1 = A3;
                v2.D();
            }
        } else if (J3()) {
            int i5 = ar9Var.p0;
            bp9 r4 = r4(i5);
            if (r4 != null && (B2 = g37.B(ar9Var.r0, ar9Var.u0, (length2 = r4.length()), 0)) < (A2 = g37.A(ar9Var.r0, ar9Var.u0, length2, 0))) {
                aq9 aq9Var7 = this.S3;
                if (aq9Var7 != null) {
                    aq9Var7.d();
                }
                if (lv9.h(r4.getText(), B2, A2)) {
                    lv9.n(r4.getText(), B2, A2);
                    r4.f();
                    m4(i5);
                    aq9 aq9Var8 = this.S3;
                    if (aq9Var8 != null) {
                        aq9Var8.h();
                    }
                    w4();
                }
                r4.V1 = B2;
                r4.W1 = A2;
                r4.D();
            }
        } else {
            jv9 P4 = P4();
            if (P4 == null || (B = g37.B(ar9Var.r0, ar9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = g37.A(ar9Var.r0, ar9Var.u0, length, 0))) {
                return;
            }
            aq9 aq9Var9 = this.S3;
            if (aq9Var9 != null) {
                aq9Var9.d();
            }
            if (lv9.h(P4.getEditText().getText(), B, A)) {
                lv9.n(P4.getEditText().getText(), B, A);
                P4.getEditText().f();
                P4.w();
                aq9 aq9Var10 = this.S3;
                if (aq9Var10 != null) {
                    aq9Var10.h();
                }
                w4();
            }
            bp9 editText = P4.getEditText();
            editText.V1 = B;
            editText.W1 = A;
            P4.getEditText().D();
        }
    }

    public final void e5(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.u3;
            if (arrayList.indexOf(wl0Var2) >= 0 && !A3(wl0Var2) && !wl0Var2.i) {
                TL_iv.PageBlock pageBlock2 = wl0Var2.b;
                if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
                    jv9 x2 = x2(arrayList.indexOf(wl0Var2));
                    if (x2 != null) {
                        z3 = x2.getEditText().getText();
                    } else {
                        z3 = jv9.z(wl0Var2.b);
                    }
                    jv9.b(pageBlock, z3);
                    TL_iv.RichText h = jv9.h(wl0Var2.b);
                    if (h != null && jv9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                b5(wl0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            aq9 aq9Var = this.S3;
            if (aq9Var != null) {
                aq9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            wl0 wl0Var = new wl0(pageblockdocument, 0, 0);
            x67 x67Var = new x67();
            wl0Var.g = x67Var;
            x67Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && ds1.u(str)) {
                    x67 x67Var2 = wl0Var.g;
                    x67Var2.h = document;
                    x67Var2.e = str;
                    x67Var2.a = (byte) 1;
                    x67Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                x67Var.h = document;
                x67Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            x3(wl0Var);
            if (z) {
                x67 x67Var3 = wl0Var.g;
                IdentityHashMap identityHashMap = this.i4;
                ps9 ps9Var = (ps9) identityHashMap.remove(x67Var3);
                if (ps9Var != null) {
                    ps9Var.b();
                }
                ps9 ps9Var2 = new ps9(this.o3, str, document, new xq9(this, x67Var3, wl0Var, str));
                identityHashMap.put(x67Var3, ps9Var2);
                ps9Var2.d();
            }
            aq9 aq9Var2 = this.S3;
            if (aq9Var2 != null) {
                aq9Var2.h();
            }
            this.q3.onContentChanged();
        }
    }

    public final void f3(wl0 wl0Var, boolean z) {
        View J1 = J1(wl0Var);
        if (J1 instanceof wu9) {
            wu9 wu9Var = (wu9) J1;
            bp9 bp9Var = wu9Var.r;
            jtb jtbVar = wu9Var.G;
            if (jtbVar != null) {
                if (!z) {
                    bp9Var.P();
                    bp9Var.setSelection(0);
                    return;
                } else if (!jtbVar.g.isEmpty()) {
                    zu9 m = wu9Var.w.m((TL_iv.pageTableCell) o40.h(1, wu9Var.G.g));
                    if (m != null) {
                        bp9 bp9Var2 = m.a;
                        bp9Var2.P();
                        bp9Var2.setSelection(bp9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (J1 instanceof jv9)) {
            jv9 jv9Var = (jv9) J1;
            if (jv9Var.l()) {
                jv9Var.f();
                return;
            }
        }
        bp9 V3 = V3(J1);
        if (V3 == null) {
            g3(wl0Var);
            return;
        }
        V3.P();
        if (z) {
            V3.setSelection(V3.length());
        }
    }

    public final void f4(int i) {
        int i2;
        aq9 aq9Var;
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
        aq9 aq9Var2;
        int i10;
        int i11;
        int i12;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            boolean O3 = O3();
            kr9 kr9Var = this.q3;
            int i13 = 0;
            if (O3) {
                int i14 = ar9Var.p0;
                int i15 = ar9Var.q0;
                int i16 = ar9Var.t0;
                int i17 = ar9Var.r0;
                int i18 = ar9Var.u0;
                boolean N3 = N3(i, i14, i15, i17, i16, i18);
                if (!N3) {
                    i9 = z2(i);
                } else {
                    i9 = 0;
                }
                aq9 aq9Var3 = this.S3;
                if (aq9Var3 != null) {
                    aq9Var3.d();
                }
                this.R3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    bp9 X4 = X4(i14, i19);
                    if (X4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = X4.length();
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
                            if (!N3) {
                                if (i9 != 0) {
                                    X4.b(i9, max, max2);
                                }
                                X4.a(i, max, max2);
                            } else {
                                X4.b(i, max, max2);
                            }
                            X4.f();
                            X4.requestLayout();
                            n4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.R3 = false;
                if (z5 && (aq9Var2 = this.S3) != null) {
                    aq9Var2.h();
                }
                kr9Var.n();
                if (z5) {
                    w4();
                }
            } else if (B3()) {
                int i21 = ar9Var.p0;
                bp9 L2 = L2(i21);
                if (L2 != null && (B3 = g37.B(ar9Var.r0, ar9Var.u0, (length3 = L2.length()), 0)) < (A3 = g37.A(ar9Var.r0, ar9Var.u0, length3, 0))) {
                    if ((L2.c(B3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    aq9 aq9Var4 = this.S3;
                    if (aq9Var4 != null) {
                        aq9Var4.d();
                    }
                    this.R3 = true;
                    if (z4) {
                        int z22 = z2(i);
                        if (z22 != 0) {
                            L2.b(z22, B3, A3);
                        }
                        L2.a(i, B3, A3);
                    } else {
                        L2.b(i, B3, A3);
                    }
                    this.R3 = false;
                    l4(i21);
                    L2.f();
                    L2.requestLayout();
                    aq9 aq9Var5 = this.S3;
                    if (aq9Var5 != null) {
                        aq9Var5.h();
                    }
                    kr9Var.n();
                    w4();
                }
            } else if (z3()) {
                int i22 = ar9Var.p0;
                bp9 v2 = v2(i22);
                if (v2 != null && (B2 = g37.B(ar9Var.r0, ar9Var.u0, (length2 = v2.length()), 0)) < (A2 = g37.A(ar9Var.r0, ar9Var.u0, length2, 0))) {
                    if ((v2.c(B2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = z2(i);
                    } else {
                        i8 = 0;
                    }
                    aq9 aq9Var6 = this.S3;
                    if (aq9Var6 != null) {
                        aq9Var6.d();
                    }
                    this.R3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            v2.b(i8, B2, A2);
                        }
                        v2.a(i, B2, A2);
                    } else {
                        v2.b(i, B2, A2);
                    }
                    v2.f();
                    v2.requestLayout();
                    k4(i22);
                    this.R3 = false;
                    aq9 aq9Var7 = this.S3;
                    if (aq9Var7 != null) {
                        aq9Var7.h();
                    }
                    kr9Var.n();
                    w4();
                }
            } else {
                boolean J3 = J3();
                int i23 = ar9Var.p0;
                if (J3) {
                    bp9 r4 = r4(i23);
                    if (r4 != null && (B = g37.B(ar9Var.r0, ar9Var.u0, (length = r4.length()), 0)) < (A = g37.A(ar9Var.r0, ar9Var.u0, length, 0))) {
                        if ((r4.c(B, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = z2(i);
                        } else {
                            i7 = 0;
                        }
                        aq9 aq9Var8 = this.S3;
                        if (aq9Var8 != null) {
                            aq9Var8.d();
                        }
                        this.R3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                r4.b(i7, B, A);
                            }
                            r4.a(i, B, A);
                        } else {
                            r4.b(i, B, A);
                        }
                        r4.f();
                        r4.requestLayout();
                        m4(i23);
                        this.R3 = false;
                        aq9 aq9Var9 = this.S3;
                        if (aq9Var9 != null) {
                            aq9Var9.h();
                        }
                        kr9Var.n();
                        w4();
                        return;
                    }
                    return;
                }
                int i24 = ar9Var.s0;
                int i25 = ar9Var.r0;
                int i26 = ar9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.y4.size()) {
                    int i27 = i;
                    boolean M3 = M3(i27, i23, i25, i24, i26);
                    boolean z6 = !M3;
                    if (!M3) {
                        i2 = z2(i27);
                    } else {
                        i2 = 0;
                    }
                    aq9 aq9Var10 = this.S3;
                    if (aq9Var10 != null) {
                        aq9Var10.d();
                    }
                    this.R3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        wl0 H4 = H4(i28);
                        if (H4 != null) {
                            TL_iv.PageBlock pageBlock = H4.b;
                            if (D3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int k2 = k2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = k2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, k2));
                                int max4 = Math.max(i13, Math.min(i5, k2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    jv9 x2 = x2(i28);
                                    if (x2 != null) {
                                        iq4 styleDelegate = x2.getStyleDelegate();
                                        if (!M3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        x2.getEditText().f();
                                        x2.getEditText().requestLayout();
                                        x2.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jv9.z(H4.b));
                                        if (!M3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            lv9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        lv9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        jv9.b(H4.b, spannableStringBuilder);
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
                    this.R3 = i13;
                    if (z8 && (aq9Var = this.S3) != null) {
                        aq9Var.h();
                    }
                    kr9Var.n();
                    if (z8) {
                        w4();
                    }
                }
            }
        }
    }

    public final void f5(wl0 wl0Var, TL_iv.PageBlock pageBlock) {
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null) {
            return;
        }
        e5(wl0Var2, pageBlock, wl0Var2.c, wl0Var2.d, wl0Var2.e, wl0Var2.f);
    }

    public final void g2(Uri uri) {
        boolean contains;
        if (uri != null) {
            wl0 wl0Var = this.k4;
            String str = null;
            this.k4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                cg4.g(e, true);
            }
            String str2 = str;
            if (str2 != null) {
                contains = str2.startsWith("video");
            } else {
                contains = uri.toString().contains("video");
            }
            boolean z = contains;
            int i = this.A4;
            this.A4 = i - 1;
            Utilities.e.b(new p85(this, uri, z, str2, i, wl0Var));
        }
    }

    public final void g3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof jv9) {
            ((jv9) J1).A();
        } else if (J1 instanceof oo9) {
            ((oo9) J1).d.P();
        }
    }

    public final void g4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.g4(android.view.View):void");
    }

    public final void g5(wl0 wl0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(wl0Var2, wl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, wl0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, wl0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = wl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && wl0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        e5(wl0Var2, pageBlock, max, i2, z, z2);
    }

    public bp9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof bp9) {
            return (bp9) findFocus;
        }
        return null;
    }

    public bs9 getMapDelegate() {
        return this.m4;
    }

    public View getOverlayView() {
        return this.x3;
    }

    public jwb getTextSelectionHelper() {
        return this.w3;
    }

    public final void h2(wu6 wu6Var) {
        TL_iv.PageBlock pageblockvideo;
        mr9 mr9Var;
        String str = wu6Var.h;
        if (str == null) {
            str = wu6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        boolean c = ls9.c(wu6Var);
        if (!wu6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        wl0 wl0Var = new wl0(pageblockvideo, 0, 0);
        wl0Var.g = X3(wu6Var, str2);
        x3(wl0Var);
        x67 x67Var = wl0Var.g;
        if (c) {
            U4(wl0Var, x67Var, wu6Var);
            mr9Var = this;
        } else {
            mr9Var = this;
            mr9Var.V4(wl0Var, x67Var, str2, wu6Var.b, wu6Var.F, wu6Var.G, wu6Var.E);
        }
        aq9 aq9Var2 = mr9Var.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        mr9Var.q3.onContentChanged();
    }

    public final void h3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof jv9) {
            jv9 jv9Var = (jv9) J1;
            jv9Var.A();
            bp9 editText = jv9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (J1 instanceof oo9) {
            oo9 oo9Var = (oo9) J1;
            oo9Var.d.P();
            bp9 editText2 = oo9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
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
        int B5;
        int A4;
        bp9 X4;
        int length5;
        int B6;
        int A5;
        boolean O3 = O3();
        kr9 kr9Var = this.q3;
        ar9 ar9Var = this.w3;
        if (O3) {
            int i = ar9Var.p0;
            int i2 = ar9Var.q0;
            if (i2 == ar9Var.t0 && (X4 = X4(i, i2)) != null && (B6 = g37.B(ar9Var.r0, ar9Var.u0, (length5 = X4.length()), 0)) < (A5 = g37.A(ar9Var.r0, ar9Var.u0, length5, 0))) {
                boolean h = lv9.h(X4.getText(), B6, A5);
                aq9 aq9Var = this.S3;
                if (h) {
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    lv9.n(X4.getText(), B6, A5);
                    X4.f();
                    n4(i, i2);
                    aq9 aq9Var2 = this.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    kr9Var.n();
                    w4();
                    return;
                }
                if (aq9Var != null) {
                    aq9Var.d();
                }
                if (lv9.g(X4.getText(), B6, A5)) {
                    lv9.m(X4.getText(), B6, A5);
                    X4.f();
                    n4(i, i2);
                    aq9 aq9Var3 = this.S3;
                    if (aq9Var3 != null) {
                        aq9Var3.h();
                    }
                    w4();
                }
                X4.V1 = B6;
                X4.W1 = A5;
                r3(false);
                N4(X4);
            }
        } else if (B3()) {
            int i3 = ar9Var.p0;
            bp9 L2 = L2(i3);
            if (L2 != null && (B5 = g37.B(ar9Var.r0, ar9Var.u0, (length4 = L2.length()), 0)) < (A4 = g37.A(ar9Var.r0, ar9Var.u0, length4, 0))) {
                boolean h2 = lv9.h(L2.getText(), B5, A4);
                aq9 aq9Var4 = this.S3;
                if (h2) {
                    if (aq9Var4 != null) {
                        aq9Var4.d();
                    }
                    lv9.n(L2.getText(), B5, A4);
                    L2.f();
                    l4(i3);
                    aq9 aq9Var5 = this.S3;
                    if (aq9Var5 != null) {
                        aq9Var5.h();
                    }
                    kr9Var.n();
                    w4();
                    return;
                }
                if (aq9Var4 != null) {
                    aq9Var4.d();
                }
                if (lv9.g(L2.getText(), B5, A4)) {
                    lv9.m(L2.getText(), B5, A4);
                    L2.f();
                    l4(i3);
                    aq9 aq9Var6 = this.S3;
                    if (aq9Var6 != null) {
                        aq9Var6.h();
                    }
                    w4();
                }
                L2.V1 = B5;
                L2.W1 = A4;
                r3(false);
                N4(L2);
            }
        } else if (z3()) {
            int i4 = ar9Var.p0;
            bp9 v2 = v2(i4);
            if (v2 != null && (B3 = g37.B(ar9Var.r0, ar9Var.u0, (length3 = v2.length()), 0)) < (A3 = g37.A(ar9Var.r0, ar9Var.u0, length3, 0))) {
                boolean h3 = lv9.h(v2.getText(), B3, A3);
                aq9 aq9Var7 = this.S3;
                if (h3) {
                    if (aq9Var7 != null) {
                        aq9Var7.d();
                    }
                    lv9.n(v2.getText(), B3, A3);
                    v2.f();
                    k4(i4);
                    aq9 aq9Var8 = this.S3;
                    if (aq9Var8 != null) {
                        aq9Var8.h();
                    }
                    kr9Var.n();
                    w4();
                    return;
                }
                if (aq9Var7 != null) {
                    aq9Var7.d();
                }
                if (lv9.g(v2.getText(), B3, A3)) {
                    lv9.m(v2.getText(), B3, A3);
                    v2.f();
                    k4(i4);
                    aq9 aq9Var9 = this.S3;
                    if (aq9Var9 != null) {
                        aq9Var9.h();
                    }
                    w4();
                }
                v2.V1 = B3;
                v2.W1 = A3;
                r3(false);
                N4(v2);
            }
        } else if (J3()) {
            int i5 = ar9Var.p0;
            bp9 r4 = r4(i5);
            if (r4 != null && (B2 = g37.B(ar9Var.r0, ar9Var.u0, (length2 = r4.length()), 0)) < (A2 = g37.A(ar9Var.r0, ar9Var.u0, length2, 0))) {
                boolean h4 = lv9.h(r4.getText(), B2, A2);
                aq9 aq9Var10 = this.S3;
                if (h4) {
                    if (aq9Var10 != null) {
                        aq9Var10.d();
                    }
                    lv9.n(r4.getText(), B2, A2);
                    r4.f();
                    m4(i5);
                    aq9 aq9Var11 = this.S3;
                    if (aq9Var11 != null) {
                        aq9Var11.h();
                    }
                    kr9Var.n();
                    w4();
                    return;
                }
                if (aq9Var10 != null) {
                    aq9Var10.d();
                }
                if (lv9.g(r4.getText(), B2, A2)) {
                    lv9.m(r4.getText(), B2, A2);
                    r4.f();
                    m4(i5);
                    aq9 aq9Var12 = this.S3;
                    if (aq9Var12 != null) {
                        aq9Var12.h();
                    }
                    w4();
                }
                r4.V1 = B2;
                r4.W1 = A2;
                r3(false);
                N4(r4);
            }
        } else {
            jv9 P4 = P4();
            if (P4 == null || (B = g37.B(ar9Var.r0, ar9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = g37.A(ar9Var.r0, ar9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = lv9.h(P4.getEditText().getText(), B, A);
            aq9 aq9Var13 = this.S3;
            if (h5) {
                if (aq9Var13 != null) {
                    aq9Var13.d();
                }
                lv9.n(P4.getEditText().getText(), B, A);
                P4.getEditText().f();
                P4.w();
                aq9 aq9Var14 = this.S3;
                if (aq9Var14 != null) {
                    aq9Var14.h();
                }
                kr9Var.n();
                w4();
                return;
            }
            if (aq9Var13 != null) {
                aq9Var13.d();
            }
            if (lv9.g(P4.getEditText().getText(), B, A)) {
                lv9.m(P4.getEditText().getText(), B, A);
                P4.getEditText().f();
                P4.w();
                aq9 aq9Var15 = this.S3;
                if (aq9Var15 != null) {
                    aq9Var15.h();
                }
                w4();
            }
            bp9 editText = P4.getEditText();
            editText.V1 = B;
            editText.W1 = A;
            r3(false);
            N4(P4.getEditText());
        }
    }

    public final wl0 h5() {
        ar9 ar9Var;
        int i;
        wl0 T2 = T2();
        if (T2 == null && (ar9Var = this.w3) != null && ar9Var.w() && (i = ar9Var.p0) == ar9Var.s0) {
            return H4(i);
        }
        return T2;
    }

    public final void i2(wu9 wu9Var) {
        wu9 wu9Var2 = this.r4;
        if (wu9Var2 != null && wu9Var2 != wu9Var) {
            LinkedHashSet linkedHashSet = wu9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                wu9Var2.w.invalidate();
                wu9Var2.v();
            }
        }
        this.r4 = wu9Var;
        this.L3 = false;
        this.u4 = -1;
        this.t4 = -1;
        wu9Var.setCellSelectionListener(this.v4);
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            ar9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof jv9) {
            jv9 jv9Var = (jv9) J1;
            jv9Var.A();
            jv9Var.getEditText().setSelection(0);
        } else if (J1 instanceof oo9) {
            oo9 oo9Var = (oo9) J1;
            oo9Var.d.P();
            oo9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        bp9 editText;
        Runnable dq9Var;
        int length;
        final int B;
        final int A;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w()) {
            if (O3()) {
                int i = ar9Var.p0;
                int i2 = ar9Var.q0;
                if (i2 == ar9Var.t0) {
                    editText = X4(i, i2);
                    dq9Var = new lq9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (B3()) {
                int i3 = ar9Var.p0;
                editText = L2(i3);
                dq9Var = new cq9(this, i3, (byte) 0);
            } else if (z3()) {
                int i4 = ar9Var.p0;
                editText = v2(i4);
                dq9Var = new cq9(this, i4, (byte) 1);
            } else if (J3()) {
                int i5 = ar9Var.p0;
                editText = r4(i5);
                dq9Var = new cq9(this, i5, (byte) 2);
            } else {
                jv9 P4 = P4();
                if (P4 != null) {
                    editText = P4.getEditText();
                    dq9Var = new dq9(P4, (byte) 0);
                } else {
                    return;
                }
            }
            final bp9 bp9Var = editText;
            final Runnable runnable = dq9Var;
            if (bp9Var != null && (B = g37.B(ar9Var.r0, ar9Var.u0, (length = bp9Var.length()), 0)) <= (A = g37.A(ar9Var.r0, ar9Var.u0, length, 0))) {
                Editable text = bp9Var.getText();
                int i6 = is6.h;
                String str = null;
                if (text != null) {
                    is6[] is6VarArr = (is6[]) text.getSpans(B, A, is6.class);
                    if (is6VarArr.length > 0) {
                        str = is6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = bp9Var.getText().subSequence(B, A).toString();
                }
                final float M = bm.M(joa.S0 + 4);
                int i7 = gyb.A6;
                cyb cybVar = this.p3;
                final int u0 = gyb.u0(i7, cybVar);
                q92.p0(getContext(), str, new cnc() {
                    @Override
                    public final void a(Object obj) {
                        is6 a;
                        String str2 = (String) obj;
                        mr9 mr9Var = mr9.this;
                        mr9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = is6.a(str2, u0, M)) == null) {
                            return;
                        }
                        aq9 aq9Var = mr9Var.S3;
                        if (aq9Var != null) {
                            aq9Var.d();
                        }
                        ar9 ar9Var2 = mr9Var.w3;
                        if (ar9Var2 != null) {
                            ar9Var2.e(false);
                        }
                        bp9 bp9Var2 = bp9Var;
                        bp9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = bp9Var2.getText();
                        int max = Math.max(0, Math.min(B, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        aq9 aq9Var2 = mr9Var.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.h();
                        }
                        mr9Var.q3.onContentChanged();
                        int min = Math.min(max + 1, bp9Var2.length());
                        bp9Var2.P();
                        mr9Var.post(new pq9(bp9Var2, min, (byte) 3));
                    }
                }, cybVar);
            }
        }
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        wu9 wu9Var = this.r4;
        if (this.K3 && wu9Var != null && this.G3 == wu9Var && (o = wu9Var.o((int) ((f - wu9Var.getLeft()) - getLeft()), (int) ((f2 - wu9Var.getTop()) - getTop()))) != null && o != this.N3) {
            this.N3 = o;
            wu9Var.y(this.M3, o);
        }
    }

    public final dr9 j2() {
        int i;
        int i2;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w() && !J3()) {
            wl0 H4 = H4(ar9Var.p0);
            ArrayList arrayList = this.u3;
            int indexOf = arrayList.indexOf(H4);
            int indexOf2 = arrayList.indexOf(H4(ar9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    wl0 wl0Var = (wl0) arrayList.get(i3);
                    if (wl0Var.i || A3(wl0Var)) {
                        return null;
                    }
                }
                return new dr9(this, i, i2, ar9Var.r0, ar9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void j4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.j4():void");
    }

    public final void j5() {
        jv9 jv9Var;
        wl0 wl0Var;
        gv9 gv9Var;
        qg9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.h3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof jv9) && (wl0Var = (jv9Var = (jv9) childAt).y) != null && (gv9Var = jv9Var.E) != null) {
                jv9Var.d(wl0Var, gv9Var, jv9Var.F);
            }
        }
        post(new jq9(this, itemAnimator, (byte) 0));
    }

    public final int k2(int i) {
        bp9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        jv9 x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        wl0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return jv9.y(H4.b).length();
    }

    public final boolean k3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.k3(android.view.KeyEvent):boolean");
    }

    public final void k4(int i) {
        View J4 = J4(i);
        if (J4 instanceof ho9) {
            ((ho9) J4).b();
        }
    }

    public final void k5(wl0 wl0Var, String str) {
        wl0 wl0Var2;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    aq9 aq9Var = this.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    jv9 x2 = x2(this.u3.indexOf(wl0Var));
                    if (x2 != null && (wl0Var2 = x2.y) != null) {
                        x2.J(wl0Var2.b, true);
                        x2.I = null;
                        x2.B();
                    }
                    aq9 aq9Var2 = this.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage l2() {
        if (n3()) {
            ArrayList<TL_iv.PageBlock> c3 = c3();
            if (c3.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2();
            richMessage.documents = B2();
            return richMessage;
        }
        return null;
    }

    public final boolean l3(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.l3(android.view.MotionEvent):boolean");
    }

    public final void l4(int i) {
        wl0 H4 = H4(i);
        bp9 L2 = L2(i);
        if (A3(H4) && L2 != null) {
            ((TL_iv.pageBlockDetails) H4.b).title = lv9.f(L2.getText());
        }
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        wl0 wl0Var;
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
            mr9 mr9Var = this;
            ArrayList arrayList2 = mr9Var.u3;
            wl0 wl0Var2 = (wl0) arrayList2.get(i9);
            if (wl0Var2.k.size() > i8 || (i5 = wl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (wl0Var2.d > 0) {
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
            boolean H3 = H3(wl0Var2.b);
            if (!H3) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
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
            if (H3) {
                M2(wl0Var2, arrayList3);
            }
            while (i11 < i7) {
                wl0 wl0Var3 = (wl0) arrayList2.get(i11);
                if (wl0Var3.k.size() > i8) {
                    break;
                }
                wl0Var = wl0Var2;
                int i12 = wl0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (H3(wl0Var3.b)) {
                            M2(wl0Var3, arrayList3);
                            i11++;
                            wl0Var2 = wl0Var;
                        }
                    } else {
                        if (wl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        mr9 mr9Var2 = mr9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = mr9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        mr9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        wl0Var2 = wl0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            wl0Var = wl0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!H3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = ds1.q(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = wl0Var.e;
                    tL_pageListOrderedItemText.checked = wl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = wl0Var.e;
                    tL_pageListItemText.checked = wl0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!H3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = ds1.q(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = wl0Var.e;
                        tL_pageListOrderedItemBlocks.checked = wl0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = wl0Var.e;
                        tL_pageListItemBlocks.checked = wl0Var.f;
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

    public final boolean m3(defpackage.wu9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.m3(wu9, int, int):boolean");
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof jv9) {
            ((jv9) J4).v();
        }
    }

    public final void m5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.m5(java.lang.CharSequence):void");
    }

    public final boolean n2() {
        bp9 editText;
        int length;
        int B;
        int A;
        Editable text;
        as9[] as9VarArr;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w() && ar9Var.p0 == ar9Var.s0) {
            if (O3()) {
                int i = ar9Var.p0;
                int i2 = ar9Var.q0;
                if (i2 == ar9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (B = g37.B(ar9Var.r0, ar9Var.u0, (length = editText.length()), 0)) < (A = g37.A(ar9Var.r0, ar9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && B < A) {
                            for (as9 as9Var : (as9[]) text.getSpans(B, A, as9.class)) {
                                if (text.getSpanStart(as9Var) >= A || text.getSpanEnd(as9Var) <= B) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(ar9Var.p0);
                } else if (z3()) {
                    editText = v2(ar9Var.p0);
                } else if (J3()) {
                    editText = r4(ar9Var.p0);
                } else {
                    jv9 P4 = P4();
                    if (P4 != null) {
                        editText = P4.getEditText();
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

    public final boolean n3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.n3():boolean");
    }

    public final void n4(int i, int i2) {
        zu9 m;
        View J4 = J4(i);
        if (J4 instanceof wu9) {
            wu9 wu9Var = (wu9) J4;
            if (i2 == 0) {
                wu9Var.w();
                return;
            }
            TL_iv.pageTableCell g = wu9Var.g(i2);
            if (g != null && (m = wu9Var.getGrid().m(g)) != null) {
                jtb.d(g, m.a.getText());
            }
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((wl0) this.u3.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.V3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.V3);
        this.j3 = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        View H;
        int i5 = i4 - i2;
        int i6 = this.T3;
        if (i6 > 0 && i5 < i6) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            if (findFocus == null) {
                H = null;
            } else {
                H = H(findFocus);
            }
            if (H != null) {
                int M = (bm.M(8.0f) + H.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new cq9(this, M, (byte) 3));
                }
            }
        }
        this.T3 = i5;
    }

    public final boolean p2(wl0 wl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (wl0Var != null && (indexOf = (arrayList = this.u3).indexOf(wl0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            wl0 wl0Var2 = (wl0) arrayList.get(indexOf);
            if (wl0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((wl0) arrayList.get(indexOf - 1)).c < wl0Var2.c) {
                return false;
            }
            if (s3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (x67 x67Var : U3((wl0) arrayList.get(i))) {
                if (x67Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(bp9 bp9Var) {
        if (bp9Var == null) {
            return;
        }
        bp9Var.d2 = this.s3;
        bp9Var.setInlineButtonContext(this.o3);
        bp9Var.setInlineButtonClickListener(new nq9(this));
    }

    public final boolean q2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size() && H3(((wl0) arrayList.get(i)).b) && ((wl0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jv9) {
                jv9 jv9Var = (jv9) childAt;
                jv9Var.f.m();
                jv9Var.h.m();
            } else if (childAt instanceof wu9) {
                wu9 wu9Var = (wu9) childAt;
                yu9 yu9Var = wu9Var.w;
                wu9Var.r.m();
                for (int i2 = 0; i2 < yu9Var.getChildCount(); i2++) {
                    View childAt2 = yu9Var.getChildAt(i2);
                    if (childAt2 instanceof zu9) {
                        ((zu9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ho9) {
                ((ho9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof oo9) {
                ((oo9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof jv9) || (layout = ((jv9) J4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean r2() {
        int[] M4 = M4();
        if (M4 == null) {
            return s2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (s2((wl0) this.u3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        ar9 ar9Var = this.w3;
        if (ar9Var != null) {
            if (z) {
                ar9Var.e(false);
            } else {
                bm.r(ar9Var.m0);
                ar9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final bp9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof jv9) {
            return ((jv9) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(wl0 wl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (wl0Var == null || (indexOf = (arrayList = this.u3).indexOf(wl0Var)) < 0 || wl0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((wl0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean s3(int i) {
        if (((wl0) this.u3.get(i)).c + 1 <= oj7.s1(this.o3).n4.k0.f() - 6) {
            return true;
        }
        return false;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.s3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.a4 = z;
    }

    public void setFileRefParentObject(db7 db7Var) {
        this.r3 = db7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.W3 = new ArrayList();
        ArrayList arrayList = this.u3;
        Z2(arrayList, rs9.b(charSequence), this.v3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.W3.add((wl0) arrayList.get(size));
        }
        this.h3.O(false);
    }

    public final boolean t2() {
        aq9 aq9Var = this.S3;
        if (aq9Var != null) {
            if (aq9Var.e || !aq9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        boolean z3;
        wl0 wl0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                wl0 wl0Var2 = (wl0) arrayList.get(i);
                if (z) {
                    if (wl0Var2.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (wl0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = wl0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || q2(i)) && s3(i)) {
                        if (i > 0) {
                            wl0Var = (wl0) arrayList.get(i - 1);
                        } else {
                            wl0Var = null;
                        }
                        if (z3) {
                            wl0Var2.c = 1;
                            if (wl0Var != null && wl0Var.d > 0) {
                                i3 = 1;
                            }
                            wl0Var2.d = i3;
                            return true;
                        }
                        wl0Var2.c = wl0Var.c;
                        if (wl0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        wl0Var2.d = i2;
                        wl0Var2.e = false;
                        wl0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((wl0) arrayList.get(i - 1)).c >= wl0Var2.c)) && s3(i)) {
                    wl0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(wl0 wl0Var, x67 x67Var) {
        kr9 kr9Var = this.q3;
        IdentityHashMap identityHashMap = this.j4;
        IdentityHashMap identityHashMap2 = this.i4;
        if (x67Var == null) {
            for (x67 x67Var2 : U3(wl0Var)) {
                ps9 ps9Var = (ps9) identityHashMap2.remove(x67Var2);
                if (ps9Var != null) {
                    ps9Var.b();
                }
                ls9 ls9Var = (ls9) identityHashMap.remove(x67Var2);
                if (ls9Var != null) {
                    ls9Var.a();
                }
            }
            ArrayList arrayList = this.u3;
            int indexOf = arrayList.indexOf(wl0Var);
            if (indexOf >= 0) {
                aq9 aq9Var = this.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                arrayList.remove(indexOf);
                this.h3.O(true);
                aq9 aq9Var2 = this.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
            }
            kr9Var.onContentChanged();
            return;
        }
        ps9 ps9Var2 = (ps9) identityHashMap2.remove(x67Var);
        if (ps9Var2 != null) {
            ps9Var2.b();
        }
        ls9 ls9Var2 = (ls9) identityHashMap.remove(x67Var);
        if (ls9Var2 != null) {
            ls9Var2.a();
        }
        aq9 aq9Var3 = this.S3;
        if (aq9Var3 != null) {
            aq9Var3.d();
        }
        y4(wl0Var, x67Var);
        aq9 aq9Var4 = this.S3;
        if (aq9Var4 != null) {
            aq9Var4.h();
        }
        kr9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        wl0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i == i2) {
                G2 = (wl0) this.u3.get(i);
            } else {
                u4(i, i2, z);
                return;
            }
        } else {
            G2 = G2();
        }
        if (G2 != null) {
            c4(G2, z);
        }
    }

    public final boolean u4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.u3;
            if (i2 < arrayList.size()) {
                aq9 aq9Var = this.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (t3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    wl0 wl0Var = (wl0) arrayList.get(i);
                    if (wl0Var.c >= 1 && (i == 0 || ((wl0) arrayList.get(i - 1)).c < wl0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (t3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    A4();
                    if (findFocus() instanceof bp9) {
                        a2();
                    } else {
                        this.h3.O(false);
                    }
                    aq9 aq9Var2 = this.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final bp9 v2(int i) {
        View J4 = J4(i);
        if (J4 instanceof ho9) {
            return ((ho9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(wl0 wl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = wl0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.v3.containsKey(l))) {
                wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                wl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    wl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = nu9.b;
                kic M = kic.M(nu9.class);
                M.H = wl0Var2;
                M.I = this.o4;
                arrayList2.add(M);
                this.y4.add(wl0Var2);
            }
        }
    }

    public final void v4(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof js9) {
            js9 js9Var = (js9) J1;
            ArrayList arrayList = js9Var.E;
            if (js9Var.a != null) {
                js9Var.p();
                if (js9Var.a0 >= arrayList.size()) {
                    js9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                js9Var.q(false);
                js9Var.requestLayout();
                js9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        wl0 wl0Var;
        int i2;
        ArrayList arrayList = this.u3;
        wl0 wl0Var2 = (wl0) arrayList.get(i);
        int i3 = wl0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            wl0Var2.c = i4;
            if (i4 == 0) {
                wl0Var2.d = 0;
                wl0Var2.e = false;
                wl0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (wl0Var = (wl0) arrayList.get(i)).c) > i3) {
                    wl0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void w3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.w3():void");
    }

    public final void w4() {
        post(new i92(this, (byte) 3));
    }

    public final jv9 x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.g3.m(i);
        if (!(m instanceof jv9)) {
            return null;
        }
        return (jv9) m;
    }

    public final void x3(defpackage.wl0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.x3(wl0):void");
    }

    public final void x4(int i) {
        ArrayList arrayList = this.u3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            wl0 wl0Var = (wl0) arrayList.get(max);
            if (wl0Var.c > 0) {
                View J1 = J1(wl0Var);
                if (J1 instanceof jv9) {
                    ((jv9) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.t3 = null;
        this.k4 = null;
        this.l4 = null;
        this.S3 = new aq9(this.x4);
        I4();
        this.S3.j();
        kr9 kr9Var = this.q3;
        if (kr9Var != null) {
            kr9Var.H();
        }
    }

    public final void y4(wl0 wl0Var, x67 x67Var) {
        int i;
        if (wl0Var == null) {
            return;
        }
        if (E3(wl0Var.b)) {
            ArrayList j3 = j3(wl0Var.b);
            ArrayList arrayList = wl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(x67Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                wl0Var.h.remove(i);
                if (j3 != null && i < j3.size()) {
                    j3.remove(i);
                }
            }
            if (wl0Var.h.isEmpty()) {
                z4(wl0Var);
                return;
            }
            int size = wl0Var.h.size();
            vjc vjcVar = this.h3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = wl0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
                wl0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                wl0Var.g = (x67) wl0Var.h.get(0);
                wl0Var.h = null;
                vjcVar.O(true);
                v4(wl0Var);
                return;
            }
            vjcVar.O(true);
            v4(wl0Var);
            return;
        }
        z4(wl0Var);
    }

    public final boolean z3() {
        int i;
        ar9 ar9Var = this.w3;
        if (ar9Var != null && ar9Var.w() && (i = ar9Var.p0) == ar9Var.s0 && i >= 0 && i < this.y4.size()) {
            return J4(i) instanceof ho9;
        }
        return false;
    }

    public final void z4(wl0 wl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.h3.O(true);
        }
    }
}
