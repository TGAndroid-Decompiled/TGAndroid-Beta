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
import android.view.ViewGroup;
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
public final class jq9 extends gic {
    public static final ArrayList B4 = new ArrayList();
    public int A3;
    public int A4;
    public boolean B3;
    public float C3;
    public float D3;
    public float E3;
    public float F3;
    public View G3;
    public k92 H3;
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
    public wo9 S3;
    public int T3;
    public yn9 U3;
    public final m92 V3;
    public ArrayList W3;
    public int X3;
    public int Y3;
    public int Z3;
    public boolean a4;
    public vl0 b4;
    public boolean c4;
    public final bq9 d4;
    public final hp9 e4;
    public final cq9 f4;
    public final dq9 g4;
    public final eq9 h4;
    public final IdentityHashMap i4;
    public final IdentityHashMap j4;
    public vl0 k4;
    public vl0 l4;
    public final fq9 m4;
    public final pp9 n4;
    public final int o3;
    public final qp9 o4;
    public final iwb p3;
    public final rp9 p4;
    public final hq9 q3;
    public final sp9 q4;
    public pa7 r3;
    public rt9 r4;
    public boolean s3;
    public wz5 s4;
    public TL_iv.RichMessage t3;
    public int t4;
    public final ArrayList u3;
    public int u4;
    public final HashMap v3;
    public final ip9 v4;
    public final xp9 w3;
    public final tp9 w4;
    public final avb x3;
    public final n19 x4;
    public int y3;
    public final ArrayList y4;
    public int z3;
    public dj9 z4;

    public jq9(Context context, int i, iwb iwbVar, hq9 hq9Var) {
        super(context, i, 0, false, new mq8(r1, (byte) 14), new qj9(r1, (byte) 4), null, iwbVar);
        this.s3 = true;
        this.u3 = new ArrayList();
        this.v3 = new HashMap();
        this.y3 = -1;
        this.z3 = -1;
        this.A3 = 0;
        this.V3 = new m92(this, (byte) 3);
        this.a4 = true;
        this.d4 = new bq9(this);
        this.e4 = new hp9(this);
        this.f4 = new cq9(this);
        this.g4 = new dq9(this);
        this.h4 = new eq9(this);
        this.i4 = new IdentityHashMap();
        this.j4 = new IdentityHashMap();
        this.m4 = new fq9(this);
        this.n4 = new pp9(this);
        this.o4 = new qp9(this);
        this.p4 = new rp9(this);
        this.q4 = new sp9(this);
        this.t4 = -1;
        this.u4 = -1;
        this.v4 = new ip9(this);
        this.w4 = new tp9(this);
        n19 n19Var = new n19(this, (byte) 6);
        this.x4 = n19Var;
        this.y4 = new ArrayList();
        this.A4 = -1;
        jq9[] jq9VarArr = {this};
        this.o3 = i;
        this.p3 = iwbVar;
        this.q3 = hq9Var;
        this.h3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new mq8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        G1(true);
        xp9 xp9Var = new xp9(this, hq9Var);
        this.w3 = xp9Var;
        xp9Var.Q(this);
        xp9Var.z0 = this.g3;
        avb m = xp9Var.m(context);
        this.x3 = m;
        bm.E2(m);
        xp9Var.D = new zp9(this, hq9Var);
        j(new ok1(this, hq9Var, (byte) 11));
        this.S3 = new wo9(n19Var);
    }

