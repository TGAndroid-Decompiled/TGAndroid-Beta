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
public final class ky9 extends qsc {
    public static final ArrayList E4 = new ArrayList();
    public final v4c A3;
    public final d99 A4;
    public int B3;
    public final ArrayList B4;
    public int C3;
    public ar9 C4;
    public int D3;
    public int D4;
    public boolean E3;
    public float F3;
    public float G3;
    public float H3;
    public float I3;
    public View J3;
    public la2 K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public boolean O3;
    public TL_iv.pageTableCell P3;
    public TL_iv.pageTableCell Q3;
    public long R3;
    public float S3;
    public float T3;
    public boolean U3;
    public xw9 V3;
    public int W3;
    public yv9 X3;
    public final na2 Y3;
    public ArrayList Z3;
    public int a4;
    public int b4;
    public int c4;
    public boolean d4;
    public mm0 e4;
    public boolean f4;
    public final cy9 g4;
    public final ix9 h4;
    public final dy9 i4;
    public final ey9 j4;
    public final fy9 k4;
    public final IdentityHashMap l4;
    public final IdentityHashMap m4;
    public mm0 n4;
    public mm0 o4;
    public final gy9 p4;
    public final px9 q4;
    public final int r3;
    public final qx9 r4;
    public final f6c s3;
    public final rx9 s4;
    public final iy9 t3;
    public final sx9 t4;
    public ug7 u3;
    public t1a u4;
    public boolean v3;
    public y56 v4;
    public TL_iv.RichMessage w3;
    public int w4;
    public final ArrayList x3;
    public int x4;
    public final HashMap y3;
    public final jx9 y4;
    public final xx9 z3;
    public final tx9 z4;

    public ky9(Context context, int i, f6c f6cVar, iy9 iy9Var) {
        super(context, i, 0, false, new zx8(r1, (byte) 14), new dp9(r1, (byte) 5), null, f6cVar);
        this.v3 = true;
        this.x3 = new ArrayList();
        this.y3 = new HashMap();
        this.B3 = -1;
        this.C3 = -1;
        this.D3 = 0;
        this.Y3 = new na2(this, (byte) 3);
        this.d4 = true;
        this.g4 = new cy9(this);
        this.h4 = new ix9(this);
        this.i4 = new dy9(this);
        this.j4 = new ey9(this);
        this.k4 = new fy9(this);
        this.l4 = new IdentityHashMap();
        this.m4 = new IdentityHashMap();
        this.p4 = new gy9(this);
        this.q4 = new px9(this);
        this.r4 = new qx9(this);
        this.s4 = new rx9(this);
        this.t4 = new sx9(this);
        this.w4 = -1;
        this.x4 = -1;
        this.y4 = new jx9(this);
        this.z4 = new tx9(this);
        d99 d99Var = new d99(this, (byte) 6);
        this.A4 = d99Var;
        this.B4 = new ArrayList();
        this.D4 = -1;
        ky9[] ky9VarArr = {this};
        this.r3 = i;
        this.s3 = f6cVar;
        this.t3 = iy9Var;
        this.k3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new zx8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        G1(true);
        xx9 xx9Var = new xx9(this, iy9Var);
        this.z3 = xx9Var;
        xx9Var.Q(this);
        xx9Var.z0 = this.j3;
        v4c m = xx9Var.m(context);
        this.A3 = m;
        cm.E2(m);
        xx9Var.D = new zx9(this, iy9Var);
        l(new kl1(this, iy9Var, (byte) 11));
        this.V3 = new xw9(d99Var);
    }

