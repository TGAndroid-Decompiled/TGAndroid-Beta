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
public final class in9 extends vec {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public o82 G3;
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
    public vl9 R3;
    public int S3;
    public xk9 T3;
    public final q82 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public xk0 a4;
    public boolean b4;
    public final an9 c4;
    public final gm9 d4;
    public final bn9 e4;
    public final cn9 f4;
    public final dn9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public xk0 j4;
    public xk0 k4;
    public final en9 l4;
    public final om9 m4;
    public final int n3;
    public final pm9 n4;
    public final atb o3;
    public final qm9 o4;
    public final gn9 p3;
    public final rm9 p4;
    public z77 q3;
    public rq9 q4;
    public boolean r3;
    public hx5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final hm9 u4;
    public final wm9 v3;
    public final sm9 v4;
    public final rrb w3;
    public final ru8 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public uf9 y4;
    public int z3;
    public int z4;

    public in9(Context context, int i, atb atbVar, gn9 gn9Var) {
        super(context, i, 0, false, new cn8(r2, (byte) 13), new tj9(r2, (byte) 3), null, atbVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new q82(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new an9(this);
        this.d4 = new gm9(this);
        this.e4 = new bn9(this);
        this.f4 = new cn9(this);
        this.g4 = new dn9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new en9(this);
        this.m4 = new om9(this);
        this.n4 = new pm9(this);
        this.o4 = new qm9(this);
        this.p4 = new rm9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new hm9(this);
        this.v4 = new sm9(this);
        ru8 ru8Var = new ru8(this, (byte) 7);
        this.w4 = ru8Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        in9[] in9VarArr = {this};
        this.n3 = i;
        this.o3 = atbVar;
        this.p3 = gn9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        K1(new cn8(this, (byte) 14), false);
        setReorderLongPressEnabled(false);
        F1(true);
        wm9 wm9Var = new wm9(this, gn9Var);
        this.v3 = wm9Var;
        wm9Var.Q(this);
        wm9Var.z0 = this.f3;
        rrb m = wm9Var.m(context);
        this.w3 = m;
        gl.C2(m);
        wm9Var.D = new ym9(this, gn9Var);
        j(new pj1(this, gn9Var, (byte) 11));
        this.R3 = new vl9(ru8Var);
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !er9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if (!G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !D3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean H3(xk0 xk0Var) {
        if (xk0Var != null && !xk0Var.i && !z3(xk0Var) && (xk0Var.b instanceof TL_iv.pageBlockParagraph) && xk0Var.c == 0 && xk0Var.d == 0 && !xk0Var.e && xk0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void L2(xk0 xk0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            t37 t37Var = xk0Var.g;
            if (t37Var != null && t37Var.b()) {
                TL_iv.PageBlock pageBlock2 = xk0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        xk0Var.b.caption.text = new TL_iv.textEmpty();
                        xk0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(xk0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            t37 t37Var2 = xk0Var.g;
            if (t37Var2 != null && t37Var2.b()) {
                TL_iv.PageBlock pageBlock3 = xk0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        xk0Var.b.caption.text = new TL_iv.textEmpty();
                        xk0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(xk0Var.b);
                }
            }
        } else {
            boolean D3 = D3(pageBlock);
            TL_iv.PageBlock pageBlock4 = xk0Var.b;
            if (D3) {
                ArrayList i3 = i3(pageBlock4);
                List T3 = T3(xk0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i4 = 0; i3 != null && i4 < i3.size() && i4 < T3.size(); i4++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) i3.get(i4);
                    if (((t37) T3.get(i4)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            dk9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (xk0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = xk0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = xk0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    dk9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                t37 t37Var3 = xk0Var.g;
                if (t37Var3 != null && t37Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = xk0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            xk0Var.b.caption.text = new TL_iv.textEmpty();
                            xk0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(xk0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                t37 t37Var4 = xk0Var.g;
                if (t37Var4 != null && (document = t37Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (t37Var4 != null && t37Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = xk0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        dk9.d(pageBlock7);
                        arrayList.add(xk0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i5 = zn9.N;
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
                    arrayList.add(xk0Var.b);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                if (pageblocktable.rows != null) {
                    for (int i6 = 0; i6 < pageblocktable.rows.size(); i6++) {
                        TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i6);
                        if (pagetablerow.cells != null) {
                            for (int i7 = 0; i7 < pagetablerow.cells.size(); i7++) {
                                TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i7);
                                if (pagetablecell.text == null) {
                                    eob.c(pagetablecell, "");
                                } else {
                                    pagetablecell.flags |= 128;
                                }
                                int i8 = pagetablecell.colspan;
                                int i9 = pagetablecell.flags;
                                if (i8 > 1) {
                                    i = i9 | 2;
                                } else {
                                    i = i9 & (-3);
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
                if (X4(pageblocktable)) {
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

    public static boolean M2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void N2(TL_iv.PageBlock pageBlock) {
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

    public static void P2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            U1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            xk0 xk0Var = new xk0(pageBlock, i, i2);
                            xk0Var.e = z2;
                            xk0Var.f = z3;
                            arrayList.add(xk0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new xk0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        U1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    Q2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            U1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock P3(xk0 xk0Var, t37 t37Var) {
        int i;
        boolean D3 = D3(xk0Var.b);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (D3) {
            ArrayList i3 = i3(pageBlock);
            ArrayList arrayList = xk0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(t37Var);
            } else {
                i = -1;
            }
            if (i >= 0 && i3 != null && i < i3.size()) {
                return (TL_iv.PageBlock) i3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void Q2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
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
                    U1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    P2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
                U1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                P2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void Q3(defpackage.in9[] r20, java.util.ArrayList r21, defpackage.qec r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.Q3(in9[], java.util.ArrayList, qec):void");
    }

    public static List T3(xk0 xk0Var) {
        if (xk0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (D3(xk0Var.b)) {
            ArrayList arrayList = xk0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        t37 t37Var = xk0Var.g;
        if (t37Var != null) {
            return Collections.singletonList(t37Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void U1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        xk0 xk0Var = new xk0(pageblockparagraph, i, i2);
        xk0Var.e = z;
        xk0Var.f = z2;
        arrayList.add(xk0Var);
    }

    public static xk9 U3(View view) {
        if (view instanceof er9) {
            return ((er9) view).getEditText();
        }
        if (view instanceof ek9) {
            return ((ek9) view).getCaptionEditText();
        }
        if (view instanceof lk9) {
            return ((lk9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock V3(TL_iv.PageBlock pageBlock) {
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

    public static rq9 W2(xk9 xk9Var) {
        for (ViewParent parent = xk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof rq9) {
                return (rq9) parent;
            }
        }
        return null;
    }

    public static t37 W3(rr6 rr6Var, String str) {
        boolean z;
        int i;
        t37 t37Var = new t37();
        t37Var.b = rr6Var.b;
        t37Var.e = str;
        t37Var.j = rr6Var.F;
        t37Var.k = rr6Var.G;
        String str2 = rr6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = rr6Var.J;
        }
        t37Var.l = i;
        if (!z) {
            i2 = rr6Var.K;
        }
        t37Var.m = i2;
        t37Var.a = (byte) 1;
        t37Var.f = 0.0f;
        return t37Var;
    }

    public static boolean X4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(gr9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!eob.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void Y2(ArrayList arrayList, ArrayList arrayList2, Map map) {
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
                        arrayList.add(new xk0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        Y2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        xk0 xk0Var = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                        xk0Var.i = true;
                        arrayList.add(xk0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = hk9.a();
                        Y2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((xk0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new xk0(pageBlock, 0, 0));
                    }
                } else {
                    Q2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout Y4(rq9 rq9Var, boolean z) {
        int i;
        uq9 m;
        eob model = rq9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : rq9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (eob.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = rq9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return rq9Var;
    }

    public static ArrayList Z2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        Y2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList i3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] k5(rq9 rq9Var) {
        int i;
        int i2;
        eob eobVar = rq9Var.G;
        if (eobVar != null) {
            i = eobVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            xk9 n = rq9Var.n(i);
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

    public static boolean n3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !F3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean n4(xk9 xk9Var, float f, float f2) {
        int[] iArr;
        if (xk9Var != null && xk9Var.getVisibility() == 0) {
            xk9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= xk9Var.getWidth() && f4 <= xk9Var.getHeight()) {
                int offsetForPosition = xk9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                xk9Var.P();
                xk9Var.setSelection(Math.max(0, Math.min(offsetForPosition, xk9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int r4(int i, xk0 xk0Var, boolean z) {
        int i2;
        if (xk0Var == null) {
            return gl.M(2.0f);
        }
        if (z) {
            i2 = xk0Var.l;
        } else {
            i2 = xk0Var.m;
        }
        int size = xk0Var.k.size() - i2;
        return nm9.y(16.0f, Math.max(0, i - size), gl.M(2.0f));
    }

    public static int s4(xk0 xk0Var, xk0 xk0Var2) {
        ArrayList arrayList = xk0Var.k;
        int i = 0;
        if (xk0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = xk0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                ((er9) childAt).setLocked(z);
            } else if (childAt instanceof rq9) {
                ((rq9) childAt).setLocked(z);
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).setLocked(z);
            } else if (childAt instanceof pk9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean x3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int y2(int i) {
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

    public static boolean z3(xk0 xk0Var) {
        if (xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public final ArrayList A2() {
        TLRPC.Document document;
        t37 t37Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                xk0 xk0Var = (xk0) arrayList2.get(i);
                if ((xk0Var.b instanceof TL_iv.pageBlockDocument) && (t37Var = xk0Var.g) != null && t37Var.b() && (document2 = xk0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) xk0Var.b).document_id = document2.id;
                }
                for (t37 t37Var2 : T3(xk0Var)) {
                    if (t37Var2.b() && (document = t37Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(t37Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean A3() {
        int i;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0 && z3(G4(i))) {
            return true;
        }
        return false;
    }

    public final void A4(String str) {
        wm9 wm9Var = this.v3;
        Y1(wm9Var.p0, wm9Var.r0, wm9Var.s0, wm9Var.u0, str.split("\n", -1));
    }

    public final ArrayList B2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                if (t37Var.b() && (document = t37Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(t37Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final t37 B4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document U2 = U2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (U2 != null) {
                t37 t37Var = new t37();
                t37Var.c = true;
                t37Var.a = (byte) 2;
                t37Var.h = U2;
                t37Var.i = U2;
                return t37Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document U22 = U2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (U22 != null) {
                t37 t37Var2 = new t37();
                t37Var2.d = true;
                t37Var2.a = (byte) 2;
                t37Var2.h = U22;
                return t37Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document U23 = U2(pageblockvideo.video_id);
                if (U23 != null) {
                    t37 t37Var3 = new t37();
                    t37Var3.b = true;
                    t37Var3.a = (byte) 2;
                    t37Var3.h = U23;
                    t37Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < U23.attributes.size(); i++) {
                        if (U23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) U23.attributes.get(i);
                            t37Var3.j = tL_documentAttributeVideo.w;
                            t37Var3.k = tL_documentAttributeVideo.h;
                            return t37Var3;
                        }
                    }
                    return t37Var3;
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
                            for (t37 t37Var4 : T3((xk0) this.t3.get(i3))) {
                                if (t37Var4 != null && (photo = t37Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = go9.a;
                            synchronized (go9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) go9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    t37 t37Var5 = new t37();
                    t37Var5.a = (byte) 2;
                    t37Var5.g = photo;
                    t37Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
                    if (x != null) {
                        t37Var5.j = x.w;
                        t37Var5.k = x.h;
                    }
                    return t37Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                if (t37Var.b() && (photo = t37Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t37Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void C4(xk0 xk0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 != null && xk0Var != null && (pageBlock = xk0Var.b) != null) {
            boolean D3 = D3(pageBlock);
            TL_iv.PageBlock pageBlock2 = xk0Var.b;
            if (D3) {
                ArrayList i3 = i3(pageBlock2);
                xk0Var.h = new ArrayList();
                if (i3 != null) {
                    for (int i = 0; i < i3.size(); i++) {
                        t37 B4 = B4((TL_iv.PageBlock) i3.get(i));
                        ArrayList arrayList = xk0Var.h;
                        if (B4 == null) {
                            B4 = new t37();
                        }
                        arrayList.add(B4);
                    }
                    return;
                }
                return;
            }
            t37 B42 = B4(pageBlock2);
            if (B42 != null) {
                xk0Var.g = B42;
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                    if (t37Var.b() && (photo = t37Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(t37Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList D4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xk0 xk0Var = (xk0) obj;
            boolean D3 = D3(xk0Var.b);
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (D3) {
                ArrayList i3 = i3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (i3 != null) {
                    int size2 = i3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = i3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        t37 B4 = B4(pageBlock2);
                        if (B4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(B4);
                        }
                    }
                    i3.clear();
                    i3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    xk0Var.h = arrayList4;
                    arrayList2.add(xk0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(xk0Var);
            } else {
                t37 B42 = B4(pageBlock);
                if (B42 != null) {
                    xk0Var.g = B42;
                    arrayList2.add(xk0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void E2() {
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = oo9.g(arrayList);
        I2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        Y2(arrayList, oo9.b(g), hashMap);
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.onContentChanged();
            gn9Var.E();
        }
    }

    public final void E4(int i, int i2, int i3) {
        xk9 editText;
        if (i >= 0) {
            View m = this.f3.m(i);
            if (m instanceof er9) {
                er9 er9Var = (er9) m;
                if (i2 == 1 && er9Var.l()) {
                    editText = er9Var.getAuthorEditText();
                } else {
                    editText = er9Var.getEditText();
                }
                editText.P();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof rq9) {
                rq9 rq9Var = (rq9) m;
                xk9 n = rq9Var.n(i2);
                if (n == null) {
                    n = rq9Var.n(0);
                }
                if (n != null) {
                    n.P();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof ek9) {
                xk9 captionEditText = ((ek9) m).getCaptionEditText();
                captionEditText.P();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final xk0 F2() {
        int i;
        xk0 G4;
        xk0 S2 = S2();
        if (S2 != null) {
            return S2;
        }
        wm9 wm9Var = this.v3;
        if (wm9Var != null && (i = wm9Var.p0) >= 0 && (G4 = G4(i)) != null) {
            return G4;
        }
        return null;
    }

    public final void F4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof uj9) {
                uj9 uj9Var = (uj9) childAt;
                uj9Var.b.a(uj9Var.a, new tj9(uj9Var, (byte) 0));
            }
        }
        invalidate();
    }

    public final void G2() {
        ArrayList arrayList;
        wm9 wm9Var = this.v3;
        int i = wm9Var.p0;
        int i2 = wm9Var.r0;
        int i3 = wm9Var.s0;
        if (!Y1(i, i2, i3, wm9Var.u0, new String[]{""})) {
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
                xk0 xk0Var = (xk0) arrayList3.get(max);
                if (xk0Var.t == 0 && arrayList.indexOf(xk0Var) >= 0) {
                    arrayList2.add(xk0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.u3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((xk0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                z2();
                Y3();
                z4();
                wm9Var.e(false);
                this.g3.O(false);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                post(new cm9(this, (xk0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final xk0 G4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                return (xk0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean H2() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            wm9Var.e(false);
            return true;
        } else if (this.q4 == null) {
            return false;
        } else {
            O2();
            return true;
        }
    }

    public final void H4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new xk0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void I2() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null) {
            wm9Var.e(true);
        }
        O2();
        p3();
        IdentityHashMap identityHashMap = this.h4;
        for (mo9 mo9Var : identityHashMap.values()) {
            mo9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        for (ho9 ho9Var : identityHashMap2.values()) {
            ho9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean I3() {
        int i;
        xk0 G4;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0 && i >= 0 && i < this.x4.size() && wm9Var.q0 == 1 && wm9Var.t0 == 1 && (G4 = G4(i)) != null && er9.n(G4.b)) {
            return true;
        }
        return false;
    }

    public final View I4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override
    public final boolean J1() {
        return this.b4;
    }

    public final int J2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (z3((xk0) arrayList.get(i3))) {
                i2++;
            } else if (((xk0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean J3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    xk0 xk0Var = (xk0) arrayList.get(i);
                    if (!xk0Var.i && !z3(xk0Var)) {
                        if (!xk0Var.k.isEmpty() || er9.n(xk0Var.b)) {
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

    public final int[] J4() {
        int i;
        ArrayList arrayList = this.t3;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            int indexOf = arrayList.indexOf(G4(wm9Var.p0));
            int indexOf2 = arrayList.indexOf(G4(wm9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        xk0 S2 = S2();
        if (S2 != null) {
            i = arrayList.indexOf(S2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final xk9 K2(int i) {
        if (!z3(G4(i))) {
            return null;
        }
        View I4 = I4(i);
        if (!(I4 instanceof lk9)) {
            return null;
        }
        return ((lk9) I4).getEditText();
    }

    public final boolean K3() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            int i = wm9Var.p0;
            int i2 = wm9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    xk0 G4 = G4(i);
                    if (G4 != null) {
                        if (E3(G4.b)) {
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

    public final boolean K4() {
        int i;
        int i2;
        int i3;
        int i4;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            if (N3()) {
                int i5 = wm9Var.p0;
                int i6 = wm9Var.q0;
                int i7 = wm9Var.t0;
                int i8 = wm9Var.r0;
                int i9 = wm9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    xk9 W4 = W4(i5, i10);
                    if (W4 != null) {
                        int length = W4.length();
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
            } else if (A3()) {
                xk9 K2 = K2(wm9Var.p0);
                if (K2 != null && Math.max(0, Math.min(Math.min(wm9Var.r0, wm9Var.u0), K2.length())) < Math.max(0, Math.min(Math.max(wm9Var.r0, wm9Var.u0), K2.length()))) {
                    return true;
                }
            } else if (y3()) {
                xk9 u2 = u2(wm9Var.p0);
                if (u2 != null) {
                    int i11 = wm9Var.r0;
                    int i12 = wm9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), u2.length())) < Math.max(0, Math.min(Math.max(i11, i12), u2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean I3 = I3();
                int i13 = wm9Var.p0;
                if (I3) {
                    xk9 q4 = q4(i13);
                    if (q4 != null) {
                        int i14 = wm9Var.r0;
                        int i15 = wm9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), q4.length())) < Math.max(0, Math.min(Math.max(i14, i15), q4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = wm9Var.s0;
                    int i17 = wm9Var.r0;
                    int i18 = wm9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.x4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            xk0 G4 = G4(i19);
                            if (G4 != null) {
                                if (G4.t == 0) {
                                    TL_iv.PageBlock pageBlock = G4.b;
                                    if (!C3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int j2 = j2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = j2;
                                }
                                if (Math.max(0, Math.min(i, j2)) < Math.max(0, Math.min(i2, j2))) {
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
    public final void L1() {
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.j();
        }
    }

    public final boolean L3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.L3(int, int, int, int, int):boolean");
    }

    public final int[] L4() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null) {
            int i = wm9Var.p0;
            int i2 = wm9Var.s0;
            if (i >= 0 && i2 >= 0) {
                xk0 G4 = G4(i);
                xk0 G42 = G4(i2);
                if (G4 != null && G42 != null) {
                    ArrayList arrayList = this.t3;
                    int indexOf = arrayList.indexOf(G4);
                    int indexOf2 = arrayList.indexOf(G42);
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
    public final void M1() {
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.w();
        }
        F4();
    }

    public final boolean M3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            xk9 W4 = W4(i2, i9);
            if (W4 != null) {
                int length = W4.length();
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
                } else if ((W4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void M4(xk9 xk9Var) {
        xk9Var.d2 = this.r3;
        xk9Var.D(new o82(this, (byte) 4));
    }

    @Override
    public final void N1(zc9 zc9Var) {
        gn9 gn9Var = this.p3;
        if (gn9Var != null && zc9Var != null) {
            View view = zc9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.b4 = gn9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean N3() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            int i = wm9Var.p0;
            int i2 = wm9Var.s0;
            xk0 G4 = G4(i);
            if (i == i2 && G4 != null && (G4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void N4(defpackage.rq9 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.N4(rq9):void");
    }

    @Override
    public final void O1(zc9 zc9Var) {
        xk0 xk0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (xk0Var != null) {
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            y4(xk0Var);
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            gn9 gn9Var = this.p3;
            if (gn9Var != null) {
                gn9Var.onContentChanged();
            }
        } else if (zc9Var != null) {
            View view = zc9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void O2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        hx5 hx5Var = this.r4;
        if (hx5Var != null) {
            this.r4 = null;
            hx5Var.v();
        }
        rq9 rq9Var = this.q4;
        if (rq9Var != null) {
            LinkedHashSet linkedHashSet = rq9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rq9Var.w.invalidate();
                rq9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean O3() {
        fr frVar = fg7.s1(this.n3).l4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += T3((xk0) arrayList.get(i)).size();
            i++;
        }
        ArrayList b3 = b3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = b3.size() + obj.b;
        for (int i3 = 0; i3 < b3.size(); i3++) {
            wl9.b((TL_iv.PageBlock) b3.get(i3), 1, obj);
        }
        if (obj.a > frVar.g0.f() || obj.b > frVar.h0.f() || obj.c > frVar.i0.f() || obj.d > frVar.j0.f() || obj.e > frVar.k0.f()) {
            return false;
        }
        return true;
    }

    public final er9 O4() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            int i = wm9Var.p0;
            int i2 = wm9Var.s0;
            xk0 G4 = G4(i);
            if (i == i2 && G4 != null && C3(G4.b)) {
                return w2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void P1(zc9 zc9Var) {
        int b;
        hdc G;
        xk0 xk0Var = null;
        if (zc9Var != null && (b = zc9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof xk0) {
                xk0Var = (xk0) obj;
            }
        }
        this.a4 = xk0Var;
        this.b4 = false;
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.f();
        }
    }

    public final Editable P4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (z3(G4(i))) {
                xk9 K2 = K2(i);
                if (K2 != null) {
                    return K2.getText();
                }
                return null;
            } else if (I3()) {
                xk9 q4 = q4(i);
                if (q4 != null) {
                    return q4.getText();
                }
                return null;
            } else {
                xk0 G4 = G4(i);
                if (G4 != null && C3(G4.b)) {
                    int j2 = j2(i);
                    if (nm9.w(i2, i4, j2, 0) < nm9.g(i2, i4, j2, 0)) {
                        er9 w2 = w2(i);
                        if (w2 != null) {
                            return w2.getEditText().getText();
                        }
                        return er9.z(G4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock Q4(defpackage.xk0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.Q4(xk0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final xk9 R2() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return (xk9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                return ((er9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] R3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 < size) {
                int length = er9.y(((xk0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, er9.y(((xk0) this.V3.get(size2)).b).length()};
            }
        }
    }

    public final boolean R4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.R4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean S1(xk0 xk0Var, xk0 xk0Var2, int i) {
        float f;
        if (C3(xk0Var.b)) {
            TL_iv.PageBlock pageBlock = xk0Var2.b;
            ArrayList arrayList = xk0Var2.k;
            if (C3(pageBlock)) {
                View I1 = I1(xk0Var2);
                if (I1 instanceof er9) {
                    xk9 editText = ((er9) I1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = er9.z(xk0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (E3(xk0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = yw3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        er9.b(xk0Var.b, editText.getText());
                        xk0Var2.b = xk0Var.b;
                        xk0Var2.c = xk0Var.c;
                        xk0Var2.d = xk0Var.d;
                        xk0Var2.e = xk0Var.e;
                        xk0Var2.f = xk0Var.f;
                        arrayList.clear();
                        arrayList.addAll(xk0Var.k);
                        this.t3.remove(i - 1);
                        z2();
                        z4();
                        i5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final xk0 S2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                if (er9Var.getEditText().isFocused() || (er9Var.l() && er9Var.h.isFocused())) {
                    return er9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int S3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 < arrayList.size()) {
                xk0 xk0Var = (xk0) arrayList.get(i3);
                if (z3(xk0Var)) {
                    i2++;
                } else if (xk0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void S4(View view) {
        zc9 U;
        int b;
        if (view != null && this.h3 != null && this.k3 && (U = U(view)) != null && (b = U.b()) >= 0 && this.g3.H(b) >= 0) {
            this.I3 = true;
            wm9 wm9Var = this.v3;
            if (wm9Var.w()) {
                wm9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.h3.s(U);
        }
    }

    public final void T1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.T1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final rq9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return W2((xk9) findFocus);
        }
        return null;
    }

    public final void T4(xk0 xk0Var, t37 t37Var, rr6 rr6Var) {
        float f;
        mo9 mo9Var = (mo9) this.h4.remove(t37Var);
        if (mo9Var != null) {
            mo9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        ho9 ho9Var = (ho9) identityHashMap.remove(t37Var);
        if (ho9Var != null) {
            ho9Var.a();
        }
        t37Var.a = (byte) 1;
        t37Var.f = 0.0f;
        ho9 ho9Var2 = new ho9(this.n3, rr6Var, new un3((ViewGroup) this, (Object) t37Var, (Object) xk0Var, (byte) 29));
        identityHashMap.put(t37Var, ho9Var2);
        if (!ho9Var2.f && !ho9Var2.h && !ho9Var2.n) {
            ho9Var2.f = true;
            int i = rr6Var.F;
            int i2 = rr6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(rr6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            vjc vjcVar = null;
            r8 = null;
            ArrayList arrayList = null;
            vjcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = rr6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                vjc vjcVar2 = new vjc();
                vjcVar2.a = 0L;
                vjcVar2.d = 0.0f;
                long j = 3000;
                vjcVar2.b = Math.min(3000L, rr6Var.t);
                while (true) {
                    long j2 = vjcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            vjcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        vjcVar2.b = 3000L;
                        break;
                    }
                }
                vjcVar2.e = (float) j;
                vjcVar2.f = 1;
                vjcVar2.g = 0;
                vjcVar2.o = rr6Var.I;
                vjcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                vjcVar2.r = j;
                vjcVar2.n = 30;
                vjcVar2.v = j;
                vjcVar2.A = rr6Var.o;
                String str = rr6Var.k;
                if (str != null) {
                    vjcVar2.B = str;
                    ArrayList arrayList2 = rr6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = rr6Var.q;
                    }
                    vjcVar2.G = arrayList;
                } else {
                    vjcVar2.B = rr6Var.j;
                    vjcVar2.G = rr6Var.p;
                }
                vjcVar2.I = true;
                jr6 jr6Var = rr6Var.A;
                if (jr6Var != null) {
                    int i5 = jr6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * jr6Var.e);
                    i2 = (int) (i2 * jr6Var.f);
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
                vjcVar2.k = i7;
                vjcVar2.h = i7;
                vjcVar2.l = i8;
                vjcVar2.i = i8;
                vjcVar2.m = -1;
                vjcVar2.t = true;
                vjcVar2.c = 0L;
                vjcVar = vjcVar2;
            }
            ho9Var2.d = vjcVar;
            if (vjcVar != null && vjcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(ud4.A(4), "rich_anim_" + wja.p() + ".mp4").getAbsolutePath();
                ho9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                z77 z77Var = new z77(ho9Var2.a, tL_message, null, false, false);
                ho9Var2.c = z77Var;
                z77Var.r0 = ho9Var2.d;
                or7 f4 = or7.f(ho9Var2.a);
                f4.a(ho9Var2, or7.a2);
                f4.a(ho9Var2, or7.b2);
                f4.a(ho9Var2, or7.c2);
                MediaController.z().j0(ho9Var2.c, false, false, false);
                return;
            }
            ho9Var2.b();
        }
    }

    public final TLRPC.Document U2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.t3.size(); i3++) {
            for (t37 t37Var : T3((xk0) this.t3.get(i3))) {
                if (t37Var != null && (document = t37Var.h) != null && document.id == j) {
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
        HashMap hashMap = go9.a;
        synchronized (go9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) go9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void U4(xk0 xk0Var, t37 t37Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        mo9 mo9Var = (mo9) identityHashMap.remove(t37Var);
        if (mo9Var != null) {
            mo9Var.b();
        }
        mo9 mo9Var2 = new mo9(this.n3, str, z, i, i2, i3, new vm9(this, t37Var, xk0Var));
        identityHashMap.put(t37Var, mo9Var2);
        mo9Var2.d();
    }

    public final void V1(xk0 xk0Var, rr6 rr6Var) {
        TL_iv.PageBlock pageblockvideo;
        in9 in9Var;
        if (xk0Var != null && F3(xk0Var.b)) {
            String str = rr6Var.h;
            if (str == null) {
                str = rr6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                t37 W3 = W3(rr6Var, str2);
                boolean c = ho9.c(rr6Var);
                if (!rr6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (D3(xk0Var.b)) {
                    i3(xk0Var.b).add(pageblockvideo);
                    ArrayList arrayList = xk0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        xk0Var.h = arrayList;
                    }
                    arrayList.add(W3);
                } else {
                    t37 t37Var = xk0Var.g;
                    if (t37Var != null && t37Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = xk0Var.b.caption;
                        dk9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(xk0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        xk0Var.h = arrayList3;
                        arrayList3.add(xk0Var.g);
                        xk0Var.h.add(W3);
                        xk0Var.g = null;
                        xk0Var.b = pageblockcollage;
                    } else {
                        xk0Var.b = pageblockvideo;
                        xk0Var.g = W3;
                    }
                }
                this.g3.O(false);
                u4(xk0Var);
                if (c) {
                    T4(xk0Var, W3, rr6Var);
                    in9Var = this;
                } else {
                    in9Var = this;
                    in9Var.U4(xk0Var, W3, str2, rr6Var.b, rr6Var.F, rr6Var.G, rr6Var.E);
                }
                vl9 vl9Var2 = in9Var.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                in9Var.p3.onContentChanged();
            }
        }
    }

    public final int V2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (!xk0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    xk0 xk0Var2 = (xk0) arrayList.get(i5);
                    if (z3(xk0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) xk0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (xk0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (!G3(pageBlock) || n3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable V4(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            return ((er9) I1).getEditText().getText();
        }
        return er9.z(xk0Var.b);
    }

    public final void W1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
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
            Y2(arrayList4, richMessage.blocks, this.u3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    C4((xk0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.t3;
                int size = arrayList5.size();
                xk0 S2 = S2();
                if (S2 != null && (indexOf = arrayList5.indexOf(S2)) >= 0) {
                    TL_iv.PageBlock pageBlock = S2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && er9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                Y3();
                z4();
                this.g3.O(false);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                gn9 gn9Var = this.p3;
                if (gn9Var != null) {
                    gn9Var.onContentChanged();
                }
            }
        }
    }

    public final xk9 W4(int i, int i2) {
        View I4 = I4(i);
        if (!(I4 instanceof rq9)) {
            return null;
        }
        return ((rq9) I4).n(i2);
    }

    public final xk0 X1(xk0 xk0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            xk0 xk0Var2 = (xk0) arrayList.get(i2);
            if (xk0Var2.t != 0) {
                return xk0Var2;
            }
            return null;
        }
        return null;
    }

    public final void X2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                er9Var.f.K();
                er9Var.h.K();
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).getEditText().K();
            }
        }
    }

    public final xk0 X3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                xk0 xk0Var = (xk0) arrayList.get(i);
                if (!xk0Var.i) {
                    if (xk0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = xk0Var.b;
                        if (G3(pageBlock) && !n3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return xk0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean Y1(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.Y1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void Y3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                xk0 xk0Var = (xk0) arrayList.get(i);
                if (!xk0Var.k.isEmpty() && er9.n(xk0Var.b)) {
                    long a = hk9.a();
                    TL_iv.RichText h = er9.h(xk0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.u3.put(Long.valueOf(a), h);
                    }
                    xk0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = xk0Var.b.text;
                    xk0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void Z1() {
        er9 er9Var;
        xk0 xk0Var;
        br9 br9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof er9) && (xk0Var = (er9Var = (er9) childAt).y) != null && (br9Var = er9Var.E) != null) {
                er9Var.d(xk0Var, br9Var, er9Var.F);
            }
        }
    }

    public final void Z3(xk0 xk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf < 0) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        xk0Var2.k.addAll(xk0Var.k);
        arrayList.add(indexOf + 1, xk0Var2);
        z4();
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        post(new cm9(this, xk0Var2, (byte) 24));
    }

    public final void Z4() {
        boolean z;
        int[] J4 = J4();
        if (J4 != null) {
            int i = J4[0];
            int i2 = J4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 < arrayList.size() && i <= i2) {
                    vl9 vl9Var = this.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    if (J3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            xk0 xk0Var = (xk0) arrayList.get(i3);
                            boolean z2 = xk0Var.i;
                            ArrayList arrayList2 = xk0Var.k;
                            if (!z2 && !z3(xk0Var)) {
                                if (er9.n(xk0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = xk0Var.b.text;
                                    xk0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    nf4.w(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = hk9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            xk0 xk0Var2 = (xk0) arrayList.get(i4);
                            boolean z3 = xk0Var2.i;
                            ArrayList arrayList3 = xk0Var2.k;
                            if (!z3 && !z3(xk0Var2)) {
                                if (er9.n(xk0Var2.b)) {
                                    long a2 = hk9.a();
                                    TL_iv.RichText h = er9.h(xk0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.u3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = xk0Var2.b.text;
                                    xk0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    z2();
                    Y3();
                    z4();
                    wm9 wm9Var = this.v3;
                    if (wm9Var != null && wm9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xk0 xk0Var3 = (xk0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    xk0 xk0Var4 = (xk0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.g3.O(false);
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                    if (z) {
                        post(new la8(this, xk0Var3, xk0Var4, (byte) 27));
                    } else {
                        post(new cm9(this, xk0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean a2(int i, int i2) {
        wm9 wm9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] R3 = R3(max);
            int[] R32 = R3(max2);
            xk0 xk0Var = (xk0) this.V3.get(R3[0]);
            if (R3[0] != R32[0] && max != max2) {
                View I1 = I1(xk0Var);
                View I12 = I1(this.V3.get(R32[0]));
                if ((I1 instanceof er9) && (I12 instanceof er9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        wm9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        wm9Var.W(i3, er9.y(((xk0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    er9 er9Var = (er9) I1;
                    int length = er9Var.getEditText().length();
                    if (R3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!wm9Var.i0(er9Var, 0, R3[1], length)) {
                        er9Var.A();
                        return true;
                    }
                    wm9Var.a0(0, R32[1], (er9) I12);
                    return true;
                }
            } else {
                View I13 = I1(xk0Var);
                if (I13 instanceof er9) {
                    er9 er9Var2 = (er9) I13;
                    er9Var2.A();
                    xk9 editText = er9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(R3[1], length2), Math.min(R32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList a3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        in9 in9Var;
        int i4;
        int i5;
        in9 in9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            xk0 xk0Var = (xk0) arrayList2.get(i6);
            boolean z3 = xk0Var.i;
            ArrayList arrayList3 = xk0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    xk0 xk0Var2 = (xk0) arrayList2.get(i7);
                    if (xk0Var2.k.size() <= i3 || ((Long) xk0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> a3 = this.a3(i6, i7, i3 + 1, true);
                if (a3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (a3.size() == 1 && (a3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (a3.get(0).text != null) {
                            textempty = a3.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = a3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (z3(xk0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int S3 = this.S3(i6);
                pageblockdetails.blocks = this.a3(i6 + 1, Math.min(S3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = S3 + 1;
            } else {
                int i8 = xk0Var.c;
                if (i8 <= 0) {
                    L2(xk0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    in9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (xk0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        in9Var = this;
                    } else {
                        z2 = false;
                        in9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock l2 = in9Var.l2(i6, i8, i4, i5, z2, iArr);
                    in9Var2 = in9Var;
                    if (l2 != null) {
                        arrayList.add(l2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = in9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) m00.g(1, arrayList))) {
                nf4.w(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean a4(defpackage.xk0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.a4(xk0, boolean):boolean");
    }

    public final void a5(defpackage.xk0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.a5(xk0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void b2() {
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
                xk0 xk0Var = (xk0) arrayList6.get(i8);
                ArrayList arrayList7 = xk0Var.j;
                ArrayList arrayList8 = xk0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (xk0Var.i) {
                    if (!arrayList.isEmpty()) {
                        nf4.w(1, arrayList);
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
                        arrayList7.add((hk9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, xk0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (xk0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(hk9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && G3(xk0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(xk0Var.a));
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
                    if (z3(xk0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) xk0Var.b).open;
                        hk9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (er9.n(xk0Var.b)) {
                        hk9.a();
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

    public final ArrayList b3() {
        return a3(0, this.t3.size(), 0, false);
    }

    public final boolean b4(defpackage.xk0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.b4(xk0, boolean):boolean");
    }

    public final boolean b5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.b5():boolean");
    }

    public final void c2(z77 z77Var) {
        TLRPC.Document F0;
        String str;
        if (z77Var != null && (F0 = z77Var.F0()) != null) {
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            xk0 xk0Var = new xk0(pageblockaudio, 0, 0);
            t37 t37Var = new t37();
            xk0Var.g = t37Var;
            t37Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = z77Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                t37 t37Var2 = xk0Var.g;
                t37Var2.i = F0;
                t37Var2.e = str;
                t37Var2.a = (byte) 1;
                t37Var2.f = 0.0f;
            } else {
                t37Var.h = F0;
                t37Var.i = F0;
                t37Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            w3(xk0Var);
            if (z) {
                t37 t37Var3 = xk0Var.g;
                String str2 = t37Var3.e;
                IdentityHashMap identityHashMap = this.h4;
                mo9 mo9Var = (mo9) identityHashMap.remove(t37Var3);
                if (mo9Var != null) {
                    mo9Var.b();
                }
                mo9 mo9Var2 = new mo9(this.n3, str2, F0, new um9(this, t37Var3, xk0Var));
                identityHashMap.put(t37Var3, mo9Var2);
                mo9Var2.d();
            }
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final boolean c3() {
        xk0 xk0Var;
        ArrayList arrayList = this.t3;
        if (arrayList.isEmpty()) {
            xk0Var = null;
        } else {
            xk0Var = (xk0) m00.g(1, arrayList);
        }
        if (xk0Var != null && !G3(xk0Var.b) && !xk0Var.i && !z3(xk0Var) && !M2(xk0Var.b)) {
            if (!(I1(xk0Var) instanceof er9)) {
                return false;
            }
            g3(xk0Var);
            return true;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(xk0Var2);
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        post(new cm9(this, xk0Var2, (byte) 20));
        return true;
    }

    public final void c4() {
        if (this.Q3) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.h();
        }
        this.p3.d();
        v4();
    }

    public final boolean c5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.c5(android.view.View, float, float):boolean");
    }

    public final void d2(String str) {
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
            e2(tL_document, str);
        }
    }

    public final void d3(xk0 xk0Var, boolean z) {
        int i;
        View I1 = I1(xk0Var);
        if (I1 instanceof jq9) {
            xk9 xk9Var = ((jq9) I1).r;
            xk9Var.O();
            if (z) {
                i = xk9Var.length();
            } else {
                i = 0;
            }
            xk9Var.setSelection(i);
            return;
        }
        e3(xk0Var, z);
    }

    public final void d4() {
        int length;
        int w;
        int g;
        int length2;
        int w2;
        int g2;
        int length3;
        int w3;
        int g3;
        int length4;
        int w4;
        int g4;
        xk9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        wm9 wm9Var = this.v3;
        if (N3) {
            int i = wm9Var.p0;
            int i2 = wm9Var.q0;
            if (i2 == wm9Var.t0 && (W4 = W4(i, i2)) != null && (w5 = nm9.w(wm9Var.r0, wm9Var.u0, (length5 = W4.length()), 0)) < (g5 = nm9.g(wm9Var.r0, wm9Var.u0, length5, 0))) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                if (gr9.h(W4.getText(), w5, g5)) {
                    gr9.n(W4.getText(), w5, g5);
                    W4.f();
                    m4(i, i2);
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                    v4();
                }
                W4.V1 = w5;
                W4.W1 = g5;
                W4.C();
            }
        } else if (A3()) {
            int i3 = wm9Var.p0;
            xk9 K2 = K2(i3);
            if (K2 != null && (w4 = nm9.w(wm9Var.r0, wm9Var.u0, (length4 = K2.length()), 0)) < (g4 = nm9.g(wm9Var.r0, wm9Var.u0, length4, 0))) {
                vl9 vl9Var3 = this.R3;
                if (vl9Var3 != null) {
                    vl9Var3.d();
                }
                if (gr9.h(K2.getText(), w4, g4)) {
                    gr9.n(K2.getText(), w4, g4);
                    K2.f();
                    k4(i3);
                    vl9 vl9Var4 = this.R3;
                    if (vl9Var4 != null) {
                        vl9Var4.h();
                    }
                    v4();
                }
                K2.V1 = w4;
                K2.W1 = g4;
                K2.C();
            }
        } else if (y3()) {
            int i4 = wm9Var.p0;
            xk9 u2 = u2(i4);
            if (u2 != null && (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = u2.length()), 0)) < (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                vl9 vl9Var5 = this.R3;
                if (vl9Var5 != null) {
                    vl9Var5.d();
                }
                if (gr9.h(u2.getText(), w3, g3)) {
                    gr9.n(u2.getText(), w3, g3);
                    u2.f();
                    j4(i4);
                    vl9 vl9Var6 = this.R3;
                    if (vl9Var6 != null) {
                        vl9Var6.h();
                    }
                    v4();
                }
                u2.V1 = w3;
                u2.W1 = g3;
                u2.C();
            }
        } else if (I3()) {
            int i5 = wm9Var.p0;
            xk9 q4 = q4(i5);
            if (q4 != null && (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = q4.length()), 0)) < (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                vl9 vl9Var7 = this.R3;
                if (vl9Var7 != null) {
                    vl9Var7.d();
                }
                if (gr9.h(q4.getText(), w2, g2)) {
                    gr9.n(q4.getText(), w2, g2);
                    q4.f();
                    l4(i5);
                    vl9 vl9Var8 = this.R3;
                    if (vl9Var8 != null) {
                        vl9Var8.h();
                    }
                    v4();
                }
                q4.V1 = w2;
                q4.W1 = g2;
                q4.C();
            }
        } else {
            er9 O4 = O4();
            if (O4 == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                return;
            }
            vl9 vl9Var9 = this.R3;
            if (vl9Var9 != null) {
                vl9Var9.d();
            }
            if (gr9.h(O4.getEditText().getText(), w, g)) {
                gr9.n(O4.getEditText().getText(), w, g);
                O4.getEditText().f();
                O4.w();
                vl9 vl9Var10 = this.R3;
                if (vl9Var10 != null) {
                    vl9Var10.h();
                }
                v4();
            }
            xk9 editText = O4.getEditText();
            editText.V1 = w;
            editText.W1 = g;
            O4.getEditText().C();
        }
    }

    public final void d5(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.t3;
            if (arrayList.indexOf(xk0Var2) >= 0 && !z3(xk0Var2) && !xk0Var2.i) {
                TL_iv.PageBlock pageBlock2 = xk0Var2.b;
                if (pageBlock != pageBlock2 && C3(pageBlock2) && C3(pageBlock)) {
                    er9 w2 = w2(arrayList.indexOf(xk0Var2));
                    if (w2 != null) {
                        z3 = w2.getEditText().getText();
                    } else {
                        z3 = er9.z(xk0Var2.b);
                    }
                    er9.b(pageBlock, z3);
                    TL_iv.RichText h = er9.h(xk0Var2.b);
                    if (h != null && er9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                a5(xk0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        xk0 xk0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        xk0 xk0Var2;
        xk0 xk0Var3;
        float f;
        xk0 xk0Var4;
        boolean z;
        xk0 xk0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.x4;
                if (i4 >= childCount) {
                    break;
                }
                int S = RecyclerView.S(getChildAt(i4));
                if (S >= 0 && S < arrayList.size()) {
                    xk0Var5 = (xk0) arrayList.get(S);
                } else {
                    xk0Var5 = null;
                }
                if (xk0Var5 != null) {
                    ArrayList arrayList3 = xk0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    uf9 uf9Var = new uf9(this);
                    this.y4 = uf9Var;
                    uf9Var.a(null, null, null, this.o3, 1);
                    n3f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    xk0 xk0Var6 = null;
                    xk0 xk0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            if (S2 >= 0 && S2 < arrayList.size()) {
                                xk0Var = (xk0) arrayList.get(S2);
                            } else {
                                xk0Var = null;
                            }
                            if (xk0Var != null) {
                                ArrayList arrayList4 = xk0Var.k;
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
                            xk0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int r4 = r4(i6, xk0Var6, true);
                            l2 = l;
                            int r42 = r4(i6, xk0Var7, false);
                            if (f4 - f2 <= gl.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = gl.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = gl.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = rw6.y(16.0f, getWidth(), M);
                                if (y - M2 > gl.M(8.0f)) {
                                    float floor = (float) Math.floor(wja.U0 / 3.0f);
                                    RectF rectF = gl.P;
                                    rectF.set(M2, r4 + f2, y, f4 - r42);
                                    xk0Var2 = xk0Var6;
                                    xk0Var3 = xk0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            xk0Var2 = xk0Var6;
                            xk0Var3 = xk0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            xk0Var2 = xk0Var6;
                            xk0Var3 = xk0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                xk0Var4 = xk0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                xk0Var4 = xk0Var2;
                                z = z2;
                            }
                            if (xk0Var != null && xk0Var == this.a4) {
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
                            xk0Var7 = xk0Var;
                        } else {
                            xk0Var7 = xk0Var3;
                            f3 = f;
                            xk0Var4 = xk0Var2;
                        }
                        i7++;
                        xk0Var6 = xk0Var4;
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

    public final void e2(TLRPC.Document document, String str) {
        if (document != null) {
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            xk0 xk0Var = new xk0(pageblockdocument, 0, 0);
            t37 t37Var = new t37();
            xk0Var.g = t37Var;
            t37Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && pp1.t(str)) {
                    t37 t37Var2 = xk0Var.g;
                    t37Var2.h = document;
                    t37Var2.e = str;
                    t37Var2.a = (byte) 1;
                    t37Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                t37Var.h = document;
                t37Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            w3(xk0Var);
            if (z) {
                t37 t37Var3 = xk0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                mo9 mo9Var = (mo9) identityHashMap.remove(t37Var3);
                if (mo9Var != null) {
                    mo9Var.b();
                }
                mo9 mo9Var2 = new mo9(this.n3, str, document, new tm9(this, t37Var3, xk0Var, str));
                identityHashMap.put(t37Var3, mo9Var2);
                mo9Var2.d();
            }
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void e3(xk0 xk0Var, boolean z) {
        View I1 = I1(xk0Var);
        if (I1 instanceof rq9) {
            rq9 rq9Var = (rq9) I1;
            xk9 xk9Var = rq9Var.r;
            eob eobVar = rq9Var.G;
            if (eobVar != null) {
                if (!z) {
                    xk9Var.O();
                    xk9Var.setSelection(0);
                    return;
                } else if (!eobVar.g.isEmpty()) {
                    uq9 m = rq9Var.w.m((TL_iv.pageTableCell) m00.g(1, rq9Var.G.g));
                    if (m != null) {
                        xk9 xk9Var2 = m.a;
                        xk9Var2.O();
                        xk9Var2.setSelection(xk9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (I1 instanceof er9)) {
            er9 er9Var = (er9) I1;
            if (er9Var.l()) {
                er9Var.f();
                return;
            }
        }
        xk9 U3 = U3(I1);
        if (U3 == null) {
            f3(xk0Var);
            return;
        }
        U3.O();
        if (z) {
            U3.setSelection(U3.length());
        }
    }

    public final void e4(int i) {
        int i2;
        vl9 vl9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int w;
        int g;
        boolean z2;
        int i7;
        int length2;
        int w2;
        int g2;
        boolean z3;
        int i8;
        int length3;
        int w3;
        int g3;
        boolean z4;
        int i9;
        vl9 vl9Var2;
        int i10;
        int i11;
        int i12;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            boolean N3 = N3();
            gn9 gn9Var = this.p3;
            int i13 = 0;
            if (N3) {
                int i14 = wm9Var.p0;
                int i15 = wm9Var.q0;
                int i16 = wm9Var.t0;
                int i17 = wm9Var.r0;
                int i18 = wm9Var.u0;
                boolean M3 = M3(i, i14, i15, i17, i16, i18);
                if (!M3) {
                    i9 = y2(i);
                } else {
                    i9 = 0;
                }
                vl9 vl9Var3 = this.R3;
                if (vl9Var3 != null) {
                    vl9Var3.d();
                }
                this.Q3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    xk9 W4 = W4(i14, i19);
                    if (W4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = W4.length();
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
                            if (!M3) {
                                if (i9 != 0) {
                                    W4.b(i9, max, max2);
                                }
                                W4.a(i, max, max2);
                            } else {
                                W4.b(i, max, max2);
                            }
                            W4.f();
                            W4.requestLayout();
                            m4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.Q3 = false;
                if (z5 && (vl9Var2 = this.R3) != null) {
                    vl9Var2.h();
                }
                gn9Var.d();
                if (z5) {
                    v4();
                }
            } else if (A3()) {
                int i21 = wm9Var.p0;
                xk9 K2 = K2(i21);
                if (K2 != null && (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = K2.length()), 0)) < (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                    if ((K2.c(w3, g3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vl9 vl9Var4 = this.R3;
                    if (vl9Var4 != null) {
                        vl9Var4.d();
                    }
                    this.Q3 = true;
                    if (z4) {
                        int y2 = y2(i);
                        if (y2 != 0) {
                            K2.b(y2, w3, g3);
                        }
                        K2.a(i, w3, g3);
                    } else {
                        K2.b(i, w3, g3);
                    }
                    this.Q3 = false;
                    k4(i21);
                    K2.f();
                    K2.requestLayout();
                    vl9 vl9Var5 = this.R3;
                    if (vl9Var5 != null) {
                        vl9Var5.h();
                    }
                    gn9Var.d();
                    v4();
                }
            } else if (y3()) {
                int i22 = wm9Var.p0;
                xk9 u2 = u2(i22);
                if (u2 != null && (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = u2.length()), 0)) < (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                    if ((u2.c(w2, g2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = y2(i);
                    } else {
                        i8 = 0;
                    }
                    vl9 vl9Var6 = this.R3;
                    if (vl9Var6 != null) {
                        vl9Var6.d();
                    }
                    this.Q3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            u2.b(i8, w2, g2);
                        }
                        u2.a(i, w2, g2);
                    } else {
                        u2.b(i, w2, g2);
                    }
                    u2.f();
                    u2.requestLayout();
                    j4(i22);
                    this.Q3 = false;
                    vl9 vl9Var7 = this.R3;
                    if (vl9Var7 != null) {
                        vl9Var7.h();
                    }
                    gn9Var.d();
                    v4();
                }
            } else {
                boolean I3 = I3();
                int i23 = wm9Var.p0;
                if (I3) {
                    xk9 q4 = q4(i23);
                    if (q4 != null && (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = q4.length()), 0)) < (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                        if ((q4.c(w, g) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = y2(i);
                        } else {
                            i7 = 0;
                        }
                        vl9 vl9Var8 = this.R3;
                        if (vl9Var8 != null) {
                            vl9Var8.d();
                        }
                        this.Q3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                q4.b(i7, w, g);
                            }
                            q4.a(i, w, g);
                        } else {
                            q4.b(i, w, g);
                        }
                        q4.f();
                        q4.requestLayout();
                        l4(i23);
                        this.Q3 = false;
                        vl9 vl9Var9 = this.R3;
                        if (vl9Var9 != null) {
                            vl9Var9.h();
                        }
                        gn9Var.d();
                        v4();
                        return;
                    }
                    return;
                }
                int i24 = wm9Var.s0;
                int i25 = wm9Var.r0;
                int i26 = wm9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.x4.size()) {
                    int i27 = i;
                    boolean L3 = L3(i27, i23, i25, i24, i26);
                    boolean z6 = !L3;
                    if (!L3) {
                        i2 = y2(i27);
                    } else {
                        i2 = 0;
                    }
                    vl9 vl9Var10 = this.R3;
                    if (vl9Var10 != null) {
                        vl9Var10.d();
                    }
                    this.Q3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        xk0 G4 = G4(i28);
                        if (G4 != null) {
                            TL_iv.PageBlock pageBlock = G4.b;
                            if (C3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int j2 = j2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = j2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, j2));
                                int max4 = Math.max(i13, Math.min(i5, j2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    er9 w22 = w2(i28);
                                    if (w22 != null) {
                                        jo4 styleDelegate = w22.getStyleDelegate();
                                        if (!L3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        w22.getEditText().f();
                                        w22.getEditText().requestLayout();
                                        w22.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(er9.z(G4.b));
                                        if (!L3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            gr9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        gr9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        er9.b(G4.b, spannableStringBuilder);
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
                    if (z8 && (vl9Var = this.R3) != null) {
                        vl9Var.h();
                    }
                    gn9Var.d();
                    if (z8) {
                        v4();
                    }
                }
            }
        }
    }

    public final void e5(xk0 xk0Var, TL_iv.PageBlock pageBlock) {
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 == null) {
            return;
        }
        d5(xk0Var2, pageBlock, xk0Var2.c, xk0Var2.d, xk0Var2.e, xk0Var2.f);
    }

    public final void f2(Uri uri) {
        boolean contains;
        if (uri != null) {
            xk0 xk0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                zd4.g(e, true);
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
            Utilities.e.c(new f55(this, uri, z, str2, i, xk0Var));
        }
    }

    public final void f3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            ((er9) I1).A();
        } else if (I1 instanceof lk9) {
            ((lk9) I1).d.O();
        }
    }

    public final void f4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.f4(android.view.View):void");
    }

    public final void f5(xk0 xk0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 == null) {
            return;
        }
        if (i == 0) {
            d5(xk0Var2, xk0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, xk0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, xk0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = xk0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && xk0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        d5(xk0Var2, pageBlock, max, i2, z, z2);
    }

    public final void g2(rr6 rr6Var) {
        TL_iv.PageBlock pageblockvideo;
        in9 in9Var;
        String str = rr6Var.h;
        if (str == null) {
            str = rr6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        boolean c = ho9.c(rr6Var);
        if (!rr6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        xk0 xk0Var = new xk0(pageblockvideo, 0, 0);
        xk0Var.g = W3(rr6Var, str2);
        w3(xk0Var);
        t37 t37Var = xk0Var.g;
        if (c) {
            T4(xk0Var, t37Var, rr6Var);
            in9Var = this;
        } else {
            in9Var = this;
            in9Var.U4(xk0Var, t37Var, str2, rr6Var.b, rr6Var.F, rr6Var.G, rr6Var.E);
        }
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        in9Var.p3.onContentChanged();
    }

    public final void g3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            er9 er9Var = (er9) I1;
            er9Var.A();
            xk9 editText = er9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (I1 instanceof lk9) {
            lk9 lk9Var = (lk9) I1;
            lk9Var.d.O();
            xk9 editText2 = lk9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void g4() {
        int length;
        int w;
        int g;
        int length2;
        int w2;
        int g2;
        int length3;
        int w3;
        int g3;
        int length4;
        int w4;
        int g4;
        xk9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        gn9 gn9Var = this.p3;
        wm9 wm9Var = this.v3;
        if (N3) {
            int i = wm9Var.p0;
            int i2 = wm9Var.q0;
            if (i2 == wm9Var.t0 && (W4 = W4(i, i2)) != null && (w5 = nm9.w(wm9Var.r0, wm9Var.u0, (length5 = W4.length()), 0)) < (g5 = nm9.g(wm9Var.r0, wm9Var.u0, length5, 0))) {
                boolean h = gr9.h(W4.getText(), w5, g5);
                vl9 vl9Var = this.R3;
                if (h) {
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    gr9.n(W4.getText(), w5, g5);
                    W4.f();
                    m4(i, i2);
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                    gn9Var.d();
                    v4();
                    return;
                }
                if (vl9Var != null) {
                    vl9Var.d();
                }
                if (gr9.g(W4.getText(), w5, g5)) {
                    gr9.m(W4.getText(), w5, g5);
                    W4.f();
                    m4(i, i2);
                    vl9 vl9Var3 = this.R3;
                    if (vl9Var3 != null) {
                        vl9Var3.h();
                    }
                    v4();
                }
                W4.V1 = w5;
                W4.W1 = g5;
                q3(false);
                M4(W4);
            }
        } else if (A3()) {
            int i3 = wm9Var.p0;
            xk9 K2 = K2(i3);
            if (K2 != null && (w4 = nm9.w(wm9Var.r0, wm9Var.u0, (length4 = K2.length()), 0)) < (g4 = nm9.g(wm9Var.r0, wm9Var.u0, length4, 0))) {
                boolean h2 = gr9.h(K2.getText(), w4, g4);
                vl9 vl9Var4 = this.R3;
                if (h2) {
                    if (vl9Var4 != null) {
                        vl9Var4.d();
                    }
                    gr9.n(K2.getText(), w4, g4);
                    K2.f();
                    k4(i3);
                    vl9 vl9Var5 = this.R3;
                    if (vl9Var5 != null) {
                        vl9Var5.h();
                    }
                    gn9Var.d();
                    v4();
                    return;
                }
                if (vl9Var4 != null) {
                    vl9Var4.d();
                }
                if (gr9.g(K2.getText(), w4, g4)) {
                    gr9.m(K2.getText(), w4, g4);
                    K2.f();
                    k4(i3);
                    vl9 vl9Var6 = this.R3;
                    if (vl9Var6 != null) {
                        vl9Var6.h();
                    }
                    v4();
                }
                K2.V1 = w4;
                K2.W1 = g4;
                q3(false);
                M4(K2);
            }
        } else if (y3()) {
            int i4 = wm9Var.p0;
            xk9 u2 = u2(i4);
            if (u2 != null && (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = u2.length()), 0)) < (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                boolean h3 = gr9.h(u2.getText(), w3, g3);
                vl9 vl9Var7 = this.R3;
                if (h3) {
                    if (vl9Var7 != null) {
                        vl9Var7.d();
                    }
                    gr9.n(u2.getText(), w3, g3);
                    u2.f();
                    j4(i4);
                    vl9 vl9Var8 = this.R3;
                    if (vl9Var8 != null) {
                        vl9Var8.h();
                    }
                    gn9Var.d();
                    v4();
                    return;
                }
                if (vl9Var7 != null) {
                    vl9Var7.d();
                }
                if (gr9.g(u2.getText(), w3, g3)) {
                    gr9.m(u2.getText(), w3, g3);
                    u2.f();
                    j4(i4);
                    vl9 vl9Var9 = this.R3;
                    if (vl9Var9 != null) {
                        vl9Var9.h();
                    }
                    v4();
                }
                u2.V1 = w3;
                u2.W1 = g3;
                q3(false);
                M4(u2);
            }
        } else if (I3()) {
            int i5 = wm9Var.p0;
            xk9 q4 = q4(i5);
            if (q4 != null && (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = q4.length()), 0)) < (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                boolean h4 = gr9.h(q4.getText(), w2, g2);
                vl9 vl9Var10 = this.R3;
                if (h4) {
                    if (vl9Var10 != null) {
                        vl9Var10.d();
                    }
                    gr9.n(q4.getText(), w2, g2);
                    q4.f();
                    l4(i5);
                    vl9 vl9Var11 = this.R3;
                    if (vl9Var11 != null) {
                        vl9Var11.h();
                    }
                    gn9Var.d();
                    v4();
                    return;
                }
                if (vl9Var10 != null) {
                    vl9Var10.d();
                }
                if (gr9.g(q4.getText(), w2, g2)) {
                    gr9.m(q4.getText(), w2, g2);
                    q4.f();
                    l4(i5);
                    vl9 vl9Var12 = this.R3;
                    if (vl9Var12 != null) {
                        vl9Var12.h();
                    }
                    v4();
                }
                q4.V1 = w2;
                q4.W1 = g2;
                q3(false);
                M4(q4);
            }
        } else {
            er9 O4 = O4();
            if (O4 == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = gr9.h(O4.getEditText().getText(), w, g);
            vl9 vl9Var13 = this.R3;
            if (h5) {
                if (vl9Var13 != null) {
                    vl9Var13.d();
                }
                gr9.n(O4.getEditText().getText(), w, g);
                O4.getEditText().f();
                O4.w();
                vl9 vl9Var14 = this.R3;
                if (vl9Var14 != null) {
                    vl9Var14.h();
                }
                gn9Var.d();
                v4();
                return;
            }
            if (vl9Var13 != null) {
                vl9Var13.d();
            }
            if (gr9.g(O4.getEditText().getText(), w, g)) {
                gr9.m(O4.getEditText().getText(), w, g);
                O4.getEditText().f();
                O4.w();
                vl9 vl9Var15 = this.R3;
                if (vl9Var15 != null) {
                    vl9Var15.h();
                }
                v4();
            }
            xk9 editText = O4.getEditText();
            editText.V1 = w;
            editText.W1 = g;
            q3(false);
            M4(O4.getEditText());
        }
    }

    public final xk0 g5() {
        wm9 wm9Var;
        int i;
        xk0 S2 = S2();
        if (S2 == null && (wm9Var = this.v3) != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0) {
            return G4(i);
        }
        return S2;
    }

    public xk9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return (xk9) findFocus;
        }
        return null;
    }

    public xn9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public grb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(rq9 rq9Var) {
        rq9 rq9Var2 = this.q4;
        if (rq9Var2 != null && rq9Var2 != rq9Var) {
            LinkedHashSet linkedHashSet = rq9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rq9Var2.w.invalidate();
                rq9Var2.v();
            }
        }
        this.q4 = rq9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        rq9Var.setCellSelectionListener(this.u4);
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            wm9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void h3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            er9 er9Var = (er9) I1;
            er9Var.A();
            er9Var.getEditText().setSelection(0);
        } else if (I1 instanceof lk9) {
            lk9 lk9Var = (lk9) I1;
            lk9Var.d.O();
            lk9Var.getEditText().setSelection(0);
        }
    }

    public final void h4() {
        xk9 editText;
        Runnable yl9Var;
        int length;
        final int w;
        final int g;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            if (N3()) {
                int i = wm9Var.p0;
                int i2 = wm9Var.q0;
                if (i2 == wm9Var.t0) {
                    editText = W4(i, i2);
                    yl9Var = new fm9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (A3()) {
                int i3 = wm9Var.p0;
                editText = K2(i3);
                yl9Var = new xl9(this, i3, (byte) 0);
            } else if (y3()) {
                int i4 = wm9Var.p0;
                editText = u2(i4);
                yl9Var = new xl9(this, i4, (byte) 1);
            } else if (I3()) {
                int i5 = wm9Var.p0;
                editText = q4(i5);
                yl9Var = new xl9(this, i5, (byte) 2);
            } else {
                er9 O4 = O4();
                if (O4 != null) {
                    editText = O4.getEditText();
                    yl9Var = new yl9(O4, (byte) 0);
                } else {
                    return;
                }
            }
            final xk9 xk9Var = editText;
            final Runnable runnable = yl9Var;
            if (xk9Var != null && (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = xk9Var.length()), 0)) <= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                Editable text = xk9Var.getText();
                int i6 = so6.h;
                String str = null;
                if (text != null) {
                    so6[] so6VarArr = (so6[]) text.getSpans(w, g, so6.class);
                    if (so6VarArr.length > 0) {
                        str = so6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = xk9Var.getText().subSequence(w, g).toString();
                }
                final float M = gl.M(wja.S0 + 4);
                int i7 = etb.G6;
                atb atbVar = this.o3;
                final int v0 = etb.v0(i7, atbVar);
                w82.o0(getContext(), str, new vhc() {
                    @Override
                    public final void a(Object obj) {
                        so6 a;
                        String str2 = (String) obj;
                        in9 in9Var = in9.this;
                        in9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = so6.a(str2, v0, M)) == null) {
                            return;
                        }
                        vl9 vl9Var = in9Var.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                        }
                        wm9 wm9Var2 = in9Var.v3;
                        if (wm9Var2 != null) {
                            wm9Var2.e(false);
                        }
                        xk9 xk9Var2 = xk9Var;
                        xk9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = xk9Var2.getText();
                        int max = Math.max(0, Math.min(w, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(g, text2.length())), spannableString);
                        runnable.run();
                        vl9 vl9Var2 = in9Var.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                        }
                        in9Var.p3.onContentChanged();
                        int min = Math.min(max + 1, xk9Var2.length());
                        xk9Var2.O();
                        in9Var.post(new jm9(xk9Var2, min, (byte) 3));
                    }
                }, atbVar);
            }
        }
    }

    public final void h5(float f, float f2) {
        TL_iv.pageTableCell o;
        rq9 rq9Var = this.q4;
        if (this.J3 && rq9Var != null && this.F3 == rq9Var && (o = rq9Var.o((int) ((f - rq9Var.getLeft()) - getLeft()), (int) ((f2 - rq9Var.getTop()) - getTop()))) != null && o != this.M3) {
            this.M3 = o;
            rq9Var.y(this.L3, o);
        }
    }

    public final zm9 i2() {
        int i;
        int i2;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && !I3()) {
            xk0 G4 = G4(wm9Var.p0);
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(G4);
            int indexOf2 = arrayList.indexOf(G4(wm9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    xk0 xk0Var = (xk0) arrayList.get(i3);
                    if (xk0Var.i || z3(xk0Var)) {
                        return null;
                    }
                }
                return new zm9(this, i, i2, wm9Var.r0, wm9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void i4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.i4():void");
    }

    public final void i5() {
        er9 er9Var;
        xk0 xk0Var;
        br9 br9Var;
        hc9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof er9) && (xk0Var = (er9Var = (er9) childAt).y) != null && (br9Var = er9Var.E) != null) {
                er9Var.d(xk0Var, br9Var, er9Var.F);
            }
        }
        post(new dm9(this, itemAnimator, (byte) 0));
    }

    public final int j2(int i) {
        xk9 K2 = K2(i);
        if (K2 != null) {
            return K2.length();
        }
        er9 w2 = w2(i);
        if (w2 != null) {
            return w2.getEditText().length();
        }
        xk0 G4 = G4(i);
        if (G4 == null) {
            return 0;
        }
        return er9.y(G4.b).length();
    }

    public final boolean j3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.j3(android.view.KeyEvent):boolean");
    }

    public final void j4(int i) {
        View I4 = I4(i);
        if (I4 instanceof ek9) {
            ((ek9) I4).b();
        }
    }

    public final void j5(xk0 xk0Var, String str) {
        xk0 xk0Var2;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    vl9 vl9Var = this.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    er9 w2 = w2(this.t3.indexOf(xk0Var));
                    if (w2 != null && (xk0Var2 = w2.y) != null) {
                        w2.J(xk0Var2.b, true);
                        w2.I = null;
                        w2.B();
                    }
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage k2() {
        if (m3()) {
            ArrayList<TL_iv.PageBlock> b3 = b3();
            if (b3.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2();
            richMessage.documents = A2();
            return richMessage;
        }
        return null;
    }

    public final boolean k3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.k3(android.view.MotionEvent):boolean");
    }

    public final void k4(int i) {
        xk0 G4 = G4(i);
        xk9 K2 = K2(i);
        if (z3(G4) && K2 != null) {
            ((TL_iv.pageBlockDetails) G4.b).title = gr9.f(K2.getText());
        }
    }

    public final TL_iv.PageBlock l2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        xk0 xk0Var;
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
            in9 in9Var = this;
            ArrayList arrayList2 = in9Var.t3;
            xk0 xk0Var2 = (xk0) arrayList2.get(i9);
            if (xk0Var2.k.size() > i8 || (i5 = xk0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (xk0Var2.d > 0) {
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
            boolean G3 = G3(xk0Var2.b);
            if (!G3) {
                TL_iv.PageBlock pageBlock = xk0Var2.b;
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
            if (G3) {
                L2(xk0Var2, arrayList3);
            }
            while (i11 < i7) {
                xk0 xk0Var3 = (xk0) arrayList2.get(i11);
                if (xk0Var3.k.size() > i8) {
                    break;
                }
                xk0Var = xk0Var2;
                int i12 = xk0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (G3(xk0Var3.b)) {
                            L2(xk0Var3, arrayList3);
                            i11++;
                            xk0Var2 = xk0Var;
                        }
                    } else {
                        if (xk0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        in9 in9Var2 = in9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock l2 = in9Var2.l2(i6, i12, i7, i8, z2, iArr2);
                        if (l2 != null) {
                            arrayList.add(l2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        in9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        xk0Var2 = xk0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            xk0Var = xk0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!G3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = pp1.n(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = xk0Var.e;
                    tL_pageListOrderedItemText.checked = xk0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = xk0Var.e;
                    tL_pageListItemText.checked = xk0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!G3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = pp1.n(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = xk0Var.e;
                        tL_pageListOrderedItemBlocks.checked = xk0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = xk0Var.e;
                        tL_pageListItemBlocks.checked = xk0Var.f;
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

    public final boolean l3(defpackage.rq9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.l3(rq9, int, int):boolean");
    }

    public final void l4(int i) {
        View I4 = I4(i);
        if (I4 instanceof er9) {
            ((er9) I4).v();
        }
    }

    public final void l5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.l5(java.lang.CharSequence):void");
    }

    public final boolean m2() {
        xk9 editText;
        int length;
        int w;
        int g;
        Editable text;
        wn9[] wn9VarArr;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && wm9Var.p0 == wm9Var.s0) {
            if (N3()) {
                int i = wm9Var.p0;
                int i2 = wm9Var.q0;
                if (i2 == wm9Var.t0) {
                    editText = W4(i, i2);
                    if (editText != null && (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = editText.length()), 0)) < (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && w < g) {
                            for (wn9 wn9Var : (wn9[]) text.getSpans(w, g, wn9.class)) {
                                if (text.getSpanStart(wn9Var) >= g || text.getSpanEnd(wn9Var) <= w) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (A3()) {
                    editText = K2(wm9Var.p0);
                } else if (y3()) {
                    editText = u2(wm9Var.p0);
                } else if (I3()) {
                    editText = q4(wm9Var.p0);
                } else {
                    er9 O4 = O4();
                    if (O4 != null) {
                        editText = O4.getEditText();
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

    public final boolean m3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.m3():boolean");
    }

    public final void m4(int i, int i2) {
        uq9 m;
        View I4 = I4(i);
        if (I4 instanceof rq9) {
            rq9 rq9Var = (rq9) I4;
            if (i2 == 0) {
                rq9Var.w();
                return;
            }
            TL_iv.pageTableCell g = rq9Var.g(i2);
            if (g != null && (m = rq9Var.getGrid().m(g)) != null) {
                eob.d(g, m.a.getText());
            }
        }
    }

    public final boolean n2() {
        int[] L4 = L4();
        if (L4 == null) {
            return o2(F2());
        }
        for (int i = L4[0]; i <= L4[1]; i++) {
            if (o2((xk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean o2(xk0 xk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (xk0Var != null && (indexOf = (arrayList = this.t3).indexOf(xk0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            xk0 xk0Var2 = (xk0) arrayList.get(indexOf);
            if (xk0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = xk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !p2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((xk0) arrayList.get(indexOf - 1)).c < xk0Var2.c) {
                return false;
            }
            if (r3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (t37 t37Var : T3((xk0) arrayList.get(i))) {
                if (t37Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void o4(xk9 xk9Var) {
        if (xk9Var == null) {
            return;
        }
        xk9Var.d2 = this.r3;
        xk9Var.setInlineButtonContext(this.n3);
        xk9Var.setInlineButtonClickListener(new hm9(this));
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
        View G;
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
                G = null;
            } else {
                G = G(findFocus);
            }
            if (G != null) {
                int M = (gl.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new xl9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size() && G3(((xk0) arrayList.get(i)).b) && ((xk0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                er9Var.f.m();
                er9Var.h.m();
            } else if (childAt instanceof rq9) {
                rq9 rq9Var = (rq9) childAt;
                tq9 tq9Var = rq9Var.w;
                rq9Var.r.m();
                for (int i2 = 0; i2 < tq9Var.getChildCount(); i2++) {
                    View childAt2 = tq9Var.getChildAt(i2);
                    if (childAt2 instanceof uq9) {
                        ((uq9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).getEditText().m();
            }
        }
    }

    public final int p4(int i) {
        Layout layout;
        View I4 = I4(i);
        if (!(I4 instanceof er9) || (layout = ((er9) I4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean q2() {
        int[] L4 = L4();
        if (L4 == null) {
            return r2(F2());
        }
        for (int i = L4[0]; i <= L4[1]; i++) {
            if (r2((xk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void q3(boolean z) {
        wm9 wm9Var = this.v3;
        if (wm9Var != null) {
            if (z) {
                wm9Var.e(false);
            } else {
                gl.r(wm9Var.m0);
                wm9Var.t();
            }
        }
        if (z) {
            X2();
        } else {
            p3();
        }
    }

    public final xk9 q4(int i) {
        View I4 = I4(i);
        if (I4 instanceof er9) {
            return ((er9) I4).getAuthorEditText();
        }
        return null;
    }

    public final boolean r2(xk0 xk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (xk0Var == null || (indexOf = (arrayList = this.t3).indexOf(xk0Var)) < 0 || xk0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((xk0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean r3(int i) {
        if (((xk0) this.t3.get(i)).c + 1 <= fg7.s1(this.n3).l4.i0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean s2() {
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            if (vl9Var.e || !vl9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean s3(int i, boolean z, boolean z2) {
        boolean z3;
        xk0 xk0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                xk0 xk0Var2 = (xk0) arrayList.get(i);
                if (z) {
                    if (xk0Var2.c > 0) {
                        v2(i);
                        return true;
                    }
                } else if (xk0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = xk0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || p2(i)) && r3(i)) {
                        if (i > 0) {
                            xk0Var = (xk0) arrayList.get(i - 1);
                        } else {
                            xk0Var = null;
                        }
                        if (z3) {
                            xk0Var2.c = 1;
                            if (xk0Var != null && xk0Var.d > 0) {
                                i3 = 1;
                            }
                            xk0Var2.d = i3;
                            return true;
                        }
                        xk0Var2.c = xk0Var.c;
                        if (xk0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        xk0Var2.d = i2;
                        xk0Var2.e = false;
                        xk0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((xk0) arrayList.get(i - 1)).c >= xk0Var2.c)) && r3(i)) {
                    xk0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(z77 z77Var) {
        this.q3 = z77Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        Y2(arrayList, oo9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((xk0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final void t2(xk0 xk0Var, t37 t37Var) {
        gn9 gn9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (t37Var == null) {
            for (t37 t37Var2 : T3(xk0Var)) {
                mo9 mo9Var = (mo9) identityHashMap2.remove(t37Var2);
                if (mo9Var != null) {
                    mo9Var.b();
                }
                ho9 ho9Var = (ho9) identityHashMap.remove(t37Var2);
                if (ho9Var != null) {
                    ho9Var.a();
                }
            }
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(xk0Var);
            if (indexOf >= 0) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                arrayList.remove(indexOf);
                this.g3.O(true);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
            }
            gn9Var.onContentChanged();
            return;
        }
        mo9 mo9Var2 = (mo9) identityHashMap2.remove(t37Var);
        if (mo9Var2 != null) {
            mo9Var2.b();
        }
        ho9 ho9Var2 = (ho9) identityHashMap.remove(t37Var);
        if (ho9Var2 != null) {
            ho9Var2.a();
        }
        vl9 vl9Var3 = this.R3;
        if (vl9Var3 != null) {
            vl9Var3.d();
        }
        x4(xk0Var, t37Var);
        vl9 vl9Var4 = this.R3;
        if (vl9Var4 != null) {
            vl9Var4.h();
        }
        gn9Var.onContentChanged();
    }

    public final void t3(boolean z) {
        xk0 F2;
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i == i2) {
                F2 = (xk0) this.t3.get(i);
            } else {
                t4(i, i2, z);
                return;
            }
        } else {
            F2 = F2();
        }
        if (F2 != null) {
            b4(F2, z);
        }
    }

    public final boolean t4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (s3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    xk0 xk0Var = (xk0) arrayList.get(i);
                    if (xk0Var.c >= 1 && (i == 0 || ((xk0) arrayList.get(i - 1)).c < xk0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (s3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    z4();
                    if (findFocus() instanceof xk9) {
                        Z1();
                    } else {
                        this.g3.O(false);
                    }
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final xk9 u2(int i) {
        View I4 = I4(i);
        if (I4 instanceof ek9) {
            return ((ek9) I4).getCaptionEditText();
        }
        return null;
    }

    public final void u3(xk0 xk0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = xk0Var.k;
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
                xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                xk0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    xk0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = iq9.b;
                hdc L = hdc.L(iq9.class);
                L.H = xk0Var2;
                L.I = this.n4;
                arrayList2.add(L);
                this.x4.add(xk0Var2);
            }
        }
    }

    public final void u4(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof fo9) {
            fo9 fo9Var = (fo9) I1;
            ArrayList arrayList = fo9Var.E;
            if (fo9Var.a != null) {
                fo9Var.p();
                if (fo9Var.a0 >= arrayList.size()) {
                    fo9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                fo9Var.q(false);
                fo9Var.requestLayout();
                fo9Var.invalidate();
            }
        }
    }

    public final void v2(int i) {
        xk0 xk0Var;
        int i2;
        ArrayList arrayList = this.t3;
        xk0 xk0Var2 = (xk0) arrayList.get(i);
        int i3 = xk0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            xk0Var2.c = i4;
            if (i4 == 0) {
                xk0Var2.d = 0;
                xk0Var2.e = false;
                xk0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (xk0Var = (xk0) arrayList.get(i)).c) > i3) {
                    xk0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void v3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.v3():void");
    }

    public final void v4() {
        post(new o82(this, (byte) 3));
    }

    public final er9 w2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (!(m instanceof er9)) {
            return null;
        }
        return (er9) m;
    }

    public final void w3(defpackage.xk0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in9.w3(xk0):void");
    }

    public final void w4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            xk0 xk0Var = (xk0) arrayList.get(max);
            if (xk0Var.c > 0) {
                View I1 = I1(xk0Var);
                if (I1 instanceof er9) {
                    ((er9) I1).F();
                }
            }
        }
    }

    public final void x2() {
        I2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new vl9(this.w4);
        H4();
        this.R3.j();
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.E();
        }
    }

    public final void x4(xk0 xk0Var, t37 t37Var) {
        int i;
        if (xk0Var == null) {
            return;
        }
        if (D3(xk0Var.b)) {
            ArrayList i3 = i3(xk0Var.b);
            ArrayList arrayList = xk0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(t37Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                xk0Var.h.remove(i);
                if (i3 != null && i < i3.size()) {
                    i3.remove(i);
                }
            }
            if (xk0Var.h.isEmpty()) {
                y4(xk0Var);
                return;
            }
            int size = xk0Var.h.size();
            qec qecVar = this.g3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = xk0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) i3.get(0);
                xk0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                xk0Var.g = (t37) xk0Var.h.get(0);
                xk0Var.h = null;
                qecVar.O(true);
                u4(xk0Var);
                return;
            }
            qecVar.O(true);
            u4(xk0Var);
            return;
        }
        y4(xk0Var);
    }

    public final boolean y3() {
        int i;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0 && i >= 0 && i < this.x4.size()) {
            return I4(i) instanceof ek9;
        }
        return false;
    }

    public final void y4(xk0 xk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean z2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            boolean z = xk0Var.i;
            ArrayList arrayList2 = xk0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new k01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            xk0 xk0Var2 = (xk0) arrayList.get(i3);
            ArrayList arrayList3 = xk0Var2.k;
            if (arrayList3.size() == 1 && (xk0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = xk0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    xk0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void z4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                xk0 xk0Var = (xk0) arrayList.get(i);
                if (xk0Var.c > 0 && xk0Var.d > 0 && !G3(xk0Var.b)) {
                    int i2 = xk0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        xk0 xk0Var2 = (xk0) arrayList.get(i4);
                        int i5 = xk0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !G3(xk0Var2.b)) {
                            if (xk0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    xk0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }
}
