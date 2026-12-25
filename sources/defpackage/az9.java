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
public final class az9 extends ptc {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public sr9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public gb2 J3;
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
    public ox9 U3;
    public int V3;
    public pw9 W3;
    public final ib2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public mn0 d4;
    public boolean e4;
    public final sy9 f4;
    public final zx9 g4;
    public final ty9 h4;
    public final uy9 i4;
    public final vy9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public mn0 m4;
    public mn0 n4;
    public final wy9 o4;
    public final fy9 p4;
    public final int q3;
    public final gy9 q4;
    public final z6c r3;
    public final hy9 r4;
    public final yy9 s3;
    public final iy9 s4;
    public qh7 t3;
    public i2a t4;
    public boolean u3;
    public d76 u4;
    public TL_iv.RichMessage v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final ay9 x4;
    public final ny9 y3;
    public final jy9 y4;
    public final q5c z3;
    public final r29 z4;

    public az9(Context context, int i, z6c z6cVar, yy9 yy9Var) {
        super(context, i, 0, false, new my8(r1, (byte) 14), new zj9(r1, (byte) 7), null, z6cVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new ib2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new sy9(this);
        this.g4 = new zx9(this);
        this.h4 = new ty9(this);
        this.i4 = new uy9(this);
        this.j4 = new vy9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new wy9(this);
        this.p4 = new fy9(this);
        this.q4 = new gy9(this);
        this.r4 = new hy9(this);
        this.s4 = new iy9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new ay9(this);
        this.y4 = new jy9(this);
        r29 r29Var = new r29(this, (byte) 8);
        this.z4 = r29Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        az9[] az9VarArr = {this};
        this.q3 = i;
        this.r3 = z6cVar;
        this.s3 = yy9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new my8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        ny9 ny9Var = new ny9(this, yy9Var);
        this.y3 = ny9Var;
        ny9Var.Q(this);
        ny9Var.z0 = this.i3;
        q5c m = ny9Var.m(context);
        this.z3 = m;
        cn.F2(m);
        ny9Var.D = new py9(this, yy9Var);
        l(new gm1(this, yy9Var, (byte) 11));
        this.U3 = new ox9(r29Var);
    }

    public static boolean A3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int B2(int i) {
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

    public static boolean C3(mn0 mn0Var) {
        if (mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !v2a.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        if (!J3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean I3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !G3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean J3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean K3(mn0 mn0Var) {
        if (mn0Var != null && !mn0Var.i && !C3(mn0Var) && (mn0Var.b instanceof TL_iv.pageBlockParagraph) && mn0Var.c == 0 && mn0Var.d == 0 && !mn0Var.e && mn0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void O2(mn0 mn0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ld7 ld7Var = mn0Var.g;
            if (ld7Var != null && ld7Var.b()) {
                TL_iv.PageBlock pageBlock2 = mn0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        mn0Var.b.caption.text = new TL_iv.textEmpty();
                        mn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mn0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            ld7 ld7Var2 = mn0Var.g;
            if (ld7Var2 != null && ld7Var2.b()) {
                TL_iv.PageBlock pageBlock3 = mn0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        mn0Var.b.caption.text = new TL_iv.textEmpty();
                        mn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mn0Var.b);
                }
            }
        } else {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock4 = mn0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock4);
                List W3 = W3(mn0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; l3 != null && i3 < l3.size() && i3 < W3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i3);
                    if (((ld7) W3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            vv9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (mn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = mn0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = mn0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    vv9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                ld7 ld7Var3 = mn0Var.g;
                if (ld7Var3 != null && ld7Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = mn0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            mn0Var.b.caption.text = new TL_iv.textEmpty();
                            mn0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(mn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                ld7 ld7Var4 = mn0Var.g;
                if (ld7Var4 != null && (document = ld7Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (ld7Var4 != null && ld7Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = mn0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        vv9.d(pageBlock7);
                        arrayList.add(mn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = rz9.Q;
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
                    arrayList.add(mn0Var.b);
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
                                    f2c.c(pagetablecell, "");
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
                if (a5(pageblocktable)) {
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

    public static boolean P2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void Q2(TL_iv.PageBlock pageBlock) {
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

    public static void S2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            X1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            mn0 mn0Var = new mn0(pageBlock, i, i2);
                            mn0Var.e = z2;
                            mn0Var.f = z3;
                            arrayList.add(mn0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new mn0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        X1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    T2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            X1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock S3(mn0 mn0Var, ld7 ld7Var) {
        int i;
        boolean G3 = G3(mn0Var.b);
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock);
            ArrayList arrayList = mn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(ld7Var);
            } else {
                i = -1;
            }
            if (i >= 0 && l3 != null && i < l3.size()) {
                return (TL_iv.PageBlock) l3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void T2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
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
                    X1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    S2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
                X1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                S2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void T3(defpackage.az9[] r20, java.util.ArrayList r21, defpackage.jtc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.T3(az9[], java.util.ArrayList, jtc):void");
    }

    public static List W3(mn0 mn0Var) {
        if (mn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(mn0Var.b)) {
            ArrayList arrayList = mn0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        ld7 ld7Var = mn0Var.g;
        if (ld7Var != null) {
            return Collections.singletonList(ld7Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mn0 mn0Var = new mn0(pageblockparagraph, i, i2);
        mn0Var.e = z;
        mn0Var.f = z2;
        arrayList.add(mn0Var);
    }

    public static pw9 X3(View view) {
        if (view instanceof v2a) {
            return ((v2a) view).getEditText();
        }
        if (view instanceof wv9) {
            return ((wv9) view).getCaptionEditText();
        }
        if (view instanceof dw9) {
            return ((dw9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock Y3(TL_iv.PageBlock pageBlock) {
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

    public static i2a Z2(pw9 pw9Var) {
        for (ViewParent parent = pw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof i2a) {
                return (i2a) parent;
            }
        }
        return null;
    }

    public static ld7 Z3(l17 l17Var, String str) {
        boolean z;
        int i;
        ld7 ld7Var = new ld7();
        ld7Var.b = l17Var.b;
        ld7Var.e = str;
        ld7Var.j = l17Var.F;
        ld7Var.k = l17Var.G;
        String str2 = l17Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = l17Var.J;
        }
        ld7Var.l = i;
        if (!z) {
            i2 = l17Var.K;
        }
        ld7Var.m = i2;
        ld7Var.a = (byte) 1;
        ld7Var.f = 0.0f;
        return ld7Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(x2a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!f2c.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b3(ArrayList arrayList, ArrayList arrayList2, Map map) {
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
                        arrayList.add(new mn0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        b3(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        mn0 mn0Var = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        mn0Var.i = true;
                        arrayList.add(mn0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = zv9.a();
                        b3(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((mn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new mn0(pageBlock, 0, 0));
                    }
                } else {
                    T2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout b5(i2a i2aVar, boolean z) {
        int i;
        l2a m;
        f2c model = i2aVar.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : i2aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (f2c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = i2aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return i2aVar;
    }

    public static ArrayList c3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList l3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] n5(i2a i2aVar) {
        int i;
        int i2;
        f2c f2cVar = i2aVar.J;
        if (f2cVar != null) {
            i = f2cVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            pw9 m = i2aVar.m(i);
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

    public static boolean q3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !I3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean q4(pw9 pw9Var, float f, float f2) {
        int[] iArr;
        if (pw9Var != null && pw9Var.getVisibility() == 0) {
            pw9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= pw9Var.getWidth() && f4 <= pw9Var.getHeight()) {
                int offsetForPosition = pw9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                pw9Var.Q();
                pw9Var.setSelection(Math.max(0, Math.min(offsetForPosition, pw9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                ((v2a) childAt).setLocked(z);
            } else if (childAt instanceof i2a) {
                ((i2a) childAt).setLocked(z);
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).setLocked(z);
            } else if (childAt instanceof hw9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, mn0 mn0Var, boolean z) {
        int i2;
        if (mn0Var == null) {
            return cn.M(2.0f);
        }
        if (z) {
            i2 = mn0Var.l;
        } else {
            i2 = mn0Var.m;
        }
        int size = mn0Var.k.size() - i2;
        return hd9.x(16.0f, Math.max(0, i - size), cn.M(2.0f));
    }

    public static int v4(mn0 mn0Var, mn0 mn0Var2) {
        ArrayList arrayList = mn0Var.k;
        int i = 0;
        if (mn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mn0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public final void A2() {
        L2();
        this.v3 = null;
        this.m4 = null;
        this.n4 = null;
        this.U3 = new ox9(this.z4);
        K4();
        this.U3.j();
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.Y();
        }
    }

    public final void A4(mn0 mn0Var, ld7 ld7Var) {
        int i;
        if (mn0Var == null) {
            return;
        }
        if (G3(mn0Var.b)) {
            ArrayList l3 = l3(mn0Var.b);
            ArrayList arrayList = mn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(ld7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                mn0Var.h.remove(i);
                if (l3 != null && i < l3.size()) {
                    l3.remove(i);
                }
            }
            if (mn0Var.h.isEmpty()) {
                B4(mn0Var);
                return;
            }
            int size = mn0Var.h.size();
            jtc jtcVar = this.j3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = mn0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
                mn0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                mn0Var.g = (ld7) mn0Var.h.get(0);
                mn0Var.h = null;
                jtcVar.O(true);
                x4(mn0Var);
                return;
            }
            jtcVar.O(true);
            x4(mn0Var);
            return;
        }
        B4(mn0Var);
    }

    public final boolean B3() {
        int i;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0 && i >= 0 && i < this.A4.size()) {
            return L4(i) instanceof wv9;
        }
        return false;
    }

    public final void B4(mn0 mn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.j3.O(true);
        }
    }

    public final boolean C2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            mn0 mn0Var = (mn0) arrayList.get(i);
            boolean z = mn0Var.i;
            ArrayList arrayList2 = mn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new v21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mn0 mn0Var2 = (mn0) arrayList.get(i3);
            ArrayList arrayList3 = mn0Var2.k;
            if (arrayList3.size() == 1 && (mn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mn0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void C4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                mn0 mn0Var = (mn0) arrayList.get(i);
                if (mn0Var.c > 0 && mn0Var.d > 0 && !J3(mn0Var.b)) {
                    int i2 = mn0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        mn0 mn0Var2 = (mn0) arrayList.get(i4);
                        int i5 = mn0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !J3(mn0Var2.b)) {
                            if (mn0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    mn0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        ld7 ld7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                mn0 mn0Var = (mn0) arrayList2.get(i);
                if ((mn0Var.b instanceof TL_iv.pageBlockDocument) && (ld7Var = mn0Var.g) != null && ld7Var.b() && (document2 = mn0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) mn0Var.b).document_id = document2.id;
                }
                for (ld7 ld7Var2 : W3(mn0Var)) {
                    if (ld7Var2.b() && (document = ld7Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(ld7Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean D3() {
        int i;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0 && C3(J4(i))) {
            return true;
        }
        return false;
    }

    public final void D4(String str) {
        ny9 ny9Var = this.y3;
        b2(ny9Var.p0, ny9Var.r0, ny9Var.s0, ny9Var.u0, str.split("\n", -1));
    }

    public final ArrayList E2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                if (ld7Var.b() && (document = ld7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(ld7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final ld7 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                ld7 ld7Var = new ld7();
                ld7Var.c = true;
                ld7Var.a = (byte) 2;
                ld7Var.h = X2;
                ld7Var.i = X2;
                return ld7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                ld7 ld7Var2 = new ld7();
                ld7Var2.d = true;
                ld7Var2.a = (byte) 2;
                ld7Var2.h = X22;
                return ld7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    ld7 ld7Var3 = new ld7();
                    ld7Var3.b = true;
                    ld7Var3.a = (byte) 2;
                    ld7Var3.h = X23;
                    ld7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) X23.attributes.get(i);
                            ld7Var3.j = tL_documentAttributeVideo.w;
                            ld7Var3.k = tL_documentAttributeVideo.h;
                            return ld7Var3;
                        }
                    }
                    return ld7Var3;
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
                            for (ld7 ld7Var4 : W3((mn0) this.w3.get(i3))) {
                                if (ld7Var4 != null && (photo = ld7Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = yz9.a;
                            synchronized (yz9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) yz9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    ld7 ld7Var5 = new ld7();
                    ld7Var5.a = (byte) 2;
                    ld7Var5.g = photo;
                    ld7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
                    if (y != null) {
                        ld7Var5.j = y.w;
                        ld7Var5.k = y.h;
                    }
                    return ld7Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList F2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                if (ld7Var.b() && (photo = ld7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ld7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(mn0 mn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 != null && mn0Var != null && (pageBlock = mn0Var.b) != null) {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock2 = mn0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock2);
                mn0Var.h = new ArrayList();
                if (l3 != null) {
                    for (int i = 0; i < l3.size(); i++) {
                        ld7 E4 = E4((TL_iv.PageBlock) l3.get(i));
                        ArrayList arrayList = mn0Var.h;
                        if (E4 == null) {
                            E4 = new ld7();
                        }
                        arrayList.add(E4);
                    }
                    return;
                }
                return;
            }
            ld7 E42 = E4(pageBlock2);
            if (E42 != null) {
                mn0Var.g = E42;
            }
        }
    }

    public final ArrayList G2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                    if (ld7Var.b() && (photo = ld7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(ld7Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList G4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mn0 mn0Var = (mn0) obj;
            boolean G3 = G3(mn0Var.b);
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (l3 != null) {
                    int size2 = l3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = l3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        ld7 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mn0Var.h = arrayList4;
                    arrayList2.add(mn0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(mn0Var);
            } else {
                ld7 E42 = E4(pageBlock);
                if (E42 != null) {
                    mn0Var.g = E42;
                    arrayList2.add(mn0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void H2() {
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = f0a.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, f0a.b(g), hashMap);
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.onContentChanged();
            yy9Var.Y();
        }
    }

    public final void H4(int i, int i2, int i3) {
        pw9 editText;
        if (i >= 0) {
            View m = this.i3.m(i);
            if (m instanceof v2a) {
                v2a v2aVar = (v2a) m;
                if (i2 == 1 && v2aVar.l()) {
                    editText = v2aVar.getAuthorEditText();
                } else {
                    editText = v2aVar.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof i2a) {
                i2a i2aVar = (i2a) m;
                pw9 m2 = i2aVar.m(i2);
                if (m2 == null) {
                    m2 = i2aVar.m(0);
                }
                if (m2 != null) {
                    m2.Q();
                    m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
                }
            } else if (m instanceof wv9) {
                pw9 captionEditText = ((wv9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final mn0 I2() {
        int i;
        mn0 J4;
        mn0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        ny9 ny9Var = this.y3;
        if (ny9Var != null && (i = ny9Var.p0) >= 0 && (J4 = J4(i)) != null) {
            return J4;
        }
        return null;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof lv9) {
                lv9 lv9Var = (lv9) childAt;
                lv9Var.b.a(lv9Var.a, new zj9(lv9Var, (byte) 4));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        ny9 ny9Var = this.y3;
        int i = ny9Var.p0;
        int i2 = ny9Var.r0;
        int i3 = ny9Var.s0;
        if (!b2(i, i2, i3, ny9Var.u0, new String[]{""})) {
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
                mn0 mn0Var = (mn0) arrayList3.get(max);
                if (mn0Var.t == 0 && arrayList.indexOf(mn0Var) >= 0) {
                    arrayList2.add(mn0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.x3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((mn0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                C2();
                b4();
                C4();
                ny9Var.e(false);
                this.j3.O(false);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                post(new vx9(this, (mn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final mn0 J4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                return (mn0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean K2() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            ny9Var.e(false);
            return true;
        } else if (this.t4 == null) {
            return false;
        } else {
            R2();
            return true;
        }
    }

    public final void K4() {
        ArrayList arrayList = this.w3;
        arrayList.clear();
        arrayList.add(new mn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null) {
            ny9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        for (d0a d0aVar : identityHashMap.values()) {
            d0aVar.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        for (zz9 zz9Var : identityHashMap2.values()) {
            zz9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        mn0 J4;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0 && i >= 0 && i < this.A4.size() && ny9Var.q0 == 1 && ny9Var.t0 == 1 && (J4 = J4(i)) != null && v2a.n(J4.b)) {
            return true;
        }
        return false;
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override
    public final boolean M1() {
        return this.e4;
    }

    public final int M2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (C3((mn0) arrayList.get(i3))) {
                i2++;
            } else if (((mn0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean M3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    mn0 mn0Var = (mn0) arrayList.get(i);
                    if (!mn0Var.i && !C3(mn0Var)) {
                        if (!mn0Var.k.isEmpty() || v2a.n(mn0Var.b)) {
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

    public final int[] M4() {
        int i;
        ArrayList arrayList = this.w3;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            int indexOf = arrayList.indexOf(J4(ny9Var.p0));
            int indexOf2 = arrayList.indexOf(J4(ny9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        mn0 V2 = V2();
        if (V2 != null) {
            i = arrayList.indexOf(V2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final pw9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (!(L4 instanceof dw9)) {
            return null;
        }
        return ((dw9) L4).getEditText();
    }

    public final boolean N3() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            int i = ny9Var.p0;
            int i2 = ny9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mn0 J4 = J4(i);
                    if (J4 != null) {
                        if (H3(J4.b)) {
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

    public final boolean N4() {
        int i;
        int i2;
        int i3;
        int i4;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            if (Q3()) {
                int i5 = ny9Var.p0;
                int i6 = ny9Var.q0;
                int i7 = ny9Var.t0;
                int i8 = ny9Var.r0;
                int i9 = ny9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    pw9 Z4 = Z4(i5, i10);
                    if (Z4 != null) {
                        int length = Z4.length();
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
            } else if (D3()) {
                pw9 N2 = N2(ny9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(ny9Var.r0, ny9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(ny9Var.r0, ny9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                pw9 x2 = x2(ny9Var.p0);
                if (x2 != null) {
                    int i11 = ny9Var.r0;
                    int i12 = ny9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), x2.length())) < Math.max(0, Math.min(Math.max(i11, i12), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i13 = ny9Var.p0;
                if (L3) {
                    pw9 t4 = t4(i13);
                    if (t4 != null) {
                        int i14 = ny9Var.r0;
                        int i15 = ny9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), t4.length())) < Math.max(0, Math.min(Math.max(i14, i15), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = ny9Var.s0;
                    int i17 = ny9Var.r0;
                    int i18 = ny9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.A4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            mn0 J4 = J4(i19);
                            if (J4 != null) {
                                if (J4.t == 0) {
                                    TL_iv.PageBlock pageBlock = J4.b;
                                    if (!F3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int m2 = m2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = m2;
                                }
                                if (Math.max(0, Math.min(i, m2)) < Math.max(0, Math.min(i2, m2))) {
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
    public final void O1() {
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.F();
        }
    }

    public final boolean O3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.O3(int, int, int, int, int):boolean");
    }

    public final int[] O4() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null) {
            int i = ny9Var.p0;
            int i2 = ny9Var.s0;
            if (i >= 0 && i2 >= 0) {
                mn0 J4 = J4(i);
                mn0 J42 = J4(i2);
                if (J4 != null && J42 != null) {
                    ArrayList arrayList = this.w3;
                    int indexOf = arrayList.indexOf(J4);
                    int indexOf2 = arrayList.indexOf(J42);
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
    public final void P1() {
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.T();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            pw9 Z4 = Z4(i2, i9);
            if (Z4 != null) {
                int length = Z4.length();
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
                } else if ((Z4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void P4(pw9 pw9Var) {
        pw9Var.g2 = this.u3;
        pw9Var.E(new gb2(this, (byte) 4));
    }

    @Override
    public final void Q1(vo9 vo9Var) {
        yy9 yy9Var = this.s3;
        if (yy9Var != null && vo9Var != null) {
            View view = vo9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.e4 = yy9Var.d(view.getHeight() + iArr[1]);
        }
    }

    public final boolean Q3() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            int i = ny9Var.p0;
            int i2 = ny9Var.s0;
            mn0 J4 = J4(i);
            if (i == i2 && J4 != null && (J4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q4(defpackage.i2a r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.Q4(i2a):void");
    }

    @Override
    public final void R1(vo9 vo9Var) {
        mn0 mn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (mn0Var != null) {
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            B4(mn0Var);
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            yy9 yy9Var = this.s3;
            if (yy9Var != null) {
                yy9Var.onContentChanged();
            }
        } else if (vo9Var != null) {
            View view = vo9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void R2() {
        if (this.M3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.M3 = false;
        this.N3 = false;
        this.O3 = null;
        this.P3 = null;
        d76 d76Var = this.u4;
        if (d76Var != null) {
            this.u4 = null;
            d76Var.v();
        }
        i2a i2aVar = this.t4;
        if (i2aVar != null) {
            LinkedHashSet linkedHashSet = i2aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                i2aVar.w.invalidate();
                i2aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ht htVar = cq7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((mn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = e3.size() + obj.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            px9.b((TL_iv.PageBlock) e3.get(i3), 1, obj);
        }
        if (obj.a > htVar.n0.f() || obj.b > htVar.o0.f() || obj.c > htVar.p0.f() || obj.d > htVar.q0.f() || obj.e > htVar.r0.f()) {
            return false;
        }
        return true;
    }

    public final v2a R4() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            int i = ny9Var.p0;
            int i2 = ny9Var.s0;
            mn0 J4 = J4(i);
            if (i == i2 && J4 != null && F3(J4.b)) {
                return z2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void S1(vo9 vo9Var) {
        int b;
        yrc G;
        mn0 mn0Var = null;
        if (vo9Var != null && (b = vo9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mn0) {
                mn0Var = (mn0) obj;
            }
        }
        this.d4 = mn0Var;
        this.e4 = false;
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.A();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (C3(J4(i))) {
                pw9 N2 = N2(i);
                if (N2 != null) {
                    return N2.getText();
                }
                return null;
            } else if (L3()) {
                pw9 t4 = t4(i);
                if (t4 != null) {
                    return t4.getText();
                }
                return null;
            } else {
                mn0 J4 = J4(i);
                if (J4 != null && F3(J4.b)) {
                    int m2 = m2(i);
                    if (hd9.y(i2, i4, m2, 0) < hd9.w(i2, i4, m2, 0)) {
                        v2a z2 = z2(i);
                        if (z2 != null) {
                            return z2.getEditText().getText();
                        }
                        return v2a.z(J4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock T4(defpackage.mn0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.T4(mn0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final pw9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return (pw9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                return ((v2a) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] U3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Y3.size();
            ArrayList arrayList = this.Y3;
            if (i2 < size) {
                int length = v2a.y(((mn0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, v2a.y(((mn0) this.Y3.get(size2)).b).length()};
            }
        }
    }

    public final boolean U4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.U4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean V1(mn0 mn0Var, mn0 mn0Var2, int i) {
        float f;
        if (F3(mn0Var.b)) {
            TL_iv.PageBlock pageBlock = mn0Var2.b;
            ArrayList arrayList = mn0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(mn0Var2);
                if (L1 instanceof v2a) {
                    pw9 editText = ((v2a) L1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = v2a.z(mn0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (H3(mn0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = s24.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        v2a.b(mn0Var.b, editText.getText());
                        mn0Var2.b = mn0Var.b;
                        mn0Var2.c = mn0Var.c;
                        mn0Var2.d = mn0Var.d;
                        mn0Var2.e = mn0Var.e;
                        mn0Var2.f = mn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mn0Var.k);
                        this.w3.remove(i - 1);
                        C2();
                        C4();
                        l5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final mn0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                if (v2aVar.getEditText().isFocused() || (v2aVar.l() && v2aVar.h.isFocused())) {
                    return v2aVar.getRow();
                }
            }
        }
        return null;
    }

    public final int V3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i3 < arrayList.size()) {
                mn0 mn0Var = (mn0) arrayList.get(i3);
                if (C3(mn0Var)) {
                    i2++;
                } else if (mn0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void V4(View view) {
        vo9 W;
        int b;
        if (view != null && this.k3 != null && this.n3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.j3.H(b) >= 0) {
            this.L3 = true;
            ny9 ny9Var = this.y3;
            if (ny9Var.w()) {
                ny9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.k3.s(W);
        }
    }

    public final void W1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.W1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final i2a W2() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return Z2((pw9) findFocus);
        }
        return null;
    }

    public final void W4(mn0 mn0Var, ld7 ld7Var, l17 l17Var) {
        float f;
        d0a d0aVar = (d0a) this.k4.remove(ld7Var);
        if (d0aVar != null) {
            d0aVar.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        zz9 zz9Var = (zz9) identityHashMap.remove(ld7Var);
        if (zz9Var != null) {
            zz9Var.a();
        }
        ld7Var.a = (byte) 1;
        ld7Var.f = 0.0f;
        zz9 zz9Var2 = new zz9(this.q3, l17Var, new xg8(this, ld7Var, mn0Var, (byte) 6));
        identityHashMap.put(ld7Var, zz9Var2);
        if (!zz9Var2.f && !zz9Var2.h && !zz9Var2.n) {
            zz9Var2.f = true;
            int i = l17Var.F;
            int i2 = l17Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(l17Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            bzc bzcVar = null;
            r8 = null;
            ArrayList arrayList = null;
            bzcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = l17Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                bzc bzcVar2 = new bzc();
                bzcVar2.a = 0L;
                bzcVar2.d = 0.0f;
                long j = 3000;
                bzcVar2.b = Math.min(3000L, l17Var.t);
                while (true) {
                    long j2 = bzcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            bzcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        bzcVar2.b = 3000L;
                        break;
                    }
                }
                bzcVar2.e = (float) j;
                bzcVar2.f = 1;
                bzcVar2.g = 0;
                bzcVar2.o = l17Var.I;
                bzcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                bzcVar2.r = j;
                bzcVar2.n = 30;
                bzcVar2.w = j;
                bzcVar2.B = l17Var.o;
                String str = l17Var.k;
                if (str != null) {
                    bzcVar2.C = str;
                    ArrayList arrayList2 = l17Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = l17Var.q;
                    }
                    bzcVar2.H = arrayList;
                } else {
                    bzcVar2.C = l17Var.j;
                    bzcVar2.H = l17Var.p;
                }
                bzcVar2.J = true;
                d17 d17Var = l17Var.A;
                if (d17Var != null) {
                    int i5 = d17Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * d17Var.e);
                    i2 = (int) (i2 * d17Var.f);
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
                    i7 = hd9.e(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = hd9.e(i8, 16.0f, 1) << 4;
                }
                bzcVar2.k = i7;
                bzcVar2.h = i7;
                bzcVar2.l = i8;
                bzcVar2.i = i8;
                bzcVar2.m = -1;
                bzcVar2.u = true;
                bzcVar2.c = 0L;
                bzcVar = bzcVar2;
            }
            zz9Var2.d = bzcVar;
            if (bzcVar != null && bzcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(mk4.B(4), "rich_anim_" + xwa.p() + ".mp4").getAbsolutePath();
                zz9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                qh7 qh7Var = new qh7(zz9Var2.a, tL_message, null, false, false);
                zz9Var2.c = qh7Var;
                qh7Var.r0 = zz9Var2.d;
                v28 f4 = v28.f(zz9Var2.a);
                f4.a(zz9Var2, v28.c2);
                f4.a(zz9Var2, v28.d2);
                f4.a(zz9Var2, v28.e2);
                MediaController.x().e0(zz9Var2.c, false, false, false);
                return;
            }
            zz9Var2.b();
        }
    }

    public final TLRPC.Document X2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.w3.size(); i3++) {
            for (ld7 ld7Var : W3((mn0) this.w3.get(i3))) {
                if (ld7Var != null && (document = ld7Var.h) != null && document.id == j) {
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
        HashMap hashMap = yz9.a;
        synchronized (yz9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) yz9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void X4(mn0 mn0Var, ld7 ld7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        d0a d0aVar = (d0a) identityHashMap.remove(ld7Var);
        if (d0aVar != null) {
            d0aVar.b();
        }
        d0a d0aVar2 = new d0a(this.q3, str, z, i, i2, i3, new my9(this, ld7Var, mn0Var));
        identityHashMap.put(ld7Var, d0aVar2);
        d0aVar2.d();
    }

    public final void Y1(mn0 mn0Var, l17 l17Var) {
        TL_iv.PageBlock pageblockvideo;
        az9 az9Var;
        if (mn0Var != null && I3(mn0Var.b)) {
            String str = l17Var.h;
            if (str == null) {
                str = l17Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                ld7 Z3 = Z3(l17Var, str2);
                boolean c = zz9.c(l17Var);
                if (!l17Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (G3(mn0Var.b)) {
                    l3(mn0Var.b).add(pageblockvideo);
                    ArrayList arrayList = mn0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        mn0Var.h = arrayList;
                    }
                    arrayList.add(Z3);
                } else {
                    ld7 ld7Var = mn0Var.g;
                    if (ld7Var != null && ld7Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = mn0Var.b.caption;
                        vv9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(mn0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        mn0Var.h = arrayList3;
                        arrayList3.add(mn0Var.g);
                        mn0Var.h.add(Z3);
                        mn0Var.g = null;
                        mn0Var.b = pageblockcollage;
                    } else {
                        mn0Var.b = pageblockvideo;
                        mn0Var.g = Z3;
                    }
                }
                this.j3.O(false);
                x4(mn0Var);
                if (c) {
                    W4(mn0Var, Z3, l17Var);
                    az9Var = this;
                } else {
                    az9Var = this;
                    az9Var.X4(mn0Var, Z3, str2, l17Var.b, l17Var.F, l17Var.G, l17Var.E);
                }
                ox9 ox9Var2 = az9Var.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                az9Var.s3.onContentChanged();
            }
        }
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (!mn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mn0 mn0Var2 = (mn0) arrayList.get(i5);
                    if (C3(mn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    if (!J3(pageBlock) || q3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable Y4(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            return ((v2a) L1).getEditText().getText();
        }
        return v2a.z(mn0Var.b);
    }

    public final void Z1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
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
            b3(arrayList4, richMessage.blocks, this.x3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    F4((mn0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.w3;
                int size = arrayList5.size();
                mn0 V2 = V2();
                if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
                    TL_iv.PageBlock pageBlock = V2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && v2a.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                b4();
                C4();
                this.j3.O(false);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                yy9 yy9Var = this.s3;
                if (yy9Var != null) {
                    yy9Var.onContentChanged();
                }
            }
        }
    }

    public final pw9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (!(L4 instanceof i2a)) {
            return null;
        }
        return ((i2a) L4).m(i2);
    }

    public final mn0 a2(mn0 mn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            mn0 mn0Var2 = (mn0) arrayList.get(i2);
            if (mn0Var2.t != 0) {
                return mn0Var2;
            }
            return null;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                v2aVar.f.L();
                v2aVar.h.L();
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).getEditText().L();
            }
        }
    }

    public final mn0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                mn0 mn0Var = (mn0) arrayList.get(i);
                if (!mn0Var.i) {
                    if (mn0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = mn0Var.b;
                        if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return mn0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean b2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.b2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                mn0 mn0Var = (mn0) arrayList.get(i);
                if (!mn0Var.k.isEmpty() && v2a.n(mn0Var.b)) {
                    long a = zv9.a();
                    TL_iv.RichText i2 = v2a.i(mn0Var.b);
                    if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                        this.x3.put(Long.valueOf(a), i2);
                    }
                    mn0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = mn0Var.b.text;
                    mn0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void c2() {
        v2a v2aVar;
        mn0 mn0Var;
        s2a s2aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof v2a) && (mn0Var = (v2aVar = (v2a) childAt).y) != null && (s2aVar = v2aVar.H) != null) {
                v2aVar.d(mn0Var, s2aVar, v2aVar.I);
            }
        }
    }

    public final void c4(mn0 mn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf < 0) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        mn0Var2.k.addAll(mn0Var.k);
        arrayList.add(indexOf + 1, mn0Var2);
        C4();
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        post(new vx9(this, mn0Var2, (byte) 24));
    }

    public final void c5() {
        boolean z;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i >= 0) {
                ArrayList arrayList = this.w3;
                if (i2 < arrayList.size() && i <= i2) {
                    ox9 ox9Var = this.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    if (M3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            mn0 mn0Var = (mn0) arrayList.get(i3);
                            boolean z2 = mn0Var.i;
                            ArrayList arrayList2 = mn0Var.k;
                            if (!z2 && !C3(mn0Var)) {
                                if (v2a.n(mn0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = mn0Var.b.text;
                                    mn0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    pl4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = zv9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            mn0 mn0Var2 = (mn0) arrayList.get(i4);
                            boolean z3 = mn0Var2.i;
                            ArrayList arrayList3 = mn0Var2.k;
                            if (!z3 && !C3(mn0Var2)) {
                                if (v2a.n(mn0Var2.b)) {
                                    long a2 = zv9.a();
                                    TL_iv.RichText i5 = v2a.i(mn0Var2.b);
                                    if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                        this.x3.put(Long.valueOf(a2), i5);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = mn0Var2.b.text;
                                    mn0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    C2();
                    b4();
                    C4();
                    ny9 ny9Var = this.y3;
                    if (ny9Var != null && ny9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mn0 mn0Var3 = (mn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    mn0 mn0Var4 = (mn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.j3.O(false);
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    if (z) {
                        post(new ig9(this, mn0Var3, mn0Var4, (byte) 8));
                    } else {
                        post(new vx9(this, mn0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        ny9 ny9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            mn0 mn0Var = (mn0) this.Y3.get(U3[0]);
            if (U3[0] != U32[0] && max != max2) {
                View L1 = L1(mn0Var);
                View L12 = L1(this.Y3.get(U32[0]));
                if ((L1 instanceof v2a) && (L12 instanceof v2a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        ny9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        ny9Var.W(i3, v2a.y(((mn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    v2a v2aVar = (v2a) L1;
                    int length = v2aVar.getEditText().length();
                    if (U3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!ny9Var.i0(v2aVar, 0, U3[1], length)) {
                        v2aVar.A();
                        return true;
                    }
                    ny9Var.a0(0, U32[1], (v2a) L12);
                    return true;
                }
            } else {
                View L13 = L1(mn0Var);
                if (L13 instanceof v2a) {
                    v2a v2aVar2 = (v2a) L13;
                    v2aVar2.A();
                    pw9 editText = v2aVar2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(U3[1], length2), Math.min(U32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList d3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        az9 az9Var;
        int i4;
        int i5;
        az9 az9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            mn0 mn0Var = (mn0) arrayList2.get(i6);
            boolean z3 = mn0Var.i;
            ArrayList arrayList3 = mn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mn0 mn0Var2 = (mn0) arrayList2.get(i7);
                    if (mn0Var2.k.size() <= i3 || ((Long) mn0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> d3 = this.d3(i6, i7, i3 + 1, true);
                if (d3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.x3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (d3.size() == 1 && (d3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (d3.get(0).text != null) {
                            textempty = d3.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = d3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (C3(mn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = mn0Var.c;
                if (i8 <= 0) {
                    O2(mn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    az9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        az9Var = this;
                    } else {
                        z2 = false;
                        az9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = az9Var.o2(i6, i8, i4, i5, z2, iArr);
                    az9Var2 = az9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = az9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) y50.g(1, arrayList))) {
                pl4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean d4(defpackage.mn0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.d4(mn0, boolean):boolean");
    }

    public final void d5(defpackage.mn0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.d5(mn0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mn0 mn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mn0 mn0Var2;
        mn0 mn0Var3;
        float f;
        mn0 mn0Var4;
        boolean z;
        mn0 mn0Var5;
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
                    mn0Var5 = (mn0) arrayList.get(U);
                } else {
                    mn0Var5 = null;
                }
                if (mn0Var5 != null) {
                    ArrayList arrayList3 = mn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    sr9 sr9Var = new sr9(this);
                    this.B4 = sr9Var;
                    sr9Var.a(null, null, null, this.r3, 1);
                    clf.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mn0 mn0Var6 = null;
                    mn0 mn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                mn0Var = (mn0) arrayList.get(U2);
                            } else {
                                mn0Var = null;
                            }
                            if (mn0Var != null) {
                                ArrayList arrayList4 = mn0Var.k;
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
                            mn0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int u4 = u4(i6, mn0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, mn0Var7, false);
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
                                int z3 = jz6.z(16.0f, getWidth(), M);
                                if (z3 - M2 > cn.M(8.0f)) {
                                    float floor = (float) Math.floor(xwa.U0 / 3.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(M2, u4 + f2, z3, f4 - u42);
                                    mn0Var2 = mn0Var6;
                                    mn0Var3 = mn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mn0Var2 = mn0Var6;
                            mn0Var3 = mn0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mn0Var2 = mn0Var6;
                            mn0Var3 = mn0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mn0Var4 = mn0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                mn0Var4 = mn0Var2;
                                z = z2;
                            }
                            if (mn0Var != null && mn0Var == this.d4) {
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
                            mn0Var7 = mn0Var;
                        } else {
                            mn0Var7 = mn0Var3;
                            f3 = f;
                            mn0Var4 = mn0Var2;
                        }
                        i7++;
                        mn0Var6 = mn0Var4;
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

    public final void e2() {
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
                mn0 mn0Var = (mn0) arrayList6.get(i8);
                ArrayList arrayList7 = mn0Var.j;
                ArrayList arrayList8 = mn0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (mn0Var.i) {
                    if (!arrayList.isEmpty()) {
                        pl4.v(1, arrayList);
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
                        arrayList7.add((zv9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, mn0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (mn0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(zv9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && J3(mn0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(mn0Var.a));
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
                    if (C3(mn0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) mn0Var.b).open;
                        zv9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (v2a.n(mn0Var.b)) {
                        zv9.a();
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

    public final ArrayList e3() {
        return d3(0, this.w3.size(), 0, false);
    }

    public final boolean e4(defpackage.mn0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.e4(mn0, boolean):boolean");
    }

    public final boolean e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.e5():boolean");
    }

    public final void f2(qh7 qh7Var) {
        TLRPC.Document I0;
        String str;
        if (qh7Var != null && (I0 = qh7Var.I0()) != null) {
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            mn0 mn0Var = new mn0(pageblockaudio, 0, 0);
            ld7 ld7Var = new ld7();
            mn0Var.g = ld7Var;
            ld7Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = qh7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                ld7 ld7Var2 = mn0Var.g;
                ld7Var2.i = I0;
                ld7Var2.e = str;
                ld7Var2.a = (byte) 1;
                ld7Var2.f = 0.0f;
            } else {
                ld7Var.h = I0;
                ld7Var.i = I0;
                ld7Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            z3(mn0Var);
            if (z) {
                ld7 ld7Var3 = mn0Var.g;
                String str2 = ld7Var3.e;
                IdentityHashMap identityHashMap = this.k4;
                d0a d0aVar = (d0a) identityHashMap.remove(ld7Var3);
                if (d0aVar != null) {
                    d0aVar.b();
                }
                d0a d0aVar2 = new d0a(this.q3, str2, I0, new ly9(this, ld7Var3, mn0Var));
                identityHashMap.put(ld7Var3, d0aVar2);
                d0aVar2.d();
            }
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final boolean f3() {
        mn0 mn0Var;
        ArrayList arrayList = this.w3;
        if (arrayList.isEmpty()) {
            mn0Var = null;
        } else {
            mn0Var = (mn0) y50.g(1, arrayList);
        }
        if (mn0Var != null && !J3(mn0Var.b) && !mn0Var.i && !C3(mn0Var) && !P2(mn0Var.b)) {
            if (!(L1(mn0Var) instanceof v2a)) {
                return false;
            }
            j3(mn0Var);
            return true;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mn0Var2);
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        post(new vx9(this, mn0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.h();
        }
        this.s3.y();
        y4();
    }

    public final boolean f5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.f5(android.view.View, float, float):boolean");
    }

    public final void g2(String str) {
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
            h2(tL_document, str);
        }
    }

    public final void g3(mn0 mn0Var, boolean z) {
        int i;
        View L1 = L1(mn0Var);
        if (L1 instanceof a2a) {
            pw9 pw9Var = ((a2a) L1).r;
            pw9Var.P();
            if (z) {
                i = pw9Var.length();
            } else {
                i = 0;
            }
            pw9Var.setSelection(i);
            return;
        }
        h3(mn0Var, z);
    }

    public final void g4() {
        int length;
        int y;
        int w;
        int length2;
        int y2;
        int w2;
        int length3;
        int y3;
        int w3;
        int length4;
        int y4;
        int w4;
        pw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        ny9 ny9Var = this.y3;
        if (Q3) {
            int i = ny9Var.p0;
            int i2 = ny9Var.q0;
            if (i2 == ny9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = hd9.y(ny9Var.r0, ny9Var.u0, (length5 = Z4.length()), 0)) < (w5 = hd9.w(ny9Var.r0, ny9Var.u0, length5, 0))) {
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                if (x2a.h(Z4.getText(), y5, w5)) {
                    x2a.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                Z4.D();
            }
        } else if (D3()) {
            int i3 = ny9Var.p0;
            pw9 N2 = N2(i3);
            if (N2 != null && (y4 = hd9.y(ny9Var.r0, ny9Var.u0, (length4 = N2.length()), 0)) < (w4 = hd9.w(ny9Var.r0, ny9Var.u0, length4, 0))) {
                ox9 ox9Var3 = this.U3;
                if (ox9Var3 != null) {
                    ox9Var3.d();
                }
                if (x2a.h(N2.getText(), y4, w4)) {
                    x2a.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    ox9 ox9Var4 = this.U3;
                    if (ox9Var4 != null) {
                        ox9Var4.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                N2.D();
            }
        } else if (B3()) {
            int i4 = ny9Var.p0;
            pw9 x2 = x2(i4);
            if (x2 != null && (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = x2.length()), 0)) < (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                ox9 ox9Var5 = this.U3;
                if (ox9Var5 != null) {
                    ox9Var5.d();
                }
                if (x2a.h(x2.getText(), y3, w3)) {
                    x2a.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    ox9 ox9Var6 = this.U3;
                    if (ox9Var6 != null) {
                        ox9Var6.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                x2.D();
            }
        } else if (L3()) {
            int i5 = ny9Var.p0;
            pw9 t4 = t4(i5);
            if (t4 != null && (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = t4.length()), 0)) < (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                ox9 ox9Var7 = this.U3;
                if (ox9Var7 != null) {
                    ox9Var7.d();
                }
                if (x2a.h(t4.getText(), y2, w2)) {
                    x2a.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    ox9 ox9Var8 = this.U3;
                    if (ox9Var8 != null) {
                        ox9Var8.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t4.D();
            }
        } else {
            v2a R4 = R4();
            if (R4 == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                return;
            }
            ox9 ox9Var9 = this.U3;
            if (ox9Var9 != null) {
                ox9Var9.d();
            }
            if (x2a.h(R4.getEditText().getText(), y, w)) {
                x2a.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                ox9 ox9Var10 = this.U3;
                if (ox9Var10 != null) {
                    ox9Var10.h();
                }
                y4();
            }
            pw9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            R4.getEditText().D();
        }
    }

    public final void g5(mn0 mn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.w3;
            if (arrayList.indexOf(mn0Var2) >= 0 && !C3(mn0Var2) && !mn0Var2.i) {
                TL_iv.PageBlock pageBlock2 = mn0Var2.b;
                if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
                    v2a z22 = z2(arrayList.indexOf(mn0Var2));
                    if (z22 != null) {
                        z3 = z22.getEditText().getText();
                    } else {
                        z3 = v2a.z(mn0Var2.b);
                    }
                    v2a.b(pageBlock, z3);
                    TL_iv.RichText i3 = v2a.i(mn0Var2.b);
                    if (i3 != null && v2a.i(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                        }
                    }
                }
                d5(mn0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public pw9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return (pw9) findFocus;
        }
        return null;
    }

    public pz9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public f5c getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            mn0 mn0Var = new mn0(pageblockdocument, 0, 0);
            ld7 ld7Var = new ld7();
            mn0Var.g = ld7Var;
            ld7Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && bs1.t(str)) {
                    ld7 ld7Var2 = mn0Var.g;
                    ld7Var2.h = document;
                    ld7Var2.e = str;
                    ld7Var2.a = (byte) 1;
                    ld7Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                ld7Var.h = document;
                ld7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            z3(mn0Var);
            if (z) {
                ld7 ld7Var3 = mn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                d0a d0aVar = (d0a) identityHashMap.remove(ld7Var3);
                if (d0aVar != null) {
                    d0aVar.b();
                }
                d0a d0aVar2 = new d0a(this.q3, str, document, new ky9(this, ld7Var3, mn0Var, str));
                identityHashMap.put(ld7Var3, d0aVar2);
                d0aVar2.d();
            }
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(mn0 mn0Var, boolean z) {
        View L1 = L1(mn0Var);
        if (L1 instanceof i2a) {
            i2a i2aVar = (i2a) L1;
            pw9 pw9Var = i2aVar.r;
            f2c f2cVar = i2aVar.J;
            if (f2cVar != null) {
                if (!z) {
                    pw9Var.P();
                    pw9Var.setSelection(0);
                    return;
                } else if (!f2cVar.g.isEmpty()) {
                    l2a m = i2aVar.w.m((TL_iv.pageTableCell) y50.g(1, i2aVar.J.g));
                    if (m != null) {
                        pw9 pw9Var2 = m.a;
                        pw9Var2.P();
                        pw9Var2.setSelection(pw9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (L1 instanceof v2a)) {
            v2a v2aVar = (v2a) L1;
            if (v2aVar.l()) {
                v2aVar.f();
                return;
            }
        }
        pw9 X3 = X3(L1);
        if (X3 == null) {
            i3(mn0Var);
            return;
        }
        X3.P();
        if (z) {
            X3.setSelection(X3.length());
        }
    }

    public final void h4(int i) {
        int i2;
        ox9 ox9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int y;
        int w;
        boolean z2;
        int i7;
        int length2;
        int y2;
        int w2;
        boolean z3;
        int i8;
        int length3;
        int y3;
        int w3;
        boolean z4;
        int i9;
        ox9 ox9Var2;
        int i10;
        int i11;
        int i12;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            boolean Q3 = Q3();
            yy9 yy9Var = this.s3;
            int i13 = 0;
            if (Q3) {
                int i14 = ny9Var.p0;
                int i15 = ny9Var.q0;
                int i16 = ny9Var.t0;
                int i17 = ny9Var.r0;
                int i18 = ny9Var.u0;
                boolean P3 = P3(i, i14, i15, i17, i16, i18);
                if (!P3) {
                    i9 = B2(i);
                } else {
                    i9 = 0;
                }
                ox9 ox9Var3 = this.U3;
                if (ox9Var3 != null) {
                    ox9Var3.d();
                }
                this.T3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    pw9 Z4 = Z4(i14, i19);
                    if (Z4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = Z4.length();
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
                            if (!P3) {
                                if (i9 != 0) {
                                    Z4.b(i9, max, max2);
                                }
                                Z4.a(i, max, max2);
                            } else {
                                Z4.b(i, max, max2);
                            }
                            Z4.f();
                            Z4.requestLayout();
                            p4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.T3 = false;
                if (z5 && (ox9Var2 = this.U3) != null) {
                    ox9Var2.h();
                }
                yy9Var.y();
                if (z5) {
                    y4();
                }
            } else if (D3()) {
                int i21 = ny9Var.p0;
                pw9 N2 = N2(i21);
                if (N2 != null && (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = N2.length()), 0)) < (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                    if ((N2.c(y3, w3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ox9 ox9Var4 = this.U3;
                    if (ox9Var4 != null) {
                        ox9Var4.d();
                    }
                    this.T3 = true;
                    if (z4) {
                        int B2 = B2(i);
                        if (B2 != 0) {
                            N2.b(B2, y3, w3);
                        }
                        N2.a(i, y3, w3);
                    } else {
                        N2.b(i, y3, w3);
                    }
                    this.T3 = false;
                    n4(i21);
                    N2.f();
                    N2.requestLayout();
                    ox9 ox9Var5 = this.U3;
                    if (ox9Var5 != null) {
                        ox9Var5.h();
                    }
                    yy9Var.y();
                    y4();
                }
            } else if (B3()) {
                int i22 = ny9Var.p0;
                pw9 x2 = x2(i22);
                if (x2 != null && (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = x2.length()), 0)) < (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                    if ((x2.c(y2, w2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = B2(i);
                    } else {
                        i8 = 0;
                    }
                    ox9 ox9Var6 = this.U3;
                    if (ox9Var6 != null) {
                        ox9Var6.d();
                    }
                    this.T3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            x2.b(i8, y2, w2);
                        }
                        x2.a(i, y2, w2);
                    } else {
                        x2.b(i, y2, w2);
                    }
                    x2.f();
                    x2.requestLayout();
                    m4(i22);
                    this.T3 = false;
                    ox9 ox9Var7 = this.U3;
                    if (ox9Var7 != null) {
                        ox9Var7.h();
                    }
                    yy9Var.y();
                    y4();
                }
            } else {
                boolean L3 = L3();
                int i23 = ny9Var.p0;
                if (L3) {
                    pw9 t4 = t4(i23);
                    if (t4 != null && (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = t4.length()), 0)) < (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                        if ((t4.c(y, w) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = B2(i);
                        } else {
                            i7 = 0;
                        }
                        ox9 ox9Var8 = this.U3;
                        if (ox9Var8 != null) {
                            ox9Var8.d();
                        }
                        this.T3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                t4.b(i7, y, w);
                            }
                            t4.a(i, y, w);
                        } else {
                            t4.b(i, y, w);
                        }
                        t4.f();
                        t4.requestLayout();
                        o4(i23);
                        this.T3 = false;
                        ox9 ox9Var9 = this.U3;
                        if (ox9Var9 != null) {
                            ox9Var9.h();
                        }
                        yy9Var.y();
                        y4();
                        return;
                    }
                    return;
                }
                int i24 = ny9Var.s0;
                int i25 = ny9Var.r0;
                int i26 = ny9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.A4.size()) {
                    int i27 = i;
                    boolean O3 = O3(i27, i23, i25, i24, i26);
                    boolean z6 = !O3;
                    if (!O3) {
                        i2 = B2(i27);
                    } else {
                        i2 = 0;
                    }
                    ox9 ox9Var10 = this.U3;
                    if (ox9Var10 != null) {
                        ox9Var10.d();
                    }
                    this.T3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        mn0 J4 = J4(i28);
                        if (J4 != null) {
                            TL_iv.PageBlock pageBlock = J4.b;
                            if (F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int m2 = m2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = m2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, m2));
                                int max4 = Math.max(i13, Math.min(i5, m2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    v2a z22 = z2(i28);
                                    if (z22 != null) {
                                        ev4 styleDelegate = z22.getStyleDelegate();
                                        if (!O3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        z22.getEditText().f();
                                        z22.getEditText().requestLayout();
                                        z22.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(v2a.z(J4.b));
                                        if (!O3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            x2a.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        x2a.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        v2a.b(J4.b, spannableStringBuilder);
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
                    if (z8 && (ox9Var = this.U3) != null) {
                        ox9Var.h();
                    }
                    yy9Var.y();
                    if (z8) {
                        y4();
                    }
                }
            }
        }
    }

    public final void h5(mn0 mn0Var, TL_iv.PageBlock pageBlock) {
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 == null) {
            return;
        }
        g5(mn0Var2, pageBlock, mn0Var2.c, mn0Var2.d, mn0Var2.e, mn0Var2.f);
    }

    public final void i2(Uri uri) {
        boolean contains;
        if (uri != null) {
            mn0 mn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                rk4.g(e, true);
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
            Utilities.e.b(new ie5(this, uri, z, str2, i, mn0Var));
        }
    }

    public final void i3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            ((v2a) L1).A();
        } else if (L1 instanceof dw9) {
            ((dw9) L1).d.P();
        }
    }

    public final void i4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.i4(android.view.View):void");
    }

    public final void i5(mn0 mn0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(mn0Var2, mn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mn0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, mn0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = mn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && mn0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        g5(mn0Var2, pageBlock, max, i2, z, z2);
    }

    public final void j2(l17 l17Var) {
        TL_iv.PageBlock pageblockvideo;
        az9 az9Var;
        String str = l17Var.h;
        if (str == null) {
            str = l17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        boolean c = zz9.c(l17Var);
        if (!l17Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        mn0 mn0Var = new mn0(pageblockvideo, 0, 0);
        mn0Var.g = Z3(l17Var, str2);
        z3(mn0Var);
        ld7 ld7Var = mn0Var.g;
        if (c) {
            W4(mn0Var, ld7Var, l17Var);
            az9Var = this;
        } else {
            az9Var = this;
            az9Var.X4(mn0Var, ld7Var, str2, l17Var.b, l17Var.F, l17Var.G, l17Var.E);
        }
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        az9Var.s3.onContentChanged();
    }

    public final void j3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            v2a v2aVar = (v2a) L1;
            v2aVar.A();
            pw9 editText = v2aVar.getEditText();
            editText.setSelection(editText.length());
        } else if (L1 instanceof dw9) {
            dw9 dw9Var = (dw9) L1;
            dw9Var.d.P();
            pw9 editText2 = dw9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void j4() {
        int length;
        int y;
        int w;
        int length2;
        int y2;
        int w2;
        int length3;
        int y3;
        int w3;
        int length4;
        int y4;
        int w4;
        pw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        yy9 yy9Var = this.s3;
        ny9 ny9Var = this.y3;
        if (Q3) {
            int i = ny9Var.p0;
            int i2 = ny9Var.q0;
            if (i2 == ny9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = hd9.y(ny9Var.r0, ny9Var.u0, (length5 = Z4.length()), 0)) < (w5 = hd9.w(ny9Var.r0, ny9Var.u0, length5, 0))) {
                boolean h = x2a.h(Z4.getText(), y5, w5);
                ox9 ox9Var = this.U3;
                if (h) {
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    x2a.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    yy9Var.y();
                    y4();
                    return;
                }
                if (ox9Var != null) {
                    ox9Var.d();
                }
                if (x2a.g(Z4.getText(), y5, w5)) {
                    x2a.m(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    ox9 ox9Var3 = this.U3;
                    if (ox9Var3 != null) {
                        ox9Var3.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                t3(false);
                P4(Z4);
            }
        } else if (D3()) {
            int i3 = ny9Var.p0;
            pw9 N2 = N2(i3);
            if (N2 != null && (y4 = hd9.y(ny9Var.r0, ny9Var.u0, (length4 = N2.length()), 0)) < (w4 = hd9.w(ny9Var.r0, ny9Var.u0, length4, 0))) {
                boolean h2 = x2a.h(N2.getText(), y4, w4);
                ox9 ox9Var4 = this.U3;
                if (h2) {
                    if (ox9Var4 != null) {
                        ox9Var4.d();
                    }
                    x2a.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    ox9 ox9Var5 = this.U3;
                    if (ox9Var5 != null) {
                        ox9Var5.h();
                    }
                    yy9Var.y();
                    y4();
                    return;
                }
                if (ox9Var4 != null) {
                    ox9Var4.d();
                }
                if (x2a.g(N2.getText(), y4, w4)) {
                    x2a.m(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    ox9 ox9Var6 = this.U3;
                    if (ox9Var6 != null) {
                        ox9Var6.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                t3(false);
                P4(N2);
            }
        } else if (B3()) {
            int i4 = ny9Var.p0;
            pw9 x2 = x2(i4);
            if (x2 != null && (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = x2.length()), 0)) < (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                boolean h3 = x2a.h(x2.getText(), y3, w3);
                ox9 ox9Var7 = this.U3;
                if (h3) {
                    if (ox9Var7 != null) {
                        ox9Var7.d();
                    }
                    x2a.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    ox9 ox9Var8 = this.U3;
                    if (ox9Var8 != null) {
                        ox9Var8.h();
                    }
                    yy9Var.y();
                    y4();
                    return;
                }
                if (ox9Var7 != null) {
                    ox9Var7.d();
                }
                if (x2a.g(x2.getText(), y3, w3)) {
                    x2a.m(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    ox9 ox9Var9 = this.U3;
                    if (ox9Var9 != null) {
                        ox9Var9.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                t3(false);
                P4(x2);
            }
        } else if (L3()) {
            int i5 = ny9Var.p0;
            pw9 t4 = t4(i5);
            if (t4 != null && (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = t4.length()), 0)) < (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                boolean h4 = x2a.h(t4.getText(), y2, w2);
                ox9 ox9Var10 = this.U3;
                if (h4) {
                    if (ox9Var10 != null) {
                        ox9Var10.d();
                    }
                    x2a.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    ox9 ox9Var11 = this.U3;
                    if (ox9Var11 != null) {
                        ox9Var11.h();
                    }
                    yy9Var.y();
                    y4();
                    return;
                }
                if (ox9Var10 != null) {
                    ox9Var10.d();
                }
                if (x2a.g(t4.getText(), y2, w2)) {
                    x2a.m(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    ox9 ox9Var12 = this.U3;
                    if (ox9Var12 != null) {
                        ox9Var12.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t3(false);
                P4(t4);
            }
        } else {
            v2a R4 = R4();
            if (R4 == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = x2a.h(R4.getEditText().getText(), y, w);
            ox9 ox9Var13 = this.U3;
            if (h5) {
                if (ox9Var13 != null) {
                    ox9Var13.d();
                }
                x2a.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                ox9 ox9Var14 = this.U3;
                if (ox9Var14 != null) {
                    ox9Var14.h();
                }
                yy9Var.y();
                y4();
                return;
            }
            if (ox9Var13 != null) {
                ox9Var13.d();
            }
            if (x2a.g(R4.getEditText().getText(), y, w)) {
                x2a.m(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                ox9 ox9Var15 = this.U3;
                if (ox9Var15 != null) {
                    ox9Var15.h();
                }
                y4();
            }
            pw9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            t3(false);
            P4(R4.getEditText());
        }
    }

    public final mn0 j5() {
        ny9 ny9Var;
        int i;
        mn0 V2 = V2();
        if (V2 == null && (ny9Var = this.y3) != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0) {
            return J4(i);
        }
        return V2;
    }

    public final void k2(i2a i2aVar) {
        i2a i2aVar2 = this.t4;
        if (i2aVar2 != null && i2aVar2 != i2aVar) {
            LinkedHashSet linkedHashSet = i2aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                i2aVar2.w.invalidate();
                i2aVar2.v();
            }
        }
        this.t4 = i2aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        i2aVar.setCellSelectionListener(this.x4);
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            ny9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            v2a v2aVar = (v2a) L1;
            v2aVar.A();
            v2aVar.getEditText().setSelection(0);
        } else if (L1 instanceof dw9) {
            dw9 dw9Var = (dw9) L1;
            dw9Var.d.P();
            dw9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        pw9 editText;
        Runnable rx9Var;
        int length;
        final int y;
        final int w;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            if (Q3()) {
                int i = ny9Var.p0;
                int i2 = ny9Var.q0;
                if (i2 == ny9Var.t0) {
                    editText = Z4(i, i2);
                    rx9Var = new yx9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (D3()) {
                int i3 = ny9Var.p0;
                editText = N2(i3);
                rx9Var = new qx9(this, i3, (byte) 0);
            } else if (B3()) {
                int i4 = ny9Var.p0;
                editText = x2(i4);
                rx9Var = new qx9(this, i4, (byte) 1);
            } else if (L3()) {
                int i5 = ny9Var.p0;
                editText = t4(i5);
                rx9Var = new qx9(this, i5, (byte) 2);
            } else {
                v2a R4 = R4();
                if (R4 != null) {
                    editText = R4.getEditText();
                    rx9Var = new rx9(R4, (byte) 0);
                } else {
                    return;
                }
            }
            final pw9 pw9Var = editText;
            final Runnable runnable = rx9Var;
            if (pw9Var != null && (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = pw9Var.length()), 0)) <= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                Editable text = pw9Var.getText();
                int i6 = yy6.h;
                String str = null;
                if (text != null) {
                    yy6[] yy6VarArr = (yy6[]) text.getSpans(y, w, yy6.class);
                    if (yy6VarArr.length > 0) {
                        str = yy6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = pw9Var.getText().subSequence(y, w).toString();
                }
                final float M = cn.M(xwa.S0 + 4);
                int i7 = d7c.A6;
                z6c z6cVar = this.r3;
                final int u0 = d7c.u0(i7, z6cVar);
                ob2.o0(getContext(), str, new cxc() {
                    @Override
                    public final void a(Object obj) {
                        yy6 a;
                        String str2 = (String) obj;
                        az9 az9Var = az9.this;
                        az9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = yy6.a(str2, u0, M)) == null) {
                            return;
                        }
                        ox9 ox9Var = az9Var.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                        }
                        ny9 ny9Var2 = az9Var.y3;
                        if (ny9Var2 != null) {
                            ny9Var2.e(false);
                        }
                        pw9 pw9Var2 = pw9Var;
                        pw9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = pw9Var2.getText();
                        int max = Math.max(0, Math.min(y, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                        runnable.run();
                        ox9 ox9Var2 = az9Var.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                        }
                        az9Var.s3.onContentChanged();
                        int min = Math.min(max + 1, pw9Var2.length());
                        pw9Var2.P();
                        az9Var.post(new cy9(pw9Var2, min, (byte) 3));
                    }
                }, z6cVar);
            }
        }
    }

    public final void k5(float f, float f2) {
        TL_iv.pageTableCell o;
        i2a i2aVar = this.t4;
        if (this.M3 && i2aVar != null && this.I3 == i2aVar && (o = i2aVar.o((int) ((f - i2aVar.getLeft()) - getLeft()), (int) ((f2 - i2aVar.getTop()) - getTop()))) != null && o != this.P3) {
            this.P3 = o;
            i2aVar.y(this.O3, o);
        }
    }

    public final ry9 l2() {
        int i;
        int i2;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && !L3()) {
            mn0 J4 = J4(ny9Var.p0);
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(J4);
            int indexOf2 = arrayList.indexOf(J4(ny9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    mn0 mn0Var = (mn0) arrayList.get(i3);
                    if (mn0Var.i || C3(mn0Var)) {
                        return null;
                    }
                }
                return new ry9(this, i, i2, ny9Var.r0, ny9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void l4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.l4():void");
    }

    public final void l5() {
        v2a v2aVar;
        mn0 mn0Var;
        s2a s2aVar;
        eo9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof v2a) && (mn0Var = (v2aVar = (v2a) childAt).y) != null && (s2aVar = v2aVar.H) != null) {
                v2aVar.d(mn0Var, s2aVar, v2aVar.I);
            }
        }
        post(new wx9(this, itemAnimator, (byte) 0));
    }

    public final int m2(int i) {
        pw9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        v2a z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        mn0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return v2a.y(J4.b).length();
    }

    public final boolean m3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.m3(android.view.KeyEvent):boolean");
    }

    public final void m4(int i) {
        View L4 = L4(i);
        if (L4 instanceof wv9) {
            ((wv9) L4).b();
        }
    }

    public final void m5(mn0 mn0Var, String str) {
        mn0 mn0Var2;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    ox9 ox9Var = this.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    v2a z2 = z2(this.w3.indexOf(mn0Var));
                    if (z2 != null && (mn0Var2 = z2.y) != null) {
                        z2.J(mn0Var2.b, true);
                        z2.L = null;
                        z2.B();
                    }
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage n2() {
        if (p3()) {
            ArrayList<TL_iv.PageBlock> e3 = e3();
            if (e3.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = e3;
            richMessage.photos = G2();
            richMessage.documents = D2();
            return richMessage;
        }
        return null;
    }

    public final boolean n3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.n3(android.view.MotionEvent):boolean");
    }

    public final void n4(int i) {
        mn0 J4 = J4(i);
        pw9 N2 = N2(i);
        if (C3(J4) && N2 != null) {
            ((TL_iv.pageBlockDetails) J4.b).title = x2a.f(N2.getText());
        }
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mn0 mn0Var;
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
            az9 az9Var = this;
            ArrayList arrayList2 = az9Var.w3;
            mn0 mn0Var2 = (mn0) arrayList2.get(i9);
            if (mn0Var2.k.size() > i8 || (i5 = mn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (mn0Var2.d > 0) {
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
            boolean J3 = J3(mn0Var2.b);
            if (!J3) {
                TL_iv.PageBlock pageBlock = mn0Var2.b;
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
            if (J3) {
                O2(mn0Var2, arrayList3);
            }
            while (i11 < i7) {
                mn0 mn0Var3 = (mn0) arrayList2.get(i11);
                if (mn0Var3.k.size() > i8) {
                    break;
                }
                mn0Var = mn0Var2;
                int i12 = mn0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (J3(mn0Var3.b)) {
                            O2(mn0Var3, arrayList3);
                            i11++;
                            mn0Var2 = mn0Var;
                        }
                    } else {
                        if (mn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        az9 az9Var2 = az9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = az9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        az9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mn0Var2 = mn0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mn0Var = mn0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!J3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = bs1.o(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = mn0Var.e;
                    tL_pageListOrderedItemText.checked = mn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = mn0Var.e;
                    tL_pageListItemText.checked = mn0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!J3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = bs1.o(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = mn0Var.e;
                        tL_pageListOrderedItemBlocks.checked = mn0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = mn0Var.e;
                        tL_pageListItemBlocks.checked = mn0Var.f;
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

    public final boolean o3(defpackage.i2a r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.o3(i2a, int, int):boolean");
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof v2a) {
            ((v2a) L4).v();
        }
    }

    public final void o5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.o5(java.lang.CharSequence):void");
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
                    post(new qx9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        pw9 editText;
        int length;
        int y;
        int w;
        Editable text;
        oz9[] oz9VarArr;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && ny9Var.p0 == ny9Var.s0) {
            if (Q3()) {
                int i = ny9Var.p0;
                int i2 = ny9Var.q0;
                if (i2 == ny9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = editText.length()), 0)) < (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (oz9 oz9Var : (oz9[]) text.getSpans(y, w, oz9.class)) {
                                if (text.getSpanStart(oz9Var) >= w || text.getSpanEnd(oz9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(ny9Var.p0);
                } else if (B3()) {
                    editText = x2(ny9Var.p0);
                } else if (L3()) {
                    editText = t4(ny9Var.p0);
                } else {
                    v2a R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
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

    public final boolean p3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.p3():boolean");
    }

    public final void p4(int i, int i2) {
        l2a m;
        View L4 = L4(i);
        if (L4 instanceof i2a) {
            i2a i2aVar = (i2a) L4;
            if (i2 == 0) {
                i2aVar.w();
                return;
            }
            TL_iv.pageTableCell h = i2aVar.h(i2);
            if (h != null && (m = i2aVar.getGrid().m(h)) != null) {
                f2c.d(h, m.a.getText());
            }
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((mn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(mn0 mn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mn0Var != null && (indexOf = (arrayList = this.w3).indexOf(mn0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            mn0 mn0Var2 = (mn0) arrayList.get(indexOf);
            if (mn0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = mn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((mn0) arrayList.get(indexOf - 1)).c < mn0Var2.c) {
                return false;
            }
            if (u3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (ld7 ld7Var : W3((mn0) arrayList.get(i))) {
                if (ld7Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(pw9 pw9Var) {
        if (pw9Var == null) {
            return;
        }
        pw9Var.g2 = this.u3;
        pw9Var.setInlineButtonContext(this.q3);
        pw9Var.setInlineButtonClickListener(new ay9(this));
    }

    public final boolean s2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size() && J3(((mn0) arrayList.get(i)).b) && ((mn0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                v2aVar.f.m();
                v2aVar.h.m();
            } else if (childAt instanceof i2a) {
                i2a i2aVar = (i2a) childAt;
                k2a k2aVar = i2aVar.w;
                i2aVar.r.m();
                for (int i2 = 0; i2 < k2aVar.getChildCount(); i2++) {
                    View childAt2 = k2aVar.getChildAt(i2);
                    if (childAt2 instanceof l2a) {
                        ((l2a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof v2a) || (layout = ((v2a) L4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.u3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.c4 = z;
    }

    public void setFileRefParentObject(qh7 qh7Var) {
        this.t3 = qh7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, f0a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((mn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((mn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        ny9 ny9Var = this.y3;
        if (ny9Var != null) {
            if (z) {
                ny9Var.e(false);
            } else {
                cn.r(ny9Var.m0);
                ny9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final pw9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof v2a) {
            return ((v2a) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(mn0 mn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mn0Var == null || (indexOf = (arrayList = this.w3).indexOf(mn0Var)) < 0 || mn0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((mn0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean u3(int i) {
        if (((mn0) this.w3.get(i)).c + 1 <= cq7.w1(this.q3).r4.p0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean v2() {
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            if (ox9Var.e || !ox9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        boolean z3;
        mn0 mn0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                mn0 mn0Var2 = (mn0) arrayList.get(i);
                if (z) {
                    if (mn0Var2.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (mn0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = mn0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || s2(i)) && u3(i)) {
                        if (i > 0) {
                            mn0Var = (mn0) arrayList.get(i - 1);
                        } else {
                            mn0Var = null;
                        }
                        if (z3) {
                            mn0Var2.c = 1;
                            if (mn0Var != null && mn0Var.d > 0) {
                                i3 = 1;
                            }
                            mn0Var2.d = i3;
                            return true;
                        }
                        mn0Var2.c = mn0Var.c;
                        if (mn0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        mn0Var2.d = i2;
                        mn0Var2.e = false;
                        mn0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mn0) arrayList.get(i - 1)).c >= mn0Var2.c)) && u3(i)) {
                    mn0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(mn0 mn0Var, ld7 ld7Var) {
        yy9 yy9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (ld7Var == null) {
            for (ld7 ld7Var2 : W3(mn0Var)) {
                d0a d0aVar = (d0a) identityHashMap2.remove(ld7Var2);
                if (d0aVar != null) {
                    d0aVar.b();
                }
                zz9 zz9Var = (zz9) identityHashMap.remove(ld7Var2);
                if (zz9Var != null) {
                    zz9Var.a();
                }
            }
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(mn0Var);
            if (indexOf >= 0) {
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                arrayList.remove(indexOf);
                this.j3.O(true);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
            }
            yy9Var.onContentChanged();
            return;
        }
        d0a d0aVar2 = (d0a) identityHashMap2.remove(ld7Var);
        if (d0aVar2 != null) {
            d0aVar2.b();
        }
        zz9 zz9Var2 = (zz9) identityHashMap.remove(ld7Var);
        if (zz9Var2 != null) {
            zz9Var2.a();
        }
        ox9 ox9Var3 = this.U3;
        if (ox9Var3 != null) {
            ox9Var3.d();
        }
        A4(mn0Var, ld7Var);
        ox9 ox9Var4 = this.U3;
        if (ox9Var4 != null) {
            ox9Var4.h();
        }
        yy9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        mn0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i == i2) {
                I2 = (mn0) this.w3.get(i);
            } else {
                w4(i, i2, z);
                return;
            }
        } else {
            I2 = I2();
        }
        if (I2 != null) {
            e4(I2, z);
        }
    }

    public final boolean w4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size()) {
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (v3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    mn0 mn0Var = (mn0) arrayList.get(i);
                    if (mn0Var.c >= 1 && (i == 0 || ((mn0) arrayList.get(i - 1)).c < mn0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (v3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    C4();
                    if (findFocus() instanceof pw9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final pw9 x2(int i) {
        View L4 = L4(i);
        if (L4 instanceof wv9) {
            return ((wv9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(mn0 mn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mn0Var.k;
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
                mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                mn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = z1a.b;
                yrc M = yrc.M(z1a.class);
                M.H = mn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(mn0Var2);
            }
        }
    }

    public final void x4(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof xz9) {
            xz9 xz9Var = (xz9) L1;
            ArrayList arrayList = xz9Var.H;
            if (xz9Var.a != null) {
                xz9Var.p();
                if (xz9Var.d0 >= arrayList.size()) {
                    xz9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                xz9Var.q(false);
                xz9Var.requestLayout();
                xz9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        mn0 mn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        mn0 mn0Var2 = (mn0) arrayList.get(i);
        int i3 = mn0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            mn0Var2.c = i4;
            if (i4 == 0) {
                mn0Var2.d = 0;
                mn0Var2.e = false;
                mn0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (mn0Var = (mn0) arrayList.get(i)).c) > i3) {
                    mn0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void y3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.y3():void");
    }

    public final void y4() {
        post(new gb2(this, (byte) 3));
    }

    public final v2a z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (!(m instanceof v2a)) {
            return null;
        }
        return (v2a) m;
    }

    public final void z3(defpackage.mn0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az9.z3(mn0):void");
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mn0 mn0Var = (mn0) arrayList.get(max);
            if (mn0Var.c > 0) {
                View L1 = L1(mn0Var);
                if (L1 instanceof v2a) {
                    ((v2a) L1).F();
                }
            }
        }
    }
}
