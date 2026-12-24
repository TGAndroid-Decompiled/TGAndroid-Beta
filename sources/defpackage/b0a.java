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
public final class b0a extends yuc {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public ss9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public ib2 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public TL_iv.pageTableCell O3;
    public TL_iv.pageTableCell P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public py9 U3;
    public int V3;
    public px9 W3;
    public final kb2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public nn0 d4;
    public boolean e4;
    public final tz9 f4;
    public final az9 g4;
    public final uz9 h4;
    public final vz9 i4;
    public final wz9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public nn0 m4;
    public nn0 n4;
    public final xz9 o4;
    public final hz9 p4;
    public final int q3;
    public final iz9 q4;
    public final h8c r3;
    public final jz9 r4;
    public final zz9 s3;
    public final kz9 s4;
    public fi7 t3;
    public j3a t4;
    public boolean u3;
    public g76 u4;
    public TL_iv.RichMessage v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final bz9 x4;
    public final pz9 y3;
    public final lz9 y4;
    public final x6c z3;
    public final r39 z4;

    public b0a(Context context, int i, h8c h8cVar, zz9 zz9Var) {
        super(context, i, 0, false, new mz8(r2, (byte) 14), new jk9(r2, (byte) 8), null, h8cVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new kb2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new tz9(this);
        this.g4 = new az9(this);
        this.h4 = new uz9(this);
        this.i4 = new vz9(this);
        this.j4 = new wz9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new xz9(this);
        this.p4 = new hz9(this);
        this.q4 = new iz9(this);
        this.r4 = new jz9(this);
        this.s4 = new kz9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new bz9(this);
        this.y4 = new lz9(this);
        r39 r39Var = new r39(this, (byte) 8);
        this.z4 = r39Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        b0a[] b0aVarArr = {this};
        this.q3 = i;
        this.r3 = h8cVar;
        this.s3 = zz9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        M1(new mz8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        H1(true);
        pz9 pz9Var = new pz9(this, zz9Var);
        this.y3 = pz9Var;
        pz9Var.Q(this);
        pz9Var.z0 = this.i3;
        x6c m = pz9Var.m(context);
        this.z3 = m;
        cn.F2(m);
        pz9Var.D = new rz9(this, zz9Var);
        l(new im1(this, zz9Var, (byte) 11));
        this.U3 = new py9(r39Var);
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

    public static boolean B3(nn0 nn0Var) {
        if (nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || I3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !w3a.y(pageBlock).isEmpty()) {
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

    public static boolean J3(nn0 nn0Var) {
        if (nn0Var != null && !nn0Var.i && !B3(nn0Var) && (nn0Var.b instanceof TL_iv.pageBlockParagraph) && nn0Var.c == 0 && nn0Var.d == 0 && !nn0Var.e && nn0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void N2(nn0 nn0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ae7 ae7Var = nn0Var.g;
            if (ae7Var != null && ae7Var.b()) {
                TL_iv.PageBlock pageBlock2 = nn0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        nn0Var.b.caption.text = new TL_iv.textEmpty();
                        nn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(nn0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            ae7 ae7Var2 = nn0Var.g;
            if (ae7Var2 != null && ae7Var2.b()) {
                TL_iv.PageBlock pageBlock3 = nn0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        nn0Var.b.caption.text = new TL_iv.textEmpty();
                        nn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(nn0Var.b);
                }
            }
        } else {
            boolean F3 = F3(pageBlock);
            TL_iv.PageBlock pageBlock4 = nn0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock4);
                List V3 = V3(nn0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; k3 != null && i3 < k3.size() && i3 < V3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) k3.get(i3);
                    if (((ae7) V3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            vw9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (nn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = nn0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = nn0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    vw9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                ae7 ae7Var3 = nn0Var.g;
                if (ae7Var3 != null && ae7Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = nn0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            nn0Var.b.caption.text = new TL_iv.textEmpty();
                            nn0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(nn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                ae7 ae7Var4 = nn0Var.g;
                if (ae7Var4 != null && (document = ae7Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (ae7Var4 != null && ae7Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = nn0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        vw9.d(pageBlock7);
                        arrayList.add(nn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = s0a.Q;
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
                    arrayList.add(nn0Var.b);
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
                                    l3c.c(pagetablecell, "");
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
                            nn0 nn0Var = new nn0(pageBlock, i, i2);
                            nn0Var.e = z2;
                            nn0Var.f = z3;
                            arrayList.add(nn0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new nn0(pageBlock, i, z ? 1 : 0));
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

    public static TL_iv.PageBlock R3(nn0 nn0Var, ae7 ae7Var) {
        int i;
        boolean F3 = F3(nn0Var.b);
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (F3) {
            ArrayList k3 = k3(pageBlock);
            ArrayList arrayList = nn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(ae7Var);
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

    public static void S3(defpackage.b0a[] r20, java.util.ArrayList r21, defpackage.suc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.S3(b0a[], java.util.ArrayList, suc):void");
    }

    public static List V3(nn0 nn0Var) {
        if (nn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (F3(nn0Var.b)) {
            ArrayList arrayList = nn0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        ae7 ae7Var = nn0Var.g;
        if (ae7Var != null) {
            return Collections.singletonList(ae7Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void W1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        nn0 nn0Var = new nn0(pageblockparagraph, i, i2);
        nn0Var.e = z;
        nn0Var.f = z2;
        arrayList.add(nn0Var);
    }

    public static px9 W3(View view) {
        if (view instanceof w3a) {
            return ((w3a) view).getEditText();
        }
        if (view instanceof ww9) {
            return ((ww9) view).getCaptionEditText();
        }
        if (view instanceof dx9) {
            return ((dx9) view).getEditText();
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

    public static j3a Y2(px9 px9Var) {
        for (ViewParent parent = px9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof j3a) {
                return (j3a) parent;
            }
        }
        return null;
    }

    public static ae7 Y3(a27 a27Var, String str) {
        boolean z;
        int i;
        ae7 ae7Var = new ae7();
        ae7Var.b = a27Var.b;
        ae7Var.e = str;
        ae7Var.j = a27Var.F;
        ae7Var.k = a27Var.G;
        String str2 = a27Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = a27Var.J;
        }
        ae7Var.l = i;
        if (!z) {
            i2 = a27Var.K;
        }
        ae7Var.m = i2;
        ae7Var.a = (byte) 1;
        ae7Var.f = 0.0f;
        return ae7Var;
    }

    public static boolean Z4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(y3a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!l3c.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                        arrayList.add(new nn0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        a3(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        nn0 nn0Var = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        nn0Var.i = true;
                        arrayList.add(nn0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = zw9.a();
                        a3(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((nn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new nn0(pageBlock, 0, 0));
                    }
                } else {
                    S2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout a5(j3a j3aVar, boolean z) {
        int i;
        m3a m;
        l3c model = j3aVar.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : j3aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (l3c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = j3aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return j3aVar;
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

    public static int[] m5(j3a j3aVar) {
        int i;
        int i2;
        l3c l3cVar = j3aVar.J;
        if (l3cVar != null) {
            i = l3cVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            px9 m = j3aVar.m(i);
            if (m != null) {
                i2 = m.length();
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

    public static boolean p4(px9 px9Var, float f, float f2) {
        int[] iArr;
        if (px9Var != null && px9Var.getVisibility() == 0) {
            px9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= px9Var.getWidth() && f4 <= px9Var.getHeight()) {
                int offsetForPosition = px9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                px9Var.Q();
                px9Var.setSelection(Math.max(0, Math.min(offsetForPosition, px9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                ((w3a) childAt).setLocked(z);
            } else if (childAt instanceof j3a) {
                ((j3a) childAt).setLocked(z);
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).setLocked(z);
            } else if (childAt instanceof hx9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(int i, nn0 nn0Var, boolean z) {
        int i2;
        if (nn0Var == null) {
            return cn.M(2.0f);
        }
        if (z) {
            i2 = nn0Var.l;
        } else {
            i2 = nn0Var.m;
        }
        int size = nn0Var.k.size() - i2;
        return dg9.y(16.0f, Math.max(0, i - size), cn.M(2.0f));
    }

    public static int u4(nn0 nn0Var, nn0 nn0Var2) {
        ArrayList arrayList = nn0Var.k;
        int i = 0;
        if (nn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = nn0Var2.k;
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
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0 && i >= 0 && i < this.A4.size()) {
            return K4(i) instanceof ww9;
        }
        return false;
    }

    public final void A4(nn0 nn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.j3.O(true);
        }
    }

    public final boolean B2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            boolean z = nn0Var.i;
            ArrayList arrayList2 = nn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new x21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            nn0 nn0Var2 = (nn0) arrayList.get(i3);
            ArrayList arrayList3 = nn0Var2.k;
            if (arrayList3.size() == 1 && (nn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = nn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    nn0Var2.b = pageblockblockquote;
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
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nn0 nn0Var = (nn0) arrayList.get(i);
                if (nn0Var.c > 0 && nn0Var.d > 0 && !I3(nn0Var.b)) {
                    int i2 = nn0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        nn0 nn0Var2 = (nn0) arrayList.get(i4);
                        int i5 = nn0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !I3(nn0Var2.b)) {
                            if (nn0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    nn0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList C2() {
        TLRPC.Document document;
        ae7 ae7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                nn0 nn0Var = (nn0) arrayList2.get(i);
                if ((nn0Var.b instanceof TL_iv.pageBlockDocument) && (ae7Var = nn0Var.g) != null && ae7Var.b() && (document2 = nn0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) nn0Var.b).document_id = document2.id;
                }
                for (ae7 ae7Var2 : V3(nn0Var)) {
                    if (ae7Var2.b() && (document = ae7Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(ae7Var2.h);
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
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0 && B3(I4(i))) {
            return true;
        }
        return false;
    }

    public final void C4(String str) {
        pz9 pz9Var = this.y3;
        a2(pz9Var.p0, pz9Var.r0, pz9Var.s0, pz9Var.u0, str.split("\n", -1));
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                if (ae7Var.b() && (document = ae7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(ae7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final ae7 D4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document W2 = W2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (W2 != null) {
                ae7 ae7Var = new ae7();
                ae7Var.c = true;
                ae7Var.a = (byte) 2;
                ae7Var.h = W2;
                ae7Var.i = W2;
                return ae7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document W22 = W2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (W22 != null) {
                ae7 ae7Var2 = new ae7();
                ae7Var2.d = true;
                ae7Var2.a = (byte) 2;
                ae7Var2.h = W22;
                return ae7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document W23 = W2(pageblockvideo.video_id);
                if (W23 != null) {
                    ae7 ae7Var3 = new ae7();
                    ae7Var3.b = true;
                    ae7Var3.a = (byte) 2;
                    ae7Var3.h = W23;
                    ae7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < W23.attributes.size(); i++) {
                        if (W23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) W23.attributes.get(i);
                            ae7Var3.j = tL_documentAttributeVideo.w;
                            ae7Var3.k = tL_documentAttributeVideo.h;
                            return ae7Var3;
                        }
                    }
                    return ae7Var3;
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
                        if (i3 < this.w3.size()) {
                            for (ae7 ae7Var4 : V3((nn0) this.w3.get(i3))) {
                                if (ae7Var4 != null && (photo = ae7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            TL_iv.RichMessage richMessage = this.v3;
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
                            HashMap hashMap = z0a.a;
                            synchronized (z0a.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) z0a.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    ae7 ae7Var5 = new ae7();
                    ae7Var5.a = (byte) 2;
                    ae7Var5.g = photo;
                    ae7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
                    if (y != null) {
                        ae7Var5.j = y.w;
                        ae7Var5.k = y.h;
                    }
                    return ae7Var5;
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
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                if (ae7Var.b() && (photo = ae7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ae7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void E4(nn0 nn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 != null && nn0Var != null && (pageBlock = nn0Var.b) != null) {
            boolean F3 = F3(pageBlock);
            TL_iv.PageBlock pageBlock2 = nn0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock2);
                nn0Var.h = new ArrayList();
                if (k3 != null) {
                    for (int i = 0; i < k3.size(); i++) {
                        ae7 D42 = D4((TL_iv.PageBlock) k3.get(i));
                        ArrayList arrayList = nn0Var.h;
                        if (D42 == null) {
                            D42 = new ae7();
                        }
                        arrayList.add(D42);
                    }
                    return;
                }
                return;
            }
            ae7 D43 = D4(pageBlock2);
            if (D43 != null) {
                nn0Var.g = D43;
            }
        }
    }

    public final ArrayList F2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                    if (ae7Var.b() && (photo = ae7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(ae7Var.g);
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
            nn0 nn0Var = (nn0) obj;
            boolean F3 = F3(nn0Var.b);
            TL_iv.PageBlock pageBlock = nn0Var.b;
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
                        ae7 D42 = D4(pageBlock2);
                        if (D42 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(D42);
                        }
                    }
                    k3.clear();
                    k3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    nn0Var.h = arrayList4;
                    arrayList2.add(nn0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(nn0Var);
            } else {
                ae7 D43 = D4(pageBlock);
                if (D43 != null) {
                    nn0Var.g = D43;
                    arrayList2.add(nn0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void G2() {
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = g1a.g(arrayList);
        K2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        a3(arrayList, g1a.b(g), hashMap);
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.onContentChanged();
            zz9Var.Y();
        }
    }

    public final void G4(int i, int i2, int i3) {
        px9 editText;
        if (i >= 0) {
            View m = this.i3.m(i);
            if (m instanceof w3a) {
                w3a w3aVar = (w3a) m;
                if (i2 == 1 && w3aVar.l()) {
                    editText = w3aVar.getAuthorEditText();
                } else {
                    editText = w3aVar.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof j3a) {
                j3a j3aVar = (j3a) m;
                px9 m2 = j3aVar.m(i2);
                if (m2 == null) {
                    m2 = j3aVar.m(0);
                }
                if (m2 != null) {
                    m2.Q();
                    m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
                }
            } else if (m instanceof ww9) {
                px9 captionEditText = ((ww9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final nn0 H2() {
        int i;
        nn0 I4;
        nn0 U2 = U2();
        if (U2 != null) {
            return U2;
        }
        pz9 pz9Var = this.y3;
        if (pz9Var != null && (i = pz9Var.p0) >= 0 && (I4 = I4(i)) != null) {
            return I4;
        }
        return null;
    }

    public final void H4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof mw9) {
                mw9 mw9Var = (mw9) childAt;
                mw9Var.b.a(mw9Var.a, new jk9(mw9Var, (byte) 5));
            }
        }
        invalidate();
    }

    public final void I2() {
        ArrayList arrayList;
        pz9 pz9Var = this.y3;
        int i = pz9Var.p0;
        int i2 = pz9Var.r0;
        int i3 = pz9Var.s0;
        if (!a2(i, i2, i3, pz9Var.u0, new String[]{""})) {
            if (i > i3) {
                i3 = i;
                i = i3;
            }
            ArrayList arrayList2 = new ArrayList();
            int max = Math.max(0, i);
            while (true) {
                arrayList = this.w3;
                if (max > i3) {
                    break;
                }
                ArrayList arrayList3 = this.A4;
                if (max >= arrayList3.size()) {
                    break;
                }
                nn0 nn0Var = (nn0) arrayList3.get(max);
                if (nn0Var.t == 0 && arrayList.indexOf(nn0Var) >= 0) {
                    arrayList2.add(nn0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.x3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((nn0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                B2();
                a4();
                B4();
                pz9Var.e(false);
                this.j3.O(false);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                post(new wy9(this, (nn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final nn0 I4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                return (nn0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean J2() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            pz9Var.e(false);
            return true;
        } else if (this.t4 == null) {
            return false;
        } else {
            Q2();
            return true;
        }
    }

    public final void J4() {
        ArrayList arrayList = this.w3;
        arrayList.clear();
        arrayList.add(new nn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void K2() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null) {
            pz9Var.e(true);
        }
        Q2();
        r3();
        IdentityHashMap identityHashMap = this.k4;
        for (e1a e1aVar : identityHashMap.values()) {
            e1aVar.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        for (a1a a1aVar : identityHashMap2.values()) {
            a1aVar.a();
        }
        identityHashMap2.clear();
    }

    public final boolean K3() {
        int i;
        nn0 I4;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0 && i >= 0 && i < this.A4.size() && pz9Var.q0 == 1 && pz9Var.t0 == 1 && (I4 = I4(i)) != null && w3a.n(I4.b)) {
            return true;
        }
        return false;
    }

    public final View K4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override
    public final boolean L1() {
        return this.e4;
    }

    public final int L2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (B3((nn0) arrayList.get(i3))) {
                i2++;
            } else if (((nn0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean L3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    nn0 nn0Var = (nn0) arrayList.get(i);
                    if (!nn0Var.i && !B3(nn0Var)) {
                        if (!nn0Var.k.isEmpty() || w3a.n(nn0Var.b)) {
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
        ArrayList arrayList = this.w3;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            int indexOf = arrayList.indexOf(I4(pz9Var.p0));
            int indexOf2 = arrayList.indexOf(I4(pz9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        nn0 U2 = U2();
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

    public final px9 M2(int i) {
        if (!B3(I4(i))) {
            return null;
        }
        View K4 = K4(i);
        if (!(K4 instanceof dx9)) {
            return null;
        }
        return ((dx9) K4).getEditText();
    }

    public final boolean M3() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            int i = pz9Var.p0;
            int i2 = pz9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    nn0 I4 = I4(i);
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
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            if (P3()) {
                int i5 = pz9Var.p0;
                int i6 = pz9Var.q0;
                int i7 = pz9Var.t0;
                int i8 = pz9Var.r0;
                int i9 = pz9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    px9 Y4 = Y4(i5, i10);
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
                px9 M2 = M2(pz9Var.p0);
                if (M2 != null && Math.max(0, Math.min(Math.min(pz9Var.r0, pz9Var.u0), M2.length())) < Math.max(0, Math.min(Math.max(pz9Var.r0, pz9Var.u0), M2.length()))) {
                    return true;
                }
            } else if (A3()) {
                px9 w2 = w2(pz9Var.p0);
                if (w2 != null) {
                    int i11 = pz9Var.r0;
                    int i12 = pz9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), w2.length())) < Math.max(0, Math.min(Math.max(i11, i12), w2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean K3 = K3();
                int i13 = pz9Var.p0;
                if (K3) {
                    px9 s4 = s4(i13);
                    if (s4 != null) {
                        int i14 = pz9Var.r0;
                        int i15 = pz9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), s4.length())) < Math.max(0, Math.min(Math.max(i14, i15), s4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = pz9Var.s0;
                    int i17 = pz9Var.r0;
                    int i18 = pz9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.A4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            nn0 I4 = I4(i19);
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
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.F();
        }
    }

    public final boolean N3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.N3(int, int, int, int, int):boolean");
    }

    public final int[] N4() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null) {
            int i = pz9Var.p0;
            int i2 = pz9Var.s0;
            if (i >= 0 && i2 >= 0) {
                nn0 I4 = I4(i);
                nn0 I42 = I4(i2);
                if (I4 != null && I42 != null) {
                    ArrayList arrayList = this.w3;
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
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.T();
        }
        H4();
    }

    public final boolean O3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            px9 Y4 = Y4(i2, i9);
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

    public final void O4(px9 px9Var) {
        px9Var.g2 = this.u3;
        px9Var.E(new ib2(this, (byte) 4));
    }

    @Override
    public final void P1(vp9 vp9Var) {
        zz9 zz9Var = this.s3;
        if (zz9Var != null && vp9Var != null) {
            View view = vp9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.e4 = zz9Var.d(view.getHeight() + iArr[1]);
        }
    }

    public final boolean P3() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            int i = pz9Var.p0;
            int i2 = pz9Var.s0;
            nn0 I4 = I4(i);
            if (i == i2 && I4 != null && (I4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void P4(defpackage.j3a r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.P4(j3a):void");
    }

    @Override
    public final void Q1(vp9 vp9Var) {
        nn0 nn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (nn0Var != null) {
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            A4(nn0Var);
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            zz9 zz9Var = this.s3;
            if (zz9Var != null) {
                zz9Var.onContentChanged();
            }
        } else if (vp9Var != null) {
            View view = vp9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void Q2() {
        if (this.M3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.M3 = false;
        this.N3 = false;
        this.O3 = null;
        this.P3 = null;
        g76 g76Var = this.u4;
        if (g76Var != null) {
            this.u4 = null;
            g76Var.v();
        }
        j3a j3aVar = this.t4;
        if (j3aVar != null) {
            LinkedHashSet linkedHashSet = j3aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                j3aVar.w.invalidate();
                j3aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean Q3() {
        ht htVar = pq7.v1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += V3((nn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList d3 = d3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = d3.size() + obj.b;
        for (int i3 = 0; i3 < d3.size(); i3++) {
            qy9.b((TL_iv.PageBlock) d3.get(i3), 1, obj);
        }
        if (obj.a > htVar.n0.f() || obj.b > htVar.o0.f() || obj.c > htVar.p0.f() || obj.d > htVar.q0.f() || obj.e > htVar.r0.f()) {
            return false;
        }
        return true;
    }

    public final w3a Q4() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            int i = pz9Var.p0;
            int i2 = pz9Var.s0;
            nn0 I4 = I4(i);
            if (i == i2 && I4 != null && E3(I4.b)) {
                return y2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void R1(vp9 vp9Var) {
        int b;
        htc G;
        nn0 nn0Var = null;
        if (vp9Var != null && (b = vp9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof nn0) {
                nn0Var = (nn0) obj;
            }
        }
        this.d4 = nn0Var;
        this.e4 = false;
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.A();
        }
    }

    public final Editable R4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (B3(I4(i))) {
                px9 M2 = M2(i);
                if (M2 != null) {
                    return M2.getText();
                }
                return null;
            } else if (K3()) {
                px9 s4 = s4(i);
                if (s4 != null) {
                    return s4.getText();
                }
                return null;
            } else {
                nn0 I4 = I4(i);
                if (I4 != null && E3(I4.b)) {
                    int l2 = l2(i);
                    if (dg9.x(i2, i4, l2, 0) < dg9.g(i2, i4, l2, 0)) {
                        w3a y2 = y2(i);
                        if (y2 != null) {
                            return y2.getEditText().getText();
                        }
                        return w3a.z(I4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock S4(defpackage.nn0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.S4(nn0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final px9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return (px9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                return ((w3a) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] T3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Y3.size();
            ArrayList arrayList = this.Y3;
            if (i2 < size) {
                int length = w3a.y(((nn0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, w3a.y(((nn0) this.Y3.get(size2)).b).length()};
            }
        }
    }

    public final boolean T4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.T4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean U1(nn0 nn0Var, nn0 nn0Var2, int i) {
        float f;
        if (E3(nn0Var.b)) {
            TL_iv.PageBlock pageBlock = nn0Var2.b;
            ArrayList arrayList = nn0Var2.k;
            if (E3(pageBlock)) {
                View K1 = K1(nn0Var2);
                if (K1 instanceof w3a) {
                    px9 editText = ((w3a) K1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = w3a.z(nn0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (G3(nn0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = u24.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        w3a.b(nn0Var.b, editText.getText());
                        nn0Var2.b = nn0Var.b;
                        nn0Var2.c = nn0Var.c;
                        nn0Var2.d = nn0Var.d;
                        nn0Var2.e = nn0Var.e;
                        nn0Var2.f = nn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(nn0Var.k);
                        this.w3.remove(i - 1);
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

    public final nn0 U2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                if (w3aVar.getEditText().isFocused() || (w3aVar.l() && w3aVar.h.isFocused())) {
                    return w3aVar.getRow();
                }
            }
        }
        return null;
    }

    public final int U3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i3 < arrayList.size()) {
                nn0 nn0Var = (nn0) arrayList.get(i3);
                if (B3(nn0Var)) {
                    i2++;
                } else if (nn0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void U4(View view) {
        vp9 W;
        int b;
        if (view != null && this.k3 != null && this.n3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.j3.H(b) >= 0) {
            this.L3 = true;
            pz9 pz9Var = this.y3;
            if (pz9Var.w()) {
                pz9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.k3.s(W);
        }
    }

    public final void V1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.V1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final j3a V2() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return Y2((px9) findFocus);
        }
        return null;
    }

    public final void V4(nn0 nn0Var, ae7 ae7Var, a27 a27Var) {
        float f;
        e1a e1aVar = (e1a) this.k4.remove(ae7Var);
        if (e1aVar != null) {
            e1aVar.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        a1a a1aVar = (a1a) identityHashMap.remove(ae7Var);
        if (a1aVar != null) {
            a1aVar.a();
        }
        ae7Var.a = (byte) 1;
        ae7Var.f = 0.0f;
        a1a a1aVar2 = new a1a(this.q3, a27Var, new xh8(this, ae7Var, nn0Var, (byte) 6));
        identityHashMap.put(ae7Var, a1aVar2);
        if (!a1aVar2.f && !a1aVar2.h && !a1aVar2.n) {
            a1aVar2.f = true;
            int i = a27Var.F;
            int i2 = a27Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(a27Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            n0d n0dVar = null;
            r8 = null;
            ArrayList arrayList = null;
            n0dVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = a27Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                n0d n0dVar2 = new n0d();
                n0dVar2.a = 0L;
                n0dVar2.d = 0.0f;
                long j = 3000;
                n0dVar2.b = Math.min(3000L, a27Var.t);
                while (true) {
                    long j2 = n0dVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            n0dVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        n0dVar2.b = 3000L;
                        break;
                    }
                }
                n0dVar2.e = (float) j;
                n0dVar2.f = 1;
                n0dVar2.g = 0;
                n0dVar2.o = a27Var.I;
                n0dVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                n0dVar2.r = j;
                n0dVar2.n = 30;
                n0dVar2.w = j;
                n0dVar2.B = a27Var.o;
                String str = a27Var.k;
                if (str != null) {
                    n0dVar2.C = str;
                    ArrayList arrayList2 = a27Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = a27Var.q;
                    }
                    n0dVar2.H = arrayList;
                } else {
                    n0dVar2.C = a27Var.j;
                    n0dVar2.H = a27Var.p;
                }
                n0dVar2.J = true;
                s17 s17Var = a27Var.A;
                if (s17Var != null) {
                    int i5 = s17Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * s17Var.e);
                    i2 = (int) (i2 * s17Var.f);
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
                    i7 = dg9.e(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = dg9.e(i8, 16.0f, 1) << 4;
                }
                n0dVar2.k = i7;
                n0dVar2.h = i7;
                n0dVar2.l = i8;
                n0dVar2.i = i8;
                n0dVar2.m = -1;
                n0dVar2.u = true;
                n0dVar2.c = 0L;
                n0dVar = n0dVar2;
            }
            a1aVar2.d = n0dVar;
            if (n0dVar != null && n0dVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(ok4.B(4), "rich_anim_" + yxa.p() + ".mp4").getAbsolutePath();
                a1aVar2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                fi7 fi7Var = new fi7(a1aVar2.a, tL_message, null, false, false);
                a1aVar2.c = fi7Var;
                fi7Var.r0 = a1aVar2.d;
                j38 f4 = j38.f(a1aVar2.a);
                f4.a(a1aVar2, j38.c2);
                f4.a(a1aVar2, j38.d2);
                f4.a(a1aVar2, j38.e2);
                MediaController.x().e0(a1aVar2.c, false, false, false);
                return;
            }
            a1aVar2.b();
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
        for (int i3 = 0; i3 < this.w3.size(); i3++) {
            for (ae7 ae7Var : V3((nn0) this.w3.get(i3))) {
                if (ae7Var != null && (document = ae7Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.v3;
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
        HashMap hashMap = z0a.a;
        synchronized (z0a.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) z0a.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void W4(nn0 nn0Var, ae7 ae7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        e1a e1aVar = (e1a) identityHashMap.remove(ae7Var);
        if (e1aVar != null) {
            e1aVar.b();
        }
        e1a e1aVar2 = new e1a(this.q3, str, z, i, i2, i3, new oz9(this, ae7Var, nn0Var));
        identityHashMap.put(ae7Var, e1aVar2);
        e1aVar2.d();
    }

    public final void X1(nn0 nn0Var, a27 a27Var) {
        TL_iv.PageBlock pageblockvideo;
        b0a b0aVar;
        if (nn0Var != null && H3(nn0Var.b)) {
            String str = a27Var.h;
            if (str == null) {
                str = a27Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                ae7 Y3 = Y3(a27Var, str2);
                boolean c = a1a.c(a27Var);
                if (!a27Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (F3(nn0Var.b)) {
                    k3(nn0Var.b).add(pageblockvideo);
                    ArrayList arrayList = nn0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        nn0Var.h = arrayList;
                    }
                    arrayList.add(Y3);
                } else {
                    ae7 ae7Var = nn0Var.g;
                    if (ae7Var != null && ae7Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = nn0Var.b.caption;
                        vw9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(nn0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        nn0Var.h = arrayList3;
                        arrayList3.add(nn0Var.g);
                        nn0Var.h.add(Y3);
                        nn0Var.g = null;
                        nn0Var.b = pageblockcollage;
                    } else {
                        nn0Var.b = pageblockvideo;
                        nn0Var.g = Y3;
                    }
                }
                this.j3.O(false);
                w4(nn0Var);
                if (c) {
                    V4(nn0Var, Y3, a27Var);
                    b0aVar = this;
                } else {
                    b0aVar = this;
                    b0aVar.W4(nn0Var, Y3, str2, a27Var.b, a27Var.F, a27Var.G, a27Var.E);
                }
                py9 py9Var2 = b0aVar.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                b0aVar.s3.onContentChanged();
            }
        }
    }

    public final int X2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (!nn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    nn0 nn0Var2 = (nn0) arrayList.get(i5);
                    if (B3(nn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) nn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (nn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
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

    public final Editable X4(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            return ((w3a) K1).getEditText().getText();
        }
        return w3a.z(nn0Var.b);
    }

    public final void Y1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.RichMessage richMessage2 = this.v3;
            if (richMessage2 == null) {
                this.v3 = richMessage;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                if (arrayList2 != null) {
                    richMessage2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null) {
                    this.v3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            a3(arrayList4, richMessage.blocks, this.x3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    E4((nn0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.w3;
                int size = arrayList5.size();
                nn0 U2 = U2();
                if (U2 != null && (indexOf = arrayList5.indexOf(U2)) >= 0) {
                    TL_iv.PageBlock pageBlock = U2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && w3a.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                a4();
                B4();
                this.j3.O(false);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                zz9 zz9Var = this.s3;
                if (zz9Var != null) {
                    zz9Var.onContentChanged();
                }
            }
        }
    }

    public final px9 Y4(int i, int i2) {
        View K4 = K4(i);
        if (!(K4 instanceof j3a)) {
            return null;
        }
        return ((j3a) K4).m(i2);
    }

    public final nn0 Z1(nn0 nn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            nn0 nn0Var2 = (nn0) arrayList.get(i2);
            if (nn0Var2.t != 0) {
                return nn0Var2;
            }
            return null;
        }
        return null;
    }

    public final void Z2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                w3aVar.f.L();
                w3aVar.h.L();
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).getEditText().L();
            }
        }
    }

    public final nn0 Z3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                nn0 nn0Var = (nn0) arrayList.get(i);
                if (!nn0Var.i) {
                    if (nn0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = nn0Var.b;
                        if (I3(pageBlock) && !p3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return nn0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean a2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.a2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void a4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nn0 nn0Var = (nn0) arrayList.get(i);
                if (!nn0Var.k.isEmpty() && w3a.n(nn0Var.b)) {
                    long a = zw9.a();
                    TL_iv.RichText i2 = w3a.i(nn0Var.b);
                    if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                        this.x3.put(Long.valueOf(a), i2);
                    }
                    nn0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = nn0Var.b.text;
                    nn0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void b2() {
        w3a w3aVar;
        nn0 nn0Var;
        t3a t3aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof w3a) && (nn0Var = (w3aVar = (w3a) childAt).y) != null && (t3aVar = w3aVar.H) != null) {
                w3aVar.d(nn0Var, t3aVar, w3aVar.I);
            }
        }
    }

    public final void b4(nn0 nn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf < 0) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        nn0Var2.k.addAll(nn0Var.k);
        arrayList.add(indexOf + 1, nn0Var2);
        B4();
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        post(new wy9(this, nn0Var2, (byte) 24));
    }

    public final void b5() {
        boolean z;
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i >= 0) {
                ArrayList arrayList = this.w3;
                if (i2 < arrayList.size() && i <= i2) {
                    py9 py9Var = this.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    if (L3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            nn0 nn0Var = (nn0) arrayList.get(i3);
                            boolean z2 = nn0Var.i;
                            ArrayList arrayList2 = nn0Var.k;
                            if (!z2 && !B3(nn0Var)) {
                                if (w3a.n(nn0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = nn0Var.b.text;
                                    nn0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    rl4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = zw9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            nn0 nn0Var2 = (nn0) arrayList.get(i4);
                            boolean z3 = nn0Var2.i;
                            ArrayList arrayList3 = nn0Var2.k;
                            if (!z3 && !B3(nn0Var2)) {
                                if (w3a.n(nn0Var2.b)) {
                                    long a2 = zw9.a();
                                    TL_iv.RichText i5 = w3a.i(nn0Var2.b);
                                    if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                        this.x3.put(Long.valueOf(a2), i5);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = nn0Var2.b.text;
                                    nn0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    B2();
                    a4();
                    B4();
                    pz9 pz9Var = this.y3;
                    if (pz9Var != null && pz9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nn0 nn0Var3 = (nn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    nn0 nn0Var4 = (nn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.j3.O(false);
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    if (z) {
                        post(new dd9(this, nn0Var3, nn0Var4, (byte) 9));
                    } else {
                        post(new wy9(this, nn0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean c2(int i, int i2) {
        pz9 pz9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] T3 = T3(max);
            int[] T32 = T3(max2);
            nn0 nn0Var = (nn0) this.Y3.get(T3[0]);
            if (T3[0] != T32[0] && max != max2) {
                View K1 = K1(nn0Var);
                View K12 = K1(this.Y3.get(T32[0]));
                if ((K1 instanceof w3a) && (K12 instanceof w3a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        pz9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        pz9Var.W(i3, w3a.y(((nn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    w3a w3aVar = (w3a) K1;
                    int length = w3aVar.getEditText().length();
                    if (T3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!pz9Var.i0(w3aVar, 0, T3[1], length)) {
                        w3aVar.A();
                        return true;
                    }
                    pz9Var.a0(0, T32[1], (w3a) K12);
                    return true;
                }
            } else {
                View K13 = K1(nn0Var);
                if (K13 instanceof w3a) {
                    w3a w3aVar2 = (w3a) K13;
                    w3aVar2.A();
                    px9 editText = w3aVar2.getEditText();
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
        b0a b0aVar;
        int i4;
        int i5;
        b0a b0aVar2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            nn0 nn0Var = (nn0) arrayList2.get(i6);
            boolean z3 = nn0Var.i;
            ArrayList arrayList3 = nn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    nn0 nn0Var2 = (nn0) arrayList2.get(i7);
                    if (nn0Var2.k.size() <= i3 || ((Long) nn0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> c3 = this.c3(i6, i7, i3 + 1, true);
                if (c3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.x3.get(l);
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
            } else if (B3(nn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int U3 = this.U3(i6);
                pageblockdetails.blocks = this.c3(i6 + 1, Math.min(U3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = U3 + 1;
            } else {
                int i8 = nn0Var.c;
                if (i8 <= 0) {
                    N2(nn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    b0aVar2 = this;
                } else {
                    int[] iArr = {i6};
                    if (nn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        b0aVar = this;
                    } else {
                        z2 = false;
                        b0aVar = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock n2 = b0aVar.n2(i6, i8, i4, i5, z2, iArr);
                    b0aVar2 = b0aVar;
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
                this = b0aVar2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) y50.g(1, arrayList))) {
                rl4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean c4(defpackage.nn0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.c4(nn0, boolean):boolean");
    }

    public final void c5(defpackage.nn0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.c5(nn0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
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
            ArrayList arrayList6 = this.w3;
            if (i8 < arrayList6.size()) {
                nn0 nn0Var = (nn0) arrayList6.get(i8);
                ArrayList arrayList7 = nn0Var.j;
                ArrayList arrayList8 = nn0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (nn0Var.i) {
                    if (!arrayList.isEmpty()) {
                        rl4.v(1, arrayList);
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
                        arrayList7.add((zw9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, nn0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (nn0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(zw9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && I3(nn0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(nn0Var.a));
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
                    if (B3(nn0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) nn0Var.b).open;
                        zw9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (w3a.n(nn0Var.b)) {
                        zw9.a();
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
        return c3(0, this.w3.size(), 0, false);
    }

    public final boolean d4(defpackage.nn0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.d4(nn0, boolean):boolean");
    }

    public final boolean d5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.d5():boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        nn0 nn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        nn0 nn0Var2;
        nn0 nn0Var3;
        float f;
        nn0 nn0Var4;
        boolean z;
        nn0 nn0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.A4;
                if (i4 >= childCount) {
                    break;
                }
                int U = RecyclerView.U(getChildAt(i4));
                if (U >= 0 && U < arrayList.size()) {
                    nn0Var5 = (nn0) arrayList.get(U);
                } else {
                    nn0Var5 = null;
                }
                if (nn0Var5 != null) {
                    ArrayList arrayList3 = nn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    ss9 ss9Var = new ss9(this);
                    this.B4 = ss9Var;
                    ss9Var.a(null, null, null, this.r3, 1);
                    kmf.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    nn0 nn0Var6 = null;
                    nn0 nn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                nn0Var = (nn0) arrayList.get(U2);
                            } else {
                                nn0Var = null;
                            }
                            if (nn0Var != null) {
                                ArrayList arrayList4 = nn0Var.k;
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
                            nn0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int t4 = t4(i6, nn0Var6, true);
                            l2 = l;
                            int t42 = t4(i6, nn0Var7, false);
                            if (f4 - f2 <= cn.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = cn.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = cn.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = yz6.y(16.0f, getWidth(), M);
                                if (y - M2 > cn.M(8.0f)) {
                                    float floor = (float) Math.floor(yxa.U0 / 3.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(M2, t4 + f2, y, f4 - t42);
                                    nn0Var2 = nn0Var6;
                                    nn0Var3 = nn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            nn0Var2 = nn0Var6;
                            nn0Var3 = nn0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            nn0Var2 = nn0Var6;
                            nn0Var3 = nn0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                nn0Var4 = nn0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                nn0Var4 = nn0Var2;
                                z = z2;
                            }
                            if (nn0Var != null && nn0Var == this.d4) {
                                z2 = z;
                                f3 = f;
                            } else {
                                float y2 = view.getY();
                                float height = view.getHeight() + y2;
                                if (y2 < f2) {
                                    f2 = y2;
                                }
                                if (height > f4) {
                                    f4 = height;
                                }
                                f3 = Math.min(f, view.getAlpha());
                                z2 = z;
                            }
                            nn0Var7 = nn0Var;
                        } else {
                            nn0Var7 = nn0Var3;
                            f3 = f;
                            nn0Var4 = nn0Var2;
                        }
                        i7++;
                        nn0Var6 = nn0Var4;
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

    public final void e2(fi7 fi7Var) {
        TLRPC.Document I0;
        String str;
        if (fi7Var != null && (I0 = fi7Var.I0()) != null) {
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            nn0 nn0Var = new nn0(pageblockaudio, 0, 0);
            ae7 ae7Var = new ae7();
            nn0Var.g = ae7Var;
            ae7Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = fi7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                ae7 ae7Var2 = nn0Var.g;
                ae7Var2.i = I0;
                ae7Var2.e = str;
                ae7Var2.a = (byte) 1;
                ae7Var2.f = 0.0f;
            } else {
                ae7Var.h = I0;
                ae7Var.i = I0;
                ae7Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            y3(nn0Var);
            if (z) {
                ae7 ae7Var3 = nn0Var.g;
                String str2 = ae7Var3.e;
                IdentityHashMap identityHashMap = this.k4;
                e1a e1aVar = (e1a) identityHashMap.remove(ae7Var3);
                if (e1aVar != null) {
                    e1aVar.b();
                }
                e1a e1aVar2 = new e1a(this.q3, str2, I0, new nz9(this, ae7Var3, nn0Var));
                identityHashMap.put(ae7Var3, e1aVar2);
                e1aVar2.d();
            }
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final boolean e3() {
        nn0 nn0Var;
        ArrayList arrayList = this.w3;
        if (arrayList.isEmpty()) {
            nn0Var = null;
        } else {
            nn0Var = (nn0) y50.g(1, arrayList);
        }
        if (nn0Var != null && !I3(nn0Var.b) && !nn0Var.i && !B3(nn0Var) && !O2(nn0Var.b)) {
            if (!(K1(nn0Var) instanceof w3a)) {
                return false;
            }
            i3(nn0Var);
            return true;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(nn0Var2);
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        post(new wy9(this, nn0Var2, (byte) 20));
        return true;
    }

    public final void e4() {
        if (this.T3) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.h();
        }
        this.s3.y();
        x4();
    }

    public final boolean e5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.e5(android.view.View, float, float):boolean");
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

    public final void f3(nn0 nn0Var, boolean z) {
        int i;
        View K1 = K1(nn0Var);
        if (K1 instanceof b3a) {
            px9 px9Var = ((b3a) K1).r;
            px9Var.P();
            if (z) {
                i = px9Var.length();
            } else {
                i = 0;
            }
            px9Var.setSelection(i);
            return;
        }
        g3(nn0Var, z);
    }

    public final void f4() {
        int length;
        int x;
        int g;
        int length2;
        int x2;
        int g2;
        int length3;
        int x3;
        int g3;
        int length4;
        int x4;
        int g4;
        px9 Y4;
        int length5;
        int x5;
        int g5;
        boolean P3 = P3();
        pz9 pz9Var = this.y3;
        if (P3) {
            int i = pz9Var.p0;
            int i2 = pz9Var.q0;
            if (i2 == pz9Var.t0 && (Y4 = Y4(i, i2)) != null && (x5 = dg9.x(pz9Var.r0, pz9Var.u0, (length5 = Y4.length()), 0)) < (g5 = dg9.g(pz9Var.r0, pz9Var.u0, length5, 0))) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                if (y3a.h(Y4.getText(), x5, g5)) {
                    y3a.n(Y4.getText(), x5, g5);
                    Y4.f();
                    o4(i, i2);
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    x4();
                }
                Y4.Y1 = x5;
                Y4.Z1 = g5;
                Y4.D();
            }
        } else if (C3()) {
            int i3 = pz9Var.p0;
            px9 M2 = M2(i3);
            if (M2 != null && (x4 = dg9.x(pz9Var.r0, pz9Var.u0, (length4 = M2.length()), 0)) < (g4 = dg9.g(pz9Var.r0, pz9Var.u0, length4, 0))) {
                py9 py9Var3 = this.U3;
                if (py9Var3 != null) {
                    py9Var3.d();
                }
                if (y3a.h(M2.getText(), x4, g4)) {
                    y3a.n(M2.getText(), x4, g4);
                    M2.f();
                    m4(i3);
                    py9 py9Var4 = this.U3;
                    if (py9Var4 != null) {
                        py9Var4.h();
                    }
                    x4();
                }
                M2.Y1 = x4;
                M2.Z1 = g4;
                M2.D();
            }
        } else if (A3()) {
            int i4 = pz9Var.p0;
            px9 w2 = w2(i4);
            if (w2 != null && (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = w2.length()), 0)) < (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                py9 py9Var5 = this.U3;
                if (py9Var5 != null) {
                    py9Var5.d();
                }
                if (y3a.h(w2.getText(), x3, g3)) {
                    y3a.n(w2.getText(), x3, g3);
                    w2.f();
                    l4(i4);
                    py9 py9Var6 = this.U3;
                    if (py9Var6 != null) {
                        py9Var6.h();
                    }
                    x4();
                }
                w2.Y1 = x3;
                w2.Z1 = g3;
                w2.D();
            }
        } else if (K3()) {
            int i5 = pz9Var.p0;
            px9 s4 = s4(i5);
            if (s4 != null && (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = s4.length()), 0)) < (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                py9 py9Var7 = this.U3;
                if (py9Var7 != null) {
                    py9Var7.d();
                }
                if (y3a.h(s4.getText(), x2, g2)) {
                    y3a.n(s4.getText(), x2, g2);
                    s4.f();
                    n4(i5);
                    py9 py9Var8 = this.U3;
                    if (py9Var8 != null) {
                        py9Var8.h();
                    }
                    x4();
                }
                s4.Y1 = x2;
                s4.Z1 = g2;
                s4.D();
            }
        } else {
            w3a Q4 = Q4();
            if (Q4 == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = Q4.getEditText().length()), 0)) >= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                return;
            }
            py9 py9Var9 = this.U3;
            if (py9Var9 != null) {
                py9Var9.d();
            }
            if (y3a.h(Q4.getEditText().getText(), x, g)) {
                y3a.n(Q4.getEditText().getText(), x, g);
                Q4.getEditText().f();
                Q4.w();
                py9 py9Var10 = this.U3;
                if (py9Var10 != null) {
                    py9Var10.h();
                }
                x4();
            }
            px9 editText = Q4.getEditText();
            editText.Y1 = x;
            editText.Z1 = g;
            Q4.getEditText().D();
        }
    }

    public final void f5(nn0 nn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.w3;
            if (arrayList.indexOf(nn0Var2) >= 0 && !B3(nn0Var2) && !nn0Var2.i) {
                TL_iv.PageBlock pageBlock2 = nn0Var2.b;
                if (pageBlock != pageBlock2 && E3(pageBlock2) && E3(pageBlock)) {
                    w3a y2 = y2(arrayList.indexOf(nn0Var2));
                    if (y2 != null) {
                        z3 = y2.getEditText().getText();
                    } else {
                        z3 = w3a.z(nn0Var2.b);
                    }
                    w3a.b(pageBlock, z3);
                    TL_iv.RichText i3 = w3a.i(nn0Var2.b);
                    if (i3 != null && w3a.i(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                        }
                    }
                }
                c5(nn0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void g2(TLRPC.Document document, String str) {
        if (document != null) {
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            nn0 nn0Var = new nn0(pageblockdocument, 0, 0);
            ae7 ae7Var = new ae7();
            nn0Var.g = ae7Var;
            ae7Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && ds1.t(str)) {
                    ae7 ae7Var2 = nn0Var.g;
                    ae7Var2.h = document;
                    ae7Var2.e = str;
                    ae7Var2.a = (byte) 1;
                    ae7Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                ae7Var.h = document;
                ae7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            y3(nn0Var);
            if (z) {
                ae7 ae7Var3 = nn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                e1a e1aVar = (e1a) identityHashMap.remove(ae7Var3);
                if (e1aVar != null) {
                    e1aVar.b();
                }
                e1a e1aVar2 = new e1a(this.q3, str, document, new mz9(this, ae7Var3, nn0Var, str));
                identityHashMap.put(ae7Var3, e1aVar2);
                e1aVar2.d();
            }
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void g3(nn0 nn0Var, boolean z) {
        View K1 = K1(nn0Var);
        if (K1 instanceof j3a) {
            j3a j3aVar = (j3a) K1;
            px9 px9Var = j3aVar.r;
            l3c l3cVar = j3aVar.J;
            if (l3cVar != null) {
                if (!z) {
                    px9Var.P();
                    px9Var.setSelection(0);
                    return;
                } else if (!l3cVar.g.isEmpty()) {
                    m3a m = j3aVar.w.m((TL_iv.pageTableCell) y50.g(1, j3aVar.J.g));
                    if (m != null) {
                        px9 px9Var2 = m.a;
                        px9Var2.P();
                        px9Var2.setSelection(px9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (K1 instanceof w3a)) {
            w3a w3aVar = (w3a) K1;
            if (w3aVar.l()) {
                w3aVar.f();
                return;
            }
        }
        px9 W3 = W3(K1);
        if (W3 == null) {
            h3(nn0Var);
            return;
        }
        W3.P();
        if (z) {
            W3.setSelection(W3.length());
        }
    }

    public final void g4(int i) {
        int i2;
        py9 py9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int x;
        int g;
        boolean z2;
        int i7;
        int length2;
        int x2;
        int g2;
        boolean z3;
        int i8;
        int length3;
        int x3;
        int g3;
        boolean z4;
        int i9;
        py9 py9Var2;
        int i10;
        int i11;
        int i12;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            boolean P3 = P3();
            zz9 zz9Var = this.s3;
            int i13 = 0;
            if (P3) {
                int i14 = pz9Var.p0;
                int i15 = pz9Var.q0;
                int i16 = pz9Var.t0;
                int i17 = pz9Var.r0;
                int i18 = pz9Var.u0;
                boolean O3 = O3(i, i14, i15, i17, i16, i18);
                if (!O3) {
                    i9 = A2(i);
                } else {
                    i9 = 0;
                }
                py9 py9Var3 = this.U3;
                if (py9Var3 != null) {
                    py9Var3.d();
                }
                this.T3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    px9 Y4 = Y4(i14, i19);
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
                this.T3 = false;
                if (z5 && (py9Var2 = this.U3) != null) {
                    py9Var2.h();
                }
                zz9Var.y();
                if (z5) {
                    x4();
                }
            } else if (C3()) {
                int i21 = pz9Var.p0;
                px9 M2 = M2(i21);
                if (M2 != null && (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = M2.length()), 0)) < (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                    if ((M2.c(x3, g3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    py9 py9Var4 = this.U3;
                    if (py9Var4 != null) {
                        py9Var4.d();
                    }
                    this.T3 = true;
                    if (z4) {
                        int A2 = A2(i);
                        if (A2 != 0) {
                            M2.b(A2, x3, g3);
                        }
                        M2.a(i, x3, g3);
                    } else {
                        M2.b(i, x3, g3);
                    }
                    this.T3 = false;
                    m4(i21);
                    M2.f();
                    M2.requestLayout();
                    py9 py9Var5 = this.U3;
                    if (py9Var5 != null) {
                        py9Var5.h();
                    }
                    zz9Var.y();
                    x4();
                }
            } else if (A3()) {
                int i22 = pz9Var.p0;
                px9 w2 = w2(i22);
                if (w2 != null && (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = w2.length()), 0)) < (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                    if ((w2.c(x2, g2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = A2(i);
                    } else {
                        i8 = 0;
                    }
                    py9 py9Var6 = this.U3;
                    if (py9Var6 != null) {
                        py9Var6.d();
                    }
                    this.T3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            w2.b(i8, x2, g2);
                        }
                        w2.a(i, x2, g2);
                    } else {
                        w2.b(i, x2, g2);
                    }
                    w2.f();
                    w2.requestLayout();
                    l4(i22);
                    this.T3 = false;
                    py9 py9Var7 = this.U3;
                    if (py9Var7 != null) {
                        py9Var7.h();
                    }
                    zz9Var.y();
                    x4();
                }
            } else {
                boolean K3 = K3();
                int i23 = pz9Var.p0;
                if (K3) {
                    px9 s4 = s4(i23);
                    if (s4 != null && (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = s4.length()), 0)) < (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                        if ((s4.c(x, g) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = A2(i);
                        } else {
                            i7 = 0;
                        }
                        py9 py9Var8 = this.U3;
                        if (py9Var8 != null) {
                            py9Var8.d();
                        }
                        this.T3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                s4.b(i7, x, g);
                            }
                            s4.a(i, x, g);
                        } else {
                            s4.b(i, x, g);
                        }
                        s4.f();
                        s4.requestLayout();
                        n4(i23);
                        this.T3 = false;
                        py9 py9Var9 = this.U3;
                        if (py9Var9 != null) {
                            py9Var9.h();
                        }
                        zz9Var.y();
                        x4();
                        return;
                    }
                    return;
                }
                int i24 = pz9Var.s0;
                int i25 = pz9Var.r0;
                int i26 = pz9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.A4.size()) {
                    int i27 = i;
                    boolean N3 = N3(i27, i23, i25, i24, i26);
                    boolean z6 = !N3;
                    if (!N3) {
                        i2 = A2(i27);
                    } else {
                        i2 = 0;
                    }
                    py9 py9Var10 = this.U3;
                    if (py9Var10 != null) {
                        py9Var10.d();
                    }
                    this.T3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        nn0 I4 = I4(i28);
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
                                    w3a y2 = y2(i28);
                                    if (y2 != null) {
                                        gv4 styleDelegate = y2.getStyleDelegate();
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
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(w3a.z(I4.b));
                                        if (!N3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            y3a.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        y3a.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        w3a.b(I4.b, spannableStringBuilder);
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
                    this.T3 = i13;
                    if (z8 && (py9Var = this.U3) != null) {
                        py9Var.h();
                    }
                    zz9Var.y();
                    if (z8) {
                        x4();
                    }
                }
            }
        }
    }

    public final void g5(nn0 nn0Var, TL_iv.PageBlock pageBlock) {
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 == null) {
            return;
        }
        f5(nn0Var2, pageBlock, nn0Var2.c, nn0Var2.d, nn0Var2.e, nn0Var2.f);
    }

    public px9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return (px9) findFocus;
        }
        return null;
    }

    public q0a getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public m6c getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(Uri uri) {
        boolean contains;
        if (uri != null) {
            nn0 nn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            String str2 = str;
            if (str2 != null) {
                contains = str2.startsWith("video");
            } else {
                contains = uri.toString().contains("video");
            }
            boolean z = contains;
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new me5(this, uri, z, str2, i, nn0Var));
        }
    }

    public final void h3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            ((w3a) K1).A();
        } else if (K1 instanceof dx9) {
            ((dx9) K1).d.P();
        }
    }

    public final void h4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.h4(android.view.View):void");
    }

    public final void h5(nn0 nn0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 == null) {
            return;
        }
        if (i == 0) {
            f5(nn0Var2, nn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, nn0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, nn0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = nn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && nn0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        f5(nn0Var2, pageBlock, max, i2, z, z2);
    }

    public final void i2(a27 a27Var) {
        TL_iv.PageBlock pageblockvideo;
        b0a b0aVar;
        String str = a27Var.h;
        if (str == null) {
            str = a27Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        boolean c = a1a.c(a27Var);
        if (!a27Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        nn0 nn0Var = new nn0(pageblockvideo, 0, 0);
        nn0Var.g = Y3(a27Var, str2);
        y3(nn0Var);
        ae7 ae7Var = nn0Var.g;
        if (c) {
            V4(nn0Var, ae7Var, a27Var);
            b0aVar = this;
        } else {
            b0aVar = this;
            b0aVar.W4(nn0Var, ae7Var, str2, a27Var.b, a27Var.F, a27Var.G, a27Var.E);
        }
        py9 py9Var2 = b0aVar.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        b0aVar.s3.onContentChanged();
    }

    public final void i3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            w3a w3aVar = (w3a) K1;
            w3aVar.A();
            px9 editText = w3aVar.getEditText();
            editText.setSelection(editText.length());
        } else if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.d.P();
            px9 editText2 = dx9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void i4() {
        int length;
        int x;
        int g;
        int length2;
        int x2;
        int g2;
        int length3;
        int x3;
        int g3;
        int length4;
        int x4;
        int g4;
        px9 Y4;
        int length5;
        int x5;
        int g5;
        boolean P3 = P3();
        zz9 zz9Var = this.s3;
        pz9 pz9Var = this.y3;
        if (P3) {
            int i = pz9Var.p0;
            int i2 = pz9Var.q0;
            if (i2 == pz9Var.t0 && (Y4 = Y4(i, i2)) != null && (x5 = dg9.x(pz9Var.r0, pz9Var.u0, (length5 = Y4.length()), 0)) < (g5 = dg9.g(pz9Var.r0, pz9Var.u0, length5, 0))) {
                boolean h = y3a.h(Y4.getText(), x5, g5);
                py9 py9Var = this.U3;
                if (h) {
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    y3a.n(Y4.getText(), x5, g5);
                    Y4.f();
                    o4(i, i2);
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    zz9Var.y();
                    x4();
                    return;
                }
                if (py9Var != null) {
                    py9Var.d();
                }
                if (y3a.g(Y4.getText(), x5, g5)) {
                    y3a.m(Y4.getText(), x5, g5);
                    Y4.f();
                    o4(i, i2);
                    py9 py9Var3 = this.U3;
                    if (py9Var3 != null) {
                        py9Var3.h();
                    }
                    x4();
                }
                Y4.Y1 = x5;
                Y4.Z1 = g5;
                s3(false);
                O4(Y4);
            }
        } else if (C3()) {
            int i3 = pz9Var.p0;
            px9 M2 = M2(i3);
            if (M2 != null && (x4 = dg9.x(pz9Var.r0, pz9Var.u0, (length4 = M2.length()), 0)) < (g4 = dg9.g(pz9Var.r0, pz9Var.u0, length4, 0))) {
                boolean h2 = y3a.h(M2.getText(), x4, g4);
                py9 py9Var4 = this.U3;
                if (h2) {
                    if (py9Var4 != null) {
                        py9Var4.d();
                    }
                    y3a.n(M2.getText(), x4, g4);
                    M2.f();
                    m4(i3);
                    py9 py9Var5 = this.U3;
                    if (py9Var5 != null) {
                        py9Var5.h();
                    }
                    zz9Var.y();
                    x4();
                    return;
                }
                if (py9Var4 != null) {
                    py9Var4.d();
                }
                if (y3a.g(M2.getText(), x4, g4)) {
                    y3a.m(M2.getText(), x4, g4);
                    M2.f();
                    m4(i3);
                    py9 py9Var6 = this.U3;
                    if (py9Var6 != null) {
                        py9Var6.h();
                    }
                    x4();
                }
                M2.Y1 = x4;
                M2.Z1 = g4;
                s3(false);
                O4(M2);
            }
        } else if (A3()) {
            int i4 = pz9Var.p0;
            px9 w2 = w2(i4);
            if (w2 != null && (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = w2.length()), 0)) < (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                boolean h3 = y3a.h(w2.getText(), x3, g3);
                py9 py9Var7 = this.U3;
                if (h3) {
                    if (py9Var7 != null) {
                        py9Var7.d();
                    }
                    y3a.n(w2.getText(), x3, g3);
                    w2.f();
                    l4(i4);
                    py9 py9Var8 = this.U3;
                    if (py9Var8 != null) {
                        py9Var8.h();
                    }
                    zz9Var.y();
                    x4();
                    return;
                }
                if (py9Var7 != null) {
                    py9Var7.d();
                }
                if (y3a.g(w2.getText(), x3, g3)) {
                    y3a.m(w2.getText(), x3, g3);
                    w2.f();
                    l4(i4);
                    py9 py9Var9 = this.U3;
                    if (py9Var9 != null) {
                        py9Var9.h();
                    }
                    x4();
                }
                w2.Y1 = x3;
                w2.Z1 = g3;
                s3(false);
                O4(w2);
            }
        } else if (K3()) {
            int i5 = pz9Var.p0;
            px9 s4 = s4(i5);
            if (s4 != null && (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = s4.length()), 0)) < (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                boolean h4 = y3a.h(s4.getText(), x2, g2);
                py9 py9Var10 = this.U3;
                if (h4) {
                    if (py9Var10 != null) {
                        py9Var10.d();
                    }
                    y3a.n(s4.getText(), x2, g2);
                    s4.f();
                    n4(i5);
                    py9 py9Var11 = this.U3;
                    if (py9Var11 != null) {
                        py9Var11.h();
                    }
                    zz9Var.y();
                    x4();
                    return;
                }
                if (py9Var10 != null) {
                    py9Var10.d();
                }
                if (y3a.g(s4.getText(), x2, g2)) {
                    y3a.m(s4.getText(), x2, g2);
                    s4.f();
                    n4(i5);
                    py9 py9Var12 = this.U3;
                    if (py9Var12 != null) {
                        py9Var12.h();
                    }
                    x4();
                }
                s4.Y1 = x2;
                s4.Z1 = g2;
                s3(false);
                O4(s4);
            }
        } else {
            w3a Q4 = Q4();
            if (Q4 == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = Q4.getEditText().length()), 0)) >= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = y3a.h(Q4.getEditText().getText(), x, g);
            py9 py9Var13 = this.U3;
            if (h5) {
                if (py9Var13 != null) {
                    py9Var13.d();
                }
                y3a.n(Q4.getEditText().getText(), x, g);
                Q4.getEditText().f();
                Q4.w();
                py9 py9Var14 = this.U3;
                if (py9Var14 != null) {
                    py9Var14.h();
                }
                zz9Var.y();
                x4();
                return;
            }
            if (py9Var13 != null) {
                py9Var13.d();
            }
            if (y3a.g(Q4.getEditText().getText(), x, g)) {
                y3a.m(Q4.getEditText().getText(), x, g);
                Q4.getEditText().f();
                Q4.w();
                py9 py9Var15 = this.U3;
                if (py9Var15 != null) {
                    py9Var15.h();
                }
                x4();
            }
            px9 editText = Q4.getEditText();
            editText.Y1 = x;
            editText.Z1 = g;
            s3(false);
            O4(Q4.getEditText());
        }
    }

    public final nn0 i5() {
        pz9 pz9Var;
        int i;
        nn0 U2 = U2();
        if (U2 == null && (pz9Var = this.y3) != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0) {
            return I4(i);
        }
        return U2;
    }

    public final void j2(j3a j3aVar) {
        j3a j3aVar2 = this.t4;
        if (j3aVar2 != null && j3aVar2 != j3aVar) {
            LinkedHashSet linkedHashSet = j3aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                j3aVar2.w.invalidate();
                j3aVar2.v();
            }
        }
        this.t4 = j3aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        j3aVar.setCellSelectionListener(this.x4);
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            pz9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void j3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            w3a w3aVar = (w3a) K1;
            w3aVar.A();
            w3aVar.getEditText().setSelection(0);
        } else if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.d.P();
            dx9Var.getEditText().setSelection(0);
        }
    }

    public final void j4() {
        px9 editText;
        Runnable sy9Var;
        int length;
        final int x;
        final int g;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            if (P3()) {
                int i = pz9Var.p0;
                int i2 = pz9Var.q0;
                if (i2 == pz9Var.t0) {
                    editText = Y4(i, i2);
                    sy9Var = new zy9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (C3()) {
                int i3 = pz9Var.p0;
                editText = M2(i3);
                sy9Var = new ry9(this, i3, (byte) 0);
            } else if (A3()) {
                int i4 = pz9Var.p0;
                editText = w2(i4);
                sy9Var = new ry9(this, i4, (byte) 1);
            } else if (K3()) {
                int i5 = pz9Var.p0;
                editText = s4(i5);
                sy9Var = new ry9(this, i5, (byte) 2);
            } else {
                w3a Q4 = Q4();
                if (Q4 != null) {
                    editText = Q4.getEditText();
                    sy9Var = new sy9(Q4, (byte) 0);
                } else {
                    return;
                }
            }
            final px9 px9Var = editText;
            final Runnable runnable = sy9Var;
            if (px9Var != null && (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = px9Var.length()), 0)) <= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                Editable text = px9Var.getText();
                int i6 = nz6.h;
                String str = null;
                if (text != null) {
                    nz6[] nz6VarArr = (nz6[]) text.getSpans(x, g, nz6.class);
                    if (nz6VarArr.length > 0) {
                        str = nz6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = px9Var.getText().subSequence(x, g).toString();
                }
                final float M = cn.M(yxa.S0 + 4);
                int i7 = l8c.A6;
                h8c h8cVar = this.r3;
                final int u0 = l8c.u0(i7, h8cVar);
                qb2.o0(getContext(), str, new kyc() {
                    @Override
                    public final void a(Object obj) {
                        nz6 a;
                        String str2 = (String) obj;
                        b0a b0aVar = b0a.this;
                        b0aVar.getClass();
                        if (TextUtils.isEmpty(str2) || (a = nz6.a(str2, u0, M)) == null) {
                            return;
                        }
                        py9 py9Var = b0aVar.U3;
                        if (py9Var != null) {
                            py9Var.d();
                        }
                        pz9 pz9Var2 = b0aVar.y3;
                        if (pz9Var2 != null) {
                            pz9Var2.e(false);
                        }
                        px9 px9Var2 = px9Var;
                        px9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = px9Var2.getText();
                        int max = Math.max(0, Math.min(x, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(g, text2.length())), spannableString);
                        runnable.run();
                        py9 py9Var2 = b0aVar.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        b0aVar.s3.onContentChanged();
                        int min = Math.min(max + 1, px9Var2.length());
                        px9Var2.P();
                        b0aVar.post(new dz9(px9Var2, min, (byte) 3));
                    }
                }, h8cVar);
            }
        }
    }

    public final void j5(float f, float f2) {
        TL_iv.pageTableCell o;
        j3a j3aVar = this.t4;
        if (this.M3 && j3aVar != null && this.I3 == j3aVar && (o = j3aVar.o((int) ((f - j3aVar.getLeft()) - getLeft()), (int) ((f2 - j3aVar.getTop()) - getTop()))) != null && o != this.P3) {
            this.P3 = o;
            j3aVar.y(this.O3, o);
        }
    }

    public final sz9 k2() {
        int i;
        int i2;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && !K3()) {
            nn0 I4 = I4(pz9Var.p0);
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(I4);
            int indexOf2 = arrayList.indexOf(I4(pz9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    nn0 nn0Var = (nn0) arrayList.get(i3);
                    if (nn0Var.i || B3(nn0Var)) {
                        return null;
                    }
                }
                return new sz9(this, i, i2, pz9Var.r0, pz9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void k4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.k4():void");
    }

    public final void k5() {
        w3a w3aVar;
        nn0 nn0Var;
        t3a t3aVar;
        ep9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof w3a) && (nn0Var = (w3aVar = (w3a) childAt).y) != null && (t3aVar = w3aVar.H) != null) {
                w3aVar.d(nn0Var, t3aVar, w3aVar.I);
            }
        }
        post(new xy9(this, itemAnimator, (byte) 0));
    }

    public final int l2(int i) {
        px9 M2 = M2(i);
        if (M2 != null) {
            return M2.length();
        }
        w3a y2 = y2(i);
        if (y2 != null) {
            return y2.getEditText().length();
        }
        nn0 I4 = I4(i);
        if (I4 == null) {
            return 0;
        }
        return w3a.y(I4.b).length();
    }

    public final boolean l3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.l3(android.view.KeyEvent):boolean");
    }

    public final void l4(int i) {
        View K4 = K4(i);
        if (K4 instanceof ww9) {
            ((ww9) K4).b();
        }
    }

    public final void l5(nn0 nn0Var, String str) {
        nn0 nn0Var2;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    py9 py9Var = this.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    w3a y2 = y2(this.w3.indexOf(nn0Var));
                    if (y2 != null && (nn0Var2 = y2.y) != null) {
                        y2.J(nn0Var2.b, true);
                        y2.L = null;
                        y2.B();
                    }
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.m3(android.view.MotionEvent):boolean");
    }

    public final void m4(int i) {
        nn0 I4 = I4(i);
        px9 M2 = M2(i);
        if (B3(I4) && M2 != null) {
            ((TL_iv.pageBlockDetails) I4.b).title = y3a.f(M2.getText());
        }
    }

    public final TL_iv.PageBlock n2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        nn0 nn0Var;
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
            b0a b0aVar = this;
            ArrayList arrayList2 = b0aVar.w3;
            nn0 nn0Var2 = (nn0) arrayList2.get(i9);
            if (nn0Var2.k.size() > i8 || (i5 = nn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (nn0Var2.d > 0) {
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
            boolean I3 = I3(nn0Var2.b);
            if (!I3) {
                TL_iv.PageBlock pageBlock = nn0Var2.b;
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
                N2(nn0Var2, arrayList3);
            }
            while (i11 < i7) {
                nn0 nn0Var3 = (nn0) arrayList2.get(i11);
                if (nn0Var3.k.size() > i8) {
                    break;
                }
                nn0Var = nn0Var2;
                int i12 = nn0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (I3(nn0Var3.b)) {
                            N2(nn0Var3, arrayList3);
                            i11++;
                            nn0Var2 = nn0Var;
                        }
                    } else {
                        if (nn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        b0a b0aVar2 = b0aVar;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock n2 = b0aVar2.n2(i6, i12, i7, i8, z2, iArr2);
                        if (n2 != null) {
                            arrayList.add(n2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        b0aVar = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        nn0Var2 = nn0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            nn0Var = nn0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!I3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = ds1.o(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = nn0Var.e;
                    tL_pageListOrderedItemText.checked = nn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = nn0Var.e;
                    tL_pageListItemText.checked = nn0Var.f;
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
                        tL_pageListOrderedItemBlocks.num = ds1.o(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = nn0Var.e;
                        tL_pageListOrderedItemBlocks.checked = nn0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = nn0Var.e;
                        tL_pageListItemBlocks.checked = nn0Var.f;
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

    public final boolean n3(defpackage.j3a r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.n3(j3a, int, int):boolean");
    }

    public final void n4(int i) {
        View K4 = K4(i);
        if (K4 instanceof w3a) {
            ((w3a) K4).v();
        }
    }

    public final void n5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.n5(java.lang.CharSequence):void");
    }

    public final boolean o2() {
        px9 editText;
        int length;
        int x;
        int g;
        Editable text;
        p0a[] p0aVarArr;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && pz9Var.p0 == pz9Var.s0) {
            if (P3()) {
                int i = pz9Var.p0;
                int i2 = pz9Var.q0;
                if (i2 == pz9Var.t0) {
                    editText = Y4(i, i2);
                    if (editText != null && (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = editText.length()), 0)) < (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && x < g) {
                            for (p0a p0aVar : (p0a[]) text.getSpans(x, g, p0a.class)) {
                                if (text.getSpanStart(p0aVar) >= g || text.getSpanEnd(p0aVar) <= x) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(pz9Var.p0);
                } else if (A3()) {
                    editText = w2(pz9Var.p0);
                } else if (K3()) {
                    editText = s4(pz9Var.p0);
                } else {
                    w3a Q4 = Q4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.o3():boolean");
    }

    public final void o4(int i, int i2) {
        m3a m;
        View K4 = K4(i);
        if (K4 instanceof j3a) {
            j3a j3aVar = (j3a) K4;
            if (i2 == 0) {
                j3aVar.w();
                return;
            }
            TL_iv.pageTableCell h = j3aVar.h(i2);
            if (h != null && (m = j3aVar.getGrid().m(h)) != null) {
                l3c.d(h, m.a.getText());
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        View I;
        int i5 = i4 - i2;
        int i6 = this.V3;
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
                int M = (cn.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new ry9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        int[] N4 = N4();
        if (N4 == null) {
            return q2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (q2((nn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean q2(nn0 nn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nn0Var != null && (indexOf = (arrayList = this.w3).indexOf(nn0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            nn0 nn0Var2 = (nn0) arrayList.get(indexOf);
            if (nn0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = nn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !r2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((nn0) arrayList.get(indexOf - 1)).c < nn0Var2.c) {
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
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (ae7 ae7Var : V3((nn0) arrayList.get(i))) {
                if (ae7Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void q4(px9 px9Var) {
        if (px9Var == null) {
            return;
        }
        px9Var.g2 = this.u3;
        px9Var.setInlineButtonContext(this.q3);
        px9Var.setInlineButtonClickListener(new bz9(this));
    }

    public final boolean r2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size() && I3(((nn0) arrayList.get(i)).b) && ((nn0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                w3aVar.f.m();
                w3aVar.h.m();
            } else if (childAt instanceof j3a) {
                j3a j3aVar = (j3a) childAt;
                l3a l3aVar = j3aVar.w;
                j3aVar.r.m();
                for (int i2 = 0; i2 < l3aVar.getChildCount(); i2++) {
                    View childAt2 = l3aVar.getChildAt(i2);
                    if (childAt2 instanceof m3a) {
                        ((m3a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).getEditText().m();
            }
        }
    }

    public final int r4(int i) {
        Layout layout;
        View K4 = K4(i);
        if (!(K4 instanceof w3a) || (layout = ((w3a) K4).getEditText().getLayout()) == null) {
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
            if (t2((nn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void s3(boolean z) {
        pz9 pz9Var = this.y3;
        if (pz9Var != null) {
            if (z) {
                pz9Var.e(false);
            } else {
                cn.r(pz9Var.m0);
                pz9Var.t();
            }
        }
        if (z) {
            Z2();
        } else {
            r3();
        }
    }

    public final px9 s4(int i) {
        View K4 = K4(i);
        if (K4 instanceof w3a) {
            return ((w3a) K4).getAuthorEditText();
        }
        return null;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.u3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.c4 = z;
    }

    public void setFileRefParentObject(fi7 fi7Var) {
        this.t3 = fi7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        a3(arrayList, g1a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((nn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2(nn0 nn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nn0Var == null || (indexOf = (arrayList = this.w3).indexOf(nn0Var)) < 0 || nn0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((nn0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean t3(int i) {
        if (((nn0) this.w3.get(i)).c + 1 <= pq7.v1(this.q3).r4.p0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean u2() {
        py9 py9Var = this.U3;
        if (py9Var != null) {
            if (py9Var.e || !py9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean u3(int i, boolean z, boolean z2) {
        boolean z3;
        nn0 nn0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nn0 nn0Var2 = (nn0) arrayList.get(i);
                if (z) {
                    if (nn0Var2.c > 0) {
                        x2(i);
                        return true;
                    }
                } else if (nn0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = nn0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || r2(i)) && t3(i)) {
                        if (i > 0) {
                            nn0Var = (nn0) arrayList.get(i - 1);
                        } else {
                            nn0Var = null;
                        }
                        if (z3) {
                            nn0Var2.c = 1;
                            if (nn0Var != null && nn0Var.d > 0) {
                                i3 = 1;
                            }
                            nn0Var2.d = i3;
                            return true;
                        }
                        nn0Var2.c = nn0Var.c;
                        if (nn0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        nn0Var2.d = i2;
                        nn0Var2.e = false;
                        nn0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((nn0) arrayList.get(i - 1)).c >= nn0Var2.c)) && t3(i)) {
                    nn0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void v2(nn0 nn0Var, ae7 ae7Var) {
        zz9 zz9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (ae7Var == null) {
            for (ae7 ae7Var2 : V3(nn0Var)) {
                e1a e1aVar = (e1a) identityHashMap2.remove(ae7Var2);
                if (e1aVar != null) {
                    e1aVar.b();
                }
                a1a a1aVar = (a1a) identityHashMap.remove(ae7Var2);
                if (a1aVar != null) {
                    a1aVar.a();
                }
            }
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(nn0Var);
            if (indexOf >= 0) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                arrayList.remove(indexOf);
                this.j3.O(true);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
            }
            zz9Var.onContentChanged();
            return;
        }
        e1a e1aVar2 = (e1a) identityHashMap2.remove(ae7Var);
        if (e1aVar2 != null) {
            e1aVar2.b();
        }
        a1a a1aVar2 = (a1a) identityHashMap.remove(ae7Var);
        if (a1aVar2 != null) {
            a1aVar2.a();
        }
        py9 py9Var3 = this.U3;
        if (py9Var3 != null) {
            py9Var3.d();
        }
        z4(nn0Var, ae7Var);
        py9 py9Var4 = this.U3;
        if (py9Var4 != null) {
            py9Var4.h();
        }
        zz9Var.onContentChanged();
    }

    public final void v3(boolean z) {
        nn0 H2;
        int[] N4 = N4();
        if (N4 != null) {
            int i = N4[0];
            int i2 = N4[1];
            if (i == i2) {
                H2 = (nn0) this.w3.get(i);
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
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size()) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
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
                    nn0 nn0Var = (nn0) arrayList.get(i);
                    if (nn0Var.c >= 1 && (i == 0 || ((nn0) arrayList.get(i - 1)).c < nn0Var.c)) {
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
                    if (findFocus() instanceof px9) {
                        b2();
                    } else {
                        this.j3.O(false);
                    }
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final px9 w2(int i) {
        View K4 = K4(i);
        if (K4 instanceof ww9) {
            return ((ww9) K4).getCaptionEditText();
        }
        return null;
    }

    public final void w3(nn0 nn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = nn0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.x3.containsKey(l))) {
                nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                nn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    nn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = a3a.b;
                htc M = htc.M(a3a.class);
                M.H = nn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(nn0Var2);
            }
        }
    }

    public final void w4(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof y0a) {
            y0a y0aVar = (y0a) K1;
            ArrayList arrayList = y0aVar.H;
            if (y0aVar.a != null) {
                y0aVar.p();
                if (y0aVar.d0 >= arrayList.size()) {
                    y0aVar.d0 = Math.max(0, arrayList.size() - 1);
                }
                y0aVar.q(false);
                y0aVar.requestLayout();
                y0aVar.invalidate();
            }
        }
    }

    public final void x2(int i) {
        nn0 nn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        nn0 nn0Var2 = (nn0) arrayList.get(i);
        int i3 = nn0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            nn0Var2.c = i4;
            if (i4 == 0) {
                nn0Var2.d = 0;
                nn0Var2.e = false;
                nn0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (nn0Var = (nn0) arrayList.get(i)).c) > i3) {
                    nn0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void x3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.x3():void");
    }

    public final void x4() {
        post(new ib2(this, (byte) 3));
    }

    public final w3a y2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (!(m instanceof w3a)) {
            return null;
        }
        return (w3a) m;
    }

    public final void y3(defpackage.nn0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.y3(nn0):void");
    }

    public final void y4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            nn0 nn0Var = (nn0) arrayList.get(max);
            if (nn0Var.c > 0) {
                View K1 = K1(nn0Var);
                if (K1 instanceof w3a) {
                    ((w3a) K1).F();
                }
            }
        }
    }

    public final void z2() {
        K2();
        this.v3 = null;
        this.m4 = null;
        this.n4 = null;
        this.U3 = new py9(this.z4);
        J4();
        this.U3.j();
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.Y();
        }
    }

    public final void z4(nn0 nn0Var, ae7 ae7Var) {
        int i;
        if (nn0Var == null) {
            return;
        }
        if (F3(nn0Var.b)) {
            ArrayList k3 = k3(nn0Var.b);
            ArrayList arrayList = nn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(ae7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                nn0Var.h.remove(i);
                if (k3 != null && i < k3.size()) {
                    k3.remove(i);
                }
            }
            if (nn0Var.h.isEmpty()) {
                A4(nn0Var);
                return;
            }
            int size = nn0Var.h.size();
            suc sucVar = this.j3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = nn0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) k3.get(0);
                nn0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                nn0Var.g = (ae7) nn0Var.h.get(0);
                nn0Var.h = null;
                sucVar.O(true);
                w4(nn0Var);
                return;
            }
            sucVar.O(true);
            w4(nn0Var);
            return;
        }
        A4(nn0Var);
    }
}