    public static boolean A3(vl0 vl0Var) {
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !fu9.y(pageBlock).isEmpty()) {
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

    public static boolean I3(vl0 vl0Var) {
        if (vl0Var != null && !vl0Var.i && !A3(vl0Var) && (vl0Var.b instanceof TL_iv.pageBlockParagraph) && vl0Var.c == 0 && vl0Var.d == 0 && !vl0Var.e && vl0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void M2(vl0 vl0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            i67 i67Var = vl0Var.g;
            if (i67Var != null && i67Var.b()) {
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
            i67 i67Var2 = vl0Var.g;
            if (i67Var2 != null && i67Var2.b()) {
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
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock4 = vl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock4);
                List U3 = U3(vl0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; j3 != null && i3 < j3.size() && i3 < U3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i3);
                    if (((i67) U3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            en9.d(pageBlock5);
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
                    en9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                i67 i67Var3 = vl0Var.g;
                if (i67Var3 != null && i67Var3.b()) {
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
                i67 i67Var4 = vl0Var.g;
                if (i67Var4 != null && (document = i67Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (i67Var4 != null && i67Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = vl0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        en9.d(pageBlock7);
                        arrayList.add(vl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = ar9.N;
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
                                    orb.c(pagetablecell, "");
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

    public static TL_iv.PageBlock Q3(vl0 vl0Var, i67 i67Var) {
        int i;
        boolean E3 = E3(vl0Var.b);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock);
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(i67Var);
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

    public static void R3(defpackage.jq9[] r20, java.util.ArrayList r21, defpackage.bic r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.R3(jq9[], java.util.ArrayList, bic):void");
    }

    public static List U3(vl0 vl0Var) {
        if (vl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(vl0Var.b)) {
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        i67 i67Var = vl0Var.g;
        if (i67Var != null) {
            return Collections.singletonList(i67Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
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

    public static yn9 V3(View view) {
        if (view instanceof fu9) {
            return ((fu9) view).getEditText();
        }
        if (view instanceof fn9) {
            return ((fn9) view).getCaptionEditText();
        }
        if (view instanceof mn9) {
            return ((mn9) view).getEditText();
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

    public static rt9 X2(yn9 yn9Var) {
        for (ViewParent parent = yn9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof rt9) {
                return (rt9) parent;
            }
        }
        return null;
    }

    public static i67 X3(hu6 hu6Var, String str) {
        boolean z;
        int i;
        i67 i67Var = new i67();
        i67Var.b = hu6Var.b;
        i67Var.e = str;
        i67Var.j = hu6Var.F;
        i67Var.k = hu6Var.G;
        String str2 = hu6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = hu6Var.J;
        }
        i67Var.l = i;
        if (!z) {
            i2 = hu6Var.K;
        }
        i67Var.m = i2;
        i67Var.a = (byte) 1;
        i67Var.f = 0.0f;
        return i67Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(hu9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!orb.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                        arrayList.add(new vl0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        Z2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        vl0 vl0Var = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        vl0Var.i = true;
                        arrayList.add(vl0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = in9.a();
                        Z2(arrayList, pageblockblockquoteblocks.blocks, map);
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
                    R2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout Z4(rt9 rt9Var, boolean z) {
        int i;
        ut9 m;
        orb model = rt9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : rt9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (orb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = rt9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return rt9Var;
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

    public static int[] l5(rt9 rt9Var) {
        int i;
        int i2;
        orb orbVar = rt9Var.G;
        if (orbVar != null) {
            i = orbVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            yn9 n = rt9Var.n(i);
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

    public static boolean o4(yn9 yn9Var, float f, float f2) {
        int[] iArr;
        if (yn9Var != null && yn9Var.getVisibility() == 0) {
            yn9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= yn9Var.getWidth() && f4 <= yn9Var.getHeight()) {
                int offsetForPosition = yn9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                yn9Var.Q();
                yn9Var.setSelection(Math.max(0, Math.min(offsetForPosition, yn9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, vl0 vl0Var, boolean z) {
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
        return op9.y(16.0f, Math.max(0, i - size), bm.M(2.0f));
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fu9) {
                ((fu9) childAt).setLocked(z);
            } else if (childAt instanceof rt9) {
                ((rt9) childAt).setLocked(z);
            } else if (childAt instanceof fn9) {
                ((fn9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof mn9) {
                ((mn9) childAt).setLocked(z);
            } else if (childAt instanceof qn9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(vl0 vl0Var, vl0 vl0Var2) {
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
            vl0 vl0Var = (vl0) arrayList.get(i);
            boolean z = vl0Var.i;
            ArrayList arrayList2 = vl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new h11((byte) 1));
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
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.v3.remove(l);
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

    public final void A4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (vl0Var.c > 0 && vl0Var.d > 0 && !H3(vl0Var.b)) {
                    int i2 = vl0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        vl0 vl0Var2 = (vl0) arrayList.get(i4);
                        int i5 = vl0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !H3(vl0Var2.b)) {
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

    public final ArrayList B2() {
        TLRPC.Document document;
        i67 i67Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u3;
            if (i < arrayList2.size()) {
                vl0 vl0Var = (vl0) arrayList2.get(i);
                if ((vl0Var.b instanceof TL_iv.pageBlockDocument) && (i67Var = vl0Var.g) != null && i67Var.b() && (document2 = vl0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) vl0Var.b).document_id = document2.id;
                }
                for (i67 i67Var2 : U3(vl0Var)) {
                    if (i67Var2.b() && (document = i67Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(i67Var2.h);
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
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w() && (i = xp9Var.p0) == xp9Var.s0 && A3(H4(i))) {
            return true;
        }
        return false;
    }

    public final void B4(String str) {
        xp9 xp9Var = this.w3;
        Z1(xp9Var.p0, xp9Var.r0, xp9Var.s0, xp9Var.u0, str.split("\n", -1));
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
            for (i67 i67Var : U3((vl0) arrayList2.get(i))) {
                if (i67Var.b() && (document = i67Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(i67Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final i67 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                i67 i67Var = new i67();
                i67Var.c = true;
                i67Var.a = (byte) 2;
                i67Var.h = V2;
                i67Var.i = V2;
                return i67Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                i67 i67Var2 = new i67();
                i67Var2.d = true;
                i67Var2.a = (byte) 2;
                i67Var2.h = V22;
                return i67Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    i67 i67Var3 = new i67();
                    i67Var3.b = true;
                    i67Var3.a = (byte) 2;
                    i67Var3.h = V23;
                    i67Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            i67Var3.j = tL_documentAttributeVideo.w;
                            i67Var3.k = tL_documentAttributeVideo.h;
                            return i67Var3;
                        }
                    }
                    return i67Var3;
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
                            for (i67 i67Var4 : U3((vl0) this.u3.get(i3))) {
                                if (i67Var4 != null && (photo = i67Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = hr9.a;
                            synchronized (hr9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) hr9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    i67 i67Var5 = new i67();
                    i67Var5.a = (byte) 2;
                    i67Var5.g = photo;
                    i67Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = hf4.x(photo.sizes, bm.a1(false), false, null, false);
                    if (x != null) {
                        i67Var5.j = x.w;
                        i67Var5.k = x.h;
                    }
                    return i67Var5;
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
            for (i67 i67Var : U3((vl0) arrayList2.get(i))) {
                if (i67Var.b() && (photo = i67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(i67Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(vl0 vl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.t3 != null && vl0Var != null && (pageBlock = vl0Var.b) != null) {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock2 = vl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock2);
                vl0Var.h = new ArrayList();
                if (j3 != null) {
                    for (int i = 0; i < j3.size(); i++) {
                        i67 C4 = C4((TL_iv.PageBlock) j3.get(i));
                        ArrayList arrayList = vl0Var.h;
                        if (C4 == null) {
                            C4 = new i67();
                        }
                        arrayList.add(C4);
                    }
                    return;
                }
                return;
            }
            i67 C42 = C4(pageBlock2);
            if (C42 != null) {
                vl0Var.g = C42;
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
                for (i67 i67Var : U3((vl0) arrayList2.get(i))) {
                    if (i67Var.b() && (photo = i67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(i67Var.g);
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
            vl0 vl0Var = (vl0) obj;
            boolean E3 = E3(vl0Var.b);
            TL_iv.PageBlock pageBlock = vl0Var.b;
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
                        i67 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    vl0Var.h = arrayList4;
                    arrayList2.add(vl0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(vl0Var);
            } else {
                i67 C42 = C4(pageBlock);
                if (C42 != null) {
                    vl0Var.g = C42;
                    arrayList2.add(vl0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void F2() {
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            wo9Var.h();
        }
        ArrayList arrayList = this.u3;
        SpannableStringBuilder g = or9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.v3;
        hashMap.clear();
        this.t3 = null;
        Z2(arrayList, or9.b(g), hashMap);
        this.h3.O(false);
        wo9 wo9Var2 = this.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        hq9 hq9Var = this.q3;
        if (hq9Var != null) {
            hq9Var.onContentChanged();
            hq9Var.F();
        }
    }

    public final void F4(int i, int i2, int i3) {
        yn9 editText;
        if (i >= 0) {
            View m = this.g3.m(i);
            if (m instanceof fu9) {
                fu9 fu9Var = (fu9) m;
                if (i2 == 1 && fu9Var.l()) {
                    editText = fu9Var.getAuthorEditText();
                } else {
                    editText = fu9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof rt9) {
                rt9 rt9Var = (rt9) m;
                yn9 n = rt9Var.n(i2);
                if (n == null) {
                    n = rt9Var.n(0);
                }
                if (n != null) {
                    n.Q();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof fn9) {
                yn9 captionEditText = ((fn9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final vl0 G2() {
        int i;
        vl0 H4;
        vl0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        xp9 xp9Var = this.w3;
        if (xp9Var != null && (i = xp9Var.p0) >= 0 && (H4 = H4(i)) != null) {
            return H4;
        }
        return null;
    }

    public final void G4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof vm9) {
                vm9 vm9Var = (vm9) childAt;
                vm9Var.b.a(vm9Var.a, new qj9(vm9Var, (byte) 1));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        xp9 xp9Var = this.w3;
        int i = xp9Var.p0;
        int i2 = xp9Var.r0;
        int i3 = xp9Var.s0;
        if (!Z1(i, i2, i3, xp9Var.u0, new String[]{""})) {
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
                vl0 vl0Var = (vl0) arrayList3.get(max);
                if (vl0Var.t == 0 && arrayList.indexOf(vl0Var) >= 0) {
                    arrayList2.add(vl0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                wo9 wo9Var = this.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.v3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((vl0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                A2();
                Z3();
                A4();
                xp9Var.e(false);
                this.h3.O(false);
                wo9 wo9Var2 = this.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
                post(new dp9(this, (vl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final vl0 H4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.y4;
            if (i < arrayList.size()) {
                return (vl0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean I2() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            xp9Var.e(false);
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
        arrayList.add(new vl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.h3.O(false);
    }

    public final void J2() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null) {
            xp9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.i4;
        for (mr9 mr9Var : identityHashMap.values()) {
            mr9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.j4;
        for (ir9 ir9Var : identityHashMap2.values()) {
            ir9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        vl0 H4;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w() && (i = xp9Var.p0) == xp9Var.s0 && i >= 0 && i < this.y4.size() && xp9Var.q0 == 1 && xp9Var.t0 == 1 && (H4 = H4(i)) != null && fu9.n(H4.b)) {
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
            if (A3((vl0) arrayList.get(i3))) {
                i2++;
            } else if (((vl0) arrayList.get(i3)).i) {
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
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (!vl0Var.i && !A3(vl0Var)) {
                        if (!vl0Var.k.isEmpty() || fu9.n(vl0Var.b)) {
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
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            int indexOf = arrayList.indexOf(H4(xp9Var.p0));
            int indexOf2 = arrayList.indexOf(H4(xp9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        vl0 T2 = T2();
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

    public final yn9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (!(J4 instanceof mn9)) {
            return null;
        }
        return ((mn9) J4).getEditText();
    }

    public final boolean L3() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            int i = xp9Var.p0;
            int i2 = xp9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    vl0 H4 = H4(i);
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
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            if (O3()) {
                int i5 = xp9Var.p0;
                int i6 = xp9Var.q0;
                int i7 = xp9Var.t0;
                int i8 = xp9Var.r0;
                int i9 = xp9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    yn9 X4 = X4(i5, i10);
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
                yn9 L2 = L2(xp9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(xp9Var.r0, xp9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(xp9Var.r0, xp9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                yn9 v2 = v2(xp9Var.p0);
                if (v2 != null) {
                    int i11 = xp9Var.r0;
                    int i12 = xp9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), v2.length())) < Math.max(0, Math.min(Math.max(i11, i12), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i13 = xp9Var.p0;
                if (J3) {
                    yn9 r4 = r4(i13);
                    if (r4 != null) {
                        int i14 = xp9Var.r0;
                        int i15 = xp9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), r4.length())) < Math.max(0, Math.min(Math.max(i14, i15), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = xp9Var.s0;
                    int i17 = xp9Var.r0;
                    int i18 = xp9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.y4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            vl0 H4 = H4(i19);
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
        hq9 hq9Var = this.q3;
        if (hq9Var != null) {
            hq9Var.q();
        }
    }

    public final boolean M3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.M3(int, int, int, int, int):boolean");
    }

    public final int[] M4() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null) {
            int i = xp9Var.p0;
            int i2 = xp9Var.s0;
            if (i >= 0 && i2 >= 0) {
                vl0 H4 = H4(i);
                vl0 H42 = H4(i2);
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
        hq9 hq9Var = this.q3;
        if (hq9Var != null) {
            hq9Var.z();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            yn9 X4 = X4(i2, i9);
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

    public final void N4(yn9 yn9Var) {
        yn9Var.d2 = this.s3;
        yn9Var.E(new k92(this, (byte) 4));
    }

    @Override
    public final void O1(ig9 ig9Var) {
        hq9 hq9Var = this.q3;
        if (hq9Var != null && ig9Var != null) {
            View view = ig9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.c4 = hq9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean O3() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            int i = xp9Var.p0;
            int i2 = xp9Var.s0;
            vl0 H4 = H4(i);
            if (i == i2 && H4 != null && (H4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O4(defpackage.rt9 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.O4(rt9):void");
    }

    @Override
    public final void P1(ig9 ig9Var) {
        vl0 vl0Var = this.b4;
        this.b4 = null;
        this.c4 = false;
        if (vl0Var != null) {
            wo9 wo9Var = this.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            z4(vl0Var);
            wo9 wo9Var2 = this.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            hq9 hq9Var = this.q3;
            if (hq9Var != null) {
                hq9Var.onContentChanged();
            }
        } else if (ig9Var != null) {
            View view = ig9Var.a;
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
        wz5 wz5Var = this.s4;
        if (wz5Var != null) {
            this.s4 = null;
            wz5Var.v();
        }
        rt9 rt9Var = this.r4;
        if (rt9Var != null) {
            LinkedHashSet linkedHashSet = rt9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rt9Var.w.invalidate();
                rt9Var.v();
            }
            this.r4 = null;
        }
        this.u4 = -1;
        this.t4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        fs fsVar = xi7.s1(this.o3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((vl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = c3.size() + obj.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            xo9.b((TL_iv.PageBlock) c3.get(i3), 1, obj);
        }
        if (obj.a > fsVar.i0.f() || obj.b > fsVar.j0.f() || obj.c > fsVar.k0.f() || obj.d > fsVar.l0.f() || obj.e > fsVar.m0.f()) {
            return false;
        }
        return true;
    }

    public final fu9 P4() {
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            int i = xp9Var.p0;
            int i2 = xp9Var.s0;
            vl0 H4 = H4(i);
            if (i == i2 && H4 != null && D3(H4.b)) {
                return x2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Q1(ig9 ig9Var) {
        int b;
        sgc G;
        vl0 vl0Var = null;
        if (ig9Var != null && (b = ig9Var.b()) >= 0 && (G = this.h3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof vl0) {
                vl0Var = (vl0) obj;
            }
        }
        this.b4 = vl0Var;
        this.c4 = false;
        hq9 hq9Var = this.q3;
        if (hq9Var != null) {
            hq9Var.j();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (A3(H4(i))) {
                yn9 L2 = L2(i);
                if (L2 != null) {
                    return L2.getText();
                }
                return null;
            } else if (J3()) {
                yn9 r4 = r4(i);
                if (r4 != null) {
                    return r4.getText();
                }
                return null;
            } else {
                vl0 H4 = H4(i);
                if (H4 != null && D3(H4.b)) {
                    int k2 = k2(i);
                    if (op9.g(i2, i4, k2, 0) < j07.A(i2, i4, k2, 0)) {
                        fu9 x2 = x2(i);
                        if (x2 != null) {
                            return x2.getEditText().getText();
                        }
                        return fu9.z(H4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock R4(defpackage.vl0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.R4(vl0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final yn9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof yn9) {
            return (yn9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fu9) {
                return ((fu9) childAt).getEditText();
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
                int length = fu9.y(((vl0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, fu9.y(((vl0) this.W3.get(size2)).b).length()};
            }
        }
    }

    public final boolean S4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.S4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean T1(vl0 vl0Var, vl0 vl0Var2, int i) {
        float f;
        if (D3(vl0Var.b)) {
            TL_iv.PageBlock pageBlock = vl0Var2.b;
            ArrayList arrayList = vl0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(vl0Var2);
                if (J1 instanceof fu9) {
                    yn9 editText = ((fu9) J1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = fu9.z(vl0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (F3(vl0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = dy3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        fu9.b(vl0Var.b, editText.getText());
                        vl0Var2.b = vl0Var.b;
                        vl0Var2.c = vl0Var.c;
                        vl0Var2.d = vl0Var.d;
                        vl0Var2.e = vl0Var.e;
                        vl0Var2.f = vl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(vl0Var.k);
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

    public final vl0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fu9) {
                fu9 fu9Var = (fu9) childAt;
                if (fu9Var.getEditText().isFocused() || (fu9Var.l() && fu9Var.h.isFocused())) {
                    return fu9Var.getRow();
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
                vl0 vl0Var = (vl0) arrayList.get(i3);
                if (A3(vl0Var)) {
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

    public final void T4(View view) {
        ig9 U;
        int b;
        if (view != null && this.i3 != null && this.l3 && (U = U(view)) != null && (b = U.b()) >= 0 && this.h3.H(b) >= 0) {
            this.J3 = true;
            xp9 xp9Var = this.w3;
            if (xp9Var.w()) {
                xp9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.i3.s(U);
        }
    }

    public final void U1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.U1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final rt9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof yn9) {
            return X2((yn9) findFocus);
        }
        return null;
    }

    public final void U4(vl0 vl0Var, i67 i67Var, hu6 hu6Var) {
        float f;
        mr9 mr9Var = (mr9) this.i4.remove(i67Var);
        if (mr9Var != null) {
            mr9Var.b();
        }
        IdentityHashMap identityHashMap = this.j4;
        ir9 ir9Var = (ir9) identityHashMap.remove(i67Var);
        if (ir9Var != null) {
            ir9Var.a();
        }
        i67Var.a = (byte) 1;
        i67Var.f = 0.0f;
        ir9 ir9Var2 = new ir9(this.o3, hu6Var, new xo3((ViewGroup) this, (Object) i67Var, (Object) vl0Var, (byte) 29));
        identityHashMap.put(i67Var, ir9Var2);
        if (!ir9Var2.f && !ir9Var2.h && !ir9Var2.n) {
            ir9Var2.f = true;
            int i = hu6Var.F;
            int i2 = hu6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(hu6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            gnc gncVar = null;
            r8 = null;
            ArrayList arrayList = null;
            gncVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = hu6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                gnc gncVar2 = new gnc();
                gncVar2.a = 0L;
                gncVar2.d = 0.0f;
                long j = 3000;
                gncVar2.b = Math.min(3000L, hu6Var.t);
                while (true) {
                    long j2 = gncVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            gncVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        gncVar2.b = 3000L;
                        break;
                    }
                }
                gncVar2.e = (float) j;
                gncVar2.f = 1;
                gncVar2.g = 0;
                gncVar2.o = hu6Var.I;
                gncVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                gncVar2.r = j;
                gncVar2.n = 30;
                gncVar2.v = j;
                gncVar2.A = hu6Var.o;
                String str = hu6Var.k;
                if (str != null) {
                    gncVar2.B = str;
                    ArrayList arrayList2 = hu6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = hu6Var.q;
                    }
                    gncVar2.G = arrayList;
                } else {
                    gncVar2.B = hu6Var.j;
                    gncVar2.G = hu6Var.p;
                }
                gncVar2.I = true;
                zt6 zt6Var = hu6Var.A;
                if (zt6Var != null) {
                    int i5 = zt6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * zt6Var.e);
                    i2 = (int) (i2 * zt6Var.f);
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
                gncVar2.k = i7;
                gncVar2.h = i7;
                gncVar2.l = i8;
                gncVar2.i = i8;
                gncVar2.m = -1;
                gncVar2.t = true;
                gncVar2.c = 0L;
                gncVar = gncVar2;
            }
            ir9Var2.d = gncVar;
            if (gncVar != null && gncVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(hf4.A(4), "rich_anim_" + bna.p() + ".mp4").getAbsolutePath();
                ir9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                pa7 pa7Var = new pa7(ir9Var2.a, tL_message, null, false, false);
                ir9Var2.c = pa7Var;
                pa7Var.r0 = ir9Var2.d;
                dv7 f4 = dv7.f(ir9Var2.a);
                f4.a(ir9Var2, dv7.c2);
                f4.a(ir9Var2, dv7.d2);
                f4.a(ir9Var2, dv7.e2);
                MediaController.z().j0(ir9Var2.c, false, false, false);
                return;
            }
            ir9Var2.b();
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
            for (i67 i67Var : U3((vl0) this.u3.get(i3))) {
                if (i67Var != null && (document = i67Var.h) != null && document.id == j) {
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
        HashMap hashMap = hr9.a;
        synchronized (hr9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) hr9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void V4(vl0 vl0Var, i67 i67Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.i4;
        mr9 mr9Var = (mr9) identityHashMap.remove(i67Var);
        if (mr9Var != null) {
            mr9Var.b();
        }
        mr9 mr9Var2 = new mr9(this.o3, str, z, i, i2, i3, new wp9(this, i67Var, vl0Var));
        identityHashMap.put(i67Var, mr9Var2);
        mr9Var2.d();
    }

    public final void W1(vl0 vl0Var, hu6 hu6Var) {
        TL_iv.PageBlock pageblockvideo;
        jq9 jq9Var;
        if (vl0Var != null && G3(vl0Var.b)) {
            String str = hu6Var.h;
            if (str == null) {
                str = hu6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                wo9 wo9Var = this.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                i67 X3 = X3(hu6Var, str2);
                boolean c = ir9.c(hu6Var);
                if (!hu6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (E3(vl0Var.b)) {
                    j3(vl0Var.b).add(pageblockvideo);
                    ArrayList arrayList = vl0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        vl0Var.h = arrayList;
                    }
                    arrayList.add(X3);
                } else {
                    i67 i67Var = vl0Var.g;
                    if (i67Var != null && i67Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = vl0Var.b.caption;
                        en9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(vl0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        vl0Var.h = arrayList3;
                        arrayList3.add(vl0Var.g);
                        vl0Var.h.add(X3);
                        vl0Var.g = null;
                        vl0Var.b = pageblockcollage;
                    } else {
                        vl0Var.b = pageblockvideo;
                        vl0Var.g = X3;
                    }
                }
                this.h3.O(false);
                v4(vl0Var);
                if (c) {
                    U4(vl0Var, X3, hu6Var);
                    jq9Var = this;
                } else {
                    jq9Var = this;
                    jq9Var.V4(vl0Var, X3, str2, hu6Var.b, hu6Var.F, hu6Var.G, hu6Var.E);
                }
                wo9 wo9Var2 = jq9Var.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
                jq9Var.q3.onContentChanged();
            }
        }
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!vl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    vl0 vl0Var2 = (vl0) arrayList.get(i5);
                    if (A3(vl0Var2)) {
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

    public final Editable W4(vl0 vl0Var) {
        View J1 = J1(vl0Var);
        if (J1 instanceof fu9) {
            return ((fu9) J1).getEditText().getText();
        }
        return fu9.z(vl0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            wo9 wo9Var = this.S3;
            if (wo9Var != null) {
                wo9Var.d();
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
                    D4((vl0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.u3;
                int size = arrayList5.size();
                vl0 T2 = T2();
                if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && fu9.y(pageBlock).isEmpty()) {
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
                wo9 wo9Var2 = this.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
                hq9 hq9Var = this.q3;
                if (hq9Var != null) {
                    hq9Var.onContentChanged();
                }
            }
        }
    }

    public final yn9 X4(int i, int i2) {
        View J4 = J4(i);
        if (!(J4 instanceof rt9)) {
            return null;
        }
        return ((rt9) J4).n(i2);
    }

    public final vl0 Y1(vl0 vl0Var, int i) {
        int i2;
        ArrayList arrayList = this.y4;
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

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fu9) {
                fu9 fu9Var = (fu9) childAt;
                fu9Var.f.L();
                fu9Var.h.L();
            } else if (childAt instanceof fn9) {
                ((fn9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof mn9) {
                ((mn9) childAt).getEditText().L();
            }
        }
    }

    public final vl0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.y4;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (!vl0Var.i) {
                    if (vl0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = vl0Var.b;
                        if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final boolean Z1(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.Z1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (!vl0Var.k.isEmpty() && fu9.n(vl0Var.b)) {
                    long a = in9.a();
                    TL_iv.RichText h = fu9.h(vl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.v3.put(Long.valueOf(a), h);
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

    public final void a2() {
        fu9 fu9Var;
        vl0 vl0Var;
        cu9 cu9Var;
        this.h3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof fu9) && (vl0Var = (fu9Var = (fu9) childAt).y) != null && (cu9Var = fu9Var.E) != null) {
                fu9Var.d(vl0Var, cu9Var, fu9Var.F);
            }
        }
    }

    public final void a4(vl0 vl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0) {
            return;
        }
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        vl0Var2.k.addAll(vl0Var.k);
        arrayList.add(indexOf + 1, vl0Var2);
        A4();
        this.h3.O(false);
        wo9 wo9Var2 = this.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        post(new dp9(this, vl0Var2, (byte) 24));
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
                    wo9 wo9Var = this.S3;
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    if (K3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            vl0 vl0Var = (vl0) arrayList.get(i3);
                            boolean z2 = vl0Var.i;
                            ArrayList arrayList2 = vl0Var.k;
                            if (!z2 && !A3(vl0Var)) {
                                if (fu9.n(vl0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = vl0Var.b.text;
                                    vl0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    bh4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = in9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            vl0 vl0Var2 = (vl0) arrayList.get(i4);
                            boolean z3 = vl0Var2.i;
                            ArrayList arrayList3 = vl0Var2.k;
                            if (!z3 && !A3(vl0Var2)) {
                                if (fu9.n(vl0Var2.b)) {
                                    long a2 = in9.a();
                                    TL_iv.RichText h = fu9.h(vl0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.v3.put(Long.valueOf(a2), h);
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
                    A2();
                    Z3();
                    A4();
                    xp9 xp9Var = this.w3;
                    if (xp9Var != null && xp9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vl0 vl0Var3 = (vl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    vl0 vl0Var4 = (vl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.h3.O(false);
                    wo9 wo9Var2 = this.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                    if (z) {
                        post(new wd8(this, vl0Var3, vl0Var4, (byte) 28));
                    } else {
                        post(new dp9(this, vl0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        xp9 xp9Var;
        ArrayList arrayList = this.W3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            vl0 vl0Var = (vl0) this.W3.get(S3[0]);
            if (S3[0] != S32[0] && max != max2) {
                View J1 = J1(vl0Var);
                View J12 = J1(this.W3.get(S32[0]));
                if ((J1 instanceof fu9) && (J12 instanceof fu9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.u3;
                        int size = arrayList2.size();
                        xp9Var = this.w3;
                        if (i3 >= size) {
                            break;
                        }
                        xp9Var.W(i3, fu9.y(((vl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    fu9 fu9Var = (fu9) J1;
                    int length = fu9Var.getEditText().length();
                    if (S3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!xp9Var.i0(fu9Var, 0, S3[1], length)) {
                        fu9Var.A();
                        return true;
                    }
                    xp9Var.a0(0, S32[1], (fu9) J12);
                    return true;
                }
            } else {
                View J13 = J1(vl0Var);
                if (J13 instanceof fu9) {
                    fu9 fu9Var2 = (fu9) J13;
                    fu9Var2.A();
                    yn9 editText = fu9Var2.getEditText();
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
        jq9 jq9Var;
        int i4;
        int i5;
        jq9 jq9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.u3;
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
            } else if (A3(vl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = vl0Var.c;
                if (i8 <= 0) {
                    M2(vl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    jq9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (vl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        jq9Var = this;
                    } else {
                        z2 = false;
                        jq9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = jq9Var.m2(i6, i8, i4, i5, z2, iArr);
                    jq9Var2 = jq9Var;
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
                this = jq9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) k10.g(1, arrayList))) {
                bh4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean b4(defpackage.vl0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.b4(vl0, boolean):boolean");
    }

    public final void b5(defpackage.vl0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.b5(vl0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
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
                vl0 vl0Var = (vl0) arrayList6.get(i8);
                ArrayList arrayList7 = vl0Var.j;
                ArrayList arrayList8 = vl0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (vl0Var.i) {
                    if (!arrayList.isEmpty()) {
                        bh4.v(1, arrayList);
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
                        arrayList7.add((in9) arrayList.get(i11));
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
                                arrayList2.add(Long.valueOf(in9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && H3(vl0Var.b)) {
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
                    if (A3(vl0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) vl0Var.b).open;
                        in9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (fu9.n(vl0Var.b)) {
                        in9.a();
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

    public final boolean c4(defpackage.vl0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.c4(vl0, boolean):boolean");
    }

    public final boolean c5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.c5():boolean");
    }

    public final void d2(pa7 pa7Var) {
        TLRPC.Document F0;
        String str;
        if (pa7Var != null && (F0 = pa7Var.F0()) != null) {
            wo9 wo9Var = this.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            vl0 vl0Var = new vl0(pageblockaudio, 0, 0);
            i67 i67Var = new i67();
            vl0Var.g = i67Var;
            i67Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                i67 i67Var2 = vl0Var.g;
                i67Var2.i = F0;
                i67Var2.e = str;
                i67Var2.a = (byte) 1;
                i67Var2.f = 0.0f;
            } else {
                i67Var.h = F0;
                i67Var.i = F0;
                i67Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            x3(vl0Var);
            if (z) {
                i67 i67Var3 = vl0Var.g;
                String str2 = i67Var3.e;
                IdentityHashMap identityHashMap = this.i4;
                mr9 mr9Var = (mr9) identityHashMap.remove(i67Var3);
                if (mr9Var != null) {
                    mr9Var.b();
                }
                mr9 mr9Var2 = new mr9(this.o3, str2, F0, new vp9(this, i67Var3, vl0Var));
                identityHashMap.put(i67Var3, mr9Var2);
                mr9Var2.d();
            }
            wo9 wo9Var2 = this.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            this.q3.onContentChanged();
        }
    }

    public final boolean d3() {
        vl0 vl0Var;
        ArrayList arrayList = this.u3;
        if (arrayList.isEmpty()) {
            vl0Var = null;
        } else {
            vl0Var = (vl0) k10.g(1, arrayList);
        }
        if (vl0Var != null && !H3(vl0Var.b) && !vl0Var.i && !A3(vl0Var) && !N2(vl0Var.b)) {
            if (!(J1(vl0Var) instanceof fu9)) {
                return false;
            }
            h3(vl0Var);
            return true;
        }
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(vl0Var2);
        this.h3.O(false);
        wo9 wo9Var2 = this.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        post(new dp9(this, vl0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.R3) {
            return;
        }
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            wo9Var.h();
        }
        this.q3.g();
        w4();
    }

    public final boolean d5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.d5(android.view.View, float, float):boolean");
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
                arrayList = this.y4;
                if (i4 >= childCount) {
                    break;
                }
                int S = RecyclerView.S(getChildAt(i4));
                if (S >= 0 && S < arrayList.size()) {
                    vl0Var5 = (vl0) arrayList.get(S);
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
                if (this.z4 == null) {
                    dj9 dj9Var = new dj9(this);
                    this.z4 = dj9Var;
                    dj9Var.a(null, null, null, this.p3, 1);
                    g7f.a(this.z4, this.p3);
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
                            int S2 = RecyclerView.S(childAt);
                            if (S2 >= 0 && S2 < arrayList.size()) {
                                vl0Var = (vl0) arrayList.get(S2);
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
                            int s4 = s4(i6, vl0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, vl0Var7, false);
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
                                int x = j07.x(16.0f, getWidth(), M);
                                if (x - M2 > bm.M(8.0f)) {
                                    float floor = (float) Math.floor(bna.T0 / 3.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(M2, s4 + f2, x, f4 - s42);
                                    vl0Var2 = vl0Var6;
                                    vl0Var3 = vl0Var7;
                                    this.z4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.z4.f(canvas, rectF, f);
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
                            if (vl0Var != null && vl0Var == this.b4) {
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

    public final void e3(vl0 vl0Var, boolean z) {
        int i;
        View J1 = J1(vl0Var);
        if (J1 instanceof jt9) {
            yn9 yn9Var = ((jt9) J1).r;
            yn9Var.P();
            if (z) {
                i = yn9Var.length();
            } else {
                i = 0;
            }
            yn9Var.setSelection(i);
            return;
        }
        f3(vl0Var, z);
    }

    public final void e4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A4;
        yn9 X4;
        int length5;
        int g5;
        int A5;
        boolean O3 = O3();
        xp9 xp9Var = this.w3;
        if (O3) {
            int i = xp9Var.p0;
            int i2 = xp9Var.q0;
            if (i2 == xp9Var.t0 && (X4 = X4(i, i2)) != null && (g5 = op9.g(xp9Var.r0, xp9Var.u0, (length5 = X4.length()), 0)) < (A5 = j07.A(xp9Var.r0, xp9Var.u0, length5, 0))) {
                wo9 wo9Var = this.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                if (hu9.h(X4.getText(), g5, A5)) {
                    hu9.n(X4.getText(), g5, A5);
                    X4.f();
                    n4(i, i2);
                    wo9 wo9Var2 = this.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                    w4();
                }
                X4.V1 = g5;
                X4.W1 = A5;
                X4.D();
            }
        } else if (B3()) {
            int i3 = xp9Var.p0;
            yn9 L2 = L2(i3);
            if (L2 != null && (g4 = op9.g(xp9Var.r0, xp9Var.u0, (length4 = L2.length()), 0)) < (A4 = j07.A(xp9Var.r0, xp9Var.u0, length4, 0))) {
                wo9 wo9Var3 = this.S3;
                if (wo9Var3 != null) {
                    wo9Var3.d();
                }
                if (hu9.h(L2.getText(), g4, A4)) {
                    hu9.n(L2.getText(), g4, A4);
                    L2.f();
                    l4(i3);
                    wo9 wo9Var4 = this.S3;
                    if (wo9Var4 != null) {
                        wo9Var4.h();
                    }
                    w4();
                }
                L2.V1 = g4;
                L2.W1 = A4;
                L2.D();
            }
        } else if (z3()) {
            int i4 = xp9Var.p0;
            yn9 v2 = v2(i4);
            if (v2 != null && (g3 = op9.g(xp9Var.r0, xp9Var.u0, (length3 = v2.length()), 0)) < (A3 = j07.A(xp9Var.r0, xp9Var.u0, length3, 0))) {
                wo9 wo9Var5 = this.S3;
                if (wo9Var5 != null) {
                    wo9Var5.d();
                }
                if (hu9.h(v2.getText(), g3, A3)) {
                    hu9.n(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    wo9 wo9Var6 = this.S3;
                    if (wo9Var6 != null) {
                        wo9Var6.h();
                    }
                    w4();
                }
                v2.V1 = g3;
                v2.W1 = A3;
                v2.D();
            }
        } else if (J3()) {
            int i5 = xp9Var.p0;
            yn9 r4 = r4(i5);
            if (r4 != null && (g2 = op9.g(xp9Var.r0, xp9Var.u0, (length2 = r4.length()), 0)) < (A2 = j07.A(xp9Var.r0, xp9Var.u0, length2, 0))) {
                wo9 wo9Var7 = this.S3;
                if (wo9Var7 != null) {
                    wo9Var7.d();
                }
                if (hu9.h(r4.getText(), g2, A2)) {
                    hu9.n(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    wo9 wo9Var8 = this.S3;
                    if (wo9Var8 != null) {
                        wo9Var8.h();
                    }
                    w4();
                }
                r4.V1 = g2;
                r4.W1 = A2;
                r4.D();
            }
        } else {
            fu9 P4 = P4();
            if (P4 == null || (g = op9.g(xp9Var.r0, xp9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = j07.A(xp9Var.r0, xp9Var.u0, length, 0))) {
                return;
            }
            wo9 wo9Var9 = this.S3;
            if (wo9Var9 != null) {
                wo9Var9.d();
            }
            if (hu9.h(P4.getEditText().getText(), g, A)) {
                hu9.n(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                wo9 wo9Var10 = this.S3;
                if (wo9Var10 != null) {
                    wo9Var10.h();
                }
                w4();
            }
            yn9 editText = P4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            P4.getEditText().D();
        }
    }

    public final void e5(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (vl0Var == null) {
            vl0Var = h5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.u3;
            if (arrayList.indexOf(vl0Var2) >= 0 && !A3(vl0Var2) && !vl0Var2.i) {
                TL_iv.PageBlock pageBlock2 = vl0Var2.b;
                if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
                    fu9 x2 = x2(arrayList.indexOf(vl0Var2));
                    if (x2 != null) {
                        z3 = x2.getEditText().getText();
                    } else {
                        z3 = fu9.z(vl0Var2.b);
                    }
                    fu9.b(pageBlock, z3);
                    TL_iv.RichText h = fu9.h(vl0Var2.b);
                    if (h != null && fu9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                b5(vl0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            wo9 wo9Var = this.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            vl0 vl0Var = new vl0(pageblockdocument, 0, 0);
            i67 i67Var = new i67();
            vl0Var.g = i67Var;
            i67Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && nq1.u(str)) {
                    i67 i67Var2 = vl0Var.g;
                    i67Var2.h = document;
                    i67Var2.e = str;
                    i67Var2.a = (byte) 1;
                    i67Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                i67Var.h = document;
                i67Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            x3(vl0Var);
            if (z) {
                i67 i67Var3 = vl0Var.g;
                IdentityHashMap identityHashMap = this.i4;
                mr9 mr9Var = (mr9) identityHashMap.remove(i67Var3);
                if (mr9Var != null) {
                    mr9Var.b();
                }
                mr9 mr9Var2 = new mr9(this.o3, str, document, new up9(this, i67Var3, vl0Var, str));
                identityHashMap.put(i67Var3, mr9Var2);
                mr9Var2.d();
            }
            wo9 wo9Var2 = this.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            this.q3.onContentChanged();
        }
    }

    public final void f3(vl0 vl0Var, boolean z) {
        View J1 = J1(vl0Var);
        if (J1 instanceof rt9) {
            rt9 rt9Var = (rt9) J1;
            yn9 yn9Var = rt9Var.r;
            orb orbVar = rt9Var.G;
            if (orbVar != null) {
                if (!z) {
                    yn9Var.P();
                    yn9Var.setSelection(0);
                    return;
                } else if (!orbVar.g.isEmpty()) {
                    ut9 m = rt9Var.w.m((TL_iv.pageTableCell) k10.g(1, rt9Var.G.g));
                    if (m != null) {
                        yn9 yn9Var2 = m.a;
                        yn9Var2.P();
                        yn9Var2.setSelection(yn9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (J1 instanceof fu9)) {
            fu9 fu9Var = (fu9) J1;
            if (fu9Var.l()) {
                fu9Var.f();
                return;
            }
        }
        yn9 V3 = V3(J1);
        if (V3 == null) {
            g3(vl0Var);
            return;
        }
        V3.P();
        if (z) {
            V3.setSelection(V3.length());
        }
    }

    public final void f4(int i) {
        int i2;
        wo9 wo9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int g;
        int A;
        boolean z2;
        int i7;
        int length2;
        int g2;
        int A2;
        boolean z3;
        int i8;
        int length3;
        int g3;
        int A3;
        boolean z4;
        int i9;
        wo9 wo9Var2;
        int i10;
        int i11;
        int i12;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            boolean O3 = O3();
            hq9 hq9Var = this.q3;
            int i13 = 0;
            if (O3) {
                int i14 = xp9Var.p0;
                int i15 = xp9Var.q0;
                int i16 = xp9Var.t0;
                int i17 = xp9Var.r0;
                int i18 = xp9Var.u0;
                boolean N3 = N3(i, i14, i15, i17, i16, i18);
                if (!N3) {
                    i9 = z2(i);
                } else {
                    i9 = 0;
                }
                wo9 wo9Var3 = this.S3;
                if (wo9Var3 != null) {
                    wo9Var3.d();
                }
                this.R3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    yn9 X4 = X4(i14, i19);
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
                if (z5 && (wo9Var2 = this.S3) != null) {
                    wo9Var2.h();
                }
                hq9Var.g();
                if (z5) {
                    w4();
                }
            } else if (B3()) {
                int i21 = xp9Var.p0;
                yn9 L2 = L2(i21);
                if (L2 != null && (g3 = op9.g(xp9Var.r0, xp9Var.u0, (length3 = L2.length()), 0)) < (A3 = j07.A(xp9Var.r0, xp9Var.u0, length3, 0))) {
                    if ((L2.c(g3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wo9 wo9Var4 = this.S3;
                    if (wo9Var4 != null) {
                        wo9Var4.d();
                    }
                    this.R3 = true;
                    if (z4) {
                        int z22 = z2(i);
                        if (z22 != 0) {
                            L2.b(z22, g3, A3);
                        }
                        L2.a(i, g3, A3);
                    } else {
                        L2.b(i, g3, A3);
                    }
                    this.R3 = false;
                    l4(i21);
                    L2.f();
                    L2.requestLayout();
                    wo9 wo9Var5 = this.S3;
                    if (wo9Var5 != null) {
                        wo9Var5.h();
                    }
                    hq9Var.g();
                    w4();
                }
            } else if (z3()) {
                int i22 = xp9Var.p0;
                yn9 v2 = v2(i22);
                if (v2 != null && (g2 = op9.g(xp9Var.r0, xp9Var.u0, (length2 = v2.length()), 0)) < (A2 = j07.A(xp9Var.r0, xp9Var.u0, length2, 0))) {
                    if ((v2.c(g2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = z2(i);
                    } else {
                        i8 = 0;
                    }
                    wo9 wo9Var6 = this.S3;
                    if (wo9Var6 != null) {
                        wo9Var6.d();
                    }
                    this.R3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            v2.b(i8, g2, A2);
                        }
                        v2.a(i, g2, A2);
                    } else {
                        v2.b(i, g2, A2);
                    }
                    v2.f();
                    v2.requestLayout();
                    k4(i22);
                    this.R3 = false;
                    wo9 wo9Var7 = this.S3;
                    if (wo9Var7 != null) {
                        wo9Var7.h();
                    }
                    hq9Var.g();
                    w4();
                }
            } else {
                boolean J3 = J3();
                int i23 = xp9Var.p0;
                if (J3) {
                    yn9 r4 = r4(i23);
                    if (r4 != null && (g = op9.g(xp9Var.r0, xp9Var.u0, (length = r4.length()), 0)) < (A = j07.A(xp9Var.r0, xp9Var.u0, length, 0))) {
                        if ((r4.c(g, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = z2(i);
                        } else {
                            i7 = 0;
                        }
                        wo9 wo9Var8 = this.S3;
                        if (wo9Var8 != null) {
                            wo9Var8.d();
                        }
                        this.R3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                r4.b(i7, g, A);
                            }
                            r4.a(i, g, A);
                        } else {
                            r4.b(i, g, A);
                        }
                        r4.f();
                        r4.requestLayout();
                        m4(i23);
                        this.R3 = false;
                        wo9 wo9Var9 = this.S3;
                        if (wo9Var9 != null) {
                            wo9Var9.h();
                        }
                        hq9Var.g();
                        w4();
                        return;
                    }
                    return;
                }
                int i24 = xp9Var.s0;
                int i25 = xp9Var.r0;
                int i26 = xp9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.y4.size()) {
                    int i27 = i;
                    boolean M3 = M3(i27, i23, i25, i24, i26);
                    boolean z6 = !M3;
                    if (!M3) {
                        i2 = z2(i27);
                    } else {
                        i2 = 0;
                    }
                    wo9 wo9Var10 = this.S3;
                    if (wo9Var10 != null) {
                        wo9Var10.d();
                    }
                    this.R3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        vl0 H4 = H4(i28);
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
                                    fu9 x2 = x2(i28);
                                    if (x2 != null) {
                                        up4 styleDelegate = x2.getStyleDelegate();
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
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fu9.z(H4.b));
                                        if (!M3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            hu9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        hu9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        fu9.b(H4.b, spannableStringBuilder);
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
                    if (z8 && (wo9Var = this.S3) != null) {
                        wo9Var.h();
                    }
                    hq9Var.g();
                    if (z8) {
                        w4();
                    }
                }
            }
        }
    }

    public final void f5(vl0 vl0Var, TL_iv.PageBlock pageBlock) {
        if (vl0Var == null) {
            vl0Var = h5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        e5(vl0Var2, pageBlock, vl0Var2.c, vl0Var2.d, vl0Var2.e, vl0Var2.f);
    }

    public final void g2(Uri uri) {
        boolean contains;
        if (uri != null) {
            vl0 vl0Var = this.k4;
            String str = null;
            this.k4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                mf4.g(e, true);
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
            Utilities.e.b(new v75(this, uri, z, str2, i, vl0Var));
        }
    }

    public final void g3(vl0 vl0Var) {
        View J1 = J1(vl0Var);
        if (J1 instanceof fu9) {
            ((fu9) J1).A();
        } else if (J1 instanceof mn9) {
            ((mn9) J1).d.P();
        }
    }

    public final void g4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.g4(android.view.View):void");
    }

    public final void g5(vl0 vl0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (vl0Var == null) {
            vl0Var = h5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(vl0Var2, vl0Var2.b, 0, 0, false, false);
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
        e5(vl0Var2, pageBlock, max, i2, z, z2);
    }

    public yn9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof yn9) {
            return (yn9) findFocus;
        }
        return null;
    }

    public yq9 getMapDelegate() {
        return this.m4;
    }

    public View getOverlayView() {
        return this.x3;
    }

    public pub getTextSelectionHelper() {
        return this.w3;
    }

    public final void h2(hu6 hu6Var) {
        TL_iv.PageBlock pageblockvideo;
        jq9 jq9Var;
        String str = hu6Var.h;
        if (str == null) {
            str = hu6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        boolean c = ir9.c(hu6Var);
        if (!hu6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        vl0 vl0Var = new vl0(pageblockvideo, 0, 0);
        vl0Var.g = X3(hu6Var, str2);
        x3(vl0Var);
        i67 i67Var = vl0Var.g;
        if (c) {
            U4(vl0Var, i67Var, hu6Var);
            jq9Var = this;
        } else {
            jq9Var = this;
            jq9Var.V4(vl0Var, i67Var, str2, hu6Var.b, hu6Var.F, hu6Var.G, hu6Var.E);
        }
        wo9 wo9Var2 = jq9Var.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        jq9Var.q3.onContentChanged();
    }

    public final void h3(vl0 vl0Var) {
        View J1 = J1(vl0Var);
        if (J1 instanceof fu9) {
            fu9 fu9Var = (fu9) J1;
            fu9Var.A();
            yn9 editText = fu9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (J1 instanceof mn9) {
            mn9 mn9Var = (mn9) J1;
            mn9Var.d.P();
            yn9 editText2 = mn9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A4;
        yn9 X4;
        int length5;
        int g5;
        int A5;
        boolean O3 = O3();
        hq9 hq9Var = this.q3;
        xp9 xp9Var = this.w3;
        if (O3) {
            int i = xp9Var.p0;
            int i2 = xp9Var.q0;
            if (i2 == xp9Var.t0 && (X4 = X4(i, i2)) != null && (g5 = op9.g(xp9Var.r0, xp9Var.u0, (length5 = X4.length()), 0)) < (A5 = j07.A(xp9Var.r0, xp9Var.u0, length5, 0))) {
                boolean h = hu9.h(X4.getText(), g5, A5);
                wo9 wo9Var = this.S3;
                if (h) {
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    hu9.n(X4.getText(), g5, A5);
                    X4.f();
                    n4(i, i2);
                    wo9 wo9Var2 = this.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                    hq9Var.g();
                    w4();
                    return;
                }
                if (wo9Var != null) {
                    wo9Var.d();
                }
                if (hu9.g(X4.getText(), g5, A5)) {
                    hu9.m(X4.getText(), g5, A5);
                    X4.f();
                    n4(i, i2);
                    wo9 wo9Var3 = this.S3;
                    if (wo9Var3 != null) {
                        wo9Var3.h();
                    }
                    w4();
                }
                X4.V1 = g5;
                X4.W1 = A5;
                r3(false);
                N4(X4);
            }
        } else if (B3()) {
            int i3 = xp9Var.p0;
            yn9 L2 = L2(i3);
            if (L2 != null && (g4 = op9.g(xp9Var.r0, xp9Var.u0, (length4 = L2.length()), 0)) < (A4 = j07.A(xp9Var.r0, xp9Var.u0, length4, 0))) {
                boolean h2 = hu9.h(L2.getText(), g4, A4);
                wo9 wo9Var4 = this.S3;
                if (h2) {
                    if (wo9Var4 != null) {
                        wo9Var4.d();
                    }
                    hu9.n(L2.getText(), g4, A4);
                    L2.f();
                    l4(i3);
                    wo9 wo9Var5 = this.S3;
                    if (wo9Var5 != null) {
                        wo9Var5.h();
                    }
                    hq9Var.g();
                    w4();
                    return;
                }
                if (wo9Var4 != null) {
                    wo9Var4.d();
                }
                if (hu9.g(L2.getText(), g4, A4)) {
                    hu9.m(L2.getText(), g4, A4);
                    L2.f();
                    l4(i3);
                    wo9 wo9Var6 = this.S3;
                    if (wo9Var6 != null) {
                        wo9Var6.h();
                    }
                    w4();
                }
                L2.V1 = g4;
                L2.W1 = A4;
                r3(false);
                N4(L2);
            }
        } else if (z3()) {
            int i4 = xp9Var.p0;
            yn9 v2 = v2(i4);
            if (v2 != null && (g3 = op9.g(xp9Var.r0, xp9Var.u0, (length3 = v2.length()), 0)) < (A3 = j07.A(xp9Var.r0, xp9Var.u0, length3, 0))) {
                boolean h3 = hu9.h(v2.getText(), g3, A3);
                wo9 wo9Var7 = this.S3;
                if (h3) {
                    if (wo9Var7 != null) {
                        wo9Var7.d();
                    }
                    hu9.n(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    wo9 wo9Var8 = this.S3;
                    if (wo9Var8 != null) {
                        wo9Var8.h();
                    }
                    hq9Var.g();
                    w4();
                    return;
                }
                if (wo9Var7 != null) {
                    wo9Var7.d();
                }
                if (hu9.g(v2.getText(), g3, A3)) {
                    hu9.m(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    wo9 wo9Var9 = this.S3;
                    if (wo9Var9 != null) {
                        wo9Var9.h();
                    }
                    w4();
                }
                v2.V1 = g3;
                v2.W1 = A3;
                r3(false);
                N4(v2);
            }
        } else if (J3()) {
            int i5 = xp9Var.p0;
            yn9 r4 = r4(i5);
            if (r4 != null && (g2 = op9.g(xp9Var.r0, xp9Var.u0, (length2 = r4.length()), 0)) < (A2 = j07.A(xp9Var.r0, xp9Var.u0, length2, 0))) {
                boolean h4 = hu9.h(r4.getText(), g2, A2);
                wo9 wo9Var10 = this.S3;
                if (h4) {
                    if (wo9Var10 != null) {
                        wo9Var10.d();
                    }
                    hu9.n(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    wo9 wo9Var11 = this.S3;
                    if (wo9Var11 != null) {
                        wo9Var11.h();
                    }
                    hq9Var.g();
                    w4();
                    return;
                }
                if (wo9Var10 != null) {
                    wo9Var10.d();
                }
                if (hu9.g(r4.getText(), g2, A2)) {
                    hu9.m(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    wo9 wo9Var12 = this.S3;
                    if (wo9Var12 != null) {
                        wo9Var12.h();
                    }
                    w4();
                }
                r4.V1 = g2;
                r4.W1 = A2;
                r3(false);
                N4(r4);
            }
        } else {
            fu9 P4 = P4();
            if (P4 == null || (g = op9.g(xp9Var.r0, xp9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = j07.A(xp9Var.r0, xp9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = hu9.h(P4.getEditText().getText(), g, A);
            wo9 wo9Var13 = this.S3;
            if (h5) {
                if (wo9Var13 != null) {
                    wo9Var13.d();
                }
                hu9.n(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                wo9 wo9Var14 = this.S3;
                if (wo9Var14 != null) {
                    wo9Var14.h();
                }
                hq9Var.g();
                w4();
                return;
            }
            if (wo9Var13 != null) {
                wo9Var13.d();
            }
            if (hu9.g(P4.getEditText().getText(), g, A)) {
                hu9.m(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                wo9 wo9Var15 = this.S3;
                if (wo9Var15 != null) {
                    wo9Var15.h();
                }
                w4();
            }
            yn9 editText = P4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            r3(false);
            N4(P4.getEditText());
        }
    }

    public final vl0 h5() {
        xp9 xp9Var;
        int i;
        vl0 T2 = T2();
        if (T2 == null && (xp9Var = this.w3) != null && xp9Var.w() && (i = xp9Var.p0) == xp9Var.s0) {
            return H4(i);
        }
        return T2;
    }

    public final void i2(rt9 rt9Var) {
        rt9 rt9Var2 = this.r4;
        if (rt9Var2 != null && rt9Var2 != rt9Var) {
            LinkedHashSet linkedHashSet = rt9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rt9Var2.w.invalidate();
                rt9Var2.v();
            }
        }
        this.r4 = rt9Var;
        this.L3 = false;
        this.u4 = -1;
        this.t4 = -1;
        rt9Var.setCellSelectionListener(this.v4);
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            xp9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(vl0 vl0Var) {
        View J1 = J1(vl0Var);
        if (J1 instanceof fu9) {
            fu9 fu9Var = (fu9) J1;
            fu9Var.A();
            fu9Var.getEditText().setSelection(0);
        } else if (J1 instanceof mn9) {
            mn9 mn9Var = (mn9) J1;
            mn9Var.d.P();
            mn9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        yn9 editText;
        Runnable zo9Var;
        int length;
        final int g;
        final int A;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w()) {
            if (O3()) {
                int i = xp9Var.p0;
                int i2 = xp9Var.q0;
                if (i2 == xp9Var.t0) {
                    editText = X4(i, i2);
                    zo9Var = new gp9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (B3()) {
                int i3 = xp9Var.p0;
                editText = L2(i3);
                zo9Var = new yo9(this, i3, (byte) 0);
            } else if (z3()) {
                int i4 = xp9Var.p0;
                editText = v2(i4);
                zo9Var = new yo9(this, i4, (byte) 1);
            } else if (J3()) {
                int i5 = xp9Var.p0;
                editText = r4(i5);
                zo9Var = new yo9(this, i5, (byte) 2);
            } else {
                fu9 P4 = P4();
                if (P4 != null) {
                    editText = P4.getEditText();
                    zo9Var = new zo9(P4, (byte) 0);
                } else {
                    return;
                }
            }
            final yn9 yn9Var = editText;
            final Runnable runnable = zo9Var;
            if (yn9Var != null && (g = op9.g(xp9Var.r0, xp9Var.u0, (length = yn9Var.length()), 0)) <= (A = j07.A(xp9Var.r0, xp9Var.u0, length, 0))) {
                Editable text = yn9Var.getText();
                int i6 = kr6.h;
                String str = null;
                if (text != null) {
                    kr6[] kr6VarArr = (kr6[]) text.getSpans(g, A, kr6.class);
                    if (kr6VarArr.length > 0) {
                        str = kr6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = yn9Var.getText().subSequence(g, A).toString();
                }
                final float M = bm.M(bna.R0 + 4);
                int i7 = nwb.G6;
                iwb iwbVar = this.p3;
                final int w0 = nwb.w0(i7, iwbVar);
                s92.o0(getContext(), str, new glc() {
                    @Override
                    public final void a(Object obj) {
                        kr6 a;
                        String str2 = (String) obj;
                        jq9 jq9Var = jq9.this;
                        jq9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = kr6.a(str2, w0, M)) == null) {
                            return;
                        }
                        wo9 wo9Var = jq9Var.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
                        }
                        xp9 xp9Var2 = jq9Var.w3;
                        if (xp9Var2 != null) {
                            xp9Var2.e(false);
                        }
                        yn9 yn9Var2 = yn9Var;
                        yn9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = yn9Var2.getText();
                        int max = Math.max(0, Math.min(g, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                        }
                        jq9Var.q3.onContentChanged();
                        int min = Math.min(max + 1, yn9Var2.length());
                        yn9Var2.P();
                        jq9Var.post(new lp9(yn9Var2, min, (byte) 3));
                    }
                }, iwbVar);
            }
        }
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        rt9 rt9Var = this.r4;
        if (this.K3 && rt9Var != null && this.G3 == rt9Var && (o = rt9Var.o((int) ((f - rt9Var.getLeft()) - getLeft()), (int) ((f2 - rt9Var.getTop()) - getTop()))) != null && o != this.N3) {
            this.N3 = o;
            rt9Var.y(this.M3, o);
        }
    }

    public final aq9 j2() {
        int i;
        int i2;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w() && !J3()) {
            vl0 H4 = H4(xp9Var.p0);
            ArrayList arrayList = this.u3;
            int indexOf = arrayList.indexOf(H4);
            int indexOf2 = arrayList.indexOf(H4(xp9Var.s0));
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
                    if (vl0Var.i || A3(vl0Var)) {
                        return null;
                    }
                }
                return new aq9(this, i, i2, xp9Var.r0, xp9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void j4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.j4():void");
    }

    public final void j5() {
        fu9 fu9Var;
        vl0 vl0Var;
        cu9 cu9Var;
        rf9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.h3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof fu9) && (vl0Var = (fu9Var = (fu9) childAt).y) != null && (cu9Var = fu9Var.E) != null) {
                fu9Var.d(vl0Var, cu9Var, fu9Var.F);
            }
        }
        post(new ep9(this, itemAnimator, (byte) 0));
    }

    public final int k2(int i) {
        yn9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        fu9 x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        vl0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return fu9.y(H4.b).length();
    }

    public final boolean k3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.k3(android.view.KeyEvent):boolean");
    }

    public final void k4(int i) {
        View J4 = J4(i);
        if (J4 instanceof fn9) {
            ((fn9) J4).b();
        }
    }

    public final void k5(vl0 vl0Var, String str) {
        vl0 vl0Var2;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    wo9 wo9Var = this.S3;
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    fu9 x2 = x2(this.u3.indexOf(vl0Var));
                    if (x2 != null && (vl0Var2 = x2.y) != null) {
                        x2.J(vl0Var2.b, true);
                        x2.I = null;
                        x2.B();
                    }
                    wo9 wo9Var2 = this.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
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

    public final boolean l3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.l3(android.view.MotionEvent):boolean");
    }

    public final void l4(int i) {
        vl0 H4 = H4(i);
        yn9 L2 = L2(i);
        if (A3(H4) && L2 != null) {
            ((TL_iv.pageBlockDetails) H4.b).title = hu9.f(L2.getText());
        }
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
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
            jq9 jq9Var = this;
            ArrayList arrayList2 = jq9Var.u3;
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
            boolean H3 = H3(vl0Var2.b);
            if (!H3) {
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
            if (H3) {
                M2(vl0Var2, arrayList3);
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
                        if (H3(vl0Var3.b)) {
                            M2(vl0Var3, arrayList3);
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
                        jq9 jq9Var2 = jq9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = jq9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        jq9Var = this;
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
            if (!H3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = nq1.p(i10, ".");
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
                if (!H3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = nq1.p(i10, ".");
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

    public final boolean m3(defpackage.rt9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.m3(rt9, int, int):boolean");
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof fu9) {
            ((fu9) J4).v();
        }
    }

    public final void m5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.m5(java.lang.CharSequence):void");
    }

    public final boolean n2() {
        yn9 editText;
        int length;
        int g;
        int A;
        Editable text;
        xq9[] xq9VarArr;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w() && xp9Var.p0 == xp9Var.s0) {
            if (O3()) {
                int i = xp9Var.p0;
                int i2 = xp9Var.q0;
                if (i2 == xp9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (g = op9.g(xp9Var.r0, xp9Var.u0, (length = editText.length()), 0)) < (A = j07.A(xp9Var.r0, xp9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (xq9 xq9Var : (xq9[]) text.getSpans(g, A, xq9.class)) {
                                if (text.getSpanStart(xq9Var) >= A || text.getSpanEnd(xq9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xp9Var.p0);
                } else if (z3()) {
                    editText = v2(xp9Var.p0);
                } else if (J3()) {
                    editText = r4(xp9Var.p0);
                } else {
                    fu9 P4 = P4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.n3():boolean");
    }

    public final void n4(int i, int i2) {
        ut9 m;
        View J4 = J4(i);
        if (J4 instanceof rt9) {
            rt9 rt9Var = (rt9) J4;
            if (i2 == 0) {
                rt9Var.w();
                return;
            }
            TL_iv.pageTableCell g = rt9Var.g(i2);
            if (g != null && (m = rt9Var.getGrid().m(g)) != null) {
                orb.d(g, m.a.getText());
            }
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((vl0) this.u3.get(i))) {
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
        View G;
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
                G = null;
            } else {
                G = G(findFocus);
            }
            if (G != null) {
                int M = (bm.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new yo9(this, M, (byte) 3));
                }
            }
        }
        this.T3 = i5;
    }

    public final boolean p2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (vl0Var != null && (indexOf = (arrayList = this.u3).indexOf(vl0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            vl0 vl0Var2 = (vl0) arrayList.get(indexOf);
            if (vl0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((vl0) arrayList.get(indexOf - 1)).c < vl0Var2.c) {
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
            for (i67 i67Var : U3((vl0) arrayList.get(i))) {
                if (i67Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(yn9 yn9Var) {
        if (yn9Var == null) {
            return;
        }
        yn9Var.d2 = this.s3;
        yn9Var.setInlineButtonContext(this.o3);
        yn9Var.setInlineButtonClickListener(new ip9(this));
    }

    public final boolean q2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size() && H3(((vl0) arrayList.get(i)).b) && ((vl0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fu9) {
                fu9 fu9Var = (fu9) childAt;
                fu9Var.f.m();
                fu9Var.h.m();
            } else if (childAt instanceof rt9) {
                rt9 rt9Var = (rt9) childAt;
                tt9 tt9Var = rt9Var.w;
                rt9Var.r.m();
                for (int i2 = 0; i2 < tt9Var.getChildCount(); i2++) {
                    View childAt2 = tt9Var.getChildAt(i2);
                    if (childAt2 instanceof ut9) {
                        ((ut9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof fn9) {
                ((fn9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof mn9) {
                ((mn9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof fu9) || (layout = ((fu9) J4).getEditText().getLayout()) == null) {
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
            if (s2((vl0) this.u3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        xp9 xp9Var = this.w3;
        if (xp9Var != null) {
            if (z) {
                xp9Var.e(false);
            } else {
                bm.r(xp9Var.m0);
                xp9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final yn9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof fu9) {
            return ((fu9) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (vl0Var == null || (indexOf = (arrayList = this.u3).indexOf(vl0Var)) < 0 || vl0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((vl0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean s3(int i) {
        if (((vl0) this.u3.get(i)).c + 1 <= xi7.s1(this.o3).n4.k0.f() - 6) {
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

    public void setFileRefParentObject(pa7 pa7Var) {
        this.r3 = pa7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.W3 = new ArrayList();
        ArrayList arrayList = this.u3;
        Z2(arrayList, or9.b(charSequence), this.v3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.W3.add((vl0) arrayList.get(size));
        }
        this.h3.O(false);
    }

    public final boolean t2() {
        wo9 wo9Var = this.S3;
        if (wo9Var != null) {
            if (wo9Var.e || !wo9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        boolean z3;
        vl0 vl0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                vl0 vl0Var2 = (vl0) arrayList.get(i);
                if (z) {
                    if (vl0Var2.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (vl0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = vl0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || q2(i)) && s3(i)) {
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
                } else if ((z2 || (i != 0 && ((vl0) arrayList.get(i - 1)).c >= vl0Var2.c)) && s3(i)) {
                    vl0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(vl0 vl0Var, i67 i67Var) {
        hq9 hq9Var = this.q3;
        IdentityHashMap identityHashMap = this.j4;
        IdentityHashMap identityHashMap2 = this.i4;
        if (i67Var == null) {
            for (i67 i67Var2 : U3(vl0Var)) {
                mr9 mr9Var = (mr9) identityHashMap2.remove(i67Var2);
                if (mr9Var != null) {
                    mr9Var.b();
                }
                ir9 ir9Var = (ir9) identityHashMap.remove(i67Var2);
                if (ir9Var != null) {
                    ir9Var.a();
                }
            }
            ArrayList arrayList = this.u3;
            int indexOf = arrayList.indexOf(vl0Var);
            if (indexOf >= 0) {
                wo9 wo9Var = this.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                arrayList.remove(indexOf);
                this.h3.O(true);
                wo9 wo9Var2 = this.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
            }
            hq9Var.onContentChanged();
            return;
        }
        mr9 mr9Var2 = (mr9) identityHashMap2.remove(i67Var);
        if (mr9Var2 != null) {
            mr9Var2.b();
        }
        ir9 ir9Var2 = (ir9) identityHashMap.remove(i67Var);
        if (ir9Var2 != null) {
            ir9Var2.a();
        }
        wo9 wo9Var3 = this.S3;
        if (wo9Var3 != null) {
            wo9Var3.d();
        }
        y4(vl0Var, i67Var);
        wo9 wo9Var4 = this.S3;
        if (wo9Var4 != null) {
            wo9Var4.h();
        }
        hq9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        vl0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i == i2) {
                G2 = (vl0) this.u3.get(i);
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
                wo9 wo9Var = this.S3;
                if (wo9Var != null) {
                    wo9Var.d();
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
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (vl0Var.c >= 1 && (i == 0 || ((vl0) arrayList.get(i - 1)).c < vl0Var.c)) {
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
                    if (findFocus() instanceof yn9) {
                        a2();
                    } else {
                        this.h3.O(false);
                    }
                    wo9 wo9Var2 = this.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final yn9 v2(int i) {
        View J4 = J4(i);
        if (J4 instanceof fn9) {
            return ((fn9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(vl0 vl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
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
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.v3.containsKey(l))) {
                vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                vl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    vl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = it9.b;
                sgc L = sgc.L(it9.class);
                L.H = vl0Var2;
                L.I = this.o4;
                arrayList2.add(L);
                this.y4.add(vl0Var2);
            }
        }
    }

    public final void v4(vl0 vl0Var) {
        View J1 = J1(vl0Var);
        if (J1 instanceof gr9) {
            gr9 gr9Var = (gr9) J1;
            ArrayList arrayList = gr9Var.E;
            if (gr9Var.a != null) {
                gr9Var.p();
                if (gr9Var.a0 >= arrayList.size()) {
                    gr9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                gr9Var.q(false);
                gr9Var.requestLayout();
                gr9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        vl0 vl0Var;
        int i2;
        ArrayList arrayList = this.u3;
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

    public final void w3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.w3():void");
    }

    public final void w4() {
        post(new k92(this, (byte) 3));
    }

    public final fu9 x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.g3.m(i);
        if (!(m instanceof fu9)) {
            return null;
        }
        return (fu9) m;
    }

    public final void x3(defpackage.vl0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.x3(vl0):void");
    }

    public final void x4(int i) {
        ArrayList arrayList = this.u3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            vl0 vl0Var = (vl0) arrayList.get(max);
            if (vl0Var.c > 0) {
                View J1 = J1(vl0Var);
                if (J1 instanceof fu9) {
                    ((fu9) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.t3 = null;
        this.k4 = null;
        this.l4 = null;
        this.S3 = new wo9(this.x4);
        I4();
        this.S3.j();
        hq9 hq9Var = this.q3;
        if (hq9Var != null) {
            hq9Var.F();
        }
    }

    public final void y4(vl0 vl0Var, i67 i67Var) {
        int i;
        if (vl0Var == null) {
            return;
        }
        if (E3(vl0Var.b)) {
            ArrayList j3 = j3(vl0Var.b);
            ArrayList arrayList = vl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(i67Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                vl0Var.h.remove(i);
                if (j3 != null && i < j3.size()) {
                    j3.remove(i);
                }
            }
            if (vl0Var.h.isEmpty()) {
                z4(vl0Var);
                return;
            }
            int size = vl0Var.h.size();
            bic bicVar = this.h3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = vl0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
                vl0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                vl0Var.g = (i67) vl0Var.h.get(0);
                vl0Var.h = null;
                bicVar.O(true);
                v4(vl0Var);
                return;
            }
            bicVar.O(true);
            v4(vl0Var);
            return;
        }
        z4(vl0Var);
    }

    public final boolean z3() {
        int i;
        xp9 xp9Var = this.w3;
        if (xp9Var != null && xp9Var.w() && (i = xp9Var.p0) == xp9Var.s0 && i >= 0 && i < this.y4.size()) {
            return J4(i) instanceof fn9;
        }
        return false;
    }

    public final void z4(vl0 vl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.h3.O(true);
        }
    }
}
