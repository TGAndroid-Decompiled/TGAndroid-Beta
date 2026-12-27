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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uz9 extends cee {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public ms9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public bb2 J3;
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
    public iy9 U3;
    public int V3;
    public ix9 W3;
    public final db2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public jn0 d4;
    public boolean e4;
    public final mz9 f4;
    public final ty9 g4;
    public final nz9 h4;
    public final oz9 i4;
    public final pz9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public jn0 m4;
    public jn0 n4;
    public final qz9 o4;
    public final az9 p4;
    public final int q3;
    public final bz9 q4;
    public final krd r3;
    public final cz9 r4;
    public final sz9 s3;
    public final dz9 s4;
    public vh7 t3;
    public c3a t4;
    public boolean u3;
    public y66 u4;
    public r7c v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final uy9 x4;
    public final iz9 y3;
    public final ez9 y4;
    public final bqd z3;
    public final zl8 z4;

    public uz9(Context context, int i, krd krdVar, sz9 sz9Var) {
        super(context, i, 0, false, new hz8(r2, (byte) 14), new ui9(r2, (byte) 9), null, krdVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new db2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new mz9(this);
        this.g4 = new ty9(this);
        this.h4 = new nz9(this);
        this.i4 = new oz9(this);
        this.j4 = new pz9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new qz9(this);
        this.p4 = new az9(this);
        this.q4 = new bz9(this);
        this.r4 = new cz9(this);
        this.s4 = new dz9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new uy9(this);
        this.y4 = new ez9(this);
        zl8 zl8Var = new zl8(this, (byte) 14);
        this.z4 = zl8Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        uz9[] uz9VarArr = {this};
        this.q3 = i;
        this.r3 = krdVar;
        this.s3 = sz9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new hz8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        iz9 iz9Var = new iz9(this, sz9Var);
        this.y3 = iz9Var;
        iz9Var.Q(this);
        iz9Var.z0 = this.i3;
        bqd m = iz9Var.m(context);
        this.z3 = m;
        an.F2(m);
        iz9Var.D = new kz9(this, sz9Var);
        l(new cm1(this, sz9Var, (byte) 11));
        this.U3 = new iy9(zl8Var);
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

    public static boolean C3(jn0 jn0Var) {
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !p3a.y(pageBlock).isEmpty()) {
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

    public static boolean K3(jn0 jn0Var) {
        if (jn0Var != null && !jn0Var.i && !C3(jn0Var) && (jn0Var.b instanceof TL_iv.pageBlockParagraph) && jn0Var.c == 0 && jn0Var.d == 0 && !jn0Var.e && jn0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void O2(jn0 jn0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            sd7 sd7Var = jn0Var.g;
            if (sd7Var != null && sd7Var.b()) {
                TL_iv.PageBlock pageBlock2 = jn0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TLObject();
                        jn0Var.b.caption.text = new TL_iv.textEmpty();
                        jn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(jn0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            sd7 sd7Var2 = jn0Var.g;
            if (sd7Var2 != null && sd7Var2.b()) {
                TL_iv.PageBlock pageBlock3 = jn0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TLObject();
                        jn0Var.b.caption.text = new TL_iv.textEmpty();
                        jn0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(jn0Var.b);
                }
            }
        } else {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock4 = jn0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock4);
                List W3 = W3(jn0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; l3 != null && i3 < l3.size() && i3 < W3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i3);
                    if (((sd7) W3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            ow9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (jn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = jn0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = jn0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    ow9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                sd7 sd7Var3 = jn0Var.g;
                if (sd7Var3 != null && sd7Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = jn0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TLObject();
                            jn0Var.b.caption.text = new TL_iv.textEmpty();
                            jn0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(jn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                sd7 sd7Var4 = jn0Var.g;
                if (sd7Var4 != null && (document = sd7Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (sd7Var4 != null && sd7Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = jn0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        ow9.d(pageBlock7);
                        arrayList.add(jn0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = l0a.Q;
                if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                    if (pageblockmap.caption == null) {
                        ?? tLObject = new TLObject();
                        pageblockmap.caption = tLObject;
                        tLObject.text = new TL_iv.textEmpty();
                        pageblockmap.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(pageblockmap);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMath) {
                if (!TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock4).source)) {
                    arrayList.add(jn0Var.b);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                if (pageblocktable.rows != null) {
                    for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
                        l6c l6cVar = pageblocktable.rows.get(i5);
                        if (l6cVar.cells != null) {
                            for (int i6 = 0; i6 < l6cVar.cells.size(); i6++) {
                                TL_iv.pageTableCell pagetablecell = l6cVar.cells.get(i6);
                                if (pagetablecell.text == null) {
                                    qmd.c(pagetablecell, "");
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
                            jn0 jn0Var = new jn0(pageBlock, i, i2);
                            jn0Var.e = z2;
                            jn0Var.f = z3;
                            arrayList.add(jn0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new jn0(pageBlock, i, z ? 1 : 0));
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

    public static TL_iv.PageBlock S3(jn0 jn0Var, sd7 sd7Var) {
        int i;
        boolean G3 = G3(jn0Var.b);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock);
            ArrayList arrayList = jn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(sd7Var);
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

    public static void T3(defpackage.uz9[] r20, java.util.ArrayList r21, defpackage.wde r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.T3(uz9[], java.util.ArrayList, wde):void");
    }

    public static List W3(jn0 jn0Var) {
        if (jn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(jn0Var.b)) {
            ArrayList arrayList = jn0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        sd7 sd7Var = jn0Var.g;
        if (sd7Var != null) {
            return Collections.singletonList(sd7Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        jn0 jn0Var = new jn0(pageblockparagraph, i, i2);
        jn0Var.e = z;
        jn0Var.f = z2;
        arrayList.add(jn0Var);
    }

    public static ix9 X3(View view) {
        if (view instanceof p3a) {
            return ((p3a) view).getEditText();
        }
        if (view instanceof pw9) {
            return ((pw9) view).getCaptionEditText();
        }
        if (view instanceof ww9) {
            return ((ww9) view).getEditText();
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

    public static c3a Z2(ix9 ix9Var) {
        for (ViewParent parent = ix9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof c3a) {
                return (c3a) parent;
            }
        }
        return null;
    }

    public static sd7 Z3(t17 t17Var, String str) {
        boolean z;
        int i;
        sd7 sd7Var = new sd7();
        sd7Var.b = t17Var.b;
        sd7Var.e = str;
        sd7Var.j = t17Var.F;
        sd7Var.k = t17Var.G;
        String str2 = t17Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = t17Var.J;
        }
        sd7Var.l = i;
        if (!z) {
            i2 = t17Var.K;
        }
        sd7Var.m = i2;
        sd7Var.a = (byte) 1;
        sd7Var.f = 0.0f;
        return sd7Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(r3a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            l6c l6cVar = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < l6cVar.cells.size(); i2++) {
                if (!qmd.g(l6cVar.cells.get(i2)).isEmpty()) {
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
                        arrayList.add(new jn0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        b3(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        jn0 jn0Var = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        jn0Var.i = true;
                        arrayList.add(jn0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = sw9.a();
                        b3(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((jn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new jn0(pageBlock, 0, 0));
                    }
                } else {
                    T2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout b5(c3a c3aVar, boolean z) {
        int i;
        f3a m;
        qmd model = c3aVar.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : c3aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (qmd.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = c3aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return c3aVar;
    }

    public static ArrayList c3(r7c r7cVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, r7cVar.blocks, hashMap);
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

    public static int[] n5(c3a c3aVar) {
        int i;
        int i2;
        qmd qmdVar = c3aVar.J;
        if (qmdVar != null) {
            i = qmdVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            ix9 m = c3aVar.m(i);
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

    public static boolean q4(ix9 ix9Var, float f, float f2) {
        int[] iArr;
        if (ix9Var != null && ix9Var.getVisibility() == 0) {
            ix9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= ix9Var.getWidth() && f4 <= ix9Var.getHeight()) {
                int offsetForPosition = ix9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                ix9Var.Q();
                ix9Var.setSelection(Math.max(0, Math.min(offsetForPosition, ix9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p3a) {
                ((p3a) childAt).setLocked(z);
            } else if (childAt instanceof c3a) {
                ((c3a) childAt).setLocked(z);
            } else if (childAt instanceof pw9) {
                ((pw9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).setLocked(z);
            } else if (childAt instanceof ax9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, jn0 jn0Var, boolean z) {
        int i2;
        if (jn0Var == null) {
            return an.M(2.0f);
        }
        if (z) {
            i2 = jn0Var.l;
        } else {
            i2 = jn0Var.m;
        }
        int size = jn0Var.k.size() - i2;
        return de9.x(16.0f, Math.max(0, i - size), an.M(2.0f));
    }

    public static int v4(jn0 jn0Var, jn0 jn0Var2) {
        ArrayList arrayList = jn0Var.k;
        int i = 0;
        if (jn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = jn0Var2.k;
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
        this.U3 = new iy9(this.z4);
        K4();
        this.U3.j();
        sz9 sz9Var = this.s3;
        if (sz9Var != null) {
            sz9Var.A0();
        }
    }

    public final void A4(jn0 jn0Var, sd7 sd7Var) {
        int i;
        if (jn0Var == null) {
            return;
        }
        if (G3(jn0Var.b)) {
            ArrayList l3 = l3(jn0Var.b);
            ArrayList arrayList = jn0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(sd7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                jn0Var.h.remove(i);
                if (l3 != null && i < l3.size()) {
                    l3.remove(i);
                }
            }
            if (jn0Var.h.isEmpty()) {
                B4(jn0Var);
                return;
            }
            int size = jn0Var.h.size();
            wde wdeVar = this.j3;
            if (size == 1) {
                k6c k6cVar = jn0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
                jn0Var.b = pageBlock;
                pageBlock.caption = k6cVar;
                jn0Var.g = (sd7) jn0Var.h.get(0);
                jn0Var.h = null;
                wdeVar.O(true);
                x4(jn0Var);
                return;
            }
            wdeVar.O(true);
            x4(jn0Var);
            return;
        }
        B4(jn0Var);
    }

    public final boolean B3() {
        int i;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w() && (i = iz9Var.p0) == iz9Var.s0 && i >= 0 && i < this.A4.size()) {
            return L4(i) instanceof pw9;
        }
        return false;
    }

    public final void B4(jn0 jn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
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
            jn0 jn0Var = (jn0) arrayList.get(i);
            boolean z = jn0Var.i;
            ArrayList arrayList2 = jn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new r21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jn0 jn0Var2 = (jn0) arrayList.get(i3);
            ArrayList arrayList3 = jn0Var2.k;
            if (arrayList3.size() == 1 && (jn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = jn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    jn0Var2.b = pageblockblockquote;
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
                jn0 jn0Var = (jn0) arrayList.get(i);
                if (jn0Var.c > 0 && jn0Var.d > 0 && !J3(jn0Var.b)) {
                    int i2 = jn0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        jn0 jn0Var2 = (jn0) arrayList.get(i4);
                        int i5 = jn0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !J3(jn0Var2.b)) {
                            if (jn0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    jn0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        sd7 sd7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                jn0 jn0Var = (jn0) arrayList2.get(i);
                if ((jn0Var.b instanceof TL_iv.pageBlockDocument) && (sd7Var = jn0Var.g) != null && sd7Var.b() && (document2 = jn0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) jn0Var.b).document_id = document2.id;
                }
                for (sd7 sd7Var2 : W3(jn0Var)) {
                    if (sd7Var2.b() && (document = sd7Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(sd7Var2.h);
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
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w() && (i = iz9Var.p0) == iz9Var.s0 && C3(J4(i))) {
            return true;
        }
        return false;
    }

    public final void D4(String str) {
        iz9 iz9Var = this.y3;
        b2(iz9Var.p0, iz9Var.r0, iz9Var.s0, iz9Var.u0, str.split("\n", -1));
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
            for (sd7 sd7Var : W3((jn0) arrayList2.get(i))) {
                if (sd7Var.b() && (document = sd7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(sd7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final sd7 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                sd7 sd7Var = new sd7();
                sd7Var.c = true;
                sd7Var.a = (byte) 2;
                sd7Var.h = X2;
                sd7Var.i = X2;
                return sd7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                sd7 sd7Var2 = new sd7();
                sd7Var2.d = true;
                sd7Var2.a = (byte) 2;
                sd7Var2.h = X22;
                return sd7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    sd7 sd7Var3 = new sd7();
                    sd7Var3.b = true;
                    sd7Var3.a = (byte) 2;
                    sd7Var3.h = X23;
                    sd7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) X23.attributes.get(i);
                            sd7Var3.j = tL_documentAttributeVideo.w;
                            sd7Var3.k = tL_documentAttributeVideo.h;
                            return sd7Var3;
                        }
                    }
                    return sd7Var3;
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
                            for (sd7 sd7Var4 : W3((jn0) this.w3.get(i3))) {
                                if (sd7Var4 != null && (photo = sd7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            r7c r7cVar = this.v3;
                            if (r7cVar != null && (arrayList = r7cVar.photos) != null) {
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
                            HashMap hashMap = s0a.a;
                            synchronized (s0a.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) s0a.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    sd7 sd7Var5 = new sd7();
                    sd7Var5.a = (byte) 2;
                    sd7Var5.g = photo;
                    sd7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), false, null, false);
                    if (y != null) {
                        sd7Var5.j = y.w;
                        sd7Var5.k = y.h;
                    }
                    return sd7Var5;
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
            for (sd7 sd7Var : W3((jn0) arrayList2.get(i))) {
                if (sd7Var.b() && (photo = sd7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(sd7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(jn0 jn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 != null && jn0Var != null && (pageBlock = jn0Var.b) != null) {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock2 = jn0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock2);
                jn0Var.h = new ArrayList();
                if (l3 != null) {
                    for (int i = 0; i < l3.size(); i++) {
                        sd7 E4 = E4((TL_iv.PageBlock) l3.get(i));
                        ArrayList arrayList = jn0Var.h;
                        if (E4 == null) {
                            E4 = new sd7();
                        }
                        arrayList.add(E4);
                    }
                    return;
                }
                return;
            }
            sd7 E42 = E4(pageBlock2);
            if (E42 != null) {
                jn0Var.g = E42;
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
                for (sd7 sd7Var : W3((jn0) arrayList2.get(i))) {
                    if (sd7Var.b() && (photo = sd7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(sd7Var.g);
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
            jn0 jn0Var = (jn0) obj;
            boolean G3 = G3(jn0Var.b);
            TL_iv.PageBlock pageBlock = jn0Var.b;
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
                        sd7 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    jn0Var.h = arrayList4;
                    arrayList2.add(jn0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(jn0Var);
            } else {
                sd7 E42 = E4(pageBlock);
                if (E42 != null) {
                    jn0Var.g = E42;
                    arrayList2.add(jn0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void H2() {
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            iy9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = z0a.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, z0a.b(g), hashMap);
        this.j3.O(false);
        iy9 iy9Var2 = this.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        sz9 sz9Var = this.s3;
        if (sz9Var != null) {
            sz9Var.onContentChanged();
            sz9Var.A0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        ix9 editText;
        if (i >= 0) {
            View m = this.i3.m(i);
            if (m instanceof p3a) {
                p3a p3aVar = (p3a) m;
                if (i2 == 1 && p3aVar.l()) {
                    editText = p3aVar.getAuthorEditText();
                } else {
                    editText = p3aVar.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof c3a) {
                c3a c3aVar = (c3a) m;
                ix9 m2 = c3aVar.m(i2);
                if (m2 == null) {
                    m2 = c3aVar.m(0);
                }
                if (m2 != null) {
                    m2.Q();
                    m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
                }
            } else if (m instanceof pw9) {
                ix9 captionEditText = ((pw9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final jn0 I2() {
        int i;
        jn0 J4;
        jn0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        iz9 iz9Var = this.y3;
        if (iz9Var != null && (i = iz9Var.p0) >= 0 && (J4 = J4(i)) != null) {
            return J4;
        }
        return null;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fw9) {
                fw9 fw9Var = (fw9) childAt;
                fw9Var.b.a(fw9Var.a, new ui9(fw9Var, (byte) 6));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        iz9 iz9Var = this.y3;
        int i = iz9Var.p0;
        int i2 = iz9Var.r0;
        int i3 = iz9Var.s0;
        if (!b2(i, i2, i3, iz9Var.u0, new String[]{""})) {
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
                jn0 jn0Var = (jn0) arrayList3.get(max);
                if (jn0Var.t == 0 && arrayList.indexOf(jn0Var) >= 0) {
                    arrayList2.add(jn0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                iy9 iy9Var = this.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.x3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((jn0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                C2();
                b4();
                C4();
                iz9Var.e(false);
                this.j3.O(false);
                iy9 iy9Var2 = this.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                post(new py9(this, (jn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final jn0 J4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                return (jn0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean K2() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            iz9Var.e(false);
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
        arrayList.add(new jn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null) {
            iz9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        for (x0a x0aVar : identityHashMap.values()) {
            x0aVar.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        for (t0a t0aVar : identityHashMap2.values()) {
            t0aVar.a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        jn0 J4;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w() && (i = iz9Var.p0) == iz9Var.s0 && i >= 0 && i < this.A4.size() && iz9Var.q0 == 1 && iz9Var.t0 == 1 && (J4 = J4(i)) != null && p3a.n(J4.b)) {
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
            if (C3((jn0) arrayList.get(i3))) {
                i2++;
            } else if (((jn0) arrayList.get(i3)).i) {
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
                    jn0 jn0Var = (jn0) arrayList.get(i);
                    if (!jn0Var.i && !C3(jn0Var)) {
                        if (!jn0Var.k.isEmpty() || p3a.n(jn0Var.b)) {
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
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            int indexOf = arrayList.indexOf(J4(iz9Var.p0));
            int indexOf2 = arrayList.indexOf(J4(iz9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        jn0 V2 = V2();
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

    public final ix9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (!(L4 instanceof ww9)) {
            return null;
        }
        return ((ww9) L4).getEditText();
    }

    public final boolean N3() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            int i = iz9Var.p0;
            int i2 = iz9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    jn0 J4 = J4(i);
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
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            if (Q3()) {
                int i5 = iz9Var.p0;
                int i6 = iz9Var.q0;
                int i7 = iz9Var.t0;
                int i8 = iz9Var.r0;
                int i9 = iz9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    ix9 Z4 = Z4(i5, i10);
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
                ix9 N2 = N2(iz9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(iz9Var.r0, iz9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(iz9Var.r0, iz9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                ix9 x2 = x2(iz9Var.p0);
                if (x2 != null) {
                    int i11 = iz9Var.r0;
                    int i12 = iz9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), x2.length())) < Math.max(0, Math.min(Math.max(i11, i12), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i13 = iz9Var.p0;
                if (L3) {
                    ix9 t4 = t4(i13);
                    if (t4 != null) {
                        int i14 = iz9Var.r0;
                        int i15 = iz9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), t4.length())) < Math.max(0, Math.min(Math.max(i14, i15), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = iz9Var.s0;
                    int i17 = iz9Var.r0;
                    int i18 = iz9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.A4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            jn0 J4 = J4(i19);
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
        sz9 sz9Var = this.s3;
        if (sz9Var != null) {
            sz9Var.d0();
        }
    }

    public final boolean O3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.O3(int, int, int, int, int):boolean");
    }

    public final int[] O4() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null) {
            int i = iz9Var.p0;
            int i2 = iz9Var.s0;
            if (i >= 0 && i2 >= 0) {
                jn0 J4 = J4(i);
                jn0 J42 = J4(i2);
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
        sz9 sz9Var = this.s3;
        if (sz9Var != null) {
            sz9Var.p0();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            ix9 Z4 = Z4(i2, i9);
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

    public final void P4(ix9 ix9Var) {
        ix9Var.g2 = this.u3;
        ix9Var.E(new bb2(this, (byte) 4));
    }

    @Override
    public final void Q1(pp9 pp9Var) {
        sz9 sz9Var = this.s3;
        if (sz9Var != null && pp9Var != null) {
            View view = pp9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.e4 = sz9Var.o(view.getHeight() + iArr[1]);
        }
    }

    public final boolean Q3() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            int i = iz9Var.p0;
            int i2 = iz9Var.s0;
            jn0 J4 = J4(i);
            if (i == i2 && J4 != null && (J4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q4(defpackage.c3a r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.Q4(c3a):void");
    }

    @Override
    public final void R1(pp9 pp9Var) {
        jn0 jn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (jn0Var != null) {
            iy9 iy9Var = this.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            B4(jn0Var);
            iy9 iy9Var2 = this.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            sz9 sz9Var = this.s3;
            if (sz9Var != null) {
                sz9Var.onContentChanged();
            }
        } else if (pp9Var != null) {
            View view = pp9Var.a;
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
        y66 y66Var = this.u4;
        if (y66Var != null) {
            this.u4 = null;
            y66Var.v();
        }
        c3a c3aVar = this.t4;
        if (c3aVar != null) {
            LinkedHashSet linkedHashSet = c3aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                c3aVar.w.invalidate();
                c3aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ft ftVar = kq7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((jn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = e3.size() + obj.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            jy9.b((TL_iv.PageBlock) e3.get(i3), 1, obj);
        }
        if (obj.a > ftVar.n0.f() || obj.b > ftVar.o0.f() || obj.c > ftVar.p0.f() || obj.d > ftVar.q0.f() || obj.e > ftVar.r0.f()) {
            return false;
        }
        return true;
    }

    public final p3a R4() {
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            int i = iz9Var.p0;
            int i2 = iz9Var.s0;
            jn0 J4 = J4(i);
            if (i == i2 && J4 != null && F3(J4.b)) {
                return z2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void S1(pp9 pp9Var) {
        int b;
        lce G;
        jn0 jn0Var = null;
        if (pp9Var != null && (b = pp9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof jn0) {
                jn0Var = (jn0) obj;
            }
        }
        this.d4 = jn0Var;
        this.e4 = false;
        sz9 sz9Var = this.s3;
        if (sz9Var != null) {
            sz9Var.V();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (C3(J4(i))) {
                ix9 N2 = N2(i);
                if (N2 != null) {
                    return N2.getText();
                }
                return null;
            } else if (L3()) {
                ix9 t4 = t4(i);
                if (t4 != null) {
                    return t4.getText();
                }
                return null;
            } else {
                jn0 J4 = J4(i);
                if (J4 != null && F3(J4.b)) {
                    int m2 = m2(i);
                    if (de9.y(i2, i4, m2, 0) < de9.w(i2, i4, m2, 0)) {
                        p3a z2 = z2(i);
                        if (z2 != null) {
                            return z2.getEditText().getText();
                        }
                        return p3a.z(J4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock T4(defpackage.jn0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.T4(jn0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final ix9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof ix9) {
            return (ix9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p3a) {
                return ((p3a) childAt).getEditText();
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
                int length = p3a.y(((jn0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, p3a.y(((jn0) this.Y3.get(size2)).b).length()};
            }
        }
    }

    public final boolean U4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.U4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean V1(jn0 jn0Var, jn0 jn0Var2, int i) {
        float f;
        if (F3(jn0Var.b)) {
            TL_iv.PageBlock pageBlock = jn0Var2.b;
            ArrayList arrayList = jn0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(jn0Var2);
                if (L1 instanceof p3a) {
                    ix9 editText = ((p3a) L1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = p3a.z(jn0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (H3(jn0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = p24.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        p3a.b(jn0Var.b, editText.getText());
                        jn0Var2.b = jn0Var.b;
                        jn0Var2.c = jn0Var.c;
                        jn0Var2.d = jn0Var.d;
                        jn0Var2.e = jn0Var.e;
                        jn0Var2.f = jn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(jn0Var.k);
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

    public final jn0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p3a) {
                p3a p3aVar = (p3a) childAt;
                if (p3aVar.getEditText().isFocused() || (p3aVar.l() && p3aVar.h.isFocused())) {
                    return p3aVar.getRow();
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
                jn0 jn0Var = (jn0) arrayList.get(i3);
                if (C3(jn0Var)) {
                    i2++;
                } else if (jn0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void V4(View view) {
        pp9 W;
        int b;
        if (view != null && this.k3 != null && this.n3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.j3.H(b) >= 0) {
            this.L3 = true;
            iz9 iz9Var = this.y3;
            if (iz9Var.w()) {
                iz9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.k3.s(W);
        }
    }

    public final void W1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.W1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final c3a W2() {
        View findFocus = findFocus();
        if (findFocus instanceof ix9) {
            return Z2((ix9) findFocus);
        }
        return null;
    }

    public final void W4(jn0 jn0Var, sd7 sd7Var, t17 t17Var) {
        float f;
        x0a x0aVar = (x0a) this.k4.remove(sd7Var);
        if (x0aVar != null) {
            x0aVar.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        t0a t0aVar = (t0a) identityHashMap.remove(sd7Var);
        if (t0aVar != null) {
            t0aVar.a();
        }
        sd7Var.a = (byte) 1;
        sd7Var.f = 0.0f;
        t0a t0aVar2 = new t0a(this.q3, t17Var, new sh8(this, sd7Var, jn0Var, (byte) 6));
        identityHashMap.put(sd7Var, t0aVar2);
        if (!t0aVar2.f && !t0aVar2.h && !t0aVar2.n) {
            t0aVar2.f = true;
            int i = t17Var.F;
            int i2 = t17Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(t17Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            sje sjeVar = null;
            r8 = null;
            ArrayList arrayList = null;
            sjeVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = t17Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                sje sjeVar2 = new sje();
                sjeVar2.a = 0L;
                sjeVar2.d = 0.0f;
                long j = 3000;
                sjeVar2.b = Math.min(3000L, t17Var.t);
                while (true) {
                    long j2 = sjeVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            sjeVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        sjeVar2.b = 3000L;
                        break;
                    }
                }
                sjeVar2.e = (float) j;
                sjeVar2.f = 1;
                sjeVar2.g = 0;
                sjeVar2.o = t17Var.I;
                sjeVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                sjeVar2.r = j;
                sjeVar2.n = 30;
                sjeVar2.w = j;
                sjeVar2.B = t17Var.o;
                String str = t17Var.k;
                if (str != null) {
                    sjeVar2.C = str;
                    ArrayList arrayList2 = t17Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = t17Var.q;
                    }
                    sjeVar2.H = arrayList;
                } else {
                    sjeVar2.C = t17Var.j;
                    sjeVar2.H = t17Var.p;
                }
                sjeVar2.J = true;
                l17 l17Var = t17Var.A;
                if (l17Var != null) {
                    int i5 = l17Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * l17Var.e);
                    i2 = (int) (i2 * l17Var.f);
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
                    i7 = de9.e(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = de9.e(i8, 16.0f, 1) << 4;
                }
                sjeVar2.k = i7;
                sjeVar2.h = i7;
                sjeVar2.l = i8;
                sjeVar2.i = i8;
                sjeVar2.m = -1;
                sjeVar2.u = true;
                sjeVar2.c = 0L;
                sjeVar = sjeVar2;
            }
            t0aVar2.d = sjeVar;
            if (sjeVar != null && sjeVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(hk4.B(4), "rich_anim_" + pxa.p() + ".mp4").getAbsolutePath();
                t0aVar2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                vh7 vh7Var = new vh7(t0aVar2.a, tL_message, null, false, false);
                t0aVar2.c = vh7Var;
                vh7Var.r0 = t0aVar2.d;
                e38 f4 = e38.f(t0aVar2.a);
                f4.a(t0aVar2, e38.c2);
                f4.a(t0aVar2, e38.d2);
                f4.a(t0aVar2, e38.e2);
                MediaController.x().e0(t0aVar2.c, false, false, false);
                return;
            }
            t0aVar2.b();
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
            for (sd7 sd7Var : W3((jn0) this.w3.get(i3))) {
                if (sd7Var != null && (document = sd7Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        r7c r7cVar = this.v3;
        if (r7cVar != null && (arrayList = r7cVar.documents) != null) {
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
        HashMap hashMap = s0a.a;
        synchronized (s0a.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) s0a.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void X4(jn0 jn0Var, sd7 sd7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        x0a x0aVar = (x0a) identityHashMap.remove(sd7Var);
        if (x0aVar != null) {
            x0aVar.b();
        }
        x0a x0aVar2 = new x0a(this.q3, str, z, i, i2, i3, new hz9(this, sd7Var, jn0Var));
        identityHashMap.put(sd7Var, x0aVar2);
        x0aVar2.d();
    }

    public final void Y1(jn0 jn0Var, t17 t17Var) {
        TL_iv.PageBlock pageblockvideo;
        uz9 uz9Var;
        if (jn0Var != null && I3(jn0Var.b)) {
            String str = t17Var.h;
            if (str == null) {
                str = t17Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                iy9 iy9Var = this.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                sd7 Z3 = Z3(t17Var, str2);
                boolean c = t0a.c(t17Var);
                if (!t17Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (G3(jn0Var.b)) {
                    l3(jn0Var.b).add(pageblockvideo);
                    ArrayList arrayList = jn0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        jn0Var.h = arrayList;
                    }
                    arrayList.add(Z3);
                } else {
                    sd7 sd7Var = jn0Var.g;
                    if (sd7Var != null && sd7Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = jn0Var.b.caption;
                        ow9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(jn0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        jn0Var.h = arrayList3;
                        arrayList3.add(jn0Var.g);
                        jn0Var.h.add(Z3);
                        jn0Var.g = null;
                        jn0Var.b = pageblockcollage;
                    } else {
                        jn0Var.b = pageblockvideo;
                        jn0Var.g = Z3;
                    }
                }
                this.j3.O(false);
                x4(jn0Var);
                if (c) {
                    W4(jn0Var, Z3, t17Var);
                    uz9Var = this;
                } else {
                    uz9Var = this;
                    uz9Var.X4(jn0Var, Z3, str2, t17Var.b, t17Var.F, t17Var.G, t17Var.E);
                }
                iy9 iy9Var2 = uz9Var.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                uz9Var.s3.onContentChanged();
            }
        }
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (!jn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    jn0 jn0Var2 = (jn0) arrayList.get(i5);
                    if (C3(jn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) jn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (jn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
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

    public final Editable Y4(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof p3a) {
            return ((p3a) L1).getEditText().getText();
        }
        return p3a.z(jn0Var.b);
    }

    public final void Z1(r7c r7cVar) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (r7cVar != null && (arrayList = r7cVar.blocks) != null && !arrayList.isEmpty()) {
            iy9 iy9Var = this.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            r7c r7cVar2 = this.v3;
            if (r7cVar2 == null) {
                this.v3 = r7cVar;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = r7cVar.photos;
                if (arrayList2 != null) {
                    r7cVar2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = r7cVar.documents;
                if (arrayList3 != null) {
                    this.v3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            b3(arrayList4, r7cVar.blocks, this.x3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    F4((jn0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.w3;
                int size = arrayList5.size();
                jn0 V2 = V2();
                if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
                    TL_iv.PageBlock pageBlock = V2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && p3a.y(pageBlock).isEmpty()) {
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
                iy9 iy9Var2 = this.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                sz9 sz9Var = this.s3;
                if (sz9Var != null) {
                    sz9Var.onContentChanged();
                }
            }
        }
    }

    public final ix9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (!(L4 instanceof c3a)) {
            return null;
        }
        return ((c3a) L4).m(i2);
    }

    public final jn0 a2(jn0 jn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            jn0 jn0Var2 = (jn0) arrayList.get(i2);
            if (jn0Var2.t != 0) {
                return jn0Var2;
            }
            return null;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p3a) {
                p3a p3aVar = (p3a) childAt;
                p3aVar.f.L();
                p3aVar.h.L();
            } else if (childAt instanceof pw9) {
                ((pw9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getEditText().L();
            }
        }
    }

    public final jn0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                jn0 jn0Var = (jn0) arrayList.get(i);
                if (!jn0Var.i) {
                    if (jn0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = jn0Var.b;
                        if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return jn0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean b2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.b2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                jn0 jn0Var = (jn0) arrayList.get(i);
                if (!jn0Var.k.isEmpty() && p3a.n(jn0Var.b)) {
                    long a = sw9.a();
                    TL_iv.RichText i2 = p3a.i(jn0Var.b);
                    if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                        this.x3.put(Long.valueOf(a), i2);
                    }
                    jn0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = jn0Var.b.text;
                    jn0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void c2() {
        p3a p3aVar;
        jn0 jn0Var;
        m3a m3aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof p3a) && (jn0Var = (p3aVar = (p3a) childAt).y) != null && (m3aVar = p3aVar.H) != null) {
                p3aVar.d(jn0Var, m3aVar, p3aVar.I);
            }
        }
    }

    public final void c4(jn0 jn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf < 0) {
            return;
        }
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        jn0Var2.k.addAll(jn0Var.k);
        arrayList.add(indexOf + 1, jn0Var2);
        C4();
        this.j3.O(false);
        iy9 iy9Var2 = this.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        post(new py9(this, jn0Var2, (byte) 24));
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
                    iy9 iy9Var = this.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    if (M3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            jn0 jn0Var = (jn0) arrayList.get(i3);
                            boolean z2 = jn0Var.i;
                            ArrayList arrayList2 = jn0Var.k;
                            if (!z2 && !C3(jn0Var)) {
                                if (p3a.n(jn0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = jn0Var.b.text;
                                    jn0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    kl4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = sw9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            jn0 jn0Var2 = (jn0) arrayList.get(i4);
                            boolean z3 = jn0Var2.i;
                            ArrayList arrayList3 = jn0Var2.k;
                            if (!z3 && !C3(jn0Var2)) {
                                if (p3a.n(jn0Var2.b)) {
                                    long a2 = sw9.a();
                                    TL_iv.RichText i5 = p3a.i(jn0Var2.b);
                                    if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                        this.x3.put(Long.valueOf(a2), i5);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = jn0Var2.b.text;
                                    jn0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    C2();
                    b4();
                    C4();
                    iz9 iz9Var = this.y3;
                    if (iz9Var != null && iz9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jn0 jn0Var3 = (jn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    jn0 jn0Var4 = (jn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.j3.O(false);
                    iy9 iy9Var2 = this.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    if (z) {
                        post(new zc9(this, jn0Var3, jn0Var4, (byte) 9));
                    } else {
                        post(new py9(this, jn0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        iz9 iz9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            jn0 jn0Var = (jn0) this.Y3.get(U3[0]);
            if (U3[0] != U32[0] && max != max2) {
                View L1 = L1(jn0Var);
                View L12 = L1(this.Y3.get(U32[0]));
                if ((L1 instanceof p3a) && (L12 instanceof p3a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        iz9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        iz9Var.W(i3, p3a.y(((jn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    p3a p3aVar = (p3a) L1;
                    int length = p3aVar.getEditText().length();
                    if (U3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!iz9Var.i0(p3aVar, 0, U3[1], length)) {
                        p3aVar.A();
                        return true;
                    }
                    iz9Var.a0(0, U32[1], (p3a) L12);
                    return true;
                }
            } else {
                View L13 = L1(jn0Var);
                if (L13 instanceof p3a) {
                    p3a p3aVar2 = (p3a) L13;
                    p3aVar2.A();
                    ix9 editText = p3aVar2.getEditText();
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
        uz9 uz9Var;
        int i4;
        int i5;
        uz9 uz9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            jn0 jn0Var = (jn0) arrayList2.get(i6);
            boolean z3 = jn0Var.i;
            ArrayList arrayList3 = jn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    jn0 jn0Var2 = (jn0) arrayList2.get(i7);
                    if (jn0Var2.k.size() <= i3 || ((Long) jn0Var2.k.get(i3)).longValue() != longValue) {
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
            } else if (C3(jn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = jn0Var.c;
                if (i8 <= 0) {
                    O2(jn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    uz9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (jn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        uz9Var = this;
                    } else {
                        z2 = false;
                        uz9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = uz9Var.o2(i6, i8, i4, i5, z2, iArr);
                    uz9Var2 = uz9Var;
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
                this = uz9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) w50.g(1, arrayList))) {
                kl4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean d4(defpackage.jn0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.d4(jn0, boolean):boolean");
    }

    public final void d5(defpackage.jn0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.d5(jn0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        jn0 jn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        jn0 jn0Var2;
        jn0 jn0Var3;
        float f;
        jn0 jn0Var4;
        boolean z;
        jn0 jn0Var5;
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
                    jn0Var5 = (jn0) arrayList.get(U);
                } else {
                    jn0Var5 = null;
                }
                if (jn0Var5 != null) {
                    ArrayList arrayList3 = jn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    ms9 ms9Var = new ms9(this);
                    this.B4 = ms9Var;
                    ms9Var.a(null, null, null, this.r3, 1);
                    r5h.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    jn0 jn0Var6 = null;
                    jn0 jn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                jn0Var = (jn0) arrayList.get(U2);
                            } else {
                                jn0Var = null;
                            }
                            if (jn0Var != null) {
                                ArrayList arrayList4 = jn0Var.k;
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
                            jn0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int u4 = u4(i6, jn0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, jn0Var7, false);
                            if (f4 - f2 <= an.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = an.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = an.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int z3 = qz6.z(16.0f, getWidth(), M);
                                if (z3 - M2 > an.M(8.0f)) {
                                    float floor = (float) Math.floor(pxa.U0 / 3.0f);
                                    RectF rectF = an.P;
                                    rectF.set(M2, u4 + f2, z3, f4 - u42);
                                    jn0Var2 = jn0Var6;
                                    jn0Var3 = jn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            jn0Var2 = jn0Var6;
                            jn0Var3 = jn0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            jn0Var2 = jn0Var6;
                            jn0Var3 = jn0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                jn0Var4 = jn0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                jn0Var4 = jn0Var2;
                                z = z2;
                            }
                            if (jn0Var != null && jn0Var == this.d4) {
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
                            jn0Var7 = jn0Var;
                        } else {
                            jn0Var7 = jn0Var3;
                            f3 = f;
                            jn0Var4 = jn0Var2;
                        }
                        i7++;
                        jn0Var6 = jn0Var4;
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
                jn0 jn0Var = (jn0) arrayList6.get(i8);
                ArrayList arrayList7 = jn0Var.j;
                ArrayList arrayList8 = jn0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (jn0Var.i) {
                    if (!arrayList.isEmpty()) {
                        kl4.v(1, arrayList);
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
                        arrayList7.add((sw9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, jn0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (jn0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(sw9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && J3(jn0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(jn0Var.a));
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
                    if (C3(jn0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) jn0Var.b).open;
                        sw9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (p3a.n(jn0Var.b)) {
                        sw9.a();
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

    public final boolean e4(defpackage.jn0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.e4(jn0, boolean):boolean");
    }

    public final boolean e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.e5():boolean");
    }

    public final void f2(vh7 vh7Var) {
        TLRPC.Document I0;
        String str;
        if (vh7Var != null && (I0 = vh7Var.I0()) != null) {
            iy9 iy9Var = this.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            jn0 jn0Var = new jn0(pageblockaudio, 0, 0);
            sd7 sd7Var = new sd7();
            jn0Var.g = sd7Var;
            sd7Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                sd7 sd7Var2 = jn0Var.g;
                sd7Var2.i = I0;
                sd7Var2.e = str;
                sd7Var2.a = (byte) 1;
                sd7Var2.f = 0.0f;
            } else {
                sd7Var.h = I0;
                sd7Var.i = I0;
                sd7Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            z3(jn0Var);
            if (z) {
                sd7 sd7Var3 = jn0Var.g;
                String str2 = sd7Var3.e;
                IdentityHashMap identityHashMap = this.k4;
                x0a x0aVar = (x0a) identityHashMap.remove(sd7Var3);
                if (x0aVar != null) {
                    x0aVar.b();
                }
                x0a x0aVar2 = new x0a(this.q3, str2, I0, new gz9(this, sd7Var3, jn0Var));
                identityHashMap.put(sd7Var3, x0aVar2);
                x0aVar2.d();
            }
            iy9 iy9Var2 = this.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final boolean f3() {
        jn0 jn0Var;
        ArrayList arrayList = this.w3;
        if (arrayList.isEmpty()) {
            jn0Var = null;
        } else {
            jn0Var = (jn0) w50.g(1, arrayList);
        }
        if (jn0Var != null && !J3(jn0Var.b) && !jn0Var.i && !C3(jn0Var) && !P2(jn0Var.b)) {
            if (!(L1(jn0Var) instanceof p3a)) {
                return false;
            }
            j3(jn0Var);
            return true;
        }
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(jn0Var2);
        this.j3.O(false);
        iy9 iy9Var2 = this.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        post(new py9(this, jn0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            iy9Var.h();
        }
        this.s3.O();
        y4();
    }

    public final boolean f5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.f5(android.view.View, float, float):boolean");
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

    public final void g3(jn0 jn0Var, boolean z) {
        int i;
        View L1 = L1(jn0Var);
        if (L1 instanceof u2a) {
            ix9 ix9Var = ((u2a) L1).r;
            ix9Var.P();
            if (z) {
                i = ix9Var.length();
            } else {
                i = 0;
            }
            ix9Var.setSelection(i);
            return;
        }
        h3(jn0Var, z);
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
        ix9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        iz9 iz9Var = this.y3;
        if (Q3) {
            int i = iz9Var.p0;
            int i2 = iz9Var.q0;
            if (i2 == iz9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = de9.y(iz9Var.r0, iz9Var.u0, (length5 = Z4.length()), 0)) < (w5 = de9.w(iz9Var.r0, iz9Var.u0, length5, 0))) {
                iy9 iy9Var = this.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                if (r3a.h(Z4.getText(), y5, w5)) {
                    r3a.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    iy9 iy9Var2 = this.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                Z4.D();
            }
        } else if (D3()) {
            int i3 = iz9Var.p0;
            ix9 N2 = N2(i3);
            if (N2 != null && (y4 = de9.y(iz9Var.r0, iz9Var.u0, (length4 = N2.length()), 0)) < (w4 = de9.w(iz9Var.r0, iz9Var.u0, length4, 0))) {
                iy9 iy9Var3 = this.U3;
                if (iy9Var3 != null) {
                    iy9Var3.d();
                }
                if (r3a.h(N2.getText(), y4, w4)) {
                    r3a.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    iy9 iy9Var4 = this.U3;
                    if (iy9Var4 != null) {
                        iy9Var4.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                N2.D();
            }
        } else if (B3()) {
            int i4 = iz9Var.p0;
            ix9 x2 = x2(i4);
            if (x2 != null && (y3 = de9.y(iz9Var.r0, iz9Var.u0, (length3 = x2.length()), 0)) < (w3 = de9.w(iz9Var.r0, iz9Var.u0, length3, 0))) {
                iy9 iy9Var5 = this.U3;
                if (iy9Var5 != null) {
                    iy9Var5.d();
                }
                if (r3a.h(x2.getText(), y3, w3)) {
                    r3a.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    iy9 iy9Var6 = this.U3;
                    if (iy9Var6 != null) {
                        iy9Var6.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                x2.D();
            }
        } else if (L3()) {
            int i5 = iz9Var.p0;
            ix9 t4 = t4(i5);
            if (t4 != null && (y2 = de9.y(iz9Var.r0, iz9Var.u0, (length2 = t4.length()), 0)) < (w2 = de9.w(iz9Var.r0, iz9Var.u0, length2, 0))) {
                iy9 iy9Var7 = this.U3;
                if (iy9Var7 != null) {
                    iy9Var7.d();
                }
                if (r3a.h(t4.getText(), y2, w2)) {
                    r3a.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    iy9 iy9Var8 = this.U3;
                    if (iy9Var8 != null) {
                        iy9Var8.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t4.D();
            }
        } else {
            p3a R4 = R4();
            if (R4 == null || (y = de9.y(iz9Var.r0, iz9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = de9.w(iz9Var.r0, iz9Var.u0, length, 0))) {
                return;
            }
            iy9 iy9Var9 = this.U3;
            if (iy9Var9 != null) {
                iy9Var9.d();
            }
            if (r3a.h(R4.getEditText().getText(), y, w)) {
                r3a.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                iy9 iy9Var10 = this.U3;
                if (iy9Var10 != null) {
                    iy9Var10.h();
                }
                y4();
            }
            ix9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            R4.getEditText().D();
        }
    }

    public final void g5(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.w3;
            if (arrayList.indexOf(jn0Var2) >= 0 && !C3(jn0Var2) && !jn0Var2.i) {
                TL_iv.PageBlock pageBlock2 = jn0Var2.b;
                if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
                    p3a z22 = z2(arrayList.indexOf(jn0Var2));
                    if (z22 != null) {
                        z3 = z22.getEditText().getText();
                    } else {
                        z3 = p3a.z(jn0Var2.b);
                    }
                    p3a.b(pageBlock, z3);
                    TL_iv.RichText i3 = p3a.i(jn0Var2.b);
                    if (i3 != null && p3a.i(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                        }
                    }
                }
                d5(jn0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public ix9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof ix9) {
            return (ix9) findFocus;
        }
        return null;
    }

    public j0a getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public qpd getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            iy9 iy9Var = this.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            jn0 jn0Var = new jn0(pageblockdocument, 0, 0);
            sd7 sd7Var = new sd7();
            jn0Var.g = sd7Var;
            sd7Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && xr1.t(str)) {
                    sd7 sd7Var2 = jn0Var.g;
                    sd7Var2.h = document;
                    sd7Var2.e = str;
                    sd7Var2.a = (byte) 1;
                    sd7Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                sd7Var.h = document;
                sd7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            z3(jn0Var);
            if (z) {
                sd7 sd7Var3 = jn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                x0a x0aVar = (x0a) identityHashMap.remove(sd7Var3);
                if (x0aVar != null) {
                    x0aVar.b();
                }
                x0a x0aVar2 = new x0a(this.q3, str, document, new fz9(this, sd7Var3, jn0Var, str));
                identityHashMap.put(sd7Var3, x0aVar2);
                x0aVar2.d();
            }
            iy9 iy9Var2 = this.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(jn0 jn0Var, boolean z) {
        View L1 = L1(jn0Var);
        if (L1 instanceof c3a) {
            c3a c3aVar = (c3a) L1;
            ix9 ix9Var = c3aVar.r;
            qmd qmdVar = c3aVar.J;
            if (qmdVar != null) {
                if (!z) {
                    ix9Var.P();
                    ix9Var.setSelection(0);
                    return;
                } else if (!qmdVar.g.isEmpty()) {
                    f3a m = c3aVar.w.m((TL_iv.pageTableCell) w50.g(1, c3aVar.J.g));
                    if (m != null) {
                        ix9 ix9Var2 = m.a;
                        ix9Var2.P();
                        ix9Var2.setSelection(ix9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (L1 instanceof p3a)) {
            p3a p3aVar = (p3a) L1;
            if (p3aVar.l()) {
                p3aVar.f();
                return;
            }
        }
        ix9 X3 = X3(L1);
        if (X3 == null) {
            i3(jn0Var);
            return;
        }
        X3.P();
        if (z) {
            X3.setSelection(X3.length());
        }
    }

    public final void h4(int i) {
        int i2;
        iy9 iy9Var;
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
        iy9 iy9Var2;
        int i10;
        int i11;
        int i12;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            boolean Q3 = Q3();
            sz9 sz9Var = this.s3;
            int i13 = 0;
            if (Q3) {
                int i14 = iz9Var.p0;
                int i15 = iz9Var.q0;
                int i16 = iz9Var.t0;
                int i17 = iz9Var.r0;
                int i18 = iz9Var.u0;
                boolean P3 = P3(i, i14, i15, i17, i16, i18);
                if (!P3) {
                    i9 = B2(i);
                } else {
                    i9 = 0;
                }
                iy9 iy9Var3 = this.U3;
                if (iy9Var3 != null) {
                    iy9Var3.d();
                }
                this.T3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    ix9 Z4 = Z4(i14, i19);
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
                if (z5 && (iy9Var2 = this.U3) != null) {
                    iy9Var2.h();
                }
                sz9Var.O();
                if (z5) {
                    y4();
                }
            } else if (D3()) {
                int i21 = iz9Var.p0;
                ix9 N2 = N2(i21);
                if (N2 != null && (y3 = de9.y(iz9Var.r0, iz9Var.u0, (length3 = N2.length()), 0)) < (w3 = de9.w(iz9Var.r0, iz9Var.u0, length3, 0))) {
                    if ((N2.c(y3, w3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iy9 iy9Var4 = this.U3;
                    if (iy9Var4 != null) {
                        iy9Var4.d();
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
                    iy9 iy9Var5 = this.U3;
                    if (iy9Var5 != null) {
                        iy9Var5.h();
                    }
                    sz9Var.O();
                    y4();
                }
            } else if (B3()) {
                int i22 = iz9Var.p0;
                ix9 x2 = x2(i22);
                if (x2 != null && (y2 = de9.y(iz9Var.r0, iz9Var.u0, (length2 = x2.length()), 0)) < (w2 = de9.w(iz9Var.r0, iz9Var.u0, length2, 0))) {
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
                    iy9 iy9Var6 = this.U3;
                    if (iy9Var6 != null) {
                        iy9Var6.d();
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
                    iy9 iy9Var7 = this.U3;
                    if (iy9Var7 != null) {
                        iy9Var7.h();
                    }
                    sz9Var.O();
                    y4();
                }
            } else {
                boolean L3 = L3();
                int i23 = iz9Var.p0;
                if (L3) {
                    ix9 t4 = t4(i23);
                    if (t4 != null && (y = de9.y(iz9Var.r0, iz9Var.u0, (length = t4.length()), 0)) < (w = de9.w(iz9Var.r0, iz9Var.u0, length, 0))) {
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
                        iy9 iy9Var8 = this.U3;
                        if (iy9Var8 != null) {
                            iy9Var8.d();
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
                        iy9 iy9Var9 = this.U3;
                        if (iy9Var9 != null) {
                            iy9Var9.h();
                        }
                        sz9Var.O();
                        y4();
                        return;
                    }
                    return;
                }
                int i24 = iz9Var.s0;
                int i25 = iz9Var.r0;
                int i26 = iz9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.A4.size()) {
                    int i27 = i;
                    boolean O3 = O3(i27, i23, i25, i24, i26);
                    boolean z6 = !O3;
                    if (!O3) {
                        i2 = B2(i27);
                    } else {
                        i2 = 0;
                    }
                    iy9 iy9Var10 = this.U3;
                    if (iy9Var10 != null) {
                        iy9Var10.d();
                    }
                    this.T3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        jn0 J4 = J4(i28);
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
                                    p3a z22 = z2(i28);
                                    if (z22 != null) {
                                        av4 styleDelegate = z22.getStyleDelegate();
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
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(p3a.z(J4.b));
                                        if (!O3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            r3a.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        r3a.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        p3a.b(J4.b, spannableStringBuilder);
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
                    if (z8 && (iy9Var = this.U3) != null) {
                        iy9Var.h();
                    }
                    sz9Var.O();
                    if (z8) {
                        y4();
                    }
                }
            }
        }
    }

    public final void h5(jn0 jn0Var, TL_iv.PageBlock pageBlock) {
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null) {
            return;
        }
        g5(jn0Var2, pageBlock, jn0Var2.c, jn0Var2.d, jn0Var2.e, jn0Var2.f);
    }

    public final void i2(Uri uri) {
        boolean contains;
        if (uri != null) {
            jn0 jn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                mk4.g(e, true);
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
            Utilities.e.b(new fe5(this, uri, z, str2, i, jn0Var));
        }
    }

    public final void i3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof p3a) {
            ((p3a) L1).A();
        } else if (L1 instanceof ww9) {
            ((ww9) L1).d.P();
        }
    }

    public final void i4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.i4(android.view.View):void");
    }

    public final void i5(jn0 jn0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(jn0Var2, jn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, jn0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, jn0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = jn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && jn0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        g5(jn0Var2, pageBlock, max, i2, z, z2);
    }

    public final void j2(t17 t17Var) {
        TL_iv.PageBlock pageblockvideo;
        uz9 uz9Var;
        String str = t17Var.h;
        if (str == null) {
            str = t17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        boolean c = t0a.c(t17Var);
        if (!t17Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        jn0 jn0Var = new jn0(pageblockvideo, 0, 0);
        jn0Var.g = Z3(t17Var, str2);
        z3(jn0Var);
        sd7 sd7Var = jn0Var.g;
        if (c) {
            W4(jn0Var, sd7Var, t17Var);
            uz9Var = this;
        } else {
            uz9Var = this;
            uz9Var.X4(jn0Var, sd7Var, str2, t17Var.b, t17Var.F, t17Var.G, t17Var.E);
        }
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        uz9Var.s3.onContentChanged();
    }

    public final void j3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof p3a) {
            p3a p3aVar = (p3a) L1;
            p3aVar.A();
            ix9 editText = p3aVar.getEditText();
            editText.setSelection(editText.length());
        } else if (L1 instanceof ww9) {
            ww9 ww9Var = (ww9) L1;
            ww9Var.d.P();
            ix9 editText2 = ww9Var.getEditText();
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
        ix9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        sz9 sz9Var = this.s3;
        iz9 iz9Var = this.y3;
        if (Q3) {
            int i = iz9Var.p0;
            int i2 = iz9Var.q0;
            if (i2 == iz9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = de9.y(iz9Var.r0, iz9Var.u0, (length5 = Z4.length()), 0)) < (w5 = de9.w(iz9Var.r0, iz9Var.u0, length5, 0))) {
                boolean h = r3a.h(Z4.getText(), y5, w5);
                iy9 iy9Var = this.U3;
                if (h) {
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    r3a.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    iy9 iy9Var2 = this.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    sz9Var.O();
                    y4();
                    return;
                }
                if (iy9Var != null) {
                    iy9Var.d();
                }
                if (r3a.g(Z4.getText(), y5, w5)) {
                    r3a.m(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    iy9 iy9Var3 = this.U3;
                    if (iy9Var3 != null) {
                        iy9Var3.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                t3(false);
                P4(Z4);
            }
        } else if (D3()) {
            int i3 = iz9Var.p0;
            ix9 N2 = N2(i3);
            if (N2 != null && (y4 = de9.y(iz9Var.r0, iz9Var.u0, (length4 = N2.length()), 0)) < (w4 = de9.w(iz9Var.r0, iz9Var.u0, length4, 0))) {
                boolean h2 = r3a.h(N2.getText(), y4, w4);
                iy9 iy9Var4 = this.U3;
                if (h2) {
                    if (iy9Var4 != null) {
                        iy9Var4.d();
                    }
                    r3a.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    iy9 iy9Var5 = this.U3;
                    if (iy9Var5 != null) {
                        iy9Var5.h();
                    }
                    sz9Var.O();
                    y4();
                    return;
                }
                if (iy9Var4 != null) {
                    iy9Var4.d();
                }
                if (r3a.g(N2.getText(), y4, w4)) {
                    r3a.m(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    iy9 iy9Var6 = this.U3;
                    if (iy9Var6 != null) {
                        iy9Var6.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                t3(false);
                P4(N2);
            }
        } else if (B3()) {
            int i4 = iz9Var.p0;
            ix9 x2 = x2(i4);
            if (x2 != null && (y3 = de9.y(iz9Var.r0, iz9Var.u0, (length3 = x2.length()), 0)) < (w3 = de9.w(iz9Var.r0, iz9Var.u0, length3, 0))) {
                boolean h3 = r3a.h(x2.getText(), y3, w3);
                iy9 iy9Var7 = this.U3;
                if (h3) {
                    if (iy9Var7 != null) {
                        iy9Var7.d();
                    }
                    r3a.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    iy9 iy9Var8 = this.U3;
                    if (iy9Var8 != null) {
                        iy9Var8.h();
                    }
                    sz9Var.O();
                    y4();
                    return;
                }
                if (iy9Var7 != null) {
                    iy9Var7.d();
                }
                if (r3a.g(x2.getText(), y3, w3)) {
                    r3a.m(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    iy9 iy9Var9 = this.U3;
                    if (iy9Var9 != null) {
                        iy9Var9.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                t3(false);
                P4(x2);
            }
        } else if (L3()) {
            int i5 = iz9Var.p0;
            ix9 t4 = t4(i5);
            if (t4 != null && (y2 = de9.y(iz9Var.r0, iz9Var.u0, (length2 = t4.length()), 0)) < (w2 = de9.w(iz9Var.r0, iz9Var.u0, length2, 0))) {
                boolean h4 = r3a.h(t4.getText(), y2, w2);
                iy9 iy9Var10 = this.U3;
                if (h4) {
                    if (iy9Var10 != null) {
                        iy9Var10.d();
                    }
                    r3a.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    iy9 iy9Var11 = this.U3;
                    if (iy9Var11 != null) {
                        iy9Var11.h();
                    }
                    sz9Var.O();
                    y4();
                    return;
                }
                if (iy9Var10 != null) {
                    iy9Var10.d();
                }
                if (r3a.g(t4.getText(), y2, w2)) {
                    r3a.m(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    iy9 iy9Var12 = this.U3;
                    if (iy9Var12 != null) {
                        iy9Var12.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t3(false);
                P4(t4);
            }
        } else {
            p3a R4 = R4();
            if (R4 == null || (y = de9.y(iz9Var.r0, iz9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = de9.w(iz9Var.r0, iz9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = r3a.h(R4.getEditText().getText(), y, w);
            iy9 iy9Var13 = this.U3;
            if (h5) {
                if (iy9Var13 != null) {
                    iy9Var13.d();
                }
                r3a.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                iy9 iy9Var14 = this.U3;
                if (iy9Var14 != null) {
                    iy9Var14.h();
                }
                sz9Var.O();
                y4();
                return;
            }
            if (iy9Var13 != null) {
                iy9Var13.d();
            }
            if (r3a.g(R4.getEditText().getText(), y, w)) {
                r3a.m(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                iy9 iy9Var15 = this.U3;
                if (iy9Var15 != null) {
                    iy9Var15.h();
                }
                y4();
            }
            ix9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            t3(false);
            P4(R4.getEditText());
        }
    }

    public final jn0 j5() {
        iz9 iz9Var;
        int i;
        jn0 V2 = V2();
        if (V2 == null && (iz9Var = this.y3) != null && iz9Var.w() && (i = iz9Var.p0) == iz9Var.s0) {
            return J4(i);
        }
        return V2;
    }

    public final void k2(c3a c3aVar) {
        c3a c3aVar2 = this.t4;
        if (c3aVar2 != null && c3aVar2 != c3aVar) {
            LinkedHashSet linkedHashSet = c3aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                c3aVar2.w.invalidate();
                c3aVar2.v();
            }
        }
        this.t4 = c3aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        c3aVar.setCellSelectionListener(this.x4);
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            iz9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof p3a) {
            p3a p3aVar = (p3a) L1;
            p3aVar.A();
            p3aVar.getEditText().setSelection(0);
        } else if (L1 instanceof ww9) {
            ww9 ww9Var = (ww9) L1;
            ww9Var.d.P();
            ww9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        ix9 editText;
        Runnable ly9Var;
        int length;
        final int y;
        final int w;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w()) {
            if (Q3()) {
                int i = iz9Var.p0;
                int i2 = iz9Var.q0;
                if (i2 == iz9Var.t0) {
                    editText = Z4(i, i2);
                    ly9Var = new sy9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (D3()) {
                int i3 = iz9Var.p0;
                editText = N2(i3);
                ly9Var = new ky9(this, i3, (byte) 0);
            } else if (B3()) {
                int i4 = iz9Var.p0;
                editText = x2(i4);
                ly9Var = new ky9(this, i4, (byte) 1);
            } else if (L3()) {
                int i5 = iz9Var.p0;
                editText = t4(i5);
                ly9Var = new ky9(this, i5, (byte) 2);
            } else {
                p3a R4 = R4();
                if (R4 != null) {
                    editText = R4.getEditText();
                    ly9Var = new ly9(R4, (byte) 0);
                } else {
                    return;
                }
            }
            final ix9 ix9Var = editText;
            final Runnable runnable = ly9Var;
            if (ix9Var != null && (y = de9.y(iz9Var.r0, iz9Var.u0, (length = ix9Var.length()), 0)) <= (w = de9.w(iz9Var.r0, iz9Var.u0, length, 0))) {
                Editable text = ix9Var.getText();
                int i6 = fz6.h;
                String str = null;
                if (text != null) {
                    fz6[] fz6VarArr = (fz6[]) text.getSpans(y, w, fz6.class);
                    if (fz6VarArr.length > 0) {
                        str = fz6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = ix9Var.getText().subSequence(y, w).toString();
                }
                final float M = an.M(pxa.S0 + 4);
                int i7 = ord.A6;
                krd krdVar = this.r3;
                final int u0 = ord.u0(i7, krdVar);
                ib2.p0(getContext(), str, new qhe() {
                    @Override
                    public final void a(Object obj) {
                        fz6 a;
                        String str2 = (String) obj;
                        uz9 uz9Var = uz9.this;
                        uz9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = fz6.a(str2, u0, M)) == null) {
                            return;
                        }
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                        }
                        iz9 iz9Var2 = uz9Var.y3;
                        if (iz9Var2 != null) {
                            iz9Var2.e(false);
                        }
                        ix9 ix9Var2 = ix9Var;
                        ix9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = ix9Var2.getText();
                        int max = Math.max(0, Math.min(y, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                        runnable.run();
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                        }
                        uz9Var.s3.onContentChanged();
                        int min = Math.min(max + 1, ix9Var2.length());
                        ix9Var2.P();
                        uz9Var.post(new xy9(ix9Var2, min, (byte) 3));
                    }
                }, krdVar);
            }
        }
    }

    public final void k5(float f, float f2) {
        TL_iv.pageTableCell o;
        c3a c3aVar = this.t4;
        if (this.M3 && c3aVar != null && this.I3 == c3aVar && (o = c3aVar.o((int) ((f - c3aVar.getLeft()) - getLeft()), (int) ((f2 - c3aVar.getTop()) - getTop()))) != null && o != this.P3) {
            this.P3 = o;
            c3aVar.y(this.O3, o);
        }
    }

    public final lz9 l2() {
        int i;
        int i2;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w() && !L3()) {
            jn0 J4 = J4(iz9Var.p0);
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(J4);
            int indexOf2 = arrayList.indexOf(J4(iz9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    jn0 jn0Var = (jn0) arrayList.get(i3);
                    if (jn0Var.i || C3(jn0Var)) {
                        return null;
                    }
                }
                return new lz9(this, i, i2, iz9Var.r0, iz9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void l4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.l4():void");
    }

    public final void l5() {
        p3a p3aVar;
        jn0 jn0Var;
        m3a m3aVar;
        yo9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof p3a) && (jn0Var = (p3aVar = (p3a) childAt).y) != null && (m3aVar = p3aVar.H) != null) {
                p3aVar.d(jn0Var, m3aVar, p3aVar.I);
            }
        }
        post(new qy9(this, itemAnimator, (byte) 0));
    }

    public final int m2(int i) {
        ix9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        p3a z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        jn0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return p3a.y(J4.b).length();
    }

    public final boolean m3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.m3(android.view.KeyEvent):boolean");
    }

    public final void m4(int i) {
        View L4 = L4(i);
        if (L4 instanceof pw9) {
            ((pw9) L4).b();
        }
    }

    public final void m5(jn0 jn0Var, String str) {
        jn0 jn0Var2;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    iy9 iy9Var = this.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    p3a z2 = z2(this.w3.indexOf(jn0Var));
                    if (z2 != null && (jn0Var2 = z2.y) != null) {
                        z2.J(jn0Var2.b, true);
                        z2.L = null;
                        z2.B();
                    }
                    iy9 iy9Var2 = this.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                }
            }
        }
    }

    public final r7c n2() {
        if (p3()) {
            ArrayList<TL_iv.PageBlock> e3 = e3();
            if (e3.isEmpty()) {
                return null;
            }
            r7c r7cVar = new r7c();
            r7cVar.blocks = e3;
            r7cVar.photos = G2();
            r7cVar.documents = D2();
            return r7cVar;
        }
        return null;
    }

    public final boolean n3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.n3(android.view.MotionEvent):boolean");
    }

    public final void n4(int i) {
        jn0 J4 = J4(i);
        ix9 N2 = N2(i);
        if (C3(J4) && N2 != null) {
            ((TL_iv.pageBlockDetails) J4.b).title = r3a.f(N2.getText());
        }
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        jn0 jn0Var;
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
            uz9 uz9Var = this;
            ArrayList arrayList2 = uz9Var.w3;
            jn0 jn0Var2 = (jn0) arrayList2.get(i9);
            if (jn0Var2.k.size() > i8 || (i5 = jn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (jn0Var2.d > 0) {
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
            boolean J3 = J3(jn0Var2.b);
            if (!J3) {
                TL_iv.PageBlock pageBlock = jn0Var2.b;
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
                O2(jn0Var2, arrayList3);
            }
            while (i11 < i7) {
                jn0 jn0Var3 = (jn0) arrayList2.get(i11);
                if (jn0Var3.k.size() > i8) {
                    break;
                }
                jn0Var = jn0Var2;
                int i12 = jn0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (J3(jn0Var3.b)) {
                            O2(jn0Var3, arrayList3);
                            i11++;
                            jn0Var2 = jn0Var;
                        }
                    } else {
                        if (jn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        uz9 uz9Var2 = uz9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = uz9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        uz9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        jn0Var2 = jn0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            jn0Var = jn0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!J3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = xr1.o(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = jn0Var.e;
                    tL_pageListOrderedItemText.checked = jn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = jn0Var.e;
                    tL_pageListItemText.checked = jn0Var.f;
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
                        tL_pageListOrderedItemBlocks.num = xr1.o(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = jn0Var.e;
                        tL_pageListOrderedItemBlocks.checked = jn0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = jn0Var.e;
                        tL_pageListItemBlocks.checked = jn0Var.f;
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

    public final boolean o3(defpackage.c3a r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.o3(c3a, int, int):boolean");
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof p3a) {
            ((p3a) L4).v();
        }
    }

    public final void o5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.o5(java.lang.CharSequence):void");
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
                int M = (an.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new ky9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        ix9 editText;
        int length;
        int y;
        int w;
        Editable text;
        i0a[] i0aVarArr;
        iz9 iz9Var = this.y3;
        if (iz9Var != null && iz9Var.w() && iz9Var.p0 == iz9Var.s0) {
            if (Q3()) {
                int i = iz9Var.p0;
                int i2 = iz9Var.q0;
                if (i2 == iz9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = de9.y(iz9Var.r0, iz9Var.u0, (length = editText.length()), 0)) < (w = de9.w(iz9Var.r0, iz9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (i0a i0aVar : (i0a[]) text.getSpans(y, w, i0a.class)) {
                                if (text.getSpanStart(i0aVar) >= w || text.getSpanEnd(i0aVar) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(iz9Var.p0);
                } else if (B3()) {
                    editText = x2(iz9Var.p0);
                } else if (L3()) {
                    editText = t4(iz9Var.p0);
                } else {
                    p3a R4 = R4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.p3():boolean");
    }

    public final void p4(int i, int i2) {
        f3a m;
        View L4 = L4(i);
        if (L4 instanceof c3a) {
            c3a c3aVar = (c3a) L4;
            if (i2 == 0) {
                c3aVar.w();
                return;
            }
            TL_iv.pageTableCell h = c3aVar.h(i2);
            if (h != null && (m = c3aVar.getGrid().m(h)) != null) {
                qmd.d(h, m.a.getText());
            }
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((jn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(jn0 jn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (jn0Var != null && (indexOf = (arrayList = this.w3).indexOf(jn0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            jn0 jn0Var2 = (jn0) arrayList.get(indexOf);
            if (jn0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = jn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((jn0) arrayList.get(indexOf - 1)).c < jn0Var2.c) {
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
            for (sd7 sd7Var : W3((jn0) arrayList.get(i))) {
                if (sd7Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(ix9 ix9Var) {
        if (ix9Var == null) {
            return;
        }
        ix9Var.g2 = this.u3;
        ix9Var.setInlineButtonContext(this.q3);
        ix9Var.setInlineButtonClickListener(new uy9(this));
    }

    public final boolean s2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size() && J3(((jn0) arrayList.get(i)).b) && ((jn0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p3a) {
                p3a p3aVar = (p3a) childAt;
                p3aVar.f.m();
                p3aVar.h.m();
            } else if (childAt instanceof c3a) {
                c3a c3aVar = (c3a) childAt;
                e3a e3aVar = c3aVar.w;
                c3aVar.r.m();
                for (int i2 = 0; i2 < e3aVar.getChildCount(); i2++) {
                    View childAt2 = e3aVar.getChildAt(i2);
                    if (childAt2 instanceof f3a) {
                        ((f3a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof pw9) {
                ((pw9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof p3a) || (layout = ((p3a) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(vh7 vh7Var) {
        this.t3 = vh7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, z0a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((jn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((jn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        iz9 iz9Var = this.y3;
        if (iz9Var != null) {
            if (z) {
                iz9Var.e(false);
            } else {
                an.r(iz9Var.m0);
                iz9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final ix9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof p3a) {
            return ((p3a) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(jn0 jn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (jn0Var == null || (indexOf = (arrayList = this.w3).indexOf(jn0Var)) < 0 || jn0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((jn0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean u3(int i) {
        if (((jn0) this.w3.get(i)).c + 1 <= kq7.w1(this.q3).r4.p0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean v2() {
        iy9 iy9Var = this.U3;
        if (iy9Var != null) {
            if (iy9Var.e || !iy9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        boolean z3;
        jn0 jn0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                jn0 jn0Var2 = (jn0) arrayList.get(i);
                if (z) {
                    if (jn0Var2.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (jn0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = jn0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || s2(i)) && u3(i)) {
                        if (i > 0) {
                            jn0Var = (jn0) arrayList.get(i - 1);
                        } else {
                            jn0Var = null;
                        }
                        if (z3) {
                            jn0Var2.c = 1;
                            if (jn0Var != null && jn0Var.d > 0) {
                                i3 = 1;
                            }
                            jn0Var2.d = i3;
                            return true;
                        }
                        jn0Var2.c = jn0Var.c;
                        if (jn0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jn0Var2.d = i2;
                        jn0Var2.e = false;
                        jn0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((jn0) arrayList.get(i - 1)).c >= jn0Var2.c)) && u3(i)) {
                    jn0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(jn0 jn0Var, sd7 sd7Var) {
        sz9 sz9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (sd7Var == null) {
            for (sd7 sd7Var2 : W3(jn0Var)) {
                x0a x0aVar = (x0a) identityHashMap2.remove(sd7Var2);
                if (x0aVar != null) {
                    x0aVar.b();
                }
                t0a t0aVar = (t0a) identityHashMap.remove(sd7Var2);
                if (t0aVar != null) {
                    t0aVar.a();
                }
            }
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(jn0Var);
            if (indexOf >= 0) {
                iy9 iy9Var = this.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                arrayList.remove(indexOf);
                this.j3.O(true);
                iy9 iy9Var2 = this.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
            }
            sz9Var.onContentChanged();
            return;
        }
        x0a x0aVar2 = (x0a) identityHashMap2.remove(sd7Var);
        if (x0aVar2 != null) {
            x0aVar2.b();
        }
        t0a t0aVar2 = (t0a) identityHashMap.remove(sd7Var);
        if (t0aVar2 != null) {
            t0aVar2.a();
        }
        iy9 iy9Var3 = this.U3;
        if (iy9Var3 != null) {
            iy9Var3.d();
        }
        A4(jn0Var, sd7Var);
        iy9 iy9Var4 = this.U3;
        if (iy9Var4 != null) {
            iy9Var4.h();
        }
        sz9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        jn0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i == i2) {
                I2 = (jn0) this.w3.get(i);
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
                iy9 iy9Var = this.U3;
                if (iy9Var != null) {
                    iy9Var.d();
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
                    jn0 jn0Var = (jn0) arrayList.get(i);
                    if (jn0Var.c >= 1 && (i == 0 || ((jn0) arrayList.get(i - 1)).c < jn0Var.c)) {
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
                    if (findFocus() instanceof ix9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    iy9 iy9Var2 = this.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final ix9 x2(int i) {
        View L4 = L4(i);
        if (L4 instanceof pw9) {
            return ((pw9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(jn0 jn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = jn0Var.k;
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
                jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                jn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    jn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = t2a.b;
                lce M = lce.M(t2a.class);
                M.H = jn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(jn0Var2);
            }
        }
    }

    public final void x4(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof r0a) {
            r0a r0aVar = (r0a) L1;
            ArrayList arrayList = r0aVar.H;
            if (r0aVar.a != null) {
                r0aVar.p();
                if (r0aVar.d0 >= arrayList.size()) {
                    r0aVar.d0 = Math.max(0, arrayList.size() - 1);
                }
                r0aVar.q(false);
                r0aVar.requestLayout();
                r0aVar.invalidate();
            }
        }
    }

    public final void y2(int i) {
        jn0 jn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        jn0 jn0Var2 = (jn0) arrayList.get(i);
        int i3 = jn0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            jn0Var2.c = i4;
            if (i4 == 0) {
                jn0Var2.d = 0;
                jn0Var2.e = false;
                jn0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (jn0Var = (jn0) arrayList.get(i)).c) > i3) {
                    jn0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void y3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.y3():void");
    }

    public final void y4() {
        post(new bb2(this, (byte) 3));
    }

    public final p3a z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (!(m instanceof p3a)) {
            return null;
        }
        return (p3a) m;
    }

    public final void z3(defpackage.jn0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.z3(jn0):void");
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            jn0 jn0Var = (jn0) arrayList.get(max);
            if (jn0Var.c > 0) {
                View L1 = L1(jn0Var);
                if (L1 instanceof p3a) {
                    ((p3a) L1).F();
                }
            }
        }
    }
}