    public static boolean A3(mm0 mm0Var) {
        if (mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !g2a.y(pageBlock).isEmpty()) {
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

    public static boolean I3(mm0 mm0Var) {
        if (mm0Var != null && !mm0Var.i && !A3(mm0Var) && (mm0Var.b instanceof TL_iv.pageBlockParagraph) && mm0Var.c == 0 && mm0Var.d == 0 && !mm0Var.e && mm0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void M2(mm0 mm0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            nc7 nc7Var = mm0Var.g;
            if (nc7Var != null && nc7Var.b()) {
                TL_iv.PageBlock pageBlock2 = mm0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        mm0Var.b.caption.text = new TL_iv.textEmpty();
                        mm0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mm0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            nc7 nc7Var2 = mm0Var.g;
            if (nc7Var2 != null && nc7Var2.b()) {
                TL_iv.PageBlock pageBlock3 = mm0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        mm0Var.b.caption.text = new TL_iv.textEmpty();
                        mm0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mm0Var.b);
                }
            }
        } else {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock4 = mm0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock4);
                List U3 = U3(mm0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; j3 != null && i3 < j3.size() && i3 < U3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i3);
                    if (((nc7) U3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            dv9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (mm0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = mm0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = mm0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    dv9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                nc7 nc7Var3 = mm0Var.g;
                if (nc7Var3 != null && nc7Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = mm0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            mm0Var.b.caption.text = new TL_iv.textEmpty();
                            mm0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(mm0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                nc7 nc7Var4 = mm0Var.g;
                if (nc7Var4 != null && (document = nc7Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (nc7Var4 != null && nc7Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = mm0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        dv9.d(pageBlock7);
                        arrayList.add(mm0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = bz9.Q;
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
                    arrayList.add(mm0Var.b);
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
                                    k1c.c(pagetablecell, "");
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
                            mm0 mm0Var = new mm0(pageBlock, i, i2);
                            mm0Var.e = z2;
                            mm0Var.f = z3;
                            arrayList.add(mm0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new mm0(pageBlock, i, z ? 1 : 0));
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

    public static TL_iv.PageBlock Q3(mm0 mm0Var, nc7 nc7Var) {
        int i;
        boolean E3 = E3(mm0Var.b);
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock);
            ArrayList arrayList = mm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(nc7Var);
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

    public static void R3(defpackage.ky9[] r20, java.util.ArrayList r21, defpackage.ksc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.R3(ky9[], java.util.ArrayList, ksc):void");
    }

    public static List U3(mm0 mm0Var) {
        if (mm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(mm0Var.b)) {
            ArrayList arrayList = mm0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        nc7 nc7Var = mm0Var.g;
        if (nc7Var != null) {
            return Collections.singletonList(nc7Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mm0 mm0Var = new mm0(pageblockparagraph, i, i2);
        mm0Var.e = z;
        mm0Var.f = z2;
        arrayList.add(mm0Var);
    }

    public static yv9 V3(View view) {
        if (view instanceof g2a) {
            return ((g2a) view).getEditText();
        }
        if (view instanceof ev9) {
            return ((ev9) view).getCaptionEditText();
        }
        if (view instanceof lv9) {
            return ((lv9) view).getEditText();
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

    public static t1a X2(yv9 yv9Var) {
        for (ViewParent parent = yv9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof t1a) {
                return (t1a) parent;
            }
        }
        return null;
    }

    public static nc7 X3(p07 p07Var, String str) {
        boolean z;
        int i;
        nc7 nc7Var = new nc7();
        nc7Var.b = p07Var.b;
        nc7Var.e = str;
        nc7Var.j = p07Var.F;
        nc7Var.k = p07Var.G;
        String str2 = p07Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = p07Var.J;
        }
        nc7Var.l = i;
        if (!z) {
            i2 = p07Var.K;
        }
        nc7Var.m = i2;
        nc7Var.a = (byte) 1;
        nc7Var.f = 0.0f;
        return nc7Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(i2a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!k1c.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                        arrayList.add(new mm0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        Z2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        mm0 mm0Var = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                        mm0Var.i = true;
                        arrayList.add(mm0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = hv9.a();
                        Z2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((mm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new mm0(pageBlock, 0, 0));
                    }
                } else {
                    R2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout Z4(t1a t1aVar, boolean z) {
        int i;
        w1a m;
        k1c model = t1aVar.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : t1aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (k1c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = t1aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return t1aVar;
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

    public static int[] l5(t1a t1aVar) {
        int i;
        int i2;
        k1c k1cVar = t1aVar.J;
        if (k1cVar != null) {
            i = k1cVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            yv9 m = t1aVar.m(i);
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

    public static boolean o3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !G3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean o4(yv9 yv9Var, float f, float f2) {
        int[] iArr;
        if (yv9Var != null && yv9Var.getVisibility() == 0) {
            yv9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= yv9Var.getWidth() && f4 <= yv9Var.getHeight()) {
                int offsetForPosition = yv9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                yv9Var.Q();
                yv9Var.setSelection(Math.max(0, Math.min(offsetForPosition, yv9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, mm0 mm0Var, boolean z) {
        int i2;
        if (mm0Var == null) {
            return cm.M(2.0f);
        }
        if (z) {
            i2 = mm0Var.l;
        } else {
            i2 = mm0Var.m;
        }
        int size = mm0Var.k.size() - i2;
        return le9.y(16.0f, Math.max(0, i - size), cm.M(2.0f));
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                ((g2a) childAt).setLocked(z);
            } else if (childAt instanceof t1a) {
                ((t1a) childAt).setLocked(z);
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).setLocked(z);
            } else if (childAt instanceof pv9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(mm0 mm0Var, mm0 mm0Var2) {
        ArrayList arrayList = mm0Var.k;
        int i = 0;
        if (mm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mm0Var2.k;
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
            arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            boolean z = mm0Var.i;
            ArrayList arrayList2 = mm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new x11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mm0 mm0Var2 = (mm0) arrayList.get(i3);
            ArrayList arrayList3 = mm0Var2.k;
            if (arrayList3.size() == 1 && (mm0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mm0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.y3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mm0Var2.b = pageblockblockquote;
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
            ArrayList arrayList = this.x3;
            if (i < arrayList.size()) {
                mm0 mm0Var = (mm0) arrayList.get(i);
                if (mm0Var.c > 0 && mm0Var.d > 0 && !H3(mm0Var.b)) {
                    int i2 = mm0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        mm0 mm0Var2 = (mm0) arrayList.get(i4);
                        int i5 = mm0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !H3(mm0Var2.b)) {
                            if (mm0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    mm0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList B2() {
        TLRPC.Document document;
        nc7 nc7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.x3;
            if (i < arrayList2.size()) {
                mm0 mm0Var = (mm0) arrayList2.get(i);
                if ((mm0Var.b instanceof TL_iv.pageBlockDocument) && (nc7Var = mm0Var.g) != null && nc7Var.b() && (document2 = mm0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) mm0Var.b).document_id = document2.id;
                }
                for (nc7 nc7Var2 : U3(mm0Var)) {
                    if (nc7Var2.b() && (document = nc7Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(nc7Var2.h);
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
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0 && A3(H4(i))) {
            return true;
        }
        return false;
    }

    public final void B4(String str) {
        xx9 xx9Var = this.z3;
        Z1(xx9Var.p0, xx9Var.r0, xx9Var.s0, xx9Var.u0, str.split("\n", -1));
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                if (nc7Var.b() && (document = nc7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(nc7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final nc7 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                nc7 nc7Var = new nc7();
                nc7Var.c = true;
                nc7Var.a = (byte) 2;
                nc7Var.h = V2;
                nc7Var.i = V2;
                return nc7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                nc7 nc7Var2 = new nc7();
                nc7Var2.d = true;
                nc7Var2.a = (byte) 2;
                nc7Var2.h = V22;
                return nc7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    nc7 nc7Var3 = new nc7();
                    nc7Var3.b = true;
                    nc7Var3.a = (byte) 2;
                    nc7Var3.h = V23;
                    nc7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            nc7Var3.j = tL_documentAttributeVideo.w;
                            nc7Var3.k = tL_documentAttributeVideo.h;
                            return nc7Var3;
                        }
                    }
                    return nc7Var3;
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
                        if (i3 < this.x3.size()) {
                            for (nc7 nc7Var4 : U3((mm0) this.x3.get(i3))) {
                                if (nc7Var4 != null && (photo = nc7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            TL_iv.RichMessage richMessage = this.w3;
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
                            HashMap hashMap = iz9.a;
                            synchronized (iz9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) iz9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    nc7 nc7Var5 = new nc7();
                    nc7Var5.a = (byte) 2;
                    nc7Var5.g = photo;
                    nc7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
                    if (x != null) {
                        nc7Var5.j = x.w;
                        nc7Var5.k = x.h;
                    }
                    return nc7Var5;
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
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                if (nc7Var.b() && (photo = nc7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(nc7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(mm0 mm0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.w3 != null && mm0Var != null && (pageBlock = mm0Var.b) != null) {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock2 = mm0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock2);
                mm0Var.h = new ArrayList();
                if (j3 != null) {
                    for (int i = 0; i < j3.size(); i++) {
                        nc7 C4 = C4((TL_iv.PageBlock) j3.get(i));
                        ArrayList arrayList = mm0Var.h;
                        if (C4 == null) {
                            C4 = new nc7();
                        }
                        arrayList.add(C4);
                    }
                    return;
                }
                return;
            }
            nc7 C42 = C4(pageBlock2);
            if (C42 != null) {
                mm0Var.g = C42;
            }
        }
    }

    public final ArrayList E2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.x3;
            if (i < arrayList2.size()) {
                for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                    if (nc7Var.b() && (photo = nc7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(nc7Var.g);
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
            mm0 mm0Var = (mm0) obj;
            boolean E3 = E3(mm0Var.b);
            TL_iv.PageBlock pageBlock = mm0Var.b;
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
                        nc7 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mm0Var.h = arrayList4;
                    arrayList2.add(mm0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(mm0Var);
            } else {
                nc7 C42 = C4(pageBlock);
                if (C42 != null) {
                    mm0Var.g = C42;
                    arrayList2.add(mm0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void F2() {
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.h();
        }
        ArrayList arrayList = this.x3;
        SpannableStringBuilder g = pz9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.y3;
        hashMap.clear();
        this.w3 = null;
        Z2(arrayList, pz9.b(g), hashMap);
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.onContentChanged();
            iy9Var.R();
        }
    }

    public final void F4(int i, int i2, int i3) {
        yv9 editText;
        if (i >= 0) {
            View m = this.j3.m(i);
            if (m instanceof g2a) {
                g2a g2aVar = (g2a) m;
                if (i2 == 1 && g2aVar.l()) {
                    editText = g2aVar.getAuthorEditText();
                } else {
                    editText = g2aVar.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof t1a) {
                t1a t1aVar = (t1a) m;
                yv9 m2 = t1aVar.m(i2);
                if (m2 == null) {
                    m2 = t1aVar.m(0);
                }
                if (m2 != null) {
                    m2.Q();
                    m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
                }
            } else if (m instanceof ev9) {
                yv9 captionEditText = ((ev9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final mm0 G2() {
        int i;
        mm0 H4;
        mm0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        xx9 xx9Var = this.z3;
        if (xx9Var != null && (i = xx9Var.p0) >= 0 && (H4 = H4(i)) != null) {
            return H4;
        }
        return null;
    }

    public final void G4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof uu9) {
                uu9 uu9Var = (uu9) childAt;
                uu9Var.b.a(uu9Var.a, new dp9(uu9Var, (byte) 2));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        xx9 xx9Var = this.z3;
        int i = xx9Var.p0;
        int i2 = xx9Var.r0;
        int i3 = xx9Var.s0;
        if (!Z1(i, i2, i3, xx9Var.u0, new String[]{""})) {
            if (i > i3) {
                i3 = i;
                i = i3;
            }
            ArrayList arrayList2 = new ArrayList();
            int max = Math.max(0, i);
            while (true) {
                arrayList = this.x3;
                if (max > i3) {
                    break;
                }
                ArrayList arrayList3 = this.B4;
                if (max >= arrayList3.size()) {
                    break;
                }
                mm0 mm0Var = (mm0) arrayList3.get(max);
                if (mm0Var.t == 0 && arrayList.indexOf(mm0Var) >= 0) {
                    arrayList2.add(mm0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.y3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((mm0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                A2();
                Z3();
                A4();
                xx9Var.e(false);
                this.k3.O(false);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                post(new ex9(this, (mm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final mm0 H4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.B4;
            if (i < arrayList.size()) {
                return (mm0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean I2() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            xx9Var.e(false);
            return true;
        } else if (this.u4 == null) {
            return false;
        } else {
            P2();
            return true;
        }
    }

    public final void I4() {
        ArrayList arrayList = this.x3;
        arrayList.clear();
        arrayList.add(new mm0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.k3.O(false);
    }

    public final void J2() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null) {
            xx9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.l4;
        for (nz9 nz9Var : identityHashMap.values()) {
            nz9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.m4;
        for (jz9 jz9Var : identityHashMap2.values()) {
            jz9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        mm0 H4;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0 && i >= 0 && i < this.B4.size() && xx9Var.q0 == 1 && xx9Var.t0 == 1 && (H4 = H4(i)) != null && g2a.n(H4.b)) {
            return true;
        }
        return false;
    }

    public final View J4(int i) {
        if (i < 0) {
            return null;
        }
        return this.j3.m(i);
    }

    @Override
    public final boolean K1() {
        return this.f4;
    }

    public final int K2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.x3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (A3((mm0) arrayList.get(i3))) {
                i2++;
            } else if (((mm0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean K3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    mm0 mm0Var = (mm0) arrayList.get(i);
                    if (!mm0Var.i && !A3(mm0Var)) {
                        if (!mm0Var.k.isEmpty() || g2a.n(mm0Var.b)) {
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
        ArrayList arrayList = this.x3;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            int indexOf = arrayList.indexOf(H4(xx9Var.p0));
            int indexOf2 = arrayList.indexOf(H4(xx9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        mm0 T2 = T2();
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

    public final yv9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (!(J4 instanceof lv9)) {
            return null;
        }
        return ((lv9) J4).getEditText();
    }

    public final boolean L3() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            int i = xx9Var.p0;
            int i2 = xx9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mm0 H4 = H4(i);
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
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            if (O3()) {
                int i5 = xx9Var.p0;
                int i6 = xx9Var.q0;
                int i7 = xx9Var.t0;
                int i8 = xx9Var.r0;
                int i9 = xx9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    yv9 X4 = X4(i5, i10);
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
                yv9 L2 = L2(xx9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(xx9Var.r0, xx9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(xx9Var.r0, xx9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                yv9 v2 = v2(xx9Var.p0);
                if (v2 != null) {
                    int i11 = xx9Var.r0;
                    int i12 = xx9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), v2.length())) < Math.max(0, Math.min(Math.max(i11, i12), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i13 = xx9Var.p0;
                if (J3) {
                    yv9 r4 = r4(i13);
                    if (r4 != null) {
                        int i14 = xx9Var.r0;
                        int i15 = xx9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), r4.length())) < Math.max(0, Math.min(Math.max(i14, i15), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = xx9Var.s0;
                    int i17 = xx9Var.r0;
                    int i18 = xx9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.B4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            mm0 H4 = H4(i19);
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
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.y();
        }
    }

    public final boolean M3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.M3(int, int, int, int, int):boolean");
    }

    public final int[] M4() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null) {
            int i = xx9Var.p0;
            int i2 = xx9Var.s0;
            if (i >= 0 && i2 >= 0) {
                mm0 H4 = H4(i);
                mm0 H42 = H4(i2);
                if (H4 != null && H42 != null) {
                    ArrayList arrayList = this.x3;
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
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.K();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            yv9 X4 = X4(i2, i9);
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

    public final void N4(yv9 yv9Var) {
        yv9Var.g2 = this.v3;
        yv9Var.E(new la2(this, (byte) 4));
    }

    @Override
    public final void O1(co9 co9Var) {
        iy9 iy9Var = this.t3;
        if (iy9Var != null && co9Var != null) {
            View view = co9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.f4 = iy9Var.b(view.getHeight() + iArr[1]);
        }
    }

    public final boolean O3() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            int i = xx9Var.p0;
            int i2 = xx9Var.s0;
            mm0 H4 = H4(i);
            if (i == i2 && H4 != null && (H4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O4(defpackage.t1a r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.O4(t1a):void");
    }

    @Override
    public final void P1(co9 co9Var) {
        mm0 mm0Var = this.e4;
        this.e4 = null;
        this.f4 = false;
        if (mm0Var != null) {
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            z4(mm0Var);
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            iy9 iy9Var = this.t3;
            if (iy9Var != null) {
                iy9Var.onContentChanged();
            }
        } else if (co9Var != null) {
            View view = co9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void P2() {
        if (this.N3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.N3 = false;
        this.O3 = false;
        this.P3 = null;
        this.Q3 = null;
        y56 y56Var = this.v4;
        if (y56Var != null) {
            this.v4 = null;
            y56Var.v();
        }
        t1a t1aVar = this.u4;
        if (t1aVar != null) {
            LinkedHashSet linkedHashSet = t1aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                t1aVar.w.invalidate();
                t1aVar.v();
            }
            this.u4 = null;
        }
        this.x4 = -1;
        this.w4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        hs hsVar = ep7.s1(this.r3).q4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((mm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = c3.size() + obj.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            yw9.b((TL_iv.PageBlock) c3.get(i3), 1, obj);
        }
        if (obj.a > hsVar.j0.f() || obj.b > hsVar.k0.f() || obj.c > hsVar.l0.f() || obj.d > hsVar.m0.f() || obj.e > hsVar.n0.f()) {
            return false;
        }
        return true;
    }

    public final g2a P4() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            int i = xx9Var.p0;
            int i2 = xx9Var.s0;
            mm0 H4 = H4(i);
            if (i == i2 && H4 != null && D3(H4.b)) {
                return x2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Q1(co9 co9Var) {
        int b;
        zqc G;
        mm0 mm0Var = null;
        if (co9Var != null && (b = co9Var.b()) >= 0 && (G = this.k3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mm0) {
                mm0Var = (mm0) obj;
            }
        }
        this.e4 = mm0Var;
        this.f4 = false;
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.r();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (A3(H4(i))) {
                yv9 L2 = L2(i);
                if (L2 != null) {
                    return L2.getText();
                }
                return null;
            } else if (J3()) {
                yv9 r4 = r4(i);
                if (r4 != null) {
                    return r4.getText();
                }
                return null;
            } else {
                mm0 H4 = H4(i);
                if (H4 != null && D3(H4.b)) {
                    int k2 = k2(i);
                    if (le9.x(i2, i4, k2, 0) < le9.h(i2, i4, k2, 0)) {
                        g2a x2 = x2(i);
                        if (x2 != null) {
                            return x2.getEditText().getText();
                        }
                        return g2a.z(H4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock R4(defpackage.mm0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.R4(mm0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final yv9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return (yv9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                return ((g2a) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] S3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Z3.size();
            ArrayList arrayList = this.Z3;
            if (i2 < size) {
                int length = g2a.y(((mm0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, g2a.y(((mm0) this.Z3.get(size2)).b).length()};
            }
        }
    }

    public final boolean S4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.S4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean T1(mm0 mm0Var, mm0 mm0Var2, int i) {
        float f;
        if (D3(mm0Var.b)) {
            TL_iv.PageBlock pageBlock = mm0Var2.b;
            ArrayList arrayList = mm0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(mm0Var2);
                if (J1 instanceof g2a) {
                    yv9 editText = ((g2a) J1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = g2a.z(mm0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (F3(mm0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = m14.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        g2a.b(mm0Var.b, editText.getText());
                        mm0Var2.b = mm0Var.b;
                        mm0Var2.c = mm0Var.c;
                        mm0Var2.d = mm0Var.d;
                        mm0Var2.e = mm0Var.e;
                        mm0Var2.f = mm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mm0Var.k);
                        this.x3.remove(i - 1);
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

    public final mm0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                if (g2aVar.getEditText().isFocused() || (g2aVar.l() && g2aVar.h.isFocused())) {
                    return g2aVar.getRow();
                }
            }
        }
        return null;
    }

    public final int T3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i3 < arrayList.size()) {
                mm0 mm0Var = (mm0) arrayList.get(i3);
                if (A3(mm0Var)) {
                    i2++;
                } else if (mm0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void T4(View view) {
        co9 W;
        int b;
        if (view != null && this.l3 != null && this.o3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.k3.H(b) >= 0) {
            this.M3 = true;
            xx9 xx9Var = this.z3;
            if (xx9Var.w()) {
                xx9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.l3.s(W);
        }
    }

    public final void U1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.U1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final t1a U2() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return X2((yv9) findFocus);
        }
        return null;
    }

    public final void U4(mm0 mm0Var, nc7 nc7Var, p07 p07Var) {
        float f;
        nz9 nz9Var = (nz9) this.l4.remove(nc7Var);
        if (nz9Var != null) {
            nz9Var.b();
        }
        IdentityHashMap identityHashMap = this.m4;
        jz9 jz9Var = (jz9) identityHashMap.remove(nc7Var);
        if (jz9Var != null) {
            jz9Var.a();
        }
        nc7Var.a = (byte) 1;
        nc7Var.f = 0.0f;
        jz9 jz9Var2 = new jz9(this.r3, p07Var, new e29(this, nc7Var, mm0Var, (byte) 5));
        identityHashMap.put(nc7Var, jz9Var2);
        if (!jz9Var2.f && !jz9Var2.h && !jz9Var2.n) {
            jz9Var2.f = true;
            int i = p07Var.F;
            int i2 = p07Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(p07Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            byc bycVar = null;
            r8 = null;
            ArrayList arrayList = null;
            bycVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = p07Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                byc bycVar2 = new byc();
                bycVar2.a = 0L;
                bycVar2.d = 0.0f;
                long j = 3000;
                bycVar2.b = Math.min(3000L, p07Var.t);
                while (true) {
                    long j2 = bycVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            bycVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        bycVar2.b = 3000L;
                        break;
                    }
                }
                bycVar2.e = (float) j;
                bycVar2.f = 1;
                bycVar2.g = 0;
                bycVar2.o = p07Var.I;
                bycVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                bycVar2.r = j;
                bycVar2.n = 30;
                bycVar2.w = j;
                bycVar2.B = p07Var.o;
                String str = p07Var.k;
                if (str != null) {
                    bycVar2.C = str;
                    ArrayList arrayList2 = p07Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = p07Var.q;
                    }
                    bycVar2.H = arrayList;
                } else {
                    bycVar2.C = p07Var.j;
                    bycVar2.H = p07Var.p;
                }
                bycVar2.J = true;
                h07 h07Var = p07Var.A;
                if (h07Var != null) {
                    int i5 = h07Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * h07Var.e);
                    i2 = (int) (i2 * h07Var.f);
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
                    i7 = le9.f(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = le9.f(i8, 16.0f, 1) << 4;
                }
                bycVar2.k = i7;
                bycVar2.h = i7;
                bycVar2.l = i8;
                bycVar2.i = i8;
                bycVar2.m = -1;
                bycVar2.u = true;
                bycVar2.c = 0L;
                bycVar = bycVar2;
            }
            jz9Var2.d = bycVar;
            if (bycVar != null && bycVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(kj4.A(4), "rich_anim_" + hwa.p() + ".mp4").getAbsolutePath();
                jz9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                ug7 ug7Var = new ug7(jz9Var2.a, tL_message, null, false, false);
                jz9Var2.c = ug7Var;
                ug7Var.r0 = jz9Var2.d;
                v18 f4 = v18.f(jz9Var2.a);
                f4.a(jz9Var2, v18.c2);
                f4.a(jz9Var2, v18.d2);
                f4.a(jz9Var2, v18.e2);
                MediaController.x().e0(jz9Var2.c, false, false, false);
                return;
            }
            jz9Var2.b();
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
        for (int i3 = 0; i3 < this.x3.size(); i3++) {
            for (nc7 nc7Var : U3((mm0) this.x3.get(i3))) {
                if (nc7Var != null && (document = nc7Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.w3;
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
        HashMap hashMap = iz9.a;
        synchronized (iz9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) iz9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void V4(mm0 mm0Var, nc7 nc7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.l4;
        nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var);
        if (nz9Var != null) {
            nz9Var.b();
        }
        nz9 nz9Var2 = new nz9(this.r3, str, z, i, i2, i3, new wx9(this, nc7Var, mm0Var));
        identityHashMap.put(nc7Var, nz9Var2);
        nz9Var2.d();
    }

    public final void W1(mm0 mm0Var, p07 p07Var) {
        TL_iv.PageBlock pageblockvideo;
        ky9 ky9Var;
        if (mm0Var != null && G3(mm0Var.b)) {
            String str = p07Var.h;
            if (str == null) {
                str = p07Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                nc7 X3 = X3(p07Var, str2);
                boolean c = jz9.c(p07Var);
                if (!p07Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (E3(mm0Var.b)) {
                    j3(mm0Var.b).add(pageblockvideo);
                    ArrayList arrayList = mm0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        mm0Var.h = arrayList;
                    }
                    arrayList.add(X3);
                } else {
                    nc7 nc7Var = mm0Var.g;
                    if (nc7Var != null && nc7Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = mm0Var.b.caption;
                        dv9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(mm0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        mm0Var.h = arrayList3;
                        arrayList3.add(mm0Var.g);
                        mm0Var.h.add(X3);
                        mm0Var.g = null;
                        mm0Var.b = pageblockcollage;
                    } else {
                        mm0Var.b = pageblockvideo;
                        mm0Var.g = X3;
                    }
                }
                this.k3.O(false);
                v4(mm0Var);
                if (c) {
                    U4(mm0Var, X3, p07Var);
                    ky9Var = this;
                } else {
                    ky9Var = this;
                    ky9Var.V4(mm0Var, X3, str2, p07Var.b, p07Var.F, p07Var.G, p07Var.E);
                }
                xw9 xw9Var2 = ky9Var.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                ky9Var.t3.onContentChanged();
            }
        }
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (!mm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mm0 mm0Var2 = (mm0) arrayList.get(i5);
                    if (A3(mm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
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

    public final Editable W4(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            return ((g2a) J1).getEditText().getText();
        }
        return g2a.z(mm0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            TL_iv.RichMessage richMessage2 = this.w3;
            if (richMessage2 == null) {
                this.w3 = richMessage;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                if (arrayList2 != null) {
                    richMessage2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null) {
                    this.w3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Z2(arrayList4, richMessage.blocks, this.y3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    D4((mm0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.x3;
                int size = arrayList5.size();
                mm0 T2 = T2();
                if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && g2a.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                Z3();
                A4();
                this.k3.O(false);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                iy9 iy9Var = this.t3;
                if (iy9Var != null) {
                    iy9Var.onContentChanged();
                }
            }
        }
    }

    public final yv9 X4(int i, int i2) {
        View J4 = J4(i);
        if (!(J4 instanceof t1a)) {
            return null;
        }
        return ((t1a) J4).m(i2);
    }

    public final mm0 Y1(mm0 mm0Var, int i) {
        int i2;
        ArrayList arrayList = this.B4;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            mm0 mm0Var2 = (mm0) arrayList.get(i2);
            if (mm0Var2.t != 0) {
                return mm0Var2;
            }
            return null;
        }
        return null;
    }

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                g2aVar.f.L();
                g2aVar.h.L();
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).getEditText().L();
            }
        }
    }

    public final mm0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.B4;
            if (i < arrayList.size()) {
                mm0 mm0Var = (mm0) arrayList.get(i);
                if (!mm0Var.i) {
                    if (mm0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = mm0Var.b;
                        if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return mm0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean Z1(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.Z1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i < arrayList.size()) {
                mm0 mm0Var = (mm0) arrayList.get(i);
                if (!mm0Var.k.isEmpty() && g2a.n(mm0Var.b)) {
                    long a = hv9.a();
                    TL_iv.RichText h = g2a.h(mm0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.y3.put(Long.valueOf(a), h);
                    }
                    mm0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = mm0Var.b.text;
                    mm0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void a2() {
        g2a g2aVar;
        mm0 mm0Var;
        d2a d2aVar;
        this.k3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof g2a) && (mm0Var = (g2aVar = (g2a) childAt).y) != null && (d2aVar = g2aVar.H) != null) {
                g2aVar.d(mm0Var, d2aVar, g2aVar.I);
            }
        }
    }

    public final void a4(mm0 mm0Var) {
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf < 0) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        mm0Var2.k.addAll(mm0Var.k);
        arrayList.add(indexOf + 1, mm0Var2);
        A4();
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        post(new ex9(this, mm0Var2, (byte) 24));
    }

    public final void a5() {
        boolean z;
        int[] K4 = K4();
        if (K4 != null) {
            int i = K4[0];
            int i2 = K4[1];
            if (i >= 0) {
                ArrayList arrayList = this.x3;
                if (i2 < arrayList.size() && i <= i2) {
                    xw9 xw9Var = this.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    if (K3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            mm0 mm0Var = (mm0) arrayList.get(i3);
                            boolean z2 = mm0Var.i;
                            ArrayList arrayList2 = mm0Var.k;
                            if (!z2 && !A3(mm0Var)) {
                                if (g2a.n(mm0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = mm0Var.b.text;
                                    mm0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    nk4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = hv9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            mm0 mm0Var2 = (mm0) arrayList.get(i4);
                            boolean z3 = mm0Var2.i;
                            ArrayList arrayList3 = mm0Var2.k;
                            if (!z3 && !A3(mm0Var2)) {
                                if (g2a.n(mm0Var2.b)) {
                                    long a2 = hv9.a();
                                    TL_iv.RichText h = g2a.h(mm0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.y3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = mm0Var2.b.text;
                                    mm0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    A2();
                    Z3();
                    A4();
                    xx9 xx9Var = this.z3;
                    if (xx9Var != null && xx9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mm0 mm0Var3 = (mm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    mm0 mm0Var4 = (mm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.k3.O(false);
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    if (z) {
                        post(new es9(this, mm0Var3, mm0Var4, (byte) 4));
                    } else {
                        post(new ex9(this, mm0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        xx9 xx9Var;
        ArrayList arrayList = this.Z3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            mm0 mm0Var = (mm0) this.Z3.get(S3[0]);
            if (S3[0] != S32[0] && max != max2) {
                View J1 = J1(mm0Var);
                View J12 = J1(this.Z3.get(S32[0]));
                if ((J1 instanceof g2a) && (J12 instanceof g2a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.x3;
                        int size = arrayList2.size();
                        xx9Var = this.z3;
                        if (i3 >= size) {
                            break;
                        }
                        xx9Var.W(i3, g2a.y(((mm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    g2a g2aVar = (g2a) J1;
                    int length = g2aVar.getEditText().length();
                    if (S3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!xx9Var.i0(g2aVar, 0, S3[1], length)) {
                        g2aVar.A();
                        return true;
                    }
                    xx9Var.a0(0, S32[1], (g2a) J12);
                    return true;
                }
            } else {
                View J13 = J1(mm0Var);
                if (J13 instanceof g2a) {
                    g2a g2aVar2 = (g2a) J13;
                    g2aVar2.A();
                    yv9 editText = g2aVar2.getEditText();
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
        ky9 ky9Var;
        int i4;
        int i5;
        ky9 ky9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.x3;
            mm0 mm0Var = (mm0) arrayList2.get(i6);
            boolean z3 = mm0Var.i;
            ArrayList arrayList3 = mm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mm0 mm0Var2 = (mm0) arrayList2.get(i7);
                    if (mm0Var2.k.size() <= i3 || ((Long) mm0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> b3 = this.b3(i6, i7, i3 + 1, true);
                if (b3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.y3.get(l);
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
            } else if (A3(mm0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mm0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = mm0Var.c;
                if (i8 <= 0) {
                    M2(mm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    ky9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        ky9Var = this;
                    } else {
                        z2 = false;
                        ky9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = ky9Var.m2(i6, i8, i4, i5, z2, iArr);
                    ky9Var2 = ky9Var;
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
                this = ky9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) y40.g(1, arrayList))) {
                nk4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean b4(defpackage.mm0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.b4(mm0, boolean):boolean");
    }

    public final void b5(defpackage.mm0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.b5(mm0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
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
            ArrayList arrayList6 = this.x3;
            if (i8 < arrayList6.size()) {
                mm0 mm0Var = (mm0) arrayList6.get(i8);
                ArrayList arrayList7 = mm0Var.j;
                ArrayList arrayList8 = mm0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (mm0Var.i) {
                    if (!arrayList.isEmpty()) {
                        nk4.v(1, arrayList);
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
                        arrayList7.add((hv9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, mm0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (mm0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(hv9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && H3(mm0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(mm0Var.a));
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
                    if (A3(mm0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) mm0Var.b).open;
                        hv9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (g2a.n(mm0Var.b)) {
                        hv9.a();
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
        return b3(0, this.x3.size(), 0, false);
    }

    public final boolean c4(defpackage.mm0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.c4(mm0, boolean):boolean");
    }

    public final boolean c5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.c5():boolean");
    }

    public final void d2(ug7 ug7Var) {
        TLRPC.Document F0;
        String str;
        if (ug7Var != null && (F0 = ug7Var.F0()) != null) {
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            mm0 mm0Var = new mm0(pageblockaudio, 0, 0);
            nc7 nc7Var = new nc7();
            mm0Var.g = nc7Var;
            nc7Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = ug7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                nc7 nc7Var2 = mm0Var.g;
                nc7Var2.i = F0;
                nc7Var2.e = str;
                nc7Var2.a = (byte) 1;
                nc7Var2.f = 0.0f;
            } else {
                nc7Var.h = F0;
                nc7Var.i = F0;
                nc7Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            x3(mm0Var);
            if (z) {
                nc7 nc7Var3 = mm0Var.g;
                String str2 = nc7Var3.e;
                IdentityHashMap identityHashMap = this.l4;
                nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var3);
                if (nz9Var != null) {
                    nz9Var.b();
                }
                nz9 nz9Var2 = new nz9(this.r3, str2, F0, new vx9(this, nc7Var3, mm0Var));
                identityHashMap.put(nc7Var3, nz9Var2);
                nz9Var2.d();
            }
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            this.t3.onContentChanged();
        }
    }

    public final boolean d3() {
        mm0 mm0Var;
        ArrayList arrayList = this.x3;
        if (arrayList.isEmpty()) {
            mm0Var = null;
        } else {
            mm0Var = (mm0) y40.g(1, arrayList);
        }
        if (mm0Var != null && !H3(mm0Var.b) && !mm0Var.i && !A3(mm0Var) && !N2(mm0Var.b)) {
            if (!(J1(mm0Var) instanceof g2a)) {
                return false;
            }
            h3(mm0Var);
            return true;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mm0Var2);
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        post(new ex9(this, mm0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.U3) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.h();
        }
        this.t3.n();
        w4();
    }

    public final boolean d5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.d5(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mm0 mm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mm0 mm0Var2;
        mm0 mm0Var3;
        float f;
        mm0 mm0Var4;
        boolean z;
        mm0 mm0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.B4;
                if (i4 >= childCount) {
                    break;
                }
                int U = RecyclerView.U(getChildAt(i4));
                if (U >= 0 && U < arrayList.size()) {
                    mm0Var5 = (mm0) arrayList.get(U);
                } else {
                    mm0Var5 = null;
                }
                if (mm0Var5 != null) {
                    ArrayList arrayList3 = mm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.C4 == null) {
                    ar9 ar9Var = new ar9(this);
                    this.C4 = ar9Var;
                    ar9Var.a(null, null, null, this.s3, 1);
                    xjf.a(this.C4, this.s3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mm0 mm0Var6 = null;
                    mm0 mm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                mm0Var = (mm0) arrayList.get(U2);
                            } else {
                                mm0Var = null;
                            }
                            if (mm0Var != null) {
                                ArrayList arrayList4 = mm0Var.k;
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
                            mm0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int s4 = s4(i6, mm0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, mm0Var7, false);
                            if (f4 - f2 <= cm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = cm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = cm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = ny6.y(16.0f, getWidth(), M);
                                if (y - M2 > cm.M(8.0f)) {
                                    float floor = (float) Math.floor(hwa.U0 / 3.0f);
                                    RectF rectF = cm.P;
                                    rectF.set(M2, s4 + f2, y, f4 - s42);
                                    mm0Var2 = mm0Var6;
                                    mm0Var3 = mm0Var7;
                                    this.C4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.C4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mm0Var2 = mm0Var6;
                            mm0Var3 = mm0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mm0Var2 = mm0Var6;
                            mm0Var3 = mm0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mm0Var4 = mm0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                mm0Var4 = mm0Var2;
                                z = z2;
                            }
                            if (mm0Var != null && mm0Var == this.e4) {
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
                            mm0Var7 = mm0Var;
                        } else {
                            mm0Var7 = mm0Var3;
                            f3 = f;
                            mm0Var4 = mm0Var2;
                        }
                        i7++;
                        mm0Var6 = mm0Var4;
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

    public final void e3(mm0 mm0Var, boolean z) {
        int i;
        View J1 = J1(mm0Var);
        if (J1 instanceof l1a) {
            yv9 yv9Var = ((l1a) J1).r;
            yv9Var.P();
            if (z) {
                i = yv9Var.length();
            } else {
                i = 0;
            }
            yv9Var.setSelection(i);
            return;
        }
        f3(mm0Var, z);
    }

    public final void e4() {
        int length;
        int x;
        int h;
        int length2;
        int x2;
        int h2;
        int length3;
        int x3;
        int h3;
        int length4;
        int x4;
        int h4;
        yv9 X4;
        int length5;
        int x5;
        int h5;
        boolean O3 = O3();
        xx9 xx9Var = this.z3;
        if (O3) {
            int i = xx9Var.p0;
            int i2 = xx9Var.q0;
            if (i2 == xx9Var.t0 && (X4 = X4(i, i2)) != null && (x5 = le9.x(xx9Var.r0, xx9Var.u0, (length5 = X4.length()), 0)) < (h5 = le9.h(xx9Var.r0, xx9Var.u0, length5, 0))) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                if (i2a.h(X4.getText(), x5, h5)) {
                    i2a.n(X4.getText(), x5, h5);
                    X4.f();
                    n4(i, i2);
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    w4();
                }
                X4.Y1 = x5;
                X4.Z1 = h5;
                X4.D();
            }
        } else if (B3()) {
            int i3 = xx9Var.p0;
            yv9 L2 = L2(i3);
            if (L2 != null && (x4 = le9.x(xx9Var.r0, xx9Var.u0, (length4 = L2.length()), 0)) < (h4 = le9.h(xx9Var.r0, xx9Var.u0, length4, 0))) {
                xw9 xw9Var3 = this.V3;
                if (xw9Var3 != null) {
                    xw9Var3.d();
                }
                if (i2a.h(L2.getText(), x4, h4)) {
                    i2a.n(L2.getText(), x4, h4);
                    L2.f();
                    l4(i3);
                    xw9 xw9Var4 = this.V3;
                    if (xw9Var4 != null) {
                        xw9Var4.h();
                    }
                    w4();
                }
                L2.Y1 = x4;
                L2.Z1 = h4;
                L2.D();
            }
        } else if (z3()) {
            int i4 = xx9Var.p0;
            yv9 v2 = v2(i4);
            if (v2 != null && (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = v2.length()), 0)) < (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                xw9 xw9Var5 = this.V3;
                if (xw9Var5 != null) {
                    xw9Var5.d();
                }
                if (i2a.h(v2.getText(), x3, h3)) {
                    i2a.n(v2.getText(), x3, h3);
                    v2.f();
                    k4(i4);
                    xw9 xw9Var6 = this.V3;
                    if (xw9Var6 != null) {
                        xw9Var6.h();
                    }
                    w4();
                }
                v2.Y1 = x3;
                v2.Z1 = h3;
                v2.D();
            }
        } else if (J3()) {
            int i5 = xx9Var.p0;
            yv9 r4 = r4(i5);
            if (r4 != null && (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = r4.length()), 0)) < (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                xw9 xw9Var7 = this.V3;
                if (xw9Var7 != null) {
                    xw9Var7.d();
                }
                if (i2a.h(r4.getText(), x2, h2)) {
                    i2a.n(r4.getText(), x2, h2);
                    r4.f();
                    m4(i5);
                    xw9 xw9Var8 = this.V3;
                    if (xw9Var8 != null) {
                        xw9Var8.h();
                    }
                    w4();
                }
                r4.Y1 = x2;
                r4.Z1 = h2;
                r4.D();
            }
        } else {
            g2a P4 = P4();
            if (P4 == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = P4.getEditText().length()), 0)) >= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                return;
            }
            xw9 xw9Var9 = this.V3;
            if (xw9Var9 != null) {
                xw9Var9.d();
            }
            if (i2a.h(P4.getEditText().getText(), x, h)) {
                i2a.n(P4.getEditText().getText(), x, h);
                P4.getEditText().f();
                P4.w();
                xw9 xw9Var10 = this.V3;
                if (xw9Var10 != null) {
                    xw9Var10.h();
                }
                w4();
            }
            yv9 editText = P4.getEditText();
            editText.Y1 = x;
            editText.Z1 = h;
            P4.getEditText().D();
        }
    }

    public final void e5(mm0 mm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.x3;
            if (arrayList.indexOf(mm0Var2) >= 0 && !A3(mm0Var2) && !mm0Var2.i) {
                TL_iv.PageBlock pageBlock2 = mm0Var2.b;
                if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
                    g2a x2 = x2(arrayList.indexOf(mm0Var2));
                    if (x2 != null) {
                        z3 = x2.getEditText().getText();
                    } else {
                        z3 = g2a.z(mm0Var2.b);
                    }
                    g2a.b(pageBlock, z3);
                    TL_iv.RichText h = g2a.h(mm0Var2.b);
                    if (h != null && g2a.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                b5(mm0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            mm0 mm0Var = new mm0(pageblockdocument, 0, 0);
            nc7 nc7Var = new nc7();
            mm0Var.g = nc7Var;
            nc7Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && fr1.t(str)) {
                    nc7 nc7Var2 = mm0Var.g;
                    nc7Var2.h = document;
                    nc7Var2.e = str;
                    nc7Var2.a = (byte) 1;
                    nc7Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                nc7Var.h = document;
                nc7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            x3(mm0Var);
            if (z) {
                nc7 nc7Var3 = mm0Var.g;
                IdentityHashMap identityHashMap = this.l4;
                nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var3);
                if (nz9Var != null) {
                    nz9Var.b();
                }
                nz9 nz9Var2 = new nz9(this.r3, str, document, new ux9(this, nc7Var3, mm0Var, str));
                identityHashMap.put(nc7Var3, nz9Var2);
                nz9Var2.d();
            }
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            this.t3.onContentChanged();
        }
    }

    public final void f3(mm0 mm0Var, boolean z) {
        View J1 = J1(mm0Var);
        if (J1 instanceof t1a) {
            t1a t1aVar = (t1a) J1;
            yv9 yv9Var = t1aVar.r;
            k1c k1cVar = t1aVar.J;
            if (k1cVar != null) {
                if (!z) {
                    yv9Var.P();
                    yv9Var.setSelection(0);
                    return;
                } else if (!k1cVar.g.isEmpty()) {
                    w1a m = t1aVar.w.m((TL_iv.pageTableCell) y40.g(1, t1aVar.J.g));
                    if (m != null) {
                        yv9 yv9Var2 = m.a;
                        yv9Var2.P();
                        yv9Var2.setSelection(yv9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (J1 instanceof g2a)) {
            g2a g2aVar = (g2a) J1;
            if (g2aVar.l()) {
                g2aVar.f();
                return;
            }
        }
        yv9 V3 = V3(J1);
        if (V3 == null) {
            g3(mm0Var);
            return;
        }
        V3.P();
        if (z) {
            V3.setSelection(V3.length());
        }
    }

    public final void f4(int i) {
        int i2;
        xw9 xw9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int x;
        int h;
        boolean z2;
        int i7;
        int length2;
        int x2;
        int h2;
        boolean z3;
        int i8;
        int length3;
        int x3;
        int h3;
        boolean z4;
        int i9;
        xw9 xw9Var2;
        int i10;
        int i11;
        int i12;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            boolean O3 = O3();
            iy9 iy9Var = this.t3;
            int i13 = 0;
            if (O3) {
                int i14 = xx9Var.p0;
                int i15 = xx9Var.q0;
                int i16 = xx9Var.t0;
                int i17 = xx9Var.r0;
                int i18 = xx9Var.u0;
                boolean N3 = N3(i, i14, i15, i17, i16, i18);
                if (!N3) {
                    i9 = z2(i);
                } else {
                    i9 = 0;
                }
                xw9 xw9Var3 = this.V3;
                if (xw9Var3 != null) {
                    xw9Var3.d();
                }
                this.U3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    yv9 X4 = X4(i14, i19);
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
                this.U3 = false;
                if (z5 && (xw9Var2 = this.V3) != null) {
                    xw9Var2.h();
                }
                iy9Var.n();
                if (z5) {
                    w4();
                }
            } else if (B3()) {
                int i21 = xx9Var.p0;
                yv9 L2 = L2(i21);
                if (L2 != null && (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = L2.length()), 0)) < (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                    if ((L2.c(x3, h3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    xw9 xw9Var4 = this.V3;
                    if (xw9Var4 != null) {
                        xw9Var4.d();
                    }
                    this.U3 = true;
                    if (z4) {
                        int z22 = z2(i);
                        if (z22 != 0) {
                            L2.b(z22, x3, h3);
                        }
                        L2.a(i, x3, h3);
                    } else {
                        L2.b(i, x3, h3);
                    }
                    this.U3 = false;
                    l4(i21);
                    L2.f();
                    L2.requestLayout();
                    xw9 xw9Var5 = this.V3;
                    if (xw9Var5 != null) {
                        xw9Var5.h();
                    }
                    iy9Var.n();
                    w4();
                }
            } else if (z3()) {
                int i22 = xx9Var.p0;
                yv9 v2 = v2(i22);
                if (v2 != null && (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = v2.length()), 0)) < (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                    if ((v2.c(x2, h2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = z2(i);
                    } else {
                        i8 = 0;
                    }
                    xw9 xw9Var6 = this.V3;
                    if (xw9Var6 != null) {
                        xw9Var6.d();
                    }
                    this.U3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            v2.b(i8, x2, h2);
                        }
                        v2.a(i, x2, h2);
                    } else {
                        v2.b(i, x2, h2);
                    }
                    v2.f();
                    v2.requestLayout();
                    k4(i22);
                    this.U3 = false;
                    xw9 xw9Var7 = this.V3;
                    if (xw9Var7 != null) {
                        xw9Var7.h();
                    }
                    iy9Var.n();
                    w4();
                }
            } else {
                boolean J3 = J3();
                int i23 = xx9Var.p0;
                if (J3) {
                    yv9 r4 = r4(i23);
                    if (r4 != null && (x = le9.x(xx9Var.r0, xx9Var.u0, (length = r4.length()), 0)) < (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                        if ((r4.c(x, h) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = z2(i);
                        } else {
                            i7 = 0;
                        }
                        xw9 xw9Var8 = this.V3;
                        if (xw9Var8 != null) {
                            xw9Var8.d();
                        }
                        this.U3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                r4.b(i7, x, h);
                            }
                            r4.a(i, x, h);
                        } else {
                            r4.b(i, x, h);
                        }
                        r4.f();
                        r4.requestLayout();
                        m4(i23);
                        this.U3 = false;
                        xw9 xw9Var9 = this.V3;
                        if (xw9Var9 != null) {
                            xw9Var9.h();
                        }
                        iy9Var.n();
                        w4();
                        return;
                    }
                    return;
                }
                int i24 = xx9Var.s0;
                int i25 = xx9Var.r0;
                int i26 = xx9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.B4.size()) {
                    int i27 = i;
                    boolean M3 = M3(i27, i23, i25, i24, i26);
                    boolean z6 = !M3;
                    if (!M3) {
                        i2 = z2(i27);
                    } else {
                        i2 = 0;
                    }
                    xw9 xw9Var10 = this.V3;
                    if (xw9Var10 != null) {
                        xw9Var10.d();
                    }
                    this.U3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        mm0 H4 = H4(i28);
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
                                    g2a x22 = x2(i28);
                                    if (x22 != null) {
                                        bu4 styleDelegate = x22.getStyleDelegate();
                                        if (!M3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        x22.getEditText().f();
                                        x22.getEditText().requestLayout();
                                        x22.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(g2a.z(H4.b));
                                        if (!M3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            i2a.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        i2a.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        g2a.b(H4.b, spannableStringBuilder);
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
                    this.U3 = i13;
                    if (z8 && (xw9Var = this.V3) != null) {
                        xw9Var.h();
                    }
                    iy9Var.n();
                    if (z8) {
                        w4();
                    }
                }
            }
        }
    }

    public final void f5(mm0 mm0Var, TL_iv.PageBlock pageBlock) {
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 == null) {
            return;
        }
        e5(mm0Var2, pageBlock, mm0Var2.c, mm0Var2.d, mm0Var2.e, mm0Var2.f);
    }

    public final void g2(Uri uri) {
        boolean contains;
        if (uri != null) {
            mm0 mm0Var = this.n4;
            String str = null;
            this.n4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            String str2 = str;
            if (str2 != null) {
                contains = str2.startsWith("video");
            } else {
                contains = uri.toString().contains("video");
            }
            boolean z = contains;
            int i = this.D4;
            this.D4 = i - 1;
            Utilities.e.b(new dd5(this, uri, z, str2, i, mm0Var));
        }
    }

    public final void g3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            ((g2a) J1).A();
        } else if (J1 instanceof lv9) {
            ((lv9) J1).d.P();
        }
    }

    public final void g4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.g4(android.view.View):void");
    }

    public final void g5(mm0 mm0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(mm0Var2, mm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mm0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, mm0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = mm0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && mm0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        e5(mm0Var2, pageBlock, max, i2, z, z2);
    }

    public yv9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return (yv9) findFocus;
        }
        return null;
    }

    public zy9 getMapDelegate() {
        return this.p4;
    }

    public View getOverlayView() {
        return this.A3;
    }

    public k4c getTextSelectionHelper() {
        return this.z3;
    }

    public final void h2(p07 p07Var) {
        TL_iv.PageBlock pageblockvideo;
        ky9 ky9Var;
        String str = p07Var.h;
        if (str == null) {
            str = p07Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        boolean c = jz9.c(p07Var);
        if (!p07Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        mm0 mm0Var = new mm0(pageblockvideo, 0, 0);
        mm0Var.g = X3(p07Var, str2);
        x3(mm0Var);
        nc7 nc7Var = mm0Var.g;
        if (c) {
            U4(mm0Var, nc7Var, p07Var);
            ky9Var = this;
        } else {
            ky9Var = this;
            ky9Var.V4(mm0Var, nc7Var, str2, p07Var.b, p07Var.F, p07Var.G, p07Var.E);
        }
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        ky9Var.t3.onContentChanged();
    }

    public final void h3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            g2a g2aVar = (g2a) J1;
            g2aVar.A();
            yv9 editText = g2aVar.getEditText();
            editText.setSelection(editText.length());
        } else if (J1 instanceof lv9) {
            lv9 lv9Var = (lv9) J1;
            lv9Var.d.P();
            yv9 editText2 = lv9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
        int length;
        int x;
        int h;
        int length2;
        int x2;
        int h2;
        int length3;
        int x3;
        int h3;
        int length4;
        int x4;
        int h4;
        yv9 X4;
        int length5;
        int x5;
        int h5;
        boolean O3 = O3();
        iy9 iy9Var = this.t3;
        xx9 xx9Var = this.z3;
        if (O3) {
            int i = xx9Var.p0;
            int i2 = xx9Var.q0;
            if (i2 == xx9Var.t0 && (X4 = X4(i, i2)) != null && (x5 = le9.x(xx9Var.r0, xx9Var.u0, (length5 = X4.length()), 0)) < (h5 = le9.h(xx9Var.r0, xx9Var.u0, length5, 0))) {
                boolean h6 = i2a.h(X4.getText(), x5, h5);
                xw9 xw9Var = this.V3;
                if (h6) {
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    i2a.n(X4.getText(), x5, h5);
                    X4.f();
                    n4(i, i2);
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    iy9Var.n();
                    w4();
                    return;
                }
                if (xw9Var != null) {
                    xw9Var.d();
                }
                if (i2a.g(X4.getText(), x5, h5)) {
                    i2a.m(X4.getText(), x5, h5);
                    X4.f();
                    n4(i, i2);
                    xw9 xw9Var3 = this.V3;
                    if (xw9Var3 != null) {
                        xw9Var3.h();
                    }
                    w4();
                }
                X4.Y1 = x5;
                X4.Z1 = h5;
                r3(false);
                N4(X4);
            }
        } else if (B3()) {
            int i3 = xx9Var.p0;
            yv9 L2 = L2(i3);
            if (L2 != null && (x4 = le9.x(xx9Var.r0, xx9Var.u0, (length4 = L2.length()), 0)) < (h4 = le9.h(xx9Var.r0, xx9Var.u0, length4, 0))) {
                boolean h7 = i2a.h(L2.getText(), x4, h4);
                xw9 xw9Var4 = this.V3;
                if (h7) {
                    if (xw9Var4 != null) {
                        xw9Var4.d();
                    }
                    i2a.n(L2.getText(), x4, h4);
                    L2.f();
                    l4(i3);
                    xw9 xw9Var5 = this.V3;
                    if (xw9Var5 != null) {
                        xw9Var5.h();
                    }
                    iy9Var.n();
                    w4();
                    return;
                }
                if (xw9Var4 != null) {
                    xw9Var4.d();
                }
                if (i2a.g(L2.getText(), x4, h4)) {
                    i2a.m(L2.getText(), x4, h4);
                    L2.f();
                    l4(i3);
                    xw9 xw9Var6 = this.V3;
                    if (xw9Var6 != null) {
                        xw9Var6.h();
                    }
                    w4();
                }
                L2.Y1 = x4;
                L2.Z1 = h4;
                r3(false);
                N4(L2);
            }
        } else if (z3()) {
            int i4 = xx9Var.p0;
            yv9 v2 = v2(i4);
            if (v2 != null && (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = v2.length()), 0)) < (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                boolean h8 = i2a.h(v2.getText(), x3, h3);
                xw9 xw9Var7 = this.V3;
                if (h8) {
                    if (xw9Var7 != null) {
                        xw9Var7.d();
                    }
                    i2a.n(v2.getText(), x3, h3);
                    v2.f();
                    k4(i4);
                    xw9 xw9Var8 = this.V3;
                    if (xw9Var8 != null) {
                        xw9Var8.h();
                    }
                    iy9Var.n();
                    w4();
                    return;
                }
                if (xw9Var7 != null) {
                    xw9Var7.d();
                }
                if (i2a.g(v2.getText(), x3, h3)) {
                    i2a.m(v2.getText(), x3, h3);
                    v2.f();
                    k4(i4);
                    xw9 xw9Var9 = this.V3;
                    if (xw9Var9 != null) {
                        xw9Var9.h();
                    }
                    w4();
                }
                v2.Y1 = x3;
                v2.Z1 = h3;
                r3(false);
                N4(v2);
            }
        } else if (J3()) {
            int i5 = xx9Var.p0;
            yv9 r4 = r4(i5);
            if (r4 != null && (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = r4.length()), 0)) < (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                boolean h9 = i2a.h(r4.getText(), x2, h2);
                xw9 xw9Var10 = this.V3;
                if (h9) {
                    if (xw9Var10 != null) {
                        xw9Var10.d();
                    }
                    i2a.n(r4.getText(), x2, h2);
                    r4.f();
                    m4(i5);
                    xw9 xw9Var11 = this.V3;
                    if (xw9Var11 != null) {
                        xw9Var11.h();
                    }
                    iy9Var.n();
                    w4();
                    return;
                }
                if (xw9Var10 != null) {
                    xw9Var10.d();
                }
                if (i2a.g(r4.getText(), x2, h2)) {
                    i2a.m(r4.getText(), x2, h2);
                    r4.f();
                    m4(i5);
                    xw9 xw9Var12 = this.V3;
                    if (xw9Var12 != null) {
                        xw9Var12.h();
                    }
                    w4();
                }
                r4.Y1 = x2;
                r4.Z1 = h2;
                r3(false);
                N4(r4);
            }
        } else {
            g2a P4 = P4();
            if (P4 == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = P4.getEditText().length()), 0)) >= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                return;
            }
            boolean h10 = i2a.h(P4.getEditText().getText(), x, h);
            xw9 xw9Var13 = this.V3;
            if (h10) {
                if (xw9Var13 != null) {
                    xw9Var13.d();
                }
                i2a.n(P4.getEditText().getText(), x, h);
                P4.getEditText().f();
                P4.w();
                xw9 xw9Var14 = this.V3;
                if (xw9Var14 != null) {
                    xw9Var14.h();
                }
                iy9Var.n();
                w4();
                return;
            }
            if (xw9Var13 != null) {
                xw9Var13.d();
            }
            if (i2a.g(P4.getEditText().getText(), x, h)) {
                i2a.m(P4.getEditText().getText(), x, h);
                P4.getEditText().f();
                P4.w();
                xw9 xw9Var15 = this.V3;
                if (xw9Var15 != null) {
                    xw9Var15.h();
                }
                w4();
            }
            yv9 editText = P4.getEditText();
            editText.Y1 = x;
            editText.Z1 = h;
            r3(false);
            N4(P4.getEditText());
        }
    }

    public final mm0 h5() {
        xx9 xx9Var;
        int i;
        mm0 T2 = T2();
        if (T2 == null && (xx9Var = this.z3) != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0) {
            return H4(i);
        }
        return T2;
    }

    public final void i2(t1a t1aVar) {
        t1a t1aVar2 = this.u4;
        if (t1aVar2 != null && t1aVar2 != t1aVar) {
            LinkedHashSet linkedHashSet = t1aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                t1aVar2.w.invalidate();
                t1aVar2.v();
            }
        }
        this.u4 = t1aVar;
        this.O3 = false;
        this.x4 = -1;
        this.w4 = -1;
        t1aVar.setCellSelectionListener(this.y4);
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            xx9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            g2a g2aVar = (g2a) J1;
            g2aVar.A();
            g2aVar.getEditText().setSelection(0);
        } else if (J1 instanceof lv9) {
            lv9 lv9Var = (lv9) J1;
            lv9Var.d.P();
            lv9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        yv9 editText;
        Runnable ax9Var;
        int length;
        final int x;
        final int h;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            if (O3()) {
                int i = xx9Var.p0;
                int i2 = xx9Var.q0;
                if (i2 == xx9Var.t0) {
                    editText = X4(i, i2);
                    ax9Var = new hx9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (B3()) {
                int i3 = xx9Var.p0;
                editText = L2(i3);
                ax9Var = new zw9(this, i3, (byte) 0);
            } else if (z3()) {
                int i4 = xx9Var.p0;
                editText = v2(i4);
                ax9Var = new zw9(this, i4, (byte) 1);
            } else if (J3()) {
                int i5 = xx9Var.p0;
                editText = r4(i5);
                ax9Var = new zw9(this, i5, (byte) 2);
            } else {
                g2a P4 = P4();
                if (P4 != null) {
                    editText = P4.getEditText();
                    ax9Var = new ax9(P4, (byte) 0);
                } else {
                    return;
                }
            }
            final yv9 yv9Var = editText;
            final Runnable runnable = ax9Var;
            if (yv9Var != null && (x = le9.x(xx9Var.r0, xx9Var.u0, (length = yv9Var.length()), 0)) <= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                Editable text = yv9Var.getText();
                int i6 = cy6.h;
                String str = null;
                if (text != null) {
                    cy6[] cy6VarArr = (cy6[]) text.getSpans(x, h, cy6.class);
                    if (cy6VarArr.length > 0) {
                        str = cy6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = yv9Var.getText().subSequence(x, h).toString();
                }
                final float M = cm.M(hwa.S0 + 4);
                int i7 = j6c.A6;
                f6c f6cVar = this.s3;
                final int u0 = j6c.u0(i7, f6cVar);
                ta2.o0(getContext(), str, new yvc() {
                    @Override
                    public final void a(Object obj) {
                        cy6 a;
                        String str2 = (String) obj;
                        ky9 ky9Var = ky9.this;
                        ky9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = cy6.a(str2, u0, M)) == null) {
                            return;
                        }
                        xw9 xw9Var = ky9Var.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                        }
                        xx9 xx9Var2 = ky9Var.z3;
                        if (xx9Var2 != null) {
                            xx9Var2.e(false);
                        }
                        yv9 yv9Var2 = yv9Var;
                        yv9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = yv9Var2.getText();
                        int max = Math.max(0, Math.min(x, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(h, text2.length())), spannableString);
                        runnable.run();
                        xw9 xw9Var2 = ky9Var.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                        }
                        ky9Var.t3.onContentChanged();
                        int min = Math.min(max + 1, yv9Var2.length());
                        yv9Var2.P();
                        ky9Var.post(new lx9(yv9Var2, min, (byte) 3));
                    }
                }, f6cVar);
            }
        }
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        t1a t1aVar = this.u4;
        if (this.N3 && t1aVar != null && this.J3 == t1aVar && (o = t1aVar.o((int) ((f - t1aVar.getLeft()) - getLeft()), (int) ((f2 - t1aVar.getTop()) - getTop()))) != null && o != this.Q3) {
            this.Q3 = o;
            t1aVar.y(this.P3, o);
        }
    }

    public final by9 j2() {
        int i;
        int i2;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && !J3()) {
            mm0 H4 = H4(xx9Var.p0);
            ArrayList arrayList = this.x3;
            int indexOf = arrayList.indexOf(H4);
            int indexOf2 = arrayList.indexOf(H4(xx9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    mm0 mm0Var = (mm0) arrayList.get(i3);
                    if (mm0Var.i || A3(mm0Var)) {
                        return null;
                    }
                }
                return new by9(this, i, i2, xx9Var.r0, xx9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void j4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.j4():void");
    }

    public final void j5() {
        g2a g2aVar;
        mm0 mm0Var;
        d2a d2aVar;
        ln9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.k3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof g2a) && (mm0Var = (g2aVar = (g2a) childAt).y) != null && (d2aVar = g2aVar.H) != null) {
                g2aVar.d(mm0Var, d2aVar, g2aVar.I);
            }
        }
        post(new fx9(this, itemAnimator, (byte) 0));
    }

    public final int k2(int i) {
        yv9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        g2a x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        mm0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return g2a.y(H4.b).length();
    }

    public final boolean k3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.k3(android.view.KeyEvent):boolean");
    }

    public final void k4(int i) {
        View J4 = J4(i);
        if (J4 instanceof ev9) {
            ((ev9) J4).b();
        }
    }

    public final void k5(mm0 mm0Var, String str) {
        mm0 mm0Var2;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    xw9 xw9Var = this.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    g2a x2 = x2(this.x3.indexOf(mm0Var));
                    if (x2 != null && (mm0Var2 = x2.y) != null) {
                        x2.J(mm0Var2.b, true);
                        x2.L = null;
                        x2.B();
                    }
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.l3(android.view.MotionEvent):boolean");
    }

    public final void l4(int i) {
        mm0 H4 = H4(i);
        yv9 L2 = L2(i);
        if (A3(H4) && L2 != null) {
            ((TL_iv.pageBlockDetails) H4.b).title = i2a.f(L2.getText());
        }
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mm0 mm0Var;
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
            ky9 ky9Var = this;
            ArrayList arrayList2 = ky9Var.x3;
            mm0 mm0Var2 = (mm0) arrayList2.get(i9);
            if (mm0Var2.k.size() > i8 || (i5 = mm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (mm0Var2.d > 0) {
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
            boolean H3 = H3(mm0Var2.b);
            if (!H3) {
                TL_iv.PageBlock pageBlock = mm0Var2.b;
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
                M2(mm0Var2, arrayList3);
            }
            while (i11 < i7) {
                mm0 mm0Var3 = (mm0) arrayList2.get(i11);
                if (mm0Var3.k.size() > i8) {
                    break;
                }
                mm0Var = mm0Var2;
                int i12 = mm0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (H3(mm0Var3.b)) {
                            M2(mm0Var3, arrayList3);
                            i11++;
                            mm0Var2 = mm0Var;
                        }
                    } else {
                        if (mm0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        ky9 ky9Var2 = ky9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = ky9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        ky9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mm0Var2 = mm0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mm0Var = mm0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!H3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = fr1.o(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = mm0Var.e;
                    tL_pageListOrderedItemText.checked = mm0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = mm0Var.e;
                    tL_pageListItemText.checked = mm0Var.f;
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
                        tL_pageListOrderedItemBlocks.num = fr1.o(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = mm0Var.e;
                        tL_pageListOrderedItemBlocks.checked = mm0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = mm0Var.e;
                        tL_pageListItemBlocks.checked = mm0Var.f;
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

    public final boolean m3(defpackage.t1a r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.m3(t1a, int, int):boolean");
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof g2a) {
            ((g2a) J4).v();
        }
    }

    public final void m5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.m5(java.lang.CharSequence):void");
    }

    public final boolean n2() {
        yv9 editText;
        int length;
        int x;
        int h;
        Editable text;
        yy9[] yy9VarArr;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && xx9Var.p0 == xx9Var.s0) {
            if (O3()) {
                int i = xx9Var.p0;
                int i2 = xx9Var.q0;
                if (i2 == xx9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (x = le9.x(xx9Var.r0, xx9Var.u0, (length = editText.length()), 0)) < (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && x < h) {
                            for (yy9 yy9Var : (yy9[]) text.getSpans(x, h, yy9.class)) {
                                if (text.getSpanStart(yy9Var) >= h || text.getSpanEnd(yy9Var) <= x) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xx9Var.p0);
                } else if (z3()) {
                    editText = v2(xx9Var.p0);
                } else if (J3()) {
                    editText = r4(xx9Var.p0);
                } else {
                    g2a P4 = P4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.n3():boolean");
    }

    public final void n4(int i, int i2) {
        w1a m;
        View J4 = J4(i);
        if (J4 instanceof t1a) {
            t1a t1aVar = (t1a) J4;
            if (i2 == 0) {
                t1aVar.w();
                return;
            }
            TL_iv.pageTableCell g = t1aVar.g(i2);
            if (g != null && (m = t1aVar.getGrid().m(g)) != null) {
                k1c.d(g, m.a.getText());
            }
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((mm0) this.x3.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.Y3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.Y3);
        this.m3 = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        View I;
        int i5 = i4 - i2;
        int i6 = this.W3;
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
                int M = (cm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new zw9(this, M, (byte) 3));
                }
            }
        }
        this.W3 = i5;
    }

    public final boolean p2(mm0 mm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mm0Var != null && (indexOf = (arrayList = this.x3).indexOf(mm0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            mm0 mm0Var2 = (mm0) arrayList.get(indexOf);
            if (mm0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = mm0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((mm0) arrayList.get(indexOf - 1)).c < mm0Var2.c) {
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
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (nc7 nc7Var : U3((mm0) arrayList.get(i))) {
                if (nc7Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(yv9 yv9Var) {
        if (yv9Var == null) {
            return;
        }
        yv9Var.g2 = this.v3;
        yv9Var.setInlineButtonContext(this.r3);
        yv9Var.setInlineButtonClickListener(new jx9(this));
    }

    public final boolean q2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.x3;
            if (i < arrayList.size() && H3(((mm0) arrayList.get(i)).b) && ((mm0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                g2aVar.f.m();
                g2aVar.h.m();
            } else if (childAt instanceof t1a) {
                t1a t1aVar = (t1a) childAt;
                v1a v1aVar = t1aVar.w;
                t1aVar.r.m();
                for (int i2 = 0; i2 < v1aVar.getChildCount(); i2++) {
                    View childAt2 = v1aVar.getChildAt(i2);
                    if (childAt2 instanceof w1a) {
                        ((w1a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof g2a) || (layout = ((g2a) J4).getEditText().getLayout()) == null) {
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
            if (s2((mm0) this.x3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        xx9 xx9Var = this.z3;
        if (xx9Var != null) {
            if (z) {
                xx9Var.e(false);
            } else {
                cm.r(xx9Var.m0);
                xx9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final yv9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof g2a) {
            return ((g2a) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(mm0 mm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mm0Var == null || (indexOf = (arrayList = this.x3).indexOf(mm0Var)) < 0 || mm0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((mm0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean s3(int i) {
        if (((mm0) this.x3.get(i)).c + 1 <= ep7.s1(this.r3).q4.l0.f() - 6) {
            return true;
        }
        return false;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.v3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.d4 = z;
    }

    public void setFileRefParentObject(ug7 ug7Var) {
        this.u3 = ug7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Z3 = new ArrayList();
        ArrayList arrayList = this.x3;
        Z2(arrayList, pz9.b(charSequence), this.y3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Z3.add((mm0) arrayList.get(size));
        }
        this.k3.O(false);
    }

    public final boolean t2() {
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            if (xw9Var.e || !xw9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        boolean z3;
        mm0 mm0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i < arrayList.size()) {
                mm0 mm0Var2 = (mm0) arrayList.get(i);
                if (z) {
                    if (mm0Var2.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (mm0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = mm0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || q2(i)) && s3(i)) {
                        if (i > 0) {
                            mm0Var = (mm0) arrayList.get(i - 1);
                        } else {
                            mm0Var = null;
                        }
                        if (z3) {
                            mm0Var2.c = 1;
                            if (mm0Var != null && mm0Var.d > 0) {
                                i3 = 1;
                            }
                            mm0Var2.d = i3;
                            return true;
                        }
                        mm0Var2.c = mm0Var.c;
                        if (mm0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        mm0Var2.d = i2;
                        mm0Var2.e = false;
                        mm0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mm0) arrayList.get(i - 1)).c >= mm0Var2.c)) && s3(i)) {
                    mm0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(mm0 mm0Var, nc7 nc7Var) {
        iy9 iy9Var = this.t3;
        IdentityHashMap identityHashMap = this.m4;
        IdentityHashMap identityHashMap2 = this.l4;
        if (nc7Var == null) {
            for (nc7 nc7Var2 : U3(mm0Var)) {
                nz9 nz9Var = (nz9) identityHashMap2.remove(nc7Var2);
                if (nz9Var != null) {
                    nz9Var.b();
                }
                jz9 jz9Var = (jz9) identityHashMap.remove(nc7Var2);
                if (jz9Var != null) {
                    jz9Var.a();
                }
            }
            ArrayList arrayList = this.x3;
            int indexOf = arrayList.indexOf(mm0Var);
            if (indexOf >= 0) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                arrayList.remove(indexOf);
                this.k3.O(true);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
            }
            iy9Var.onContentChanged();
            return;
        }
        nz9 nz9Var2 = (nz9) identityHashMap2.remove(nc7Var);
        if (nz9Var2 != null) {
            nz9Var2.b();
        }
        jz9 jz9Var2 = (jz9) identityHashMap.remove(nc7Var);
        if (jz9Var2 != null) {
            jz9Var2.a();
        }
        xw9 xw9Var3 = this.V3;
        if (xw9Var3 != null) {
            xw9Var3.d();
        }
        y4(mm0Var, nc7Var);
        xw9 xw9Var4 = this.V3;
        if (xw9Var4 != null) {
            xw9Var4.h();
        }
        iy9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        mm0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i == i2) {
                G2 = (mm0) this.x3.get(i);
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
            ArrayList arrayList = this.x3;
            if (i2 < arrayList.size()) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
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
                    mm0 mm0Var = (mm0) arrayList.get(i);
                    if (mm0Var.c >= 1 && (i == 0 || ((mm0) arrayList.get(i - 1)).c < mm0Var.c)) {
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
                    if (findFocus() instanceof yv9) {
                        a2();
                    } else {
                        this.k3.O(false);
                    }
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final yv9 v2(int i) {
        View J4 = J4(i);
        if (J4 instanceof ev9) {
            return ((ev9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(mm0 mm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mm0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.y3.containsKey(l))) {
                mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                mm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = k1a.b;
                zqc M = zqc.M(k1a.class);
                M.H = mm0Var2;
                M.I = this.r4;
                arrayList2.add(M);
                this.B4.add(mm0Var2);
            }
        }
    }

    public final void v4(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof hz9) {
            hz9 hz9Var = (hz9) J1;
            ArrayList arrayList = hz9Var.H;
            if (hz9Var.a != null) {
                hz9Var.p();
                if (hz9Var.d0 >= arrayList.size()) {
                    hz9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                hz9Var.q(false);
                hz9Var.requestLayout();
                hz9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        mm0 mm0Var;
        int i2;
        ArrayList arrayList = this.x3;
        mm0 mm0Var2 = (mm0) arrayList.get(i);
        int i3 = mm0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            mm0Var2.c = i4;
            if (i4 == 0) {
                mm0Var2.d = 0;
                mm0Var2.e = false;
                mm0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (mm0Var = (mm0) arrayList.get(i)).c) > i3) {
                    mm0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void w3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.w3():void");
    }

    public final void w4() {
        post(new la2(this, (byte) 3));
    }

    public final g2a x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.j3.m(i);
        if (!(m instanceof g2a)) {
            return null;
        }
        return (g2a) m;
    }

    public final void x3(defpackage.mm0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky9.x3(mm0):void");
    }

    public final void x4(int i) {
        ArrayList arrayList = this.x3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mm0 mm0Var = (mm0) arrayList.get(max);
            if (mm0Var.c > 0) {
                View J1 = J1(mm0Var);
                if (J1 instanceof g2a) {
                    ((g2a) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.w3 = null;
        this.n4 = null;
        this.o4 = null;
        this.V3 = new xw9(this.A4);
        I4();
        this.V3.j();
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.R();
        }
    }

    public final void y4(mm0 mm0Var, nc7 nc7Var) {
        int i;
        if (mm0Var == null) {
            return;
        }
        if (E3(mm0Var.b)) {
            ArrayList j3 = j3(mm0Var.b);
            ArrayList arrayList = mm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(nc7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                mm0Var.h.remove(i);
                if (j3 != null && i < j3.size()) {
                    j3.remove(i);
                }
            }
            if (mm0Var.h.isEmpty()) {
                z4(mm0Var);
                return;
            }
            int size = mm0Var.h.size();
            ksc kscVar = this.k3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = mm0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
                mm0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                mm0Var.g = (nc7) mm0Var.h.get(0);
                mm0Var.h = null;
                kscVar.O(true);
                v4(mm0Var);
                return;
            }
            kscVar.O(true);
            v4(mm0Var);
            return;
        }
        z4(mm0Var);
    }

    public final boolean z3() {
        int i;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0 && i >= 0 && i < this.B4.size()) {
            return J4(i) instanceof ev9;
        }
        return false;
    }

    public final void z4(mm0 mm0Var) {
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.k3.O(true);
        }
    }
}
